/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHHHIOORROROCCHCIRHHCIHHHIHRC;
import java.util.UUID;

public class COCRHOOHOCCIIRORRHHCRCHOHHCHCI {
    public COCRHOOHOCCIIRORRHHCRCHOHHCHCI() {
        super();
    }

    public static final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<String> {
        private final static long HRORHCHRIOCORRIOHICIHIOOIROROO = 1L;

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
            this(Object.class);
        }

        private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Class<?> clazz) {
            super(Object.class);
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC<String> ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Class<?> clazz) {
            return this;
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC<String> RORCHHORCIHICIIHOIIROIHROICHRI(Object object) {
            return this;
        }

        public String OICOICRCRHCRORHRCCOCRRHROCOORR(Object object) {
            return UUID.randomUUID().toString();
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRRCIRCHROCROOCORIOHOOHHCIIHRI(Object object) {
            if (object == null) {
                return null;
            }
            return new ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.getClass(), null, object);
        }

        @Override
        public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORHHHIOORROROCCHCIRHHCIHHHIHRC<?> oRHHHIOORROROCCHCIRHHCIHHHIHRC) {
            return oRHHHIOORROROCCHCIRHHCIHHHIHRC instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
        }

        @Override
        public Object RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC(Object object) {
            return this.OICOICRCRHCRORHRCCOCRRHROCOORR(object);
        }
    }

    public static final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<UUID> {
        private final static long ICHHOORIHOHRRHHHICICROCHOCCRIO = 1L;

        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
            this(Object.class);
        }

        private HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<?> clazz) {
            super(Object.class);
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC<UUID> ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Class<?> clazz) {
            return this;
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC<UUID> RORCHHORCIHICIIHOIIROIHROICHRI(Object object) {
            return this;
        }

        public UUID IIRIIIHHORRHCCIOCRHIRHHCOCCCCH(Object object) {
            return UUID.randomUUID();
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRRCIRCHROCROOCORIOHOOHHCIIHRI(Object object) {
            if (object == null) {
                return null;
            }
            return new ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.getClass(), null, object);
        }

        @Override
        public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORHHHIOORROROCCHCIRHHCIHHHIHRC<?> oRHHHIOORROROCCHCIRHHCIHHHIHRC) {
            return oRHHHIOORROROCCHCIRHHCIHHHIHRC.getClass() == this.getClass();
        }

        @Override
        public Object RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC(Object object) {
            return this.IIRIIIHHORRHCCIOCRHIRHHCOCCCCH(object);
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Integer> {
        private final static long CHOHIICROIRIOOICRRRHOOOOIIOCCO = 1L;
        protected transient int ROOHIHIROIOIRHHHOOIRHCORICROOR;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            this(Object.class, -1);
        }

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<?> clazz, int n) {
            super(clazz);
            this.ROOHIHIROIOIRHHHOOIRHCORICROOR = n;
        }

        protected int RICOOICCICCRHHCORRCOOCIHHOOROO() {
            return 1;
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC<Integer> ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Class<?> clazz) {
            return this.CCCOHHCRCCOOOHIHOHHIRIOCICICOO == clazz ? this : new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(clazz, this.ROOHIHIROIOIRHHHOOIRHCORICROOR);
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC<Integer> RORCHHORCIHICIIHOIIROIHROICHRI(Object object) {
            return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.CCCOHHCRCCOOOHIHOHHIRIOCICICOO, this.RICOOICCICCRHHCORRCOOCIHHOOROO());
        }

        @Override
        public ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRRCIRCHROCROOCORIOHOOHHCIIHRI(Object object) {
            if (object == null) {
                return null;
            }
            return new ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.getClass(), this.CCCOHHCRCCOOOHIHOHHIRIOCICICOO, object);
        }

        public Integer IRRROIRIICHRCRCRHRRHHHRRCIRRHR(Object object) {
            if (object == null) {
                return null;
            }
            int n = this.ROOHIHIROIOIRHHHOOIRHCORICROOR++;
            return n;
        }

        @Override
        public Object RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC(Object object) {
            return this.IRRROIRIICHRCRCRHRRHHHRRCIRRHR(object);
        }

        @Override
        public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORHHHIOORROROCCHCIRHHCIHHHIHRC oRHHHIOORROROCCHCIRHHCIHHHIHRC) {
            return super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oRHHHIOORROROCCHCIRHHCIHHHIHRC);
        }
    }

    public static abstract class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Object> {
        private final static long OICIHOHCRCOCHICRHOOCIHCCIIIHOO = 1L;

        protected CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Class<?> clazz) {
            super(clazz);
        }

        @Override
        public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORHHHIOORROROCCHCIRHHCIHHHIHRC oRHHHIOORROROCCHCIRHHCIHHHIHRC) {
            return super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oRHHHIOORROROCCHCIRHHCIHHHIHRC);
        }
    }

    public static abstract class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends ORHHHIOORROROCCHCIRHHCIHHHIHRC<Object> {
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super();
        }
    }

    private static abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>
    extends ORHHHIOORROROCCHCIRHHCIHHHIHRC<T> {
        protected final Class<?> CCCOHHCRCCOOOHIHOHHIRIOCICICOO;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz) {
            super();
            this.CCCOHHCRCCOOOHIHOHHIRIOCICICOO = clazz;
        }

        @Override
        public final Class<?> HORCCORIOCICICIOHIHOHRCRHRRRHR() {
            return this.CCCOHHCRCCOOOHIHOHHIRIOCICICOO;
        }

        @Override
        public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORHHHIOORROROCCHCIRHHCIHHHIHRC<?> oRHHHIOORROROCCHCIRHHCIHHHIHRC) {
            return oRHHHIOORROROCCHCIRHHCIHHHIHRC.getClass() == this.getClass() && oRHHHIOORROROCCHCIRHHCIHHHIHRC.HORCCORIOCICICIOHIHOHRCRHRRRHR() == this.CCCOHHCRCCOOOHIHOHHIRIOCICICOO;
        }

        @Override
        public abstract T RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC(Object var1);
    }
}

