package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventPostEntityUpdate;
import gg.vape.event.impl.EventPostLivingTravel;
import gg.vape.event.impl.EventPreEntityUpdate;
import gg.vape.event.impl.EventPreLivingTravel;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void vapeinall$preEntityUpdate(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.notePreEntityUpdate();
        new EventPreEntityUpdate(this).fire();
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void vapeinall$postEntityUpdate(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPostEntityUpdate(this).fire();
    }

    @Inject(method = "hasEffect", at = @At("RETURN"), cancellable = true)
    private void vapeinall$potionEffectCheck(Holder<MobEffect> effect, CallbackInfoReturnable<Boolean> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        if (!gg.vape.event.impl.EventPotionEffectCheck.getEventListeners().hasListeners()) {
            return;
        }
        gg.vape.event.impl.EventPotionEffectCheck event =
                new gg.vape.event.impl.EventPotionEffectCheck(this, effect.value());
        if (event.fire()) {
            cir.setReturnValue(event.isActive());
        }
        ScenarioCounters.notePotionEffectCheck((LivingEntity) (Object) this, effect,
                event.isCanceled(), cir.getReturnValue());
    }

    @Inject(method = "travel", at = @At("HEAD"))
    private void vapeinall$preLivingTravel(Vec3 movement, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPreLivingTravel(this).fire();
    }

    @Inject(method = "travel", at = @At("TAIL"))
    private void vapeinall$postLivingTravel(Vec3 movement, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventPostLivingTravel(this).fire();
    }
}
