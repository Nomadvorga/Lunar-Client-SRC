/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.javascript;

import com.moonsworth.webosr.BridgeValueCodec;
import com.moonsworth.webosr.handler.FunctionJS;
import com.moonsworth.webosr.javascript.CallbackJS;
import com.moonsworth.webosr.wrappers.Browser;
import com.moonsworth.webosr.wrappers.PromiseJS;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;

public class FunctionBus
implements FunctionJS {
    protected static final ArrayBlockingQueue<Runnable> MAIN_ACTOR_QUEUE = new ArrayBlockingQueue(4096);
    protected final Map<String, FunctionBus> children = new ConcurrentHashMap<String, FunctionBus>();
    protected final Map<String, MethodInstancePair> routines = new ConcurrentHashMap<String, MethodInstancePair>();
    protected final Map<Object, Map<String, MethodInstancePair>> cache = new ConcurrentHashMap<Object, Map<String, MethodInstancePair>>();

    public static void consumeMainActorQueue() {
        Runnable runnable;
        while ((runnable = MAIN_ACTOR_QUEUE.poll()) != null) {
            runnable.run();
        }
    }

    public void registerChild(String string, FunctionBus functionBus) {
        this.children.put(string, functionBus);
    }

    public void unregisterChild(String string) {
        this.children.remove(string);
    }

    public void subscribe(Object object) {
        Class<?> clazz;
        if (object instanceof Class) {
            clazz = (Class<?>)object;
            object = null;
        } else {
            clazz = object.getClass();
        }
        if (object != null) {
            Map<String, MethodInstancePair> instanceMap = this.cache.get(object);
            if (instanceMap != null) {
                this.routines.putAll(instanceMap);
            }
        }
        Map<String, MethodInstancePair> map = this.cache.get(clazz);
        if (map != null) {
            this.routines.putAll(map);
        }
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        HashMap<String, MethodInstancePair> hashMap = new HashMap<String, MethodInstancePair>();
        HashMap<String, MethodInstancePair> hashMap2 = new HashMap<String, MethodInstancePair>();
        for (Method method : clazz.getMethods()) {
            CallbackJS callbackJS = method.getAnnotation(CallbackJS.class);
            if (callbackJS == null) continue;
            boolean bl = !Modifier.isStatic(method.getModifiers());
            if (bl && object == null) continue;
            MethodHandle methodHandle;
            try {
                methodHandle = lookup.unreflect(method);
            }
            catch (IllegalAccessException illegalAccessException) {
                throw new RuntimeException(illegalAccessException);
            }
            Parameter[] parameterArray = method.getParameters();
            boolean bl3 = false;
            boolean bl4 = false;
            boolean bl5 = false;
            Class<?> clazz2 = null;
            int n = 0;
            for (Parameter parameter : parameterArray) {
                Class<?> clazz3 = parameter.getType();
                if (clazz3 == Browser.class) {
                    bl3 = true;
                    continue;
                }
                if (clazz3 == PromiseJS.class) {
                    if (bl4) {
                        throw new IllegalArgumentException("Multiple PromiseJS parameters are not allowed on the same method");
                    }
                    bl4 = true;
                    clazz2 = parameter.getParameterizedType().getClass();
                    continue;
                }
                if (clazz3 == String[].class) {
                    bl5 = true;
                    continue;
                }
                ++n;
            }
            MethodInstancePair object2 = new MethodInstancePair(bl ? object : null, methodHandle, callbackJS.async(), bl, parameterArray, method.getReturnType(), bl3, bl4, clazz2, bl5, n);
            if (bl) {
                ((Map<String, MethodInstancePair>)hashMap).put(callbackJS.value(), object2);
                continue;
            }
            ((Map<String, MethodInstancePair>)hashMap2).put(callbackJS.value(), object2);
        }
        if (!((Map<String, MethodInstancePair>)hashMap).isEmpty()) {
            this.routines.putAll(hashMap);
            this.cache.put(object, hashMap);
        }
        if (!((Map<String, MethodInstancePair>)hashMap2).isEmpty()) {
            this.routines.putAll(hashMap2);
            this.cache.put(clazz, hashMap2);
        }
    }

    @Override
    public void invoke(PromiseJS<?> promiseJS, Browser browser, String string, String[] stringArray) {
        String string2 = string;
        String[] stringArray2 = stringArray;
        if (stringArray.length > 0 && this.isExplicitTarget(stringArray[0])) {
            string2 = stringArray[0];
            stringArray2 = Arrays.copyOfRange(stringArray, 1, stringArray.length);
        }
        FunctionBus functionBus = this.children.get(string2);
        if (functionBus != null) {
            functionBus.invoke(promiseJS, browser, string2, stringArray2);
            return;
        }
        MethodInstancePair methodInstancePair = this.routines.get(string2);
        if (methodInstancePair == null) {
            return;
        }
        Object[] objectArray;
        try {
            objectArray = this.buildInvocationParameters(methodInstancePair, promiseJS, browser, stringArray2, string2);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new RuntimeException(illegalArgumentException);
        }
        if (methodInstancePair.async) {
            try {
                Object object = methodInstancePair.method.invokeWithArguments(objectArray);
                this.completePromiseIfNeeded(promiseJS, methodInstancePair, object);
            }
            catch (Throwable throwable) {
                throw new RuntimeException(throwable);
            }
        } else {
            MAIN_ACTOR_QUEUE.add(() -> {
                try {
                    Object object = methodInstancePair.method.invokeWithArguments(objectArray);
                    this.completePromiseIfNeeded(promiseJS, methodInstancePair, object);
                }
                catch (Throwable throwable) {
                    throw new RuntimeException(throwable);
                }
            });
        }
    }

    private Object[] buildInvocationParameters(MethodInstancePair methodInstancePair, PromiseJS<?> promiseJS, Browser browser, String[] stringArray, String string) {
        if (stringArray.length < methodInstancePair.requiredJsArgCount) {
            throw new IllegalArgumentException("Not enough JS arguments for \"" + string + "\" (need " + methodInstancePair.requiredJsArgCount + ", got " + stringArray.length + ")");
        }
        if (!methodInstancePair.hasStringArray && stringArray.length > methodInstancePair.requiredJsArgCount) {
            throw new IllegalArgumentException("Too many JS arguments for \"" + string + "\" (expected " + methodInstancePair.requiredJsArgCount + ", got " + stringArray.length + ")");
        }
        int n = (methodInstancePair.passInstance ? 1 : 0) + methodInstancePair.params.length;
        Object[] objectArray = new Object[n];
        int n2 = 0;
        if (methodInstancePair.passInstance) {
            objectArray[n2++] = methodInstancePair.instance;
        }
        int n3 = 0;
        for (Parameter parameter : methodInstancePair.params) {
            Class<?> clazz = parameter.getType();
            if (clazz == Browser.class) {
                objectArray[n2++] = browser;
                continue;
            }
            if (clazz == PromiseJS.class) {
                objectArray[n2++] = promiseJS;
                continue;
            }
            if (clazz == String[].class) {
                objectArray[n2++] = Arrays.copyOfRange(stringArray, n3, stringArray.length);
                n3 = stringArray.length;
                continue;
            }
            objectArray[n2++] = this.stringToObject(stringArray[n3++], clazz);
        }
        if (methodInstancePair.promiseValueType != null) {
            promiseJS.bindBridgeCodec(this.asBridgeCodec(), methodInstancePair.promiseValueType);
        }
        return objectArray;
    }

    public BridgeValueCodec asBridgeCodec() {
        return this::objectToString;
    }

    private boolean isExplicitTarget(String string) {
        return this.children.containsKey(string) || this.routines.containsKey(string);
    }

    private void completePromiseIfNeeded(PromiseJS<?> promiseJS, MethodInstancePair methodInstancePair, Object object) {
        if (methodInstancePair.hasPromiseJS) {
            return;
        }
        if (methodInstancePair.returnType != Void.TYPE) {
            if (object == null) {
                promiseJS._resolve((String)null);
            } else {
                promiseJS._resolve(this.objectToString(object, methodInstancePair.returnType));
            }
        } else {
            promiseJS.resolve();
        }
    }

    protected Object stringToObject(String string, Class<?> clazz) {
        if (clazz == String.class) {
            return string;
        }
        if (clazz == Integer.class || clazz == Integer.TYPE) {
            return Integer.parseInt(string);
        }
        if (clazz == Double.class || clazz == Double.TYPE) {
            return Double.parseDouble(string);
        }
        if (clazz == Boolean.class || clazz == Boolean.TYPE) {
            return Boolean.parseBoolean(string);
        }
        if (clazz == Float.class || clazz == Float.TYPE) {
            return Float.valueOf(Float.parseFloat(string));
        }
        if (clazz == Long.class || clazz == Long.TYPE) {
            return Long.parseLong(string);
        }
        if (clazz == Short.class || clazz == Short.TYPE) {
            return Short.parseShort(string);
        }
        if (clazz == Byte.class || clazz == Byte.TYPE) {
            return Byte.parseByte(string);
        }
        if (clazz == Character.class || clazz == Character.TYPE) {
            if (string.length() != 1) {
                throw new IllegalArgumentException("Argument's value of JsFunction \"" + string + "\" is a character, but the argument is not a single character");
            }
            return Character.valueOf(string.charAt(0));
        }
        if (clazz.isEnum()) {
            for (Object obj : clazz.getEnumConstants()) {
                if (obj.toString().equalsIgnoreCase(string)) {
                    return obj;
                }
            }
            throw new IllegalArgumentException("Argument's value of JsFunction \"" + string + "\" is not a valid enum value");
        }
        if (clazz == UUID.class) {
            return UUID.fromString(string);
        }
        throw new IllegalArgumentException("Argument's value of JsFunction \"" + string + "\" is of an unsupported type");
    }

    protected String objectToString(Object object, Class<?> clazz) {
        if (clazz == String.class) {
            return (String)object;
        }
        if (clazz == Integer.class || clazz == Integer.TYPE) {
            return Integer.toString(((Number)object).intValue());
        }
        if (clazz == Double.class || clazz == Double.TYPE) {
            return Double.toString(((Number)object).doubleValue());
        }
        if (clazz == Boolean.class || clazz == Boolean.TYPE) {
            return Boolean.toString((Boolean)object);
        }
        if (clazz == Float.class || clazz == Float.TYPE) {
            return Float.toString(((Number)object).floatValue());
        }
        if (clazz == Long.class || clazz == Long.TYPE) {
            return Long.toString(((Number)object).longValue());
        }
        if (clazz == Short.class || clazz == Short.TYPE) {
            return Short.toString(((Number)object).shortValue());
        }
        if (clazz == Byte.class || clazz == Byte.TYPE) {
            return Byte.toString(((Number)object).byteValue());
        }
        if (clazz == Character.class || clazz == Character.TYPE) {
            return String.valueOf(((Character)object).charValue());
        }
        if (clazz.isEnum()) {
            return ((Enum)object).toString();
        }
        if (clazz == UUID.class) {
            return ((UUID)object).toString();
        }
        throw new IllegalArgumentException("Return value is of an unsupported type: " + clazz.getName());
    }

    protected record MethodInstancePair(Object instance, MethodHandle method, boolean async, boolean passInstance, Parameter[] params, Class<?> returnType, boolean hasBrowser, boolean hasPromiseJS, Class<?> promiseValueType, boolean hasStringArray, int requiredJsArgCount) {
    }
}
