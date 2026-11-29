/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module.transfer;

import com.lunarclient.apollo.ApolloPlatform;
import com.lunarclient.apollo.async.Future;
import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ModuleDefinition;
import com.lunarclient.apollo.module.transfer.PingRequest;
import com.lunarclient.apollo.module.transfer.PingResponse;
import com.lunarclient.apollo.module.transfer.TransferRequest;
import com.lunarclient.apollo.module.transfer.TransferResponse;
import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;

@ModuleDefinition(id="transfer", name="Transfer")
@ApiStatus.NonExtendable
public abstract class TransferModule
extends ApolloModule {
    public TransferModule() {
        super();
    }

    @Override
    public Collection<ApolloPlatform.Kind> getSupportedPlatforms() {
        return Arrays.asList(ApolloPlatform.Kind.SERVER, ApolloPlatform.Kind.PROXY);
    }

    public Future<PingResponse> ping(ApolloPlayer apolloPlayer, List<String> list) {
        return this.ping(apolloPlayer, PingRequest.builder().serverIps(list).build());
    }

    public Future<TransferResponse> transfer(ApolloPlayer apolloPlayer, String string) {
        return this.transfer(apolloPlayer, TransferRequest.builder().serverIp(string).build());
    }

    public abstract Future<PingResponse> ping(ApolloPlayer var1, PingRequest var2);

    public abstract Future<TransferResponse> transfer(ApolloPlayer var1, TransferRequest var2);
}

