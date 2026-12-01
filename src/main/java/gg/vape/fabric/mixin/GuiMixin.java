package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventGuiOpen;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true, index = 1)
    private Screen vapeinall$guiOpen(Screen screen) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return screen;
        }
        EventGuiOpen event = new EventGuiOpen(screen);
        event.fire();
        ScenarioCounters.noteGuiOpen(event.getGuiScreenObject());
        return (Screen) event.getGuiScreenObject();
    }
}
