package gg.vape.fabric.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import gg.vape.event.impl.EventPreRenderPlayerSpec;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 26.2 draws armor through HumanoidArmorLayer.submit with a render state that
 * carries no entity reference, so the legacy "render player equipment" hook no
 * longer exists. The event is emitted per armor submission, using the local
 * player as the subject because armor layers are only submitted for the
 * currently rendered avatar.
 */
@Mixin(HumanoidArmorLayer.class)
public abstract class HumanoidArmorLayerMixin {
    @Inject(method = "submit", at = @At("HEAD"))
    private void vapeinall$preRenderPlayerSpec(PoseStack poseStack, SubmitNodeCollector collector,
                                               int light, HumanoidRenderState renderState,
                                               float limbSwing, float limbSwingAmount, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        AbstractClientPlayer player = net.minecraft.client.Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        ScenarioCounters.notePreRenderPlayerSpec();
        new EventPreRenderPlayerSpec(player, limbSwing).fire();
    }
}
