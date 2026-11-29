/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

public final class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
extends OHICCRROROHOORIOHHOIHIHHIRCOHC
implements Serializable {
    private static final long CHCROOOIIIHHICRIHHHROHIIROCIHI = 1L;
    protected final transient Field RHHHHCIOORRHHHCIIOROHRIOICOIIO;
    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRHHHROHOHOCROHRRRICOOOHOOIIRI;

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, Field field, CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC) {
        super(hHHIHHHCCHIORIOORIHOICHOORCOOR, cRHICOOOCRHRIIHHOHHCRHICHIHROC);
        this.RHHHHCIOORRHHHCIIOROHRIOICOIIO = field;
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC) {
        return new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this.ICRICOOHIOCCIHRRRHRHRHCCIOCOCR, this.RHHHHCIOORRHHHCIIOROHRIOICOIIO, cRHICOOOCRHRIIHHOHHCRHICHIHROC);
    }

    protected CRIHCRIRROOHHOHCCHOCIICHHIRRHR(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super(null, null);
        this.RHHHHCIOORRHHHCIIOROHRIOICOIIO = null;
        this.RRHHHROHOHOCROHRRRICOOOHOOIIRI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public Field RRICRIORICIHRIOOCRCOHHCHHCOCOO() {
        return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO;
    }

    @Override
    public int getModifiers() {
        return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO.getModifiers();
    }

    @Override
    public String getName() {
        return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO.getName();
    }

    @Override
    public Class<?> getRawType() {
        return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO.getType();
    }

    @Override
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH getType() {
        return this.ICRICOOHIOCCIHRRRHRHRHCCIOCOCR.COCIOCRRHIIRIROIHICIROOIIHCHIR(this.RHHHHCIOORRHHHCIIOROHRIOICOIIO.getGenericType());
    }

    @Override
    public Class<?> getDeclaringClass() {
        return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO.getDeclaringClass();
    }

    @Override
    public Member getMember() {
        return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO;
    }

    @Override
    public void IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(Object object, Object object2) {
        try {
            this.RHHHHCIOORRHHHCIIOROHRIOICOIIO.set(object, object2);
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new IllegalArgumentException("Failed to setValue() for field " + this.getFullName() + ": " + illegalAccessException.getMessage(), illegalAccessException);
        }
    }

    @Override
    public Object getValue(Object object) {
        try {
            return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO.get(object);
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new IllegalArgumentException("Failed to getValue() for field " + this.getFullName() + ": " + illegalAccessException.getMessage(), illegalAccessException);
        }
    }

    public int getAnnotationCount() {
        return this.CRCCCHRCIROCRIICHRRCHRICICCCOC.size();
    }

    public boolean isTransient() {
        return Modifier.isTransient(this.getModifiers());
    }

    @Override
    public int hashCode() {
        return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO.getName().hashCode();
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC(object, this.getClass())) {
            return false;
        }
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)object;
        if (cRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHHHHCIOORRHHHCIIOROHRIOICOIIO == null) {
            return this.RHHHHCIOORRHHHCIIOROHRIOICOIIO == null;
        }
        return cRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHHHHCIOORRHHHCIIOROHRIOICOIIO.equals(this.RHHHHCIOORRHHHCIIOROHRIOICOIIO);
    }

    @Override
    public String toString() {
        return "[field " + this.getFullName() + "]";
    }

    Object writeReplace() {
        return new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RHHHHCIOORRHHHCIIOROHRIOICOIIO));
    }

    Object readResolve() {
        Class<?> clazz = this.RRHHHROHOHOCROHRRRICOOOHOOIIRI.clazz;
        try {
            Field field = clazz.getDeclaredField(this.RRHHHROHOHOCROHRRRICOOOHOOIIRI.name);
            if (!field.isAccessible()) {
                com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(field, false);
            }
            return new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(null, field, null);
        }
        catch (Exception exception) {
            throw new IllegalArgumentException("Could not find method '" + this.RRHHHROHOHOCROHRRRICOOOHOOIIRI.name + "' from Class '" + clazz.getName());
        }
    }

    @Override
    public /* synthetic */ OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC) {
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cRHICOOOCRHRIIHHOHHCRHICHIHROC);
    }

    @Override
    public /* synthetic */ AnnotatedElement IIRIIOIIOIHIHOHRIOHHCHOCCRCOHR() {
        return this.RRICRIORICIHRIOOCRCOHHCHHCOCOO();
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private static final long CIRRICRCOHCIRHCCIRIOCOOCICOOOI = 1L;
        protected Class<?> clazz;
        protected String name;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Field field) {
            super();
            this.clazz = field.getDeclaringClass();
            this.name = field.getName();
        }
    }
}

