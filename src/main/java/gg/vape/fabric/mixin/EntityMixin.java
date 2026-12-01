package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventSetSprinting;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "setSprinting", at = @At("HEAD"), cancellable = true)
    private void vapeinall$setSprinting(boolean sprinting, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        EventSetSprinting event = new EventSetSprinting(this, sprinting);
        if (event.fire()) {
            ci.cancel();
        }
        ScenarioCounters.noteSetSprinting(event.isCanceled());
    }
}
