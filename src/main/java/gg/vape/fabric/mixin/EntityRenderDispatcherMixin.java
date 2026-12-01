package gg.vape.fabric.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import gg.vape.event.impl.EventPreRenderEntity;
import gg.vape.event.impl.EventPreRenderLiving;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.WeakHashMap;

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
    @Unique
    private static final Map<EntityRenderState, Entity> VAPEINALL_STATE_OWNERS = new WeakHashMap<>();

    @Inject(method = "extractEntity", at = @At("TAIL"))
    private void vapeinall$preRenderEntity(Entity entity, float partialTick,
                                          CallbackInfoReturnable<EntityRenderState> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        EntityRenderState renderState = cir.getReturnValue();
        if (renderState != null) {
            VAPEINALL_STATE_OWNERS.put(renderState, entity);
        }
        ScenarioCounters.notePreRenderEntity();
        if (renderState != null) {
            boolean hadNameTag = renderState.nameTag != null;
            new gg.vape.event.impl.EventEntityRenderState(entity, renderState).fire();
            ScenarioCounters.noteEntityRenderState(hadNameTag && renderState.nameTag == null);
        }
        new EventPreRenderEntity(entity).fire();
    }

    @Inject(method = "submit", at = @At("HEAD"))
    private void vapeinall$submitEntity(EntityRenderState renderState, CameraRenderState cameraRenderState,
                                        double x, double y, double z, PoseStack poseStack,
                                        SubmitNodeCollector collector, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        Entity entity = VAPEINALL_STATE_OWNERS.get(renderState);
        if (entity == null) {
            return;
        }
        ScenarioCounters.noteSubmitEntity();
        new EventPreRenderLiving(entity, x, y, z, poseStack).fire();
        if (entity instanceof net.minecraft.world.entity.player.Player player) {
            Object renderer = ((net.minecraft.client.renderer.entity.EntityRenderDispatcher) (Object) this)
                    .getRenderer(entity);
            ScenarioCounters.noteRenderPlayer();
            new gg.vape.event.impl.EventRenderPlayerPre(renderer, player, partialTicks(), poseStack).fire();
            submitPlayerPost = player;
            submitPlayerRenderer = renderer;
            submitPlayerStack = poseStack;
        }
    }

    @Unique
    private net.minecraft.world.entity.player.Player submitPlayerPost;
    @Unique
    private Object submitPlayerRenderer;
    @Unique
    private com.mojang.blaze3d.vertex.PoseStack submitPlayerStack;

    @Unique
    private static float partialTicks() {
        return net.minecraft.client.Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaTicks();
    }

    @Inject(method = "submit", at = @At("TAIL"))
    private void vapeinall$submitPlayerPost(EntityRenderState renderState, CameraRenderState cameraRenderState,
                                            double x, double y, double z, PoseStack poseStack,
                                            SubmitNodeCollector collector, CallbackInfo ci) {
        net.minecraft.world.entity.player.Player player = this.submitPlayerPost;
        if (player == null) {
            return;
        }
        this.submitPlayerPost = null;
        ScenarioCounters.noteRenderPlayerPost();
        new gg.vape.event.impl.EventRenderPlayerPost(this.submitPlayerRenderer, player,
                partialTicks(), this.submitPlayerStack).fire();
    }
}
