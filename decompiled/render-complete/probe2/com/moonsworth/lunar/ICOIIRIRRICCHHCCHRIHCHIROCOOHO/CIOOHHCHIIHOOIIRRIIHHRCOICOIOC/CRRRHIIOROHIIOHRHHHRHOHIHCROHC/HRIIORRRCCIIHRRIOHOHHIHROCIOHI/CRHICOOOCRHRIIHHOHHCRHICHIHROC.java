/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;

public final class CRHICOOOCRHRIIHHOHHCRHICHIHROC
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    protected HashMap<Class<?>, Annotation> CORCOHHOICCIIIIHCIIIHHCOIRRCCH;

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC() {
        super();
    }

    public static CRHICOOOCRHRIIHHOHHCRHICHIHROC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, Annotation annotation) {
        HashMap hashMap = new HashMap(4);
        hashMap.put(clazz, annotation);
        return new CRHICOOOCRHRIIHHOHHCRHICHIHROC(hashMap);
    }

    CRHICOOOCRHRIIHHOHHCRHICHIHROC(HashMap<Class<?>, Annotation> hashMap) {
        super();
        this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH = hashMap;
    }

    @Override
    public <A extends Annotation> A OCCHRIHOHCRHRROIRHOOCHICOHHRCR(Class<A> clazz) {
        if (this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null) {
            return null;
        }
        return (A)this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.get(clazz);
    }

    @Override
    public boolean HHHIRIIOCCHHRORHCOCROIHCOCIHRI(Class<?> clazz) {
        if (this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null) {
            return false;
        }
        return this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.containsKey(clazz);
    }

    @Override
    public boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<? extends Annotation>[] classArray) {
        if (this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH != null) {
            int n = classArray.length;
            for (int i = 0; i < n; ++i) {
                if (!this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.containsKey(classArray[i])) continue;
                return true;
            }
        }
        return false;
    }

    public Iterable<Annotation> CCROIIIRHIRORRCOCRORIOCHIOIRHC() {
        if (this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null || this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.size() == 0) {
            return Collections.emptyList();
        }
        return this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.values();
    }

    public static CRHICOOOCRHRIIHHOHHCRHICHIHROC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC, CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC2) {
        if (cRHICOOOCRHRIIHHOHHCRHICHIHROC == null || cRHICOOOCRHRIIHHOHHCRHICHIHROC.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null || cRHICOOOCRHRIIHHOHHCRHICHIHROC.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.isEmpty()) {
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC2;
        }
        if (cRHICOOOCRHRIIHHOHHCRHICHIHROC2 == null || cRHICOOOCRHRIIHHOHHCRHICHIHROC2.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null || cRHICOOOCRHRIIHHOHHCRHICHIHROC2.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.isEmpty()) {
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC;
        }
        HashMap hashMap = new HashMap();
        for (Annotation annotation : cRHICOOOCRHRIIHHOHHCRHICHIHROC2.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.values()) {
            hashMap.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation : cRHICOOOCRHRIIHHOHHCRHICHIHROC.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.values()) {
            hashMap.put(annotation.annotationType(), annotation);
        }
        return new CRHICOOOCRHRIIHHOHHCRHICHIHROC(hashMap);
    }

    @Override
    public int size() {
        return this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null ? 0 : this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.size();
    }

    public boolean ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Annotation annotation) {
        if (this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null || !this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.containsKey(annotation.annotationType())) {
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(annotation);
            return true;
        }
        return false;
    }

    public boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Annotation annotation) {
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(annotation);
    }

    public String toString() {
        if (this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null) {
            return "[null]";
        }
        return this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.toString();
    }

    protected final boolean OOOIOHCCCRHHIIRHHIORRIOIRORICO(Annotation annotation) {
        Annotation annotation2;
        if (this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH == null) {
            this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH = new HashMap();
        }
        return (annotation2 = this.CORCOHHOICCIIIIHCIIIHHCOIRRCCH.put(annotation.annotationType(), annotation)) == null || !annotation2.equals(annotation);
    }
}

