/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.websocket.conversation.v1.ConversationParticipant;
import com.lunarclient.websocket.conversation.v1.ConversationSender;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import java.util.UUID;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    final private UUID COHHRCIRHHHHOHIRCHRRHHHICHHOHH;
    final private String CIRRRRIHCHIIHHRCOIRRROORRORIIO;
    private int IHIHHIRICCOIOOOOIROIOORHOOCHII;
    private int COCRRRICRRROHHRROIIHOCRCICIRRH;
    private String ROOCIIIRORIIIIRIOCOIROIRICIICI = "";
    private boolean IICROOOHRRRRCHRCCRIHIHIRCHCCCI;
    @Nullable
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCROCHOICORCROHOHRCIOIIRRHRRHR = null;

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationParticipant conversationParticipant) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationParticipant.getPlayer().getUuid()), conversationParticipant.getPlayer().getUsername(), conversationParticipant.getLogoColor().getColor(), conversationParticipant.getPlusColor().getColor(), conversationParticipant.getRankName(), conversationParticipant.getIsRadioPremium(), conversationParticipant.getBadgeId() > 0 ? (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(conversationParticipant.getBadgeId()) : null);
    }

    @Nullable
    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationSender conversationSender) {
        if (conversationSender.getSenderCase() != ConversationSender.SenderCase.PLAYER) {
            return null;
        }
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationSender.getPlayer().getUuid()), conversationSender.getPlayer().getUsername());
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UuidAndUsername uuidAndUsername) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uuidAndUsername.getUuid()), uuidAndUsername.getUsername());
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uuid", this.COHHRCIRHHHHOHIRCHRRHHHICHHOHH.toString());
        jsonObject.addProperty("username", this.CIRRRRIHCHIIHHRCOIRRROORRORIIO);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("isLunarPlus", this.COCRRRICRRROHHRROIIHOCRCICIRRH != 0);
        jsonObject2.addProperty("plusColor", String.format("#%06X", 0xFFFFFF & this.COCRRRICRRROHHRROIIHOCRCICIRRH));
        jsonObject2.addProperty("logoColor", String.format("#%06X", 0xFFFFFF & this.IHIHHIRICCOIOOOOIROIOORHOOCHII));
        jsonObject.add("lunarPlus", jsonObject2);
        jsonObject.addProperty("rankName", this.ROOCIIIRORIIIIRIOCOIROIRICIICI);
        jsonObject.addProperty("radioPremium", this.IICROOOHRRRRCHRCCRIHIHIRCHCCCI);
        if (this.RCROCHOICORCROHOHRCIOIIRRHRRHR != null) {
            jsonObject.add("badge", this.RCROCHOICORCROHOHRCIOIIRRHRRHR.provide());
        }
        return jsonObject;
    }

    @Generated
    public UUID OHOCHHIRIOHRROOHICCRIROIIROCRR() {
        return this.COHHRCIRHHHHOHIRCHRRHHHICHHOHH;
    }

    @Generated
    public String getUsername() {
        return this.CIRRRRIHCHIIHHRCOIRRROORRORIIO;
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
    public String getRankName() {
        return this.ROOCIIIRORIIIIRIOCOIROIRICIICI;
    }

    @Generated
    public boolean CIOCIROIHIICRORIOOOOHCCICHIHCI() {
        return this.IICROOOHRRRRCHRCCRIHIHIRCHCCCI;
    }

    @Nullable
    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOHRIHCCHICIHHHIIHOIHOHHIHRRRH() {
        return this.RCROCHOICORCROHOHRCIOIIRRHRRHR;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID, String string) {
        super();
        this.COHHRCIRHHHHOHIRCHRRHHHICHHOHH = uUID;
        this.CIRRRRIHCHIIHHRCOIRRROORRORIIO = string;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID, String string, int n, int n2, String string2, boolean bl, @Nullable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.COHHRCIRHHHHOHIRCHRRHHHICHHOHH = uUID;
        this.CIRRRRIHCHIIHHRCOIRRROORRORIIO = string;
        this.IHIHHIRICCOIOOOOIROIOORHOOCHII = n;
        this.COCRRRICRRROHHRROIIHOCRCICIRRH = n2;
        this.ROOCIIIRORIIIIRIOCOIROIRICIICI = string2;
        this.IICROOOHRRRRCHRCCRIHIHIRCHCCCI = bl;
        this.RCROCHOICORCROHOHRCIOIIRRHRRHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }
}

