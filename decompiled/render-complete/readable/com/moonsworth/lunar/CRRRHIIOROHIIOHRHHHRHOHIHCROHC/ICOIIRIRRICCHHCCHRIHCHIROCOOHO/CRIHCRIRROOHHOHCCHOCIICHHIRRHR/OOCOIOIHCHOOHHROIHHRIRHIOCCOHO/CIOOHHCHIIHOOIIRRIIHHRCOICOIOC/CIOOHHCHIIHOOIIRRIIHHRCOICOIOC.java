/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.Locale;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public void bridge$applyTransform(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        NONE,
        THIRD_PERSON_LEFT_HAND,
        THIRD_PERSON_RIGHT_HAND,
        FIRST_PERSON_LEFT_HAND,
        FIRST_PERSON_RIGHT_HAND,
        HEAD,
        GUI,
        GROUND,
        FIXED;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        public String getModernName() {
            return this.name().toUpperCase(Locale.ROOT);
        }

        public int legacyIndex() {
            return switch (this) {
                case NONE -> 0;
                case THIRD_PERSON_LEFT_HAND, THIRD_PERSON_RIGHT_HAND -> 1;
                case FIRST_PERSON_LEFT_HAND, FIRST_PERSON_RIGHT_HAND -> 2;
                default -> this.ordinal() - 2;
            };
        }

        static {
        }
    }
}

