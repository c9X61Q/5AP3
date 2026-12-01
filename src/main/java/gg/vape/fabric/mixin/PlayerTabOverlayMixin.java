package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventPlayerTabOverlayDisplayName;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
    @Inject(method = "getNameForDisplay", at = @At("HEAD"), cancellable = true)
    private void vapeinall$displayName(PlayerInfo playerInfo, CallbackInfoReturnable<Component> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        EventPlayerTabOverlayDisplayName event = new EventPlayerTabOverlayDisplayName(this, playerInfo);
        if (event.fire()) {
            cir.setReturnValue((Component) event.getDisplayNameInstance());
        }
        ScenarioCounters.noteTabNameFormat(cir.getReturnValue());
    }
}
