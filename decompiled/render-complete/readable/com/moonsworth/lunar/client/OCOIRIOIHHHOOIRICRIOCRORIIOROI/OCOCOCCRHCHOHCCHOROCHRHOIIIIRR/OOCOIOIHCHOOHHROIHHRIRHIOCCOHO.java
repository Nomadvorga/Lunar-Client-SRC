/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.common.v1.UserSocialPlatform;
import com.lunarclient.websocket.socials.v1.LinkedSocial;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import java.util.List;
import javax.annotation.Nullable;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    final private String IORIOROORIOIOOOCRHRICOCCCRCROC;
    final private String HOCIRHRCOORCCCHIHICCRIIRCRROHI;
    final private UserSocialPlatform OCCCOHCRIICRRHROHHICRHIIRIHIHR;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRROCRRHHRHICRHIHHIOCCORHRHOHC;
    @Nullable
    private LinkedSocial CRIROROCIHCRIOIICCRHROHHIRCHHR;
    final private List<Integer> OORHIHIIIORRRRRRIIOICOIIRIHOOR;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2, UserSocialPlatform userSocialPlatform, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this(string, string2, userSocialPlatform, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, null);
    }

    @Override
    public JsonElement provide() {
        JsonElement jsonElement;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("platform", this.OCCCOHCRIICRRHROHHICRHIIRIHIHR.name());
        jsonObject.addProperty("name", this.HOCIRHRCOORCCCHIHICCRIIRCRROHI);
        jsonObject.addProperty("icon", this.HRROCRRHHRHICRHIHHIOCCORHRHOHC.ordinal());
        if (this.CRIROROCIHCRIOIICCRHROHHIRCHHR != null) {
            String string;
            jsonElement = new JsonObject();
            String string2 = OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getLinkedAt()));
            ((JsonObject)jsonElement).addProperty("linkedAt", string2);
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("username", this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getSocial().getUsername());
            jsonObject2.addProperty("avatar", this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getSocial().getAvatar());
            ((JsonObject)jsonElement).add("userSocial", jsonObject2);
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("isMember", this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getCommunity().getIsMember());
            if (this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getCommunity().hasJoinedAt()) {
                string = OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getCommunity().getJoinedAt()));
                jsonObject3.addProperty("joinedAt", string);
            }
            if (this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getCommunity().hasLeftAt()) {
                string = OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getCommunity().getLeftAt()));
                jsonObject3.addProperty("leftAt", string);
            }
            jsonObject3.addProperty("hasFlair", this.CRIROROCIHCRIOIICCRHROHHIRCHHR.getCommunity().getHasFlair());
            ((JsonObject)jsonElement).add("community", jsonObject3);
            jsonObject.add("linkedSocial", jsonElement);
        }
        if (this.OORHIHIIIORRRRRRIIOICOIIRIHOOR != null) {
            jsonElement = new JsonArray();
            this.OORHIHIIIORRRRRRIIOICOIIRIHOOR.forEach(((JsonArray)jsonElement)::add);
            jsonObject.add("cosmeticRewards", jsonElement);
        }
        return jsonObject;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2, UserSocialPlatform userSocialPlatform, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, List<Integer> list) {
        super();
        this.IORIOROORIOIOOOCRHRICOCCCRCROC = string;
        this.HOCIRHRCOORCCCHIHICCRIIRCRROHI = string2;
        this.OCCCOHCRIICRRHROHHICRHIIRIHIHR = userSocialPlatform;
        this.HRROCRRHHRHICRHIHHIOCCORHRHOHC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.OORHIHIIIORRRRRRIIOICOIIRIHOOR = list;
    }

    @Generated
    public String getId() {
        return this.IORIOROORIOIOOOCRHRICOCCCRCROC;
    }

    @Generated
    public String getName() {
        return this.HOCIRHRCOORCCCHIHICCRIIRCRROHI;
    }

    @Generated
    public UserSocialPlatform getPlatform() {
        return this.OCCCOHCRIICRRHROHHICRHIIRIHIHR;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable LinkedSocial linkedSocial) {
        this.CRIROROCIHCRIOIICCRHROHHIRCHHR = linkedSocial;
    }
}

