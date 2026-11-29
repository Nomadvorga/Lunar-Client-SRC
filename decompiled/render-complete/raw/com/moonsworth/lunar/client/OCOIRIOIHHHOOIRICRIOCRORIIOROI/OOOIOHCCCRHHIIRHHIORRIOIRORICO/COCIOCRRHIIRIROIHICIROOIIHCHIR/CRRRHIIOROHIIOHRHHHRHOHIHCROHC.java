/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCIOCRRHIIRIROIHICIROOIIHCHIR;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.List;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final int RHRIOHIRRHCHICHHHHIRRCRIHHHORH;
    private final String OROCHRCOCICIOCHCCCHICRCRRHIRCO;
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR ROICOCCHRORIOIIRIIIHRROHOIHRHI;
    private final int HORRIOIRHOOCHCRCHHRCIOOCHCCIIH;
    private final float HOHHOIICOHHCHHRHHROOHRRROHIOIO;
    private final float HCORICRRHOOIOCHICOOHHOROOCCHRO;
    private final float HHRHIOCRIRRHRIOOCORHCRRCOHHCRH;
    private final float IHRCHOHIIORRIHRRORCRIORRCCCIHO;
    private final boolean RORICRORCOCIIIHIIHOHHOOORCOHRH;
    private final boolean HCICHCCOIHHHOCRIIORHCOCIICHRHO;
    private final boolean OOROOHRICCOOHHROOOCIRHIHOHRCIH;
    private final int RRHHOCOIHRIHCICRCRHHRHHRICHIOC;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, String string, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, int n2, float f, float f2, float f3, float f4, boolean bl, boolean bl2, boolean bl3, int n3) {
        super();
        this.RHRIOHIRRHCHICHHHHIRRCRIHHHORH = n;
        this.OROCHRCOCICIOCHCCCHICRCRRHIRCO = string;
        this.ROICOCCHRORIOIIRIIIHRROHOIHRHI = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar-jit", hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath());
        this.HORRIOIRHOOCHCRCHHRCIOOCHCCIIH = n2;
        this.HOHHOIICOHHCHHRHHROOHRRROHIOIO = f;
        this.HCORICRRHOOIOCHICOOHHOROOCCHRO = f2;
        this.HHRHIOCRIRRHRIOOCORHCRRCOHHCRH = f3;
        this.IHRCHOHIIORRIHRRORCRIORRCCCIHO = f4;
        this.RORICRORCOCIIIHIIHOHHOOORCOHRH = bl;
        this.HCICHCCOIHHHOCRIIORHCOCIICHRHO = bl2;
        this.OOROOHRICCOOHHROOOCIRHIHOHRCIH = bl3;
        this.RRHHOCOIHRIHCICRCRHHRHHRICHIOC = n3;
    }

    public boolean ORHICHCCCOIHHOCHOIRHCHHRIOICOC() {
        return this.HOHHOIICOHHCHHRHHROOHRRROHIOIO <= 1.0f && this.HCORICRRHOOIOCHICOOHHOROOCCHRO <= 1.0f;
    }

    public boolean COICRORIHHRHHRIRCRIHHCCCCRHOOO() {
        return this.HHRHIOCRIRRHRIOOCORHCRRCOHHCRH != 1.0f && this.IHRCHOHIIORRIHRRORCRIORRCCCIHO != 0.0f;
    }

    public String toString() {
        return "SprayEntry{id=" + this.RHRIOHIRRHCHICHHHHIRRCRIHHHORH + ", name=" + this.OROCHRCOCICIOCHCCCHICRCRRHIRCO + "}";
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.RHRIOHIRRHCHICHHHHIRRCRIHHHORH);
        jsonObject.addProperty("name", this.OROCHRCOCICIOCHCCCHICRCRRHIRCO);
        jsonObject.addProperty("texture", this.ROICOCCHRORIOIIRIIIHRROHOIHRHI.bridge$getPath());
        jsonObject.addProperty("width", Float.valueOf(this.HOHHOIICOHHCHHRHHROOHRRROHIOIO));
        jsonObject.addProperty("height", Float.valueOf(this.HCORICRRHOOIOCHICOOHHOROOCCHRO));
        jsonObject.addProperty("offsetX", Float.valueOf(this.HHRHIOCRIRRHRIOOCORHCRRCOHHCRH));
        jsonObject.addProperty("offsetY", Float.valueOf(this.IHRCHOHIIORRIHRRORCRIORRCCCIHO));
        jsonObject.addProperty("particleColor", this.HORRIOIRHOOCHCRCHHRCIOOCHCCIIH);
        jsonObject.addProperty("animated", this.HCICHCCOIHHHOCRIIORHCOCIICHRHO);
        jsonObject.addProperty("emissive", this.RORICRORCOCIIIHIIHOHHOOORCOHRH);
        jsonObject.addProperty("canCover", this.OOROOHRICCOOHHROOOCIRHIHOHRCIH);
        jsonObject.addProperty("duration", this.RRHHOCOIHRIHCICRCRHHRHHRICHIOC);
        COCICIOHOOIIHHHIRCHORHIIHOHRIR cOCICIOHOOIIHHHIRCHORHIIHOHRIR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHIROIHCIOICIRCRHORCRIRRIRIHCI();
        List<Integer> list = cOCICIOHOOIIHHHIRCHORHIIHOHRIR.CHIHRCCCCHHIIROCROIICIHOROOIRO();
        boolean bl = list != null && list.contains(this.RHRIOHIRRHCHICHHHHIRRCRIHHHORH) && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHCHHIICHRCIROOCCIIIRIORORCCHO().IOHOOROCIIRIHCOHHHRHIIIRORHHRH();
        jsonObject.addProperty("isFreeLunarPlus", bl);
        return jsonObject;
    }

    @Generated
    public int getId() {
        return this.RHRIOHIRRHCHICHHHHIRRCRIHHHORH;
    }

    @Generated
    public String getName() {
        return this.OROCHRCOCICIOCHCCCHICRCRRHIRCO;
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR RHIRRICRORRCHIIIHCCHHCOOHCCHCC() {
        return this.ROICOCCHRORIOIIRIIIHRROHOIHRHI;
    }

    @Generated
    public int HRHCHIRIIOHOROHRIOHCRHCOCICICO() {
        return this.HORRIOIRHOOCHCRCHHRCIOOCHCCIIH;
    }

    @Generated
    public float getWidth() {
        return this.HOHHOIICOHHCHHRHHROOHRRROHIOIO;
    }

    @Generated
    public float getHeight() {
        return this.HCORICRRHOOIOCHICOOHHOROOCCHRO;
    }

    @Generated
    public float IHCCIHIORRHOOOOOOCHCOOCHHIIHOI() {
        return this.HHRHIOCRIRRHRIOOCORHCRRCOHHCRH;
    }

    @Generated
    public float RORIOCCIRCOOCORHIOOIORIOCHOOHH() {
        return this.IHRCHOHIIORRIHRRORCRIORRCCCIHO;
    }

    @Generated
    public boolean OHCOOCICCROOCIIIIHOHIRHCOORIIO() {
        return this.RORICRORCOCIIIHIIHOHHOOORCOHRH;
    }

    @Generated
    public boolean RHIRHICCROROHOIOIIORORCCRRCHIH() {
        return this.HCICHCCOIHHHOCRIIORHCOCIICHRHO;
    }

    @Generated
    public boolean CRORHIOCROHHCIIICOHCHCIHICIIHH() {
        return this.OOROOHRICCOOHHROOOCIRHIHOHRCIH;
    }

    @Generated
    public int getDuration() {
        return this.RRHHOCOIHRIHCICRCRHHRHHRICHIOC;
    }
}

