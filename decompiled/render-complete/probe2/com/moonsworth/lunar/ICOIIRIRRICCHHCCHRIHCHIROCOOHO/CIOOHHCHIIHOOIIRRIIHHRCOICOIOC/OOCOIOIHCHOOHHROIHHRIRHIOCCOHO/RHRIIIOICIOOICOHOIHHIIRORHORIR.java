/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

public abstract class RHRIIIOICIOOICOHOIHHIIRORHORIR {
    public static final int OIICICHIRCOHHIRHCOOHIRCCRHIRRH = 0;
    public static final int HCHCROHCRRIHIHCRCCOCRHIOOHICHC = 1;
    public static final int IRHHCHCHRORRCOICRHHRCHHCHCIOCR = 2;
    protected int _type;
    protected int _index;
    protected int HCIHHRCRCORROCIIOCHCOROROIRHRH;

    protected RHRIIIOICIOOICOHOIHHIIRORHORIR() {
        super();
    }

    protected RHRIIIOICIOOICOHOIHHIIRORHORIR(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        super();
        this._type = rHRIIIOICIOOICOHOIHHIIRORHORIR._type;
        this._index = rHRIIIOICIOOICOHOIHHIIRORHORIR._index;
    }

    protected RHRIIIOICIOOICOHOIHHIIRORHORIR(int n, int n2) {
        super();
        this._type = n;
        this._index = n2;
    }

    public abstract RHRIIIOICIOOICOHOIHHIIRORHORIR HICOIHIOROCHHCHHCHCRRCHIIOOOCI();

    public final boolean CRRORHRIROOICIHICIOICRROOOCIOC() {
        return this._type == 1;
    }

    public final boolean OHOIRRORCCCORHOIHCICHCRRCOIOHO() {
        return this._type == 0;
    }

    public final boolean IRCORRCCICHIOOCHRRCHIROIOCRRII() {
        return this._type == 2;
    }

    public final int CICHIIRCHCOOOHOHOOHHORICIIRCHO() {
        return this.HCIHHRCRCORROCIIOCHCOROROIRHRH;
    }

    @Deprecated
    public final String HRRRHROOROHHCCOOORCCCHRHORICRH() {
        switch (this._type) {
            case 0: {
                return "ROOT";
            }
            case 1: {
                return "ARRAY";
            }
            case 2: {
                return "OBJECT";
            }
        }
        return "?";
    }

    public String IHCRHCRHCHHIROCCCCHORICHHRIIRR() {
        switch (this._type) {
            case 0: {
                return "root";
            }
            case 1: {
                return "Array";
            }
            case 2: {
                return "Object";
            }
        }
        return "?";
    }

    public final int RIIICHOOROIRCHCCICCHCIHCCHOICH() {
        return this._index + 1;
    }

    public final int IIHCHCRRROHRIIIRCOOHOIRIRRIIIC() {
        return this._index < 0 ? 0 : this._index;
    }

    public boolean OHROCHIIRIIHOOHRRROCIHOHCCHCOO() {
        return this._index >= 0;
    }

    public boolean ROIOROCOHOHOCIOICCCHCHCOCICIOH() {
        if (this._type == 2) {
            return this.OIHHOICIIHIROHIRHIOHOCCCRCRRCR();
        }
        if (this._type == 1) {
            return this.OHROCHIIRIIHOOHRRROCIHOHCCHCOO();
        }
        return false;
    }

    public abstract String OCHIHHCOCRRCRHOIHOCHCOROICIICI();

    public boolean OIHHOICIIHIROHIRHIOHOCCCRCRRCR() {
        return this.OCHIHHCOCRRCRHOIHOCHCOROICIICI() != null;
    }

    public Object RRIIRHOCCHIRHRROCIORRCRICCRCOO() {
        return null;
    }

    public void IORICCOHRORHOIROROHOCRCORCHORI(Object object) {
    }

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR IRCIIRHCCHRHOCHOOHRORCICIHHIRI() {
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, false);
    }

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR RHOCOHHRHCCIRCRRIROHORCIHIOHOO(boolean bl) {
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, bl);
    }

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        return OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RRIHOOCROORROROHRIOOCORHROHCHR;
    }

    @Deprecated
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR RHCOROCOCRHCCOHCOHOROIIIRIHCII(Object object) {
        return OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RRIHOOCROORROROHRIOOCORHROHCHR;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(64);
        switch (this._type) {
            case 0: {
                stringBuilder.append("/");
                break;
            }
            case 1: {
                stringBuilder.append('[');
                stringBuilder.append(this.IIHCHCRRROHRIIIRCOOHOIRIRRIIIC());
                stringBuilder.append(']');
                break;
            }
            default: {
                stringBuilder.append('{');
                String string = this.OCHIHHCOCRRCRHOIHOCHCOROICIICI();
                if (string != null) {
                    stringBuilder.append('\"');
                    CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(stringBuilder, string);
                    stringBuilder.append('\"');
                } else {
                    stringBuilder.append('?');
                }
                stringBuilder.append('}');
            }
        }
        return stringBuilder.toString();
    }
}

