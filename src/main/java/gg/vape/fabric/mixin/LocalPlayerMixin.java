package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventMotion;
import gg.vape.event.impl.EventPostLocalPlayerTick;
import gg.vape.event.impl.EventPostMotion;
import gg.vape.event.impl.EventPostMove;
import gg.vape.event.impl.EventPreLocalPlayerTick;
import gg.vape.event.impl.EventPreMotion;
import gg.vape.event.impl.EventPreMove;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    @Unique
    private EventPreMove vapeinall$moveEvent;

    @Inject(method = "tick", at = @At("HEAD"))
    private void vapeinall$preLocalPlayerTick(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPreLocalPlayerTick(this).fire();
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void vapeinall$postLocalPlayerTick(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPostLocalPlayerTick(this).fire();
    }

    @Inject(method = "sendPosition", at = @At("HEAD"))
    private void vapeinall$preMotion(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.notePreMotion();
        new EventPreMotion(this).fire();
    }

    @Inject(method = "sendPosition", at = @At("TAIL"))
    private void vapeinall$postMotion(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPostMotion(this).fire();
    }

    @Redirect(method = "sendPosition", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getYRot()F"))
    private float vapeinall$motionYaw(LocalPlayer player) {
        return EventMotion.getRotationYaw();
    }

    @Redirect(method = "sendPosition", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getXRot()F"))
    private float vapeinall$motionPitch(LocalPlayer player) {
        return EventMotion.getRotationPitch();
    }

    @Redirect(method = "sendPosition", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;onGround()Z"))
    private boolean vapeinall$motionOnGround(LocalPlayer player) {
        return EventMotion.isOnGround();
    }

    @ModifyVariable(method = "move", at = @At("HEAD"), argsOnly = true)
    private Vec3 vapeinall$preMove(Vec3 movement) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return movement;
        }
        EventPreMove event = new EventPreMove(movement.x, movement.y, movement.z);
        this.vapeinall$moveEvent = event;
        ScenarioCounters.notePreMove();
        event.fire();
        return new Vec3(event.getX(), event.getY(), event.getZ());
    }

    @Inject(method = "move", at = @At("TAIL"))
    private void vapeinall$postMove(MoverType type, Vec3 movement, CallbackInfo ci) {
        EventPreMove event = this.vapeinall$moveEvent;
        if (event == null || gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        this.vapeinall$moveEvent = null;
        ScenarioCounters.notePostMove();
        new EventPostMove(event.getX(), event.getY(), event.getZ()).fire();
    }
}
