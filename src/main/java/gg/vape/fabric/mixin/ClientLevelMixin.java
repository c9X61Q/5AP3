package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventEntityJoinWorld;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
    @Inject(method = "addEntity", at = @At("HEAD"))
    private void vapeinall$entityJoinWorld(Entity entity, CallbackInfo ci) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        new EventEntityJoinWorld(entity).fire();
        ScenarioCounters.noteEntityJoinWorld(entity);
    }
}
