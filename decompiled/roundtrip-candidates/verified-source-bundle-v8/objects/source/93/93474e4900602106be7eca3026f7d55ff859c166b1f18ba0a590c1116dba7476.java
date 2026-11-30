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
package com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR;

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
import com.lunarclient.gameipc.protocol.v1.IPCRpcResponse;
import com.lunarclient.gameipc.protocol.v1.LauncherboundIPCMessage;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.HCCROCCCIOOCIORICICOICCCCIIIOI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import lombok.Generated;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements RpcChannel,
Consumer<IPCRpcResponse> {
    private static final RemovalListener<ByteString, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OHCROCOOCROCOCCCCRORHCCHCCOCCC = removalNotification -> {
        if (removalNotification.getCause() == RemovalCause.EXPLICIT) {
            return;
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("IPC", (Object)("Timeout waiting for response to " + ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)removalNotification.getValue()).IRIRCICCRIROHIIRCCHICOHIOIIHOR + " caused by " + String.valueOf(removalNotification.getCause())), new Object[0]);
    };
    private final com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRROICIOCCOHRRIRHIHCOOOCOOHCH;
    private final Cache<ByteString, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HHOOIRCICRIORICCRHHCCHIOCIOHHO = CacheBuilder.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).removalListener(OHCROCOOCROCOCCCCRORHCCHCCOCCC).build();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.CRRROICIOCCOHRRIRHIHCOOOCOOHCH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Override
    public void callMethod(Descriptors.MethodDescriptor methodDescriptor, RpcController rpcController, Message message, Message message2, RpcCallback<Message> rpcCallback) {
        if (!this.CRRROICIOCCOHRRIRHIHCOOOCOOHCH.isOpen()) {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IPC)) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("IPC", (Object)("Tried to make request to service (" + methodDescriptor.getService().getFullName() + ") without an open socket"), new Object[0]);
            }
            return;
        }
        ByteString byteString = ByteString.copyFromUtf8(UUID.randomUUID().toString());
        LauncherboundIPCMessage launcherboundIPCMessage = LauncherboundIPCMessage.newBuilder().setRequestId(byteString).setService(methodDescriptor.getService().getFullName()).setMethod(methodDescriptor.getName()).setFullMethod(methodDescriptor.getFullName()).setInputName(methodDescriptor.getInputType().getName()).setInputFullName(methodDescriptor.getInputType().getFullName()).setInput(message.toByteString()).build();
        this.HHOOIRCICRIORICCRHHCCHIOCIOHHO.put((Object)byteString, (Object)new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(launcherboundIPCMessage.getService() + "." + launcherboundIPCMessage.getMethod(), message2, rpcCallback));
        this.CRRROICIOCCOHRRIRHIHCOOOCOOHCH.send(launcherboundIPCMessage.toByteArray());
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IPC)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("IPC", (Object)"Request %s for %s.%s", launcherboundIPCMessage.getRequestId(), launcherboundIPCMessage.getService(), launcherboundIPCMessage.getMethod());
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IPCRpcResponse iPCRpcResponse) {
        Message message;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)this.HHOOIRCICRIORICCRHHCCHIOCIOHHO.getIfPresent((Object)iPCRpcResponse.getRequestId());
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("IPC", (Object)"Failed to find associated request with ID %s", iPCRpcResponse.getRequestId());
            return;
        }
        this.HHOOIRCICRIORICCRHHCCHIOCIOHHO.invalidate((Object)iPCRpcResponse.getRequestId());
        try {
            message = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHCHHHRIRHHIIOHHRRHIOHIRCOHRRH.newBuilderForType().mergeFrom(iPCRpcResponse.getOutput()).build();
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("IPC", (Object)"Failed to decode response", new Object[0]);
            invalidProtocolBufferException.printStackTrace();
            return;
        }
        HCCROCCCIOOCIORICICOICCCCIIIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(message, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRCOCORRCRHRIRHIOCHROCRCHH);
    }

    public void CROOOHHHOOHCIROIICHIHHORRICIOC() {
        this.HHOOIRCICRIORICCRHHCCHIOCIOHHO.invalidateAll();
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((IPCRpcResponse)object);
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

