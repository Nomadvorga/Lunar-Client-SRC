/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private final long COICHRCHCCORROIHCHIRORIIRCHIIH;
    private long start;
    private double IOOOIOOIIRRORORCOCHRCCOOOIRORC;
    private boolean CCORCRIOCCRRHOCCRIOHCCCHCHROOR;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(double d) {
        super();
        this.COICHRCHCCORROIHCHIRORIIRCHIIH = (long)(d * 1.0E9);
    }

    @Override
    public void HRIHORIHHHRICCRCRHHRROICCIRRCR() {
        this.IOOOIOOIIRRORORCOCHRCCOOOIRORC = this.CRCRCRCHRICOCIOOOOOHIHRIOHHCIR();
        this.CCORCRIOCCRRHOCCRIOHCCCHCHROOR = true;
        this.start = System.nanoTime();
    }

    @Override
    public void HRRROCCICHCIROCCIHIHHRCCRHROHO() {
        this.IOOOIOOIIRRORORCOCHRCCOOOIRORC = 1.0 + (double)(1.0f - this.CRCRCRCHRICOCIOOOOOHIHRIOHHCIR());
        this.CCORCRIOCCRRHOCCRIOHCCCHCHROOR = false;
        this.start = System.nanoTime();
    }

    @Override
    public float CRCRCRCHRICOCIOOOOOHIHRIOHHCIR() {
        float f = this.CIIRHCHHHOHHCOOOHCCORRRRIIIIRC();
        if (f > 1.0f) {
            f = 2.0f - f;
        }
        return f;
    }

    @Override
    public float CIIRHCHHHOHHCOOOHCCORRRRIIIIRC() {
        long l = System.nanoTime() - this.start;
        double d = (double)l / (double)this.COICHRCHCCORROIHCHIRORIIRCHIIH;
        d *= 2.0;
        if ((d += this.IOOOIOOIIRRORORCOCHRCCOOOIRORC) > 1.0 && this.CCORCRIOCCRRHOCCRIOHCCCHCHROOR) {
            return 1.0f;
        }
        if (d > 2.0) {
            return 2.0f;
        }
        return (float)d;
    }
}

