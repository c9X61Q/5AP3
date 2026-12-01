package gg.vape.fabric.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import gg.vape.event.impl.EventPostRenderHand;
import gg.vape.event.impl.EventPreRenderHand;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {
    @Inject(method = "submitHandsWithItems", at = @At("HEAD"))
    private void vapeinall$preRenderHand(float partialTicks, PoseStack poseStack,
                                         SubmitNodeCollector collector, LocalPlayer player,
                                         int light, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.noteRenderHand();
        new EventPreRenderHand().fire();
    }

    @Inject(method = "submitHandsWithItems", at = @At("TAIL"))
    private void vapeinall$postRenderHand(float partialTicks, PoseStack poseStack,
                                          SubmitNodeCollector collector, LocalPlayer player,
                                          int light, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPostRenderHand().fire();
    }
}
