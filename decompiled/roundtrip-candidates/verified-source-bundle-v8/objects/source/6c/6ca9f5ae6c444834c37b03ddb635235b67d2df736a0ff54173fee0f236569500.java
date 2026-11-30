/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonElement;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.webosr.javascript.CallbackJS;
import org.jetbrains.annotations.Nullable;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static int ICICOCICIORHHHIICCCOCHHRCIIROR;
    public static int HICICRRHHCHORORRIHIOCRHORCHOOI;
    private static float IOIORCCCHICHIIRIOCCOHRCRORCIOO;
    private static float HCCIICROHRCCOORRIOCRHIRIRHIRIO;
    private static float RIRIRIHOHOOOOIRCICHORIOOIOOHIC;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @CallbackJS(value="setMapDimensions")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Integer n, Integer n2) {
        ICICOCICIORHHHIICCCOCHHRCIIROR = n;
        HICICRRHHCHORORRIHIOCRHORCHOOI = n2;
    }

    @CallbackJS(value="mapDrag")
    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Integer n, Integer n2) {
        if (n != null) {
            HCCIICROHRCCOORRIOCRHIRIRHIRIO += (float)n.intValue();
        }
        if (n2 != null) {
            RIRIRIHOHOOOOIRCICHORIOOIOOHIC += (float)n2.intValue();
        }
    }

    @CallbackJS(value="mapZoomBy")
    public static void CROHOCIHCIORCIRRCHOHHRORIOHRHH(Integer n) {
        float f = 0.25f;
        if (n != null && n > 0) {
            IOIORCCCHICHIIRIOCCOHRCRORCIOO -= f;
        } else if (n != null && n < 0) {
            IOIORCCCHICHIIRIOCCOHRCRORCIOO += f;
        }
        if (IOIORCCCHICHIIRIOCCOHRCRORCIOO < -1.75f) {
            IOIORCCCHICHIIRIOCCOHRCRORCIOO = -1.75f;
        }
        if (IOIORCCCHICHIIRIOCCOHRCRORCIOO > 20.0f) {
            IOIORCCCHICHIIRIOCCOHRCRORCIOO = 20.0f;
        }
    }

    public static float getZoom() {
        return IOIORCCCHICHIIRIOCCOHRCRORCIOO;
    }

    public static float CIRROHIOICOIIHIRHRHRHRIOCHCRCR() {
        return HCCIICROHRCCOORRIOCRHIRIRHIRIO;
    }

    public static float IIHCROHIIRRHIIICHOHCOCIHROCHHI() {
        return RIRIRIHOHOOOOIRCICHORIOOIOOHIC;
    }

    @CallbackJS(value="resetMapInteraction")
    public static void IIIRRIRCICRCICCIOHICICHRIRRICH() {
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OIIHCHHCORRCOOCCHCRHCHCCHRIIIH(3.0f);
    }

    @CallbackJS(value="resetMapInteractionZoom")
    public static void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Float f) {
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OIIHCHHCORRCOOCCHCRHCHCCHRIIIH(f == null ? 3.0f : f.floatValue());
    }

    private static void OIIHCHHCORRCOOCCHCRHCHCCHRIIIH(float f) {
        HCCIICROHRCCOORRIOCRHIRIRHIRIO = 0.0f;
        RIRIRIHOHOOOOIRCICHORIOOIOOHIC = 0.0f;
        IOIORCCCHICHIIRIOCCOHRCRORCIOO = f;
    }

    @CallbackJS(value="showMap")
    public static String IIRHHOHORHRORORRCIOHROCRRHHHCI() {
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().OIHCHRICHOCRHIIICCHRIOICHOICOR();
        if (!cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isEnabled() || OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() == null) {
            return "false";
        }
        return "true";
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        return null;
    }

    @Override
    public JsonElement provide() {
        return null;
    }

    static {
        IOIORCCCHICHIIRIOCCOHRCRORCIOO = 3.0f;
        HCCIICROHRCCOORRIOCRHIRIRHIRIO = 0.0f;
        RIRIRIHOHOOOOIRCICHORIOOIOOHIC = 0.0f;
    }
}

