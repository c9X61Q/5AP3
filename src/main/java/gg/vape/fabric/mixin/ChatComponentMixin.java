package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventChatMessageRender;
import gg.vape.fabric.scenario.ScenarioCounters;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChatComponent.class)
public abstract class ChatComponentMixin {
    @ModifyVariable(method = "addMessage", at = @At("HEAD"), argsOnly = true, index = 1)
    private Component vapeinall$chatMessageRender(Component content, Component originalContent,
                                                 MessageSignature signature, GuiMessageSource source, GuiMessageTag tag) {
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return content;
        }
        EventChatMessageRender event = new EventChatMessageRender(this, content, signature, tag);
        event.fire();
        ScenarioCounters.noteChatMessageRender((Component) event.getOutputContentComponent());
        return (Component) event.getOutputContentComponent();
    }
}
