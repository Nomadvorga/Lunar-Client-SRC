/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(value=RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
public @interface OCOCOCCRHCHOHCCHOROCHRHOIIIIRR {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHRCOORRHIIIRHHRCOOHIOHHOOOHOC() default CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DEFAULT;

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        DEFAULT,
        DELEGATING,
        PROPERTIES,
        DISABLED;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

