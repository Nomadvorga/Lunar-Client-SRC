/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class RHRIIIOICIOOICOHOIHHIIRORHORIR {
    protected static final com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OCROCIRROIOIOHCIIOOOORHICHRRCR = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    protected final Object IOOIIOHOORRIIOCHOIIIRHRCRRRIOO;

    protected RHRIIIOICIOOICOHOIHHIIRORHORIR(Object object) {
        super();
        this.IOOIIOHOORRIIOCHOIIIRHRCRRRIOO = object;
    }

    public static com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCOHORCCRIRCRIIRRRCIHOIOICHIOH() {
        return OCROCIRROIOIOHCIIOOOORHICHRRCR;
    }

    public static RHRIIIOICIOOICOHOIHHIIRORHORIR CIIHCOOIIRROICIIIOOICROOHCCIOI() {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOICCIRCHHORRRROIOIRHRRCRICOIO;
    }

    public static RHRIIIOICIOOICOHOIHHIIRORHORIR OIICHCHIHRRRIHHRCRHCRIIROIRRHI(Object object) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object);
    }

    public abstract com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI();

    public abstract CRHICOOOCRHRIIHHOHHCRHICHIHROC IHOCHCCOHCHIORHRIOOCRIIOICROOC();

    public Object getData() {
        return this.IOOIIOHOORRIIOCHOIIIRHRCRRRIOO;
    }

    public abstract boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Annotation var1);

    public abstract RHRIIIOICIOOICOHOIHHIIRORHORIR CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Annotation var1);

    static {
    }

    public static class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
    implements com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
    Serializable {
        private static final long HRIRHCCOHCCCIOCRIHOHOROOIHCIOH = 1L;
        private final Class<?> ICOCOCIRRHORROHCRIOIIOCRIHORIO;
        private final Class<?> HORHIHORCOOROIRHCHOOCCOOIRHCHR;
        private final Annotation CHRCHIHOHIICHCCCIIRHCCICIIHORI;
        private final Annotation OICCCRCRCCHCOCHHORRRCCCIICRHOO;

        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<?> clazz, Annotation annotation, Class<?> clazz2, Annotation annotation2) {
            super();
            this.ICOCOCIRRHORROHCRIOIIOCRIHORIO = clazz;
            this.CHRCHIHOHIICHCCCIIRHCCICIIHORI = annotation;
            this.HORHIHORCOOROIRHCHOOCCOOIRHCHR = clazz2;
            this.OICCCRCRCCHCOCHHORRRCCCIICRHOO = annotation2;
        }

        @Override
        public <A extends Annotation> A OCCHRIHOHCRHRROIRHOOCHICOHHRCR(Class<A> clazz) {
            if (this.ICOCOCIRRHORROHCRIOIIOCRIHORIO == clazz) {
                return (A)this.CHRCHIHOHIICHCCCIIRHCCICIIHORI;
            }
            if (this.HORHIHORCOOROIRHCHOOCCOOIRHCHR == clazz) {
                return (A)this.OICCCRCRCCHCOCHHORRRCCCIICRHOO;
            }
            return null;
        }

        @Override
        public boolean HHHIRIIOCCHHRORHCOCROIHCOCIHRI(Class<?> clazz) {
            return this.ICOCOCIRRHORROHCRIOIIOCRIHORIO == clazz || this.HORHIHORCOOROIRHCHOOCCOOIRHCHR == clazz;
        }

        @Override
        public boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<? extends Annotation>[] classArray) {
            for (Class<? extends Annotation> clazz : classArray) {
                if (clazz != this.ICOCOCIRRHORROHCRIOIIOCRIHORIO && clazz != this.HORHIHORCOOROIRHCHOOCCOOIRHCHR) continue;
                return true;
            }
            return false;
        }

        @Override
        public int size() {
            return 2;
        }
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    implements com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
    Serializable {
        private static final long IOCOHOOHCHCRIHOIHOOCCCHROICCCI = 1L;
        private final Class<?> OHRRRRHCIICICHCCOORIHCOOOIOIHC;
        private final Annotation ICROOIHRRICORRRRIRIIRCCHHRICOR;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Class<?> clazz, Annotation annotation) {
            super();
            this.OHRRRRHCIICICHCCOORIHCOOOIOIHC = clazz;
            this.ICROOIHRRICORRRRIRIIRCCHHRICOR = annotation;
        }

        @Override
        public <A extends Annotation> A OCCHRIHOHCRHRROIRHOOCHICOHHRCR(Class<A> clazz) {
            if (this.OHRRRRHCIICICHCCOORIHCOOOIOIHC == clazz) {
                return (A)this.ICROOIHRRICORRRRIRIIRCCHHRICOR;
            }
            return null;
        }

        @Override
        public boolean HHHIRIIOCCHHRORHCOCROIHCOCIHRI(Class<?> clazz) {
            return this.OHRRRRHCIICICHCCOORIHCOOOIOIHC == clazz;
        }

        @Override
        public boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<? extends Annotation>[] classArray) {
            for (Class<? extends Annotation> clazz : classArray) {
                if (clazz != this.OHRRRRHCIICICHCCOORIHCOOOIOIHC) continue;
                return true;
            }
            return false;
        }

        @Override
        public int size() {
            return 1;
        }
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    implements com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
    Serializable {
        private static final long RROICHHRHICHOCOCCOOIRROIICCCOC = 1L;

        CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super();
        }

        @Override
        public <A extends Annotation> A OCCHRIHOHCRHRROIRHOOCHICOHHRCR(Class<A> clazz) {
            return null;
        }

        @Override
        public boolean HHHIRIIOCCHHRORHCOCROIHCOCIHRI(Class<?> clazz) {
            return false;
        }

        @Override
        public boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<? extends Annotation>[] classArray) {
            return false;
        }

        @Override
        public int size() {
            return 0;
        }
    }

    static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends RHRIIIOICIOOICOHOIHHIIRORHORIR {
        protected final HashMap<Class<?>, Annotation> CORCOHHOICCIIIIHCIIIHHCOIRRCCH = new HashMap();

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Object object, Class<?> clazz, Annotation annotation, Class<?> clazz2, Annotation annotation2) {
            super(object);
            this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.put(clazz, annotation);
            this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.put(clazz2, annotation2);
        }

        @Override
        public com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI() {
            if (this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.size() == 2) {
                Iterator<Map.Entry<Class<?>, Annotation>> iterator = this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.entrySet().iterator();
                Map.Entry<Class<?>, Annotation> entry = iterator.next();
                Map.Entry<Class<?>, Annotation> entry2 = iterator.next();
                return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(entry.getKey(), entry.getValue(), entry2.getKey(), entry2.getValue());
            }
            return new CRHICOOOCRHRIIHHOHHCRHICHIHROC(this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH);
        }

        @Override
        public CRHICOOOCRHRIIHHOHHCRHICHIHROC IHOCHCCOHCHIORHRIOOCRIIOICROOC() {
            CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = new CRHICOOOCRHRIIHHOHHCRHICHIHROC();
            for (Annotation annotation : this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.values()) {
                cRHICOOOCRHRIIHHOHHCRHICHIHROC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(annotation);
            }
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC;
        }

        @Override
        public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Annotation annotation) {
            return this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.containsKey(annotation.annotationType());
        }

        @Override
        public RHRIIIOICIOOICOHOIHHIIRORHORIR CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Annotation annotation) {
            this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    static class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends RHRIIIOICIOOICOHOIHHIIRORHORIR {
        private Class<?> CIOOHHHCIOIOHORIRIIRIOCRIRHHHH;
        private Annotation ICROOIHRRICORRRRIRIIRCCHHRICOR;

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object object, Class<?> clazz, Annotation annotation) {
            super(object);
            this.CIOOHHHCIOIOHORIRIIRIOCRIRHHHH = clazz;
            this.ICROOIHRRICORRRRIRIIRCCHHRICOR = annotation;
        }

        @Override
        public com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI() {
            return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(this.CIOOHHHCIOIOHORIRIIRIOCRIRHHHH, this.ICROOIHRRICORRRRIRIIRCCHHRICOR);
        }

        @Override
        public CRHICOOOCRHRIIHHOHHCRHICHIHROC IHOCHCCOHCHIORHRIOOCRIIOICROOC() {
            return CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CIOOHHHCIOIOHORIRIIRIOCRIRHHHH, this.ICROOIHRRICORRRRIRIIRCCHHRICOR);
        }

        @Override
        public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Annotation annotation) {
            return annotation.annotationType() == this.CIOOHHHCIOIOHORIRIIRIOCRIRHHHH;
        }

        @Override
        public RHRIIIOICIOOICOHOIHHIIRORHORIR CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Annotation annotation) {
            Class<? extends Annotation> clazz = annotation.annotationType();
            if (this.CIOOHHHCIOIOHORIRIIRIOCRIRHHHH == clazz) {
                this.ICROOIHRRICORRRRIRIIRCCHHRICOR = annotation;
                return this;
            }
            return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.IOOIIOHOORRIIOCHOIIIRHRCRRRIOO, this.CIOOHHHCIOIOHORIRIIRIOCRIRHHHH, this.ICROOIHRRICORRRRIRIIRCCHHRICOR, clazz, annotation);
        }
    }

    static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends RHRIIIOICIOOICOHOIHHIIRORHORIR {
        public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOICCIRCHHORRRROIOIRHRRCRICOIO = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null);

        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object) {
            super(object);
        }

        @Override
        public com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI() {
            return OCROCIRROIOIOHCIIOOOORHICHRRCR;
        }

        @Override
        public CRHICOOOCRHRIIHHOHHCRHICHIHROC IHOCHCCOHCHIORHRIOOCRIIOICROOC() {
            return new CRHICOOOCRHRIIHHOHHCRHICHIHROC();
        }

        @Override
        public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Annotation annotation) {
            return false;
        }

        @Override
        public RHRIIIOICIOOICOHOIHHIIRORHORIR CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Annotation annotation) {
            return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.IOOIIOHOORRIIOCHOIIIRHRCRRRIOO, annotation.annotationType(), annotation);
        }

        static {
        }
    }
}

