package gg.vape.fabric.mixin;

import gg.vape.input.InputEventDispatcher;
import gg.vape.module.none.ClientSettings;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Inject(method = "onButton", at = @At("HEAD"), cancellable = true)
    private void vapeinall$dispatchButton(long window, MouseButtonInfo buttonInfo, int action, CallbackInfo ci) {
        if (action != GLFW.GLFW_PRESS && action != GLFW.GLFW_RELEASE) {
            return;
        }
        int button = buttonInfo.button();
        boolean pressed = action == GLFW.GLFW_PRESS;
        int notification;
        long metadata = 0L;
        if (button >= 0 && button <= 2) {
            notification = (pressed ? 513 : 514) + button * 3;
        } else {
            notification = pressed ? 523 : 524;
            metadata = (long) (button == 3 ? 2 : 1) << 16;
        }
        InputEventDispatcher dispatcher = InputEventDispatcher.getInstance();
        dispatcher.setWindowHandle(window);
        if (dispatcher.dispatch(notification, metadata, 0L)) {
            ci.cancel();
        }
    }

    @Inject(method = "onMove", at = @At("HEAD"))
    private void vapeinall$dispatchMove(long window, double x, double y, CallbackInfo ci) {
        InputEventDispatcher dispatcher = InputEventDispatcher.getInstance();
        dispatcher.setWindowHandle(window);
        int mouseX = (int) x;
        int mouseY = (int) y;
        long packedCoordinates = (mouseX & 0xFFFFL) | ((mouseY & 0xFFFFL) << 16);
        dispatcher.dispatch(512, 0L, packedCoordinates);
    }

    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void vapeinall$dispatchScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
        InputEventDispatcher dispatcher = InputEventDispatcher.getInstance();
        dispatcher.setWindowHandle(window);
        long delta = (long) (vertical * 120.0);
        if (dispatcher.dispatch(522, delta << 16, 0L)) {
            ci.cancel();
        }
    }
}
