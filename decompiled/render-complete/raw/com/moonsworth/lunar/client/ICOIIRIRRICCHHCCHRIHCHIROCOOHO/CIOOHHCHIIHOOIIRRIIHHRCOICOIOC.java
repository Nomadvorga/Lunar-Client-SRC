/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.RIHOOHIRHCIOROHICIIRRRHOICHOCC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import lombok.Generated;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private static final String IIHIIRCROHOOROCRORHIRIOIRHOCRC = "cosmetics/models/%s/%s/%s";
    protected String name;
    protected boolean RRRICRCIHCIORRCRCCOCCORORICOIR;
    protected boolean HIIHHCOCIHIICCRHOROCCOHRRROHRI;
    protected boolean OCIOHRRRORHHCCIIICHIIRROCOROOC;
    private final Map<String, Boolean> IRRCHHRCHRHRCHCRIOHIHRRORIORIO = new HashMap<String, Boolean>();
    protected HHHIHHHCCHIORIOORIHOICHOORCOOR OOHCHCOHIHRICHOICRHIRIIRIIICIO;
    protected HHHIHHHCCHIORIOORIHOICHOORCOOR ICOIIOIRORRHIOCIHRRIRCOICHOCHO;
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO IRROHOIOHIOCRHRCHHCHIOOCHHRRCH;
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCORRCROHIOHHRHHIRCIOIIIIRHOHI = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HEAD;
    private final List<RIHOOHIRHCIOROHICIIRRRHOICHOCC> OOHRIHIOCICICCCCCCHIIOCHROHHRC = new ArrayList<RIHOOHIRHCIOROHICIIRRRHOICHOCC>();
    private float scale = 1.0f;

    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, boolean bl, RIHOOHIRHCIOROHICIIRRRHOICHOCC ... rIHOOHIRHCIOROHICIIRRRHOICHOCCArray) {
        super();
        this.name = string;
        this.RRRICRCIHCIORRCRCCOCCORORICOIR = bl;
        this.RCORRCROHIOHHRHHIRCIOIIIIRHOHI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.IRROHOIOHIOCRHRCHHCHIOOCHHRRCH = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
        this.OOHCHCOHIHRICHOICRHIRIIRIIICIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar-jit", String.format("cosmetics/models/%s/%s/%s", iCOIIRIRRICCHHCCHRIHCHIROCOOHO.name().toLowerCase(Locale.ROOT), string, string + ".webp"));
        this.ICOIIOIRORRHIOCIHRRIRCOICHOCHO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar-jit", String.format("cosmetics/models/%s/%s/%s", iCOIIRIRRICCHHCCHRIHCHIROCOOHO.name().toLowerCase(Locale.ROOT), string, string + ".obj"));
        this.OOHRIHIOCICICCCCCCHIIOCHROHHRC.addAll(Arrays.asList(rIHOOHIRHCIOROHICIIRRRHOICHOCCArray));
    }

    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject) {
        super();
        this.load(jsonObject);
        this.OOHCHCOHIHRICHOICRHIRIIRIIICIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar-jit", String.format("cosmetics/models/%s/%s/%s", this.IRROHOIOHIOCRHRCHHCHIOOCHHRRCH.name().toLowerCase(Locale.ROOT), this.name, this.name + ".webp"));
        this.ICOIIOIRORRHIOCIHRRIRCOICHOCHO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar-jit", String.format("cosmetics/models/%s/%s/%s", this.IRROHOIOHIOCRHRCHHCHIOOCHHRRCH.name().toLowerCase(Locale.ROOT), this.name, this.name + ".obj"));
    }

    public <T extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> T CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String ... stringArray) {
        for (String string : stringArray) {
            this.IRRCHHRCHRHRCHCRIOHIHRRORIORIO.put(string, true);
        }
        return (T)this;
    }

    public <T extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> T ICICIOOORCCCCHCCRHRCHIOOHOOROR(String string) {
        this.IRRCHHRCHRHRCHCRIOHIHRRORIORIO.put(string, false);
        return (T)this;
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2) {
        boolean bl;
        boolean bl2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOORIIOIIRIHCOIRIIRHRRHHHICCRI() == com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HAT && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.IOORIIOIIRIHCOIRIIRHRRHHHICCRI() == com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HAT;
        boolean bl3 = bl = bl2 || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOORIIOIIRIHCOIRIIRHRRHHHICCRI() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.IOORIIOIIRIHCOIRIIRHRRHHHICCRI();
        if (bl) {
            if (this.IRRCHHRCHRHRCHCRIOHIHRRORIORIO.containsKey(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getName())) {
                return this.IRRCHHRCHRHRCHCRIOHIHRRORIORIO.get(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getName());
            }
            return this.IRRCHHRCHRHRCHCRIOHIHRRORIORIO.containsKey("any");
        }
        return false;
    }

    @Override
    public boolean ORRIHCHCIIRIRIIRCCOROORIHOIICR() {
        return this.HIIHHCOCIHIICCRHOROCCOHRRROHRI;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public boolean isDynamic() {
        return this.OCIOHRRRORHHCCIIICHIIRROCOROOC;
    }

    @Override
    public boolean RHIRHICCROROHOIOIIORORCCRRCHIH() {
        return this.RRRICRCIHCIORRCRCCOCCORORICOIR;
    }

    @Override
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HOOHCRCOOCOHHHHHCIHCIRICICRCCI() {
        return this.RCORRCROHIOHHRHHIRCIOIIIIRHOHI;
    }

    @Override
    public Collection<RIHOOHIRHCIOROHICIIRRRHOICHOCC> HCHHOOOIRIRICCIIHIHHCCRROHRIOI() {
        return this.OOHRIHIOCICICCCCCCHIIOCHROHHRC;
    }

    @Override
    public void tick() {
    }

    @Override
    public void load(JsonObject jsonObject) {
        this.RRRICRCIHCIORRCRCCOCCORORICOIR = jsonObject.get("animated").getAsBoolean();
        this.name = jsonObject.get("name").getAsString();
        this.RCORRCROHIOHHRHHIRCIOIIIIRHOHI = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf(jsonObject.get("bodyPart").getAsString());
        this.IRROHOIOHIOCRHRCHHCHIOOCHHRRCH = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.valueOf(jsonObject.get("cosmeticType").getAsString());
        this.OCIOHRRRORHHCCIIICHIIRROCOROOC = jsonObject.has("dynamic") && jsonObject.get("dynamic").getAsBoolean();
        this.HIIHHCOCIHIICCRHOROCCOHRRROHRI = jsonObject.has("showWithArmor") && jsonObject.get("showWithArmor").getAsBoolean();
        JsonArray jsonArray = jsonObject.get("transformations").getAsJsonArray();
        for (JsonElement jsonElement : jsonArray) {
            if (jsonElement.isJsonNull()) continue;
            this.OOHRIHIOCICICCCCCCHIIOCHROHHRC.addAll(RRHICHRIRRRCORIIIOICHIOIROCCRO.HHOROIOROHOCRHCRCCCHORRCIORIRI(jsonElement.getAsJsonObject()));
        }
        if (jsonObject.has("exclude")) {
            for (JsonElement jsonElement : jsonObject.getAsJsonArray("exclude")) {
                if (!jsonElement.isJsonPrimitive()) continue;
                this.IRRCHHRCHRHRCHCRIOHIHRRORIORIO.put(jsonElement.getAsString(), false);
            }
        }
        if (jsonObject.has("compatible")) {
            for (JsonElement jsonElement : jsonObject.getAsJsonArray("compatible")) {
                if (!jsonElement.isJsonPrimitive()) continue;
                this.IRRCHHRCHRHRCHCRIOHIHRRORIORIO.put(jsonElement.getAsString(), true);
            }
        }
    }

    @Override
    public JsonObject save() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("animated", this.RRRICRCIHCIORRCRCCOCCORORICOIR);
        jsonObject.addProperty("dynamic", this.OCIOHRRRORHHCCIIICHIIRROCOROOC);
        jsonObject.addProperty("name", this.name);
        jsonObject.addProperty("bodyPart", this.RCORRCROHIOHHRHHIRCIOIIIIRHOHI.name());
        jsonObject.addProperty("indexType", this.IRROHOIOHIOCRHRCHHCHIOOCHHRRCH.name());
        jsonObject.addProperty("showWithArmor", this.ORRIHCHCIIRIRIIRCCOROORIHOIICR());
        JsonArray jsonArray = new JsonArray();
        for (RIHOOHIRHCIOROHICIIRRRHOICHOCC object2 : this.OOHRIHIOCICICCCCCCHIIOCHROHHRC) {
            jsonArray.add(object2.save());
        }
        jsonObject.add("transformations", jsonArray);
        JsonArray jsonArray2 = new JsonArray();
        JsonArray jsonArray3 = new JsonArray();
        for (Map.Entry<String, Boolean> entry : this.IRRCHHRCHRHRCHCRIOHIHRRORIORIO.entrySet()) {
            ((JsonArray)(entry.getValue() != false ? jsonArray2 : jsonArray3)).add(new JsonPrimitive(entry.getKey()));
        }
        if (!jsonArray2.isEmpty()) {
            jsonObject.add("compatible", jsonArray2);
        }
        if (!jsonArray3.isEmpty()) {
            jsonObject.add("exclude", jsonArray3);
        }
        return jsonObject;
    }

    @Override
    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR RCROICOCCHIOCHRRORHHRIHHRHHHHC() {
        return this.OOHCHCOHIHRICHOICRHIRIIRIIICIO;
    }

    @Override
    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR COOORIOHHIIOCICOCRRRIHCICOCOCO() {
        return this.ICOIIOIRORRHIOCIHRRIRCOICHOCHO;
    }

    @Generated
    public float getScale() {
        return this.scale;
    }

    @Generated
    public void setScale(float f) {
        this.scale = f;
    }
}

