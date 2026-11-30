/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.roundtrip;

import com.lunarclient.apollo.async.future.UncertainFuture;
import com.lunarclient.apollo.roundtrip.ApolloRequest;
import com.lunarclient.apollo.roundtrip.ApolloResponse;
import com.lunarclient.apollo.roundtrip.pagination.ApolloPaginatedResponse;
import com.lunarclient.apollo.roundtrip.pagination.ApolloPaginationManager;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class ApolloRoundtripManager {
    private final Map<UUID, UncertainFuture<ApolloResponse>> listeners = new ConcurrentHashMap<UUID, UncertainFuture<ApolloResponse>>();
    private final ScheduledThreadPoolExecutor timeoutExecutor = new ScheduledThreadPoolExecutor(1);
    private final ApolloPaginationManager paginationManager = new ApolloPaginationManager(this);

    public ApolloRoundtripManager() {
        super();
    }

    public void handleResponse(ApolloResponse apolloResponse) {
        if (apolloResponse instanceof ApolloPaginatedResponse) {
            this.paginationManager.handlePage((ApolloPaginatedResponse)apolloResponse);
            return;
        }
        this.completeFuture(apolloResponse);
    }

    public void completeFuture(ApolloResponse apolloResponse) {
        UncertainFuture<ApolloResponse> uncertainFuture = this.listeners.remove(apolloResponse.getPacketId());
        if (uncertainFuture != null) {
            uncertainFuture.handleSuccess(apolloResponse);
        }
    }

    public <T extends ApolloResponse> void registerListener(ApolloRequest<T> apolloRequest, UncertainFuture<T> uncertainFuture) {
        UUID uUID = apolloRequest.getRequestId();
        this.timeoutExecutor.schedule(() -> {
            try {
                UncertainFuture<ApolloResponse> uncertainFuture2 = this.listeners.remove(uUID);
                this.paginationManager.handleTimeout(uUID);
                if (uncertainFuture2 != null) {
                    Throwable throwable = new Throwable("Timeout exceeded!");
                    uncertainFuture.handleFailure(throwable);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }, 5000L, TimeUnit.MILLISECONDS);
        this.listeners.put(uUID, (UncertainFuture)uncertainFuture);
    }
}

