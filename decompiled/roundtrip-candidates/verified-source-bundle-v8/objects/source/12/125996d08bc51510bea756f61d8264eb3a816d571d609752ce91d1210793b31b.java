/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.transfer;

import com.lunarclient.apollo.module.transfer.PingResponse;
import com.lunarclient.apollo.roundtrip.ApolloRequest;
import java.util.List;
import lombok.Generated;

public final class PingRequest
extends ApolloRequest<PingResponse> {
    List<String> serverIps;

    @Generated
    PingRequest(List<String> list) {
        super();
        this.serverIps = list;
    }

    @Generated
    public static PingRequestBuilder builder() {
        return new PingRequestBuilder();
    }

    @Generated
    public List<String> getServerIps() {
        return this.serverIps;
    }

    @Generated
    public static class PingRequestBuilder {
        @Generated
        private List<String> serverIps;

        @Generated
        PingRequestBuilder() {
            super();
        }

        @Generated
        public PingRequestBuilder serverIps(List<String> list) {
            this.serverIps = list;
            return this;
        }

        @Generated
        public PingRequest build() {
            return new PingRequest(this.serverIps);
        }

        @Generated
        public String toString() {
            return "PingRequest.PingRequestBuilder(serverIps=" + this.serverIps + ")";
        }
    }
}

