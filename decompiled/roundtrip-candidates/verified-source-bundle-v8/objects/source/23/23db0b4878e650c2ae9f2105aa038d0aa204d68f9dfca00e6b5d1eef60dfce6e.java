/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.websocket.conversation.v1.LunarEmoji;
import com.lunarclient.websocket.conversation.v1.LunarEmojiCategory;
import com.lunarclient.websocket.conversation.v1.LunarSticker;
import com.lunarclient.websocket.conversation.v1.LunarStickerPack;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private int CHRHOHIOHIRCCCOOCROHHOHCCCOCOC;
    private int IHORHRHRCHIHORIIHIOHHIHHHHHRIO;
    private int RIOROICORRIOHHIOOHOORCHOOOCROO;
    private final List<LunarStickerPack> IHOCHHHICHHCCRHOOCIIRCHCORCCHI = new ArrayList<LunarStickerPack>();
    private final List<LunarEmojiCategory> OHOORCRRHHCICROHIRIHRCHCHRHCRR = new ArrayList<LunarEmojiCategory>();

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, int n3, List<LunarStickerPack> list, List<LunarEmojiCategory> list2) {
        this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC = n;
        this.IHORHRHRCHIHORIIHIOHHIHHHHHRIO = n2;
        this.RIOROICORRIOHHIOOHOORCHOOOCROO = n3;
        this.IHOCHHHICHHCCRHOOCIIRCHCORCCHI.clear();
        this.IHOCHHHICHHCCRHOOCIIRCHCORCCHI.addAll(list);
        this.OHOORCRRHHCICROHIRIHRCHCHRHCRR.clear();
        this.OHOORCRRHHCICROHIRIHRCHCHRHCRR.addAll(list2);
    }

    public void clear() {
        this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC = 0;
        this.IHORHRHRCHIHORIIHIOHHIHHHHHRIO = 0;
        this.RIOROICORRIOHHIOOHOORCHOOOCROO = 0;
        this.IHOCHHHICHHCCRHOOCIIRCHCORCCHI.clear();
        this.OHOORCRRHHCICROHIRIHRCHCHRHCRR.clear();
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("participantLimit", this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC);
        jsonObject.addProperty("totalConversations", this.IHORHRHRCHIHORIIHIOHHIHHHHHRIO);
        jsonObject.addProperty("maxMessageLength", this.RIOROICORRIOHHIOOHOORCHOOOCROO);
        JsonArray jsonArray = new JsonArray();
        this.IHOCHHHICHHCCRHOOCIIRCHCORCCHI.forEach(lunarStickerPack -> jsonArray.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((LunarStickerPack)lunarStickerPack)));
        jsonObject.add("stickerPacks", jsonArray);
        JsonArray jsonArray2 = new JsonArray();
        this.OHOORCRRHHCICROHIRIHRCHCHRHCRR.forEach(lunarEmojiCategory -> jsonArray2.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((LunarEmojiCategory)lunarEmojiCategory)));
        jsonObject.add("emojiCategories", jsonArray2);
        return jsonObject;
    }

    private JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LunarStickerPack lunarStickerPack) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", lunarStickerPack.getId());
        jsonObject.addProperty("name", lunarStickerPack.getName());
        jsonObject.addProperty("iconUrl", lunarStickerPack.getIconUrl());
        JsonArray jsonArray = new JsonArray();
        lunarStickerPack.getStickersList().forEach(lunarSticker -> jsonArray.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((LunarSticker)lunarSticker)));
        jsonObject.add("stickers", jsonArray);
        return jsonObject;
    }

    private JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LunarSticker lunarSticker) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", lunarSticker.getId());
        jsonObject.addProperty("url", lunarSticker.getUrl());
        jsonObject.addProperty("name", lunarSticker.getName());
        return jsonObject;
    }

    private JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LunarEmojiCategory lunarEmojiCategory) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", lunarEmojiCategory.getId());
        jsonObject.addProperty("name", lunarEmojiCategory.getName());
        jsonObject.addProperty("iconUrl", lunarEmojiCategory.getIconUrl());
        JsonArray jsonArray = new JsonArray();
        lunarEmojiCategory.getEmojisList().forEach(lunarEmoji -> jsonArray.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((LunarEmoji)lunarEmoji)));
        jsonObject.add("emojis", jsonArray);
        return jsonObject;
    }

    private JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LunarEmoji lunarEmoji) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", lunarEmoji.getId());
        jsonObject.addProperty("url", lunarEmoji.getUrl());
        jsonObject.addProperty("name", lunarEmoji.getName());
        return jsonObject;
    }

    @Generated
    public int getParticipantLimit() {
        return this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC;
    }

    @Generated
    public int getTotalConversations() {
        return this.IHORHRHRCHIHORIIHIOHHIHHHHHRIO;
    }

    @Generated
    public int getMaxMessageLength() {
        return this.RIOROICORRIOHHIOOHOORCHOOOCROO;
    }

    @Generated
    public List<LunarStickerPack> OHIORHRCIIICOCIIOORHRCRHHRIOHC() {
        return this.IHOCHHHICHHCCRHOOCIIRCHCORCCHI;
    }

    @Generated
    public List<LunarEmojiCategory> CRORHICCIICIROCIIIIHRHOICRRCOR() {
        return this.OHOORCRRHHCICROHIRIHRCHCHRHCRR;
    }

    @Generated
    public void CHRRHRRRCCCHRCCIHCICCCIHCIRICC(int n) {
        this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC = n;
    }

    @Generated
    public void HRICHRORCCRRRCRIHIRIICHOOORHCI(int n) {
        this.IHORHRHRCHIHORIIHIOHHIHHHHHRIO = n;
    }

    @Generated
    public void OIOOORRIHHRHOOIICHOCHIROCCCIRO(int n) {
        this.RIOROICORRIOHHIOOHOORCHOOOCROO = n;
    }
}

