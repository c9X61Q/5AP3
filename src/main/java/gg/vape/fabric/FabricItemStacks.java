package gg.vape.fabric;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/**
 * ItemStack creation for the unobfuscated 26.x runtime.
 * The two argument ItemStack(Holder, int) constructor dereferences
 * Holder.components(), which is only bound once the registry holders have
 * their data components attached. The three argument variant takes the
 * component patch directly, so it works regardless of binding state.
 */
public final class FabricItemStacks {
    private static boolean loggedBindingState;

    private FabricItemStacks() {
    }

    public static Object create(Object itemObject) {
        if (itemObject == null) {
            return null;
        }
        try {
            Method holderMethod = itemObject.getClass().getMethod("builtInRegistryHolder");
            Object holder = holderMethod.invoke(itemObject);
            if (holder == null) {
                return null;
            }
            logBindingState(holder);
            bindComponentsIfNeeded(itemObject, holder);
            Class<?> stackClass = Class.forName("net.minecraft.world.item.ItemStack");
            Class<?> patchClass = Class.forName("net.minecraft.core.component.DataComponentPatch");
            Object emptyPatch = patchClass.getField("EMPTY").get(null);
            for (Constructor<?> constructor : stackClass.getDeclaredConstructors()) {
                Class<?>[] parameters = constructor.getParameterTypes();
                if (parameters.length == 2
                        && parameters[0].isInstance(holder)
                        && parameters[1] == Integer.TYPE) {
                    constructor.setAccessible(true);
                    return constructor.newInstance(holder, 1);
                }
            }
            for (Constructor<?> constructor : stackClass.getDeclaredConstructors()) {
                Class<?>[] parameters = constructor.getParameterTypes();
                if (parameters.length == 3
                        && parameters[0].isInstance(holder)
                        && parameters[1] == Integer.TYPE
                        && parameters[2] == patchClass) {
                    constructor.setAccessible(true);
                    return constructor.newInstance(holder, 1, emptyPatch);
                }
            }
            System.err.println("[VapeInAll] no usable ItemStack constructor for "
                    + itemObject.getClass().getName());
        }
        catch (Throwable error) {
            System.err.println("[VapeInAll] FabricItemStacks.create failed: " + describe(error));
        }
        return null;
    }

    private static void bindComponentsIfNeeded(Object itemObject, Object holder) {
        try {
            Method bound = holder.getClass().getMethod("areComponentsBound");
            if (Boolean.TRUE.equals(bound.invoke(holder))) {
                return;
            }
            // Every public ItemStack constructor dereferences
            // Holder.components(), but Item.components() itself delegates back
            // to that same unbound holder. Supplying the empty map is enough
            // for the icon stacks the HUD builds before the registry binds its
            // components; Minecraft overwrites it on the real bind later.
            Class<?> mapClass = Class.forName("net.minecraft.core.component.DataComponentMap");
            Object empty = mapClass.getField("EMPTY").get(null);
            java.lang.reflect.Field componentsField = holder.getClass().getDeclaredField("components");
            componentsField.setAccessible(true);
            componentsField.set(holder, empty);
        }
        catch (Throwable error) {
            System.err.println("[VapeInAll] bindComponents failed: " + describe(error));
        }
    }

    private static String describe(Throwable error) {
        StringBuilder sb = new StringBuilder(error.toString());
        Throwable cause = error.getCause();
        int depth = 0;
        while (cause != null && depth++ < 4) {
            sb.append(" <= ").append(cause);
            if (depth == 1) {
                StackTraceElement[] frames = cause.getStackTrace();
                for (int i = 0; i < Math.min(5, frames.length); i++) {
                    sb.append("\n      at ").append(frames[i]);
                }
            }
            cause = cause.getCause();
        }
        return sb.toString();
    }

    private static void logBindingState(Object holder) {
        if (loggedBindingState) {
            return;
        }
        loggedBindingState = true;
        try {
            Method bound = holder.getClass().getMethod("areComponentsBound");
        }
        catch (Throwable error) {
        }
    }
}
