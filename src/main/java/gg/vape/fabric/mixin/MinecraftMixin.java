package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventClickMouse;
import gg.vape.event.impl.EventMouseOverUpdate;
import gg.vape.event.impl.EventPostTick;
import gg.vape.event.impl.EventPreTick;
import gg.vape.event.impl.EventRightClickMouse;
import gg.vape.event.impl.EventSendClickBlockToController;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Fabric replacement for the bytecode-injected tick hooks. The original
 * MinecraftTickEventMappingTask needed a working instrumentation agent to
 * redefine Minecraft.runTick; on a normal launcher JVM there is no such agent,
 * so the tick events never fired and every keybind stayed inert. Emitting them
 * from a mixin removes the agent dependency entirely.
 */
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void vapeinall$preTick(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        gg.vape.fabric.scenario.ScenarioCounters.notePreTick();
        new EventPreTick().fire();
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void vapeinall$postTick(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        gg.vape.fabric.scenario.ScenarioCounters.notePostTick();
        new EventPostTick().fire();
    }

    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
    private void vapeinall$clickMouse(CallbackInfoReturnable<Boolean> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.noteClickMouse();
        if (new EventClickMouse().fire()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
    private void vapeinall$rightClickMouse(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.noteRightClickMouse();
        if (new EventRightClickMouse().fire()) {
            ci.cancel();
        }
    }

    @Inject(method = "continueAttack", at = @At("HEAD"))
    private void vapeinall$sendClickBlockToController(boolean attacking, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventSendClickBlockToController().fire();
    }

    @Inject(method = "pick", at = @At("TAIL"))
    private void vapeinall$mouseOverUpdate(float partialTicks, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.noteMouseOverUpdate();
        new EventMouseOverUpdate(partialTicks).fire();
    }
}
