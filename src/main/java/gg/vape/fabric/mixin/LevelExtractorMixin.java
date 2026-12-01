package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventPostRenderWorldPass;
import gg.vape.event.impl.EventPreRenderWorldPass;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelExtractor.class)
public abstract class LevelExtractorMixin {
    @Inject(method = "extractVisibleEntities", at = @At("HEAD"))
    private void vapeinall$preWorldPass(Camera camera, Frustum frustum, DeltaTracker deltaTracker,
                                        LevelRenderState levelRenderState, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.notePreWorldPass();
        new EventPreRenderWorldPass().fire();
    }

    @Inject(method = "extractVisibleEntities", at = @At("TAIL"))
    private void vapeinall$postWorldPass(Camera camera, Frustum frustum, DeltaTracker deltaTracker,
                                         LevelRenderState levelRenderState, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.notePostWorldPass();
        new EventPostRenderWorldPass().fire();
    }
}
