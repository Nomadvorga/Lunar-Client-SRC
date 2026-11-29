/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(value=RetentionPolicy.SOURCE)
@Target(value={ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.PARAMETER})
public @interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRRROIRIICHRCRCRHRRHHHRRCIRRHR();

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        THREAD;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        THREAD_MAIN(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.THREAD, "$NAME$ must be called from the main thread");


        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2) {
        }

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string2) {
        }

        static {
        }
    }
}

