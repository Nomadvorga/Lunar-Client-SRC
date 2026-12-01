/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import lombok.Generated;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR {
    private static final int OHOHRORHOIHRORIRRIIIIRHICIOIHI = 60000;
    private static final int IOOOHOIOCOHIRHIOORCHHRRCCIRIRO = 15000;
    private static final long RHOHIRCRIRCHOHHOORIOCIOHHOCRHI = 60000000000L;
    private static final long RICORCRHRROHRRRHHRIHIRIHORIHCH = 15000000000L;
    private int HRRHCHHRHCHORROOHOHOOCRICHCORR = 0;
    private long RCOROOIIIIOHCHRHCRCOHCICCOCOHR;

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
        this.OHIROHOCHOCIRRRRRRIOIOIHIOCRRI();
    }

    public void OHIROHOCHOCIRRRRRRIOIOIHIOCRRI() {
        this.RCOROOIIIIOHCHRHCRCOHCICCOCOHR = System.nanoTime();
    }

    public boolean HOCOROROOHOOCRHOROHHCIOOHIIIRO(long l) {
        return l - this.RCOROOIIIIOHCHRHCRCOHCICCOCOHR >= 60000000000L;
    }

    public float HHCRICOHICCHRIORHROHRICHRCRRCH(long l) {
        long l2 = l - this.RCOROOIIIIOHCHRHCRCOHCICCOCOHR;
        if (l2 > 60000000000L) {
            return 1.0f;
        }
        if (l2 < 15000000000L) {
            return 0.0f;
        }
        float f = (int)(l2 / 1000000L);
        return f / 45000.0f;
    }

    @Generated
    public void CHCIICCOIIOCHRRIIRCRCIOORRIOOH(int n) {
        this.HRRHCHHRHCHORROOHOHOOCRICHCORR = n;
    }

    @Generated
    public int OHRCHRIIIRRIRRIROHICHCIOIROHIO() {
        return this.HRRHCHHRHCHORROOHOHOOCRICHCORR;
    }
}

