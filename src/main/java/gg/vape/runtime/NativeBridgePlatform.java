package gg.vape.runtime;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.instrument.ClassDefinition;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import gg.vape.input.GlfwToVirtualKeyCodeMap;
import net.bytebuddy.agent.ByteBuddyAgent;
import org.lwjgl.glfw.GLFW;

/**
 * Pure Java replacements for the functions the native DLL used to provide.
 * The mod runs inside the Minecraft JVM, so no JVMTI agent, Win32 message
 * loop or loader bootstrap is available; GLFW and reflection cover the rest.
 */
public final class NativeBridgePlatform {
    private static final int VK_LBUTTON = 1;
    private static final int VK_RBUTTON = 2;
    private static final int VK_MBUTTON = 4;
    private static final int VK_XBUTTON1 = 5;
    private static final int VK_XBUTTON2 = 6;

    private NativeBridgePlatform() {
    }

    public static Object invoke(Method method, Object target, Object... arguments) {
        try {
            if (!method.canAccess(target)) {
                method.setAccessible(true);
            }
            return method.invoke(target, arguments);
        }
        catch (InvocationTargetException error) {
            Throwable cause = error.getCause();
            if (cause instanceof RuntimeException runtime) {
                throw runtime;
            }
            if (cause instanceof Error fatal) {
                throw fatal;
            }
            throw new RuntimeException(cause);
        }
        catch (ReflectiveOperationException error) {
            throw new RuntimeException(error);
        }
    }

    public static void copyToClipboard(String text) {
        long window = GLFW.glfwGetCurrentContext();
        if (window != 0L && text != null) {
            GLFW.glfwSetClipboardString(window, text);
        }
    }

    public static byte[] readResourceBytes(String name) {
        if (name == null) {
            return null;
        }
        String path = name.startsWith("/") ? name.substring(1) : name;
        ClassLoader contextLoader = Thread.currentThread().getContextClassLoader();
        ClassLoader[] loaders = {
                contextLoader,
                NativeBridgePlatform.class.getClassLoader(),
                ClassLoader.getSystemClassLoader()
        };
        for (ClassLoader loader : loaders) {
            if (loader == null) {
                continue;
            }
            try (InputStream stream = loader.getResourceAsStream(path)) {
                if (stream != null) {
                    return drain(stream);
                }
            }
            catch (IOException error) {
                System.err.println("[VapeInAll] resource read failed: " + path + " " + error);
            }
        }
        return null;
    }

