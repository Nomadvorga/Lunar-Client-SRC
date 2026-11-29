/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import java.util.BitSet;
import java.util.concurrent.ThreadLocalRandom;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH
implements ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    private final BitSet RORIOCCIRHROHHIOIROHHHOICIOORR = new BitSet(64);
    private long CHRIOCCCIRHOIRHCOIIOICCCIOOICI = System.nanoTime();
    private int count = 0;

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, float f, int n, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        long l = System.nanoTime();
        while (l - this.CHRIOCCCIRHOIRHCOIIOICCCIOOICI > 10000000L) {
            this.IICHRIRHIORHCCRIRHICCRHICRRCRC();
            if (this.count < 64) {
                int n2 = ThreadLocalRandom.current().nextInt(2) + 3;
                if (this.RORIOCCIRHROHHIOIROHHHOICIOORR.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(n2, 7))) {
                    while (this.RORIOCCIRHROHHIOIROHHHOICIOORR.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(n2 = ThreadLocalRandom.current().nextInt(8), 7))) {
                    }
                }
                this.RORIOCCIRHROHHIOIROHHHOICIOORR.set(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(n2, 7));
                ++this.count;
            }
            this.CHRIOCCCIRHOIRHCOIIOICCCIOOICI += 10000000L;
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getWidth() / 8.0f, hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getHeight() / 8.0f, 1.0f);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(0.0f, 0.0f, 180.0f);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.translate(-8.0, -8.0, 0.0);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, n);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, int n) {
        for (int i = 0; i < 8; ++i) {
            for (int j = 0; j < 8; ++j) {
                if (!this.RORIOCCIRHROHHIOIROHHHOICIOORR.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i, j))) continue;
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, i, j, 1.0f, 1.0f, n);
            }
        }
    }

    private void IICHRIRHIORHCCRIRHICCRHICRRCRC() {
        for (int i = 0; i < 8; ++i) {
            for (int j = 0; j < 8; ++j) {
                boolean bl;
                boolean bl2;
                boolean bl3 = this.RORIOCCIRHROHHIOIROHHHOICIOORR.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i, j));
                if (!bl3) continue;
                boolean bl4 = bl2 = j == 0;
                if (bl2) continue;
                boolean bl5 = this.RORIOCCIRHROHHIOIROHHHOICIOORR.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i, j - 1));
                if (!bl5) {
                    this.RORIOCCIRHROHHIOIROHHHOICIOORR.set(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i, j - 1));
                    this.RORIOCCIRHROHHIOIROHHHOICIOORR.clear(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i, j));
                    continue;
                }
                if (i > 0 && !(bl = this.RORIOCCIRHROHHIOIROHHHOICIOORR.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i - 1, j - 1)))) {
                    this.RORIOCCIRHROHHIOIROHHHOICIOORR.set(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i - 1, j - 1));
                    this.RORIOCCIRHROHHIOIROHHHOICIOORR.clear(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i, j));
                    continue;
                }
                if (i >= 7 || (bl = this.RORIOCCIRHROHHIOIROHHHOICIOORR.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i + 1, j - 1)))) continue;
                this.RORIOCCIRHROHHIOIROHHHOICIOORR.set(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i + 1, j - 1));
                this.RORIOCCIRHROHHIOIROHHHOICIOORR.clear(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getIndex(i, j));
            }
        }
    }

    private static int getIndex(int n, int n2) {
        return n2 * 8 + n;
    }
}

