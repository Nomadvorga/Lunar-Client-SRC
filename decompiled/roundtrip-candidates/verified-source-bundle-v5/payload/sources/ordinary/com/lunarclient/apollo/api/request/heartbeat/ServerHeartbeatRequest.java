/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.api.request.heartbeat;

import com.lunarclient.apollo.api.ApiRequest;
import com.lunarclient.apollo.api.ApiRequestType;
import com.lunarclient.apollo.api.ApiServiceType;
import com.lunarclient.apollo.api.response.ServerHeartbeatResponse;
import com.lunarclient.apollo.stats.metadata.PlatformMetadata;
import lombok.Generated;

public final class ServerHeartbeatRequest
implements ApiRequest<ServerHeartbeatResponse> {
    private final String serverInstallationId;
    private final String serverSessionId;
    private final double cpuUsage;
    private final int ramMax;
    private final int ramUsed;
    private final int totalPlayers;
    private final PlatformMetadata metadata;

    @Override
    public ApiServiceType getService() {
        return ApiServiceType.ANALYTICS;
    }

    @Override
    public ApiRequestType getType() {
        return ApiRequestType.POST;
    }

    @Override
    public String getRoute() {
        return "event/server.heartbeat";
    }

    @Generated
    ServerHeartbeatRequest(String string, String string2, double d, int n, int n2, int n3, PlatformMetadata platformMetadata) {
        super();
        this.serverInstallationId = string;
        this.serverSessionId = string2;
        this.cpuUsage = d;
        this.ramMax = n;
        this.ramUsed = n2;
        this.totalPlayers = n3;
        this.metadata = platformMetadata;
    }

    @Generated
    public static ServerHeartbeatRequestBuilder builder() {
        return new ServerHeartbeatRequestBuilder();
    }

    @Generated
    public ServerHeartbeatRequestBuilder toBuilder() {
        return new ServerHeartbeatRequestBuilder().serverInstallationId(this.serverInstallationId).serverSessionId(this.serverSessionId).cpuUsage(this.cpuUsage).ramMax(this.ramMax).ramUsed(this.ramUsed).totalPlayers(this.totalPlayers).metadata(this.metadata);
    }

    @Generated
    public String toString() {
        return "ServerHeartbeatRequest(serverInstallationId=" + this.serverInstallationId + ", serverSessionId=" + this.serverSessionId + ", cpuUsage=" + this.cpuUsage + ", ramMax=" + this.ramMax + ", ramUsed=" + this.ramUsed + ", totalPlayers=" + this.totalPlayers + ", metadata=" + this.metadata + ")";
    }

    @Generated
    public static class ServerHeartbeatRequestBuilder {
        @Generated
        private String serverInstallationId;
        @Generated
        private String serverSessionId;
        @Generated
        private double cpuUsage;
        @Generated
        private int ramMax;
        @Generated
        private int ramUsed;
        @Generated
        private int totalPlayers;
        @Generated
        private PlatformMetadata metadata;

        @Generated
        ServerHeartbeatRequestBuilder() {
            super();
        }

        @Generated
        public ServerHeartbeatRequestBuilder serverInstallationId(String string) {
            this.serverInstallationId = string;
            return this;
        }

        @Generated
        public ServerHeartbeatRequestBuilder serverSessionId(String string) {
            this.serverSessionId = string;
            return this;
        }

        @Generated
        public ServerHeartbeatRequestBuilder cpuUsage(double d) {
            this.cpuUsage = d;
            return this;
        }

        @Generated
        public ServerHeartbeatRequestBuilder ramMax(int n) {
            this.ramMax = n;
            return this;
        }

        @Generated
        public ServerHeartbeatRequestBuilder ramUsed(int n) {
            this.ramUsed = n;
            return this;
        }

        @Generated
        public ServerHeartbeatRequestBuilder totalPlayers(int n) {
            this.totalPlayers = n;
            return this;
        }

        @Generated
        public ServerHeartbeatRequestBuilder metadata(PlatformMetadata platformMetadata) {
            this.metadata = platformMetadata;
            return this;
        }

        @Generated
        public ServerHeartbeatRequest build() {
            return new ServerHeartbeatRequest(this.serverInstallationId, this.serverSessionId, this.cpuUsage, this.ramMax, this.ramUsed, this.totalPlayers, this.metadata);
        }

        @Generated
        public String toString() {
            return "ServerHeartbeatRequest.ServerHeartbeatRequestBuilder(serverInstallationId=" + this.serverInstallationId + ", serverSessionId=" + this.serverSessionId + ", cpuUsage=" + this.cpuUsage + ", ramMax=" + this.ramMax + ", ramUsed=" + this.ramUsed + ", totalPlayers=" + this.totalPlayers + ", metadata=" + this.metadata + ")";
        }
    }
}