    private static byte[] drain(InputStream stream) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            output.write(buffer, 0, read);
        }
        return output.toByteArray();
    }

    public static void logClientError(String message) {
        System.err.println("[VapeInAll] client error report: " + (message == null ? "<null>" : message));
    }

    public static String getAccessToken() {
        String token = System.getProperty("vape.token");
        if (token == null || token.isEmpty()) {
            token = System.getenv("VAPE_TOKEN");
        }
        return token;
    }

    public static String getKeyName(long keyData) {
        int scanCode = (int) ((keyData >> 16) & 0xFF);
        String name = GLFW.glfwGetKeyName(0, scanCode);
        if (name == null) {
            name = GLFW.glfwGetKeyName(scanCode, 0);
        }
        return name == null ? "" : name;
    }

    public static short getKeyState(int virtualKey) {
        int button = mouseButtonFromVirtualKey(virtualKey);
        if (button >= 0) {
            gg.vape.input.InputEventDispatcher dispatcher = gg.vape.input.InputEventDispatcher.getInstance();
            if (dispatcher.getMouseState().isButtonDown(button)) {
                return (short) 0x100;
            }
        }
        long window = GLFW.glfwGetCurrentContext();
        if (window == 0L) {
            return 0;
        }
        if (button >= 0) {
            return GLFW.glfwGetMouseButton(window, button) == GLFW.GLFW_PRESS
                    ? (short) 0x100 : (short) 0;
        }
        int glfwKey = GlfwToVirtualKeyCodeMap.toGlfwKeyCode(virtualKey);
        if (glfwKey < 0) {
            return 0;
        }
        int state = GLFW.glfwGetKey(window, glfwKey);
        return state == GLFW.GLFW_PRESS ? (short) 0x100 : (short) 0;
    }

    private static int mouseButtonFromVirtualKey(int virtualKey) {
        return switch (virtualKey) {
            case VK_LBUTTON -> GLFW.GLFW_MOUSE_BUTTON_LEFT;
            case VK_RBUTTON -> GLFW.GLFW_MOUSE_BUTTON_RIGHT;
            case VK_MBUTTON -> GLFW.GLFW_MOUSE_BUTTON_MIDDLE;
            case VK_XBUTTON1 -> GLFW.GLFW_MOUSE_BUTTON_4;
            case VK_XBUTTON2 -> GLFW.GLFW_MOUSE_BUTTON_5;
            default -> -1;
        };
    }

    public static int mapVirtualKey(int code, int mapType) {
        return code;
    }

    public static void sendMouseMessage(int buttonMask, int message) {
        int button = switch (message) {
            case 513, 514, 515 -> GLFW.GLFW_MOUSE_BUTTON_LEFT;
            case 516, 517 -> GLFW.GLFW_MOUSE_BUTTON_RIGHT;
            case 519, 520 -> GLFW.GLFW_MOUSE_BUTTON_MIDDLE;
            case 523, 524 -> (buttonMask & 0x10000) != 0
                    ? GLFW.GLFW_MOUSE_BUTTON_5 : GLFW.GLFW_MOUSE_BUTTON_4;
            default -> -1;
        };
        if (button < 0) {
            return;
        }
        boolean down = message == 513 || message == 515 || message == 516
                || message == 519 || message == 523;
        injectMouseButton(button, down ? GLFW.GLFW_PRESS : GLFW.GLFW_RELEASE, buttonMask);
    }

    private static void injectMouseButton(int button, int action, int modifiers) {
        try {
            Class<?> minecraftClass = Class.forName("net.minecraft.client.Minecraft");
            Object minecraft = minecraftClass.getMethod("getInstance").invoke(null);
            java.lang.reflect.Field handlerField = minecraftClass.getField("mouseHandler");
            Object handler = handlerField.get(minecraft);
            long window = GLFW.glfwGetCurrentContext();
            for (Method method : handler.getClass().getDeclaredMethods()) {
                if (!method.getName().equals("onMouseButton")
                        || method.getParameterCount() != 4) {
                    continue;
                }
                method.setAccessible(true);
                method.invoke(handler, window, button, action, modifiers);
                return;
            }
            System.err.println("[VapeInAll] MouseHandler.onMouseButton not found");
        }
        catch (ReflectiveOperationException | RuntimeException error) {
            System.err.println("[VapeInAll] mouse injection failed: " + error);
        }
    }

    public static byte[] getClassBytes(Class<?> targetClass) {
        if (targetClass == null) {
            return null;
        }
        if (ensureInstrumentation()) {
            byte[] current = captureCurrentBytecode(targetClass);
            if (current != null) {
                return current;
            }
        }
        return readResourceBytes(targetClass.getName().replace('.', '/') + ".class");
    }

    private static byte[] captureCurrentBytecode(Class<?> targetClass) {
        final byte[][] captured = new byte[1][];
        ClassFileTransformer transformer = new ClassFileTransformer() {
            @Override
            public byte[] transform(ClassLoader loader, String className,
                                    Class<?> classBeingRedefined,
                                    java.security.ProtectionDomain protectionDomain,
                                    byte[] classfileBuffer) {
                if (classBeingRedefined == targetClass) {
                    captured[0] = classfileBuffer;
                }
                return null;
            }
        };
        try {
            instrumentation.addTransformer(transformer, true);
            instrumentation.retransformClasses(targetClass);
            return captured[0];
        }
        catch (Throwable error) {
            System.err.println("[VapeInAll] bytecode capture " + targetClass.getName() + " failed: " + error);
            return null;
        }
        finally {
            try {
                instrumentation.removeTransformer(transformer);
            }
            catch (Throwable ignored) {
            }
        }
    }

    private static volatile Instrumentation instrumentation;

    public static synchronized boolean ensureInstrumentation() {
        if (instrumentation != null) {
            return true;
        }
        try {
            System.setProperty("jdk.attach.allowAttachSelf", "true");
            instrumentation = ByteBuddyAgent.install();
            return instrumentation != null;
        }
        catch (Throwable error) {
            System.err.println("[VapeInAll] instrumentation unavailable: " + error);
            return false;
        }
    }

    public static int setClassBytes(Class<?> targetClass, byte[] bytecode) {
        if (targetClass == null || bytecode == null) {
            return -1;
        }
        if (!ensureInstrumentation()) {
            return -1;
        }
        try {
            instrumentation.redefineClasses(new ClassDefinition(targetClass, bytecode));
            return 0;
        }
        catch (Throwable error) {
            System.err.println("[VapeInAll] redefine " + targetClass.getName() + " failed: " + error);
            return -2;
        }
    }

    public static void reportTransformProgress(int step) {
    }
}
