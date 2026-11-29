/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.websocket.conversation.v1.AddConversationParticipantsRequest;
import com.lunarclient.websocket.conversation.v1.AddConversationParticipantsResponse;
import com.lunarclient.websocket.conversation.v1.AddPinnedMessageRequest;
import com.lunarclient.websocket.conversation.v1.AddPinnedMessageResponse;
import com.lunarclient.websocket.conversation.v1.Conversation;
import com.lunarclient.websocket.conversation.v1.ConversationAddParticipantsPush;
import com.lunarclient.websocket.conversation.v1.ConversationAddPinnedMessagePush;
import com.lunarclient.websocket.conversation.v1.ConversationAddedPush;
import com.lunarclient.websocket.conversation.v1.ConversationMessage;
import com.lunarclient.websocket.conversation.v1.ConversationMessageHistoryDeletedPush;
import com.lunarclient.websocket.conversation.v1.ConversationMessagePush;
import com.lunarclient.websocket.conversation.v1.ConversationOwnerUpdatePush;
import com.lunarclient.websocket.conversation.v1.ConversationPreSendActionPush;
import com.lunarclient.websocket.conversation.v1.ConversationReference;
import com.lunarclient.websocket.conversation.v1.ConversationRemoveMessagePush;
import com.lunarclient.websocket.conversation.v1.ConversationRemoveParticipantPush;
import com.lunarclient.websocket.conversation.v1.ConversationRemovePinnedMessagePush;
import com.lunarclient.websocket.conversation.v1.ConversationRemovedPush;
import com.lunarclient.websocket.conversation.v1.ConversationSender;
import com.lunarclient.websocket.conversation.v1.ConversationService;
import com.lunarclient.websocket.conversation.v1.ConversationStub;
import com.lunarclient.websocket.conversation.v1.ConversationType;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateIconPolicyPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateIconPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateInvitePolicyPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateMessagePinningPolicyPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateNamePolicyPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateNamePush;
import com.lunarclient.websocket.conversation.v1.CreateConversationRequest;
import com.lunarclient.websocket.conversation.v1.CreateConversationResponse;
import com.lunarclient.websocket.conversation.v1.DeleteConversationMessageHistoryRequest;
import com.lunarclient.websocket.conversation.v1.DeleteConversationMessageHistoryResponse;
import com.lunarclient.websocket.conversation.v1.DeleteConversationMessageRequest;
import com.lunarclient.websocket.conversation.v1.DeleteConversationMessageResponse;
import com.lunarclient.websocket.conversation.v1.DeleteConversationRequest;
import com.lunarclient.websocket.conversation.v1.DeleteConversationResponse;
import com.lunarclient.websocket.conversation.v1.GetConversationsRequest;
import com.lunarclient.websocket.conversation.v1.GetConversationsResponse;
import com.lunarclient.websocket.conversation.v1.GetUploadUrlsRequest;
import com.lunarclient.websocket.conversation.v1.GetUploadUrlsResponse;
import com.lunarclient.websocket.conversation.v1.LoadConversationRequest;
import com.lunarclient.websocket.conversation.v1.LoadConversationResponse;
import com.lunarclient.websocket.conversation.v1.LoadPinnedMessagesRequest;
import com.lunarclient.websocket.conversation.v1.LoadPinnedMessagesResponse;
import com.lunarclient.websocket.conversation.v1.LoginResponse;
import com.lunarclient.websocket.conversation.v1.PreSendActionRequest;
import com.lunarclient.websocket.conversation.v1.PreSendActionResponse;
import com.lunarclient.websocket.conversation.v1.RemoveConversationParticipantRequest;
import com.lunarclient.websocket.conversation.v1.RemoveConversationParticipantResponse;
import com.lunarclient.websocket.conversation.v1.RemovePinnedMessageRequest;
import com.lunarclient.websocket.conversation.v1.RemovePinnedMessageResponse;
import com.lunarclient.websocket.conversation.v1.SendConversationMessageRequest;
import com.lunarclient.websocket.conversation.v1.SendConversationMessageResponse;
import com.lunarclient.websocket.conversation.v1.SetIconPolicyRequest;
import com.lunarclient.websocket.conversation.v1.SetIconPolicyResponse;
import com.lunarclient.websocket.conversation.v1.SetInvitePolicyRequest;
import com.lunarclient.websocket.conversation.v1.SetInvitePolicyResponse;
import com.lunarclient.websocket.conversation.v1.SetMessagePinningPolicyRequest;
import com.lunarclient.websocket.conversation.v1.SetMessagePinningPolicyResponse;
import com.lunarclient.websocket.conversation.v1.SetNamePolicyRequest;
import com.lunarclient.websocket.conversation.v1.SetNamePolicyResponse;
import com.lunarclient.websocket.conversation.v1.UnfocusConversationsRequest;
import com.lunarclient.websocket.conversation.v1.UnfocusConversationsResponse;
import com.lunarclient.websocket.conversation.v1.UpdateConversationIconRequest;
import com.lunarclient.websocket.conversation.v1.UpdateConversationIconResponse;
import com.lunarclient.websocket.conversation.v1.UpdateConversationNameRequest;
import com.lunarclient.websocket.conversation.v1.UpdateConversationNameResponse;
import com.lunarclient.websocket.conversation.v1.UpdateConversationOwnerRequest;
import com.lunarclient.websocket.conversation.v1.UpdateConversationOwnerResponse;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<UUID, com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO>
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    final private ICOIIRIRRICCHHCCHRIHCHIROCOOHO COICROHOOCCROCRIRHCCHORICHRRHC = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO();
    final private ConcurrentLinkedQueue<JsonObject> CIHCOCIOCHOIIOCIHICHIRIHIRIRHO = new ConcurrentLinkedQueue();
    static final private String CCROIIROORCOCOCCOOCRIHIHCHCHIR = "conversation.upsert";
    static final private String CICRRRCIHCRICHRRCROHRORICIHROH = "conversation.remove";
    static final private String CCCHCHHCRRIICIIIHRCHOHORRHRCRC = "conversation.service.update";
    static final private String RICRCCHOHHRRICCCROICHHOOORRCCH = "conversation.message.upsert";
    static final private String HROHOCHRCHCCRHCCOIOHOHCOIOCIIO = "conversation.message.remove";
    static final private String OCCCRRORRHOCHHIOOHRIIRHCCRRCCH = "conversation.messageHistory.clear";
    static final private String HOOHOHOHIORRCRIOICHROHROOHHHIR = "conversation.messages.sync";
    static final private String OIRHCCCIHRHRCIIRHOIHCRRHROHRRI = "conversation.presend.set";
    static final private String OCHOCHIIICOCHOOOOCOHHRHRHCRIOC = "conversation.presend.clear";
    static final private String OOHCIIHHOHRIHIRHROCIRHCIOICORI = "conversation.owner.update";
    static final private String HHCHROCOIOIHIROIHOOIHRCRIHOCIO = "conversation.participants.add";
    static final private String RIRICCOOIOHOCOICRORRHOCHOOHIRI = "conversation.participants.remove";
    static final private String ROORCOCIIRRHHOCIRORCIIRCROCIHO = "conversation.name.update";
    static final private String COOIIRHHRCORRICRIHROCCRICRROIH = "conversation.icon.update";
    static final private String OHRCRRHIRCRHHCCOHCRICRIRRRCHHR = "conversation.pinned.add";
    static final private String HRHCCCHOCIHHOCHHROIOIRHCOHOIOO = "conversation.pinned.remove";
    static final private String HCIOCHROHRHIORRCRCIIOCOOROIHII = "conversation.policy.invite.update";
    static final private String CIOIIIORCHROHIHCRCCHCCOHIOCRCC = "conversation.policy.name.update";
    static final private String ICRICCHIHCIRIHRIIROOOOHIIIOHRI = "conversation.policy.icon.update";
    static final private String HCOOHRROOCIOIIRRCCCHRICHRHCCII = "conversation.policy.pinning.update";

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
    }

    @Override
    protected Map<UUID, com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO> RCRROOHROIHRCRIOHRRIRICOCHIHRI() {
        return new ConcurrentHashMap<UUID, com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO>();
    }

    public void ORCHHIRRCCOCRRIOHOOCIOIOOCCOII() {
        this.clear();
        this.COICROHOOCCROCRIRHCCHORICHRRHC.clear();
        this.CIHCOCIOCHOIIOCIHICHIRIHIRIRHO.clear();
    }

    public boolean CCHOIIHROOHRCIRCOHICIHHRHOHIRI() {
        return this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().values().stream().anyMatch(oOOIOHCCCRHHIIRHHIORRIOIRORICO -> oOOIOHCCCRHHIIRHHIORRIOIRORICO.getUnreadCount() > 0);
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(LoginResponse loginResponse) {
        this.COICROHOOCCROCRIRHCCHORICHRRHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(loginResponse.getParticipantLimit(), loginResponse.getTotalConversations(), loginResponse.getMaxMessageLength(), loginResponse.getStickerPacksList(), loginResponse.getEmojiCategoriesList());
        this.clear();
        for (ConversationStub conversationStub : loginResponse.getConversationsList()) {
            com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationStub.getConversationReference());
            if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null || !conversationStub.hasUserState()) continue;
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.IRHIROHOCCIRICHHORHICHOCOHHOOC(conversationStub.getUserState().getUnreadCount());
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationStub.getUserState().getLastSeenTime()));
        }
        this.HCRCOHHRRRCOOHHCCCHCOHCOICOCIH();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GetConversationsResponse getConversationsResponse) {
        if (getConversationsResponse == null) {
            return;
        }
        this.COICROHOOCCROCRIRHCCHORICHRRHC.HRICHRORCCRRRCRIHIRIICHOOORHCI(getConversationsResponse.getTotalConversations());
        this.HCRCOHHRRRCOOHHCCCHCOHCOICOCIH();
        if (getConversationsResponse.getStatus() != GetConversationsResponse.Status.STATUS_OK) {
            return;
        }
        for (Conversation conversation : getConversationsResponse.getConversationsList()) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversation);
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Conversation conversation) {
        UUID uUID = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(conversation.getConversationReference());
        if (uUID == null) {
            return;
        }
        com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(uUID);
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO = com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversation);
            this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().put(uUID, oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        } else {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(conversation);
        }
        ConversationReference conversationReference = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        if (conversationReference == null) {
            return;
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.upsert", conversationReference, oOOIOHCCCRHHIIRHHIORRIOIRORICO.provide().getAsJsonObject());
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationMessagePush conversationMessagePush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessagePush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessagePush.getMessage());
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
                return;
            }
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHROOIHIIIRROOHRCOCCCCCOCCICH(conversationMessagePush.hasUpdated() && conversationMessagePush.getUpdated());
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHRCORROHOORHOHICCOIHRICHIICHO() && (oOOIOHCCCRHHIIRHHIORRIOIRORICO.HHCRHHHOIOOOROOIOHCRICHOORIRCC() == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCIRHICOHRHCIOCRCCHOOORCIRORH().isAfter(oOOIOHCCCRHHIIRHHIORRIOIRORICO.HHCRHHHOIOOOROOIOHCRICHOORIRCC()))) {
                oOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCIRHICOHRHCIOCRCCHOOORCIRORH());
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("message", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.provide());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.message.upsert", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationPreSendActionPush conversationPreSendActionPush) {
        if (conversationPreSendActionPush.getSender().getSenderCase() != ConversationSender.SenderCase.PLAYER) {
            return;
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationPreSendActionPush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            UuidAndUsername uuidAndUsername = conversationPreSendActionPush.getSender().getPlayer();
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uuidAndUsername, conversationPreSendActionPush.getAction());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("userId", OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uuidAndUsername.getUuid()).toString());
            jsonObject.addProperty("action", conversationPreSendActionPush.getAction().name());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.presend.set", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationOwnerUpdatePush conversationOwnerUpdatePush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationOwnerUpdatePush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationOwnerUpdatePush.getInvoker()));
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationOwnerUpdatePush.getPreviousOwnerUuid()));
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CCCIIRCCRROOHRROOHRICOCRRIIHOO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationOwnerUpdatePush.getOwnerUuid()));
            JsonObject jsonObject = new JsonObject();
            if (oOOIOHCCCRHHIIRHHIORRIOIRORICO.OCCCROCOCORIHIROIHHRHRIIROIOIC() != null) {
                jsonObject.addProperty("ownerUuid", oOOIOHCCCRHHIIRHHIORRIOIRORICO.OCCCROCOCORIHIROIHHRHRIIROIOIC().toString());
            }
            if (oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOIIHOIICHHCCHHOROIHIOCOORICRI() != null) {
                jsonObject.addProperty("previousOwnerUuid", oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOIIHOIICHHCCHHOROIHIOCOORICRI().toString());
            }
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.owner.update", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationAddParticipantsPush conversationAddParticipantsPush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationAddParticipantsPush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationAddParticipantsPush.getInvoker()));
            HashSet hashSet = new HashSet();
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOIICHCRCHIOOIIOHRRIRRHRHIOOCI().forEach(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> {
                if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR() != null) {
                    hashSet.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR());
                }
            });
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            conversationAddParticipantsPush.getParticipantsList().forEach(conversationParticipant -> {
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationParticipant);
                UUID uUID = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR();
                if (uUID != null && !hashSet.add(uUID)) {
                    return;
                }
                oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOIICHCRCHIOOIIOHRRIRRHRHIOOCI().add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                jsonArray.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.provide());
            });
            if (jsonArray.isEmpty()) {
                return;
            }
            jsonObject.add("participants", jsonArray);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.participants.add", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationRemoveParticipantPush conversationRemoveParticipantPush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationRemoveParticipantPush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationRemoveParticipantPush.getInvoker()));
            UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationRemoveParticipantPush.getParticipant().getUuid());
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOIICHCRCHIOOIIOHRRIRRHRHIOOCI().removeIf(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR().equals(uUID));
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("participantId", uUID.toString());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.participants.remove", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationUpdateNamePush conversationUpdateNamePush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateNamePush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateNamePush.getInvoker()));
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.setName(conversationUpdateNamePush.getName());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", conversationUpdateNamePush.getName());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.name.update", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationUpdateIconPush conversationUpdateIconPush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateIconPush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateIconPush.getInvoker()));
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.HCHRHHOCIOCHRHHIRROOOHHIRIRRCH(conversationUpdateIconPush.getImageUrl());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("conversationImageUrl", conversationUpdateIconPush.getImageUrl());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.icon.update", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationAddPinnedMessagePush conversationAddPinnedMessagePush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationAddPinnedMessagePush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationAddPinnedMessagePush.getInvoker()));
            UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationAddPinnedMessagePush.getMessageId());
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CHIIOHOICRCHRIOORHCCHRRIOHORIC().add(uUID);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("messageId", uUID.toString());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.pinned.add", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationRemovePinnedMessagePush conversationRemovePinnedMessagePush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationRemovePinnedMessagePush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationRemovePinnedMessagePush.getInvoker()));
            UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationRemovePinnedMessagePush.getMessageId());
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CHIIOHOICRCHRIOORHCCHRRIOHORIC().remove(uUID);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("messageId", uUID.toString());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.pinned.remove", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationUpdateInvitePolicyPush conversationUpdateInvitePolicyPush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateInvitePolicyPush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateInvitePolicyPush.getPolicy());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("policy", conversationUpdateInvitePolicyPush.getPolicy().name());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.policy.invite.update", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationUpdateNamePolicyPush conversationUpdateNamePolicyPush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateNamePolicyPush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateNamePolicyPush.getPolicy());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("policy", conversationUpdateNamePolicyPush.getPolicy().name());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.policy.name.update", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationUpdateIconPolicyPush conversationUpdateIconPolicyPush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateIconPolicyPush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateIconPolicyPush.getPolicy());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("policy", conversationUpdateIconPolicyPush.getPolicy().name());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.policy.icon.update", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationUpdateMessagePinningPolicyPush conversationUpdateMessagePinningPolicyPush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateMessagePinningPolicyPush.getConversationReference(), (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference conversationReference) -> {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationUpdateMessagePinningPolicyPush.getPolicy());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("policy", conversationUpdateMessagePinningPolicyPush.getPolicy().name());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.policy.pinning.update", (ConversationReference)conversationReference, jsonObject);
        });
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationAddedPush conversationAddedPush) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationAddedPush.getConversation());
        UUID uUID = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(conversationAddedPush.getConversation().getConversationReference());
        if (uUID == null) {
            return;
        }
        com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(uUID);
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) {
            return;
        }
        ConversationReference conversationReference = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        if (conversationReference == null) {
            return;
        }
        oOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationAddedPush.getSender()));
        oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationAddedPush.getAddedAt()));
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.upsert", conversationReference, oOOIOHCCCRHHIIRHHIORRIOIRORICO.provide().getAsJsonObject());
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationRemovedPush conversationRemovedPush) {
        UUID uUID = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(conversationRemovedPush.getConversationReference());
        if (uUID != null) {
            this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().remove(uUID);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.remove", conversationRemovedPush.getConversationReference(), null);
        }
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationRemoveMessagePush conversationRemoveMessagePush) {
        UUID uUID = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(conversationRemoveMessagePush.getConversationReference());
        if (uUID == null) {
            return;
        }
        com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(uUID);
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) {
            return;
        }
        UUID uUID2 = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationRemoveMessagePush.getId());
        oOOIOHCCCRHHIIRHHIORRIOIRORICO.RCRRCRHHHROHIICRIORCORRRHOIHOO(uUID2);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("messageId", uUID2.toString());
        ConversationReference conversationReference = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        if (conversationReference == null) {
            return;
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.message.remove", conversationReference, jsonObject);
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationMessageHistoryDeletedPush conversationMessageHistoryDeletedPush) {
        ConversationReference conversationReference;
        UUID uUID = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(conversationMessageHistoryDeletedPush.getConversationReference());
        if (uUID == null) {
            return;
        }
        com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(uUID);
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) {
            return;
        }
        UUID uUID2 = conversationMessageHistoryDeletedPush.hasSenderUuid() ? OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessageHistoryDeletedPush.getSenderUuid()) : null;
        oOOIOHCCCRHHIIRHHIORRIOIRORICO.CCOICHHORHHIHOCCROHHOHORCOOCII(uUID2);
        JsonObject jsonObject = new JsonObject();
        if (uUID2 != null) {
            jsonObject.addProperty("senderUuid", uUID2.toString());
        }
        if ((conversationReference = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO)) == null) {
            return;
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.messageHistory.clear", conversationReference, jsonObject);
    }

    public void OCRHCOIHIROHOHOIIOCRCCRIOHORHH() {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GetConversationsRequest.getDefaultInstance(), this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SendConversationMessageRequest sendConversationMessageRequest, Consumer<SendConversationMessageResponse> consumer) {
        if (!sendConversationMessageRequest.getConversationReference().hasConversationReference() || !sendConversationMessageRequest.hasMessageContents()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.sendConversationMessage(null, sendConversationMessageRequest, consumer::accept));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PreSendActionRequest preSendActionRequest, Consumer<PreSendActionResponse> consumer) {
        if (!preSendActionRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.preSendAction(null, preSendActionRequest, consumer::accept));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LoadConversationRequest loadConversationRequest, Consumer<LoadConversationResponse> consumer) {
        if (!loadConversationRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.loadConversation(null, loadConversationRequest, loadConversationResponse -> {
            com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(loadConversationRequest.getConversationReference());
            if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) {
                consumer.accept((LoadConversationResponse)loadConversationResponse);
                return;
            }
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.ORICIOIIIIIORCHCICCRHRORRRCCHR(loadConversationResponse.getMessagesList());
            if (!loadConversationResponse.getMessagesList().isEmpty()) {
                JsonObject jsonObject = new JsonObject();
                JsonArray jsonArray = new JsonArray();
                for (ConversationMessage conversationMessage : loadConversationResponse.getMessagesList()) {
                    com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessage);
                    if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
                    jsonArray.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.provide());
                }
                jsonObject.add("messages", jsonArray);
                ConversationReference conversationReference = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
                if (conversationReference != null) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.messages.sync", conversationReference, jsonObject);
                }
            }
            consumer.accept((LoadConversationResponse)loadConversationResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CreateConversationRequest createConversationRequest, Consumer<CreateConversationResponse> consumer) {
        if (createConversationRequest.getType() == ConversationType.CONVERSATION_TYPE_UNSPECIFIED) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.createConversation(null, createConversationRequest, createConversationResponse -> {
            CreateConversationResponse.Status status;
            if (createConversationResponse.hasConversation() && ((status = createConversationResponse.getStatus()) == CreateConversationResponse.Status.STATUS_OK || status == CreateConversationResponse.Status.STATUS_CONVERSATION_ALREADY_EXISTS)) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(createConversationResponse.getConversation());
            }
            consumer.accept((CreateConversationResponse)createConversationResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DeleteConversationRequest deleteConversationRequest, Consumer<DeleteConversationResponse> consumer) {
        if (!deleteConversationRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.deleteConversation(null, deleteConversationRequest, deleteConversationResponse -> {
            if (deleteConversationResponse.getStatus() == DeleteConversationResponse.Status.STATUS_OK) {
                UUID uUID = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(deleteConversationRequest.getConversationReference());
                if (uUID != null) {
                    this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().remove(uUID);
                }
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.remove", deleteConversationRequest.getConversationReference(), null);
            }
            consumer.accept((DeleteConversationResponse)deleteConversationResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DeleteConversationMessageRequest deleteConversationMessageRequest, Consumer<DeleteConversationMessageResponse> consumer) {
        if (!deleteConversationMessageRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.deleteConversationMessage(null, deleteConversationMessageRequest, deleteConversationMessageResponse -> {
            if (deleteConversationMessageResponse.getStatus() == DeleteConversationMessageResponse.Status.STATUS_OK) {
                Object object;
                UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(deleteConversationMessageRequest.getMessageId());
                UUID uUID2 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(deleteConversationMessageRequest.getConversationReference());
                if (uUID2 != null && (object = (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(uUID2)) != null) {
                    ((com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)object).RCRRCRHHHROHIICRIORCORRRHOIHOO(uUID);
                }
                object = new JsonObject();
                ((JsonObject)object).addProperty("messageId", uUID.toString());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.message.remove", deleteConversationMessageRequest.getConversationReference(), (JsonObject)object);
            }
            consumer.accept((DeleteConversationMessageResponse)deleteConversationMessageResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DeleteConversationMessageHistoryRequest deleteConversationMessageHistoryRequest, Consumer<DeleteConversationMessageHistoryResponse> consumer) {
        if (!deleteConversationMessageHistoryRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.deleteConversationMessageHistory(null, deleteConversationMessageHistoryRequest, consumer::accept));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UpdateConversationOwnerRequest updateConversationOwnerRequest, Consumer<UpdateConversationOwnerResponse> consumer) {
        if (!updateConversationOwnerRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.updateConversationOwner(null, updateConversationOwnerRequest, updateConversationOwnerResponse -> {
            if (updateConversationOwnerResponse.getStatus() == UpdateConversationOwnerResponse.Status.STATUS_OK) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(updateConversationOwnerRequest.getConversationReference());
            }
            consumer.accept((UpdateConversationOwnerResponse)updateConversationOwnerResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AddConversationParticipantsRequest addConversationParticipantsRequest, Consumer<AddConversationParticipantsResponse> consumer) {
        if (!addConversationParticipantsRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.addConversationParticipants(null, addConversationParticipantsRequest, addConversationParticipantsResponse -> {
            if (addConversationParticipantsResponse.getStatus() == AddConversationParticipantsResponse.Status.STATUS_OK) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(addConversationParticipantsRequest.getConversationReference());
            }
            consumer.accept((AddConversationParticipantsResponse)addConversationParticipantsResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RemoveConversationParticipantRequest removeConversationParticipantRequest, Consumer<RemoveConversationParticipantResponse> consumer) {
        if (!removeConversationParticipantRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.removeConversationParticipant(null, removeConversationParticipantRequest, removeConversationParticipantResponse -> {
            if (removeConversationParticipantResponse.getStatus() == RemoveConversationParticipantResponse.Status.STATUS_OK) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(removeConversationParticipantRequest.getConversationReference());
            }
            consumer.accept((RemoveConversationParticipantResponse)removeConversationParticipantResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UpdateConversationNameRequest updateConversationNameRequest, Consumer<UpdateConversationNameResponse> consumer) {
        if (!updateConversationNameRequest.getConversationReference().hasConversationReference() || updateConversationNameRequest.getName().trim().isEmpty()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.updateConversationName(null, updateConversationNameRequest, updateConversationNameResponse -> {
            if (updateConversationNameResponse.getStatus() == UpdateConversationNameResponse.Status.STATUS_OK) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(updateConversationNameRequest.getConversationReference());
            }
            consumer.accept((UpdateConversationNameResponse)updateConversationNameResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UpdateConversationIconRequest updateConversationIconRequest, Consumer<UpdateConversationIconResponse> consumer) {
        if (!updateConversationIconRequest.getConversationReference().hasConversationReference() || !updateConversationIconRequest.hasImage()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.updateConversationIcon(null, updateConversationIconRequest, updateConversationIconResponse -> {
            if (updateConversationIconResponse.getStatus() == UpdateConversationIconResponse.Status.STATUS_OK) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(updateConversationIconRequest.getConversationReference());
            }
            consumer.accept((UpdateConversationIconResponse)updateConversationIconResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LoadPinnedMessagesRequest loadPinnedMessagesRequest, Consumer<LoadPinnedMessagesResponse> consumer) {
        if (!loadPinnedMessagesRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.loadPinnedMessages(null, loadPinnedMessagesRequest, loadPinnedMessagesResponse -> {
            com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO;
            if (loadPinnedMessagesResponse.getStatus() == LoadPinnedMessagesResponse.Status.STATUS_OK && (oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(loadPinnedMessagesRequest.getConversationReference())) != null) {
                oOOIOHCCCRHHIIRHHIORRIOIRORICO.RORRORIHIIOIOOIRHIHIIIHROCOHHR(loadPinnedMessagesResponse.getMessagesList());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.upsert", loadPinnedMessagesRequest.getConversationReference(), oOOIOHCCCRHHIIRHHIORRIOIRORICO.provide().getAsJsonObject());
            }
            consumer.accept((LoadPinnedMessagesResponse)loadPinnedMessagesResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AddPinnedMessageRequest addPinnedMessageRequest, Consumer<AddPinnedMessageResponse> consumer) {
        if (!addPinnedMessageRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.addPinnedMessage(null, addPinnedMessageRequest, addPinnedMessageResponse -> {
            if (addPinnedMessageResponse.getStatus() == AddPinnedMessageResponse.Status.STATUS_OK) {
                UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(addPinnedMessageRequest.getMessageId());
                com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(addPinnedMessageRequest.getConversationReference());
                if (oOOIOHCCCRHHIIRHHIORRIOIRORICO != null) {
                    oOOIOHCCCRHHIIRHHIORRIOIRORICO.CHIIOHOICRCHRIOORHCCHRRIOHORIC().add(uUID);
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("messageId", uUID.toString());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.pinned.add", addPinnedMessageRequest.getConversationReference(), jsonObject);
            }
            consumer.accept((AddPinnedMessageResponse)addPinnedMessageResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RemovePinnedMessageRequest removePinnedMessageRequest, Consumer<RemovePinnedMessageResponse> consumer) {
        if (!removePinnedMessageRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.removePinnedMessage(null, removePinnedMessageRequest, removePinnedMessageResponse -> {
            if (removePinnedMessageResponse.getStatus() == RemovePinnedMessageResponse.Status.STATUS_OK) {
                UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(removePinnedMessageRequest.getMessageId());
                com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(removePinnedMessageRequest.getConversationReference());
                if (oOOIOHCCCRHHIIRHHIORRIOIRORICO != null) {
                    oOOIOHCCCRHHIIRHHIORRIOIRORICO.CHIIOHOICRCHRIOORHCCHRRIOHORIC().remove(uUID);
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("messageId", uUID.toString());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.pinned.remove", removePinnedMessageRequest.getConversationReference(), jsonObject);
            }
            consumer.accept((RemovePinnedMessageResponse)removePinnedMessageResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SetInvitePolicyRequest setInvitePolicyRequest, Consumer<SetInvitePolicyResponse> consumer) {
        if (!setInvitePolicyRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.setInvitePolicy(null, setInvitePolicyRequest, setInvitePolicyResponse -> {
            if (setInvitePolicyResponse.getStatus() == SetInvitePolicyResponse.Status.STATUS_OK) {
                com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(setInvitePolicyRequest.getConversationReference());
                if (oOOIOHCCCRHHIIRHHIORRIOIRORICO != null) {
                    oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(setInvitePolicyRequest.getPolicy());
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("policy", setInvitePolicyRequest.getPolicy().name());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.policy.invite.update", setInvitePolicyRequest.getConversationReference(), jsonObject);
            }
            consumer.accept((SetInvitePolicyResponse)setInvitePolicyResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SetNamePolicyRequest setNamePolicyRequest, Consumer<SetNamePolicyResponse> consumer) {
        if (!setNamePolicyRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.setNamePolicy(null, setNamePolicyRequest, setNamePolicyResponse -> {
            if (setNamePolicyResponse.getStatus() == SetNamePolicyResponse.Status.STATUS_OK) {
                com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(setNamePolicyRequest.getConversationReference());
                if (oOOIOHCCCRHHIIRHHIORRIOIRORICO != null) {
                    oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(setNamePolicyRequest.getPolicy());
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("policy", setNamePolicyRequest.getPolicy().name());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.policy.name.update", setNamePolicyRequest.getConversationReference(), jsonObject);
            }
            consumer.accept((SetNamePolicyResponse)setNamePolicyResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SetIconPolicyRequest setIconPolicyRequest, Consumer<SetIconPolicyResponse> consumer) {
        if (!setIconPolicyRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.setIconPolicy(null, setIconPolicyRequest, setIconPolicyResponse -> {
            if (setIconPolicyResponse.getStatus() == SetIconPolicyResponse.Status.STATUS_OK) {
                com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(setIconPolicyRequest.getConversationReference());
                if (oOOIOHCCCRHHIIRHHIORRIOIRORICO != null) {
                    oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(setIconPolicyRequest.getPolicy());
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("policy", setIconPolicyRequest.getPolicy().name());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.policy.icon.update", setIconPolicyRequest.getConversationReference(), jsonObject);
            }
            consumer.accept((SetIconPolicyResponse)setIconPolicyResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SetMessagePinningPolicyRequest setMessagePinningPolicyRequest, Consumer<SetMessagePinningPolicyResponse> consumer) {
        if (!setMessagePinningPolicyRequest.getConversationReference().hasConversationReference()) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.setMessagePinningPolicy(null, setMessagePinningPolicyRequest, setMessagePinningPolicyResponse -> {
            if (setMessagePinningPolicyResponse.getStatus() == SetMessagePinningPolicyResponse.Status.STATUS_OK) {
                com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(setMessagePinningPolicyRequest.getConversationReference());
                if (oOOIOHCCCRHHIIRHHIORRIOIRORICO != null) {
                    oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(setMessagePinningPolicyRequest.getPolicy());
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("policy", setMessagePinningPolicyRequest.getPolicy().name());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.policy.pinning.update", setMessagePinningPolicyRequest.getConversationReference(), jsonObject);
            }
            consumer.accept((SetMessagePinningPolicyResponse)setMessagePinningPolicyResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GetUploadUrlsRequest getUploadUrlsRequest, Consumer<GetUploadUrlsResponse> consumer) {
        if (!getUploadUrlsRequest.getConversationReference().hasConversationReference() || getUploadUrlsRequest.getItemsCount() == 0) {
            consumer.accept(null);
            return;
        }
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.getUploadUrls(null, getUploadUrlsRequest, consumer::accept));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UnfocusConversationsRequest unfocusConversationsRequest, Consumer<UnfocusConversationsResponse> consumer) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.unfocusConversations(null, unfocusConversationsRequest, unfocusConversationsResponse -> {
            for (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO : this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().values()) {
                oOOIOHCCCRHHIIRHHIORRIOIRORICO.OHIIOOHROHOHCHOHOOCIOIOHROCCHC().clear();
            }
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.presend.clear", null, null);
            consumer.accept((UnfocusConversationsResponse)unfocusConversationsResponse);
        }));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GetConversationsRequest getConversationsRequest, Consumer<GetConversationsResponse> consumer) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(consumer, interface_ -> interface_.getConversations(null, getConversationsRequest, consumer::accept));
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationReference conversationReference) {
        GetConversationsRequest getConversationsRequest = GetConversationsRequest.newBuilder().setConversationReference(conversationReference).setLimit(1).build();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(getConversationsRequest, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    private void HCRCOHHRRRCOOHHCCCHCOHCOICOCIH() {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("conversation.service.update", null, this.COICROHOOCCROCRIRHCCHORICHRRHC.provide().getAsJsonObject());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, @Nullable ConversationReference conversationReference, @Nullable JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("action", string);
        if (conversationReference != null && conversationReference.hasConversationReference()) {
            jsonObject2.addProperty("threadRef", OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationReference.getConversationReference()).toString());
        }
        if (jsonObject != null) {
            jsonObject2.add("payload", jsonObject);
        }
        this.CIHCOCIOCHOIIOCIHICHIRIHIRIRHO.add(jsonObject2);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationReference conversationReference, BiConsumer<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO, ConversationReference> biConsumer) {
        com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationReference);
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) {
            return;
        }
        ConversationReference conversationReference2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        if (conversationReference2 == null) {
            return;
        }
        biConsumer.accept(oOOIOHCCCRHHIIRHHIORRIOIRORICO, conversationReference2);
    }

    @Nullable
    private com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ConversationReference conversationReference) {
        UUID uUID2 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(conversationReference);
        if (uUID2 == null) {
            return null;
        }
        return this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().computeIfAbsent(uUID2, uUID -> new com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(conversationReference));
    }

    @Nullable
    private UUID CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ConversationReference conversationReference) {
        return conversationReference.hasConversationReference() ? OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationReference.getConversationReference()) : null;
    }

    @Nullable
    private ConversationReference CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO.HOROCCIHROHICHICHCHICOHOHRRHHR() == null) {
            return null;
        }
        return ConversationReference.newBuilder().setConversationReference(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(oOOIOHCCCRHHIIRHHIORRIOIRORICO.HOROCCIHROHICHICHCHICOHOHRRHHR())).build();
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Consumer<?> consumer, Consumer<ConversationService.Interface> consumer2) {
        com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRCCRORCHRCHICCIIHRHHIHIOIIRR() != com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.READY) {
            consumer.accept(null);
            return;
        }
        consumer2.accept(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HORROHRRRRRORHRORROCCOORCORCRH());
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("service", this.COICROHOOCCROCRIRHCCHORICHRRHC.provide());
        JsonArray jsonArray = new JsonArray();
        for (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO : this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().values()) {
            jsonArray.add(oOOIOHCCCRHHIIRHHIORRIOIRORICO.provide());
        }
        jsonObject.add("threads", jsonArray);
        return jsonObject;
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        JsonObject jsonObject;
        JsonArray jsonArray = new JsonArray();
        while ((jsonObject = this.CIHCOCIOCHOIIOCIHICHIRIHIRIRHO.poll()) != null) {
            jsonArray.add(jsonObject);
        }
        return jsonArray.isEmpty() ? null : jsonArray;
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO OIROICCOICHOIOIOROIRRHCRIIRIII() {
        return this.COICROHOOCCROCRIRHCCHORICHRRHC;
    }

    @Generated
    public ConcurrentLinkedQueue<JsonObject> OHOCRICHICHCOIIICRICORORCHCIOO() {
        return this.CIHCOCIOCHOIIOCIHICHIRIHIRIRHO;
    }
}

