/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.roundtrip;

import com.lunarclient.apollo.roundtrip.ApolloResponse;
import java.util.UUID;
import lombok.Generated;
import org.jetbrains.annotations.Range;

public class ApolloRequest<T extends ApolloResponse> {
    public static final long TIMEOUT = 5000L;
    private final UUID requestId = UUID.randomUUID();
    private final @Range(from=0L, to=0x7FFFFFFFFFFFFFFFL) long sentTime = System.currentTimeMillis();

    public ApolloRequest() {
        super();
    }

    @Generated
    public long getSentTime() {
        return this.sentTime;
    }

    @Generated
    public UUID getRequestId() {
        return this.requestId;
    }
}

