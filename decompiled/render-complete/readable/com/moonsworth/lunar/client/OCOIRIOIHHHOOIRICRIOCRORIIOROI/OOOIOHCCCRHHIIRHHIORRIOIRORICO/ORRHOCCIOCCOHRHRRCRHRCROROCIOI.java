/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.StringUtils
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class ORRHOCCIOCCOHRHRRCRHRCROROCIOI
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private List<Pattern> IIIHHIORICOHIOOCCROICIOROHCROR = new ArrayList<Pattern>();
    private List<Pattern> HCIHIHIICHRHHOCOICHROICICIRHCR = new ArrayList<Pattern>();
    @Nullable
    private Pattern RHRCHCHIRRCHOOIOHRHORIHROCOHCR;
    @Nullable
    private Pattern CIRHCHCCIHOHICCCRCRHIOOHOIRHHR;
    static final private HHHIHHHCCHIORIOORIHOICHOORCOOR IRCCRRCRIIHHCCIIIHRIICIIOIHOHO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar:profanity/profanity_filter.json");

    public ORRHOCCIOCCOHRHRRCRHRCROROCIOI() {
        super();
    }

    @Override
    public void close() {
    }

    @Override
    public void init() {
        Gson gson = new Gson();
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager().bridge$getResource(IRCCRRCRIIHHCCIIIHRIICIIOIHOHO);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Could not find profanity filter json file: " + String.valueOf(IRCCRRCRIIHHCCIIIHRIICIIOIHOHO)), new Object[0]);
            return;
        }
        InputStream inputStream = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream));
        com.moonsworth.lunar.client.HHHIHHHCCHIORIOORIHOICHOORCOOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (com.moonsworth.lunar.client.HHHIHHHCCHIORIOORIHOICHOORCOOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)gson.fromJson(jsonReader, (Type)((Object)com.moonsworth.lunar.client.HHHIHHHCCHIORIOORIHOICHOORCOOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class));
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHHCHHCIOCRROHICIORHOIIHIHORIO().HHHRIRCCRRICIOCICIIRHOCCHOHOHI().stream().map(string -> Pattern.compile(string, 2)).forEach(this.IIIHHIORICOHIOOCCROICIOROHCROR::add);
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHHCHHCIOCRROHICIORHOIIHIHORIO().ICCICIIIRICRORCHCRICHCRICCHICI().stream().map(string -> Pattern.compile(string, 2)).forEach(this.HCIHIHIICHRHHOCOICHROICICIRHCR::add);
        String string2 = "\\b(";
        String string3 = ")\\b";
        this.RHRCHCHIRRCHOOIOHRHORIHROCOHCR = Pattern.compile(string2 + StringUtils.join(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRCCHIRRORRIHCIIOHHRCOICHROOCC().HHHRIRCCRRICIOCICIIRHOCCHOHOHI(), (String)"|") + string3, 2);
        this.CIRHCHCCIHOHICCCRCRHIOOHOIRHHR = Pattern.compile(string2 + StringUtils.join(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRCCHIRRORRIHCIIOHHRCOICHROOCC().ICCICIIIRICRORCHCRICHCRICCHICI(), (String)"|") + string3, 2);
    }

    @Generated
    public List<Pattern> ROIRORCRRHORHOIICCRIHOHOOOIORH() {
        return this.IIIHHIORICOHIOOCCROICIOROHCROR;
    }

    @Generated
    public List<Pattern> RCOCOHIRRICHRCCIHICHHIIIHCHHHI() {
        return this.HCIHIHIICHRHHOCOICHROICICIRHCR;
    }

    @Nullable
    @Generated
    public Pattern HHOOIRHOCHHCIIIRIOOHIOHIOCIOCO() {
        return this.RHRCHCHIRRCHOOIOHRHORIHROCOHCR;
    }

    @Nullable
    @Generated
    public Pattern RRHHCROHOCHICOCIIIROHHCORHRHIR() {
        return this.CIRHCHCCIHOHICCCRCRHIOOHOIRHHR;
    }

    static {
    }
}

