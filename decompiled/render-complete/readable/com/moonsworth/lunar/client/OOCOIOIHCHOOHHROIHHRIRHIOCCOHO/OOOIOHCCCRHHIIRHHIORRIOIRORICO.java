/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.websocket.friend.v1.FriendRequest;
import com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import java.time.Instant;
import java.util.UUID;
import lombok.Generated;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final UUID uuid;
    private final String IIHHHHOIIIOOOOIORIICICCICOCOOO;
    private Instant OICCIIRIHIOIRIHRCHRRCIORHIRCCR;
    private int IHIHHIRICCOIOOOOIROIOORHOOCHII;
    private int COCRRRICRRROHHRROIIHOCRCICIRRH;
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCROCHOICORCROHOHRCIOIIRRHRRHR;
    private String rank;

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uuid", this.uuid.toString());
        jsonObject.addProperty("username", this.IIHHHHOIIIOOOOIORIICICCICOCOOO);
        if (this.RCROCHOICORCROHOHRCIOIIRRHRRHR != null) {
            jsonObject.add("badge", this.RCROCHOICORCROHOHRCIOIIRRHRRHR.RIOHOIRRRCCHRIOOHOOCORHIHCHRCC());
        }
        if (this.rank != null) {
            jsonObject.addProperty("rank", this.rank);
        }
        jsonObject.addProperty("timeSent", OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO(this.OICCIIRIHIOIRIHRCHRRCIORHIRCCR));
        jsonObject.addProperty("timeSentMs", this.OICCIIRIHIOIRIHRCHRRCIORHIRCCR.getEpochSecond() * 1000L);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("isLunarPlus", this.COCRRRICRRROHHRROIIHOCRCICIRRH != 0);
        jsonObject2.addProperty("plusColor", String.format("#%06X", 0xFFFFFF & this.COCRRRICRRROHHRROIIHOCRCICIRRH));
        jsonObject2.addProperty("logoColor", String.format("#%06X", 0xFFFFFF & this.IHIHHIRICCOIOOOOIROIOORHOOCHII));
        jsonObject.add("lunarPlus", jsonObject2);
        return jsonObject;
    }

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequest friendRequest) {
        return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequest.getPlayer().getUuid()), friendRequest.getPlayer().getUsername(), OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequest.getSentAt()), friendRequest.getPlayerLogoColor().getColor(), friendRequest.getPlayerPlusColor().getColor(), friendRequest.getPlayerBadgeId() > 0 ? (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(friendRequest.getPlayerBadgeId()) : null, friendRequest.getPlayerRankName());
    }

    @Generated
    public UUID OHOCHHIRIOHRROOHICCRIROIIROCRR() {
        return this.uuid;
    }

    @Generated
    public String getUsername() {
        return this.IIHHHHOIIIOOOOIORIICICCICOCOOO;
    }

    @Generated
    public Instant ICIIIIOCIOHRORRHCCOHCHRIHHHRHR() {
        return this.OICCIIRIHIOIRIHRCHRRCIORHIRCCR;
    }

    @Generated
    public int HHOHORCRHHHOOCCRORORORHIHIIHII() {
        return this.IHIHHIRICCOIOOOOIROIOORHOOCHII;
    }

    @Generated
    public int IOIIOOORHIIOIRCRIHRRRCCORCOCHR() {
        return this.COCRRRICRRROHHRROIIHOCRCICIRRH;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOHRIHCCHICIHHHIIHOIHOHHIHRRRH() {
        return this.RCROCHOICORCROHOHRCIOIIRRHRRHR;
    }

    @Generated
    public String IHCHICCOIOOCRIHIHCCHIICCRCORCI() {
        return this.rank;
    }

    @Generated
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO(UUID uUID, String string, Instant instant, int n, int n2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string2) {
        super();
        this.uuid = uUID;
        this.IIHHHHOIIIOOOOIORIICICCICOCOOO = string;
        this.OICCIIRIHIOIRIHRCHRRCIORHIRCCR = instant;
        this.IHIHHIRICCOIOOOOIROIOORHOOCHII = n;
        this.COCRRRICRRROHHRROIIHOCRCICIRRH = n2;
        this.RCROCHOICORCROHOHRCIOIIRRHRRHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.rank = string2;
    }
}

