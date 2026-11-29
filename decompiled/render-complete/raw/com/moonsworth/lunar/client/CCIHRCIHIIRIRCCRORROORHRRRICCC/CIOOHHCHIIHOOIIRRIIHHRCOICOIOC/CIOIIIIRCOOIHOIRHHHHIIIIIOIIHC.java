/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.websocket.conversation.v1.ConversationMessageEmbed;
import com.lunarclient.websocket.conversation.v1.ImageEmbed;
import com.lunarclient.websocket.conversation.v1.LinkPreviewEmbed;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import java.time.Instant;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public abstract class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final String HCHCIHCRHICRHOCIHCIRCOCOOOCRIR;
    private final String RCCCCIRORCCCORRIRHOORCHICRCCRI;
    @Nullable
    private final Instant HHOCIIIIIRRIHIHICIIOIHOICOORII;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, String string2, @Nullable Instant instant) {
        super();
        this.HCHCIHCRHICRHOCIHCIRCOCOOOCRIR = string;
        this.RCCCCIRORCCCORRIRHOORCHICRCCRI = string2;
        this.HHOCIIIIIRRIHIHICIIOIHOICOORII = instant;
    }

    @Nullable
    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationMessageEmbed conversationMessageEmbed) {
        return switch (conversationMessageEmbed.getEmbedCase()) {
            case ConversationMessageEmbed.EmbedCase.IMAGE -> {
                ImageEmbed var1_1 = conversationMessageEmbed.getImage();
                yield new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1_1.getRawUrl(), var1_1.getProxiedUrl(), var1_1.getMimeType(), OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessageEmbed.getCapturedAt()));
            }
            case ConversationMessageEmbed.EmbedCase.LINK_PREVIEW -> {
                LinkPreviewEmbed var1_2 = conversationMessageEmbed.getLinkPreview();
                yield new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1_2.getRawUrl(), var1_2.getProxiedUrl(), var1_2.getTitle(), var1_2.getDescription(), var1_2.getSiteName(), var1_2.getContentType(), OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessageEmbed.getCapturedAt()));
            }
            default -> null;
        };
    }

    public abstract CRRRHIIOROHIIOHRHHHRHOHIHCROHC OCRHHRICIIIIIHRICRCOOOHHOIIIIO();

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", this.OCRHHRICIIIIIHRICRCOOOHHOIIIIO().name());
        jsonObject.addProperty("rawUrl", this.HCHCIHCRHICRHOCIHCIRCOCOOOCRIR);
        jsonObject.addProperty("proxiedUrl", this.RCCCCIRORCCCORRIRHOORCHICRCCRI);
        if (this.HHOCIIIIIRRIHIHICIIOIHOICOORII != null) {
            jsonObject.addProperty("capturedAtMs", this.HHOCIIIIIRRIHIHICIIOIHOICOORII.toEpochMilli());
        }
        return jsonObject;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        private final String IRCHIRCOOOOHICHOIRROHRCRRIOOHR;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String string3, @Nullable Instant instant) {
            super(string, string2, instant);
            this.IRCHIRCOOOOHICHOIRROHRCRRIOOHR = string3;
        }

        @Override
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OCRHHRICIIIIIHRICRCOOOHHOIIIIO() {
            return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IMAGE;
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            jsonObject.addProperty("mimeType", this.IRCHIRCOOOOHICHOIRROHRCRRIOOHR);
            return jsonObject;
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        private final String CHOCICRHOHCCRORIOHOOCHHRIIIROO;
        private final String CCRHCICHIIHIHCRRCOHCCHHRICOIIC;
        private final String OIIOOHHCCIOCCHCORCRCIRRIOHHIOC;
        private final String IHHOOOCORRCIRCHICRORCICICOIOOO;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2, String string3, String string4, String string5, String string6, @Nullable Instant instant) {
            super(string, string2, instant);
            this.CHOCICRHOHCCRORIOHOOCHHRIIIROO = string3;
            this.CCRHCICHIIHIHCRRCOHCCHHRICOIIC = string4;
            this.OIIOOHHCCIOCCHCORCRCIRRIOHHIOC = string5;
            this.IHHOOOCORRCIRCHICRORCICICOIOOO = string6;
        }

        @Override
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OCRHHRICIIIIIHRICRCOOOHHOIIIIO() {
            return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.LINK_PREVIEW;
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            jsonObject.addProperty("title", this.CHOCICRHOHCCRORIOHOOCHHRIIIROO);
            jsonObject.addProperty("description", this.CCRHCICHIIHIHCRRCOHCCHHRICOIIC);
            jsonObject.addProperty("siteName", this.OIIOOHHCCIOCCHCORCRCIRRIOHHIOC);
            jsonObject.addProperty("mimeType", this.IHHOOOCORRCIRCHICRORCICICOIOOO);
            return jsonObject;
        }

        @Generated
        public String getTitle() {
            return this.CHOCICRHOHCCRORIOHOOCHHRIIIROO;
        }

        @Generated
        public String getDescription() {
            return this.CCRHCICHIIHIHCRRCOHCCHHRICOIIC;
        }
    }

    public static enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        IMAGE,
        LINK_PREVIEW;


        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        }

        static {
        }
    }
}

