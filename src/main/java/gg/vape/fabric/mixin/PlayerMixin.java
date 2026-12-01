package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventPostPlayerTick;
import gg.vape.event.impl.EventPrePlayerTick;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Inject(method = "getDisplayName", at = @At("HEAD"), cancellable = true)
    private void vapeinall$displayName(CallbackInfoReturnable<Component> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        gg.vape.mapping.PlayerNameFormatCallback callback = new gg.vape.mapping.PlayerNameFormatCallback(this);
        if (callback.fire()) {
            cir.setReturnValue((Component) callback.getRawDisplayName());
        }
        gg.vape.fabric.scenario.ScenarioCounters.noteNameFormat(cir.getReturnValue());
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void vapeinall$prePlayerTick(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPrePlayerTick(this).fire();
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void vapeinall$postPlayerTick(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPostPlayerTick(this).fire();
    }
}
