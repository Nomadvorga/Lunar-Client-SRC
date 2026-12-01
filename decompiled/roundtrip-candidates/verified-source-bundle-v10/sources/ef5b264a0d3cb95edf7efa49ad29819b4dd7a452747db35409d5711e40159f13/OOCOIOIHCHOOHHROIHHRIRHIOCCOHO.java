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

    private final String identifier;
    private boolean value;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, boolean bl) {
        this.identifier = string2.toLowerCase();
        this.value = bl;
    }

    public boolean isEnabled() {
        return this.value;
    }

    public static void registerFromJson(JsonObject jsonObject) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values();
        for (JsonElement jsonElement : jsonObject.get("enabled").getAsJsonArray().asList()) {
            String string = jsonElement.getAsString().toLowerCase();
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
                if (string.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getIdentifier())) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setValue(true);
                    break;
                }
            }
        }
        for (JsonElement jsonElement : jsonObject.get("disabled").getAsJsonArray().asList()) {
            String string = jsonElement.getAsString().toLowerCase();
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
                if (string.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getIdentifier())) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setValue(false);
                    break;
                }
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

