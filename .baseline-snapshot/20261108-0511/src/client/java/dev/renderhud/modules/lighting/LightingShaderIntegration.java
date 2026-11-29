package dev.renderhud.modules.lighting;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/** Optional Iris-compatible shader status bridge; vanilla remains shader-free. */
public final class LightingShaderIntegration {
    private static final String IRIS_API = "net.irisshaders.iris.api.v0.IrisApi";

    private LightingShaderIntegration() {
    }

    public static boolean active() {
        try {
            Class<?> api = Class.forName(IRIS_API);
            Object instance = api.getMethod("getInstance").invoke(null);
            Method active = api.getMethod("isShaderPackInUse");
            return Boolean.TRUE.equals(active.invoke(instance));
        } catch (ReflectiveOperationException | LinkageError ignored) {
            return false;
        }
    }

    /**
     * Iris has changed its mutable config surface between versions. Try the
     * known API shapes, but never fail lighting if an optional integration is
     * unavailable.
     */
    public static void disable() {
        try {
            Class<?> api = Class.forName(IRIS_API);
            Object instance = api.getMethod("getInstance").invoke(null);
            Object config = invokeOptional(instance, "getConfig");
            if (config != null && invokeBoolean(config, "setShadersEnabled", false)) return;
            invokeBoolean(instance, "setShadersEnabled", false);
        } catch (ReflectiveOperationException | LinkageError ignored) {
            // Optional shader integration is deliberately best effort.
        }
    }

    private static Object invokeOptional(Object target, String name) throws ReflectiveOperationException {
        try {
            return target.getClass().getMethod(name).invoke(target);
        } catch (NoSuchMethodException missing) {
            return null;
        }
    }

    private static boolean invokeBoolean(Object target, String name, boolean value)
            throws ReflectiveOperationException {
        try {
            target.getClass().getMethod(name, boolean.class).invoke(target, value);
            return true;
        } catch (NoSuchMethodException missing) {
            return false;
        } catch (InvocationTargetException failure) {
            return false;
        }
    }
}
