/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHRORCOIORCORROCIRORIIOROOCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHRORCOIORCORROCIRORIIOROOCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;
import toxi.math.noise.PerlinNoise;

abstract class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public static final int OHHHOORIHRIRHRCIIORHRHCIRHHORI = 255;
    public static final int IRCCRHHOHIHRHOCCCOCRHOCORIRRRH = 0;
    public static final int RHCRHIIOHHCHCCROIRHOOOCRRHIIOO = 240;
    public static final int CHIRORCCIHCOOCRROCORIIIRHIRCRI = 15;
    public static final int IIRIIRROCCHRIOHCHHRIIIRRIHRCRH = 128;
    public static final int CCCCOIHCCIIORROROIHOHCIRCCCHOH = 64;
    public static final int CHIRCOHOIHIHRRIHRIRICRIOICOIHH = 32;
    public static final int RIIIIHRCRRROCCICRORHOHRCIOCORR = 16;
    public static final int HICORHHRHHHORIIRORIRORICCCHIII = 8;
    public static final int HHIOIIHCRROOHCIRCHHOIHHCRHOOIH = 4;
    public static final int ORORHOHIOICRRICHRHHOHCIOHIHCHI = 2;
    public static final int HHCOROOCHRIIHHOCICRIICHIIOHCRO = 1;
    protected final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOHHIHIRCRCCRIOIIHRHOOCCIIHHH;
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRCRROIHRIIIHRRHRROROCHIIHROOR;
    protected final String IIRHHCCRHHOOCRIRHOHHHHOIIHHICC;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, String string) {
        super();
        this.CIOHHIHIRCRCCRIOIIHRHOOCCIIHHH = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        this.HRCRROIHRIIIHRRHRROROCHIIHROOR = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.IIRHHCCRHHOOCRIRHOHHHHOIIHHICC = string;
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(() -> {
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.isEnabled()) {
                this.updateState();
            }
        });
    }

    public void updateState() {
        this.CIOHHIHIRCRCCRIOIIHRHOOCCIIHHH.HCIHIHRIHCHHHICHRHCROHRHICIOHR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, true);
        if (this.RIHRHOHHHCRIHOCRHIRHRRCRHIROHC()) {
            this.CIOHHIHIRCRCCRIOIIHRHOOCCIIHHH.HCIHIHRIHCHHHICHRHCROHRHICIOHR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIRHHCCRHHOOCRIRHOHHHHOIIHHICC, this, true);
        }
    }

    public com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHRHOCHROIRCOHHCHHOROHRCRHOOOO() {
        return this.HRCRROIHRIIIHRRHRROROCHIIHROOR;
    }

    protected boolean RIHRHOHHHCRIHOCRHIRHRRCRHIROHC() {
        return this.CIOHHIHIRCRCCRIOIIHRHOOCCIIHHH.isEnabled() && this.HRCRROIHRIIIHRRHRROROCHIIHROOR.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() != false;
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2, boolean bl) {
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n, n2, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC), bl);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2, int n3, int n4, @Nullable PerlinNoise perlinNoise) {
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n, n2, n3, n4, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC), perlinNoise);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2, int n3, boolean bl) {
        int n4;
        PerlinNoise perlinNoise = bl ? CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) : null;
        int n5 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHICCIOHICICOHCCRIOIIRCHIROICR();
        if (n5 != (n4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIORROCHCICHCHCIRHRIRHCCCCOII()) && n4 % n5 == 0) {
            int n6 = n4 / n5;
            do {
                CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n6 - 1, n5, n, n2, n3, perlinNoise);
            } while (--n6 > 0);
        } else {
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, 0, n5, n, n2, n3, perlinNoise);
        }
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2, int n3, int n4, int n5, @Nullable PerlinNoise perlinNoise) {
        if ((n5 & 0xFF) == 0) {
            return;
        }
        boolean bl = (n5 & 0xF0) != 0;
        boolean bl2 = (n5 & 0x80) != 0;
        boolean bl3 = (n5 & 0x20) != 0;
        boolean bl4 = (n5 & 0x40) != 0;
        boolean bl5 = (n5 & 0x10) != 0;
        boolean bl6 = !bl4 && (n5 & 8) != 0;
        boolean bl7 = !bl4 && (n5 & 4) != 0;
        boolean bl8 = !bl5 && (n5 & 2) != 0;
        boolean bl9 = !bl5 && (n5 & 1) != 0;
        boolean bl10 = bl6 || bl7 || bl8 || bl9;
        int n6 = Math.max(1, n2 / 16) * n3;
        int n7 = n * n2;
        for (int i = 0; i < n6; ++i) {
            int n8;
            if (bl10) {
                for (n8 = 0; n8 < n6; ++n8) {
                    if (bl6) {
                        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, i, n8, n7, n4, perlinNoise);
                    }
                    if (bl7) {
                        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 - 1 - i, n8, n7, n4, perlinNoise);
                    }
                    if (bl8) {
                        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, i, n2 - 1 - n8, n7, n4, perlinNoise);
                    }
                    if (!bl9) continue;
                    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 - 1 - i, n2 - 1 - n8, n7, n4, perlinNoise);
                }
            }
            if (!bl) continue;
            for (n8 = 0; n8 < n2; ++n8) {
                if (bl2) {
                    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, i, n8, n7, n4, perlinNoise);
                }
                if (bl3) {
                    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 - 1 - i, n8, n7, n4, perlinNoise);
                }
                if (bl4) {
                    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n8, i, n7, n4, perlinNoise);
                }
                if (!bl5) continue;
                CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n8, n2 - 1 - i, n7, n4, perlinNoise);
            }
        }
    }

    private static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2, int n3, int n4, @Nullable PerlinNoise perlinNoise) {
        if (perlinNoise != null) {
            int n5 = n4 >> 16 & 0xFF;
            int n6 = n4 >> 8 & 0xFF;
            int n7 = n4 & 0xFF;
            float f = 0.4f + perlinNoise.noise((float)n / 8.0f, (float)n2 / 8.0f);
            n5 = (int)((float)n5 * f);
            n6 = (int)((float)n6 * f);
            n7 = (int)((float)n7 * f);
            n4 = n4 & 0xFF000000 | ((n5 > 255 ? 255 : n5) & 0xFF) << 16 | ((n6 > 255 ? 255 : n6) & 0xFF) << 8 | (n7 > 255 ? 255 : n7) & 0xFF;
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(n, n2 + n3, n4);
    }

    public static PerlinNoise CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        PerlinNoise perlinNoise = new PerlinNoise();
        perlinNoise.noiseSeed(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.name().hashCode());
        return perlinNoise;
    }

    public static int HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH(int n) {
        return (n = (int)((double)n / 0.9)) > 255 ? 255 : n;
    }

    public static int ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2;
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HCCCHHRHRCCRHROICCCIHHRIOOORRC().HCIHIHRIHCHHHICHRHCROHRHICIOHR().IIORHRROROIOCHHRHRHCHCRCCIOCOR().orElse(null);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
            return 240;
        }
        String string = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHIIIOOCORIHIHRHHHOROCIIHHIHOR();
        String string2 = string.toLowerCase(Locale.ROOT);
        if (string2.contains("ctm/") && (string2.contains("optifine") || string2.contains("mcpatcher")) && (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.IIHOCIRIHHRRCOOOIHICOCRICICHRC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.name()).orElse(null)) != null && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.RRRHOOHHCCRHIIROCCHOOHOIHRCHCI(string)) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.COHIHHOHRHHOOIIOHIIIIOCCCIROOC(string);
            int n = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CHHRRRCCHHRIHROIRIORCIHHIROHOH(string);
            return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3, n);
        }
        return 240;
    }

    public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n) {
        switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            case CTM: 
            case OVERLAY_CTM: {
                return switch (n) {
                    case 0 -> 240;
                    case 1 -> 208;
                    case 2 -> 80;
                    case 3 -> 112;
                    case 4 -> 193;
                    case 5 -> 98;
                    case 6 -> 133;
                    case 7 -> 67;
                    case 8 -> 11;
                    case 9 -> 14;
                    case 10 -> 5;
                    case 11 -> 3;
                    case 12 -> 224;
                    case 13 -> 192;
                    case 14 -> 64;
                    case 15 -> 96;
                    case 16 -> 148;
                    case 17 -> 56;
                    case 18 -> 28;
                    case 19 -> 42;
                    case 20 -> 7;
                    case 21 -> 13;
                    case 22 -> 12;
                    case 23 -> 10;
                    case 24 -> 160;
                    case 25 -> 128;
                    case 27 -> 32;
                    case 28 -> 132;
                    case 29 -> 65;
                    case 30 -> 129;
                    case 31 -> 66;
                    case 32 -> 1;
                    case 33 -> 2;
                    case 34 -> 9;
                    case 35 -> 6;
                    case 36 -> 176;
                    case 37 -> 144;
                    case 38 -> 16;
                    case 39 -> 48;
                    case 40 -> 24;
                    case 41 -> 34;
                    case 42 -> 20;
                    case 43 -> 40;
                    case 44 -> 4;
                    case 45 -> 8;
                    case 46 -> 15;
                    default -> 0;
                };
            }
            case CTM_COMPACT: {
                return switch (n) {
                    case 0 -> 240;
                    case 1 -> 0;
                    case 2 -> 160;
                    case 3 -> 80;
                    case 4 -> 15;
                    default -> 0;
                };
            }
            case HORIZONTAL: {
                return switch (n) {
                    case 0 -> 208;
                    case 1 -> 80;
                    case 2 -> 112;
                    case 3 -> 240;
                    default -> 0;
                };
            }
            case VERTICAL: {
                return switch (n) {
                    case 0 -> 176;
                    case 1 -> 160;
                    case 2 -> 224;
                    case 3 -> 240;
                    default -> 0;
                };
            }
            case HORIZONTAL_VERTICAL: {
                return switch (n) {
                    case 0 -> 208;
                    case 1 -> 80;
                    case 2 -> 112;
                    case 3 -> 240;
                    case 4 -> 176;
                    case 5 -> 160;
                    case 6 -> 224;
                    default -> 0;
                };
            }
            case VERTICAL_HORIZONTAL: {
                return switch (n) {
                    case 0 -> 176;
                    case 1 -> 160;
                    case 2 -> 224;
                    case 3 -> 240;
                    case 4 -> 208;
                    case 5 -> 80;
                    case 6 -> 112;
                    default -> 0;
                };
            }
            case OVERLAY: {
                return switch (n) {
                    case 0 -> 1;
                    case 1 -> 16;
                    case 2 -> 2;
                    case 3 -> 48;
                    case 4 -> 144;
                    case 5 -> 176;
                    case 6 -> 208;
                    case 7 -> 32;
                    case 8 -> 240;
                    case 9 -> 128;
                    case 10 -> 96;
                    case 11 -> 192;
                    case 12 -> 112;
                    case 13 -> 224;
                    case 14 -> 4;
                    case 15 -> 64;
                    case 16 -> 8;
                    default -> 0;
                };
            }
        }
        return 240;
    }
}

