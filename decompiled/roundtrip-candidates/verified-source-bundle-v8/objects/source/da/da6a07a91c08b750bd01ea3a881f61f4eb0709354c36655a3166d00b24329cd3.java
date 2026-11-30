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
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.websocket.conversation.v1.Conversation;
import com.lunarclient.websocket.conversation.v1.ConversationMessage;
import com.lunarclient.websocket.conversation.v1.ConversationParticipant;
import com.lunarclient.websocket.conversation.v1.ConversationReference;
import com.lunarclient.websocket.conversation.v1.ConversationType;
import com.lunarclient.websocket.conversation.v1.IconPolicy;
import com.lunarclient.websocket.conversation.v1.InvitePolicy;
import com.lunarclient.websocket.conversation.v1.MessagePinningPolicy;
import com.lunarclient.websocket.conversation.v1.NamePolicy;
import com.lunarclient.websocket.conversation.v1.PreSendAction;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    @Nullable
    private UUID OROOHIIHICIHCHHHIRIRCCIIRIHCHC;
    private final List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RHOOCIRHCRCOOIRHHCIRHHOHIIICOH = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
    private final Deque<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OOOOCIIIHORHHICRCCRRICRRCRRCCI = new ArrayDeque<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    private final Set<UUID> CICHORRCIRHHCCCIROCHCOIROHOCII = new HashSet<UUID>();
    private final Map<UUID, PreSendAction> ICRHHOIIHIRIHCCOCIOOOOOCROCOOH = new HashMap<UUID, PreSendAction>();
    private ConversationType CHICCCCROROCCIRCHRCRCIROHOIIIH;
    @Nullable
    private Instant CIIORHHCRIOCIIRRROCHRHOORIHHIO;
    @Nullable
    private String name;
    @Nullable
    private String HCOIIHCHIRCCRCIIRHCIRRHCHRIHOR;
    @Nullable
    private UUID OCIIORHCCCORCCIROOIIHRRHOHRHRR;
    private int CHRHOHIOHIRCCCOOCROHHOHCCCOCOC;
    private InvitePolicy HCOHHRORIIHRCRIHIHIOCIROOICRIC = InvitePolicy.INVITE_POLICY_UNSPECIFIED;
    private NamePolicy HHHRIRCOOOIIHHORCHIOORHOICHOOR = NamePolicy.NAME_POLICY_UNSPECIFIED;
    private IconPolicy CRHOROCCOROCRRHRIOIICICCOICCHH = IconPolicy.ICON_POLICY_UNSPECIFIED;
    private MessagePinningPolicy HOCIRCICIRCHCHCHICIIHICHICIRIO = MessagePinningPolicy.MESSAGE_PINNING_POLICY_UNSPECIFIED;
    private int RIROCOOORRCIOCOCOOCRRRIHOOIIHI;
    private boolean COCRCRCOCORRHOOICICCRRHRHRCRRI = true;
    @Nullable
    private Instant HOICRRIROHRIROHIHOHOOIROHIHHCR;
    @Nullable
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CROIHIHRHHCHCRHHRHCRCOIRIIHRHO;
    @Nullable
    private UUID IOCHOICRIRIOORCCCIICRRORICOROR;
    @Nullable
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HIOICCCCOIIHCICIHICHOHRRHOIOIO;
    @Nullable
    private Instant RRICIRRRHIHRHRHROOHIIRHOHHCRCO;

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO(ConversationReference conversationReference) {
        super();
        if (conversationReference.hasConversationReference()) {
            this.OROOHIIHICIHCHHHIRIRCCIIRIHCHC = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationReference.getConversationReference());
        }
    }

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Conversation conversation) {
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = new OOOIOHCCCRHHIIRHHIORRIOIRORICO(conversation.getConversationReference());
        oOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(conversation);
        return oOOIOHCCCRHHIIRHHIORRIOIRORICO;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Conversation conversation) {
        this.COCRCRCOCORRHOOICICCRRHRHRCRRI = false;
        if (conversation.getConversationReference().hasConversationReference()) {
            this.OROOHIIHICIHCHHHIRIRCCIIRIHCHC = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversation.getConversationReference().getConversationReference());
        }
        this.CHICCCCROROCCIRCHRCRCIROHOIIIH = conversation.getType();
        this.CIIORHHCRIOCIIRRROCHRHOORIHHIO = conversation.hasLastActivityTime() ? OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversation.getLastActivityTime()) : null;
        this.name = conversation.hasName() ? conversation.getName() : null;
        this.HCOIIHCHIRCCRCIIRHCIRRHCHRIHOR = conversation.hasConversationImageUrl() ? conversation.getConversationImageUrl() : null;
        this.OCIIORHCCCORCCIROOIIHRRHOHRHRR = conversation.hasOwnerUuid() ? OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversation.getOwnerUuid()) : null;
        this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC = conversation.hasParticipantLimit() ? conversation.getParticipantLimit() : 0;
        this.HCOHHRORIIHRCRIHIHIOCIROOICRIC = conversation.hasInvitePolicy() ? conversation.getInvitePolicy() : InvitePolicy.INVITE_POLICY_UNSPECIFIED;
        this.HHHRIRCOOOIIHHORCHIOORHOICHOOR = conversation.hasNamePolicy() ? conversation.getNamePolicy() : NamePolicy.NAME_POLICY_UNSPECIFIED;
        this.CRHOROCCOROCRRHRIOIICICCOICCHH = conversation.hasIconPolicy() ? conversation.getIconPolicy() : IconPolicy.ICON_POLICY_UNSPECIFIED;
        MessagePinningPolicy messagePinningPolicy = this.HOCIRCICIRCHCHCHICIIHICHICIRIO = conversation.hasMessagePinningPolicy() ? conversation.getMessagePinningPolicy() : MessagePinningPolicy.MESSAGE_PINNING_POLICY_UNSPECIFIED;
        if (conversation.hasUserState()) {
            this.RIROCOOORRCIOCOCOOCRRRIHOOIIHI = conversation.getUserState().getUnreadCount();
            this.HOICRRIROHRIROHIHOHOOIROHIHHCR = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversation.getUserState().getLastSeenTime());
        } else {
            this.RIROCOOORRCIOCOCOOCRRRIHOOIIHI = 0;
            this.HOICRRIROHRIROHIHOHOOIROHIHHCR = null;
        }
        this.RHOOCIRHCRCOOIRHHCIRHHOHIIICOH.clear();
        Object object = conversation.getParticipantsList().iterator();
        while (object.hasNext()) {
            ConversationParticipant conversationParticipant = object.next();
            this.RHOOCIRHCRCOOIRHHCIRHHOHIIICOH.add(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationParticipant));
        }
        if (conversation.hasLatestMessage() && (object = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversation.getLatestMessage())) != null) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object);
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> optional = this.OOOOCIIIHORHHICRCCRRICRRCRRCCI.stream().filter(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.getId().equals(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId())).findFirst();
        if (optional.isPresent()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = optional.get();
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCIRHICOHRHCIOCRCCHOOORCIRORH());
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IIICOOCHOCRRIOHRHRRROICIIORHRR());
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRCHRHICHIRCOOCCORCICROOOCIHIO());
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getKind());
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.IRHCIOORICHCIHORHRIICCOOHIRCCO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHOIRIIOHICOOHCOIRHOCCHCCCRROR());
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.COHROOIHIIIRROOHRCOCCCCCOCCICH(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHRCORROHOORHOHICCOIHRICHIICHO());
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHOIRIIOHICOOHCOIRHOCCHCCCRROR()) {
                this.CICHORRCIRHHCCCIROCHCOIROHOCII.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId());
            } else {
                this.CICHORRCIRHHCCCIROCHCOIROHOCII.remove(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId());
            }
            return;
        }
        this.OOOOCIIIHORHHICRCCRRICRRCRRCCI.addFirst(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHOIRIIOHICOOHCOIRHOCCHCCCRROR()) {
            this.CICHORRCIRHHCCCIROCHCOIROHOCII.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId());
        }
    }

    public void ORICIOIIIIIORCHCICCRHRORRRCCHR(List<ConversationMessage> list) {
        for (ConversationMessage conversationMessage : list) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessage);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    public void RCRRCRHHHROHIICRIORCORRRHOIHOO(UUID uUID) {
        this.OOOOCIIIHORHHICRCCRRICRRCRRCCI.removeIf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId().equals(uUID));
        this.CICHORRCIRHHCCCIROCHCOIROHOCII.remove(uUID);
    }

    public void CCOICHHORHHIHOCCROHHOHORCOOCII(@Nullable UUID uUID) {
        HashSet hashSet = new HashSet();
        this.OOOOCIIIHORHHICRCCRRICRRCRRCCI.removeIf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            boolean bl;
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IIICOOCHOCRRIOHRHRRROICIIORHRR();
            boolean bl2 = bl = uUID == null || oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null && uUID.equals(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR());
            if (bl) {
                hashSet.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId());
            }
            return bl;
        });
        this.CICHORRCIRHHCCCIROCHCOIROHOCII.removeAll(hashSet);
    }

    public void RORRORIHIIOIOOIRHIHIIIHROCOHHR(List<ConversationMessage> list) {
        this.CICHORRCIRHHCCCIROCHCOIROHOCII.clear();
        for (ConversationMessage conversationMessage : list) {
            UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessage.getId());
            this.CICHORRCIRHHCCCIROCHCOIROHOCII.add(uUID);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conversationMessage);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRHCIOORICHCIHORHRIICCOOHIRCCO(true);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UuidAndUsername uuidAndUsername, PreSendAction preSendAction) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uuidAndUsername.getUuid());
        if (preSendAction == PreSendAction.PRE_SEND_ACTION_NONE || preSendAction == PreSendAction.PRE_SEND_ACTION_UNSPECIFIED) {
            this.ICRHHOIIHIRIHCCOCIOOOOOCROCOOH.remove(uUID);
            return;
        }
        this.ICRHHOIIHIRIHCCOCIOOOOOCROCOOH.put(uUID, preSendAction);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        if (this.OROOHIIHICIHCHHHIRIRCCIIRIHCHC != null) {
            jsonObject.addProperty("conversationId", this.OROOHIIHICIHCHHHIRIRCCIIRIHCHC.toString());
        }
        jsonObject.addProperty("type", this.CHICCCCROROCCIRCHRCRCIROHOIIIH != null ? this.CHICCCCROROCCIRCHRCRCIROHOIIIH.name() : ConversationType.CONVERSATION_TYPE_UNSPECIFIED.name());
        if (this.name != null) {
            jsonObject.addProperty("name", this.name);
        }
        if (this.HCOIIHCHIRCCRCIIRHCIRRHCHRIHOR != null) {
            jsonObject.addProperty("conversationImageUrl", this.HCOIIHCHIRCCRCIIRHCIRRHCHRIHOR);
        }
        if (this.OCIIORHCCCORCCIROOIIHRRHOHRHRR != null) {
            jsonObject.addProperty("ownerUuid", this.OCIIORHCCCORCCIROOIIHRRHOHRHRR.toString());
        }
        jsonObject.addProperty("participantLimit", this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC);
        jsonObject.addProperty("invitePolicy", this.HCOHHRORIIHRCRIHIHIOCIROOICRIC.name());
        jsonObject.addProperty("namePolicy", this.HHHRIRCOOOIIHHORCHIOORHOICHOOR.name());
        jsonObject.addProperty("iconPolicy", this.CRHOROCCOROCRRHRIOIICICCOICCHH.name());
        jsonObject.addProperty("messagePinningPolicy", this.HOCIRCICIRCHCHCHICIIHICHICIRIO.name());
        jsonObject.addProperty("unreadCount", this.RIROCOOORRCIOCOCOOCRRRIHOOIIHI);
        jsonObject.addProperty("isStub", this.COCRCRCOCORRHOOICICCRRHRHRCRRI);
        if (this.HOICRRIROHRIROHIHOHOOIROHIHHCR != null) {
            jsonObject.addProperty("lastSeenTimeMs", this.HOICRRIROHRIROHIHOHOOIROHIHHCR.toEpochMilli());
        }
        if (this.CIIORHHCRIOCIIRRROCHRHOORIHHIO != null) {
            jsonObject.addProperty("lastActivityTimeMs", this.CIIORHHCRIOCIIRRROCHRHOORIHHIO.toEpochMilli());
        }
        JsonArray jsonArray = new JsonArray();
        this.RHOOCIRHCRCOOIRHHCIRHHOHIIICOH.forEach(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> jsonArray.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.provide()));
        jsonObject.add("participants", jsonArray);
        JsonArray jsonArray2 = new JsonArray();
        this.CICHORRCIRHHCCCIROCHCOIROHOCII.forEach(uUID -> jsonArray2.add(uUID.toString()));
        jsonObject.add("pinnedMessageIds", jsonArray2);
        JsonArray jsonArray3 = new JsonArray();
        this.ICRHHOIIHIRIHCCOCIOOOOOCROCOOH.forEach((uUID, preSendAction) -> {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("userId", uUID.toString());
            jsonObject.addProperty("action", preSendAction.name());
            jsonArray3.add(jsonObject);
        });
        jsonObject.add("preSendActions", jsonArray3);
        JsonArray jsonArray4 = new JsonArray();
        this.OOOOCIIIHORHHICRCCRRICRRCRRCCI.forEach(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> jsonArray4.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.provide()));
        jsonObject.add("messages", jsonArray4);
        return jsonObject;
    }

    @Nullable
    @Generated
    public UUID HOROCCIHROHICHICHCHICOHOHRRHHR() {
        return this.OROOHIIHICIHCHHHIRIRCCIIRIHCHC;
    }

    @Generated
    public List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OOIICHCRCHIOOIIOHRRIRRHRHIOOCI() {
        return this.RHOOCIRHCRCOOIRHHCIRHHOHIIICOH;
    }

    @Generated
    public Deque<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RHHHCORHCCHRORROHRRHIHCRICHIIH() {
        return this.OOOOCIIIHORHHICRCCRRICRRCRRCCI;
    }

    @Generated
    public Set<UUID> CHIIOHOICRCHRIOORHCCHRRIOHORIC() {
        return this.CICHORRCIRHHCCCIROCHCOIROHOCII;
    }

    @Generated
    public Map<UUID, PreSendAction> OHIIOOHROHOHCHOHOOCIOIOHROCCHC() {
        return this.ICRHHOIIHIRIHCCOCIOOOOOCROCOOH;
    }

    @Generated
    public ConversationType getType() {
        return this.CHICCCCROROCCIRCHRCRCIROHOIIIH;
    }

    @Nullable
    @Generated
    public Instant HHCRHHHOIOOOROOIOHCRICHOORIRCC() {
        return this.CIIORHHCRIOCIIRRROCHRHOORIHHIO;
    }

    @Nullable
    @Generated
    public String getName() {
        return this.name;
    }

    @Nullable
    @Generated
    public String getConversationImageUrl() {
        return this.HCOIIHCHIRCCRCIIRHCIRRHCHRIHOR;
    }

    @Nullable
    @Generated
    public UUID OCCCROCOCORIHIROIHHRHRIIROIOIC() {
        return this.OCIIORHCCCORCCIROOIIHRRHOHRHRR;
    }

    @Generated
    public int getParticipantLimit() {
        return this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC;
    }

    @Generated
    public InvitePolicy getInvitePolicy() {
        return this.HCOHHRORIIHRCRIHIHIOCIROOICRIC;
    }

    @Generated
    public NamePolicy getNamePolicy() {
        return this.HHHRIRCOOOIIHHORCHIOORHOICHOOR;
    }

    @Generated
    public IconPolicy getIconPolicy() {
        return this.CRHOROCCOROCRRHRIOIICICCOICCHH;
    }

    @Generated
    public MessagePinningPolicy getMessagePinningPolicy() {
        return this.HOCIRCICIRCHCHCHICIIHICHICIRIO;
    }

    @Generated
    public int getUnreadCount() {
        return this.RIROCOOORRCIOCOCOOCRRRIHOOIIHI;
    }

    @Generated
    public boolean OROIOHRIHIOOOIHRRHRHORHOHORORI() {
        return this.COCRCRCOCORRHOOICICCRRHRHRCRRI;
    }

    @Nullable
    @Generated
    public Instant CHOIHOIRHIHHHIHCROCOHROCOHHCRO() {
        return this.HOICRRIROHRIROHIHOHOOIROHIHHCR;
    }

    @Nullable
    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRRIOHHCHICIOHHOOOCIOIOICHHRCO() {
        return this.CROIHIHRHHCHCRHHRHCRCOIRIIHRHO;
    }

    @Nullable
    @Generated
    public UUID OOIIHOIICHHCCHHOROIHIOCOORICRI() {
        return this.IOCHOICRIRIOORCCCIICRRORICOROR;
    }

    @Nullable
    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OICHCCICHRICOHRCIRHICHICICIHIC() {
        return this.HIOICCCCOIIHCICIHICHOHRRHOIOIO;
    }

    @Nullable
    @Generated
    public Instant CIICHRHRIOOHOROCCOHOROOCRCCCII() {
        return this.RRICIRRRHIHRHRHROOHIIRHOHHCRCO;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationType conversationType) {
        this.CHICCCCROROCCIRCHRCRCIROHOIIIH = conversationType;
    }

    @Generated
    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable Instant instant) {
        this.CIIORHHCRIOCIIRRROCHRHOORIHHIO = instant;
    }

    @Generated
    public void setName(@Nullable String string) {
        this.name = string;
    }

    @Generated
    public void HCHRHHOCIOCHRHHIRROOOHHIRIRRCH(@Nullable String string) {
        this.HCOIIHCHIRCCRCIIRHCIRRHCHRIHOR = string;
    }

    @Generated
    public void CCCIIRCCRROOHRROOHRICOCRRIIHOO(@Nullable UUID uUID) {
        this.OCIIORHCCCORCCIROOIIHRRHOHRHRR = uUID;
    }

    @Generated
    public void CHRRHRRRCCCHRCCIHCICCCIHCIRICC(int n) {
        this.CHRHOHIOHIRCCCOOCROHHOHCCCOCOC = n;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InvitePolicy invitePolicy) {
        this.HCOHHRORIIHRCRIHIHIOCIROOICRIC = invitePolicy;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(NamePolicy namePolicy) {
        this.HHHRIRCOOOIIHHORCHIOORHOICHOOR = namePolicy;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IconPolicy iconPolicy) {
        this.CRHOROCCOROCRRHRIOIICICCOICCHH = iconPolicy;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(MessagePinningPolicy messagePinningPolicy) {
        this.HOCIRCICIRCHCHCHICIIHICHICIRIO = messagePinningPolicy;
    }

    @Generated
    public void IRHIROHOCCIRICHHORHICHOCOHHOOC(int n) {
        this.RIROCOOORRCIOCOCOOCRRRIHOOIIHI = n;
    }

    @Generated
    public void CHROICHIRCIOIRRCRRRHHIRHHORHIO(boolean bl) {
        this.COCRCRCOCORRHOOICICCRRHRHRCRRI = bl;
    }

    @Generated
    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(@Nullable Instant instant) {
        this.HOICRRIROHRIROHIHOHOOIROHIHHCR = instant;
    }

    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@Nullable OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.CROIHIHRHHCHCRHHRHCRCOIRIIHRHO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public void HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH(@Nullable UUID uUID) {
        this.IOCHOICRIRIOORCCCIICRRORICOROR = uUID;
    }

    @Generated
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@Nullable OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.HIOICCCCOIIHCICIHICHOHRRHOIOIO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Generated
    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(@Nullable Instant instant) {
        this.RRICIRRRHIHRHRHROOHIIRHOHHCRCO = instant;
    }
}

