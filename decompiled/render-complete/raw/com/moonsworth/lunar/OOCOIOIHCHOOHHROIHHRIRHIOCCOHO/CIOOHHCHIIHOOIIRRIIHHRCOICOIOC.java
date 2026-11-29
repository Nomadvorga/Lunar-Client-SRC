/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(value=RetentionPolicy.SOURCE)
@Target(value={ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.PARAMETER})
@Repeatable(value=OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class)
public @interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRRROIRIICHRCRCRHRRHHHRRCIRRHR();

    public boolean invert() default false;
}

