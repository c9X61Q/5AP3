package gg.vape.fabric.mixin;

import gg.vape.mapping.ThreadBoundEventPostTickCallback;
import gg.vape.mapping.ThreadBoundEventPreTickCallback;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BucketItem.class)
public abstract class BucketItemMixin {
    @Inject(method = "use", at = @At("HEAD"))
    private void vapeinall$threadBoundPreTick(Level level, Player player, InteractionHand hand,
                                              CallbackInfoReturnable<InteractionResult> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ThreadBoundEventPreTickCallback.call();
    }

    @Inject(method = "use", at = @At("RETURN"))
    private void vapeinall$threadBoundPostTick(Level level, Player player, InteractionHand hand,
                                               CallbackInfoReturnable<InteractionResult> cir) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        ThreadBoundEventPostTickCallback.call();
    }
}
