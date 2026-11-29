/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.transfer;

import com.lunarclient.apollo.roundtrip.ApolloResponse;
import lombok.Generated;

public final class TransferResponse
extends ApolloResponse {
    Status status;

    @Generated
    protected TransferResponse(TransferResponseBuilder<?, ?> transferResponseBuilder) {
        super(transferResponseBuilder);
        this.status = ((TransferResponseBuilder)transferResponseBuilder).status;
    }

    @Generated
    public static TransferResponseBuilder<?, ?> builder() {
        return new TransferResponseBuilderImpl();
    }

    @Generated
    public Status getStatus() {
        return this.status;
    }

    @Generated
    private static final class TransferResponseBuilderImpl
    extends TransferResponseBuilder<TransferResponse, TransferResponseBuilderImpl> {
        @Generated
        private TransferResponseBuilderImpl() {
            super();
        }

        @Override
        @Generated
        protected TransferResponseBuilderImpl self() {
            return this;
        }

        @Override
        @Generated
        public TransferResponse build() {
            return new TransferResponse(this);
        }
    }

    @Generated
    public static abstract class TransferResponseBuilder<C extends TransferResponse, B extends TransferResponseBuilder<C, B>>
    extends ApolloResponse.ApolloResponseBuilder<C, B> {
        @Generated
        private Status status;

        public TransferResponseBuilder() {
            super();
        }

        @Generated
        public B status(Status status) {
            this.status = status;
            return (B)this.self();
        }

        @Override
        @Generated
        protected abstract B self();

        @Override
        @Generated
        public abstract C build();

        @Override
        @Generated
        public String toString() {
            return "TransferResponse.TransferResponseBuilder(super=" + super.toString() + ", status=" + (Object)((Object)this.status) + ")";
        }
    }

    public static enum Status {
        ACCEPTED,
        REJECTED;


        private Status() {
        }

        static {
        }
    }
}

