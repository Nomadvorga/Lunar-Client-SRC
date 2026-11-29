/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.lunarclient.common.v1.Location;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.websocket.cosmetic.v2.CosmeticOwnershipVisibility;
import com.lunarclient.websocket.cosmetic.v2.SetCosmeticOwnershipVisibilityRequest;
import com.lunarclient.websocket.friend.v1.AcceptFriendRequestRequest;
import com.lunarclient.websocket.friend.v1.AcceptFriendRequestResponse;
import com.lunarclient.websocket.friend.v1.AddFriendPinRequest;
import com.lunarclient.websocket.friend.v1.BroadcastStatusChangeRequest;
import com.lunarclient.websocket.friend.v1.CancelFriendRequestRequest;
import com.lunarclient.websocket.friend.v1.DenyFriendRequestRequest;
import com.lunarclient.websocket.friend.v1.LastSeenVisibility;
import com.lunarclient.websocket.friend.v1.OfflineFriend;
import com.lunarclient.websocket.friend.v1.RemoveFriendPinRequest;
import com.lunarclient.websocket.friend.v1.SendFriendRequestRequest;
import com.lunarclient.websocket.friend.v1.SendFriendRequestResponse;
import com.lunarclient.websocket.friend.v1.SetLastSeenVisibilityRequest;
import com.lunarclient.websocket.friend.v1.ToggleFriendRequestsRequest;
import com.lunarclient.websocket.hostedworld.v1.JoinHostedWorldRequest;
import com.lunarclient.websocket.store.v1.IncomingGiftPrivacy;
import com.lunarclient.websocket.store.v1.SetIncomingGiftPrivacyRequest;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import com.moonsworth.lunar.client.util.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR;
import com.moonsworth.webosr.javascript.CallbackJS;
import java.time.Instant;
import java.util.UUID;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static private long HRRRCCCCHOCRIRHRCHIICIOCRIHHOR = 0L;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @CallbackJS(value="addFriend")
    public static void RHHROCHIHOCOICHCCCHCOIRIIHCICH(String string) {
        if (string.matches("([a-zA-Z0-9_]+)") && string.length() <= 16) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROCHHROOCHOIIOHIRRRCHRHROOROR().sendFriendRequest(null, SendFriendRequestRequest.newBuilder().setTargetUsername(string).build(), sendFriendRequestResponse -> {
                if (sendFriendRequestResponse.getStatus() != SendFriendRequestResponse.Status.STATUS_OK) {
                    String string = switch (sendFriendRequestResponse.getStatus()) {
                        default -> throw new IncompatibleClassChangeError();
                        case SendFriendRequestResponse.Status.STATUS_TARGET_INVALID_USERNAME -> "Invalid username.";
                        case SendFriendRequestResponse.Status.STATUS_TARGET_NOT_FOUND -> "Could not find this user.";
                        case SendFriendRequestResponse.Status.STATUS_TARGET_FRIEND_REQUESTS_DISABLED -> "That user has disabled friend requests.";
                        case SendFriendRequestResponse.Status.STATUS_TARGET_IS_SENDER -> "You can't friend yourself";
                        case SendFriendRequestResponse.Status.STATUS_ALREADY_FRIENDS -> "Already friends with that user.";
                        case SendFriendRequestResponse.Status.STATUS_ALREADY_HAVE_INBOUND_REQUEST -> "You have a pending friend request from that person.";
                        case SendFriendRequestResponse.Status.STATUS_ALREADY_HAVE_OUTBOUND_REQUEST -> "You've already sent a friend request to this person.";
                        case SendFriendRequestResponse.Status.STATUS_UNSPECIFIED, SendFriendRequestResponse.Status.UNRECOGNIZED, SendFriendRequestResponse.Status.STATUS_OK -> "Unknown error.";
                    };
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, string);
                    return;
                }
                UuidAndUsername uuidAndUsername = sendFriendRequestResponse.getTarget();
                OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = new OOOIOHCCCRHHIIRHHIORRIOIRORICO(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(sendFriendRequestResponse.getTarget().getUuid()), sendFriendRequestResponse.getTarget().getUsername(), Instant.now(), sendFriendRequestResponse.getTargetLogoColor().getColor(), sendFriendRequestResponse.getTargetPlusColor().getColor(), sendFriendRequestResponse.getTargetBadgeId() > 0 ? (com.moonsworth.lunar.client.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCOIOICOHIRHIOOCRRCHHIHROCCIHR().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(sendFriendRequestResponse.getTargetBadgeId()) : null, sendFriendRequestResponse.getTargetRankName());
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RRRICRCIHCIORRCRCCOCCORORICOIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.SUCCESS, "Friend request sent to " + uuidAndUsername.getUsername());
            }));
        } else {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.components", "incorrectUsername", new Object[0]));
        }
    }

    @CallbackJS(value="removeFriend")
    public static void IRROORRHICOICROOCHCCIHCRHOORCH(String string) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RCIOICOHHROROCCIOHCIOHCRRRIOIR().HCCROCCCIOOCIORICICOICCCCIIIOI(UUID.fromString(string));
    }

    @CallbackJS(value="setFriendRequests")
    public static void CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Boolean bl) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROCHHROOCHOIIOHIRRRCHRHROOROR().toggleFriendRequests(null, ToggleFriendRequestsRequest.newBuilder().setAllowFriendRequests(bl).build(), toggleFriendRequestsResponse -> {});
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(bl);
        });
    }

    @CallbackJS(value="acceptFriendRequest")
    public static void CORIIRICICRRRCCOICRCHROOCORCRH(String string) {
        UUID uUID = UUID.fromString(string);
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HROCHHROOCHOIIOHIRRRCHRHROOROR().acceptFriendRequest(null, AcceptFriendRequestRequest.newBuilder().setSenderUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID)).build(), acceptFriendRequestResponse -> {
            if (acceptFriendRequestResponse.getStatus() != AcceptFriendRequestResponse.Status.STATUS_OK) {
                String string = switch (acceptFriendRequestResponse.getStatus()) {
                    default -> throw new IncompatibleClassChangeError();
                    case AcceptFriendRequestResponse.Status.STATUS_YOUR_FRIEND_LIST_FULL -> "Your friends list is full.";
                    case AcceptFriendRequestResponse.Status.STATUS_TARGET_FRIEND_LIST_FULL -> "This user's friends list is full.";
                    case AcceptFriendRequestResponse.Status.STATUS_ALREADY_FRIENDS -> "Already friends with this player!";
                    case AcceptFriendRequestResponse.Status.STATUS_FRIEND_REQUEST_NOT_FOUND -> "Cannot find associated friend request.";
                    case AcceptFriendRequestResponse.Status.STATUS_UNSPECIFIED, AcceptFriendRequestResponse.Status.UNRECOGNIZED, AcceptFriendRequestResponse.Status.STATUS_OK -> "Unknown error.";
                };
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, string);
                return;
            }
            OfflineFriend offlineFriend = acceptFriendRequestResponse.getOfflineFriend();
            UUID uUID = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(offlineFriend.getPlayer().getUuid());
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(uUID);
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setName(offlineFriend.getPlayer().getUsername());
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
            if (offlineFriend.hasSocials()) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(offlineFriend.getSocials());
            }
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCIOICOHHROROCCIOHCIOHCRRRIOIR().CCRIHRICHCCCOHIIHOORHHHORHHIOR();
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.SUCCESS, offlineFriend.getPlayer().getUsername() + " has been added as a friend!");
        }));
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRRICRCIHCIORRCRCCOCCORORICOIR().HCCROCCCIOOCIORICICOICCCCIIIOI(uUID);
    }

    @CallbackJS(value="denyFriendRequest")
    public static void RHRHCOOOIOROCOOCIOOIRRHOOICORC(String string) {
        UUID uUID = UUID.fromString(string);
        boolean bl = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RRRICRCIHCIORRCRCCOCCORORICOIR().CHROIIOOOOICOOOROICIRHHOOORHHR(uUID);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            if (bl) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROCHHROOCHOIIOHIRRRCHRHROOROR().cancelFriendRequest(null, CancelFriendRequestRequest.newBuilder().setTargetUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID)).build(), cancelFriendRequestResponse -> {});
            } else {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROCHHROOCHOIIOHIRRRCHRHROOROR().denyFriendRequest(null, DenyFriendRequestRequest.newBuilder().setSenderUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID)).build(), denyFriendRequestResponse -> {});
            }
        });
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RRRICRCIHCIORRCRCCOCCORORICOIR().HCCROCCCIOOCIORICICOICCCCIIIOI(uUID);
    }

    @CallbackJS(value="setVisibilityStatus")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        if (rRHICHRIRRRCORIIIOICHIOIROCCRO == null || rRHICHRIRRRCORIIIOICHIOIROCCRO == RRHICHRIRRRCORIIIOICHIOIROCCRO.OFFLINE) {
            throw new RuntimeException("Invalid arguments provided: " + String.valueOf((Object)rRHICHRIRRRCORIIIOICHIOIROCCRO) + " is not a valid status");
        }
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHRIIIRRHCIHROHICRHROCHRRORRRI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(rRHICHRIRRRCORIIIOICHIOIROCCRO);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROCHHROOCHOIIOHIRRRCHRHROOROR().broadcastStatusChange(null, BroadcastStatusChangeRequest.newBuilder().setNewStatus(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OHRIIIRRHCIHROHICRHROCHRRORRRI().CRROCRCIHORRHOOIHHCCHCHHOHORRI().getProtobuf()).build(), broadcastStatusChangeResponse -> {}));
    }

    @CallbackJS(value="setLastSeenVisibility")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LastSeenVisibility lastSeenVisibility) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROCHHROOCHOIIOHIRRRCHRHROOROR().setLastSeenVisibility(null, SetLastSeenVisibilityRequest.newBuilder().setVisibility(lastSeenVisibility).build(), setLastSeenVisibilityResponse -> {});
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(lastSeenVisibility);
        });
    }

    @CallbackJS(value="setIncomingGiftPrivacy")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IncomingGiftPrivacy incomingGiftPrivacy) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICRICRHCRCCOHROHIHCHHIOIOIOHC().setIncomingGiftPrivacy(null, SetIncomingGiftPrivacyRequest.newBuilder().setIncomingGiftPrivacy(incomingGiftPrivacy).build(), setIncomingGiftPrivacyResponse -> {});
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(incomingGiftPrivacy);
        });
    }

    @CallbackJS(value="setCosmeticOwnershipVisibility")
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CosmeticOwnershipVisibility cosmeticOwnershipVisibility) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIRIIIOHIOIRROHCRCCIROCHHORCHH().setCosmeticOwnershipVisibility(null, SetCosmeticOwnershipVisibilityRequest.newBuilder().setVisibility(cosmeticOwnershipVisibility).build(), setCosmeticOwnershipVisibilityResponse -> {});
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cosmeticOwnershipVisibility);
        });
    }

    @CallbackJS(value="join")
    public static void OROIHHRCRICIRHHHCOIHRRCIICIHOO(UUID uUID) {
        if (System.currentTimeMillis() - HRRRCCCCHOCRIRHRCHIICIOCRIHHOR > 1000L) {
            HRRRCCCCHOCRIRHRCHIICIOCRIHHOR = System.currentTimeMillis();
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
                RCOOHCHOIROIOIOHIOHIHIOOIRHOOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, JoinHostedWorldRequest.Source.SOURCE_FRIEND_LIST_INLINE);
            }
        }
    }

    @CallbackJS(value="setPinnedFriend")
    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID, boolean bl) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCIOICOHHROROCCIOHCIOHCRRRIOIR().RRRHHRIRCHOHIRORRCRCHIROOHCHRO(uUID);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CHOIRIIOHICOOHCOIRHOCCHCCCRROR() != bl) {
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRHCIOORICHCIHORHRIICCOOHIRCCO(bl);
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCIOICOHHROROCCIOHCIOHCRRRIOIR().CCRIHRICHCCCOHIIHOORHHHORHHIOR();
            if (bl) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO().HROCHHROOCHOIIOHIRRRCHRHROOROR().addFriendPin(null, AddFriendPinRequest.newBuilder().setTargetUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID)).build(), addFriendPinResponse -> {});
            } else {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO().HROCHHROOCHOIIOHIRRRCHRHROOROR().removeFriendPin(null, RemoveFriendPinRequest.newBuilder().setTargetUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID)).build(), removeFriendPinResponse -> {});
            }
        }
    }

    @Override
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RCIOICOHHROROCCIOHCIOHCRRRIOIR().OROOICRROOIOHCROIOIHIRHCOCCIRO();
    }

    static {
    }
}

