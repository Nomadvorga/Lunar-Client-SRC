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
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

public final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
    private static final long CIRROOIHORHCRORCHHRHOIOOIOHCCR = 1L;
    protected final Constructor<?> RCCHRRIROHIHRIIRCRIRIRIHRCICHH;
    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCIIIROIRCRHORORICRORCCROICCHR;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, Constructor<?> constructor, CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC, CRHICOOOCRHRIIHHOHHCRHICHIHROC[] cRHICOOOCRHRIIHHOHHCRHICHIHROCArray) {
        super(hHHIHHHCCHIORIOORIHOICHOORCOOR, cRHICOOOCRHRIIHHOHHCRHICHIHROC, cRHICOOOCRHRIIHHOHHCRHICHIHROCArray);
        if (constructor == null) {
            throw new IllegalArgumentException("Null constructor not allowed");
        }
        this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH = constructor;
    }

    protected HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super(null, null, null);
        this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH = null;
        this.OCIIIROIRCRHORORICRORCCROICCHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC) {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.ICRICOOHIOCCIHRRRHRHRHCCIOCOCR, this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH, cRHICOOOCRHRIIHHOHHCRHICHIHROC, this.OROIHHICOOIOIRCCIRRHHCOCIIHRII);
    }

    public Constructor<?> CHHHROIHHCIIROOIRCIIHICOOCRHIO() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH;
    }

    @Override
    public int getModifiers() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getModifiers();
    }

    @Override
    public String getName() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getName();
    }

    @Override
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH getType() {
        return this.ICRICOOHIOCCIHRRRHRHRHCCIOCOCR.COCIOCRRHIIRIROIHICIROOIIHCHIR(this.getRawType());
    }

    @Override
    public Class<?> getRawType() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getDeclaringClass();
    }

    @Override
    public int ORHRIRCCHIHRCCRIRHHIHCRROCHRCR() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getParameterCount();
    }

    @Override
    public Class<?> OHRHRORHIORRHHCRORCORIHIOIHCOH(int n) {
        Class<?>[] classArray = this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getParameterTypes();
        return n >= classArray.length ? null : classArray[n];
    }

    @Override
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH RHRORICOIHIRRRRRHCCCCRROORICHI(int n) {
        Type[] typeArray = this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getGenericParameterTypes();
        if (n >= typeArray.length) {
            return null;
        }
        return this.ICRICOOHIOCCIHRRRHRHRHCCIOCOCR.COCIOCRRHIIRIROIHICIROOIIHCHIR(typeArray[n]);
    }

    @Override
    @Deprecated
    public Type ORCIHICCCCOIORCICCOCOCOICHICCR(int n) {
        Type[] typeArray = this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getGenericParameterTypes();
        if (n >= typeArray.length) {
            return null;
        }
        return typeArray[n];
    }

    @Override
    public final Object call() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.newInstance(null);
    }

    @Override
    public final Object call(Object[] objectArray) {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.newInstance(objectArray);
    }

    @Override
    public final Object RHCICIHCRHOOHCHOIHIIHRCOOHIIIO(Object object) {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.newInstance(object);
    }

    @Override
    public Class<?> getDeclaringClass() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getDeclaringClass();
    }

    @Override
    public Member getMember() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH;
    }

    @Override
    public void IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(Object object, Object object2) {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor of " + this.getDeclaringClass().getName());
    }

    @Override
    public Object getValue(Object object) {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor of " + this.getDeclaringClass().getName());
    }

    @Override
    public String toString() {
        int n = this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getParameterCount();
        return String.format("[constructor for %s (%d arg%s), annotations: %s", CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CCRHRCHCHRROCRRCRIICHCHRRHRRRH(this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getDeclaringClass()), n, n == 1 ? "" : "s", this.CRCCCHRCIROCRIICHRRCHRICICCCOC);
    }

    @Override
    public int hashCode() {
        return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.getName().hashCode();
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC(object, this.getClass())) {
            return false;
        }
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)object;
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI.RCCHRRIROHIHRIIRCRIRIRIHRCICHH == null) {
            return this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH == null;
        }
        return hRIIORRRCCIIHRRIOHOHHIHROCIOHI.RCCHRRIROHIHRIIRCRIRIRIHRCICHH.equals(this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH);
    }

    Object writeReplace() {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RCCHRRIROHIHRIIRCRIRIRIHRCICHH));
    }

    Object readResolve() {
        Class<?> clazz = this.OCIIIROIRCRHORORICRORCCROICCHR.clazz;
        try {
            Constructor<?> constructor = clazz.getDeclaredConstructor(this.OCIIIROIRCRHORORICRORCCROICCHR.IHOHOOCHHCRHHROCHCCICRCHROROII);
            if (!constructor.isAccessible()) {
                CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(constructor, false);
            }
            return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(null, constructor, null, null);
        }
        catch (Exception exception) {
            throw new IllegalArgumentException("Could not find constructor with " + this.OCIIIROIRCRHORORICRORCCROICCHR.IHOHOOCHHCRHHROCHCCICRCHROROII.length + " args from Class '" + clazz.getName());
        }
    }

    @Override
    public /* synthetic */ OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRHICOOOCRHRIIHHOHHCRHICHIHROC);
    }

    @Override
    public /* synthetic */ AnnotatedElement IIRIIOIIOIHIHOHRIOHHCHOCCRCOHR() {
        return this.CHHHROIHHCIIROOIRCIIHICOOCRHIO();
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private static final long RHRIRRCOICIOOOHCHOROOCOHHRIICI = 1L;
        protected Class<?> clazz;
        protected Class<?>[] IHOHOOCHHCRHHROCHCCICRCHROROII;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Constructor<?> constructor) {
            super();
            this.clazz = constructor.getDeclaringClass();
            this.IHOHOOCHHCRHHROCHCCICRCHROROII = constructor.getParameterTypes();
        }
    }
}

