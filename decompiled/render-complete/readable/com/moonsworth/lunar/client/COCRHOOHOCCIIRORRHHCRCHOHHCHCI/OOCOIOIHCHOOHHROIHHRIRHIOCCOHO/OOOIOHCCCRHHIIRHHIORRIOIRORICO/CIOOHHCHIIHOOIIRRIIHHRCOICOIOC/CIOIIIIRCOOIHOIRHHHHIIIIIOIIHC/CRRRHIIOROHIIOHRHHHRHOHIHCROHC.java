/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.lunarclient.websocket.conversation.v1.ConversationImage;
import com.lunarclient.websocket.conversation.v1.ConversationReference;
import com.lunarclient.websocket.conversation.v1.GetUploadUrlsRequest;
import com.lunarclient.websocket.conversation.v1.GetUploadUrlsResponse;
import com.lunarclient.websocket.conversation.v1.PresignedUpload;
import com.lunarclient.websocket.conversation.v1.UpdateConversationIconRequest;
import com.lunarclient.websocket.conversation.v1.UploadRequestItem;
import com.lunarclient.websocket.conversation.v1.UploadUsage;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RRIRRIHICRHRRHORRCIRIRRCRHHROR;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import lombok.Generated;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    static final private long OHCHRORHCOCRRHCOCCCOOHIIRHCCRC = 0x500000L;
    static final private int CRIRHHOOHICRHHCROIIOCRCHOHIOOO = 10;
    static final private ConcurrentHashMap<UUID, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HCHHIOHHHIOHROIHIORCCIOIORIHRC = new ConcurrentHashMap();
    static final private ConcurrentHashMap<UUID, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> OCIOOOOOORRIROIROCOICRIIHCRCCI = new ConcurrentHashMap();
    static final private String CHIRIOICRCIRRRHHRCRRIIOHIOCOIH = "conversation:iconPicked";
    static final private String ROIRIRROICCCICORHHIOOCCHCCICRH = "conversation:iconUpload";
    static final private String CICOICRRRCHOIHORORIRRIOOIIOIIO = "conversation:chatImagesPicked";
    static final private String ICOIOOHHIOORORRHIOHRRORORIHOCR = "conversation:chatImagesUploaded";

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, ConversationReference conversationReference) {
        if (conversationReference == null) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconPicked", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("INVALID_CONVERSATION"));
            return;
        }
        IOOIRIRICCIHRCHRIRIROHIRHICROH.ORHHHIOORROROCCHCIRHHCIHHHIHRC(() -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCIOROHIIHHIRCIRCRIHCROICOOOCR(uUID));
    }

    private static void HCIOROHIIHHIRCIRCRIHCROICOOOCR(UUID uUID) {
        File file = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("Select Group Icon", null, "Image Files", "png", "jpg", "jpeg", "gif", "webp");
        if (file == null) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCOCHOIHHOORHCHRHHRHORROIORICR(uUID);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconPicked", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIIORORHRIHOIOOIIICOIHIOIIRR());
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file, uUID, "conversation:iconPicked");
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCOCHOIHHOORHCHRHHRHORROIORICR(uUID);
            return;
        }
        HCHHIOHHHIOHROIHIORCCIOIORIHRC.put(uUID, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", true);
        jsonObject.addProperty("dataUrl", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconPicked", jsonObject);
    }

    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(UUID uUID, ConversationReference conversationReference) {
        if (conversationReference == null) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconUpload", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("INVALID_CONVERSATION"));
            return;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = HCHHIOHHHIOHROIHIORCCIOIORIHRC.get(uUID);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconUpload", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("NO_PENDING_ICON"));
            return;
        }
        IOOIRIRICCIHRCHRIRIROHIRHICROH.ORHHHIOORROROCCHCIRHHCIHHHIHRC(() -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, conversationReference, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, ConversationReference conversationReference, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        GetUploadUrlsRequest getUploadUrlsRequest = GetUploadUrlsRequest.newBuilder().setConversationReference(conversationReference).setUsage(UploadUsage.UPLOAD_USAGE_CONVERSATION_ICON).addItems(UploadRequestItem.newBuilder().setContentType(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCCROCCCRIHORRHCHIIROOCORIORRI).setExpectedSizeBytes(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IICOHHOORRHIOHRRIOHCOIIHICROHR.length).build()).build();
        GetUploadUrlsResponse getUploadUrlsResponse = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(getUploadUrlsRequest, uUID, "conversation:iconUpload");
        if (getUploadUrlsResponse == null) {
            return;
        }
        if (getUploadUrlsResponse.getStatus() != GetUploadUrlsResponse.Status.STATUS_OK || getUploadUrlsResponse.getUploadsCount() == 0) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconUpload", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("UPLOAD_URLS_FAILED"));
            return;
        }
        PresignedUpload presignedUpload = getUploadUrlsResponse.getUploads(0);
        try {
            if (!CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(presignedUpload, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconUpload", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("FILE_UPLOAD_FAILED"));
                return;
            }
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Conversation", (Object)("Group icon upload failed: " + exception.getMessage()), new Object[0]);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconUpload", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("FILE_UPLOAD_FAILED"));
            return;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCOCHOIHHOORHCHRHHRHORROIORICR(uUID);
        String string = presignedUpload.getFinishedUrl();
        UpdateConversationIconRequest updateConversationIconRequest = UpdateConversationIconRequest.newBuilder().setConversationReference(conversationReference).setImage(ConversationImage.newBuilder().setUrl(string).build()).build();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(updateConversationIconRequest, updateConversationIconResponse -> {});
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", true);
        jsonObject.addProperty("iconUrl", string);
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:iconUpload", jsonObject);
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(UUID uUID, ConversationReference conversationReference) {
        if (conversationReference == null) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesPicked", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("INVALID_CONVERSATION"));
            return;
        }
        IOOIRIRICCIHRCHRIRIROHIRHICROH.ORHHHIOORROROCCHCIRHHCIHHHIHRC(() -> CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCIIHRCCROORCCCRCRICHICOIOHHH(uUID));
    }

    private static void CCCIIHRCCROORCCCRCRICHICOIOHHH(UUID uUID) {
        File[] fileArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Select Images", null, "Image Files", "png", "jpg", "jpeg", "gif", "webp");
        if (fileArray == null || fileArray.length == 0) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHHHHCHIOOOCICOIIRCORCIHCRCOII(uUID);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesPicked", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIIORORHRIHOIOOIIICOIHIOIIRR());
            return;
        }
        ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        JsonArray jsonArray = new JsonArray();
        for (File file : fileArray) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file, uUID, "conversation:chatImagesPicked");
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHHHHCHIOOOCICOIIRCORCIHCRCOII(uUID);
                return;
            }
            arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            jsonArray.add(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
        }
        OCIOOOOOORRIROIROCOICRIIHCRCCI.put(uUID, arrayList);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", true);
        jsonObject.add("dataUrls", jsonArray);
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesPicked", jsonObject);
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(UUID uUID, ConversationReference conversationReference) {
        if (conversationReference == null) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesUploaded", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("INVALID_CONVERSATION"));
            return;
        }
        List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list = OCIOOOOOORRIROIROCOICRIIHCRCCI.get(uUID);
        if (list == null || list.isEmpty()) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesUploaded", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("NO_PENDING_IMAGES"));
            return;
        }
        IOOIRIRICCIHRCHRIRIROHIRHICROH.ORHHHIOORROROCCHCIRHHCIHHHIHRC(() -> {
            try {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, conversationReference, list);
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Conversation", (Object)("Failed to upload pending chat images: " + exception.getMessage()), new Object[0]);
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesUploaded", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("UNEXPECTED_ERROR"));
            }
        });
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, ConversationReference conversationReference, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list) {
        GetUploadUrlsRequest.Builder builder = GetUploadUrlsRequest.newBuilder().setConversationReference(conversationReference).setUsage(UploadUsage.UPLOAD_USAGE_CHAT);
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC object2 : list) {
            builder.addItems(UploadRequestItem.newBuilder().setContentType(object2.CCCROCCCRIHORRHCHIIROOCORIORRI).setExpectedSizeBytes(object2.IICOHHOORRHIOHRRIOHCOIIHICROHR.length).build());
        }
        GetUploadUrlsResponse getUploadUrlsResponse = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder.build(), uUID, "conversation:chatImagesUploaded");
        if (getUploadUrlsResponse == null) {
            return;
        }
        if (getUploadUrlsResponse.getStatus() != GetUploadUrlsResponse.Status.STATUS_OK || getUploadUrlsResponse.getUploadsCount() < list.size()) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesUploaded", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("UPLOAD_URLS_FAILED"));
            return;
        }
        JsonArray jsonArray = new JsonArray();
        for (int jsonObject = 0; jsonObject < list.size(); ++jsonObject) {
            PresignedUpload presignedUpload = getUploadUrlsResponse.getUploads(jsonObject);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = list.get(jsonObject);
            try {
                if (!CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(presignedUpload, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
                    CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesUploaded", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("FILE_UPLOAD_FAILED"));
                    return;
                }
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Conversation", (Object)("Failed to upload pending chat images: " + exception.getMessage()), new Object[0]);
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesUploaded", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("FILE_UPLOAD_FAILED"));
                return;
            }
            jsonArray.add(presignedUpload.getFinishedUrl());
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHHHHCHIOOOCICOIIRCORCIHCRCOII(uUID);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", true);
        jsonObject.add("cdnUrls", jsonArray);
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, "conversation:chatImagesUploaded", jsonObject);
    }

    private static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(PresignedUpload presignedUpload, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        byte[] byArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IICOHHOORRHIOHRRIOHCOIIHICROHR;
        String string = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCCROCCCRIHORRHCHIIROOCORIORRI;
        HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(presignedUpload.getUploadUrl()).openConnection();
        httpURLConnection.setRequestMethod("PUT");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", string);
        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(byArray.length));
        for (Map.Entry<String, String> entry : presignedUpload.getRequiredHeadersMap().entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        try (OutputStream outputStream = httpURLConnection.getOutputStream();){
            outputStream.write(byArray);
        }
        int n = httpURLConnection.getResponseCode();
        httpURLConnection.disconnect();
        return n >= 200 && n < 300;
    }

    private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, UUID uUID, String string) {
        if (file.length() > 0x500000L) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("FILE_TOO_LARGE"));
            return null;
        }
        String string2 = RRIRRIHICRHRRHORRCIRIRRCRHHROR.IOICROOICIIOOHHOIIOHCOHHIHIORR(file.getName());
        if (string2 == null) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("UNSUPPORTED_FILE_TYPE"));
            return null;
        }
        try {
            byte[] byArray = Files.readAllBytes(file.toPath());
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byArray, string2);
        }
        catch (IOException iOException) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("FILE_READ_FAILED"));
            return null;
        }
    }

    private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return "data:" + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCCROCCCRIHORRHCHIIROOCORIORRI + ";base64," + Base64.getEncoder().encodeToString(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IICOHHOORRHIOHRRIOHCOIIHICROHR);
    }

    private static GetUploadUrlsResponse CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GetUploadUrlsRequest getUploadUrlsRequest, UUID uUID, String string) {
        CompletableFuture completableFuture = new CompletableFuture();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOOIIIIRIOOIICIIHCOIHOCOCCHIHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(getUploadUrlsRequest, completableFuture::complete);
        try {
            return (GetUploadUrlsResponse)completableFuture.get(10L, TimeUnit.SECONDS);
        }
        catch (TimeoutException timeoutException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Conversation", (Object)("Timed out waiting for upload URLs: " + timeoutException.getMessage()), new Object[0]);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("UPLOAD_URLS_TIMEOUT"));
            return null;
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Conversation", (Object)("Interrupted while waiting for upload URLs: " + interruptedException.getMessage()), new Object[0]);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("UPLOAD_URLS_FAILED"));
            return null;
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Conversation", (Object)("Failed waiting for upload URLs: " + exception.getMessage()), new Object[0]);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHHORIHHIHHORIHIICHCICHCRIHIHC("UPLOAD_URLS_FAILED"));
            return null;
        }
    }

    private static void CCOCHOIHHOORHCHRHHRHORROIORICR(UUID uUID) {
        HCHHIOHHHIOHROIHIORCCIOIORIHRC.remove(uUID);
    }

    private static void CHHHHCHIOOOCICOIIRCORCIHCRCOII(UUID uUID) {
        OCIOOOOOORRIROIROCOICRIIHCRCCI.remove(uUID);
    }

    private static JsonObject OHHORIHHIHHORIHIICHCICHCRIHIHC(String string) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", false);
        jsonObject.addProperty("error", string);
        return jsonObject;
    }

    private static JsonObject OOOIIORORHRIHOIOOIIICOIHIOIIRR() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", false);
        jsonObject.addProperty("cancelled", true);
        return jsonObject;
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, String string, JsonObject jsonObject) {
        jsonObject.addProperty("conversationId", uUID.toString());
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO().CRIRHCOOICCCIICCCHHIOORIOHHOOR().HORIHHOORIIHCIIOHCRRHHICORHOCR(), string, jsonObject);
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private byte[] IICOHHOORRHIOHRRIOHCOIIHICROHR;
        final private String CCCROCCCRIHORRHCHIIROOCORIORRI;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte[] byArray, String string) {
            super();
            this.IICOHHOORRHIOHRRIOHCOIIHICROHR = byArray;
            this.CCCROCCCRIHORRHCHIIROOCORIORRI = string;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "bytes;contentType", "IICOHHOORRHIOHRRIOHCOIIHICROHR", "CCCROCCCRIHORRHCHIIROOCORIORRI"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "bytes;contentType", "IICOHHOORRHIOHRRIOHCOIIHICROHR", "CCCROCCCRIHORRHCHIIROOCORIORRI"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "bytes;contentType", "IICOHHOORRHIOHRRIOHCOIIHICROHR", "CCCROCCCRIHORRHCHIIROOCORIORRI"}, this, object);
        }

        public byte[] bytes() {
            return this.IICOHHOORRHIOHRRIOHCOIIHICROHR;
        }

        public String IOOOHCRIOCRORCHIHOCORIHCIOHIHI() {
            return this.CCCROCCCRIHORRHCHIIROOCORIORRI;
        }
    }
}

