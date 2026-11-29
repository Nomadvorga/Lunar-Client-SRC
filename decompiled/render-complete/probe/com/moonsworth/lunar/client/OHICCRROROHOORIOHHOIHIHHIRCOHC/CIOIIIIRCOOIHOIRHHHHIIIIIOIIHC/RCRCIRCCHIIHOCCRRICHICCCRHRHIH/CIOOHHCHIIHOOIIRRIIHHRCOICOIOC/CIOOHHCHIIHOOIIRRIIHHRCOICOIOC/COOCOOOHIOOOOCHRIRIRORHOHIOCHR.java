/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.util.COCOIIIHIRCIHIRRROHHRIRIHHOOCR;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
implements ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, float f, int n, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        int n2;
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
        float f2 = 5 * Math.round(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getWidth() / hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getHeight());
        float f3 = 5.0f;
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getWidth() / f2, hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getHeight() / f3, 1.0f);
        int n3 = (int)f2;
        int n4 = (int)f3;
        int n5 = n3 * n4;
        int n6 = n2 = (int)Math.ceil((float)n5 * f);
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        while (n2 > 0) {
            int n10 = n6 - n2;
            switch (n9 % 4) {
                case 0: {
                    float f4 = (float)n3 / (float)n5;
                    float f5 = (float)n10 / (float)n5;
                    float f6 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.HRCICCIHHCRCROOIHHCIIHRHOIHOOI((f - f5) / f4, 0.0f, 1.0f);
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, n8, n7, (float)n3 * f6, 1.0f, n);
                    ++n7;
                    --n4;
                    n2 -= n3;
                    break;
                }
                case 1: {
                    float f4 = (float)n4 / (float)n5;
                    float f5 = (float)n10 / (float)n5;
                    float f6 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.HRCICCIHHCRCROOIHHCIIHRHOIHOOI((f - f5) / f4, 0.0f, 1.0f);
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, n8 + n3 - 1, n7, 1.0f, (float)n4 * f6, n);
                    --n3;
                    n2 -= n4;
                    break;
                }
                case 2: {
                    float f4 = (float)n3 / (float)n5;
                    float f5 = (float)n10 / (float)n5;
                    float f6 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.HRCICCIHHCRCROOIHHCIIHRHOIHOOI((f - f5) / f4, 0.0f, 1.0f);
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, n8, n7 + n4 - 1, (float)n3 * f6, 1.0f, n);
                    --n4;
                    n2 -= n3;
                    break;
                }
                case 3: {
                    float f4 = (float)n4 / (float)n5;
                    float f5 = (float)n10 / (float)n5;
                    float f6 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.HRCICCIHHCRCROOIHHCIIHRHOIHOOI((f - f5) / f4, 0.0f, 1.0f);
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, n8, n7, 1.0f, (float)n4 * f6, n);
                    ++n8;
                    --n3;
                    n2 -= n4;
                    break;
                }
            }
            ++n9;
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
    }
}

