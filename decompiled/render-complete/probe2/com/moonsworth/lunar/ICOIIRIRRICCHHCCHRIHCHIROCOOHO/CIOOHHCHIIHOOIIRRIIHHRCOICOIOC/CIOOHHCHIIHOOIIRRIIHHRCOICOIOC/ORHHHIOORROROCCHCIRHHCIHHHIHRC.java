/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.io.Serializable;

public abstract class ORHHHIOORROROCCHCIRHHCIHHHIHRC<T>
implements Serializable {
    public ORHHHIOORROROCCHCIRHHCIHHHIHRC() {
        super();
    }

    public abstract Class<?> HORCCORIOCICICIOHIHOHRCRHRRRHR();

    public abstract boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORHHHIOORROROCCHCIRHHCIHHHIHRC<?> var1);

    public boolean ICCHIOCCHCIIIICRIRIIOHIIOOIOHC() {
        return false;
    }

    public boolean COIRICIRIIORIRCORHOHICHOHHHRHO(String string, Object object) {
        return false;
    }

    public abstract ORHHHIOORROROCCHCIRHHCIHHHIHRC<T> ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Class<?> var1);

    public abstract ORHHHIOORROROCCHCIRHHCIHHHIHRC<T> RORCHHORCIHICIIHOIIROIHROICHRI(Object var1);

    public abstract CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRRCIRCHROCROOCORIOHOOHHCIIHRI(Object var1);

    public abstract T RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC(Object var1);

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private static final long RHHROHHICIRICIOOOCHRHCHRIICOIO = 1L;
        public final Class<?> CHHIHRICIOHRHOCICHRORRRIOROROH;
        public final Class<?> RIOIHHCOCRHIIOOHHOORIIIRORRCIC;
        public final Object CCCHRIROIROCRCRHOCOOCCIORCRRII;
        private final int OHCIHCIHOIOORRIHIICRRCCCRRHIIO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, Class<?> clazz2, Object object) {
            super();
            if (object == null) {
                throw new IllegalArgumentException("Can not construct IdKey for null key");
            }
            this.CHHIHRICIOHRHOCICHRORRRIOROROH = clazz;
            this.RIOIHHCOCRHIIOOHHOORIIIRORRCIC = clazz2;
            this.CCCHRIROIROCRCRHOCOOCCIORCRRII = object;
            int n = object.hashCode() + clazz.getName().hashCode();
            if (clazz2 != null) {
                n ^= clazz2.getName().hashCode();
            }
            this.OHCIHCIHOIOORRIHIICRRCCCRRHIIO = n;
        }

        public int hashCode() {
            return this.OHCIHCIHOIOORRIHIICRRCCCRRHIIO;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (object == null) {
                return false;
            }
            if (object.getClass() != this.getClass()) {
                return false;
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCCHRIROIROCRCRHOCOOCCIORCRRII.equals(this.CCCHRIROIROCRCRHOCOOCCIORCRRII) && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHHIHRICIOHRHOCICHRORRRIOROROH == this.CHHIHRICIOHRHOCICHRORRRIOROROH && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOIHHCOCRHIIOOHHOORIIIRORRCIC == this.RIOIHHCOCRHIIOOHHOORIIIRORRCIC;
        }

        public String toString() {
            return String.format("[ObjectId: key=%s, type=%s, scope=%s]", this.CCCHRIROIROCRCRHOCOOCCIORCRRII, this.CHHIHRICIOHRHOCICHRORRRIOROROH == null ? "NONE" : this.CHHIHRICIOHRHOCICHRORRRIOROROH.getName(), this.RIOIHHCOCRHIIOOHHOORIIIRORRCIC == null ? "NONE" : this.RIOIHHCOCRHIIOOHHOORIIIRORRCIC.getName());
        }
    }
}

