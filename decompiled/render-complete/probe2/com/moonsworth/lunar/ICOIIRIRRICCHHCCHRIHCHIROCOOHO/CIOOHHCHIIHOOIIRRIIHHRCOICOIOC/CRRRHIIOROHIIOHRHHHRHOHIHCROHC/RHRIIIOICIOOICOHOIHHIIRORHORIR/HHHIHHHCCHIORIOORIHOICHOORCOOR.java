/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.io.Serializable;

public class HHHIHHHCCHIORIOORIHOICHOORCOOR
implements Serializable {
    private static final long CIRIHOHRHOHOHHIHHIORCOROCCOHRH = 1L;
    protected static final HHHIHHHCCHIORIOORIHOICHOORCOOR RHIOOOCCCOIHCCCCCICHCRROOHHRHI = new HHHIHHHCCHIORIOORIHOICHOORCOOR();

    public HHHIHHHCCHIORIOORIHOICHOORCOOR() {
        super();
    }

    public boolean ICCRRORCICHHCRHROIOHOIOROHHROH(Class<?> clazz) {
        return false;
    }

    public static HHHIHHHCCHIORIOORIHOICHOORCOOR CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Class<?>[] classArray) {
        if (classArray == null) {
            return RHIOOOCCCOIHCCCCCICHCRROOHHRHI;
        }
        switch (classArray.length) {
            case 0: {
                return RHIOOOCCCOIHCCCCCICHCRROOHHRHI;
            }
            case 1: {
                return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(classArray[0]);
            }
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(classArray);
    }

    static {
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends HHHIHHHCCHIORIOORIHOICHOORCOOR
    implements Serializable {
        private static final long RIHHICRRRCHRCHOCHRCIHOOCOOOIHO = 1L;
        private final Class<?>[] CRICIIRRCRHIIHIHOOOCROCHIRCHRO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?>[] classArray) {
            super();
            this.CRICIIRRCRHIIHIHOOOCROCHIRCHRO = classArray;
        }

        @Override
        public boolean ICCRRORCICHHCRHROIOHOIOROHHROH(Class<?> clazz) {
            for (Class<?> clazz2 : this.CRICIIRRCRHIIHIHOOOCROCHIRCHRO) {
                if (clazz != clazz2 && !clazz2.isAssignableFrom(clazz)) continue;
                return true;
            }
            return false;
        }
    }

    private static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends HHHIHHHCCHIORIOORIHOICHOORCOOR {
        private static final long IOIRRIRHHCIIORRICCOHOOHROHIIOR = 1L;
        private final Class<?> HCROOOOICIOIIIHHIRHOHRIHOOCRIC;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<?> clazz) {
            super();
            this.HCROOOOICIOIIIHHIRHOHRIHOOCRIC = clazz;
        }

        @Override
        public boolean ICCRRORCICHHCRHROIOHOIOROHHROH(Class<?> clazz) {
            return clazz == this.HCROOOOICIOIIIHHIRHOHRIHOOCRIC || this.HCROOOOICIOIIIHHIRHOHRIHOOCRIC.isAssignableFrom(clazz);
        }
    }
}

