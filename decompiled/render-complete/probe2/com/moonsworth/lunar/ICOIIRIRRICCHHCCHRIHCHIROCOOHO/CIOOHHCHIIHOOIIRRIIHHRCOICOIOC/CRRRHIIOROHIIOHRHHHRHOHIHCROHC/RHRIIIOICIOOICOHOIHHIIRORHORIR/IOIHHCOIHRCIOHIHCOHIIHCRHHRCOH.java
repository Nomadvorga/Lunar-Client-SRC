/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import java.lang.reflect.Array;
import java.util.List;

public final class IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH {
    private static final int OOHOOHIIOCICCHRCCOOHHOOCROCCIR = 16384;
    private static final int HOOOHORHHIHHOHIHIHROIOIOROORHR = 262144;
    private OICHIRCRICRRCCOCCIRIIOCOOHOHCR<Object[]> RCROROHCOCIIICIOCCHORHRCRCORCI;
    private OICHIRCRICRRCCOCCIRIIOCOOHOHCR<Object[]> OHRRHHCIIICOHCHHHIRIHIOOCIIIHR;
    private int _size;
    private Object[] RCORICHRHCRRRIICIOHCHIIOCOICCR;

    public IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH() {
        super();
    }

    public Object[] IHICRORIHHCCRHRIOCCCORRHHIRHII() {
        this.CRHOOHHCICIOHHHORIHHORHCOCIIOR();
        if (this.RCORICHRHCRRRIICIOHCHIIOCOICCR == null) {
            this.RCORICHRHCRRRIICIOHCHIIOCOICCR = new Object[12];
            return this.RCORICHRHCRRRIICIOHCHIIOCOICCR;
        }
        return this.RCORICHRHCRRRIICIOHCHIIOCOICCR;
    }

    public Object[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Object[] objectArray, int n) {
        this.CRHOOHHCICIOHHHORIHHORHCOCIIOR();
        if (this.RCORICHRHCRRRIICIOHCHIIOCOICCR == null || this.RCORICHRHCRRRIICIOHCHIIOCOICCR.length < n) {
            this.RCORICHRHCRRRIICIOHCHIIOCOICCR = new Object[Math.max(12, n)];
        }
        System.arraycopy(objectArray, 0, this.RCORICHRHCRRRIICIOHCHIIOCOICCR, 0, n);
        return this.RCORICHRHCRRRIICIOHCHIIOCOICCR;
    }

    public Object[] OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(Object[] objectArray) {
        OICHIRCRICRRCCOCCIRIIOCOOHOHCR<Object[]> oICHIRCRICRRCCOCCIRIIOCOOHOHCR = new OICHIRCRICRRCCOCCIRIIOCOOHOHCR<Object[]>(objectArray, null);
        if (this.RCROROHCOCIIICIOCCHORHRCRCORCI == null) {
            this.OHRRHHCIIICOHCHHHIRIHIOOCIIIHR = oICHIRCRICRRCCOCCIRIIOCOOHOHCR;
            this.RCROROHCOCIIICIOCCHORHRCRCORCI = this.OHRRHHCIIICOHCHHHIRIHIOOCIIIHR;
        } else {
            this.OHRRHHCIIICOHCHHHIRIHIOOCIIIHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oICHIRCRICRRCCOCCIRIIOCOOHOHCR);
            this.OHRRHHCIIICOHCHHHIRIHIOOCIIIHR = oICHIRCRICRRCCOCCIRIIOCOOHOHCR;
        }
        int n = objectArray.length;
        this._size += n;
        if (n < 16384) {
            n += n;
        } else if (n < 262144) {
            n += n >> 2;
        }
        return new Object[n];
    }

    public Object[] CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Object[] objectArray, int n) {
        int n2 = n + this._size;
        Object[] objectArray2 = new Object[n2];
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(objectArray2, n2, objectArray, n);
        this.CRHOOHHCICIOHHHORIHHORHCOCIIOR();
        return objectArray2;
    }

    public <T> T[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object[] objectArray, int n, Class<T> clazz) {
        int n2 = n + this._size;
        Object[] objectArray2 = (Object[])Array.newInstance(clazz, n2);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(objectArray2, n2, objectArray, n);
        this.CRHOOHHCICIOHHHORIHHORHCOCIIOR();
        return objectArray2;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object[] objectArray, int n, List<Object> list) {
        for (OICHIRCRICRRCCOCCIRIIOCOOHOHCR<Object[]> oICHIRCRICRRCCOCCIRIIOCOOHOHCR = this.RCROROHCOCIIICIOCCHORHRCRCORCI; oICHIRCRICRRCCOCCIRIIOCOOHOHCR != null; oICHIRCRICRRCCOCCIRIIOCOOHOHCR = oICHIRCRICRRCCOCCIRIIOCOOHOHCR.RRORHROHCCHIICOCCOIOOCHHCOIHRC()) {
            Object[] objectArray2 = oICHIRCRICRRCCOCCIRIIOCOOHOHCR.value();
            int n2 = objectArray2.length;
            for (int i = 0; i < n2; ++i) {
                list.add(objectArray2[i]);
            }
        }
        for (int i = 0; i < n; ++i) {
            list.add(objectArray[i]);
        }
        this.CRHOOHHCICIOHHHORIHHORHCOCIIOR();
    }

    public int COHOOOHICHHRHCCCHIHCRHCIOIRIOC() {
        return this.RCORICHRHCRRRIICIOHCHIIOCOICCR == null ? 0 : this.RCORICHRHCRRRIICIOHCHIIOCOICCR.length;
    }

    public int HHROOIOICOCIIRRHHRCCCIOROOIOHC() {
        return this._size;
    }

    protected void CRHOOHHCICIOHHHORIHHORHCOCIIOR() {
        if (this.OHRRHHCIIICOHCHHHIRIHIOOCIIIHR != null) {
            this.RCORICHRHCRRRIICIOHCHIIOCOICCR = this.OHRRHHCIIICOHCHHHIRIHIOOCIIIHR.value();
        }
        this.OHRRHHCIIICOHCHHHIRIHIOOCIIIHR = null;
        this.RCROROHCOCIIICIOCCHORHRCRCORCI = null;
        this._size = 0;
    }

    protected final void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, int n, Object[] objectArray, int n2) {
        int n3 = 0;
        for (OICHIRCRICRRCCOCCIRIIOCOOHOHCR<Object[]> oICHIRCRICRRCCOCCIRIIOCOOHOHCR = this.RCROROHCOCIIICIOCCHORHRCRCORCI; oICHIRCRICRRCCOCCIRIIOCOOHOHCR != null; oICHIRCRICRRCCOCCIRIIOCOOHOHCR = oICHIRCRICRRCCOCCIRIIOCOOHOHCR.RRORHROHCCHIICOCCOIOOCHHCOIHRC()) {
            Object[] objectArray2 = oICHIRCRICRRCCOCCIRIIOCOOHOHCR.value();
            int n4 = objectArray2.length;
            System.arraycopy(objectArray2, 0, object, n3, n4);
            n3 += n4;
        }
        System.arraycopy(objectArray, 0, object, n3, n2);
        if ((n3 += n2) != n) {
            throw new IllegalStateException("Should have gotten " + n + " entries, got " + n3);
        }
    }
}

