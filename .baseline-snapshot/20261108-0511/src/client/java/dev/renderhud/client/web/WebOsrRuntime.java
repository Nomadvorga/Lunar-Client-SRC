package dev.renderhud.client.web;

import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;

/** Keeps JNI and the unmodified original classes in the same, isolated class loader. */
final class WebOsrRuntime {
    private static WebOsrRuntime instance;
    private boolean acquired;
    private boolean retired;
    final Path root;
    final URLClassLoader loader;

    static synchronized WebOsrRuntime acquire(Path root) throws IOException {
        if (!System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("windows")
                || !Arrays.asList("amd64", "x86_64").contains(System.getProperty("os.arch"))) {
            throw new UnsupportedOperationException("The supplied original WebOSR runtime is Windows x86-64 only");
        }
        Path real = root.toRealPath();
        if (instance == null) instance = new WebOsrRuntime(real);
        if (!instance.root.equals(real)) throw new IllegalStateException("JNI runtime already loaded from another root");
        if (instance.retired) throw new IllegalStateException(
                "Original WebOSR cannot recreate a destroyed engine in this JVM; keep one backend until client shutdown");
        if (instance.acquired) throw new IllegalStateException("Only one WebOSR engine may be active in this JVM");
        instance.acquired = true;
        return instance;
    }

    void release(boolean engineCreated) {
        synchronized (WebOsrRuntime.class) {
            acquired = false;
            retired |= engineCreated;
        }
    }

    private WebOsrRuntime(Path root) throws IOException {
        this.root = root;
        for (String file : new String[]{"webosr.jar", "resources/icudt67l.dat", "resources/cacert.pem",
                "natives/UltralightCore.dll", "natives/WebCore.dll", "natives/Ultralight.dll",
                "natives/WebOSR-Binding.dll"}) {
            if (!Files.isRegularFile(root.resolve(file))) throw new IOException("Missing WebOSR runtime file: " + file);
        }
        loader = new URLClassLoader(new URL[]{root.resolve("webosr.jar").toUri().toURL()},
                ClassLoader.getPlatformClassLoader()) {
            @Override protected String findLibrary(String name) {
                return root.resolve("natives").resolve(System.mapLibraryName(name)).toString();
            }
        };
        // System.load must execute in the loader that owns the native method declarations.
        call(type("wrappers.WebOSR"), "loadLibraries");
    }

    Class<?> type(String suffix) {
        try { return loader.loadClass("com.moonsworth.webosr." + suffix); }
        catch (ClassNotFoundException e) { throw new IllegalStateException("Incomplete original WebOSR classes: " + suffix, e); }
    }

    Object create(String suffix) {
        try { return type(suffix).getConstructor().newInstance(); }
        catch (ReflectiveOperationException e) { throw failure("construct " + suffix, e); }
    }

    Object proxy(String suffix, InvocationHandler handler) {
        return Proxy.newProxyInstance(loader, new Class<?>[]{type(suffix)}, (proxy, method, args) -> {
            if (method.getDeclaringClass() == Object.class) {
                return switch (method.getName()) {
                    case "toString" -> "RenderHUD " + suffix;
                    case "hashCode" -> System.identityHashCode(proxy);
                    case "equals" -> proxy == args[0];
                    default -> null;
                };
            }
            return handler.invoke(proxy, method, args == null ? new Object[0] : args);
        });
    }

    Object enumValue(String suffix, String name) {
        try { return type(suffix).getField(name).get(null); }
        catch (ReflectiveOperationException e) { throw failure("enum " + suffix + "." + name, e); }
    }

    static void field(Object target, String name, Object value) {
        try { target.getClass().getField(name).set(target, value); }
        catch (ReflectiveOperationException e) { throw failure("field " + name, e); }
    }

    static Object call(Object target, String name, Object... args) {
        Class<?> type = target instanceof Class<?> c ? c : target.getClass();
        for (Method method : type.getMethods()) {
            if (!method.getName().equals(name) || method.getParameterCount() != args.length) continue;
            Class<?>[] parameters = method.getParameterTypes();
            boolean matches = true;
            for (int i = 0; i < args.length; i++) {
                Class<?> p = parameters[i];
                if (p.isPrimitive()) p = switch (p.getName()) {
                    case "int" -> Integer.class;
                    case "long" -> Long.class;
                    case "double" -> Double.class;
                    case "boolean" -> Boolean.class;
                    default -> p;
                };
                if (args[i] == null ? parameters[i].isPrimitive() : !p.isInstance(args[i])) matches = false;
            }
            if (!matches) continue;
            try { return method.invoke(target instanceof Class<?> ? null : target, args); }
            catch (ReflectiveOperationException e) { throw failure(type.getSimpleName() + "." + name, e); }
        }
        throw new IllegalStateException("Original WebOSR API mismatch: " + type.getName() + "." + name);
    }

    private static RuntimeException failure(String operation, ReflectiveOperationException e) {
        Throwable cause = e instanceof InvocationTargetException invocation ? invocation.getCause() : e;
        if (cause instanceof Error error) throw error;
        return new IllegalStateException("WebOSR " + operation + " failed", cause);
    }
}
