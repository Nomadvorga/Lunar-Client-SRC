/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(value=RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
public @interface CICIOCIOOCROCIORCRHOHHRRIOOHHI {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] RIIHIOHIIRRRROROIHCORCOIHCROIH();

    public boolean RCIIIROROHHIHRROCRCCHHIICHCRIO() default false;

    public static @interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public Class<?> value();

        public String name() default "";

        public String[] names() default {};
    }
}

