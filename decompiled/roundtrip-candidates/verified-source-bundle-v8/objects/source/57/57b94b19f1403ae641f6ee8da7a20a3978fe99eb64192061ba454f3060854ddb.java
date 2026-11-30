/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.websocket.conversation.v1.AddConversationParticipantsRequest;
import com.lunarclient.websocket.conversation.v1.AddPinnedMessageRequest;
import com.lunarclient.websocket.conversation.v1.ConversationImage;
import com.lunarclient.websocket.conversation.v1.ConversationMessageContents;
import com.lunarclient.websocket.conversation.v1.ConversationReference;
import com.lunarclient.websocket.conversation.v1.ConversationType;
import com.lunarclient.websocket.conversation.v1.CreateConversationRequest;
import com.lunarclient.websocket.conversation.v1.CreateConversationResponse;
import com.lunarclient.websocket.conversation.v1.DeleteConversationMessageHistoryRequest;
import com.lunarclient.websocket.conversation.v1.DeleteConversationMessageRequest;
import com.lunarclient.websocket.conversation.v1.DeleteConversationRequest;
import com.lunarclient.websocket.conversation.v1.GetConversationsRequest;
import com.lunarclient.websocket.conversation.v1.GetConversationsResponse;
import com.lunarclient.websocket.conversation.v1.GetUploadUrlsRequest;
import com.lunarclient.websocket.conversation.v1.IconPolicy;
import com.lunarclient.websocket.conversation.v1.InvitePolicy;
import com.lunarclient.websocket.conversation.v1.LoadConversationRequest;
import com.lunarclient.websocket.conversation.v1.LoadPinnedMessagesRequest;
import com.lunarclient.websocket.conversation.v1.LunarSticker;
import com.lunarclient.websocket.conversation.v1.MessagePinningPolicy;
import com.lunarclient.websocket.conversation.v1.NamePolicy;
import com.lunarclient.websocket.conversation.v1.PreSendAction;
import com.lunarclient.websocket.conversation.v1.PreSendActionRequest;
import com.lunarclient.websocket.conversation.v1.RemoveConversationParticipantRequest;
import com.lunarclient.websocket.conversation.v1.RemovePinnedMessageRequest;
import com.lunarclient.websocket.conversation.v1.SendConversationMessageRequest;
import com.lunarclient.websocket.conversation.v1.SendConversationMessageResponse;
import com.lunarclient.websocket.conversation.v1.SetIconPolicyRequest;
import com.lunarclient.websocket.conversation.v1.SetInvitePolicyRequest;
import com.lunarclient.websocket.conversation.v1.SetMessagePinningPolicyRequest;
import com.lunarclient.websocket.conversation.v1.SetNamePolicyRequest;
import com.lunarclient.websocket.conversation.v1.UnfocusConversationsRequest;
import com.lunarclient.websocket.conversation.v1.UpdateConversationIconRequest;
import com.lunarclient.websocket.conversation.v1.UpdateConversationNameRequest;
import com.lunarclient.websocket.conversation.v1.UpdateConversationOwnerRequest;
import com.lunarclient.websocket.conversation.v1.UploadRequestItem;
import com.lunarclient.websocket.conversation.v1.UploadUsage;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import com.moonsworth.webosr.javascript.CallbackJS;
import com.moonsworth.webosr.wrappers.PromiseJS;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    @Override
    public JsonElement provide() {
        return com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().provide();
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        return com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().IRHOORHHHHOHCCCHORHCICHIIHHCII();
    }

    @Override
    public boolean CHHRHCCRHOHRHHHICRHHIICIROHCIO() {
        return true;
    }

    @CallbackJS(value="refreshConversations")
    public static void OCRHCOIHIROHOHOIIOCRCCRIOHORHH() {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OCRHCOIHIROHOHOIIOCRCCRIOHORHH();
    }

    @CallbackJS(value="getConversations")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PromiseJS<Void> promiseJS, long l, int n) {
        GetConversationsRequest.Builder builder = GetConversationsRequest.newBuilder();
        if (l > 0L) {
            builder.setCursor(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OCCCRIOCCCOCOHHROCOICRIIHCICIC(l));
        }
        if (n > 0) {
            builder.setLimit(n);
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder.build(), getConversationsResponse -> {
            if (getConversationsResponse == null) {
                promiseJS.reject(GetConversationsResponse.Status.STATUS_UNSPECIFIED.name());
                return;
            }
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((GetConversationsResponse)getConversationsResponse);
            GetConversationsResponse.Status status = getConversationsResponse.getStatus();
            if (status != GetConversationsResponse.Status.STATUS_OK) {
                promiseJS.reject(status.name());
                return;
            }
            promiseJS.resolve();
        });
    }

    @CallbackJS(value="unfocusConversations")
    public static void HCCHIRIOICOOCOOICHCICHROOCIIRO() {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UnfocusConversationsRequest.getDefaultInstance(), unfocusConversationsResponse -> {});
    }

    @CallbackJS(value="sendConversationMessage")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PromiseJS<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> promiseJS, UUID uUID, String string, String string2, List<String> list, @Nullable String string3) {
        String string4;
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null) {
            promiseJS.reject(SendConversationMessageResponse.Status.STATUS_UNKNOWN_CONVERSATION.name());
            return;
        }
        String string5 = string4 = string == null ? "" : string.trim();
        if (string4.isEmpty()) {
            promiseJS.reject(SendConversationMessageResponse.Status.STATUS_UNSPECIFIED.name());
            return;
        }
        String string6 = string2 == null ? "" : string2.trim();
        String string7 = string3 == null ? "" : string3.trim();
        ConversationMessageContents.Builder builder = ConversationMessageContents.newBuilder();
        boolean bl = false;
        if (!string6.isEmpty()) {
            builder.setPlainText(string6);
            bl = true;
        }
        if (!string7.isEmpty()) {
            builder.setSticker(LunarSticker.newBuilder().setId(string7).build());
            bl = true;
        }
        for (String string8 : list) {
            if (string8 == null || string8.isBlank()) continue;
            builder.addImages(ConversationImage.newBuilder().setUrl(string8.trim()).build());
            bl = true;
        }
        if (!bl) {
            promiseJS.reject(SendConversationMessageResponse.Status.STATUS_UNSPECIFIED.name());
            return;
        }
        SendConversationMessageRequest sendConversationMessageRequest = SendConversationMessageRequest.newBuilder().setConversationReference(conversationReference).setMessageContents(builder.build()).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(sendConversationMessageRequest, sendConversationMessageResponse -> {
            if (sendConversationMessageResponse == null) {
                promiseJS.reject(SendConversationMessageResponse.Status.STATUS_UNSPECIFIED.name());
                return;
            }
            SendConversationMessageResponse.Status status = sendConversationMessageResponse.getStatus();
            if (status != SendConversationMessageResponse.Status.STATUS_OK) {
                promiseJS.reject(status.name());
                return;
            }
            promiseJS.resolve(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID.toString(), string4, status.name()));
        });
    }

    @CallbackJS(value="preSendAction")
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, PreSendAction preSendAction) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || preSendAction == null) {
            return "";
        }
        PreSendActionRequest preSendActionRequest = PreSendActionRequest.newBuilder().setConversationReference(conversationReference).setAction(preSendAction).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(preSendActionRequest, preSendActionResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="loadConversation")
    public static String RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(UUID uUID) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, null, null, null);
    }

    @CallbackJS(value="loadConversationBefore")
    public static String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(UUID uUID, UUID uUID2) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, uUID2, null, null);
    }

    @CallbackJS(value="loadConversationAfter")
    public static String HRIIORRRCCIIHRRIOHOHHIHROCIOHI(UUID uUID, UUID uUID2) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, null, uUID2, null);
    }

    @CallbackJS(value="loadConversationAnchor")
    public static String OOOIOHCCCRHHIIRHHIORRIOIRORICO(UUID uUID, UUID uUID2) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, null, null, uUID2);
    }

    @CallbackJS(value="createConversation")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PromiseJS<String> promiseJS, ConversationType conversationType, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
        if (conversationType == null || conversationType == ConversationType.CONVERSATION_TYPE_UNSPECIFIED) {
            promiseJS.reject(CreateConversationResponse.Status.STATUS_INVALID_PARTICIPANTS.name());
            return;
        }
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray.length == 0) {
            promiseJS.reject(CreateConversationResponse.Status.STATUS_INVALID_PARTICIPANTS.name());
            return;
        }
        CreateConversationRequest.Builder builder = CreateConversationRequest.newBuilder().setType(conversationType);
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRICOHCHIRRHICORRIOIOHIROCCOR == null) {
                promiseJS.reject(CreateConversationResponse.Status.STATUS_INVALID_PARTICIPANTS.name());
                return;
            }
            builder.addParticipantUuids(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRICOHCHIRRHICORRIOIOHIROCCOR));
        }
        CreateConversationRequest createConversationRequest = builder.build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(createConversationRequest, createConversationResponse -> {
            if (createConversationResponse == null) {
                promiseJS.reject(CreateConversationResponse.Status.STATUS_UNSPECIFIED.name());
                return;
            }
            CreateConversationResponse.Status status = createConversationResponse.getStatus();
            if (status != CreateConversationResponse.Status.STATUS_OK && status != CreateConversationResponse.Status.STATUS_CONVERSATION_ALREADY_EXISTS) {
                promiseJS.reject(status.name());
                return;
            }
            if (!createConversationResponse.hasConversation()) {
                promiseJS.reject(CreateConversationResponse.Status.STATUS_UNSPECIFIED.name());
                return;
            }
            ConversationReference conversationReference = createConversationResponse.getConversation().getConversationReference();
            UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationReference.getConversationReference());
            promiseJS.resolve(uUID.toString());
        });
    }

    @CallbackJS(value="deleteConversation")
    public static String ORICIOIIIIIORCHCICCRHRORRRCCHR(UUID uUID) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null) {
            return "";
        }
        DeleteConversationRequest deleteConversationRequest = DeleteConversationRequest.newBuilder().setConversationReference(conversationReference).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(deleteConversationRequest, deleteConversationResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="deleteConversationMessage")
    public static String CRIHCRIRROOHHOHCCHOCIICHHIRRHR(UUID uUID, UUID uUID2) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || uUID2 == null) {
            return "";
        }
        DeleteConversationMessageRequest deleteConversationMessageRequest = DeleteConversationMessageRequest.newBuilder().setConversationReference(conversationReference).setMessageId(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID2)).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(deleteConversationMessageRequest, deleteConversationMessageResponse -> {});
        return uUID2.toString();
    }

    @CallbackJS(value="deleteConversationMessageHistory")
    public static String RORRORIHIIOIOOIRHIHIIIHROCOHHR(UUID uUID) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null) {
            return "";
        }
        DeleteConversationMessageHistoryRequest deleteConversationMessageHistoryRequest = DeleteConversationMessageHistoryRequest.newBuilder().setConversationReference(conversationReference).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(deleteConversationMessageHistoryRequest, deleteConversationMessageHistoryResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="updateConversationOwner")
    public static String RRHICHRIRRRCORIIIOICHIOIROCCRO(UUID uUID, UUID uUID2) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || uUID2 == null) {
            return "";
        }
        UpdateConversationOwnerRequest updateConversationOwnerRequest = UpdateConversationOwnerRequest.newBuilder().setTargetUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID2)).setConversationReference(conversationReference).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(updateConversationOwnerRequest, updateConversationOwnerResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="addConversationParticipants")
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null) {
            return "";
        }
        AddConversationParticipantsRequest.Builder builder = AddConversationParticipantsRequest.newBuilder().setConversationReference(conversationReference);
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : cIOOHHCHIIHOOIIRRIIHHRCOICOIOCArray) {
            builder.addTargets(UuidAndUsername.newBuilder().setUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRICOHCHIRRHICORRIOIOHIROCCOR)).setUsername(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICRCOOCICHROHIIIIORCOCCCOHIOOC).build());
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder.build(), addConversationParticipantsResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="removeConversationParticipant")
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, UUID uUID2, String string) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || uUID2 == null) {
            return "";
        }
        RemoveConversationParticipantRequest removeConversationParticipantRequest = RemoveConversationParticipantRequest.newBuilder().setConversationReference(conversationReference).setTarget(UuidAndUsername.newBuilder().setUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID2)).setUsername(string).build()).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(removeConversationParticipantRequest, removeConversationParticipantResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="updateConversationName")
    public static String OOOIOHCCCRHHIIRHHIORRIOIRORICO(UUID uUID, String string) {
        String string2;
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        String string3 = string2 = string == null ? "" : string.trim();
        if (conversationReference == null || string2.isEmpty()) {
            return "";
        }
        UpdateConversationNameRequest updateConversationNameRequest = UpdateConversationNameRequest.newBuilder().setConversationReference(conversationReference).setName(string2).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(updateConversationNameRequest, updateConversationNameResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="updateConversationIcon")
    public static String CRIHCRIRROOHHOHCCHOCIICHHIRRHR(UUID uUID, String string) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || string == null || string.isBlank()) {
            return "";
        }
        UpdateConversationIconRequest updateConversationIconRequest = UpdateConversationIconRequest.newBuilder().setConversationReference(conversationReference).setImage(ConversationImage.newBuilder().setUrl(string.trim()).build()).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(updateConversationIconRequest, updateConversationIconResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="loadPinnedMessages")
    public static String IOCOCCRCOORRCRIIHHHICRROHROROC(UUID uUID) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null) {
            return "";
        }
        LoadPinnedMessagesRequest loadPinnedMessagesRequest = LoadPinnedMessagesRequest.newBuilder().setConversationReference(conversationReference).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(loadPinnedMessagesRequest, loadPinnedMessagesResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="addPinnedMessage")
    public static String OHICCRROROHOORIOHHOIHIHHIRCOHC(UUID uUID, UUID uUID2) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || uUID2 == null) {
            return "";
        }
        AddPinnedMessageRequest addPinnedMessageRequest = AddPinnedMessageRequest.newBuilder().setConversationReference(conversationReference).setMessageId(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID2)).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(addPinnedMessageRequest, addPinnedMessageResponse -> {});
        return uUID2.toString();
    }

    @CallbackJS(value="removePinnedMessage")
    public static String OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(UUID uUID, UUID uUID2) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || uUID2 == null) {
            return "";
        }
        RemovePinnedMessageRequest removePinnedMessageRequest = RemovePinnedMessageRequest.newBuilder().setConversationReference(conversationReference).setMessageId(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID2)).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(removePinnedMessageRequest, removePinnedMessageResponse -> {});
        return uUID2.toString();
    }

    @CallbackJS(value="setInvitePolicy")
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, InvitePolicy invitePolicy) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || invitePolicy == null) {
            return "";
        }
        SetInvitePolicyRequest setInvitePolicyRequest = SetInvitePolicyRequest.newBuilder().setConversationReference(conversationReference).setPolicy(invitePolicy).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(setInvitePolicyRequest, setInvitePolicyResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="setNamePolicy")
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, NamePolicy namePolicy) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || namePolicy == null) {
            return "";
        }
        SetNamePolicyRequest setNamePolicyRequest = SetNamePolicyRequest.newBuilder().setConversationReference(conversationReference).setPolicy(namePolicy).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(setNamePolicyRequest, setNamePolicyResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="setIconPolicy")
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, IconPolicy iconPolicy) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || iconPolicy == null) {
            return "";
        }
        SetIconPolicyRequest setIconPolicyRequest = SetIconPolicyRequest.newBuilder().setConversationReference(conversationReference).setPolicy(iconPolicy).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(setIconPolicyRequest, setIconPolicyResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="setMessagePinningPolicy")
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, MessagePinningPolicy messagePinningPolicy) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null || messagePinningPolicy == null) {
            return "";
        }
        SetMessagePinningPolicyRequest setMessagePinningPolicyRequest = SetMessagePinningPolicyRequest.newBuilder().setConversationReference(conversationReference).setPolicy(messagePinningPolicy).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(setMessagePinningPolicyRequest, setMessagePinningPolicyResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="pickGroupIconForPreview")
    public static void ORRHHIHHRIOOHOHIROIRRCIOCOCCCO(UUID uUID) {
        com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID));
    }

    @CallbackJS(value="uploadPendingGroupIcon")
    public static void HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO(UUID uUID) {
        com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID));
    }

    @CallbackJS(value="pickChatImagesForPreview")
    public static void IROHHIRHRCOOHRHIOOCRHCHHIIRRII(UUID uUID) {
        com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(uUID, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID));
    }

    @CallbackJS(value="uploadPendingChatImages")
    public static void OIRHRIHCRIIIROHRCHRHRHHICCRCIR(UUID uUID) {
        com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(uUID, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID));
    }

    @CallbackJS(value="getUploadUrls")
    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, UploadUsage uploadUsage, CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null) {
            return "";
        }
        GetUploadUrlsRequest.Builder builder = GetUploadUrlsRequest.newBuilder().setConversationReference(conversationReference).setUsage(uploadUsage);
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray) {
            builder.addItems(UploadRequestItem.newBuilder().setContentType(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.contentType).setExpectedSizeBytes(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRCHHOHCCIRHIRRRHHRIHCHCOIICRH).build());
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder.build(), getUploadUrlsResponse -> {});
        return uUID.toString();
    }

    @CallbackJS(value="searchGifs")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PromiseJS<ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR> promiseJS, @Nullable String string, int n) {
        CompletableFuture.supplyAsync(() -> ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRHICOOOCRHRIIHHOHHCRHICHIHROC(string, n), IOOIRIRICCIHRCHRIRIROHIRHICROH.COIRRRROHOIIRRIRCCRHIOIOCOHIHR()).whenComplete((cRIHCRIRROOHHOHCCHOCIICHHIRRHR, throwable) -> {
            if (throwable != null) {
                promiseJS.reject("SEARCH_GIFS_FAILED");
                return;
            }
            promiseJS.resolve((ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR)cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        });
    }

    @Nullable
    private static ConversationReference RIIICORIRHHHRIRCROICROOIIORCOI(@Nullable UUID uUID) {
        if (uUID == null) {
            return null;
        }
        return ConversationReference.newBuilder().setConversationReference(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID)).build();
    }

    private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, @Nullable UUID uUID2, @Nullable UUID uUID3, @Nullable UUID uUID4) {
        ConversationReference conversationReference = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIIICORIRHHHRIRCROICROOIIORCOI(uUID);
        if (conversationReference == null) {
            return "";
        }
        LoadConversationRequest.Builder builder = LoadConversationRequest.newBuilder().setConversationReference(conversationReference);
        if (uUID2 != null) {
            builder.setBeforeMessageId(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID2));
        }
        if (uUID3 != null) {
            builder.setAfterMessageId(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID3));
        }
        if (uUID4 != null) {
            builder.setAnchorMessageId(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID4));
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder.build(), loadConversationResponse -> {});
        return uUID.toString();
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        @SerializedName(value="uuid")
        private final UUID CRRICOHCHIRRHICORRIOIOHIROCCOR;
        @SerializedName(value="username")
        private final String ICRCOOCICHROHIIIIORCOCCCOHIOOC;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, String string) {
            super();
            this.CRRICOHCHIRRHICORRIOIOHIROCCOR = uUID;
            this.ICRCOOCICHROHIIIIORCOCCCOHIOOC = string;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "uuid;username", "CRRICOHCHIRRHICORRIOIOHIROCCOR", "ICRCOOCICHROHIIIIORCOCCCOHIOOC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "uuid;username", "CRRICOHCHIRRHICORRIOIOHIROCCOR", "ICRCOOCICHROHIIIIORCOCCCOHIOOC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "uuid;username", "CRRICOHCHIRRHICORRIOIOHIROCCOR", "ICRCOOCICHROHIIIIORCOCCCOHIOOC"}, this, object);
        }

        @SerializedName(value="uuid")
        public UUID uuid() {
            return this.CRRICOHCHIRRHICORRIOIOHIROCCOR;
        }

        @SerializedName(value="username")
        public String username() {
            return this.ICRCOOCICHROHIIIIORCOCCCOHIOOC;
        }
    }

    public static final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends Record {
        @SerializedName(value="content_type")
        private final String contentType;
        @SerializedName(value="expected_size_bytes")
        private final int IRCHHOHCCIRHIRRRHHRIHCHCOIICRH;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, int n) {
            super();
            this.contentType = string;
            this.IRCHHOHCCIRHIRRRHHRIHCHCOIICRH = n;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "contentType;expectedSizeBytes", "contentType", "IRCHHOHCCIRHIRRRHHRIHCHCOIICRH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "contentType;expectedSizeBytes", "contentType", "IRCHHOHCCIRHIRRRHHRIHCHCOIICRH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "contentType;expectedSizeBytes", "contentType", "IRCHHOHCCIRHIRRRHHRIHCHCOIICRH"}, this, object);
        }

        @SerializedName(value="content_type")
        public String IOOOHCRIOCRORCHIHOCORIHCIOHIHI() {
            return this.contentType;
        }

        @SerializedName(value="expected_size_bytes")
        public int HHHICORICCRIRIHHHRHCOCIOCCOHCI() {
            return this.IRCHHOHCCIRHIRRRHHRIHCHCOIICRH;
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        @SerializedName(value="conversationId")
        private final String RHIORIHHRICOROHHOOHHCRHOIRCRIO;
        @SerializedName(value="clientMessageId")
        private final String CHIRROIROHRRHCORCCOOHCCCOIHIOR;
        @SerializedName(value="status")
        private final String CRHHOIRIHOIIIRIRICOIOHORRROICH;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2, String string3) {
            super();
            this.RHIORIHHRICOROHHOOHHCRHOIRCRIO = string;
            this.CHIRROIROHRRHCORCCOOHCCCOIHIOR = string2;
            this.CRHHOIRIHOIIIRIRICOIOHORRROICH = string3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "conversationId;clientMessageId;status", "RHIORIHHRICOROHHOOHHCRHOIRCRIO", "CHIRROIROHRRHCORCCOOHCCCOIHIOR", "CRHHOIRIHOIIIRIRICOIOHORRROICH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "conversationId;clientMessageId;status", "RHIORIHHRICOROHHOOHHCRHOIRCRIO", "CHIRROIROHRRHCORCCOOHCCCOIHIOR", "CRHHOIRIHOIIIRIRICOIOHORRROICH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "conversationId;clientMessageId;status", "RHIORIHHRICOROHHOOHHCRHOIRCRIO", "CHIRROIROHRRHCORCCOOHCCCOIHIOR", "CRHHOIRIHOIIIRIRICOIOHORRROICH"}, this, object);
        }

        @SerializedName(value="conversationId")
        public String RIOIRORIROOOCORHRORORHHIHRCIOO() {
            return this.RHIORIHHRICOROHHOOHHCRHOIRCRIO;
        }

        @SerializedName(value="clientMessageId")
        public String ICRRRRRCIOCCCCOIOHCROHHHIRROIC() {
            return this.CHIRROIROHRRHCORCCOOHCCCOIHIOR;
        }

        @SerializedName(value="status")
        public String status() {
            return this.CRHHOIRIHOIIIRIRICOIOHORRROICH;
        }
    }
}

