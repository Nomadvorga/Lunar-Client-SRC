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
import com.lunarclient.websocket.conversation.v1.ConversationImage;
import com.lunarclient.websocket.conversation.v1.ConversationMessageContents;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public abstract class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    final private List<String> OORCHICOOIRCHHOCCCIHOIHCOROORO;
    @Nullable
    final private com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IIRHRCRRORCHCOCCRRHIIHHCOORIRH;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(List<String> list, @Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        super();
        this.OORCHICOOIRCHHOCCCIHOIHCOROORO = List.copyOf(list);
        this.IIRHRCRRORCHCOCCRRHIIHHCOORIRH = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
    }

    @Nullable
    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationMessageContents conversationMessageContents) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (ConversationImage object : conversationMessageContents.getImagesList()) {
            arrayList.add(object.getUrl());
        }
        Iterator<ConversationImage> iterator = conversationMessageContents.hasEmbed() ? com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessageContents.getEmbed()) : null;
        switch (conversationMessageContents.getContentsCase()) {
            case PLAIN_TEXT: {
                return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessageContents.getPlainText(), (List<String>)arrayList, (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)((Object)iterator));
            }
            case STICKER: {
                return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationMessageContents.getSticker().getId(), conversationMessageContents.getSticker().getUrl(), conversationMessageContents.getSticker().getName()), (List<String>)arrayList, (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)((Object)iterator));
            }
            case SYSTEM: {
                HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessageContents.getSystem());
                if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null) {
                    return null;
                }
                return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(hRIIORRRCCIIHRRIOHOHHIHROCIOHI, (List<String>)arrayList, (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)((Object)iterator));
            }
        }
        return null;
    }

    public abstract ICOIIRIRRICCHHCCHRIHCHIROCOOHO CROIRHOORCIOOCCCROOCIIROIRCCCI();

    public abstract String IROOHRIOIHRHHHIRORHHCIIRCCOCOR();

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", this.CROIRHOORCIOOCCCROOCIIROIRCCCI().name());
        JsonArray jsonArray = new JsonArray();
        this.OORCHICOOIRCHHOCCCIHOIHCOROORO.forEach(jsonArray::add);
        jsonObject.add("imageUrls", jsonArray);
        if (this.IIRHRCRRORCHCOCCRRHIIHHCOORIRH != null) {
            jsonObject.add("embed", this.IIRHRCRRORCHCOCCRRHIIHHCOORIRH.provide());
        }
        return jsonObject;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        final private String RIRHOIRCOORHOOOHIHRRHROCHOCIRO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, List<String> list, @Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            super(list, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
            this.RIRHOIRCOORHOOOHIHRRHROCHOCIRO = string;
        }

        @Override
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO CROIRHOORCIOOCCCROOCIIROIRCCCI() {
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.PLAIN_TEXT;
        }

        @Override
        public String IROOHRIOIHRHHHIRORHHCIIRCCOCOR() {
            return this.RIRHOIRCOORHOOOHIHRRHROCHOCIRO;
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            jsonObject.addProperty("plainText", this.RIRHOIRCOORHOOOHIHRRHROCHOCIRO);
            return jsonObject;
        }
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CCIRCIHHOOHIRRRHHOCIIHHHCORHOR;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, List<String> list, @Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            super(list, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
            this.CCIRCIHHOOHIRRRHHOCIIHHHCORHOR = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }

        @Override
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO CROIRHOORCIOOCCCROOCIIROIRCCCI() {
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.STICKER;
        }

        @Override
        public String IROOHRIOIHRHHHIRORHHCIIRCCOCOR() {
            return this.CCIRCIHHOOHIRRRHHOCIIHHHCORHOR.name();
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("id", this.CCIRCIHHOOHIRRRHHOCIIHHHCORHOR.id());
            jsonObject2.addProperty("url", this.CCIRCIHHOOHIRRRHHOCIIHHHCORHOR.url());
            jsonObject2.addProperty("name", this.CCIRCIHHOOHIRRRHHOCIIHHHCORHOR.name());
            jsonObject.add("sticker", jsonObject2);
            return jsonObject;
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        final private String HHHHCRIIRHHHCRCHCCOCOHROOIHIII;
        final private String CRORHOCIHRRHHHCRRICCIOROOOORCR;
        final private String RIRIIHOHHHROIROCRICRRCOORCHOOH;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2, String string3) {
            super();
            this.HHHHCRIIRHHHCRCHCCOCOHROOIHIII = string;
            this.CRORHOCIHRRHHHCRRICCIOROOOORCR = string2;
            this.RIRIIHOHHHROIROCRICRRCOORCHOOH = string3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "id;url;name", "HHHHCRIIRHHHCRCHCCOCOHROOIHIII", "CRORHOCIHRRHHHCRRICCIOROOOORCR", "RIRIIHOHHHROIROCRICRRCOORCHOOH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "id;url;name", "HHHHCRIIRHHHCRCHCCOCOHROOIHIII", "CRORHOCIHRRHHHCRRICCIOROOOORCR", "RIRIIHOHHHROIROCRICRRCOORCHOOH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "id;url;name", "HHHHCRIIRHHHCRCHCCOCOHROOIHIII", "CRORHOCIHRRHHHCRRICCIOROOOORCR", "RIRIIHOHHHROIROCRICRRCOORCHOOH"}, this, object);
        }

        public String id() {
            return this.HHHHCRIIRHHHCRCHCCOCOHROOIHIII;
        }

        public String url() {
            return this.CRORHOCIHRRHHHCRRICCIOROOOORCR;
        }

        public String name() {
            return this.RIRIIHOHHHROIROCRICRRCOORCHOOH;
        }
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        final private HRIIORRRCCIIHRRIOHOHHIHROCIOHI ROHICROORIHOHRCHCOHCOCIORHCIIR;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, List<String> list, @Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            super(list, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
            this.ROHICROORIHOHRCHCOHCOCIORHCIIR = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        }

        @Override
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO CROIRHOORCIOOCCCROOCIIROIRCCCI() {
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.SYSTEM;
        }

        @Override
        public String IROOHRIOIHRHHHIRORHHCIIRCCOCOR() {
            return this.ROHICROORIHOHRCHCOHCOCIORHCIIR.HIIHRCHIIHCIHCCHCCORRORRORHRRR();
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            jsonObject.add("systemEvent", this.ROHICROORIHOHRCHCOHCOCIORHCIIR.provide());
            return jsonObject;
        }

        @Generated
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CORIIHRHHORHIOHRHOIHOICRRCOORC() {
            return this.ROHICROORIHOHRCHCOHCOCIORHCIIR;
        }
    }

    public static enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        PLAIN_TEXT,
        STICKER,
        SYSTEM;


        private ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        }

        static {
        }
    }
}

