/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.google.protobuf.Message;
import com.google.protobuf.util.JsonFormat;
import com.lunarclient.gameipc.browser.v1.OpenUrlRequest;
import com.lunarclient.gameipc.promotion.v1.PlayPromotionRequest;
import com.lunarclient.gameipc.promotion.v1.PromotionType;
import com.lunarclient.websocket.promotion.v1.ClaimPendingRewardRequest;
import com.lunarclient.websocket.promotion.v1.ClaimPendingRewardResponse;
import com.lunarclient.websocket.promotion.v1.PendingRewardType;
import com.lunarclient.websocket.promotion.v1.PromotionReward;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.webosr.javascript.CallbackJS;
import org.jetbrains.annotations.NotNull;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static long HRCICRRHHIRCICRRHIRHOHROHCOICC = 0L;

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR() {
        super();
    }

    @Override
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RIRHORRCCRCIHOOHOHOCICRHOOOORH().OIHORHCRHIIHROHCIHIIIICCRIOORI();
    }

    @CallbackJS(value="playPromotion")
    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(PromotionType promotionType) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCROHIOCIHCHIOROCOIROOORIRRCRI().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RIRHORRCCRCIHOOHOHOCICRHOOOORH().IROOOHHROICCHORCICOCRCORHIRROH().contains(promotionType)) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHCICRRRRHRCOCRHIHOHROCROIICRH().playPromotion(null, PlayPromotionRequest.newBuilder().setType(promotionType).build(), playPromotionResponse -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().COIHICCCHICIOOOOICOOIIRRHIRRIR("Open the launcher to view the promotion"));
            }
        });
    }

    @CallbackJS(value="refresh")
    public static void refresh() {
        if (System.currentTimeMillis() - HRCICRRHHIRCICRRHIRHOHROHCOICC < 5000L) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Wait a second before refreshing again..");
            return;
        }
        HRCICRRHHIRCICRRHIRHOHROHCOICC = System.currentTimeMillis();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO().CIRHHIORIICROCHHRCHCORHHRCORIH();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.INFO, "Refreshing...", "Checking for quest completion");
    }

    @CallbackJS(value="openMedalPromotion")
    public static void HCOHCHHORRCCHRHIHHROORCCHHCCII() {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO().ROHCORRRIIOCIICIORCIHCCCOCCCIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO.CIHIRHCOCHHCORRRHHHIRHROIOHHCH, OpenUrlRequest.Initiator.INITIATOR_HOME_CTA);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.INFO, "Opened Medal.tv", "Complete the Medal quest in your browser!");
    }

    @CallbackJS(value="claimReward")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PendingRewardType pendingRewardType, String string) {
        try {
            PromotionReward.Builder builder = PromotionReward.newBuilder();
            JsonFormat.parser().merge(string, (Message.Builder)builder);
            PromotionReward promotionReward = builder.build();
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO().IRHIIOCRCIHOOIRRROIRHCCROCIOOI().claimPendingReward(null, ClaimPendingRewardRequest.newBuilder().setReward(promotionReward).setType(pendingRewardType).build(), claimPendingRewardResponse -> {
                ClaimPendingRewardResponse.Result result = claimPendingRewardResponse.getResult();
                if (result == ClaimPendingRewardResponse.Result.RESULT_SUCCESS) {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.INFO, "Success!", "Successfully claimed reward");
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RIRHORRCCRCIHOOHOHOCICRHOOOORH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(pendingRewardType);
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO().CIRHHIORIICROCHHRCHCORHHRCORIH();
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HOCCCRICHOCIOIOHROCCRCCOHRIOHC().RHRHHOCICOORIIRROIHCCHCIIHHIIC();
                    if (pendingRewardType == PendingRewardType.PENDING_REWARD_TYPE_MEDAL) {
                        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORHRRCORORRHIRIHHHICIOORIHOOIR(promotionReward.getCosmetic().getCosmeticId());
                    }
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO().CRIRHCOOICCCIICCCHHIOORIOHHOOR().HORIHHOORIIHCIIOHCRRHHICORHOCR(), "promotion:claimSuccess", COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(promotionReward));
                } else if (result == ClaimPendingRewardResponse.Result.RESULT_PLAYER_ALREADY_OWNED) {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to claim reward", "You already own this reward");
                } else if (result == ClaimPendingRewardResponse.Result.RESULT_PLAYER_ALREADY_CLAIMED) {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to claim reward", "You have already claimed this reward");
                } else {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to claim reward", "Unknown error");
                }
            });
        }
        catch (Exception exception) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to claim reward", "Unknown error");
        }
    }

    @NotNull
    private static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PromotionReward promotionReward) {
        JsonObject jsonObject = new JsonObject();
        if (promotionReward.hasCosmetic()) {
            jsonObject.addProperty("cosmeticId", promotionReward.getCosmetic().getCosmeticId());
        }
        if (promotionReward.hasBadge()) {
            jsonObject.addProperty("badgeId", promotionReward.getBadge().getBadgeId());
        }
        if (promotionReward.hasEmote()) {
            jsonObject.addProperty("emoteId", promotionReward.getEmote().getEmoteId());
        }
        if (promotionReward.hasSpray()) {
            jsonObject.addProperty("sprayId", promotionReward.getSpray().getSprayId());
        }
        return jsonObject;
    }

    static {
    }
}

