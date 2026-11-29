/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    private static final long CCIHRCRCIOHRIOCHCHICOHOHIRCCCO = 123L;
    protected OCOCOCCRHCHOHCCHOROCHRHOIIIIRR RRHCCHHROCOIRHHIIRICOCCICCRRIR;

    protected COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Throwable throwable) {
        super(string, throwable);
        this.RRHCCHHROCOIRHHIIRICOCCICCRRIR = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
    }

    protected COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string) {
        super(string);
    }

    protected COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        this(string, oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, null);
    }

    protected COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string, Throwable throwable) {
        this(string, null, throwable);
    }

    protected COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Throwable throwable) {
        this(null, null, throwable);
    }

    @Override
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR ICHIIHHCHIOOHIIIHHCIOIOHHHOCCH() {
        return this.RRHCCHHROCOIRHHIIRICOCCICCRRIR;
    }

    public void ORIHHHHHCIIRHCICCRORCRRHRRIRCC() {
        this.RRHCCHHROCOIRHHIIRICOCCICCRRIR = null;
    }

    @Override
    public String OCHRIIORORCRIHRCHHHHIOOHIHCICC() {
        return super.getMessage();
    }

    @Override
    public Object CRHRHCHOROROCOIIROICCICROICIHC() {
        return null;
    }

    protected String HOCRHHRIIOCRHHRRIHCOOHCCCIIRRO() {
        return null;
    }

    @Override
    public String getMessage() {
        String string = super.getMessage();
        if (string == null) {
            string = "N/A";
        }
        OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR = this.ICHIIHHCHIOOHIIIHHCIOIOHHHOCCH();
        String string2 = this.HOCRHHRIIOCRHHRRIHCOOHCCCIIRRO();
        if (oCOCOCCRHCHOHCCHOROCHRHOIIIIRR != null || string2 != null) {
            StringBuilder stringBuilder = new StringBuilder(100);
            stringBuilder.append(string);
            if (string2 != null) {
                stringBuilder.append(string2);
            }
            if (oCOCOCCRHCHOHCCHOROCHRHOIIIIRR != null) {
                stringBuilder.append('\n');
                stringBuilder.append(" at ");
                stringBuilder.append(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.toString());
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.getMessage();
    }
}

