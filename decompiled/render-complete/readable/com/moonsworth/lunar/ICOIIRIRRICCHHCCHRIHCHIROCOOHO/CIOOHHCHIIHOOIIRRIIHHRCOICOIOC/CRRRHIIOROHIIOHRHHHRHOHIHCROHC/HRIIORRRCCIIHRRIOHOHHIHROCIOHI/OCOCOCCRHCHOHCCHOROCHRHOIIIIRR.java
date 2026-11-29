/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public final class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
extends COOCOOOHIOOOOCHRIRIRORHOHIOCHR
implements Serializable {
    private final static long HRCHOIIROIIOIIHIHICHOIHRCCCIHI = 1L;
    protected transient final Method HOHRCIHIHRORIOHROHIHCORIHCCCOO;
    protected Class<?>[] OROORRCHIRRHOHIRCCORIROCCORIRO;
    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ROCCHIHHRIICCHRCRROOIIOOHCHRCR;

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, Method method, CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC, CRHICOOOCRHRIIHHOHHCRHICHIHROC[] cRHICOOOCRHRIIHHOHHCRHICHIHROCArray) {
        super(hHHIHHHCCHIORIOORIHOICHOORCOOR, cRHICOOOCRHRIIHHOHHCRHICHIHROC, cRHICOOOCRHRIIHHOHHCRHICHIHROCArray);
        if (method == null) {
            throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
        }
        this.HOHRCIHIHRORIOHROHIHCORIHCCCOO = method;
    }

    protected OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super(null, null, null);
        this.HOHRCIHIHRORIOHROHIHCORIHCCCOO = null;
        this.ROCCHIHHRIICCHRCRROOIIOOHCHRCR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC) {
        return new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(this.ICRICOOHIOCCIHRRRHRHRHCCIOCOCR, this.HOHRCIHIHRORIOHROHIHCORIHCCCOO, cRHICOOOCRHRIIHHOHHCRHICHIHROC, this.OROIHHICOOIOIRCCIRRHHCOCIIHRII);
    }

    public Method HRRRRCCRIIRCCHOHHORROHROHHIHOR() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO;
    }

    @Override
    public int getModifiers() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getModifiers();
    }

    @Override
    public String getName() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getName();
    }

    @Override
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH getType() {
        return this.ICRICOOHIOCCIHRRRHRHRHCCIOCOCR.COCIOCRRHIIRIROIHICIROOIIHCHIR(this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getGenericReturnType());
    }

    @Override
    public Class<?> getRawType() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getReturnType();
    }

    @Override
    public final Object call() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.invoke(null, new Object[0]);
    }

    @Override
    public final Object call(Object[] objectArray) {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.invoke(null, objectArray);
    }

    @Override
    public final Object RHCICIHCRHOOHCHOIHIIHRCOOHIIIO(Object object) {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.invoke(null, object);
    }

    public final Object IHCRIIRRIRRHRCIOCRHICOICCIOCCH(Object object) {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.invoke(object, (Object[])null);
    }

    public final Object COCIOCRRHIIRIROIHICIROOIIHCHIR(Object object, Object ... objectArray) {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.invoke(object, objectArray);
    }

    @Override
    public int ORHRIRCCHIHRCCRIRHHIHCRROCHRCR() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getParameterCount();
    }

    @Override
    public Class<?> OHRHRORHIORRHHCRORCORIHIOIHCOH(int n) {
        Class<?>[] classArray = this.CHOCHRRHHHIIOORIHIROOOHCRIHICR();
        return n >= classArray.length ? null : classArray[n];
    }

    @Override
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH RHRORICOIHIRRRRRHCCCCRROORICHI(int n) {
        Type[] typeArray = this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getGenericParameterTypes();
        if (n >= typeArray.length) {
            return null;
        }
        return this.ICRICOOHIOCCIHRRRHRHRHCCIOCOCR.COCIOCRRHIIRIROIHICIROOIIHCHIR(typeArray[n]);
    }

    @Override
    @Deprecated
    public Type ORCIHICCCCOIORCICCOCOCOICHICCR(int n) {
        Type[] typeArray = this.getGenericParameterTypes();
        if (n >= typeArray.length) {
            return null;
        }
        return typeArray[n];
    }

    @Override
    public Class<?> getDeclaringClass() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getDeclaringClass();
    }

    @Override
    public Method java_lang_reflect_Method_getMember() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO;
    }

    @Override
    public void IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(Object object, Object object2) {
        try {
            this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.invoke(object, object2);
        }
        catch (IllegalAccessException | InvocationTargetException reflectiveOperationException) {
            throw new IllegalArgumentException("Failed to setValue() with method " + this.getFullName() + ": " + CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(reflectiveOperationException), reflectiveOperationException);
        }
    }

    @Override
    public Object getValue(Object object) {
        try {
            return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.invoke(object, (Object[])null);
        }
        catch (IllegalAccessException | InvocationTargetException reflectiveOperationException) {
            throw new IllegalArgumentException("Failed to getValue() with method " + this.getFullName() + ": " + CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(reflectiveOperationException), reflectiveOperationException);
        }
    }

    @Override
    public String getFullName() {
        String string = super.getFullName();
        switch (this.ORHRIRCCHIHRCCRIRHHIHCRROCHRCR()) {
            case 0: {
                return string + "()";
            }
            case 1: {
                return string + "(" + this.OHRHRORHIORRHHCRORCORIHIOIHCOH(0).getName() + ")";
            }
        }
        return String.format("%s(%d params)", super.getFullName(), this.ORHRIRCCHIHRCCRIRHHIHCRROCHRCR());
    }

    public Class<?>[] CHOCHRRHHHIIOORIHIROOOHCRIHICR() {
        if (this.OROORRCHIRRHOHIRCCORIROCCORIRO == null) {
            this.OROORRCHIRRHOHIRCCORIROCCORIRO = this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getParameterTypes();
        }
        return this.OROORRCHIRRHOHIRCCORIROCCORIRO;
    }

    @Deprecated
    public Type[] getGenericParameterTypes() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getGenericParameterTypes();
    }

    public Class<?> HCHHOCCHOCCIHRHHHCHRICHIICIRII() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getReturnType();
    }

    @Deprecated
    public boolean hasReturnType() {
        Class<?> clazz = this.HCHHOCCHOCCIHRHHHCHRICHIICIRII();
        return clazz != Void.TYPE;
    }

    @Override
    public String toString() {
        return "[method " + this.getFullName() + "]";
    }

    @Override
    public int hashCode() {
        return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO.getName().hashCode();
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC(object, this.getClass())) {
            return false;
        }
        OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR = (OCOCOCCRHCHOHCCHOROCHRHOIIIIRR)object;
        if (oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HOHRCIHIHRORIOHROHIHCORIHCCCOO == null) {
            return this.HOHRCIHIHRORIOHROHIHCORIHCCCOO == null;
        }
        return oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HOHRCIHIHRORIOHROHIHCORIHCCCOO.equals(this.HOHRCIHIHRORIOHROHIHCORIHCCCOO);
    }

    Object writeReplace() {
        return new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HOHRCIHIHRORIOHROHIHCORIHCCCOO));
    }

    Object readResolve() {
        Class<?> clazz = this.ROCCHIHHRIICCHRCRROOIIOOHCHRCR.clazz;
        try {
            Method method = clazz.getDeclaredMethod(this.ROCCHIHHRIICCHRCRROOIIOOHCHRCR.name, this.ROCCHIHHRIICCHRCRROOIIOOHCHRCR.IHOHOOCHHCRHHROCHCCICRCHROROII);
            if (!method.isAccessible()) {
                CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(method, false);
            }
            return new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(null, method, null, null);
        }
        catch (Exception exception) {
            throw new IllegalArgumentException("Could not find method '" + this.ROCCHIHHRIICCHRCRROOIIOOHCHRCR.name + "' from Class '" + clazz.getName());
        }
    }

    @Override
    public Member java_lang_reflect_Member_getMember() {
        return this.java_lang_reflect_Method_getMember();
    }

    @Override
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC) {
        return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cRHICOOOCRHRIIHHOHHCRHICHIHROC);
    }

    @Override
    public AnnotatedElement IIRIIOIIOIHIHOHRIOHHCHOCCRCOHR() {
        return this.HRRRRCCRIIRCCHOHHORROHROHHIHOR();
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private final static long OCORRRHIRRIOIHOICOOORRHRICRIRC = 1L;
        protected Class<?> clazz;
        protected String name;
        protected Class<?>[] IHOHOOCHHCRHHROCHCCICRCHROROII;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Method method) {
            super();
            this.clazz = method.getDeclaringClass();
            this.name = method.getName();
            this.IHOHOOCHHCRHHROCHCCICRCHROROII = method.getParameterTypes();
        }
    }
}

