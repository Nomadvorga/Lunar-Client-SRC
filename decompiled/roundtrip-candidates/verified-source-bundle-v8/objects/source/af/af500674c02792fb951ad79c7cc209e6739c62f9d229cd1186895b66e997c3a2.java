/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  io.sentry.Breadcrumb
 *  it.unimi.dsi.fastutil.objects.Object2LongMap
 *  it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap
 *  lombok.Generated
 *  org.joml.Vector3f
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.gson.JsonObject;
import com.google.protobuf.Any;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.lunarclient.common.v1.InMenus;
import com.lunarclient.common.v1.InboundHostedWorld;
import com.lunarclient.common.v1.InboundInMenus;
import com.lunarclient.common.v1.InboundLocation;
import com.lunarclient.common.v1.InboundMinecraftRealms;
import com.lunarclient.common.v1.InboundReplayWorld;
import com.lunarclient.common.v1.InboundRewindWorld;
import com.lunarclient.common.v1.InboundServer;
import com.lunarclient.common.v1.InboundSinglePlayer;
import com.lunarclient.common.v1.Location;
import com.lunarclient.common.v1.ServerRichStatus;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.gameipc.location.v1.UpdateLocationRequest;
import com.lunarclient.gameipc.promotion.v1.PromotionType;
import com.lunarclient.websocket.analytics.v1.AnalyticsService;
import com.lunarclient.websocket.analytics.v1.RecordPinnedServerInteractionRequest;
import com.lunarclient.websocket.apollo.v1.ApolloService;
import com.lunarclient.websocket.badge.v1.BadgeService;
import com.lunarclient.websocket.badge.v1.RefreshBadgesPush;
import com.lunarclient.websocket.conversation.v1.ConversationAddParticipantsPush;
import com.lunarclient.websocket.conversation.v1.ConversationAddPinnedMessagePush;
import com.lunarclient.websocket.conversation.v1.ConversationAddedPush;
import com.lunarclient.websocket.conversation.v1.ConversationMessageHistoryDeletedPush;
import com.lunarclient.websocket.conversation.v1.ConversationMessagePush;
import com.lunarclient.websocket.conversation.v1.ConversationOwnerUpdatePush;
import com.lunarclient.websocket.conversation.v1.ConversationPreSendActionPush;
import com.lunarclient.websocket.conversation.v1.ConversationRemoveMessagePush;
import com.lunarclient.websocket.conversation.v1.ConversationRemoveParticipantPush;
import com.lunarclient.websocket.conversation.v1.ConversationRemovePinnedMessagePush;
import com.lunarclient.websocket.conversation.v1.ConversationRemovedPush;
import com.lunarclient.websocket.conversation.v1.ConversationService;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateIconPolicyPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateIconPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateInvitePolicyPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateMessagePinningPolicyPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateNamePolicyPush;
import com.lunarclient.websocket.conversation.v1.ConversationUpdateNamePush;
import com.lunarclient.websocket.conversation.v1.LoginResponse;
import com.lunarclient.websocket.conversation.v1.RefreshConversationsPush;
import com.lunarclient.websocket.cosmetic.v2.CosmeticOwnershipVisibility;
import com.lunarclient.websocket.cosmetic.v2.CosmeticService;
import com.lunarclient.websocket.cosmetic.v2.PlayerCosmeticsPushV2;
import com.lunarclient.websocket.cosmetic.v2.RefreshCosmeticsPush;
import com.lunarclient.websocket.emote.v1.EmoteService;
import com.lunarclient.websocket.emote.v1.EquippedEmote;
import com.lunarclient.websocket.emote.v1.RecommendedJam;
import com.lunarclient.websocket.emote.v1.RefreshEmotesPush;
import com.lunarclient.websocket.emote.v1.StopEmotePush;
import com.lunarclient.websocket.emote.v1.UseEmotePush;
import com.lunarclient.websocket.friend.v1.BroadcastLocationChangeRequest;
import com.lunarclient.websocket.friend.v1.BroadcastServerKickRequest;
import com.lunarclient.websocket.friend.v1.FriendRadioInfoPush;
import com.lunarclient.websocket.friend.v1.FriendRemovedYouPush;
import com.lunarclient.websocket.friend.v1.FriendRequest;
import com.lunarclient.websocket.friend.v1.FriendRequestAcceptedPush;
import com.lunarclient.websocket.friend.v1.FriendRequestCanceledPush;
import com.lunarclient.websocket.friend.v1.FriendRequestDeniedPush;
import com.lunarclient.websocket.friend.v1.FriendRequestReceivedPush;
import com.lunarclient.websocket.friend.v1.FriendService;
import com.lunarclient.websocket.friend.v1.FriendSocials;
import com.lunarclient.websocket.friend.v1.FriendStatusPush;
import com.lunarclient.websocket.friend.v1.LastSeenVisibility;
import com.lunarclient.websocket.friend.v1.OfflineFriend;
import com.lunarclient.websocket.friend.v1.OnlineFriend;
import com.lunarclient.websocket.handshake.v1.Handshake;
import com.lunarclient.websocket.handshake.v1.SessionIdentifyPush;
import com.lunarclient.websocket.heartbeat.v1.HeartbeatService;
import com.lunarclient.websocket.heartbeat.v1.RefreshMetadataPush;
import com.lunarclient.websocket.hostedworld.v1.HostedWorldAvailablePush;
import com.lunarclient.websocket.hostedworld.v1.HostedWorldService;
import com.lunarclient.websocket.hostedworld.v1.HostedWorldStatusPush;
import com.lunarclient.websocket.hostedworld.v1.HostedWorldWhitelistedPush;
import com.lunarclient.websocket.hostedworld.v1.JoinHostedWorldPush;
import com.lunarclient.websocket.hostedworld.v1.Joinability;
import com.lunarclient.websocket.jam.v1.JamService;
import com.lunarclient.websocket.jam.v1.RefreshJamsPush;
import com.lunarclient.websocket.legacyapi.v1.LegacyApiService;
import com.lunarclient.websocket.liveexperience.v1.LiveExperienceService;
import com.lunarclient.websocket.marker.v1.MarkerService;
import com.lunarclient.websocket.marker.v1.NewMarkerPush;
import com.lunarclient.websocket.notification.v1.DisplayChatMessagePush;
import com.lunarclient.websocket.notification.v1.DisplayNotificationPush;
import com.lunarclient.websocket.notification.v1.NotificationService;
import com.lunarclient.websocket.paynow.v1.OpenPayNowCheckoutPush;
import com.lunarclient.websocket.performance.v1.PerformanceService;
import com.lunarclient.websocket.promotion.v1.LoginResponse;
import com.lunarclient.websocket.promotion.v1.PromotionService;
import com.lunarclient.websocket.protocol.v1.ClientboundWebSocketMessage;
import com.lunarclient.websocket.protocol.v1.WebSocketRichClosePush;
import com.lunarclient.websocket.radio.v1.PlayerRadioPush;
import com.lunarclient.websocket.radio.v1.RadioService;
import com.lunarclient.websocket.screenshot.v1.ScreenshotService;
import com.lunarclient.websocket.server.v1.ServerService;
import com.lunarclient.websocket.skyblock.v1.DungeonUpdatePush;
import com.lunarclient.websocket.skyblock.v1.SkyblockService;
import com.lunarclient.websocket.socials.v1.LoginRequest;
import com.lunarclient.websocket.socials.v1.RefreshSocialsPush;
import com.lunarclient.websocket.socials.v1.SocialsService;
import com.lunarclient.websocket.spray.v1.EquippedSpray;
import com.lunarclient.websocket.spray.v1.OwnedSpray;
import com.lunarclient.websocket.spray.v1.RemoveSprayPush;
import com.lunarclient.websocket.spray.v1.SprayService;
import com.lunarclient.websocket.spray.v1.UseSprayPush;
import com.lunarclient.websocket.store.v1.IncomingGiftPrivacy;
import com.lunarclient.websocket.store.v1.StoreService;
import com.lunarclient.websocket.subscription.v1.SubscriptionService;
import com.lunarclient.websocket.tebex.v1.OpenTebexJsCheckoutPush;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.CROHOCIHCIORCIRRCHOHHRORIOHRHH;
import com.moonsworth.lunar.client.util.HCCROCCCIOOCIORICICOICCCCIIIOI;
import com.moonsworth.lunar.client.util.ICIRHCORRIORIIHIHICIIIHIOROHRC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import io.sentry.Breadcrumb;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import java.net.URI;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import lombok.Generated;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.handshake.ServerHandshake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends WebSocketClient
implements com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private static UUID CIRHHCCORHHRRHCIRORRHROHOIIOOI;
    private static InboundLocation OIORRIIHIHHOHCRRHIOORCRCHHHIOH;
    private static Location ICOOCIOIHRICHIRRCHCCIOHOHRRORR;
    private static ICOIIRIRRICCHHCCHRIHCHIROCOOHO CIRIHHRCHOORCCOHCROOHIOCCOICOO;
    private final Handshake ICHCOCCIICOOOIOROHOHHRHIHRCIOO;
    private final OHICCRROROHOORIOHHOIHIHHIRCOHC CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI = new OHICCRROROHOORIOHHOIHIHHIRCOHC(this);
    private final Map<Class<? extends Message>, Consumer<? extends Message>> HOICCIROIIIIIOIHIIRIIHROOCOHCI = new HashMap<Class<? extends Message>, Consumer<? extends Message>>();
    private final Map<Class<? extends Message>, Cache<UUID, ? extends Message>> OHCOCCHIHOHHICHOOIICIOHRCHOHIH = new HashMap<Class<? extends Message>, Cache<UUID, ? extends Message>>();
    private WebSocketRichClosePush ICHIRRICIHRCRCOOHRICOHHRRCOHHC = null;
    private final ApolloService.Interface OCHORORRIIIHCHOHOOIIHHRRRCCHRI = ApolloService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final ConversationService.Interface CRHOIRHCRRHCIIRICOOCOOIHHOCOII = ConversationService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final CosmeticService.Interface HCHCHOIICOIOROIOIRIORRCIOROCIH = CosmeticService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final RadioService.Interface OROICRHHOCHIICIHOIORIRICHIOIOH = RadioService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final StoreService.Interface IOICHCHHRCOCICOICIOHRRIOOCCHOC = StoreService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final EmoteService.Interface HOCHOOCHRHCIRORRCOOCCIRIICRICO = EmoteService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final SprayService.Interface HROIOIIOIOHRHHRCCCRHORIHHOHIOR = SprayService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final BadgeService.Interface HHHRCHRHRCRORICOOHHOHRCCHHOOII = BadgeService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final FriendService.Interface ORIOIIHOOICRHOHRIRIRRIIHCROIOH = FriendService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final HeartbeatService.Interface CCCHIHHCOHOROHIHOCROOCCOCROOIO = HeartbeatService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final NotificationService.Interface RCOHIROHORIIHHOHHRIHRCIOROOIOC = NotificationService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final SubscriptionService.Interface HRRRHIICIIICOCCHCOHIHOIRROCCHO = SubscriptionService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final LegacyApiService.Interface HOORROHHCOOCCCCHRCOROOOCRICOHC = LegacyApiService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final PerformanceService.Interface HHIHCOHCIROICCOIICHROIIOIRORCI = PerformanceService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final HostedWorldService.Interface CHCCHCCHCRIOCCOOCOOIHHRRCIIRCR = HostedWorldService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final AnalyticsService.Interface OHCCHCRCOIHOOCICCIIIOCOCIIROII = AnalyticsService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final LiveExperienceService.Interface CRIIHHOCCCHHCCCCORRHIOOOCRHIRI = LiveExperienceService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final ScreenshotService.Interface CRIRHRRCIIORRIHCHOCOROOIRHCIIO = ScreenshotService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final ServerService.Interface COIIOCRHIOHHHRCIRIRCHHRRIOCROR = ServerService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final SocialsService.Interface IRHROOHICCROCOCHCIRHOOHICHOOIC = SocialsService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final JamService.Interface IOIICICICOOIRHRHOOIIIHOORIOIIO = JamService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final SkyblockService.Interface RRIHHRROIIHCHOCHHOHCRRIOHCORHO = SkyblockService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final PromotionService.Interface OIHORORRRHOHHORCIHHHIORRICIRRI = PromotionService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private final MarkerService.Interface ORHHICHHORHCCIRRHOCCCIIOHCRHOC = MarkerService.newStub(this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI);
    private boolean IOHHORRIORIHRHHRIIOOOHHOIOHRCR = false;
    private final com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC IOOHCOCOORHROIIHIOROOCICOHROOO = new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    private final com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHRCIIICHCCCHCHIIOOIOCIOOOIICI;
    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI RHHHROIRRHRRCHOCOORCROHIHOOIRR = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED;
    private boolean IOIORROIIOOIOHHICIHIRRRRRHHOOO;
    private LastSeenVisibility HHIICCORRCRRRRRCCHCCHHIIOHCHRC;
    private IncomingGiftPrivacy ORHCIOCRHHIHIHHROICRIHOOOHHRCI;
    private CosmeticOwnershipVisibility RORIOCCIRCOOCORHIOOIORIOCHOOHH;
    private long HHCHIOOIRHHIIICROHHHROHORIIICC;
    private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC HCOORORCRRIICRRCIRHRIIICORHROC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Handshake handshake) {
        super(URI.create(com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC.IOOOHICCHOHRCICHOHHIORCCRROCCR() + "/game"), new Draft_6455(), Map.of("sentry-trace", CCCIIRCCRROOHRROOHRICOCRRIIHOO.IHIRRRCHHIHIHRCHICOICCIIHIIOHH, "User-Agent", "Lunar Client " + com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHICICIIIHIRCRIIIIHHROHHOIOORR()), 30000);
        this.HCOORORCRRIICRRCIRHRIIICORHROC.ROHRCOCIOHCROOHCICRRCRHIHHOIOI(handshake.getIdentity().getAuthenticatorJwt());
        this.ICHCOCCIICOOOIOROHOHHRHIHRCIOO = handshake;
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Assets", (Object)"Instantiate", new Object[0]);
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED);
        this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("admin", false);
        this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(false);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LastSeenVisibility.LAST_SEEN_VISIBILITY_UNSPECIFIED);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IncomingGiftPrivacy.INCOMING_GIFT_PRIVACY_UNSPECIFIED);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CosmeticOwnershipVisibility.COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED);
        this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(0L);
        if (this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHRIIIRRHCIHROHICRHROCHRRORRRI() != null) {
            this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("onlineStatus", this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHRIIIRRHCIHROHICRHROCHRRORRRI().CRROCRCIHORRHOOIHHCCHCHHOHORRI().getName());
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshMetadataPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationMessagePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationPreSendActionPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationOwnerUpdatePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationAddParticipantsPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationRemoveParticipantPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateNamePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateIconPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationAddPinnedMessagePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationRemovePinnedMessagePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateInvitePolicyPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateNamePolicyPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateIconPolicyPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateMessagePinningPolicyPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationAddedPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationRemovedPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationRemoveMessagePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationMessageHistoryDeletedPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshConversationsPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendStatusPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRemovedYouPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DisplayChatMessagePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PlayerCosmeticsPushV2.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PlayerRadioPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UseEmotePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(StopEmotePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UseSprayPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RemoveSprayPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequestReceivedPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DisplayNotificationPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequestAcceptedPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequestDeniedPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequestCanceledPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRadioInfoPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshEmotesPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshCosmeticsPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JoinHostedWorldPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HostedWorldStatusPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HostedWorldWhitelistedPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HostedWorldAvailablePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OpenTebexJsCheckoutPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OpenPayNowCheckoutPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SessionIdentifyPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshSocialsPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshBadgesPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshJamsPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DungeonUpdatePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(NewMarkerPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    private <T extends Message> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, Consumer<T> consumer) {
        this.HOICCIROIIIIIOIHIIRIIHROOCOHCI.put(clazz, consumer);
        this.OHCOCCHIHOHHICHOOIICIOHRCHOHIH.put(clazz, (Cache<UUID, ? extends Message>)CacheBuilder.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build());
    }

    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Any any) {
        for (Map.Entry<Class<? extends Message>, Consumer<? extends Message>> entry : this.HOICCIROIIIIIOIHIIRIIHROOCOHCI.entrySet()) {
            Message message;
            Class<? extends Message> clazz = entry.getKey();
            if (!any.is(clazz)) continue;
            try {
                message = any.unpack(clazz);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)("Failed to parse wrapped message for " + any.getTypeUrl()), new Object[0]);
                return false;
            }
            HCCROCCCIOOCIORICICOICCCCIIIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(message, entry.getValue());
            return true;
        }
        return false;
    }

    private <T extends Message> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, Class<T> clazz) {
        Cache<UUID, ? extends Message> cache = this.OHCOCCHIHOHHICHOOIICIOHRCHOHIH.get(clazz);
        if (cache == null) {
            return;
        }
        Message message = (Message)cache.getIfPresent((Object)uUID);
        if (message == null) {
            return;
        }
        cache.invalidate((Object)uUID);
        Consumer<? extends Message> consumer = this.HOICCIROIIIIIOIHIIRIIHROOCOHCI.get(clazz);
        HCCROCCCIOOCIORICICOICCCCIIIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(message, consumer);
    }

    private <T extends Message> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, T t2) {
        Class<?> clazz = t2.getClass();
        Cache<UUID, ? extends Message> cache = this.OHCOCCHIHOHHICHOOIICIOHRCHOHIH.get(clazz);
        if (cache == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)("Attempted to delay unregistered message type: " + clazz.getSimpleName()), new Object[0]);
            return;
        }
        cache.put((Object)uUID, t2);
    }

    @Override
    public void onOpen(ServerHandshake serverHandshake) {
        this.send(this.ICHCOCCIICOOOIOROHOHHRHIHRCIOO.toByteArray());
        CIRIHHRCHOORCCOHCROOHIOCCOICOO = null;
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.READY);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Assets", (Object)"Connection established as %s (%s)", this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHRIIIRRHCIHROHICRHROCHRRORRRI().getName(), this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHRIIIRRHCIHROHICRHROCHRRORRRI().CRROCRCIHORRHOOIHHCCHCHHOHORRI().getName());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RHCHOCIIIRCOCCHRIRRRCIOROHRICC().OHHRIOCIOHRIRCICROCOHIOCOICOHO();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::new));
        this.RHOIRIRCRRIOROCRIRIRICHRHOOHHI();
        com.moonsworth.lunar.client.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHHHORRRRROIIIOHOOHHROHROCOCO();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC != null) {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCOCOIHIRIRIRORIRRRCHIRIRRHOC();
            this.CHCCHCCHCRIOCCOOCOOIHHRRCIIRCR.login(null, com.lunarclient.websocket.hostedworld.v1.LoginRequest.newBuilder().build(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        this.ORIOIIHOOICRHOHRIRIRRIIHCROIOH.login(null, com.lunarclient.websocket.friend.v1.LoginRequest.getDefaultInstance(), loginResponse -> {
            FriendSocials friendSocials;
            com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
            UUID uUID;
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHRIIIRRHCIHROHICRHROCHRRORRRI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RRHICHRIRRRCORIIIOICHIOIROCCRO.fromProtobuf(loginResponse.getCurrentStatus()));
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().clear();
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RRRICRCIHCIORRCRCCOCCORORICOIR().clear();
            HashSet<UUID> hashSet = new HashSet<UUID>();
            for (OnlineFriend generatedMessageV3 : loginResponse.getOnlineFriendsList()) {
                uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(generatedMessageV3.getPlayer().getUuid());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID, generatedMessageV3.getPlayer().getUsername());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RRHICHRIRRRCORIIIOICHIOIROCCRO.fromProtobuf(generatedMessageV3.getStatus()));
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCCROCCCIOOCIORICICOICCCCIIIOI(System.currentTimeMillis());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(generatedMessageV3.getLocation());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(generatedMessageV3.getHostedWorldJoinability());
                if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getHostedWorldJoinability() != Joinability.JOINABILITY_ALLOWED) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHORIIIOCHRCRIROCRHCHCRHIRRIIO(false);
                }
                com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.get((String)generatedMessageV3.getMinecraftVersion().getEnum()).ifPresent(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO::CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICOHICROHIIIHCOIIROCCICOHOIHI(generatedMessageV3.getPlusColor().getColor());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCIHCHOIRHICOHOIRCIHCRCICRRCOO(generatedMessageV3.getLogoColor().getColor());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(generatedMessageV3.getBadgeId()));
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RROOORRICRROHHROORHRRIOOCRRCOH(generatedMessageV3.getRankName());
                if (generatedMessageV3.hasFriendsSince()) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(generatedMessageV3.getFriendsSince()));
                }
                friendSocials = generatedMessageV3.getSocials();
                if (generatedMessageV3.hasSocials()) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendSocials);
                }
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                hashSet.add(uUID);
            }
            for (OfflineFriend offlineFriend : loginResponse.getOfflineFriendsList()) {
                uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(offlineFriend.getPlayer().getUuid());
                if (hashSet.contains(uUID)) continue;
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID, offlineFriend.getPlayer().getUsername());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Location)null);
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RRHICHRIRRRCORIIIOICHIOIROCCRO.OFFLINE);
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(offlineFriend.getBadgeId()));
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCIHCHOIRHICOHOIRCIHCRCICRRCOO(offlineFriend.getLogoColor().getColor());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICOHICROHIIIHCOIIROCCICOHOIHI(offlineFriend.getPlusColor().getColor());
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RROOORRICRROHHROORHRRIOOCRRCOH(offlineFriend.getRankName());
                if (offlineFriend.hasLastVisibleOnline()) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCCROCCCIOOCIORICICOICCCCIIIOI(offlineFriend.getLastVisibleOnline().getSeconds() * 1000L);
                } else {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCCROCCCIOOCIORICICOICCCCIIIOI(-1L);
                }
                if (offlineFriend.hasFriendsSince()) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(offlineFriend.getFriendsSince()));
                }
                friendSocials = offlineFriend.getSocials();
                if (offlineFriend.hasSocials()) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendSocials);
                }
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
            }
            for (Uuid uuid : loginResponse.getPinnedFriendsList()) {
                uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uuid);
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
                if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) continue;
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRHCIOORICHCIHORHRIICCOOHIRCCO(true);
            }
            this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(loginResponse.getAllowFriendRequests());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(loginResponse.getLastSeenVisibility());
            for (FriendRequest friendRequest : loginResponse.getOutboundFriendAddRequestsList()) {
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RRRICRCIHCIORRCRCCOCCORORICOIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequest));
            }
            for (FriendRequest friendRequest : loginResponse.getInboundFriendAddRequestsList()) {
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RRRICRCIHCIORRCRCCOCCORORICOIR().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequest));
            }
            if (loginResponse.hasUserCreatedAt()) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCORRCOIOOIICHCIOHIHICOIOHCOIC().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(loginResponse.getUserCreatedAt()));
            }
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CCRIHRICHCCCOHIIHOORHHHORHHIOR();
        });
        this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO();
        this.HOCCHROHHRROCHIROICIIIIHCIIIIH();
        this.IOCOROCCRRIHOHOOICROCHRCOCHRCI();
        this.OIHCCHRRCRCIIIIRHCOIIRIIIRIICR();
        this.OIRIIHHCICHRRCOHRIOHCIHHIHCRRO();
        this.ICORHHORCOICHOCCOICCIIOHHICIII();
        this.HHRIIRCHIROHCIIIIIHHHRIOCRRRCR();
        this.OICCHHCHRCIRHCIICHIIIHROCHRCOC();
        this.CIRHHIORIICROCHHRCHCORHHRCORIH();
    }

    private void HIHRCOIROCOROOCHIHRIRIOCIRIIOO() {
        this.CRHOIRHCRRHCIIRICOOCOOIHHOCOII.login(null, com.lunarclient.websocket.conversation.v1.LoginRequest.newBuilder().setUsingSatellite(true).build(), loginResponse -> {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Conversation", (Object)"Conversation login successful", new Object[0]);
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((LoginResponse)loginResponse);
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OCRHCOIHIROHOHOIIOCRCCRIOHORHH();
        });
    }

    private void IOCOROCCRRIHOHOOICROCHRCOCHRCI() {
        this.HOCHOOCHRHCIRORRCOOCCIRIICRICO.login(null, com.lunarclient.websocket.emote.v1.LoginRequest.getDefaultInstance(), loginResponse -> {
            ArrayList<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> arrayList = new ArrayList<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC>();
            loginResponse.getOwnedEmotesList().forEach(ownedEmote -> {
                ArrayList<Integer> arrayList = ownedEmote.getRecommendedJamsList().isEmpty() ? new ArrayList<Integer>() : ownedEmote.getRecommendedJamsList().stream().map(RecommendedJam::getJamId).toList();
                com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = ownedEmote.hasGiftInfo() ? new com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ownedEmote.getGiftInfo().getGiftedBy().getUuid()), ownedEmote.getGiftInfo().getGiftedBy().getUsername(), ownedEmote.getGiftInfo().getMessage(), ownedEmote.getGiftInfo().getIsAnonymous()) : null;
                com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = new com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ownedEmote.getEmoteId(), ownedEmote.getExpiresAt().getSeconds() * 1000L, OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ownedEmote.getGrantedAt()), arrayList, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
                com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 = (com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.IOCIHCIRCIOORCRRHHHRHIOCHRCHCO.get((Object)ownedEmote.getEmoteId());
                if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 != null) {
                    cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
                }
                if (!loginResponse.getHasAllEmotesFlag()) {
                    arrayList.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
                }
            });
            if (loginResponse.getHasAllEmotesFlag()) {
                OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.IOCIHCIRCIOORCRRHHHRHIOCHRCHCO.forEach((n, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) -> {
                    com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = new com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((int)n, -1L, null, (List<Integer>)new ArrayList<Integer>(), null);
                    cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
                    arrayList.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
                });
            }
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().CCCIIRCCRROOHRROOHRICOCRRIIHOO(arrayList);
            HashSet<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> hashSet = new HashSet<CRIHCRIRROOHHOHCCHOCIICHHIRRHR>();
            for (EquippedEmote equippedEmote : loginResponse.getEquippedEmotesList()) {
                CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(equippedEmote.getEmoteId(), equippedEmote.getSlotNumber(), equippedEmote.getAttachedJamId());
                hashSet.removeIf(cRIHCRIRROOHHOHCCHOCIICHHIRRHR2 -> cRIHCRIRROOHHOHCCHOCIICHHIRRHR2.getSlotId() == cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getSlotId());
                arrayList.stream().filter(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC.id() == equippedEmote.getEmoteId()).findFirst().ifPresent(cRIHCRIRROOHHOHCCHOCIICHHIRRHR::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                hashSet.add(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
            }
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().RHRIIIOICIOOICOHOIHHIIRORHORIR(hashSet);
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().RCRCIRCCHIIHOCCRRICHICCCRHRHIH(loginResponse.getLunarPlusFreeEmoteId());
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().CROICRIRIOIHIHOORRCIRCIRORORCH(this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().CCRRICCRROOHROOCCROIHCCHIIRICI().stream().anyMatch(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC.id() == loginResponse.getLunarPlusFreeEmoteId()));
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().HCCCICOOCCOOHROORRIRCHCRORRICR();
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().CRORIIOCHOHRICRHRHHOHRIRCHOCIH();
        });
    }

    private void OIHCCHRRCRCIIIIRHCOIIRIIIRIICR() {
        this.HCHCHOIICOIOROIOIRIORRCIOROCIH.login(null, com.lunarclient.websocket.cosmetic.v2.LoginRequest.getDefaultInstance(), loginResponse -> {
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHCHHIICHRCIROOCCIIIRIORORCCHO().CRRRHIIOROHIIOHRHHHRHOHIHCROHC((com.lunarclient.websocket.cosmetic.v2.LoginResponse)loginResponse);
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.HOCCCRICHOCIOIOHROCCRCCOHRIOHC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((com.lunarclient.websocket.cosmetic.v2.LoginResponse)loginResponse);
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHCHHIICHRCIROOCCIIIRIORORCCHO().HOOHRRICRHIOROOCOHRHOOOCIIRIOI();
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.ICOCOICROCCHCROCIIHHOICHIHCCRI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(loginResponse.getOutfitsList(), loginResponse.getOutfitTree());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(loginResponse.getCosmeticOwnershipVisibility());
            if (this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHRIIIRRHCIHROHICRHROCHRRORRRI() != null) {
                com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC;
                Object object;
                com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHRIIIRRHCIHROHICRHROCHRRORRRI().RROOORRICRROHHROORHRRIOOCRRCOH(loginResponse.getRankName());
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHRIIIRRHCIHROHICRHROCHRRORRRI().OIROHRRIROOOROOHRRHCICHOHRIIIR(loginResponse.getArtistTools());
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHRIIIRRHCIHROHICRHROCHRRORRRI().ORHOOCHHOHCOIHHIOHRICRIHCIOHHH(loginResponse.getTesterTools());
                if (!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC || loginResponse.getArtistTools()) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().RHRHCIRIICHOHRCOCCCIHRORCCCHHR();
                    ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC).CCCICCRHORIRCCORRRCIHCIOIICOII();
                    if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCORHCHCCORHIOICHIHCOOHHHOOHHH(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO)) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO, CRHICOOOCRHRIIHHOHHCRHICHIHROC.ORCORROIOORORROCROIIOHIOHCROHO());
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.HHHICHCORHRRIOCOHCCHICCRRCIRCO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOCRRRHCCCICRRHCOCRHRIRHHHCIIO());
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO, ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC).IICOHICRHIOIOICHIIOHHOCRCCICCH());
                        object = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.RCCICIHRCHHHCHRCOHHCRROCOHROOR);
                        if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO) {
                            oHICCRROROHOORIOHHOIHIHHIRCOHC = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO)object;
                            ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO)oHICCRROROHOORIOHHOIHIHHIRCOHC).unlock();
                        }
                    }
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HOCCCRICHOCIOIOHROCCRCCOHRIOHC().ROORORRCOCCHHROCCIRCIROICOOOII(false);
                }
                if (loginResponse.getTesterTools()) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().OHRIHHIRIIRCCHCCHOHRCICHOHHOIR();
                    if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCORHCHCCORHIOICHIHCOOHHHOOHHH(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO)) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO, CRHICOOOCRHRIIHHOHHCRHICHIHROC.ORCORROIOORORROCROIIOHIOHCROHO());
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.HHHICHCORHRRIOCOHCCHICCRRCIRCO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOCRRRHCCCICRRHCOCRHRIRHHHCIIO());
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO, ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OHICCRROROHOORIOHHOIHIHHIRCOHC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC).IICOHICRHIOIOICHIIOHHOCRCCICCH());
                        object = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.RCCICIHRCHHHCHRCOHHCRROCOHROOR);
                        if (object instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO) {
                            oHICCRROROHOORIOHHOIHIHHIRCOHC = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO)object;
                            ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO)oHICCRROROHOORIOHHOIHIHHIRCOHC).unlock();
                        }
                    }
                    if (!(object = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().RHHOOCHRCROOOCOOOCCRIRRICCOROR()).RCORHCHCCORHIOICHIHCOOHHHOOHHH(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO)) {
                        ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO, CRHICOOOCRHRIIHHOHHCRHICHIHROC.ORCORROIOORORROCROIIOHIOHCROHO());
                        ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.HHHICHCORHRRIOCOHCCHICCRRCIRCO, ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).IOCRRRHCCCICRRHCOCRHRIRHHHCIIO());
                        ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO, ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object).IICOHICRHIOIOICHIIOHHOCRCCICCH());
                        oHICCRROROHOORIOHHOIHIHHIRCOHC = object.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.RCCICIHRCHHHCHRCOHHCRROCOHROOR);
                        if (oHICCRROROHOORIOHHOIHIHHIRCOHC instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO) {
                            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC2 = oHICCRROROHOORIOHHOIHIHHIRCOHC;
                            ((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO)oHICCRROROHOORIOHHOIHIHHIRCOHC2).unlock();
                        }
                    }
                }
            }
            this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("cosmeticState", HRIIORRRCCIIHRRIOHOHHIHROCIOHI.READY.getId());
        });
    }

    private void HOCCHROHHRROCHIROICIIIIHCIIIIH() {
        this.IOICHCHHRCOCICOICIOHRRIOOCCHOC.login(null, com.lunarclient.websocket.store.v1.LoginRequest.getDefaultInstance(), loginResponse -> {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(loginResponse.getIncomingGiftPrivacy());
            this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(loginResponse.getCoins());
        });
    }

    private void OIRIIHHCICHRRCOHRIOHCIHHIHCRRO() {
        this.IRHROOHICCROCOCHCIRHOOHICHOOIC.login(null, LoginRequest.getDefaultInstance(), loginResponse -> this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.HHRIRHRIRROICHRICOCIICOCOCHOIO().CCCCROOICIHRIRRCOOHHRROHOHOOIH(loginResponse.getLinkedSocialsList()));
    }

    private void ICORHHORCOICHOCCOICCIIOHHICIII() {
        this.HHHRCHRHRCRORICOOHHOHRCCHHOOII.login(null, com.lunarclient.websocket.badge.v1.LoginRequest.getDefaultInstance(), loginResponse -> {
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.CCOIOICOHIRHIOOCRRCHHIHROCCIHR();
            List<com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = loginResponse.getHasAllBadgesFlag() ? cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().values().stream().map(com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC).toList() : loginResponse.getOwnedBadgesList().stream().map(com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC).filter(Optional::isPresent).map(Optional::get).toList();
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCROIIRROOIHHCRIHOIOCRHRCHRORH(list);
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OORCIRIHOOHOOIIOIICCOCICOORIIC(loginResponse.getEquippedBadgeId());
        });
    }

    private void HHRIIRCHIROHCIIIIIHHHRIOCRRRCR() {
        this.IOIICICICOOIRHRHOOIIIHOORIOIIO.login(null, com.lunarclient.websocket.jam.v1.LoginRequest.getDefaultInstance(), loginResponse -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OOCIRRIHOICHIIIRHIOOIIHHICHCIC().RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(loginResponse.getOwnedJamsList()));
    }

    private void OICCHHCHRCIRHCIICHIIIHROCHRCOC() {
        this.HROIOIIOIOHRHHRCCCRHORIHHOHIOR.login(null, com.lunarclient.websocket.spray.v1.LoginRequest.getDefaultInstance(), loginResponse -> {
            Object2LongOpenHashMap object2LongOpenHashMap = new Object2LongOpenHashMap();
            COCICIOHOOIIHHHIRCHORHIIHOHRIR cOCICIOHOOIIHHHIRCHORHIIHOHRIR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHIROIHCIOICIRCRHORCRIRRIRIHCI();
            if (!loginResponse.getHasAllSpraysFlag()) {
                loginResponse.getOwnedSpraysList().forEach(arg_0 -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cOCICIOHOOIIHHHIRCHORHIIHOHRIR, (Object2LongMap)object2LongOpenHashMap, arg_0));
            } else {
                for (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : cOCICIOHOOIIHHHIRCHORHIIHOHRIR.CHHRHCIHROHIORCIOCOIIRRHRCHOCR().values()) {
                    object2LongOpenHashMap.put((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC, -1L);
                }
            }
            cOCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Object2LongMap<com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC>)object2LongOpenHashMap);
            cOCICIOHOOIIHHHIRCHORHIIHOHRIR.COIRICIRIIORIRCORHOHICHOHHHRHO(new LinkedHashSet<EquippedSpray>(loginResponse.getEquippedSpraysList()));
            cOCICIOHOOIIHHHIRCHORHIIHOHRIR.HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH(loginResponse.getLunarPlusFreeSprayIdsList());
            cOCICIOHOOIIHHHIRCHORHIIHOHRIR.IOCCCCHCCRCROCHROIRCHCHHHRIOHC(loginResponse.getMaxActiveSprays());
        });
    }

    public void CIRHHIORIICROCHHRCHCORHHRCORIH() {
        this.OIHORORRRHOHHORCIHHHIORRICIRRI.login(null, com.lunarclient.websocket.promotion.v1.LoginRequest.getDefaultInstance(), loginResponse -> {
            if (loginResponse.getMedalPromotionState() == LoginResponse.MedalPromotionState.MEDAL_PROMOTION_STATE_AVAILABLE) {
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RIRHORRCCRCIHOOHOHOCICRHOOOORH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PromotionType.PROMOTION_TYPE_MEDAL);
            } else {
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RIRHORRCCRCIHOOHOHOCICRHOOOORH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(PromotionType.PROMOTION_TYPE_MEDAL);
            }
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RIRHORRCCRCIHOOHOHOCICRHOOOORH().CHHHHCHIOOOCICOIIRCORCIHCRCOII(loginResponse.getPendingRewardsList());
        });
    }

    @Override
    public void onClose(int n, String string, boolean bl) {
        this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI.CROOOHHHOOHCIROIICHIHHORRICIOC();
        String string2 = CIRIHHRCHOORCCOHCROOHIOCCOICOO == null ? null : (String)CIRIHHRCHOORCCOHCROOHIOCCOICOO.RIHOHOHRRRRCRRCRRHOHORROHCIRRI().orElse(null);
        CIRIHHRCHOORCCOHCROOHIOCCOICOO = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.ICHIRRICIHRCRCOOHRICOHHRRCOHHC);
        this.ICHIRRICIHRCRCOOHRICOHHRRCOHHC = null;
        if (CIRIHHRCHOORCCOHCROOHIOCCOICOO.RIHOHOHRRRRCRRCRRHOHORROHCIRRI().isEmpty() && string2 != null) {
            CIRIHHRCHOORCCOHCROOHIOCCOICOO.COICOHIIRHIHIRRICCROCCIHCHRCOI(string2);
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Assets", (Object)"Connection closed (%d, \"%s\")", n, string);
        com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Breadcrumb.debug((String)"Disconnected from the AssetServer"));
        this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(false);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LastSeenVisibility.LAST_SEEN_VISIBILITY_UNSPECIFIED);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IncomingGiftPrivacy.INCOMING_GIFT_PRIVACY_UNSPECIFIED);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CosmeticOwnershipVisibility.COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED);
        this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(0L);
        ICOOCIOIHRICHIRRCHCCIOHOHRRORR = Location.newBuilder().setInMenus(InMenus.newBuilder().build()).build();
        this.RHOIRIRCRRIOROCRIRIRICHRHOOHHI();
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RHCHOCIIIRCOCCHRIRRRCIOROHRICC().ORCHHIRRCCOCRRIOHOOCIOIOOCCOII();
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().ORCHHIRRCCOCRRIOHOOCIOIOOCCOII();
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.HHRIRHRIRROICHRICOCIICOCOCHOIO().ORCHHIRRCCOCRRIOHOOCIOIOOCCOII();
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHCHHIICHRCIROOCCIIIRIORORCCHO().ORCHHIRRCCOCRRIOHOOCIOIOOCCOII();
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().ORCHHIRRCCOCRRIOHOOCIOIOOCCOII();
    }

    @Override
    public void onMessage(ByteBuffer byteBuffer) {
        ClientboundWebSocketMessage clientboundWebSocketMessage;
        try {
            clientboundWebSocketMessage = ClientboundWebSocketMessage.parseFrom(byteBuffer);
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)"Failed to parse clientbound WebSocket message", new Object[0]);
            invalidProtocolBufferException.printStackTrace();
            return;
        }
        if (clientboundWebSocketMessage.getContentsCase() == ClientboundWebSocketMessage.ContentsCase.RPC_RESPONSE) {
            this.CCRIIRCIHCOIHOCCOIIOIHOOHCHHOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clientboundWebSocketMessage.getRpcResponse());
        } else if (clientboundWebSocketMessage.getContentsCase() == ClientboundWebSocketMessage.ContentsCase.PUSH_NOTIFICATION) {
            Any any = clientboundWebSocketMessage.getPushNotification();
            if (any.is(WebSocketRichClosePush.class)) {
                try {
                    this.ICHIRRICIHRCRCOOHRICOHHRRCOHHC = any.unpack(WebSocketRichClosePush.class);
                }
                catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                    // empty catch block
                }
                return;
            }
            for (Map.Entry<Class<? extends Message>, Consumer<? extends Message>> entry : this.HOICCIROIIIIIOIHIIRIIHROOCOHCI.entrySet()) {
                Message message;
                if (!any.is(entry.getKey())) continue;
                try {
                    message = any.unpack(entry.getKey());
                }
                catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)("Failed to parse wrapped message for " + any.getTypeUrl()), new Object[0]);
                    return;
                }
                HCCROCCCIOOCIORICICOICCCCIIIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(message, entry.getValue());
                return;
            }
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Assets", (Object)("Failed to find handler for push notification " + any.getTypeUrl()), new Object[0]);
        } else {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)"Unknown response type to consume", new Object[0]);
        }
    }

    @Override
    public void onError(Exception exception) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)("WS-Error:" + exception.getMessage()), new Object[0]);
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ASSET_SERVER)) {
            exception.printStackTrace();
        }
    }

    @Override
    public void onMessage(String string) {
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InboundLocation inboundLocation, BroadcastLocationChangeRequest.Trigger trigger, @Nullable Runnable runnable) {
        OIORRIIHIHHOHCRRHIOORCRCHHHIOH = inboundLocation;
        this.ORIOIIHOOICRHOHRIRIRRIIHCROIOH.broadcastLocationChange(null, BroadcastLocationChangeRequest.newBuilder().setNewLocation(inboundLocation).setTrigger(trigger).build(), broadcastLocationChangeResponse -> {
            ICOOCIOIHRICHIRRCHCCIOHOHRRORR = broadcastLocationChangeResponse.getNewLocation();
            this.RHOIRIRCRRIOROCRIRIRICHRHOOHHI();
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHOIRCRIRRHHRROIRRCORRHIOHCCIH().updateLocation(null, UpdateLocationRequest.newBuilder().setLocation(broadcastLocationChangeResponse.getNewLocation()).setInboundLocation(inboundLocation).build(), updateLocationResponse -> {}));
            if (runnable != null) {
                runnable.run();
            }
        });
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ServerRichStatus serverRichStatus) {
        if (!OIORRIIHIHHOHCRRHIOORCRCHHHIOH.hasServer()) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Assets", (Object)("Rich server status received while not on a server. (" + String.valueOf(OIORRIIHIHHOHCRRHIOORCRCHHHIOH.getLocationCase()) + ")"), new Object[0]);
            return;
        }
        InboundServer inboundServer = OIORRIIHIHHOHCRRHIOORCRCHHHIOH.getServer();
        if (inboundServer.getRichStatus().equals(serverRichStatus)) {
            return;
        }
        InboundServer inboundServer2 = inboundServer.toBuilder().setRichStatus(serverRichStatus).build();
        InboundLocation inboundLocation = InboundLocation.newBuilder().setServer(inboundServer2).build();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(inboundLocation, BroadcastLocationChangeRequest.Trigger.TRIGGER_SERVER_RICH_STATUS, null);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, RecordPinnedServerInteractionRequest.InteractionType interactionType) {
        this.OHCCHCRCOIHOOCICCIIIOCOCIIROII.recordPinnedServerInteraction(null, RecordPinnedServerInteractionRequest.newBuilder().setServerIp(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$serverIP()).setInteractionType(interactionType).build(), recordPinnedServerInteractionResponse -> {});
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OpenTebexJsCheckoutPush openTebexJsCheckoutPush) {
        ICIRHCORRIORIIHIHICIIIHIOROHRC.ORHCIRRHIIIOHOCOOIOIRORIOCCICR(openTebexJsCheckoutPush.getBasketIdent(), openTebexJsCheckoutPush.getLocale());
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OpenPayNowCheckoutPush openPayNowCheckoutPush) {
        ICIRHCORRIORIIHIHICIIIHIOROHRC.ORCIHICCCCOIORCICCOCOCOICHICCR(openPayNowCheckoutPush.getCheckoutToken());
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationMessagePush conversationMessagePush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationMessagePush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationPreSendActionPush conversationPreSendActionPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationPreSendActionPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationOwnerUpdatePush conversationOwnerUpdatePush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationOwnerUpdatePush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationAddParticipantsPush conversationAddParticipantsPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationAddParticipantsPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationRemoveParticipantPush conversationRemoveParticipantPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationRemoveParticipantPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateNamePush conversationUpdateNamePush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationUpdateNamePush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateIconPush conversationUpdateIconPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationUpdateIconPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationAddPinnedMessagePush conversationAddPinnedMessagePush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationAddPinnedMessagePush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationRemovePinnedMessagePush conversationRemovePinnedMessagePush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationRemovePinnedMessagePush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateInvitePolicyPush conversationUpdateInvitePolicyPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationUpdateInvitePolicyPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateNamePolicyPush conversationUpdateNamePolicyPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationUpdateNamePolicyPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateIconPolicyPush conversationUpdateIconPolicyPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationUpdateIconPolicyPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationUpdateMessagePinningPolicyPush conversationUpdateMessagePinningPolicyPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationUpdateMessagePinningPolicyPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationAddedPush conversationAddedPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationAddedPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationRemovedPush conversationRemovedPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationRemovedPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationRemoveMessagePush conversationRemoveMessagePush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationRemoveMessagePush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ConversationMessageHistoryDeletedPush conversationMessageHistoryDeletedPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(conversationMessageHistoryDeletedPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshConversationsPush refreshConversationsPush) {
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().OCRHCOIHIROHOHOIIOCRCCRIOHORHH();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequestAcceptedPush friendRequestAcceptedPush) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequestAcceptedPush.getNewFriend().getUuid());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RRRICRCIHCIORRCRCCOCCORORICOIR().HCCROCCCIOOCIORICICOICCCCIIIOI(uUID);
        com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID, friendRequestAcceptedPush.getNewFriend().getUsername());
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        }
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(uUID, String.valueOf((Object)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.BOLD) + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getName() + String.valueOf((Object)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RESET) + " has accepted your friend request!");
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JoinHostedWorldPush joinHostedWorldPush) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getIntegratedServer();
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(joinHostedWorldPush.getJoinerUuid());
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getPublishedPort() == -1) {
            return;
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHHHORRRRROIIIOHOOHHROHROCOCO().COHCCOOIRRHHIHOCHIHCHRCCIHROOR().add(joinHostedWorldPush.getRelaySessionId());
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHHHORRRRROIIIOHOOHHROHROCOCO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, joinHostedWorldPush.getSimpleVoiceChatEndpoint());
        new com.moonsworth.lunar.client.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(joinHostedWorldPush.getRelaySessionId(), joinHostedWorldPush.getRelay().getAddress(), joinHostedWorldPush.getRelay().getPort(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getPublishedPort());
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HostedWorldStatusPush hostedWorldStatusPush) {
        com.moonsworth.lunar.client.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHHHORRRRROIIIOHOOHHROHROCOCO();
        if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIHHROIIRCICHIOHRRHHRRIRICRR()) {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(hostedWorldStatusPush);
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CCRIHRICHCCCOHIIHOORHHHORHHIOR();
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HostedWorldAvailablePush hostedWorldAvailablePush) {
        com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hostedWorldAvailablePush.getWorldHost().getUuid()));
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null && !oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHHRRHORHRRHCRIROROHRCIOHRHRHR()) {
            return;
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().HROOIOHCIOORCRHHCIOROIIHIRCHCI(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI("hostedWorldAvailable", hostedWorldAvailablePush.getWorldHost().getUsername()));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HostedWorldWhitelistedPush hostedWorldWhitelistedPush) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hostedWorldWhitelistedPush.getWorldHost().getUuid());
        com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHORIIIOCHRCRIROCRHCHCRHIRRIIO(true);
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(uUID, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI("hostedWorldWhitelisted", hostedWorldWhitelistedPush.getWorldHost().getUsername())));
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequestDeniedPush friendRequestDeniedPush) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequestDeniedPush.getDenierUuid());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RRRICRCIHCIORRCRCCOCCORORICOIR().HCCROCCCIOOCIORICICOICCCCIIIOI(uUID);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequestCanceledPush friendRequestCanceledPush) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequestCanceledPush.getSenderUuid());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RRRICRCIHCIORRCRCCOCCORORICOIR().HCCROCCCIOOCIORICICOICCCCIIIOI(uUID);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendStatusPush friendStatusPush) {
        if (friendStatusPush.getFriendCase() == FriendStatusPush.FriendCase.ONLINE_FRIEND) {
            OnlineFriend onlineFriend = friendStatusPush.getOnlineFriend();
            UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(onlineFriend.getPlayer().getUuid());
            com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID, onlineFriend.getPlayer().getUsername());
            } else {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setName(onlineFriend.getPlayer().getUsername());
            }
            RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = RRHICHRIRRRCORIIIOICHIOIROCCRO.fromProtobuf(onlineFriend.getStatus());
            if (this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().RRICIHHOIOCCICROOOCOICIRIOHOCI().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && onlineFriend.getJustCameOnline()) {
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR(), com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GREEN.toString() + String.valueOf((Object)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.BOLD) + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getName() + String.valueOf((Object)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.WHITE) + " is now online");
            }
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(onlineFriend.getBadgeId()));
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RROOORRICRROHHROORHRRIOOCRRCOH(onlineFriend.getRankName());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCIHCHOIRHICOHOIRCIHCRCICRRCOO(onlineFriend.getLogoColor().getColor());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICOHICROHIIIHCOIIROCCICOHOIHI(onlineFriend.getPlusColor().getColor());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(rRHICHRIRRRCORIIIOICHIOIROCCRO);
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCCROCCCIOOCIORICICOICCCCIIIOI(System.currentTimeMillis());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(onlineFriend.getLocation());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(onlineFriend.getHostedWorldJoinability());
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getHostedWorldJoinability() != Joinability.JOINABILITY_ALLOWED) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHORIIIOCHRCRIROCRHCHCRHIRRIIO(false);
            }
            com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.get((String)onlineFriend.getMinecraftVersion().getEnum()).ifPresent(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO::CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
            if (onlineFriend.hasFriendsSince()) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(onlineFriend.getFriendsSince()));
            }
            FriendSocials friendSocials = onlineFriend.getSocials();
            if (onlineFriend.hasSocials()) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendSocials);
            }
            if (!this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().IIOCHICCOCIOOHOOIRIROHRHHIOIHH(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR())) {
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR(), (Message)((Object)FriendRadioInfoPush.class));
            }
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CCRIHRICHCCCOHIIHOORHHHORHHIOR();
        } else if (friendStatusPush.getFriendCase() == FriendStatusPush.FriendCase.OFFLINE_FRIEND) {
            OfflineFriend offlineFriend = friendStatusPush.getOfflineFriend();
            UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(offlineFriend.getPlayer().getUuid());
            com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID, offlineFriend.getPlayer().getUsername());
            } else {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setName(offlineFriend.getPlayer().getUsername());
            }
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(offlineFriend.getBadgeId()));
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RROOORRICRROHHROORHRRIOOCRRCOH(offlineFriend.getRankName());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCIHCHOIRHICOHOIRCIHCRCICRRCOO(offlineFriend.getLogoColor().getColor());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICOHICROHIIIHCOIIROCCICOHOIHI(offlineFriend.getPlusColor().getColor());
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Location)null);
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RRHICHRIRRRCORIIIOICHIOIROCCRO.OFFLINE);
            if (offlineFriend.hasLastVisibleOnline()) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCCROCCCIOOCIORICICOICCCCIIIOI(offlineFriend.getLastVisibleOnline().getSeconds() * 1000L);
            } else {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCCROCCCIOOCIORICICOICCCCIIIOI(-1L);
            }
            if (offlineFriend.hasFriendsSince()) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(offlineFriend.getFriendsSince()));
            }
            FriendSocials friendSocials = offlineFriend.getSocials();
            if (offlineFriend.hasSocials()) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendSocials);
            }
            if (!this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().IIOCHICCOCIOOHOOIRIROHRHHIOIHH(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR())) {
                this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR(), (Message)((Object)FriendRadioInfoPush.class));
            }
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CCRIHRICHCCCOHIIHOORHHHORHHIOR();
        } else {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)("Unknown friend case " + String.valueOf(friendStatusPush.getFriendCase())), new Object[0]);
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRadioInfoPush friendRadioInfoPush) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRadioInfoPush.getFriendUuid());
        com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, friendRadioInfoPush);
            return;
        }
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRadioInfoPush.getRadioInfo());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CCRIHRICHCCCOHIIHOORHHHORHHIOR();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DisplayChatMessagePush displayChatMessagePush) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII();
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getGuiIngame() != null && iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getGuiIngame().bridge$getChatGUI() != null) {
            CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getGuiIngame().bridge$getChatGUI();
            cCIHRCIHIIRIRCCRORROORHRRRICCC.bridge$addMessage(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().HIROOCOHCROOIIICROIHHCHCORORIO(displayChatMessagePush.getChatMessage()));
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DisplayNotificationPush displayNotificationPush) {
        String string = displayNotificationPush.getNotificationTitle();
        String string2 = displayNotificationPush.getNotificationMessage();
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Assets", (Object)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes("[" + string + "] " + string2), new Object[0]);
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, string2);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRequestReceivedPush friendRequestReceivedPush) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequestReceivedPush.getSender().getUuid());
        String string = friendRequestReceivedPush.getSender().getUsername();
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = new OOOIOHCCCRHHIIRHHIORRIOIRORICO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRequestReceivedPush.getSender().getUuid()), friendRequestReceivedPush.getSender().getUsername(), Instant.now(), friendRequestReceivedPush.getSenderLogoColor().getColor(), friendRequestReceivedPush.getSenderPlusColor().getColor(), friendRequestReceivedPush.getSenderBadgeId() > 0 ? (com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(friendRequestReceivedPush.getSenderBadgeId()) : null, friendRequestReceivedPush.getSenderRankName());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RRRICRCIHCIORRCRCCOCCORORICOIR().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(uUID, String.valueOf((Object)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.BOLD) + string + String.valueOf((Object)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RESET) + " wants to be your friend");
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FriendRemovedYouPush friendRemovedYouPush) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(friendRemovedYouPush.getFriendUuid());
        com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
            this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.RCIOICOHHROROCCIOHCIOHCRRRIOIR().HCCROCCCIOOCIORICICOICCCCIIIOI(uUID);
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PlayerCosmeticsPushV2 playerCosmeticsPushV2) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC() && !this.IOHHORRIORIHRHHRIIOOOHHOIOHRCR) {
            return;
        }
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(playerCosmeticsPushV2.getPlayerUuid());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.HOCCCRICHOCIOIOHROCCRCCOHRIOHC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, playerCosmeticsPushV2, playerCosmeticsPushV2.getBadgeId());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.ICOCOICROCCHCROCIIHHOICHIHCCRI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(playerCosmeticsPushV2);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IIHROCICHCIIROOCOIRHIIIORRIHII().IOHORHROICOIIHOCIHCRCCIOHHIHRH(uUID);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Message)playerCosmeticsPushV2);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, (Message)((Object)PlayerRadioPush.class));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PlayerRadioPush playerRadioPush) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC() && !this.IOHHORRIORIHRHHRIIOOOHHOIOHRCR) {
            return;
        }
        UUID uUID2 = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(playerRadioPush.getPlayerUuid());
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.HOCCCRICHOCIOIOHROCCRCCOHRIOHC().HCIOOIORICOCROCORRCHIHCHCOHOOO().compute(uUID2, (uUID, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) -> {
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((UUID)uUID, (Message)playerRadioPush);
                return null;
            }
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCIOHIHOOCIHHCHRHICCIOICCORRH(playerRadioPush.getRadioPlaying());
        });
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UseEmotePush useEmotePush) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC() && !this.IOHHORRIORIHRHHRIIOOOHHOIOHRCR) {
            return;
        }
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(useEmotePush.getPlayerUuid());
        if (!OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().CRCIHIOORCRORIRRHCHICRIROOHHHR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getPlayer();
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 != null && uUID.equals(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.bridge$getUniqueID())) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("popups", "emotesDisabled", new Object[0]));
            }
            return;
        }
        com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().CROCIHRCHRHIIHHOIIIRRHOHIOORIC(useEmotePush.getEmoteId());
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO();
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
            iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getPlayerByUniqueId(uUID).ifPresent(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> {
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().COCIOCRRHIIRIROIHICIROOIIHCHIR((com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)cRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
                    com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HROOHHOHCIHOIRCICHRHRIRIIIRIHH().get(useEmotePush.getEmoteJamId());
                    this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)cRRRHIIOROHIIOHRHHHRHOHIHCROHC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, useEmotePush.getEmoteMetadata(), useEmotePush.getEmoteSoundtrackUrl(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 != null ? cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.getId() : 0);
                }
            });
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Message)useEmotePush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(StopEmotePush stopEmotePush) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC() && !this.IOHHORRIORIHRHHRIIOOOHHOIOHRCR) {
            return;
        }
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stopEmotePush.getPlayerUuid());
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO();
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
            iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getPlayerByUniqueId(uUID).ifPresent(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OCHCOOICCCCCIOCHCHIOROROCOIOCC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)cRRRHIIOROHIIOHRHHHRHOHIHCROHC, null, 0, null, 0));
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Message)stopEmotePush);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Message message) {
        Any any;
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.isRecording()) {
            any = Any.pack(message);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.OHHIHHCORIICCIOCCOOIHCCCCRORCI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(any);
        } else {
            any = null;
        }
        com.moonsworth.lunar.client.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRORIOICHORHHHCRCIIRRHCCCOIR(com.moonsworth.lunar.client.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class).ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            if (com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CHOCIRHRCOHCCIROHRCCORIRIHOCHC().isEnabled()) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(any == null ? Any.pack(message) : any);
            }
        });
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UseSprayPush useSprayPush) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC() && !this.IOHHORRIORIHRHHRIIOOOHHOIOHRCR) {
            return;
        }
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(useSprayPush.getPlayerUuid());
        if (!OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().RCCRCCCHOOHROCCRIRCHIRIIHIOHHO().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getPlayer();
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 != null && uUID.equals(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.bridge$getUniqueID())) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("popups", "spraysDisabled", new Object[0]));
            }
            return;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO();
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
            iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getPlayerByUniqueId(uUID).ifPresent(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> {
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().HCOOHOOCIIIHOICIOCHCOCCOIIIIIH((com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO)cRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
                    com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
                    Vector3f vector3f = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(useSprayPush.getPos());
                    COCICIOHOOIIHHHIRCHORHIIHOHRIR cOCICIOHOOIIHHHIRCHORHIIHOHRIR = this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHIROIHCIOICIRCRHORCRIRRIRIHCI();
                    com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = cOCICIOHOOIIHHHIRCHORHIIHOHRIR.HHROOHHRIHOHOROCRRHRCCIIHRROIR(useSprayPush.getSprayId());
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 != null && (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = cOCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2, vector3f, OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(useSprayPush.getFacing()), useSprayPush.getRotation())) != null) {
                        double d = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$blockInteractionRange() * 1.6;
                        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO(vector3f.x, vector3f.y, vector3f.z) <= d) {
                            cOCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, useSprayPush.getMaxActiveSprays(), false);
                        }
                    }
                }
            });
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Message)useSprayPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RemoveSprayPush removeSprayPush) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC() && !this.IOHHORRIORIHRHHRIIOOOHHOIOHRCR) {
            return;
        }
        this.OHRCIIICHCCCHCHIIOOIOCIOOOIICI.OHIROIHCIOICIRCRHORCRIRRIRIHCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(removeSprayPush.getPlayerUuid()), OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(removeSprayPush.getPos()));
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Message)removeSprayPush);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshMetadataPush refreshMetadataPush) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHIRIOCCCIHRRHHCIOIIIOCHHHHRIH().OCOIRIOIHHHOOIRICRIOCRORIIOROI(null);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshEmotesPush refreshEmotesPush) {
        this.IOCOROCCRRIHOHOOICROCHRCOCHRCI();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshCosmeticsPush refreshCosmeticsPush) {
        this.OIHCCHRRCRCIIIIRHCOIIRIIIRIICR();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshSocialsPush refreshSocialsPush) {
        this.OIRIIHHCICHRRCOHRIOHCIHHIHCRRO();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshBadgesPush refreshBadgesPush) {
        this.ICORHHORCOICHOCCOICCIIOHHICIII();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RefreshJamsPush refreshJamsPush) {
        this.HHRIIRCHIROHCIIIIIHHHRIOCRRRCR();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DungeonUpdatePush dungeonUpdatePush) {
        com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHIICHROIRHHCIRCIIOCOOHICCRIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class).flatMap(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::CIIIOHIICOCOIHOOOOHRRHHICHCHRI).ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOHOOROOIHRCHORICRIIRHOHHRHHRR().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(dungeonUpdatePush));
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(NewMarkerPush newMarkerPush) {
        UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(newMarkerPush.getSenderUuid());
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().OHOCCIHIHRHHOIRRCIICOHIIIOHROO().OIHIRHHIHROICHHHHRROHHHRIICRCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, newMarkerPush.getMarker());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        this.RHHHROIRRHRRCHOCOORCROHIHOOIRR = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("state", hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getId());
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED) {
            this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("cosmeticState", hRIIORRRCCIIHRRIOHOHHIHROCIOHI.getId());
        }
    }

    public void ORRHOCCIOCCOHRHRRCRHRCROROCIOI(boolean bl) {
        this.IOIORROIIOOIOHHICIHIRRRRRHHOOO = bl;
        this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("allowFriendRequests", bl);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LastSeenVisibility lastSeenVisibility) {
        this.HHIICCORRCRRRRRCCHCCHHIIOHCHRC = lastSeenVisibility;
        this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("lastSeenVisibility", lastSeenVisibility.name());
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IncomingGiftPrivacy incomingGiftPrivacy) {
        this.ORHCIOCRHHIHIHHROICRIHOOOHHRCI = incomingGiftPrivacy;
        this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("incomingGiftPrivacy", incomingGiftPrivacy.name());
    }

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(long l) {
        this.HHCHIOOIRHHIIICROHHHROHORIIICC = l;
        this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("coins", l);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CosmeticOwnershipVisibility cosmeticOwnershipVisibility) {
        this.RORIOCCIRCOOCORHIOOIORIOCHOOHH = cosmeticOwnershipVisibility;
        this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("cosmeticOwnershipVisibility", cosmeticOwnershipVisibility.name());
    }

    public static void bootstrap() {
        com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, (T oICHIRCRICRRCCOCCIRIIOCOOHOHCR) -> {
            if (com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC() == null || com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ROOCHCRHIOIOHRHHHCHCRICRICORHH()) {
                return;
            }
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().isEmpty() || OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().get().ORRCCRORCHRCHICCIIHRHHIHIOIIRR() == HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED) {
                if (CIRIHHRCHOORCCOHCROOHIOCCOICOO == null) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Assets Reconnect", (Object)"There was no closedConnection for a disconnected player.", new Object[0]);
                    CIRIHHRCHOORCCOHCROOHIOCCOICOO = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(null);
                }
                if (CIRIHHRCHOORCCOHCROOHIOCCOICOO.IOCCHCCHHIIORHIOCRIOORRHOOOIHR()) {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIRIHHRCHOORCCOHCROOHIOCCOICOO);
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Assets Reconnect", (Object)"Reconnecting to the assets server...", new Object[0]);
                }
            }
        });
        com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class, (T hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROCHHROOCHOIIOHIRRRCHRHROOROR().broadcastServerKick(null, BroadcastServerKickRequest.newBuilder().setKickReason(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getReason()).build(), broadcastServerKickResponse -> {})));
        com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, (T cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InboundLocation.newBuilder().setInMenus(InboundInMenus.getDefaultInstance()).build(), BroadcastLocationChangeRequest.Trigger.TRIGGER_DISCONNECT_EVENT, null)));
        com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class, (T oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CROCIRIRIROHRRROHCOIIIHIHIHHCO());
    }

    public static void CROCIRIRIROHRRROHCOIIIHIHIHHCO() {
        InboundLocation inboundLocation;
        com.moonsworth.lunar.client.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHHHORRRRROIIIOHOOHHROHROCOCO();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIHHROIIRCICHIOHRRHHRRIRICRR()) {
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().orElse(null);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            return;
        }
        @Nullable Runnable runnable = null;
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHCCRRCRICRORIOOOCICIRRCORHIOH() != null) {
            inboundLocation = InboundLocation.newBuilder().setHostedWorld(InboundHostedWorld.newBuilder().setWorldHost(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHCCRRCRICRORIOOOCICIRRCORHIOH())).build()).build();
        } else if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC()) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().ORIIHCRRCCHORRIHCIRIRHRCIOHCOH();
            inboundLocation = InboundLocation.newBuilder().setRewindWorld(InboundRewindWorld.newBuilder().setType(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOCCCOOICHRORIOROOCIROHOOIOCOH() != null && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOCCCOOICHRORIOROOCIROHOOIOCOH().OORCCIORCCORHORCORHIIHOHICIHOI() ? InboundRewindWorld.RewindWorldType.REWIND_WORLD_TYPE_PREVIEW : InboundRewindWorld.RewindWorldType.REWIND_WORLD_TYPE_PROJECT).build()).build();
        } else if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CHOCIRHRCOHCCIROHRCCORIRIHOCHC().HRHHOCROHHIOHRRHIHRICRIOORICRO()) {
            inboundLocation = InboundLocation.newBuilder().setReplayWorld(InboundReplayWorld.getDefaultInstance()).build();
        } else if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentServerData() == null) {
            inboundLocation = InboundLocation.newBuilder().setSinglePlayer(InboundSinglePlayer.getDefaultInstance()).build();
        } else if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$isConnectedToRealms()) {
            inboundLocation = InboundLocation.newBuilder().setMinecraftRealms(InboundMinecraftRealms.getDefaultInstance()).build();
        } else {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentServerData();
            inboundLocation = InboundLocation.newBuilder().setServer(InboundServer.newBuilder().setServerIp(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.bridge$serverIP()).build()).build();
            runnable = () -> {
                if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.bridge$wasPinnedClicked()) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2, RecordPinnedServerInteractionRequest.InteractionType.INTERACTION_TYPE_PLAY);
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.bridge$setPinnedClicked(false);
                }
            };
            if (OIORRIIHIHHOHCRRHIOORCRCHHHIOH.hasServer() && OIORRIIHIHHOHCRRHIOORCRCHHHIOH.getServer().getServerIp().equals(inboundLocation.getServer().getServerIp())) {
                return;
            }
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(inboundLocation, BroadcastLocationChangeRequest.Trigger.TRIGGER_JOIN_EVENT, runnable);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SessionIdentifyPush sessionIdentifyPush) {
        CIRHHCCORHHRRHCIRORRHROHOIIOOI = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(sessionIdentifyPush.getSessionId());
    }

    private void RHOIRIRCRRIOROCRIRIRICHRHOOHHI() {
        JsonObject jsonObject = CROHOCIHCIORCIRRCHOHHRORIOHRHH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHRIIIRRHCIHROHICRHROCHRRORRRI().OHOCHHIRIOHRROOHICCRIROIIROCRR(), ICOOCIOIHRICHIRRCHCCIOHOHRRORR, OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHRIIIRRHCIHROHICRHROCHRRORRRI().CRROCRCIHORRHOOIHHCCHCHHOHORRI(), OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHRIIIRRHCIHROHICRHROCHRRORRRI().RIHRHOIICOCOIORCHRRCRCHIRIHOOI());
        this.IOOHCOCOORHROIIHIOROOCICOHROOO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("statusDetails", jsonObject);
    }

    @Generated
    public static UUID ICHRHICICOHRHICORHIIOCCIOHRRRI() {
        return CIRHHCCORHHRRHCIRORRHROHOIIOOI;
    }

    @Generated
    public static void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(UUID uUID) {
        CIRHHCCORHHRRHCIRORRHROHOIIOOI = uUID;
    }

    @Generated
    public static InboundLocation HIRIHHCHCIHRHRRCHHCHIROIIHCCIC() {
        return OIORRIIHIHHOHCRRHIOORCRCHHHIOH;
    }

    @Generated
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InboundLocation inboundLocation) {
        OIORRIIHIHHOHCRRHIOORCRCHHHIOH = inboundLocation;
    }

    @Generated
    public static Location IORRCIHOOHOORIORIHCHCOIIHROHOR() {
        return ICOOCIOIHRICHIRRCHCCIOHOHRRORR;
    }

    @Generated
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Location location) {
        ICOOCIOIHRICHIRRCHCCIOHOHRRORR = location;
    }

    @Generated
    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        CIRIHHRCHOORCCOHCROOHIOCCOICOO = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
    }

    @Generated
    public ApolloService.Interface CRHCCHCHRIOCCCIIICRICIRHRCROOO() {
        return this.OCHORORRIIIHCHOHOOIIHHRRRCCHRI;
    }

    @Generated
    public ConversationService.Interface HORROHRRRRRORHRORROCCOORCORCRH() {
        return this.CRHOIRHCRRHCIIRICOOCOOIHHOCOII;
    }

    @Generated
    public CosmeticService.Interface HIRIIIOHIOIRROHCRCCIROCHHORCHH() {
        return this.HCHCHOIICOIOROIOIRIORRCIOROCIH;
    }

    @Generated
    public RadioService.Interface RIIOROOCRHOICHIRCOHRCOCHCOOICI() {
        return this.OROICRHHOCHIICIHOIORIRICHIOIOH;
    }

    @Generated
    public StoreService.Interface RICRICRHCRCCOHROHIHCHHIOIOIOHC() {
        return this.IOICHCHHRCOCICOICIOHRRIOOCCHOC;
    }

    @Generated
    public EmoteService.Interface ORHOHORHOIHIOOIROHHHHHCRCIHROO() {
        return this.HOCHOOCHRHCIRORRCOOCCIRIICRICO;
    }

    @Generated
    public SprayService.Interface HHHOOIRIRIOROCCRRIHIHIOHRORROH() {
        return this.HROIOIIOIOHRHHRCCCRHORIHHOHIOR;
    }

    @Generated
    public BadgeService.Interface HHOHHIOOIICIHIIICOHHOHROHOOOHR() {
        return this.HHHRCHRHRCRORICOOHHOHRCCHHOOII;
    }

    @Generated
    public FriendService.Interface HROCHHROOCHOIIOHIRRRCHRHROOROR() {
        return this.ORIOIIHOOICRHOHRIRIRRIIHCROIOH;
    }

    @Generated
    public HeartbeatService.Interface ORHCOHOOOHRRCHRCRCROHHHIRCIIRO() {
        return this.CCCHIHHCOHOROHIHOCROOCCOCROOIO;
    }

    @Generated
    public NotificationService.Interface HROIROCCCHIHRRHIIOROCHRROCRICO() {
        return this.RCOHIROHORIIHHOHHRIHRCIOROOIOC;
    }

    @Generated
    public SubscriptionService.Interface RCRCOCRICCOHRROOORICRHRIICIROH() {
        return this.HRRRHIICIIICOCCHCOHIHOIRROCCHO;
    }

    @Generated
    public LegacyApiService.Interface HCIHOROOICOCOHOOCCIHIHIIRHICCO() {
        return this.HOORROHHCOOCCCCHRCOROOOCRICOHC;
    }

    @Generated
    public PerformanceService.Interface RIOIRCHORRRCOIRCIRORCRIICCICHC() {
        return this.HHIHCOHCIROICCOIICHROIIOIRORCI;
    }

    @Generated
    public HostedWorldService.Interface IHRIIOHCOCCCHCHCCRHIHRRRICIOOR() {
        return this.CHCCHCCHCRIOCCOOCOOIHHRRCIIRCR;
    }

    @Generated
    public AnalyticsService.Interface ICCOIRCRRCCORIIRHHCRHOCHHOOICC() {
        return this.OHCCHCRCOIHOOCICCIIIOCOCIIROII;
    }

    @Generated
    public LiveExperienceService.Interface CIIOIICOIRHRRIOOCRHRCCICCHRIRI() {
        return this.CRIIHHOCCCHHCCCCORRHIOOOCRHIRI;
    }

    @Generated
    public ScreenshotService.Interface IIHCHHHCORRRIIHOHCOOOCRHIOROHC() {
        return this.CRIRHRRCIIORRIHCHOCOROOIRHCIIO;
    }

    @Generated
    public ServerService.Interface OIHOHCICHROCOOCRRCHCRCROIORIRO() {
        return this.COIIOCRHIOHHHRCIRIRCHHRRIOCROR;
    }

    @Generated
    public SocialsService.Interface OCRHOHHHCIRRIIICCIHHOHHHOIIOIR() {
        return this.IRHROOHICCROCOCHCIRHOOHICHOOIC;
    }

    @Generated
    public JamService.Interface ORICCIRHHHRHCICORHRCIRRRCIHRCI() {
        return this.IOIICICICOOIRHRHOOIIIHOORIOIIO;
    }

    @Generated
    public SkyblockService.Interface IHHCRROHCROIOHRCHOCORHORIORRHH() {
        return this.RRIHHRROIIHCHOCHHOHCRRIOHCORHO;
    }

    @Generated
    public PromotionService.Interface IRHIIOCRCIHOOIRRROIRHCCROCIOOI() {
        return this.OIHORORRRHOHHORCIHHHIORRICIRRI;
    }

    @Generated
    public MarkerService.Interface ROCICCOCHICHCHIOHRHOORRCHRIOHO() {
        return this.ORHHICHHORHCCIRRHOCCCIIOHCRHOC;
    }

    @Generated
    public void CORCRIRHROCICICHRHCIRCIHRHCIIO(boolean bl) {
        this.IOHHORRIORIHRHHRIIOOOHHOIOHRCR = bl;
    }

    @Generated
    public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return this.IOOHCOCOORHROIIHIOROOCICOHROOO;
    }

    @Generated
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI ORRCCRORCHRCHICCIIHRHHIHIOIIRR() {
        return this.RHHHROIRRHRRCHOCOORCROHIHOOIRR;
    }

    @Generated
    public boolean OCIHRCOOOCCIIHHOIICIHHRHCOHIOC() {
        return this.IOIORROIIOOIOHHICIHIRRRRRHHOOO;
    }

    @Generated
    public LastSeenVisibility getLastSeenVisibility() {
        return this.HHIICCORRCRRRRRCCHCCHHIIOHCHRC;
    }

    @Generated
    public IncomingGiftPrivacy getIncomingGiftPrivacy() {
        return this.ORHCIOCRHHIHIHHROICRIHOOOHHRCI;
    }

    @Generated
    public CosmeticOwnershipVisibility getCosmeticOwnershipVisibility() {
        return this.RORIOCCIRCOOCORHIOOIORIOCHOOHH;
    }

    @Generated
    public long ICCIRCCROHOHCOCIHHRIOCHIHHRRCC() {
        return this.HHCHIOOIRHHIIICROHHHROHORIIICC;
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OOHHIIRCRCIRRICHICOIRHICIHRHHC() {
        return this.HCOORORCRRIICRRCIRHRIIICORHROC;
    }

    private static /* synthetic */ void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COCICIOHOOIIHHHIRCHORHIIHOHRIR cOCICIOHOOIIHHHIRCHORHIIHOHRIR, Object2LongMap object2LongMap, OwnedSpray ownedSpray) {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = cOCICIOHOOIIHHHIRCHORHIIHOHRIR.HHROOHHRIHOHOROCRRHRCCIIHRROIR(ownedSpray.getSprayId());
        object2LongMap.put((Object)cRRRHIIOROHIIOHRHHHRHOHIHCROHC, ownedSpray.getExpiresAt().getSeconds() * 20L);
    }

    static {
        OIORRIIHIHHOHCRRHIOORCRCHHHIOH = InboundLocation.newBuilder().setInMenus(InboundInMenus.newBuilder().build()).build();
        ICOOCIOIHRICHIRRCHCCIOHOHRRORR = Location.newBuilder().setInMenus(InMenus.newBuilder().build()).build();
    }
}

