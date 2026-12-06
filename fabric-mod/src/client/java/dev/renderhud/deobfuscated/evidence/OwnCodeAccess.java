package dev.renderhud.deobfuscated.evidence;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

/** Accesses existing package-private PORT methods without changing other workers' source files. */
public final class OwnCodeAccess {
    private OwnCodeAccess() { }

    public static Object call(Object target, String name, Object... args) throws Exception {
        Class<?> type = target instanceof Class<?> clazz ? clazz : target.getClass();
        if (!type.getName().startsWith("dev.")) throw new IllegalArgumentException("Only owned port classes may use name reflection: " + type);
        Method method = Arrays.stream(type.getDeclaredMethods()).filter(candidate -> candidate.getName().equals(name)
                && candidate.getParameterCount() == args.length && compatible(candidate.getParameterTypes(), args)).findFirst()
                .orElseThrow(() -> new NoSuchMethodException(type.getName() + "." + name + "/" + args.length));
        method.setAccessible(true);
        try { return method.invoke(target instanceof Class<?> ? null : target, args); }
        catch (InvocationTargetException failure) {
            if (failure.getCause() instanceof Exception exception) throw exception;
            if (failure.getCause() instanceof Error error) throw error;
            throw failure;
        }
    }

    public static Object field(Object target, String name) throws Exception {
        if (!target.getClass().getName().startsWith("dev.")) throw new IllegalArgumentException("Only owned port fields may use name reflection");
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        return field.get(target);
    }

    private static boolean compatible(Class<?>[] types, Object[] args) {
        for (int i = 0; i < types.length; i++) {
            if (args[i] == null) { if (types[i].isPrimitive()) return false; continue; }
            Class<?> type = types[i];
            if (type == boolean.class) type = Boolean.class;
            else if (type == int.class) type = Integer.class;
            else if (type == long.class) type = Long.class;
            else if (type == float.class) type = Float.class;
            else if (type == double.class) type = Double.class;
            if (!type.isInstance(args[i])) return false;
        }
        return true;
    }
}
