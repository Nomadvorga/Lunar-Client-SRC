/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static <T> Consumer<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Method method, Object object, Class<T> clazz) {
        try {
            MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(object.getClass(), MethodHandles.lookup());
            MethodHandle methodHandle = lookup.unreflect(method);
            CallSite callSite = LambdaMetafactory.metafactory(lookup, "accept", MethodType.methodType(Consumer.class, object.getClass()), MethodType.methodType(Void.TYPE, Object.class), methodHandle, MethodType.methodType(Void.TYPE, clazz));
            Consumer consumer = callSite.getTarget().invoke(object);
            return consumer;
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    public static Runnable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Method method, Object object) {
        try {
            MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(object.getClass(), MethodHandles.lookup());
            MethodHandle methodHandle = lookup.unreflect(method);
            CallSite callSite = LambdaMetafactory.metafactory(lookup, "run", MethodType.methodType(Runnable.class, object.getClass()), MethodType.methodType(Void.TYPE), methodHandle, MethodType.methodType(Void.TYPE));
            return callSite.getTarget().invoke(object);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    public static <T> Supplier<T> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Method method, Object object, Class<T> clazz) {
        try {
            MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(object.getClass(), MethodHandles.lookup());
            MethodHandle methodHandle = lookup.unreflect(method);
            CallSite callSite = LambdaMetafactory.metafactory(lookup, "get", MethodType.methodType(Runnable.class, object.getClass()), MethodType.methodType(clazz), methodHandle, MethodType.methodType(clazz));
            Supplier supplier = callSite.getTarget().invoke(object);
            return supplier;
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }
}

