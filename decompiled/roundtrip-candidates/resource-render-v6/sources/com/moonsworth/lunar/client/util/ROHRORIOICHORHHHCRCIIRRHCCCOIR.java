/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.StringUtils
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.util.COCOIIIHIRCIHIRRROHHRIRIHHOOCR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.Color;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import lombok.Generated;
import net.kyori.adventure.text.format.NamedTextColor;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public final class ROHRORIOICHORHHHCRCIIRRHCCCOIR {
    public static final List<NamedTextColor> IIHROOCRRIHRROCHROICHIRIRHHIIO = Collections.unmodifiableList(Arrays.asList(NamedTextColor.BLACK, NamedTextColor.DARK_BLUE, NamedTextColor.DARK_GREEN, NamedTextColor.DARK_AQUA, NamedTextColor.DARK_RED, NamedTextColor.DARK_PURPLE, NamedTextColor.GOLD, NamedTextColor.GRAY, NamedTextColor.DARK_GRAY, NamedTextColor.BLUE, NamedTextColor.GREEN, NamedTextColor.AQUA, NamedTextColor.RED, NamedTextColor.LIGHT_PURPLE, NamedTextColor.YELLOW, NamedTextColor.WHITE));
    public static final int IROHHCHRRCIHHRRRCHIORHHICRIIRO = -1;
    public static final int COOIRCRHRRHRICCOHIHHOOOHOCRHII = -16777216;
    private static final int HICHCHCRHRIIRCOCHCIIOROORCIHCH = 24;
    private static final int RORRROHIHRCIOCOICOHHOCIHCRORCH = 16;
    private static final int HOROICRRIHORRCRHCHCHIOHCOHOHHC = 8;
    private static final int HHIOIHOIOOIHROORCRCRCICIHOOHHH = 255;
    public static final int CIORRCOCROIICRHOCOHOHOIHIIOCRR = -1;
    public static final int IHOOHOIRRCIIIRCCIHHCHOHHRHHOOO = -16777216;
    public static final int OOHHHCRHRRICORCOCICHRROIIHIHOO = 0;
    private static final float OIRHORCRIOHRHIIRCIRHCHOHICHORR = 0.003921569f;
    private static final float HOIICCHICIRRIHOICROOCCHOOCIHHI = 255.0f;

    public static int RICOCIIRRROHRICORHORRCIHIOIHRI(int n) {
        return n >> 16 & 0xFF;
    }

    public static int ORCIOOIIHRRRHRHOHIROHIIOROIOIO(int n) {
        return n >> 8 & 0xFF;
    }

    public static int HHRIHRRCCRRRIHRIORCORHIHRICORR(int n) {
        return n & 0xFF;
    }

    public static int OIIRHIIOIORCIRIOHCHIOOICRHRHIR(int n) {
        return n >> 24 & 0xFF;
    }

    public static float ROORHCRRCIICRHORCCCCHHHRCRRIOC(int n) {
        return (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n) * 0.003921569f;
    }

    public static float RHCCHHOHOIRRORIHCOOCHOCORRCHIO(int n) {
        return (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n) * 0.003921569f;
    }

    public static float OHICIIOCRCHRIHIICOHHRRRHRICCHO(int n) {
        return (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n) * 0.003921569f;
    }

    public static float HOOHCIRIHIHIHRHOROHORROHCOROOC(int n) {
        return (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(n) * 0.003921569f;
    }

    public static int HHIICHROIRHHCIRCIIOCOOHICCRIOC(int n, int n2, int n3, int n4) {
        return (n4 & 0xFF) << 24 | (n & 0xFF) << 16 | (n2 & 0xFF) << 8 | n3 & 0xFF;
    }

    public static int CCIHRCIHIIRIRCCRORROORHRRRICCC(float f, float f2, float f3, float f4) {
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHIICHROIRHHCIRCIIOCOOHICCRIOC((int)(f * 255.0f + 0.5f), (int)(f2 * 255.0f + 0.5f), (int)(f3 * 255.0f + 0.5f), (int)(f4 * 255.0f + 0.5f));
    }

    public static int CORCRIRHROCICICHRHCIRCIHRHCIIO(int n, int n2, int n3) {
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHIICHROIRHHCIRCIIOCOOHICCRIOC(n, n2, n3, 255);
    }

    public static int OCOIRIOIHHHOOIRICRIOCRORIIOROI(float f, float f2, float f3) {
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(f, f2, f3, 1.0f);
    }

    public static int CHHOCHRCRRORIOIHOOCCCHIHRIHROC(int n, int n2) {
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(n) < n2 ? ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORHCIRRHIIIOHOCOOIOIRORIOCCICR(n, n2) : n;
    }

    public static float[] HICHRCIIIRIHIHRICIOIRRHCRHCIHI(int n) {
        return new float[]{(float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n) * 0.003921569f, (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n) * 0.003921569f, (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n) * 0.003921569f};
    }

    public static float[] IIICCCCHIRHRCIOIHHOOIHOICHCRRI(int n) {
        return new float[]{(float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n) * 0.003921569f, (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n) * 0.003921569f, (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n) * 0.003921569f, (float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(n) * 0.003921569f};
    }

    public static int RCOHCIHCCCHCRORRCRIIIRHRRHORIR(int n) {
        return n & 0xFF000000 | ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n) << 16 | ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n) << 8 | ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n);
    }

    public static int ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int n, float f) {
        if (f == 1.0f) {
            return n;
        }
        int n2 = (int)((float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(n) * f);
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORHCIRRHIIIOHOCOOIOIRORIOCCICR(n, COCOIIIHIRCIHIRRROHHRIRIHHOOCR.CICIOCIOOCROCIORCRHOHHRRIOOHHI(n2, 0, 255));
    }

    public static int ORHCIRRHIIIOHOCOOIOIRORIOCCICR(int n, int n2) {
        return n2 << 24 | n & 0xFFFFFF;
    }

    public static int RHOOCIRCIOICHIOOOCHOIHRRROIIOC(int n, int n2) {
        if (n2 == -1) {
            return n;
        }
        if (n == -1) {
            return n2;
        }
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHIICHROIRHHCIRCIIOCOOHICCRIOC(ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRRHHRIRCHOHIRORRCRCHIROOHCHRO(ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n2)), ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRRHHRIRCHOHIRORRCRCHIROOHCHRO(ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n2)), ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRRHHRIRCHOHIRORRCRCHIROOHCHRO(ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n2)), ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRRHHRIRCHOHIRORRCRCHIROOHCHRO(ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(n2)));
    }

    private static int RRRHHRIRCHOHIRORRCRCHIROOHCHRO(int n, int n2) {
        return n * n2 / 255;
    }

    public static int[] HOICCCCOIRIRROHOIIRIICOICROOIO(int n) {
        return new int[]{ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n)};
    }

    public static int[] HHHICCOCCOHIICCHRIHIOOOHHHROHH(int n) {
        return new int[]{ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n), ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(n)};
    }

    public static int RRIOICOHOICCOHCIIORRHRIIHIOHRH(int n) {
        return (n & 0xFCFCFC) >> 2 | n & 0xFF000000;
    }

    public static int HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(int n, int n2) {
        int n3 = (n >> 16 & 0xFF) * n2 / 255;
        int n4 = (n >> 8 & 0xFF) * n2 / 255;
        int n5 = (n & 0xFF) * n2 / 255;
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6) {
            return 0xFF000000 | n3 << 16 | n4 << 8 | n5;
        }
        return 0xFF000000 | n5 << 16 | n4 << 8 | n3;
    }

    public static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, int n2, float f) {
        float f2 = 1.0f - f;
        int n3 = (int)((float)(n >> 16 & 0xFF) * f + (float)(n2 >> 16 & 0xFF) * f2);
        int n4 = (int)((float)(n >> 8 & 0xFF) * f + (float)(n2 >> 8 & 0xFF) * f2);
        int n5 = (int)((float)(n & 0xFF) * f + (float)(n2 & 0xFF) * f2);
        return 0xFF000000 | n3 << 16 | n4 << 8 | n5;
    }

    public static int HCCROCCCIOOCIORICICOICCCCIIIOI(int n, int n2) {
        float f = ROHRORIOICHORHHHCRCIIRRHCCCOIR.HOOHCIRIHIHIHRHOROHORROHCOROOC(n);
        float f2 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.ROORHCRRCIICRHORCCCCHHHRCRRIOC(n);
        float f3 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RHCCHHOHOIRRORIHCOOCHOCORRCHIO(n);
        float f4 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICIIOCRCHRIHIICOHHRRRHRICCHO(n);
        float f5 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.HOOHCIRIHIHIHRHOROHORROHCOROOC(n2);
        float f6 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.ROORHCRRCIICRHORCCCCHHHRCRRIOC(n2);
        float f7 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RHCCHHOHOIRRORIHCOOCHOCORRCHIO(n2);
        float f8 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICIIOCRCHRIHIICOHHRRRHRICCHO(n2);
        float f9 = 1.0f - f5;
        float f10 = f5 + f * f9;
        if (f10 == 0.0f) {
            return 0;
        }
        int n3 = (int)((f6 * f5 + f2 * f * f9) / f10 * 255.0f);
        int n4 = (int)((f7 * f5 + f3 * f * f9) / f10 * 255.0f);
        int n5 = (int)((f8 * f5 + f4 * f * f9) / f10 * 255.0f);
        return (int)(f10 * 255.0f) << 24 | n3 << 16 | n4 << 8 | n5;
    }

    @Nullable
    public static NamedTextColor ICOIIRIRRICCHHCCHRIHCHIROCOOHO(char c) {
        return switch (c) {
            case '0' -> NamedTextColor.BLACK;
            case '1' -> NamedTextColor.DARK_BLUE;
            case '2' -> NamedTextColor.DARK_GREEN;
            case '3' -> NamedTextColor.DARK_AQUA;
            case '4' -> NamedTextColor.DARK_RED;
            case '5' -> NamedTextColor.DARK_PURPLE;
            case '6' -> NamedTextColor.GOLD;
            case '7' -> NamedTextColor.GRAY;
            case '8' -> NamedTextColor.DARK_GRAY;
            case '9' -> NamedTextColor.BLUE;
            case 'a' -> NamedTextColor.GREEN;
            case 'b' -> NamedTextColor.AQUA;
            case 'c' -> NamedTextColor.RED;
            case 'd' -> NamedTextColor.LIGHT_PURPLE;
            case 'e' -> NamedTextColor.YELLOW;
            case 'f' -> NamedTextColor.WHITE;
            default -> null;
        };
    }

    public static int CCIHRCIHIIRIRCCRORROORHRRRICCC(float f, float f2, float f3) {
        int n;
        int n2;
        int n3;
        if (f2 == 0.0f) {
            n2 = n3 = (int)(f3 * 255.0f + 0.5f);
            n = n3;
        } else {
            float f4 = (f - (float)Math.floor(f)) * 6.0f;
            float f5 = f4 - (float)Math.floor(f4);
            float f6 = f3 * (1.0f - f2);
            float f7 = f3 * (1.0f - f2 * f5);
            float f8 = f3 * (1.0f - f2 * (1.0f - f5));
            switch ((int)f4) {
                case 0: {
                    n = (int)(f3 * 255.0f + 0.5f);
                    n2 = (int)(f8 * 255.0f + 0.5f);
                    n3 = (int)(f6 * 255.0f + 0.5f);
                    break;
                }
                case 1: {
                    n = (int)(f7 * 255.0f + 0.5f);
                    n2 = (int)(f3 * 255.0f + 0.5f);
                    n3 = (int)(f6 * 255.0f + 0.5f);
                    break;
                }
                case 2: {
                    n = (int)(f6 * 255.0f + 0.5f);
                    n2 = (int)(f3 * 255.0f + 0.5f);
                    n3 = (int)(f8 * 255.0f + 0.5f);
                    break;
                }
                case 3: {
                    n = (int)(f6 * 255.0f + 0.5f);
                    n2 = (int)(f7 * 255.0f + 0.5f);
                    n3 = (int)(f3 * 255.0f + 0.5f);
                    break;
                }
                case 4: {
                    n = (int)(f8 * 255.0f + 0.5f);
                    n2 = (int)(f6 * 255.0f + 0.5f);
                    n3 = (int)(f3 * 255.0f + 0.5f);
                    break;
                }
                case 5: {
                    n = (int)(f3 * 255.0f + 0.5f);
                    n2 = (int)(f6 * 255.0f + 0.5f);
                    n3 = (int)(f7 * 255.0f + 0.5f);
                    break;
                }
                default: {
                    n = 0;
                    n2 = 0;
                    n3 = 0;
                }
            }
        }
        return 0xFF000000 | n << 16 | n2 << 8 | n3;
    }

    public static float[] ORROHCOIIRHIHRRRICICIHOOCIOIRO(int n, int n2, int n3) {
        float f;
        int n4;
        float[] fArray = new float[3];
        int n5 = Math.max(n, n2);
        if (n3 > n5) {
            n5 = n3;
        }
        if (n3 < (n4 = Math.min(n, n2))) {
            n4 = n3;
        }
        float f2 = (float)n5 * 0.003921569f;
        float f3 = n5 != 0 ? (float)(n5 - n4) / (float)n5 : 0.0f;
        if (f3 == 0.0f) {
            f = 0.0f;
        } else {
            float f4 = (float)(n5 - n) / (float)(n5 - n4);
            float f5 = (float)(n5 - n2) / (float)(n5 - n4);
            float f6 = (float)(n5 - n3) / (float)(n5 - n4);
            f = n == n5 ? f6 - f5 : (n2 == n5 ? 2.0f + f4 - f6 : 4.0f + f5 - f4);
            if ((f /= 6.0f) < 0.0f) {
                f += 1.0f;
            }
        }
        fArray[0] = f;
        fArray[1] = f3;
        fArray[2] = f2;
        return fArray;
    }

    public static int OIHOROOROHORHIOHOIRIRCOROIOOCO(String object) {
        if (((String)object).startsWith("#")) {
            object = ((String)object).substring(1);
        } else if (((String)object).startsWith("0x") || ((String)object).startsWith("0X")) {
            object = ((String)object).substring(2);
        }
        if (((String)object).length() == 6) {
            object = "FF" + (String)object;
        } else if (((String)object).length() != 8) {
            throw new IllegalArgumentException("Invalid hex string: " + (String)object);
        }
        return (int)Long.parseLong((String)object, 16);
    }

    public static String OHICCRROROHOORIOHHOIHIHHIRCOHC(int n, boolean bl) {
        return "#" + StringUtils.leftPad((String)Integer.toHexString(bl ? n : n & 0xFFFFFF), (int)(bl ? 8 : 6), (String)"0").toUpperCase(Locale.ROOT);
    }

    public static int HRIIORRRCCIIHRRIOHOHHIHROCIOHI(int n, float f) {
        int n2 = (int)((float)ROHRORIOICHORHHHCRCIIRRHCCCOIR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR(n) * f);
        n2 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.CICIOCIOOCROCIORCRHOHHRRIOOHHI(n2, 0, 255);
        return n2 << 24 | n & 0xFFFFFF;
    }

    public static int OOOIOHCCCRHHIIRHHIORRIOIRORICO(int n, float f) {
        if (f >= 1.0f) {
            return n;
        }
        if (f <= 0.0f) {
            return n & 0xFF000000;
        }
        int n2 = (int)((float)(n >> 16 & 0xFF) * f);
        int n3 = (int)((float)(n >> 8 & 0xFF) * f);
        int n4 = (int)((float)(n & 0xFF) * f);
        return n & 0xFF000000 | n2 << 16 | n3 << 8 | n4;
    }

    public static int HHIICHROIRHHCIRCIIOCOOHICCRIOC(float f, float f2, float f3) {
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(f, f2, f3, 0);
    }

    public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3, int n) {
        Color color = Color.getHSBColor(f, f2, f3);
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORHCIRRHIIIOHOCOOIOIRORIOCCICR(color.getRGB(), n);
    }

    public static int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n, int n2, float f) {
        float f2 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.ROORHCRRCIICRHORCCCCHHHRCRRIOC(n);
        float f3 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RHCCHHOHOIRRORIHCOOCHOCORRCHIO(n);
        float f4 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICIIOCRCHRIHIICOHHRRRHRICCHO(n);
        float f5 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.HOOHCIRIHIHIHRHOROHORROHCOROOC(n);
        float f6 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.ROORHCRRCIICRHORCCCCHHHRCRRIOC(n2);
        float f7 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RHCCHHOHOIRRORIHCOOCHOCORRCHIO(n2);
        float f8 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.OHICIIOCRCHRIHIICOHHRRRHRICCHO(n2);
        float f9 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.HOOHCIRIHIHIHRHOROHORROHCOROOC(n2);
        float f10 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.lerp(f2, f6, f);
        float f11 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.lerp(f3, f7, f);
        float f12 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.lerp(f4, f8, f);
        float f13 = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.lerp(f5, f9, f);
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(f10, f11, f12, f13);
    }

    @Generated
    private ROHRORIOICHORHHHCRCIIRRHCCCOIR() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

