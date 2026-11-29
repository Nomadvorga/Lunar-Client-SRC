/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.floats.FloatFloatPair
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CICIOCIOOCROCIORCRHOHHRRIOOHHI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.floats.FloatFloatPair;
import java.util.Collection;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static final int CIRCRIRCRRHCRHIICCRRCHRIHHIROO = 16;
    @NotNull
    private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CICIOCIOOCROCIORCRHOHHRRIOOHHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCRRORIRIIIRCRCHHHRICRRRHIIHHH;
    private final String RIRIOIIOIORHOOHIIRHROCROOHOIRR;
    private long count;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@NotNull com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CICIOCIOOCROCIORCRHOHHRRIOOHHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.CCRRORIRIIIRCRCHHHRICRRRHIIHHH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.RIRIOIIOIORHOOHIIRHROCROOHOIRR = this.CCRRORIRIIIRCRCHHHRICRRRHIIHHH.toString();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, float f, float f2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, boolean bl) {
        float f3;
        float f4;
        float f5;
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
        block7: {
            String string;
            float f6;
            float f7;
            block9: {
                block8: {
                    iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO();
                    f5 = f;
                    f4 = f2;
                    f3 = 2.0f;
                    if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE) break block7;
                    int n = 8;
                    float f8 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.HRORHRCOCCRRRCOOCICOOIIHHOIORO();
                    float f9 = f8 / 2.0f;
                    f7 = f;
                    f6 = f2 + 16.0f;
                    String string2 = string = bl ? this.RIRIOIIOIORHOOHIIRHROCROOHOIRR : this.count + " " + this.RIRIOIIOIORHOOHIIRHROCROOHOIRR;
                    if (!bl) break block8;
                    switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                        case BOTTOM: {
                            f5 = f + iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getStringWidth(string) / 2.0f - 8.0f;
                            break block9;
                        }
                        case TOP: {
                            f5 = f + iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getStringWidth(string) / 2.0f - 8.0f;
                            f4 = f2 + f8;
                            f6 = f2;
                            break block9;
                        }
                        case LEFT: {
                            f5 = f + iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getStringWidth(string) + f3;
                            f6 = f2 + 8.0f - f9;
                            break block9;
                        }
                        case RIGHT: {
                            f7 = f + 16.0f + f3;
                            f6 = f2 + 8.0f - f9;
                            break block9;
                        }
                        default: {
                            throw new IllegalStateException("Unknown text side " + String.valueOf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
                        }
                    }
                }
                f7 = f + 1.0f;
                f6 = f2 + 1.0f;
            }
            iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f3 + f7, f3 + f6, -1, false);
        }
        if (bl) {
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cOCIOCRRHIIRIROIHICIROOIIHCHIR -> {
                cOCIOCRRHIIRIROIHICIROOIIHCHIR.HOOHCIRIHIHIHRHOROHORROHCOROOC();
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIHOHIIRHHRROORIIRORHIOHHRCRO().IIHCIIRRHOOIHIROOCHOHROHIOCRIH();
            });
            hRIIORRRCCIIHRRIOHOHHIHROCIOHI.bridge$renderItemAndEffectIntoGUI(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, this.CCRRORIRIIIRCRCHHHRICRRRHIIHHH.CRIHHRIRHCOORRCIHRCOROOORHHRHC(), (int)(f3 + f5 - 1.0f), (int)(f3 + f4 - 1.0f));
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cOCIOCRRHIIRIROIHICIROOIIHCHIR -> {
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIHOHIIRHHRROORIIRORHIOHHRCRO().ROCIRHRCCIRCOIIIHOOOICCCRCCIHI();
                cOCIOCRRHIIRIROIHICIROOIIHCHIR.HICHRCIIIRIHIHRICIOIRRHCRHCIHI();
                cOCIOCRRHIIRIROIHICIROOIIHCHIR.RICOCIIRRROHRICORHORRCIHIOIHRI();
            });
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, iCOIIRIRRICCHHCCHRIHCHIROCOOHO, (int)(f3 + f5 - 1.0f), (int)(f3 + f4 - 1.0f));
        }
    }

    public FloatFloatPair CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, boolean bl) {
        float f;
        float f2;
        float f3 = 2.0f;
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE) {
            return bl ? FloatFloatPair.of((float)(16.0f + f3 * 2.0f), (float)(16.0f + f3 * 2.0f)) : FloatFloatPair.of((float)0.0f, (float)0.0f);
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO();
        String string = bl ? this.RIRIOIIOIORHOOHIIRHROCROOHOIRR : this.count + " " + this.RIRIOIIOIORHOOHIIRHROCROOHOIRR;
        float f4 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.HRORHRCOCCRRRCOOCICOOIIHHOIORO();
        float f5 = f2 = bl ? 16.0f + f3 : 0.0f;
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.LEFT || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIGHT) {
            if (bl) {
                f2 += f3;
            }
            f2 += iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getStringWidth(string);
            f = bl ? 16.0f : f4;
        } else {
            f2 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getStringWidth(string);
            f = bl ? 16.0f + f4 : f4;
        }
        return FloatFloatPair.of((float)(f2 + f3 * 2.0f), (float)(f + f3 * 2.0f));
    }

    public void HICOROIRRCIOHORRHIRCOCHHIOCIIH() {
        this.count = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, int n, int n2) {
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.translate(0.0, 0.0, 500.0);
        int n3 = this.count == 0L ? -65536 : -1;
        String string = String.valueOf(this.count);
        iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, (float)(n + 19 - 2) - iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getStringWidth(string), (float)(n2 + 6 + 3), n3, true);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
    }

    private long HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return 0L;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getInventory();
        return Stream.of(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getMainInventory(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getArmorInventory(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getOffhandInventory()).flatMap(Collection::stream).filter(rHRIIIOICIOOICOHOIHHIIRORHORIR -> rHRIIIOICIOOICOHOIHHIIRORHORIR != null && this.CCRRORIRIIIRCRCHHHRICRRRHIIHHH.RRHICHRIRRRCORIIIOICHIOIROCCRO((RHRIIIOICIOOICOHOIHHIIRORHORIR)rHRIIIOICIOOICOHOIHHIIRORHORIR)).mapToLong(RHRIIIOICIOOICOHOIHHIIRORHORIR::bridge$getStackSize).sum();
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
    {
        NONE("none"),
        TOP("top"),
        BOTTOM("bottom"),
        LEFT("left"),
        RIGHT("right");

        private final String id;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
            this.id = string2;
        }

        @Override
        public String id() {
            return this.id;
        }

        static {
        }
    }
}

