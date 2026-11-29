/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.transfer;

import com.lunarclient.apollo.module.transfer.TransferResponse;
import com.lunarclient.apollo.roundtrip.ApolloRequest;
import lombok.Generated;

public final class TransferRequest
extends ApolloRequest<TransferResponse> {
    String serverIp;

    @Generated
    TransferRequest(String string) {
        super();
        this.serverIp = string;
    }

    @Generated
    public static TransferRequestBuilder builder() {
        return new TransferRequestBuilder();
    }

    @Generated
    public String getServerIp() {
        return this.serverIp;
    }

    @Generated
    public static class TransferRequestBuilder {
        @Generated
        private String serverIp;

        @Generated
        TransferRequestBuilder() {
            super();
        }

        @Generated
        public TransferRequestBuilder serverIp(String string) {
            this.serverIp = string;
            return this;
        }

        @Generated
        public TransferRequest build() {
            return new TransferRequest(this.serverIp);
        }

        @Generated
        public String toString() {
            return "TransferRequest.TransferRequestBuilder(serverIp=" + this.serverIp + ")";
        }
    }
}

