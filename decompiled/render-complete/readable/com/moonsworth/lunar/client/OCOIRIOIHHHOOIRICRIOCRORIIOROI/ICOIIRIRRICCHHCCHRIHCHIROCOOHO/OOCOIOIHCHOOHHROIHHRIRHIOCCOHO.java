/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    RADIO("radio", true);

    final private String identifier;
    private boolean value;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, boolean bl) {
        this.identifier = string2.toLowerCase();
        this.value = bl;
    }

    public boolean isEnabled() {
        return this.value;
    }

    public static void registerFromJson(JsonObject jsonObject) {
        String string;
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values();
        block0: for (JsonElement jsonElement : jsonObject.get("enabled").getAsJsonArray().asList()) {
            string = jsonElement.getAsString().toLowerCase();
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
                if (!string.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getIdentifier())) continue;
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setValue(true);
                continue block0;
            }
        }
        block2: for (JsonElement jsonElement : jsonObject.get("disabled").getAsJsonArray().asList()) {
            string = jsonElement.getAsString().toLowerCase();
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
                if (!string.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getIdentifier())) continue;
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setValue(false);
                continue block2;
            }
        }
    }

    @Generated
    public String getIdentifier() {
        return this.identifier;
    }

    @Generated
    public void setValue(boolean bl) {
        this.value = bl;
    }

    static {
    }
}

