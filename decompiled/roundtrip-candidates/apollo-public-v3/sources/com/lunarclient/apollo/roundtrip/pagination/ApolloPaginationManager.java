/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.roundtrip.pagination;

import com.lunarclient.apollo.roundtrip.ApolloRoundtripManager;
import com.lunarclient.apollo.roundtrip.pagination.ApolloPaginatedResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class ApolloPaginationManager {
    private final Map<UUID, List<Object>> pagination = new ConcurrentHashMap<UUID, List<Object>>();
    private final ApolloRoundtripManager roundtripManager;

    public ApolloPaginationManager(ApolloRoundtripManager apolloRoundtripManager) {
        super();
        this.roundtripManager = apolloRoundtripManager;
    }

    public <T> void handlePage(ApolloPaginatedResponse<T> apolloPaginatedResponse) {
        UUID uUID2 = apolloPaginatedResponse.getPacketId();
        List list = this.pagination.computeIfAbsent(uUID2, uUID -> new ArrayList());
        if (apolloPaginatedResponse.getElements() != null) {
            list.addAll(apolloPaginatedResponse.getElements());
        }
        if (!apolloPaginatedResponse.isLastPage()) {
            return;
        }
        this.pagination.remove(uUID2);
        ApolloPaginatedResponse<T> apolloPaginatedResponse2 = apolloPaginatedResponse.combine(uUID2, list);
        this.roundtripManager.completeFuture(apolloPaginatedResponse2);
    }

    public void handleTimeout(UUID uUID) {
        this.pagination.remove(uUID);
    }
}

