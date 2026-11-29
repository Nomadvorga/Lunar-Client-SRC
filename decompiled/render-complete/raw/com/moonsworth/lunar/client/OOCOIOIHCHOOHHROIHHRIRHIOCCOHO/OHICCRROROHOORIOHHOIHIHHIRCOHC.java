/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.RemovalCause
 *  com.google.common.cache.RemovalListener
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.RemovalCause;
import com.google.common.cache.RemovalListener;
import com.google.protobuf.ByteString;
import com.google.protobuf.Descriptors;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.RpcCallback;
import com.google.protobuf.RpcChannel;
import com.google.protobuf.RpcController;
import com.lunarclient.websocket.protocol.v1.ServerboundWebSocketMessage;
import com.lunarclient.websocket.protocol.v1.WebSocketRpcResponse;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.HCCROCCCIOOCIORICICOICCCCIIIOI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import lombok.Generated;

public final class OHICCRROROHOORIOHHOIHIHHIRCOHC
implements RpcChannel,
Consumer<WebSocketRpcResponse> {
    private static final RemovalListener<ByteString, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIICIOCCOCOCOIROIRHCCRCCRRRHOO = removalNotification -> {
        if (removalNotification.getCause() == RemovalCause.EXPLICIT) {
            return;
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Assets", (Object)("Timeout waiting for response to " + ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)removalNotification.getValue()).IRIRCICCRIROHIIRCCHICOHIOIIHOR + " caused by " + String.valueOf(removalNotification.getCause())), new Object[0]);
    };
    private final com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RROCICCORCIIRCCIIORHCRRIICHCOH;
    private final AtomicInteger CIHCHIRCRIRORRIORHOHOHIOHIIRCR;
    private final Cache<ByteString, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CICCOHROIOCORHIIHIORCICRHROOCI = CacheBuilder.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).removalListener(HIICIOCCOCOCOIROIRHCCRCCRRRHOO).build();

    public OHICCRROROHOORIOHHOIHIHHIRCOHC(com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.RROCICCORCIIRCCIIORHCRRIICHCOH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.CIHCHIRCRIRORRIORHOHOHIOHIIRCR = new AtomicInteger(1);
    }

    @Override
    public void callMethod(Descriptors.MethodDescriptor methodDescriptor, RpcController rpcController, Message message, Message message2, RpcCallback<Message> rpcCallback) {
        if (!this.RROCICCORCIIRCCIIORHCRRIICHCOH.isOpen()) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Assets", (Object)"Tried to make a request without an open socket", new Object[0]);
            return;
        }
        int n = this.CIHCHIRCRIRORRIORHOHOHIOHIIRCR.getAndIncrement();
        ByteString byteString = ByteString.copyFromUtf8(Integer.toString(n));
        ServerboundWebSocketMessage serverboundWebSocketMessage = ServerboundWebSocketMessage.newBuilder().setRequestId(byteString).setService(methodDescriptor.getService().getFullName()).setMethod(methodDescriptor.getName()).setInput(message.toByteString()).build();
        this.CICCOHROIOCORHIIHIORCICRHROOCI.put((Object)byteString, (Object)new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(serverboundWebSocketMessage.getService() + "." + serverboundWebSocketMessage.getMethod(), message2, rpcCallback));
        this.RROCICCORCIIRCCIIORHCRRIICHCOH.send(serverboundWebSocketMessage.toByteArray());
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ASSET_SERVER)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Assets", (Object)"Request %s for %s.%s", serverboundWebSocketMessage.getRequestId(), serverboundWebSocketMessage.getService(), serverboundWebSocketMessage.getMethod());
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(WebSocketRpcResponse webSocketRpcResponse) {
        Message message;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)this.CICCOHROIOCORHIIHIORCICRHROOCI.getIfPresent((Object)webSocketRpcResponse.getRequestId());
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)"Failed to find associated request with ID %s", webSocketRpcResponse.getRequestId());
            return;
        }
        this.CICCOHROIOCORHIIHIORCICRHROOCI.invalidate((Object)webSocketRpcResponse.getRequestId());
        try {
            message = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHCHHHRIRHHIIOHHRRHIOHIRCOHRRH.newBuilderForType().mergeFrom(webSocketRpcResponse.getOutput()).build();
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Assets", (Object)"Failed to decode response", new Object[0]);
            invalidProtocolBufferException.printStackTrace();
            return;
        }
        HCCROCCCIOOCIORICICOICCCCIIIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(message, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRCOCORRCRHRIRHIOCHROCRCHH);
    }

    public void CROOOHHHOOHCIROIICHIHHORRICIOC() {
        this.CICCOHROIOCORHIIHIORCICRHROOCI.invalidateAll();
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((WebSocketRpcResponse)object);
    }

    static {
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private String IRIRCICCRIROHIIRCCHICOHIOIIHOR;
        private Message CHCHHHRIRHHIIOHHRRHIOHIRCOHRRH;
        private RpcCallback<Message> OHICCRCOCORRCRHRIRHIOCHROCRCHH;

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Message message, RpcCallback<Message> rpcCallback) {
            super();
            this.IRIRCICCRIROHIIRCCHICOHIOIIHOR = string;
            this.CHCHHHRIRHHIIOHHRRHIOHIRCOHRRH = message;
            this.OHICCRCOCORRCRHRIRHIOCHROCRCHH = rpcCallback;
        }
    }
}

