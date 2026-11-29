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
public @interface OIHIOOCCCHCCROOIHIRCOIIRRRHRCC {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIHIIICIHRHOORHRCIOHRIHCOOOCII();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHCRIHORRHIIHIOHHCRCIIROCROCII() default CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PROPERTY;

    public String OIROIOCRRIHRROROCHORHIOCIRROHI() default "";

    public Class<?> IHHIOHOHHCIOIHHRCHIICOIICHCICI() default OIHIOOCCCHCCROOIHIRCOIIRRRHRCC.class;

    public boolean RICHHRHCIIIHCRCOOCOCIHRHHHICOI() default false;

    @Deprecated
    public static abstract class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super();
        }
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        PROPERTY,
        WRAPPER_OBJECT,
        WRAPPER_ARRAY,
        EXTERNAL_PROPERTY,
        EXISTING_PROPERTY;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        NONE(null),
        CLASS("@class"),
        MINIMAL_CLASS("@c"),
        NAME("@type"),
        DEDUCTION(null),
        CUSTOM(null);

        private final String _defaultPropertyName;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2) {
            this._defaultPropertyName = string2;
        }

        public String getDefaultPropertyName() {
            return this._defaultPropertyName;
        }

        static {
        }
    }
}

