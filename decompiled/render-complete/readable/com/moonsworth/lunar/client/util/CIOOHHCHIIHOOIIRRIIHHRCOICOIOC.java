/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    private static List<Class<?>> RCRCIRCCHIIHOCCRRICHICCCRHRHIH(Class<?> clazz) {
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(clazz);
        } while ((clazz = clazz.getSuperclass()) != null);
        return arrayList;
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Class<?> clazz, Class<? extends Annotation> clazz2) {
        for (Class<?> clazz3 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(clazz)) {
            for (Method method : clazz3.getDeclaredMethods()) {
                if (!method.isAnnotationPresent(clazz2) || !Modifier.isStatic(method.getModifiers())) continue;
                throw new IllegalStateException("All methods annotated with @" + clazz2.getName() + " must not be static (" + clazz3.getName() + "#" + method.getName() + ")");
            }
        }
    }

    public static void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Class<?> clazz, Class<? extends Annotation> clazz2) {
        for (Class<?> clazz3 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(clazz)) {
            for (Field field : clazz3.getDeclaredFields()) {
                if (!field.isAnnotationPresent(clazz2) || !Modifier.isFinal(field.getModifiers())) continue;
                throw new IllegalStateException("All fields annotated with @" + clazz2.getName() + " must not be final (" + clazz3.getName() + "#" + field.getName() + ")");
            }
        }
    }

    public static void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<?> clazz, Class<? extends Annotation> clazz2) {
        for (Class<?> clazz3 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(clazz)) {
            for (Field field : clazz3.getDeclaredFields()) {
                if (!field.isAnnotationPresent(clazz2) || !Modifier.isStatic(field.getModifiers())) continue;
                throw new IllegalStateException("All fields annotated with @" + clazz2.getName() + " must not be static (" + clazz3.getName() + "#" + field.getName() + ")");
            }
        }
    }

    public static Stream<Method> OOOIOHCCCRHHIIRHHIORRIOIRORICO(Class<?> clazz2, Class<? extends Annotation> clazz3) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(clazz2).stream().flatMap(clazz -> Arrays.stream(clazz.getDeclaredMethods())).filter(method -> method.isAnnotationPresent(clazz3));
    }

    public static Stream<Field> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Class<?> clazz2, Class<? extends Annotation> clazz3) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(clazz2).stream().flatMap(clazz -> Arrays.stream(clazz.getDeclaredFields())).filter(field -> field.isAnnotationPresent(clazz3));
    }

    public static Class<? extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Method method, Class<?> clazz) {
        Class<?>[] classArray = method.getParameterTypes();
        if (classArray.length == 0) {
            throw new IllegalStateException("EventHandler " + clazz.getName() + "#" + method.getName() + " has no parameters");
        }
        if (classArray.length != 1) {
            throw new IllegalStateException("EventHandler " + clazz.getName() + "#" + method.getName() + " has an incorrect number of parameters (expected 1)");
        }
        if (!OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class.isAssignableFrom(classArray[0])) {
            throw new IllegalStateException("EventHandler " + clazz.getName() + "#" + method.getName() + " parameter is not an instance of Event!");
        }
        Class<?> clazz2 = classArray[0];
        return clazz2;
    }
}

