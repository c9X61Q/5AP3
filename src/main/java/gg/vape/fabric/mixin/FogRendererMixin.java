package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventFogDensity;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 26.2 computes fog into a {@link FogData} struct consumed by the render
 * pipeline instead of the legacy immediate-mode fog calls, so the old
 * FogDensity hook site no longer exists. Emitting the event here keeps
 * Clear Water working: when the event is cancelled the environmental fog
 * distances are pushed out so water no longer occludes the view.
 */
@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
    @Inject(method = "setupFog", at = @At("RETURN"))
    private void vapeinall$fogDensity(Camera camera, int renderDistance, DeltaTracker deltaTracker,
                                      float partialTick, ClientLevel level,
                                      CallbackInfoReturnable<FogData> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.noteFogDensity(camera, cir.getReturnValue());
        EventFogDensity event = new EventFogDensity(0.1f);
        if (!event.fire()) {
            return;
        }
        FogData data = cir.getReturnValue();
        if (data == null) {
            return;
        }
        data.environmentalStart = 10000.0f;
        data.environmentalEnd = 10000.0f;
        data.renderDistanceStart = 10000.0f;
        ScenarioCounters.noteFogCleared(data);
    }
}
