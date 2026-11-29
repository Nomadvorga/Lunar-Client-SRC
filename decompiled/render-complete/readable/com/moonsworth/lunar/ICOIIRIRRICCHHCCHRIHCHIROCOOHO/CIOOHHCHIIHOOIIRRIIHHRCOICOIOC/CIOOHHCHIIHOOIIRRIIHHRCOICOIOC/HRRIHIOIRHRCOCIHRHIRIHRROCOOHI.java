/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(value=RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
public @interface HRRIHIOIRHRCOCIHRHIRIHRROCOOHI {
    final static public String HIHRHCRCHOCIIIOCICCHHRRIOCRHHI = "";
    final static public int IROOOIIOOHHCCRRHOCCHHIHOCIRHHC = -1;

    public String value() default "";

    public String namespace() default "";

    public boolean required() default false;

    public int index() default -1;

    public String HCIICCCOIIOCOIOIOOORHICRHOHHHH() default "";

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIHRCRCRROCRRHCRRIRCRCOIOCIHOH() default CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.AUTO;

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        AUTO,
        READ_ONLY,
        WRITE_ONLY,
        READ_WRITE;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

