/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import java.awt.image.BufferedImage;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final char CHROCIIHOOCCCORIIHRCIORHOIHHCH = '\u00a7';
    private static final Pattern RHHIIOCCIHICIOOIIHIHRHCIIROCRO = Pattern.compile("(?i)\u00a7[0-9A-FR]");
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR RROCHRIRCHHIROROHIOIRRIHRCHCHR;
    private boolean CHOOOOIIRHHROOHICICRRHHOHICICO = false;
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR HOIOOOCRRICOICIRCHORCIHCHHRIRC;
    private boolean HHOHIHOHICRROOHCRCRIOCHRCHOIHR = false;
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR HOCCHHIHIICHOIRIIOROOCHRORCCRI;
    private boolean IRIHCHORHRCRCRORHHRIOOHIOHHIHH = false;
    private final int[] colorCode = new int[32];
    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] COIRORIRRRHRIRCIIRIRCOIIOCRHHC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[256];
    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] HOHORICOOHHCRHIHHIIRRHHHOCHHRI = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[256];
    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] RHRIORCCCIICORHIIOOCCORCHIIHCI = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[256];
    private Function<Float, Integer> OICHHHCOOCIOHRHICCROCROORROHIC = null;
    private boolean shadow = false;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, float f) {
        super(hHHIHHHCCHIORIOORIHOICHOORCOOR, f);
        String string = hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath();
        string = string.substring(string.indexOf(47) + 1, string.indexOf(46));
        this.RROCHRIRCHHIROROHIOIRRIHRCHCHR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", string + "-cfont_bold-" + (int)f);
        this.HOIOOOCRRICOICIRCHORCIHCHHRIRC = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", string + "-cfont_italic-" + (int)f);
        this.HOCCHHIHIICHOIRIIOROOCHRORCCRI = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", string + "-cfont_italic_bold-" + (int)f);
    }

    @Override
    public boolean RCIHRICHIRHCOOIRICRHORCRCCCCHR() {
        if (this.ICHCCOHORRORCHORHIOCIIOIIOCOOR != null) {
            return true;
        }
        super.RCIHRICHIRHCOOIRICRHORCRCCCCHR();
        this.ICOCRHIOICRCHRRORHCOCCOCIIOIIR();
        this.OCIOHCCRRICOHCOOOCHRIORRRHRORR();
        return true;
    }

    public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, double d, double d2, int n, int n2) {
        float f = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, d + 1.0, d2 + 1.0, n2, false);
        return Math.max(f, this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, d, d2, n, false));
    }

    public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, double d, double d2, int n) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, d, d2, n, false);
    }

    public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, double d, double d2, int n, boolean bl) {
        float f = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, d + 1.0, d2 + 1.0, n, true, bl);
        return Math.max(f, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, d, d2, n, false, bl));
    }

    public float ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, int n) {
        return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f, f2, n, false);
    }

    public float HRIIORRRCCIIHRRIOHOHHIHROCIOHI(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, int n) {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f - this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(string) / 2.0f, f2, n);
    }

    public float OOOIOHCCCRHHIIRHHIORRIOIRORICO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, float f, float f2, int n) {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, f - this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(string) / 2.0f, f2, n);
    }

    public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, double d, double d2, Function<Float, Integer> function, boolean bl) {
        this.OICHHHCOOCIOHRHICCROCROORROHIC = function;
        int n = function.apply(Float.valueOf((float)(d + d2)));
        if (bl) {
            this.shadow = true;
            int n2 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(n);
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, d + 1.0, d2 + 1.0, n2, false);
        }
        this.shadow = false;
        float f = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, d, d2, n, false);
        this.OICHHHCOOCIOHRHICCROCROORROHIC = null;
        return f;
    }

    public float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, double d, double d2, int n, boolean bl) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, string, d, d2, n, bl, false);
    }

    public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string, double d, double d2, int n, boolean bl, boolean bl2) {
        Object object;
        d -= 1.0;
        d = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(d);
        d2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(d2);
        if (string == null) {
            return 0.0f;
        }
        if (n == 0x20FFFFFF) {
            n = 0xFFFFFF;
        }
        if ((n & 0xFC000000) == 0) {
            n |= 0xFF000000;
        }
        if (bl) {
            n = (n & 0xFCFCFC) >> 2 | n & 0xFF000000;
        }
        int n2 = n & 0xFF000000;
        double d3 = d;
        this.rendered = new boolean[string.length()];
        this.remaining = string.length();
        d2 *= 2.0;
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.scale(0.5f, 0.5f, 1.0f);
        ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> arrayList = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        HashMap<HHHIHHHCCHIORIOORIHOICHOORCOOR, List> hashMap = new HashMap<HHHIHHHCCHIORIOORIHOICHOORCOOR, List>();
        while (this.remaining >= 0) {
            if (this.remaining == 0) {
                this.remaining = -1;
            }
            int n3 = n | n2;
            d = d3 * 2.0;
            int n4 = string.length();
            HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR2 = this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO;
            object = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
            boolean bl3 = false;
            boolean bl4 = false;
            boolean bl5 = false;
            boolean bl6 = false;
            boolean bl7 = false;
            this.index = 0;
            while (this.index < n4) {
                char c = string.charAt(this.index);
                if (c == '\u00a7' && this.index < n4) {
                    var25_51 = 21;
                    try {
                        var25_51 = "0123456789abcdefklmnor".indexOf(Character.toLowerCase(string.charAt(this.index + 1)));
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    if (var25_51 < 16) {
                        bl4 = false;
                        bl5 = false;
                        bl3 = false;
                        bl7 = false;
                        bl6 = false;
                        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR3 = this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO;
                        object = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
                        if (var25_51 < 0 || var25_51 > 15) {
                            var25_51 = 15;
                        }
                        if (bl) {
                            var25_51 += 16;
                        }
                        n3 = this.colorCode[var25_51] | n2;
                    } else if (var25_51 == 16) {
                        bl3 = true;
                    } else if (var25_51 == 17) {
                        bl4 = true;
                        if (bl5) {
                            HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR4 = this.IRIHCHORHRCRCRORHHRIOOHIOHHIHH ? this.HOCCHHIHIICHOIRIIOROOCHRORCCRI : object22;
                            object = this.RHRIORCCCIICORHIIOOCCORCHIIHCI;
                        } else {
                            HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR5 = this.CHOOOOIIRHHROOHICICRRHHOHICICO ? this.RROCHRIRCHHIROROHIOIRRIHRCHCHR : object22;
                            object = this.COIRORIRRRHRIRCIIRIRCOIIOCRHHC;
                        }
                    } else if (var25_51 == 18) {
                        bl6 = true;
                    } else if (var25_51 == 19) {
                        bl7 = true;
                    } else if (var25_51 == 20) {
                        bl5 = true;
                        if (bl4) {
                            HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR6 = this.IRIHCHORHRCRCRORHHRIOOHIOHHIHH ? this.HOCCHHIHIICHOIRIIOROOCHRORCCRI : object22;
                            object = this.RHRIORCCCIICORHIIOOCCORCHIIHCI;
                        } else {
                            HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR7 = this.HHOHIHOHICRROOHCRCRIOCHRCHOIHR ? this.HOIOOOCRRICOICIRCHORCIHCHHRIRC : object22;
                            object = this.HOHORICOOHHCRHIHHIIRRHHHOCHHRI;
                        }
                    } else if (var25_51 == 21) {
                        bl4 = false;
                        bl5 = false;
                        bl3 = false;
                        bl7 = false;
                        bl6 = false;
                        n3 = n | n2;
                        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR8 = this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO;
                        object = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
                    }
                    this.markRendered();
                    ++this.index;
                    this.markRendered();
                } else if (c < ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[])object).length && c >= '\u0000') {
                    var25_51 = this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(d, d2);
                    if (var25_51 != -1) {
                        n3 = var25_51 | n2;
                    }
                    if (this.remaining == -1) {
                        if (bl6) {
                            arrayList.add(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(d, d2, object[c], true, n3));
                        }
                        if (bl7) {
                            arrayList.add(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(d, d2, object[c], false, n3));
                        }
                    } else if (!this.rendered[this.index]) {
                        hashMap.computeIfAbsent((HHHIHHHCCHIORIOORIHOICHOORCOOR)object22, hHHIHHHCCHIORIOORIHOICHOORCOOR -> new ArrayList()).add(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((float)d, (float)d2, c, n3));
                        this.rendered[this.index] = true;
                        --this.remaining;
                    }
                    d += (double)(object[c].width - 8 + this.ROCHHRHICIRHCHCHCIHCHOHRCOCCCI);
                } else {
                    this.markRendered();
                }
                ++this.index;
            }
        }
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                Optional<COOCOOOHIOOOOCHRIRIRORHOHIOCHR> optional;
                HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR9 = (HHHIHHHCCHIORIOORIHOICHOORCOOR)entry.getKey();
                object = this.HHOROIOROHOCRHCRCCCHORRCIORIRI(hHHIHHHCCHIORIOORIHOICHOORCOOR9);
                CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CROHOCIIIIIRRCRIICOCHIIHHICIRR.get(hHHIHHHCCHIORIOORIHOICHOORCOOR9));
                cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRICHORICCCRCCHOICIRRHOROORIHI();
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 30 && oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH() && bl2 && (optional = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORORRCIRHORCOHRCRHOHRCHHCCCIRH().RIRCHOHHRCORHIRHHCORCRHHHIHROR()).isPresent()) {
                    COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = optional.get();
                    for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : (List)entry.getValue()) {
                        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cOOCOOOHIOOOOCHRIRIRORHOHIOCHR, object[cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.character()], cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, hHHIHHHCCHIORIOORIHOICHOORCOOR9);
                    }
                    continue;
                }
                for (Object object2 : (List)entry.getValue()) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, object[((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object2).character()], ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object2).x(), ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object2).y(), ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object2).RHICHHHHCCCORCICORHOOHICIIHCCR());
                }
                cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BATCHED);
            }
        }
        if (!arrayList.isEmpty()) {
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RIICCRIIOCRCRROIHHORHOIRORHORR);
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRICHORICCCRCCHOICIRRHOROORIHI();
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : arrayList) {
                object = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIOHOOCOIIHHHHOCHHCOROCHRRCRCR();
                double d4 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRCOIOCCRHIOOHHHHIHOCHIICHRHRC();
                double d5 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORCCCROOIRCHORRCIHOOHICIIHHHOI();
                double d6 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOCIHHIHIICRROCHORCHHCROHROOHR() ? (double)((float)object.height / 2.0f) : (double)object.height - 2.0;
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, d4, d5 + d6, d4 + (double)object.width - 8.0, d5 + d6, 1.0f, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHICHHHHCCCORCICORHOOHICIIHCCR());
            }
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BATCHED);
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
        return (float)(d3 + (d / 2.0 - d3));
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] HHOROIOROHOCRHCRCCCHORRCIORIRI(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR == this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO) {
            return this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
        }
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR == this.RROCHRIRCHHIROROHIOIRRIHRCHCHR) {
            return this.COIRORIRRRHRIRCIIRIRCOIIOCRHHC;
        }
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR == this.HOIOOOCRRICOICIRCHORCIHCHHRIRC) {
            return this.HOHORICOOHHCRHIHHIIRRHHHOCHHRI;
        }
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR == this.HOCCHHIHIICHOIRIIOROOCHRORCCRI) {
            return this.RHRIORCCCIICORHIIOOCCORCHIIHCI;
        }
        throw new IllegalArgumentException("Unrecognized resource id: " + String.valueOf(hHHIHHHCCHIORIOORIHOICHOORCOOR));
    }

    private int COOCOOOHIOOOOCHRIRIRORHOHIOCHR(double d, double d2) {
        if (this.OICHHHCOOCIOHRHICCROCROORROHIC == null) {
            return -1;
        }
        int n = this.OICHHHCOOCIOHRHICCROCROORROHIC.apply(Float.valueOf((float)(d + d2)));
        if (this.shadow) {
            n = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(n);
        }
        return n;
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, double d) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, d, false);
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, double d, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        float f = 0.0f;
        int n = bl ? string.length() - 1 : 0;
        int n2 = bl ? -1 : 1;
        boolean bl2 = false;
        boolean bl3 = false;
        for (int i = n; i >= 0 && i < string.length() && f < (float)d; i += n2) {
            char c = string.charAt(i);
            double d2 = this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(String.valueOf(c));
            if (bl2) {
                bl2 = false;
                if (c != 'l' && c != 'L') {
                    if (c == 'r' || c == 'R') {
                        bl3 = false;
                    }
                } else {
                    bl3 = true;
                }
            } else if (d2 < 0.0) {
                bl2 = true;
            } else {
                f = (float)((double)f + d2);
                if (bl3) {
                    f += 1.0f;
                }
            }
            if (f > (float)d) break;
            if (bl) {
                stringBuilder.insert(0, c);
                continue;
            }
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    @Override
    public float HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(String string) {
        if (string == null) {
            return 0.0f;
        }
        int n = 0;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
        boolean bl = false;
        boolean bl2 = false;
        int n2 = string.length();
        for (int i = 0; i < n2; ++i) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            char c = string.charAt(i);
            if (c == '\u00a7' && i < n2) {
                int n3 = "0123456789abcdefklmnor".indexOf(c);
                if (n3 < 16) {
                    bl = false;
                    bl2 = false;
                } else if (n3 == 17) {
                    bl = true;
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray = bl2 ? this.RHRIORCCCIICORHIIOOCCORCHIIHCI : this.COIRORIRRRHRIRCIIRIRCOIIOCRHHC;
                } else if (n3 == 20) {
                    bl2 = true;
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray = bl ? this.RHRIORCCCIICORHIIOOCCORCHIIHCI : this.HOHORICOOHHCRHIHHIIRRHHHOCHHRI;
                } else if (n3 == 21) {
                    bl = false;
                    bl2 = false;
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
                }
                ++i;
                continue;
            }
            if (c >= cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray.length || c < '\u0000' || (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray[c]) == null) continue;
            n += cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.width - 8 + this.ROCHHRHICIRHCHCHCIHCHOHRCOCCCI;
        }
        return (float)n / 2.0f;
    }

    private void OCIOHCCRRICOHCOOOCHRIORRRHRORR() {
        this.CHOOOOIIRHHROOHICICRRHHOHICICO = false;
        this.HHOHIHOHICRROOHCRCRIOCHRCHOIHR = false;
        this.IRIHCHORHRCRCRORHHRIOOHIOHHIHH = false;
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.RROCHRIRCHHIROROHIOIRRIHRCHCHR);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.HOIOOOCRRICOICIRCHORCIHCHHRIRC);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.HOCCHHIHIICHOIRIIOROOCHRORCCRI);
        com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICRICRHCRCCOHROHIHCHHIOIOIOHC.submit(() -> {
            BufferedImage bufferedImage = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.ICHCCOHORRORCHORHIOCIIOIIOCOOR.deriveFont(1), this.antiAlias, this.HIICIIHIHIOICOHOOOHCIHORICROOO, this.COIRORIRRRHRIRCIIRIRCOIIOCRHHC);
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$loadTexture(this.RROCHRIRCHHIROROHIOIRRIHRCHCHR, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
                this.CHOOOOIIRHHROOHICICRRHHOHICICO = true;
            });
            BufferedImage bufferedImage2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.ICHCCOHORRORCHORHIOCIIOIIOCOOR.deriveFont(2), this.antiAlias, this.HIICIIHIHIOICOHOOOHCIHORICROOO, this.HOHORICOOHHCRHIHHIIRRHHHOCHHRI);
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage2);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$loadTexture(this.HOIOOOCRRICOICIRCHORCIHCHHRIRC, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
                this.HHOHIHOHICRROOHCRCRIOCHRCHOIHR = true;
            });
            BufferedImage bufferedImage3 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.ICHCCOHORRORCHORHIOCIIOIIOCOOR.deriveFont(3), this.antiAlias, this.HIICIIHIHIOICOHOOOHCIHORICROOO, this.RHRIORCCCIICORHIIOOCCORCHIIHCI);
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage3);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$loadTexture(this.HOCCHHIHIICHOIRIIOROOCHRORCCRI, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
                this.IRIHCHORHRCRCRORHHRIOOHIOHHIHH = true;
            });
        });
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, double d, double d2, double d3, double d4, float f, int n) {
        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d, d2).CCIHRCIHIIRIRCCRORROORHRRRICCC(n).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d, d4 + (double)f).CCIHRCIHIIRIRCCRORROORHRRRICCC(n).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d3, d4 + (double)f).CCIHRCIHIIRIRCCRORROORHRRRICCC(n).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d3, d2).CCIHRCIHIIRIRCCRORROORHRRRICCC(n).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
    }

    public List<String> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, double d) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if ((double)this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(string) > d || string.contains("\n")) {
            String[] stringArray = string.split("\n");
            Object object = "";
            String string2 = "";
            for (String string3 : stringArray) {
                float f;
                String[] stringArray2;
                if (string3.isEmpty()) {
                    arrayList.add(string3);
                }
                for (String string4 : stringArray2 = string3.split(" ")) {
                    if ((double)this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR((String)object + string4 + " ") < d) {
                        object = (String)object + string4 + " ";
                    } else {
                        arrayList.add((String)object);
                        object = string2 + string4 + " ";
                    }
                    Matcher matcher = RHHIIOCCIHICIOOIIHIHRHCIIROCRO.matcher(string4);
                    String string5 = "";
                    while (matcher.find()) {
                        string5 = matcher.group();
                    }
                    if (string5.isEmpty()) continue;
                    string2 = string5;
                }
                if (((String)object).isEmpty()) continue;
                float f2 = this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR((String)object);
                if (!(f > 0.0f)) continue;
                if ((double)f2 < d) {
                    arrayList.add((String)object);
                } else {
                    arrayList.addAll(this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((String)object, d));
                }
                object = "";
            }
        } else {
            arrayList.add(string);
        }
        return arrayList;
    }

    public List<String> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, double d) {
        ArrayList<String> arrayList = new ArrayList<String>();
        StringBuilder stringBuilder = new StringBuilder();
        char c = 'F';
        char[] cArray = string.toCharArray();
        for (int i = 0; i < cArray.length; ++i) {
            char c2 = cArray[i];
            if (c2 == '\u00a7' && i < cArray.length - 1) {
                c = cArray[i + 1];
            }
            if ((double)this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(stringBuilder.toString() + c2) < d) {
                stringBuilder.append(c2);
                continue;
            }
            arrayList.add(stringBuilder.toString());
            stringBuilder = new StringBuilder("\u00a7" + c + c2);
        }
        if (!stringBuilder.isEmpty()) {
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }

    private void ICOCRHIOICRCHRRORHCOCCOCIIOIIR() {
        for (int i = 0; i < 32; ++i) {
            int n = (i >> 3 & 1) * 85;
            int n2 = (i >> 2 & 1) * 170 + n;
            int n3 = (i >> 1 & 1) * 170 + n;
            int n4 = (i & 1) * 170 + n;
            if (i == 6) {
                n2 += 85;
            }
            if (i >= 16) {
                n2 /= 4;
                n3 /= 4;
                n4 /= 4;
            }
            this.colorCode[i] = (n2 & 0xFF) << 16 | (n3 & 0xFF) << 8 | n4 & 0xFF;
        }
    }

    static {
    }

    private static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        private final double HIRCCCRCIRCRROCOHCHCCICCROHIRH;
        private final double CHHHHHCHCICHCORHRCHOHCOOHCIRHO;
        private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICRCIHRRCOIOCOHIRHOCHOOHIOCICI;
        private final boolean IRCCRHIOHRIICOCOCHHRHOIRHOHHOO;
        private final int IRCRIHHRCOCOIHROCCIIIRRROROIRC;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(double d, double d2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, boolean bl, int n) {
            super();
            this.HIRCCCRCIRCRROCOHCHCCICCROHIRH = d;
            this.CHHHHHCHCICHCORHRCHOHCOOHCIRHO = d2;
            this.ICRCIHRRCOIOCOHIRHOCHOOHIOCICI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            this.IRCCRHIOHRIICOCOCHHRHOIRHOHHOO = bl;
            this.IRCRIHHRCOCOIHROCCIIIRRROROIRC = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "x;y;charData;strikethrough;color", "HIRCCCRCIRCRROCOHCHCCICCROHIRH", "CHHHHHCHCICHCORHRCHOHCOOHCIRHO", "ICRCIHRRCOIOCOHIRHOCHOOHIOCICI", "IRCCRHIOHRIICOCOCHHRHOIRHOHHOO", "IRCRIHHRCOCOIHROCCIIIRRROROIRC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "x;y;charData;strikethrough;color", "HIRCCCRCIRCRROCOHCHCCICCROHIRH", "CHHHHHCHCICHCORHRCHOHCOOHCIRHO", "ICRCIHRRCOIOCOHIRHOCHOOHIOCICI", "IRCCRHIOHRIICOCOCHHRHOIRHOHHOO", "IRCRIHHRCOCOIHROCCIIIRRROROIRC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "x;y;charData;strikethrough;color", "HIRCCCRCIRCRROCOHCHCCICCROHIRH", "CHHHHHCHCICHCORHRCHOHCOOHCIRHO", "ICRCIHRRCOIOCOHIRHOCHOOHIOCICI", "IRCCRHIOHRIICOCOCHHRHOIRHOHHOO", "IRCRIHHRCOCOIHROCCIIIRRROROIRC"}, this, object);
        }

        public double CRCOIOCCRHIOOHHHHIHOCHIICHRHRC() {
            return this.HIRCCCRCIRCRROCOHCHCCICCROHIRH;
        }

        public double ORCCCROOIRCHORRCIHOOHICIIHHHOI() {
            return this.CHHHHHCHCICHCORHRCHOHCOOHCIRHO;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OIOHOOCOIIHHHHOCHHCOROCHRRCRCR() {
            return this.ICRCIHRRCOIOCOHIRHOCHOOHIOCICI;
        }

        public boolean IOCIHHIHIICRROCHORCHHCROHROOHR() {
            return this.IRCCRHIOHRIICOCOCHHRHOIRHOHHOO;
        }

        public int RHICHHHHCCCORCICORHOOHICIIHCCR() {
            return this.IRCRIHHRCOCOIHROCCIIIRRROROIRC;
        }
    }

    protected static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final float OCHOOCHIRHCROOCCCOOROHHROHHCOC;
        private final float RRIRHHROIHRCOHHIIRHIOCRRHCOHRI;
        private final char OIHRIRICOROCIIRHIOCRHICOCRCRRC;
        private final int HOIOIROHHIHHIIIROICOIOHRRROHRH;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, char c, int n) {
            super();
            this.OCHOOCHIRHCROOCCCOOROHHROHHCOC = f;
            this.RRIRHHROIHRCOHHIIRHIOCRRHCOHRI = f2;
            this.OIHRIRICOROCIIRHIOCRHICOCRCRRC = c;
            this.HOIOIROHHIHHIIIROICOIOHRRROHRH = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "x;y;character;color", "OCHOOCHIRHCROOCCCOOROHHROHHCOC", "RRIRHHROIHRCOHHIIRHIOCRRHCOHRI", "OIHRIRICOROCIIRHIOCRHICOCRCRRC", "HOIOIROHHIHHIIIROICOIOHRRROHRH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "x;y;character;color", "OCHOOCHIRHCROOCCCOOROHHROHHCOC", "RRIRHHROIHRCOHHIIRHIOCRRHCOHRI", "OIHRIRICOROCIIRHIOCRHICOCRCRRC", "HOIOIROHHIHHIIIROICOIOHRRROHRH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "x;y;character;color", "OCHOOCHIRHCROOCCCOOROHHROHHCOC", "RRIRHHROIHRCOHHIIRHIOCRRHCOHRI", "OIHRIRICOROCIIRHIOCRHICOCRCRRC", "HOIOIROHHIHHIIIROICOIOHRRROHRH"}, this, object);
        }

        public float x() {
            return this.OCHOOCHIRHCROOCCCOOROHHROHHCOC;
        }

        public float y() {
            return this.RRIRHHROIHRCOHHIIRHIOCRRHCOHRI;
        }

        public char character() {
            return this.OIHRIRICOROCIIRHIOCRHICOCRCRRC;
        }

        public int RHICHHHHCCCORCICORHOOHICIIHCCR() {
            return this.HOIOIROHHIHHIIIROICOIOHRRROHRH;
        }
    }
}

