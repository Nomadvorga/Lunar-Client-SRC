/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.roundtrip;

import com.lunarclient.apollo.api.ApiResponse;
import java.util.UUID;
import lombok.Generated;

public class ApolloResponse
implements ApiResponse {
    UUID packetId;

    @Generated
    protected ApolloResponse(ApolloResponseBuilder<?, ?> apolloResponseBuilder) {
        super();
        this.packetId = ((ApolloResponseBuilder)apolloResponseBuilder).packetId;
    }

    @Generated
    public static ApolloResponseBuilder<?, ?> builder() {
        return new ApolloResponseBuilderImpl();
    }

    @Generated
    public UUID getPacketId() {
        return this.packetId;
    }

    @Generated
    private static final class ApolloResponseBuilderImpl
    extends ApolloResponseBuilder<ApolloResponse, ApolloResponseBuilderImpl> {
        @Generated
        private ApolloResponseBuilderImpl() {
            super();
        }

        @Override
        @Generated
        protected ApolloResponseBuilderImpl self() {
            return this;
        }

        @Override
        @Generated
        public ApolloResponse build() {
            return new ApolloResponse(this);
        }
    }

    @Generated
    public static abstract class ApolloResponseBuilder<C extends ApolloResponse, B extends ApolloResponseBuilder<C, B>> {
        @Generated
        private UUID packetId;

        public ApolloResponseBuilder() {
            super();
        }

        @Generated
        public B packetId(UUID uUID) {
            this.packetId = uUID;
            return this.self();
        }

        @Generated
        protected abstract B self();

        @Generated
        public abstract C build();

        @Generated
        public String toString() {
            return "ApolloResponse.ApolloResponseBuilder(packetId=" + this.packetId + ")";
        }
    }
}

