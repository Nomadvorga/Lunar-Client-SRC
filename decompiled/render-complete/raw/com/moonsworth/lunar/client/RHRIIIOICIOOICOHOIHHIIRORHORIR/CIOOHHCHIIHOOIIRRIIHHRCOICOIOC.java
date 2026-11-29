/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.google.protobuf.Any;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.lunarclient.apollo.player.v1.EmbeddedCheckoutSupport;
import com.lunarclient.gameipc.auth.v1.AuthService;
import com.lunarclient.gameipc.browser.v1.BrowserService;
import com.lunarclient.gameipc.handshake.v1.Handshake;
import com.lunarclient.gameipc.launch.v1.ExitGamePush;
import com.lunarclient.gameipc.launch.v1.LaunchService;
import com.lunarclient.gameipc.launch.v1.PlayServerPush;
import com.lunarclient.gameipc.location.v1.FocusGamePush;
import com.lunarclient.gameipc.location.v1.LocationService;
import com.lunarclient.gameipc.location.v1.UpdateFocusRequest;
import com.lunarclient.gameipc.paynow.v1.CheckPayNowCapabilitiesRequest;
import com.lunarclient.gameipc.paynow.v1.CheckPayNowCapabilitiesResponse;
import com.lunarclient.gameipc.paynow.v1.PayNowService;
import com.lunarclient.gameipc.promotion.v1.CheckPendingPromotionRequest;
import com.lunarclient.gameipc.promotion.v1.PendingPromotionUpdatePush;
import com.lunarclient.gameipc.promotion.v1.PromotionService;
import com.lunarclient.gameipc.protocol.v1.GameboundIPCMessage;
import com.lunarclient.gameipc.styngr.v1.StyngrRadioService;
import com.lunarclient.gameipc.tebex.v1.CheckTebexCapabilitiesRequest;
import com.lunarclient.gameipc.tebex.v1.CheckTebexCapabilitiesResponse;
import com.lunarclient.gameipc.tebex.v1.TebexJsCheckoutClosed;
import com.lunarclient.gameipc.tebex.v1.TebexService;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.HCCROCCCIOOCIORICICOICCCCIIIOI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RCRRCRHHHROHIICRIORCORRRHOIHOO;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import lombok.Generated;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.handshake.ServerHandshake;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends WebSocketClient {
    private static ICOIIRIRRICCHHCCHRIHCHIROCOOHO CIRIHHRCHOORCCOHCROOHIOCCOICOO;
    private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCOCIHOCHHIRHRHRIHRORHICHOICIO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this);
    private final Map<Class<? extends Message>, Consumer<? extends Message>> ROCIOIRRIRIHHRRROIROCIOIROIIOH = new ConcurrentHashMap<Class<? extends Message>, Consumer<? extends Message>>();
    private final AuthService.Interface CCROIIIHHCORORIIOHHHIRORCROIOC = AuthService.newStub(this.RCOCIHOCHHIRHRHRIHRORHICHOICIO);
    private final LaunchService.Interface CROORHIIRRICOCRROHOHORRHIIICIC = LaunchService.newStub(this.RCOCIHOCHHIRHRHRIHRORHICHOICIO);
    private final LocationService.Interface HHIHROCCHCHRHCCOCHCCIHOHHIOIOO = LocationService.newStub(this.RCOCIHOCHHIRHRHRIHRORHICHOICIO);
    private final TebexService.Interface OHCHCORROCCROHIIOHHIIOOROOHHII = TebexService.newStub(this.RCOCIHOCHHIRHRHRIHRORHICHOICIO);
    private final PayNowService.Interface HRRRRRCRCOOHCOCCCHRICRIOIOHRRC = PayNowService.newStub(this.RCOCIHOCHHIRHRHRIHRORHICHOICIO);
    private final BrowserService.Interface OROIIHICORIICHCICORHHHOCOIIHOC = BrowserService.newStub(this.RCOCIHOCHHIRHRHRIHRORHICHOICIO);
    private final PromotionService.Interface OHCICRIRHOIIRIHIROOIIICCORIICC = PromotionService.newStub(this.RCOCIHOCHHIRHRHRIHRORHICHOICIO);
    private final StyngrRadioService.Interface RIRIHICIHIHHIRHCIRCICORIRRCRHI = StyngrRadioService.newStub(this.RCOCIHOCHHIRHRHRIHRORHICHOICIO);
    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI RHHHROIRRHRRCHOCOORCROHIHOOIRR = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED;
    private EmbeddedCheckoutSupport HHOIHHOOICORHOHCIHOIRCOCRCOHIH = EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_UNSPECIFIED;
    private boolean HHRCRCROORHOORHICHCCRCHCIIOCII = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$isWindowFocused();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nonnull Handshake handshake) {
        super(URI.create("ws://127.0.0.1:" + CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRHCOROCRHOOOCOCRIHHOCHRCOHIHI), new Draft_6455(), Map.of("lc-handshake", Base64.getEncoder().encodeToString(handshake.toByteArray())), 3000);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TebexJsCheckoutClosed.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.HHHRHOIHHOIRICHROHOICOIIHHHHCR();
    }

    public <T extends Message> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<T> clazz, Consumer<T> consumer) {
        this.ROCIOIRRIRIHHRRROIROCIOIROIIOH.put(clazz, consumer);
    }

    @Override
    public void onOpen(ServerHandshake serverHandshake) {
        CIRIHHRCHOORCCOHCROOHIOCCOICOO = null;
        this.RHHHROIRRHRRCHOCOORCROHIHOOIRR = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.READY;
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("IPC", (Object)"Connection established", new Object[0]);
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCORRCOIOOIICHCIOHIHICOIOHCOIC().ICIHCORCHCOHHOOOIHIIHHRIHHRCRO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHOIIRCOCCHIHOOOHOCOIRRHOIICRI(false);
        }
        this.RHOIRCRIRRHHRROIRRCORRHIOHCCIH().updateFocus(null, UpdateFocusRequest.newBuilder().setFocused(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$isWindowFocused()).build(), updateFocusResponse -> {});
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PlayServerPush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ExitGamePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FocusGamePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PendingPromotionUpdatePush.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.RIIROHHCRRRIOCCOORROCOORIHOCIH();
    }

    private void RIIROHHCRRRIOCCOORROCOORIHOCIH() {
        this.IHRCRRCCOHIOOORRCHCIRIRCIRORRC().checkTebexCapabilities(null, CheckTebexCapabilitiesRequest.getDefaultInstance(), checkTebexCapabilitiesResponse -> {
            this.HHOIHHOOICORHOHCIHOIRCOCRCOHIH = switch (checkTebexCapabilitiesResponse.getEmbeddedCheckout()) {
                case CheckTebexCapabilitiesResponse.EmbeddedCheckout.EMBEDDED_CHECKOUT_OVERWOLF_OVERLAY -> EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_OVERLAY;
                case CheckTebexCapabilitiesResponse.EmbeddedCheckout.EMBEDDED_CHECKOUT_ELECTRON_WINDOW -> EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_WINDOW;
                default -> EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_UNSPECIFIED;
            };
        });
        this.HCOIOHOHROHRCORCHRRHRIRIRRRCCH().checkPayNowCapabilities(null, CheckPayNowCapabilitiesRequest.getDefaultInstance(), checkPayNowCapabilitiesResponse -> {
            this.HHOIHHOOICORHOHCIHOIRCOCRCOHIH = switch (checkPayNowCapabilitiesResponse.getEmbeddedCheckout()) {
                case CheckPayNowCapabilitiesResponse.EmbeddedCheckout.EMBEDDED_CHECKOUT_OVERWOLF_OVERLAY -> EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_OVERLAY;
                case CheckPayNowCapabilitiesResponse.EmbeddedCheckout.EMBEDDED_CHECKOUT_ELECTRON_WINDOW -> EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_WINDOW;
                default -> EmbeddedCheckoutSupport.EMBEDDED_CHECKOUT_SUPPORT_UNSPECIFIED;
            };
        });
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FocusGamePush focusGamePush) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("IPC", (Object)"Received focus game push, focusing window", new Object[0]);
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$focusWindow();
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PendingPromotionUpdatePush pendingPromotionUpdatePush) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("IPC", (Object)"Received pending promotion push", new Object[0]);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RIRHORRCCRCIHOOHOHOCICRHOOOORH().IICCRHRCRICCROHHHHHIOHIHICHCRH(pendingPromotionUpdatePush.getPendingPromotionsList());
    }

    public void HHHRHOIHHOIRICHROHOICOIIHHHHCR() {
        this.OHCICRRRRHRCOCRHIHOHROCROIICRH().checkPendingPromotion(null, CheckPendingPromotionRequest.getDefaultInstance(), checkPendingPromotionResponse -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RIRHORRCCRCIHOOHOHOCICRHOOOORH().IICCRHRCRICCROHHHHHIOHIHICHCRH(checkPendingPromotionResponse.getPendingPromotionsList()));
        com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIRHHIORIICROCHHRCHCORHHRCORIH();
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ExitGamePush exitGamePush) {
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("IPC", (Object)"Received exit game push, shutting down", new Object[0]);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$shutdownMinecraftApplet();
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PlayServerPush playServerPush) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession() == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("IPC", (Object)"Received play server push but no session is available... ignoring", new Object[0]);
            return;
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("IPC", (Object)"Received play server push, connecting to %s", playServerPush.getAutoJoinServerIp());
        RCRRCRHHHROHIICRIORCORRRHOIHOO.CCIOCCRHCCCOIORCOCICCCRRRRCIRR();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(null);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$connect(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(playServerPush.getAutoJoinServerIp(), playServerPush.getAutoJoinServerIp(), false), null);
    }

    @Override
    public void onMessage(String string) {
    }

    @Override
    public void onMessage(ByteBuffer byteBuffer) {
        GameboundIPCMessage gameboundIPCMessage;
        try {
            gameboundIPCMessage = GameboundIPCMessage.parseFrom(byteBuffer);
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("IPC", (Object)"Failed to parse clientbound WebSocket message", new Object[0]);
            invalidProtocolBufferException.printStackTrace();
            return;
        }
        if (gameboundIPCMessage.getContentsCase() == GameboundIPCMessage.ContentsCase.RPC_RESPONSE) {
            this.RCOCIHOCHHIRHRHRIHRORHICHOICIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(gameboundIPCMessage.getRpcResponse());
        } else if (gameboundIPCMessage.getContentsCase() == GameboundIPCMessage.ContentsCase.PUSH_NOTIFICATION) {
            Any any = gameboundIPCMessage.getPushNotification();
            for (Map.Entry<Class<? extends Message>, Consumer<? extends Message>> entry : this.ROCIOIRRIRIHHRRROIROCIOIROIIOH.entrySet()) {
                Message message;
                if (!any.is(entry.getKey())) continue;
                try {
                    message = any.unpack(entry.getKey());
                }
                catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("IPC", (Object)("Failed to parse wrapped message for " + any.getTypeUrl()), new Object[0]);
                    return;
                }
                HCCROCCCIOOCIORICICOICCCCIIIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(message, entry.getValue());
                return;
            }
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("IPC", (Object)("Failed to find handler for push notification " + any.getTypeUrl()), new Object[0]);
        } else {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("IPC", (Object)"Unknown response type to consume", new Object[0]);
        }
    }

    @Override
    public void onClose(int n, String string, boolean bl) {
        this.RCOCIHOCHHIRHRHRIHRORHICHOICIO.CROOOHHHOOHCIROIICHIHHORRICIOC();
        if (this.RHHHROIRRHRRCHOCOORCROHIHOOIRR == null) {
            CIRIHHRCHOORCCOHCROOHIOCCOICOO = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(null, 5000L);
        }
        if (this.RHHHROIRRHRRCHOCOORCROHIHOOIRR == HRIIORRRCCIIHRRIOHOHHIHROCIOHI.READY) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("IPC", (Object)"Connection closed (%d, \"%s\")", n, string);
        }
        this.RHHHROIRRHRRCHOCOORCROHIHOOIRR = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED;
    }

    @Override
    public void onError(Exception exception) {
        if (!exception.getMessage().startsWith("Connection refused:") && (com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC || OCCCRIOCCCOCOHHROCOICRIIHCICIC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IPC))) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("IPC", (Object)("WS-Error: " + exception.getMessage()), new Object[0]);
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IPC)) {
            exception.printStackTrace();
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TebexJsCheckoutClosed tebexJsCheckoutClosed) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(null);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Tebex", (Object)"Embedded checkout closed.", new Object[0]);
    }

    public static void bootstrap() {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, oICHIRCRICRRCCOCCIRIIOCOOHOHCR -> {
            if (com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC() == null) {
                return;
            }
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().isEmpty() || OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().get().ORRCCRORCHRCHICCIIHRHHIHIOIIRR() == HRIIORRRCCIIHRRIOHOHHIHROCIOHI.DISCONNECTED) {
                if (CIRIHHRCHOORCCOHCROOHIOCCOICOO == null) {
                    CIRIHHRCHOORCCOHCROOHIOCCOICOO = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(null, 5000L);
                }
                if (CIRIHHRCHOORCCOHCROOHIOCCOICOO.IOCCHCCHHIIORHIOCRIOORRHOOOIHR()) {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HIICIIRIOCOIIRCCIORRIIOICCCRRH();
                }
            }
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$isWindowFocused() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$isWindowFocused());
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHOIRCRIRRHHRROIRRCORRHIOHCCIH().updateFocus(null, UpdateFocusRequest.newBuilder().setFocused(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$isWindowFocused()).build(), updateFocusResponse -> {});
                }
            });
        });
    }

    @Generated
    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        CIRIHHRCHOORCCOHCROOHIOCCOICOO = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
    }

    @Generated
    public AuthService.Interface IORRCCOHROHHHOHRHIOCROCCIRCCRH() {
        return this.CCROIIIHHCORORIIOHHHIRORCROIOC;
    }

    @Generated
    public LaunchService.Interface HOIROHCCRIOCRHICRIRICCRIIOCHRI() {
        return this.CROORHIIRRICOCRROHOHORRHIIICIC;
    }

    @Generated
    public LocationService.Interface RHOIRCRIRRHHRROIRRCORRHIOHCCIH() {
        return this.HHIHROCCHCHRHCCOCHCCIHOHHIOIOO;
    }

    @Generated
    public TebexService.Interface IHRCRRCCOHIOOORRCHCIRIRCIRORRC() {
        return this.OHCHCORROCCROHIIOHHIIOOROOHHII;
    }

    @Generated
    public PayNowService.Interface HCOIOHOHROHRCORCHRRHRIRIRRRCCH() {
        return this.HRRRRRCRCOOHCOCCCHRICRIOIOHRRC;
    }

    @Generated
    public BrowserService.Interface CCCOCRROIICRROORHHIRHIHCHOIORH() {
        return this.OROIIHICORIICHCICORHHHOCOIIHOC;
    }

    @Generated
    public PromotionService.Interface OHCICRRRRHRCOCRHIHOHROCROIICRH() {
        return this.OHCICRIRHOIIRIHIROOIIICCORIICC;
    }

    @Generated
    public StyngrRadioService.Interface RRROIHHCICOROHCCRORIRRCIHHRORI() {
        return this.RIRIHICIHIHHIRHCIRCICORIRRCRHI;
    }

    @Generated
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI ORRCCRORCHRCHICCIIHRHHIHIOIIRR() {
        return this.RHHHROIRRHRRCHOCOORCROHIHOOIRR;
    }

    @Generated
    public EmbeddedCheckoutSupport CCCCOHHHCHHIHCOHCHIIHCHIIRCRRC() {
        return this.HHOIHHOOICORHOHCIHOIRCOCRCOHIH;
    }

    @Generated
    public boolean OIIHHRRIHCRRICCOOIOORIIROOCIRI() {
        return this.HHRCRCROORHOORHICHCCRCHCIIOCII;
    }

    @Generated
    public void COCIOHCCRRICOHHIOOIRCRHRIIRIRC(boolean bl) {
        this.HHRCRCROORHOORHICHCCRCHCIIOCII = bl;
    }
}

