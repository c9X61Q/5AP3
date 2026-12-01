package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventPostAttack;
import gg.vape.event.impl.EventPreAttack;
import gg.vape.event.impl.EventWindowClick;
import gg.vape.fabric.scenario.ScenarioCounters;
import gg.vape.mapping.PlayerUseItemCallback;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.inventory.ContainerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin {
    @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
    private void vapeinall$preAttack(Player player, Entity target, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        EventPreAttack event = new EventPreAttack(target);
        ScenarioCounters.notePreAttack();
        if (event.fire()) {
            ci.cancel();
        }
    }

    @Inject(method = "attack", at = @At("TAIL"))
    private void vapeinall$postAttack(Player player, Entity target, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.notePostAttack();
        new EventPostAttack(target).fire();
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void vapeinall$bedBreakerUpdate(CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.noteBedBreakerUpdate();
        new gg.vape.event.impl.EventBedBreakerUpdate().fire();
    }

    @Inject(method = "useItem", at = @At("HEAD"), cancellable = true)
    private void vapeinall$useItem(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.notePlayerUseItem();
        if (new PlayerUseItemCallback(player, hand).fire()) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }

    @Inject(method = "handleContainerInput", at = @At("HEAD"), cancellable = true)
    private void vapeinall$windowClick(int containerId, int slot, int button, ContainerInput input, Player player, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ScenarioCounters.noteWindowClick();
        if (new EventWindowClick(this).fire()) {
            ci.cancel();
        }
    }
}
