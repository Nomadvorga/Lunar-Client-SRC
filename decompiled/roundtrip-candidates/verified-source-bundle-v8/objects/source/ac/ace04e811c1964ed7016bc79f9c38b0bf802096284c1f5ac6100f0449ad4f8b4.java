/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonObject;
import lombok.Generated;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private boolean RHOIOIHROICHRCCIOORHHHOIOIRCHC;
    private boolean HRIRCIHORHHOHOOHCHOROHRIORHIRI = true;
    private boolean showOverChestplate = true;
    private boolean showOverLeggings = true;
    private boolean showOverBoots = true;
    private boolean CHHCHIHORHCORHIOICRCOIHCHHRHIC = true;
    private boolean CRROHCIIHOIHOOIICIRIHORRICICIR;
    private float CHHHICHHIHICHRIHIOIHHRCCOOICOC;

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject) {
        this.RHOIOIHROICHRCCIOORHHHOIOIRCHC = jsonObject.has("clothCloak") && jsonObject.get("clothCloak").getAsBoolean();
        this.CHHHICHHIHICHRIHIOIHHRCCOOICOC = jsonObject.has("hatHeightOffset") ? jsonObject.get("hatHeightOffset").getAsFloat() : 0.0f;
        this.CRROHCIIHOIHOOIICIRIHORRICICIR = jsonObject.has("flipShoulder") && jsonObject.get("flipShoulder").getAsBoolean();
        this.HRIRCIHORHHOHOOHCHOROHRIORHIRI = !jsonObject.has("showHatsOverHelmet") || jsonObject.get("showHatsOverHelmet").getAsBoolean();
        this.showOverChestplate = !jsonObject.has("showOverChestplate") || jsonObject.get("showOverChestplate").getAsBoolean();
        this.showOverLeggings = !jsonObject.has("showOverLeggings") || jsonObject.get("showOverLeggings").getAsBoolean();
        this.showOverBoots = !jsonObject.has("showOverBoots") || jsonObject.get("showOverBoots").getAsBoolean();
        this.CHHCHIHORHCORHIOICRCOIHCHHRHIC = !jsonObject.has("showHatsOverSkinlayer") || jsonObject.get("showHatsOverSkinlayer").getAsBoolean();
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject) {
        if (this.RHOIOIHROICHRCCIOORHHHOIOIRCHC) {
            jsonObject.addProperty("clothCloak", true);
        } else {
            jsonObject.remove("clothCloak");
        }
        if (this.CRROHCIIHOIHOOIICIRIHORRICICIR) {
            jsonObject.addProperty("flipShoulder", true);
        } else if (jsonObject.has("flipShoulder")) {
            jsonObject.remove("flipShoulder");
        }
        if (this.CHHHICHHIHICHRIHIOIHHRCCOOICOC != 0.0f) {
            jsonObject.addProperty("hatHeightOffset", Float.valueOf(this.CHHHICHHIHICHRIHIOIHHRCCOOICOC));
        } else {
            jsonObject.remove("hatHeightOffset");
        }
        if (!this.HRIRCIHORHHOHOOHCHOROHRIORHIRI) {
            jsonObject.addProperty("showHatsOverHelmet", true);
        } else {
            jsonObject.remove("showHatsOverHelmet");
        }
        if (!this.showOverChestplate) {
            jsonObject.addProperty("showOverChestplate", true);
        } else {
            jsonObject.remove("showOverChestplate");
        }
        if (!this.showOverLeggings) {
            jsonObject.addProperty("showOverLeggings", true);
        } else {
            jsonObject.remove("showOverLeggings");
        }
        if (!this.showOverBoots) {
            jsonObject.addProperty("showOverBoots", true);
        } else {
            jsonObject.remove("showOverBoots");
        }
        if (!this.CHHCHIHORHCORHIOICRCOIHCHHRHIC) {
            jsonObject.addProperty("showHatsOverSkinlayer", true);
        } else {
            jsonObject.remove("showHatsOverSkinlayer");
        }
    }

    @Generated
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Generated
    public boolean OHRRRCHCIOIHIHRIRCCOIROICIRRRH() {
        return this.RHOIOIHROICHRCCIOORHHHOIOIRCHC;
    }

    @Generated
    public boolean ROHRCCIHRCIOIHORHOCIOHOCOOIOOH() {
        return this.HRIRCIHORHHOHOOHCHOROHRIORHIRI;
    }

    @Generated
    public boolean isShowOverChestplate() {
        return this.showOverChestplate;
    }

    @Generated
    public boolean isShowOverLeggings() {
        return this.showOverLeggings;
    }

    @Generated
    public boolean isShowOverBoots() {
        return this.showOverBoots;
    }

    @Generated
    public boolean IOIRORCRRCOIRIOOOCCIORRHIOIIIC() {
        return this.CHHCHIHORHCORHIOICRCOIHCHHRHIC;
    }

    @Generated
    public boolean HHRHOIHCCIHOIHICHHRHRCORRROICH() {
        return this.CRROHCIIHOIHOOIICIRIHORRICICIR;
    }

    @Generated
    public float getHatHeightOffset() {
        return this.CHHHICHHIHICHRIHIOIHHRCCOOICOC;
    }

    @Generated
    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(boolean bl) {
        this.RHOIOIHROICHRCCIOORHHHOIOIRCHC = bl;
    }

    @Generated
    public void CICIOCIOOCROCIORCRHOHHRRIOOHHI(boolean bl) {
        this.HRIRCIHORHHOHOOHCHOROHRIORHIRI = bl;
    }

    @Generated
    public void COCICIOHOOIIHHHIRCHORHIIHOHRIR(boolean bl) {
        this.showOverChestplate = bl;
    }

    @Generated
    public void OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(boolean bl) {
        this.showOverLeggings = bl;
    }

    @Generated
    public void HHHIHHHCCHIORIOORIHOICHOORCOOR(boolean bl) {
        this.showOverBoots = bl;
    }

    @Generated
    public void RCRCIRCCHIIHOCCRRICHICCCRHRHIH(boolean bl) {
        this.CHHCHIHORHCORHIOICRCOIHCHHRHIC = bl;
    }

    @Generated
    public void CCHRCIIOCOOCHICHORRHRRORCHOIOH(boolean bl) {
        this.CRROHCIIHOIHOOIICIRIHORRICICIR = bl;
    }

    @Generated
    public void HHIICHROIRHHCIRCIIOCOOHICCRIOC(float f) {
        this.CHHHICHHIHICHRIHIOIHHRCCOOICOC = f;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)) {
            return false;
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object;
        if (!cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.canEqual(this)) {
            return false;
        }
        if (this.OHRRRCHCIOIHIHRIRCCOIROICIRRRH() != cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OHRRRCHCIOIHIHRIRCCOIROICIRRRH()) {
            return false;
        }
        if (this.ROHRCCIHRCIOIHORHOCIOHOCOOIOOH() != cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROHRCCIHRCIOIHORHOCIOHOCOOIOOH()) {
            return false;
        }
        if (this.isShowOverChestplate() != cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isShowOverChestplate()) {
            return false;
        }
        if (this.isShowOverLeggings() != cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isShowOverLeggings()) {
            return false;
        }
        if (this.isShowOverBoots() != cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.isShowOverBoots()) {
            return false;
        }
        if (this.IOIRORCRRCOIRIOOOCCIORRHIOIIIC() != cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IOIRORCRRCOIRIOOOCCIORRHIOIIIC()) {
            return false;
        }
        if (this.HHRHOIHCCIHOIHICHHRHRCORRROICH() != cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHRHOIHCCIHOIHICHHRHRCORRROICH()) {
            return false;
        }
        return Float.compare(this.getHatHeightOffset(), cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getHatHeightOffset()) == 0;
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + (this.OHRRRCHCIOIHIHRIRCCOIROICIRRRH() ? 79 : 97);
        n2 = n2 * 59 + (this.ROHRCCIHRCIOIHORHOCIOHOCOOIOOH() ? 79 : 97);
        n2 = n2 * 59 + (this.isShowOverChestplate() ? 79 : 97);
        n2 = n2 * 59 + (this.isShowOverLeggings() ? 79 : 97);
        n2 = n2 * 59 + (this.isShowOverBoots() ? 79 : 97);
        n2 = n2 * 59 + (this.IOIRORCRRCOIRIOOOCCIORRHIOIIIC() ? 79 : 97);
        n2 = n2 * 59 + (this.HHRHOIHCCIHOIHICHHRHRCORRROICH() ? 79 : 97);
        n2 = n2 * 59 + Float.floatToIntBits(this.getHatHeightOffset());
        return n2;
    }

    @Generated
    public String toString() {
        return "CosmeticSettings(useClothCloaks=" + this.OHRRRCHCIOIHIHRIRCCOIROICIRRRH() + ", showHatsOverHelmet=" + this.ROHRCCIHRCIOIHORHOCIOHOCOOIOOH() + ", showOverChestplate=" + this.isShowOverChestplate() + ", showOverLeggings=" + this.isShowOverLeggings() + ", showOverBoots=" + this.isShowOverBoots() + ", showHatsOverSkinlayer=" + this.IOIRORCRRCOIRIOOOCCIORRHIOIIIC() + ", flipArm=" + this.HHRHOIHCCIHOIHICHHRHRCORRROICH() + ", hatHeightOffset=" + this.getHatHeightOffset() + ")";
    }
}

