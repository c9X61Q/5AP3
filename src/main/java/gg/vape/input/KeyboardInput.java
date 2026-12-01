package gg.vape.input;

import gg.vape.input.InputEventDispatcher;
import gg.vape.input.KeyboardInputState;
import gg.vape.wrapper.impl.ForgeVersion;
import org.lwjgl.glfw.GLFW;

public class KeyboardInput {
    private static KeyboardInputState cachedState;

    public static boolean isKeyDown(int keyCode) {
        return KeyboardInput.getState().isKeyDown(keyCode);
    }

    public static String getKeyName(int keyCode) {
        if (keyCode < 0) {
            int mouseButton = keyCode + 100;
            return "M" + mouseButton;
        }
        if (ForgeVersion.MC_1_16_5.d()) {
            return String.valueOf((char)keyCode);
        }
        String name = GLFW.glfwGetKeyName(keyCode, 0);
        return name != null ? name : String.valueOf((char) keyCode);
    }


    public static KeyboardInputState getState() {
        if (cachedState == null) {
            cachedState = InputEventDispatcher.getInstance().getKeyboardState();
        }
        return cachedState;
    }
}

