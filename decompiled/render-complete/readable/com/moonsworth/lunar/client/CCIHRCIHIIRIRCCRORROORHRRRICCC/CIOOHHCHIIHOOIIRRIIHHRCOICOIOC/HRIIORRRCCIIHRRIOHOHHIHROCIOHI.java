/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.websocket.conversation.v1.ConversationSender;
import com.lunarclient.websocket.conversation.v1.SystemMessage;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public abstract class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    @Nullable
    public static HRIIORRRCCIIHRRIOHOHHIHROCIOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SystemMessage systemMessage) {
        com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = null;
        if (systemMessage.hasActor() && systemMessage.getActor().getSenderCase() == ConversationSender.SenderCase.PLAYER) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(systemMessage.getActor());
        }
        switch (systemMessage.getEventCase()) {
            case PINNED: {
                return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(systemMessage.getPinned().getPinnedMessageId()));
            }
            case INVITE: {
                ArrayList<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> arrayList = new ArrayList<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
                systemMessage.getInvite().getInviteesList().forEach(uuidAndUsername -> arrayList.add(com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uuidAndUsername)));
                return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, arrayList);
            }
            case LEAVE: {
                return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(systemMessage.getLeave().getPlayer()));
            }
            case NAME_CHANGE: {
                return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, systemMessage.getNameChange().getNewName());
            }
            case ICON_CHANGE: {
                return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, systemMessage.getIconChange().getNewIconUrl());
            }
        }
        return null;
    }

    public abstract HRIIORRRCCIIHRRIOHOHHIHROCIOHI OIOHICCIRRCOIIHIHRHCHCHOROHHHR();

    @Nullable
    public abstract com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIIOOHRHIOIIHROIOCOHOCHCIRCRCO();

    public abstract String HIIHRCHIIHCIHCCHCCORRORRORHRRR();

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", this.OIOHICCIRRCOIIHIHRHCHCHOROHHHR().name());
        jsonObject.addProperty("plainText", this.HIIHRCHIIHCIHCCHCCORRORRORHRRR());
        if (this.OIIOOHRHIOIIHROIOCOHOCHCIRCRCO() != null) {
            jsonObject.add("actor", this.OIIOOHRHIOIIHROIOCOHOCHCIRCRCO().provide());
        }
        return jsonObject;
    }

    public static class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        @Nullable
        final private com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCIIHRICICOCCICOHIIHCCOROHIOH;
        final private UUID HRIIIICOIOOORRCOHRCHOICRHCROCI;

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, UUID uUID) {
            super();
            this.OOCIIHRICICOCCICOHIIHCCOROHIOH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            this.HRIIIICOIOOORRCOHRCHOICRHCROCI = uUID;
        }

        @Override
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI OIOHICCIRRCOIIHIHRHCHCHOROHHHR() {
            return HRIIORRRCCIIHRRIOHOHHIHROCIOHI.PINNED;
        }

        @Override
        @Nullable
        public com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIIOOHRHIOIIHROIOCOHOCHCIRCRCO() {
            return this.OOCIIHRICICOCCICOHIIHCCOROHIOH;
        }

        @Override
        public String HIIHRCHIIHCIHCCHCCORRORRORHRRR() {
            return "pinned a message";
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            jsonObject.addProperty("pinnedMessageId", this.HRIIIICOIOOORRCOHRCHOICRHCROCI.toString());
            return jsonObject;
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        @Nullable
        final private com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHCCHOIROOIHCRIROICCHIHIHHHRIC;
        final private List<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> HCIHHICRCIRCRCRHIIIRHHRCCCRIRH;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, List<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list) {
            super();
            this.HHCCHOIROOIHCRIROICCHIHIHHHRIC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            this.HCIHHICRCIRCRCRHIIIRHHRCCCRIRH = List.copyOf(list);
        }

        @Override
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI OIOHICCIRRCOIIHIHRHCHCHOROHHHR() {
            return HRIIORRRCCIIHRRIOHOHHIHROCIOHI.INVITE;
        }

        @Override
        @Nullable
        public com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIIOOHRHIOIIHROIOCOHOCHCIRCRCO() {
            return this.HHCCHOIROOIHCRIROICCHIHIHHHRIC;
        }

        @Override
        public String HIIHRCHIIHCIHCCHCCORRORRORHRRR() {
            return "invited";
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            JsonArray jsonArray = new JsonArray();
            this.HCIHHICRCIRCRCRHIIIRHHRCCCRIRH.forEach(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> jsonArray.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.provide()));
            jsonObject.add("invitees", jsonArray);
            return jsonObject;
        }
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        @Nullable
        final private com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HOIRICCOIRIHRCRHOHORRHRRRCROCR;
        final private com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCHOORICIHCHHOCRCORRHHORCOHOCR;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2) {
            super();
            this.HOIRICCOIRIHRCRHOHORRHRRRCROCR = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            this.HCHOORICIHCHHOCRCORRHHORCOHOCR = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2;
        }

        @Override
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI OIOHICCIRRCOIIHIHRHCHCHOROHHHR() {
            return HRIIORRRCCIIHRRIOHOHHIHROCIOHI.LEAVE;
        }

        @Override
        @Nullable
        public com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIIOOHRHIOIIHROIOCOHOCHCIRCRCO() {
            return this.HOIRICCOIRIHRCRHOHORRHRRRCROCR;
        }

        @Override
        public String HIIHRCHIIHCIHCCHCCORRORRORHRRR() {
            return "left the conversation";
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            jsonObject.add("leftMember", this.HCHOORICIHCHHOCRCORRHHORCOHOCR.provide());
            return jsonObject;
        }
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        @Nullable
        final private com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICOOIIRRCHHRHOICOICOHOORIOHHHO;
        final private String COOIRROOOOORHCRRRRCOHROOHOOROH;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, String string) {
            super();
            this.ICOOIIRRCHHRHOICOICOHOORIOHHHO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            this.COOIRROOOOORHCRRRRCOHROOHOOROH = string;
        }

        @Override
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI OIOHICCIRRCOIIHIHRHCHCHOROHHHR() {
            return HRIIORRRCCIIHRRIOHOHHIHROCIOHI.NAME_CHANGE;
        }

        @Override
        @Nullable
        public com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIIOOHRHIOIIHROIOCOHOCHCIRCRCO() {
            return this.ICOOIIRRCHHRHOICOICOHOORIOHHHO;
        }

        @Override
        public String HIIHRCHIIHCIHCCHCCORRORRORHRRR() {
            return "changed conversation name";
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            jsonObject.addProperty("newName", this.COOIRROOOOORHCRRRRCOHROOHOOROH);
            return jsonObject;
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        @Nullable
        final private com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RIRRRCHORHCHCRHROIIOCCOHHROIIC;
        final private String CCOIIHIOCIOOCHOCHCCCHRIHHRROHI;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, String string) {
            super();
            this.RIRRRCHORHCHCRHROIIOCCOHHROIIC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            this.CCOIIHIOCIOOCHOCHCCCHRIHHRROHI = string;
        }

        @Override
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI OIOHICCIRRCOIIHIHRHCHCHOROHHHR() {
            return HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICON_CHANGE;
        }

        @Override
        @Nullable
        public com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIIOOHRHIOIIHROIOCOHOCHCIRCRCO() {
            return this.RIRRRCHORHCHCRHROIIOCCOHHROIIC;
        }

        @Override
        public String HIIHRCHIIHCIHCCHCCORRORRORHRRR() {
            return "changed conversation icon to";
        }

        @Override
        public JsonElement provide() {
            JsonObject jsonObject = super.provide().getAsJsonObject();
            jsonObject.addProperty("newIconUrl", this.CCOIIHIOCIOOCHOCHCCCHRIHHRROHI);
            return jsonObject;
        }
    }

    public static enum HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        PINNED,
        INVITE,
        LEAVE,
        NAME_CHANGE,
        ICON_CHANGE;


        private HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        }

        static {
        }
    }
}

