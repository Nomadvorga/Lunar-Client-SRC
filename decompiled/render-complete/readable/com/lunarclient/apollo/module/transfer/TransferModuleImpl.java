/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.transfer;

import com.google.protobuf.ByteString;
import com.lunarclient.apollo.ApolloManager;
import com.lunarclient.apollo.async.Future;
import com.lunarclient.apollo.event.ApolloReceivePacketEvent;
import com.lunarclient.apollo.module.transfer.PingRequest;
import com.lunarclient.apollo.module.transfer.PingResponse;
import com.lunarclient.apollo.module.transfer.TransferModule;
import com.lunarclient.apollo.module.transfer.TransferRequest;
import com.lunarclient.apollo.module.transfer.TransferResponse;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.player.ApolloPlayer;
import com.lunarclient.apollo.roundtrip.ApolloResponse;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.NonNull;

public final class TransferModuleImpl
extends TransferModule {
    public TransferModuleImpl() {
        super();
        this.handle(ApolloReceivePacketEvent.class, this::onTransferResponse);
    }

    @Override
    public Future<PingResponse> ping(@NonNull ApolloPlayer apolloPlayer, @NonNull PingRequest pingRequest) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (pingRequest == null) {
            throw new NullPointerException("request is marked non-null but is null");
        }
        com.lunarclient.apollo.transfer.v1.PingRequest pingRequest2 = com.lunarclient.apollo.transfer.v1.PingRequest.newBuilder().setRequestId(ByteString.copyFromUtf8(pingRequest.getRequestId().toString())).addAllServerIps(pingRequest.getServerIps()).com_lunarclient_apollo_transfer_v1_PingRequest_build();
        return ((AbstractApolloPlayer)apolloPlayer).sendRoundTripPacket(pingRequest, pingRequest2);
    }

    @Override
    public Future<TransferResponse> transfer(@NonNull ApolloPlayer apolloPlayer, @NonNull TransferRequest transferRequest) {
        if (apolloPlayer == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (transferRequest == null) {
            throw new NullPointerException("request is marked non-null but is null");
        }
        com.lunarclient.apollo.transfer.v1.TransferRequest transferRequest2 = com.lunarclient.apollo.transfer.v1.TransferRequest.newBuilder().setRequestId(ByteString.copyFromUtf8(transferRequest.getRequestId().toString())).setServerIp(transferRequest.getServerIp()).com_lunarclient_apollo_transfer_v1_TransferRequest_build();
        return ((AbstractApolloPlayer)apolloPlayer).sendRoundTripPacket(transferRequest, transferRequest2);
    }

    private void onTransferResponse(ApolloReceivePacketEvent apolloReceivePacketEvent) {
        apolloReceivePacketEvent.unpack(com.lunarclient.apollo.transfer.v1.TransferResponse.class).ifPresent(transferResponse -> {
            ApolloResponse apolloResponse = ((TransferResponse.TransferResponseBuilder)((TransferResponse.TransferResponseBuilder)TransferResponse.builder().packetId(UUID.fromString(transferResponse.getRequestId().toStringUtf8()))).status(TransferResponse.Status.values()[transferResponse.getStatusValue() - 1])).build();
            ApolloManager.getRoundtripManager().handleResponse(apolloResponse);
        });
        apolloReceivePacketEvent.unpack(com.lunarclient.apollo.transfer.v1.PingResponse.class).ifPresent(pingResponse -> {
            List<PingResponse.PingData> list = pingResponse.getPingDataList().stream().map(pingData -> PingResponse.PingData.builder().serverIp(pingData.getServerIp()).status(PingResponse.PingData.Status.values()[pingData.getStatusValue() - 1]).pingMillis(pingData.getPing()).build()).collect(Collectors.toList());
            ApolloResponse apolloResponse = ((PingResponse.PingResponseBuilder)((PingResponse.PingResponseBuilder)PingResponse.builder().packetId(UUID.fromString(pingResponse.getRequestId().toStringUtf8()))).data(list)).build();
            ApolloManager.getRoundtripManager().handleResponse(apolloResponse);
        });
    }
}

