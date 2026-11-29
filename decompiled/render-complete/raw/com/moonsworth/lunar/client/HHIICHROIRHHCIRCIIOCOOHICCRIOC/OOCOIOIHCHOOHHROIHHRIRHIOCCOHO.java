/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC;

import java.lang.reflect.Constructor;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static Constructor<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, byte[] byArray, Class<?>[] classArray) {
        try {
            Class<?> clazz = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, byArray);
            Constructor<?> constructor = clazz.getDeclaredConstructor(classArray);
            constructor.setAccessible(true);
            return constructor;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            throw new RuntimeException(noSuchMethodException);
        }
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends ClassLoader {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super(Thread.currentThread().getContextClassLoader());
        }

        public Class<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, byte[] byArray) {
            return this.defineClass(string, byArray, 0, byArray.length);
        }
    }
}

