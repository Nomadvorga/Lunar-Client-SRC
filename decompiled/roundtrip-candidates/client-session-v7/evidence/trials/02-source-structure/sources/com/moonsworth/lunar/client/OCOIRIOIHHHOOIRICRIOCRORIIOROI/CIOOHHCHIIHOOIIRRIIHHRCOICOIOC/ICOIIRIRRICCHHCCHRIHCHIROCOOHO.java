/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import lombok.Generated;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    private String id;
    private String name;

    @Override
    public void load(JsonObject jsonObject) {
        this.id = jsonObject.get("id").getAsString();
        this.name = jsonObject.get("name").getAsString();
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject.add("minecraftProfile", jsonObject2);
        jsonObject2.addProperty("id", this.id);
        jsonObject2.addProperty("name", this.name);
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public void setId(String string) {
        this.id = string;
    }

    @Generated
    public void setName(String string) {
        this.name = string;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO)) {
            return false;
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = (ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object;
        if (!iCOIIRIRRICCHHCCHRIHCHIROCOOHO.canEqual(this)) {
            return false;
        }
        String string = this.getId();
        String string2 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getId();
        if (string == null ? string2 != null : !((Object)string).equals(string2)) {
            return false;
        }
        String string3 = this.getName();
        String string4 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getName();
        if (string3 == null ? string4 != null : !((Object)string3).equals(string4)) {
            return false;
        }
        return true;
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        String string = this.getId();
        n2 = n2 * 59 + (string == null ? 43 : ((Object)string).hashCode());
        String string2 = this.getName();
        n2 = n2 * 59 + (string2 == null ? 43 : ((Object)string2).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "MinecraftProfile(id=" + this.getId() + ", name=" + this.getName() + ")";
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, String string2) {
        super();
        this.id = string;
        this.name = string2;
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }
}
