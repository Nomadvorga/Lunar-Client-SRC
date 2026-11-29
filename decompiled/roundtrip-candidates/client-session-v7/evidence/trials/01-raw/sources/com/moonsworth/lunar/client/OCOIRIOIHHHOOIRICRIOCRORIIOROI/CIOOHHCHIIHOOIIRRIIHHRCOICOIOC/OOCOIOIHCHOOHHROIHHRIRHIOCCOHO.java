/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    private String RRORRICCHIRROCCICOHIRROCCOCHOR = null;
    private boolean OOICOHRICHHHRCIORHCCHCRRRRRRRO = false;
    private boolean HCIOHOIRRCICCIIOCCRCOHIICCCIHC = false;
    private boolean CHOCHCCOOHRHIHIOOHHHIIHCIRROCI = false;
    private boolean persistent = true;
    private JsonArray CRRRCICCIHCCROOROIRRHOCORCCICI = new JsonArray();

    @Override
    public void load(JsonObject jsonObject) {
        if (jsonObject.has("avatar") && !jsonObject.get("avatar").isJsonNull()) {
            this.RRORRICCHIRROCCICOHIRROCCOCHOR = jsonObject.get("avatar").getAsString();
        }
        this.OOICOHRICHHHRCIORHCCHCRRRRRRRO = jsonObject.get("eligibleForMigration").getAsBoolean();
        this.HCIOHOIRRCICCIIOCCRCOHIICCCIHC = jsonObject.get("hasMultipleProfiles").getAsBoolean();
        this.CHOCHCCOOHRHIHIOOHHHIIHCIRROCI = jsonObject.get("legacy").getAsBoolean();
        this.persistent = jsonObject.get("persistent").getAsBoolean();
        this.CRRRCICCIHCCROOROIRRHOCORCCICI = jsonObject.getAsJsonArray("userProperites");
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        if (this.RRORRICCHIRROCCICOHIRROCCOCHOR != null) {
            jsonObject.addProperty("avatar", this.RRORRICCHIRROCCICOHIRROCCOCHOR);
        }
        jsonObject.addProperty("eligibleForMigration", this.OOICOHRICHHHRCIORHCCHCRRRRRRRO);
        jsonObject.addProperty("hasMultipleProfiles", this.HCIOHOIRRCICCIIOCCRCOHIICCCIHC);
        jsonObject.addProperty("legacy", this.CHOCHCCOOHRHIHIOOHHHIIHCIRROCI);
        jsonObject.addProperty("persistent", this.persistent);
        jsonObject.add("userProperites", this.CRRRCICCIHCCROOROIRRHOCORCCICI);
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }
}

