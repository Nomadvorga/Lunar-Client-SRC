/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRRHCOHCIIHCICIHRHHIHOIOHOOCHR;
    private double value;
    private long OOCRHOHOHHIIIICHHHRRCOORCROOOR = 0L;
    private double CIOOOICHCCOIICORCHHORHRHCRIOCH = 0.0;
    private long CCHOIORIHHCICOHIIHCCIRCHRCRHRH = 0L;
    private boolean CHOIRCORCIHIOIROCHRHRIHRHOIRHC = true;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.value = d;
        this.RRRHCOHCIIHCICIHRHHIHOIOHOOCHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public double getValue() {
        long l = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
        if (!this.CHOIRCORCIHIOIROCHRHRIHRHOIRHC || l >= this.OOCRHOHOHHIIIICHHHRRCOORCROOOR) {
            return this.value;
        }
        double d = 1.0 - ((double)this.OOCRHOHOHHIIIICHHHRRCOORCROOOR - (double)l) / (double)this.CCHOIORIHHCICOHIIHCCIRCHRCRHRH;
        switch (this.RRRHCOHCIIHCICIHRHHIHOIOHOOCHR) {
            case LINEAR: {
                break;
            }
            case SIN_OUT: {
                d = Math.sin(1.5707963267948966 * d);
                break;
            }
            case SIN_IN: {
                d = Math.sin(1.5707963267948966 * d - 1.5707963267948966) + 1.0;
                break;
            }
            case SIN_IN_OUT: {
                d = (Math.sin(Math.PI * d - 1.5707963267948966) + 1.0) / 2.0;
                break;
            }
            case EASE_IN: {
                d = Math.pow(d, 2.0);
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
        return this.CIOOOICHCCOIICORCHHORHRHCRIOCH + d * (this.value - this.CIOOOICHCCOIICORCHHORHRHCRIOCH);
    }

    public float getFloatValue() {
        return (float)this.getValue();
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(double d, long l) {
        if (this.value == d) {
            return;
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.getValue(), d, l);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, long l) {
        this.CIOOOICHCCOIICORCHHORHRHCRIOCH = d;
        this.CCHOIORIHHCICOHIIHCCIRCHRCRHRH = l;
        this.OOCRHOHOHHIIIICHHHRRCOORCROOOR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime() + l;
        this.value = d2;
    }

    public boolean CHRIRCIICCRIRCROIRCHRROCCOROOO() {
        long l = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
        return l < this.OOCRHOHOHHIIIICHHHRRCOORCROOOR;
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IIICIOHHRHIHHRROCCCCOOOCRCCICO() {
        return this.value > this.CIOOOICHCCOIICORCHHORHRHCRIOCH ? CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.UP : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DOWN;
    }

    public double CHCRHOHIRHIRROROIHRCICORHIOCOO() {
        return this.value;
    }

    @Generated
    public void HIHCRHHRRCCOOCIRHHOROHRROOIHCO(boolean bl) {
        this.CHOIRCORCIHIOIROCHRHRIHRHOIRHC = bl;
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        SIN_IN_OUT,
        SIN_IN,
        SIN_OUT,
        EASE_IN,
        LINEAR;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

