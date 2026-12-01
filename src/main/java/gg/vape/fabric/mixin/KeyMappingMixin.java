package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventKeyBindingState;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyMapping.class)
public abstract class KeyMappingMixin {
    @Inject(method = "setDown", at = @At("HEAD"), cancellable = true)
    private void vapeinall$keyBindingState(boolean pressed, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        EventKeyBindingState event = new EventKeyBindingState(this, pressed);
        if (event.fire()) {
            ci.cancel();
        }
        ScenarioCounters.noteKeyBindingState(event.isCanceled());
    }
}
