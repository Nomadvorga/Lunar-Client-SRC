/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.api.request;

import com.lunarclient.apollo.api.ApiRequest;
import com.lunarclient.apollo.api.ApiRequestType;
import com.lunarclient.apollo.api.ApiServiceType;
import com.lunarclient.apollo.api.response.ServerStartResponse;
import com.lunarclient.apollo.stats.ApolloPluginDescription;
import java.util.List;
import lombok.Generated;

public final class ServerStartRequest
implements ApiRequest<ServerStartResponse> {
    private final String serverInstallationId;
    private final String serverSessionId;
    private final List<ApolloPluginDescription> plugins;
    private final boolean onlineMode;
    private final String platformType;
    private final String platformSubtype;
    private final String platformVersion;
    private final String javaVersion;
    private final String cpuArch;
    private final int cpuCoreCount;
    private final String operatingSystem;
    private final String operatingSystemRelease;
    private final List<String> modules;
    private final String apolloVersion;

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
        return "event/server.start";
    }

    @Generated
    ServerStartRequest(String string, String string2, List<ApolloPluginDescription> list, boolean bl, String string3, String string4, String string5, String string6, String string7, int n, String string8, String string9, List<String> list2, String string10) {
        super();
        this.serverInstallationId = string;
        this.serverSessionId = string2;
        this.plugins = list;
        this.onlineMode = bl;
        this.platformType = string3;
        this.platformSubtype = string4;
        this.platformVersion = string5;
        this.javaVersion = string6;
        this.cpuArch = string7;
        this.cpuCoreCount = n;
        this.operatingSystem = string8;
        this.operatingSystemRelease = string9;
        this.modules = list2;
        this.apolloVersion = string10;
    }

    @Generated
    public static ServerStartRequestBuilder builder() {
        return new ServerStartRequestBuilder();
    }

    @Generated
    public ServerStartRequestBuilder toBuilder() {
        return new ServerStartRequestBuilder().serverInstallationId(this.serverInstallationId).serverSessionId(this.serverSessionId).plugins(this.plugins).onlineMode(this.onlineMode).platformType(this.platformType).platformSubtype(this.platformSubtype).platformVersion(this.platformVersion).javaVersion(this.javaVersion).cpuArch(this.cpuArch).cpuCoreCount(this.cpuCoreCount).operatingSystem(this.operatingSystem).operatingSystemRelease(this.operatingSystemRelease).modules(this.modules).apolloVersion(this.apolloVersion);
    }

    @Generated
    public String toString() {
        return "ServerStartRequest(serverInstallationId=" + this.serverInstallationId + ", serverSessionId=" + this.serverSessionId + ", plugins=" + this.plugins + ", onlineMode=" + this.onlineMode + ", platformType=" + this.platformType + ", platformSubtype=" + this.platformSubtype + ", platformVersion=" + this.platformVersion + ", javaVersion=" + this.javaVersion + ", cpuArch=" + this.cpuArch + ", cpuCoreCount=" + this.cpuCoreCount + ", operatingSystem=" + this.operatingSystem + ", operatingSystemRelease=" + this.operatingSystemRelease + ", modules=" + this.modules + ", apolloVersion=" + this.apolloVersion + ")";
    }

    @Generated
    public static class ServerStartRequestBuilder {
        @Generated
        private String serverInstallationId;
        @Generated
        private String serverSessionId;
        @Generated
        private List<ApolloPluginDescription> plugins;
        @Generated
        private boolean onlineMode;
        @Generated
        private String platformType;
        @Generated
        private String platformSubtype;
        @Generated
        private String platformVersion;
        @Generated
        private String javaVersion;
        @Generated
        private String cpuArch;
        @Generated
        private int cpuCoreCount;
        @Generated
        private String operatingSystem;
        @Generated
        private String operatingSystemRelease;
        @Generated
        private List<String> modules;
        @Generated
        private String apolloVersion;

        @Generated
        ServerStartRequestBuilder() {
            super();
        }

        @Generated
        public ServerStartRequestBuilder serverInstallationId(String string) {
            this.serverInstallationId = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder serverSessionId(String string) {
            this.serverSessionId = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder plugins(List<ApolloPluginDescription> list) {
            this.plugins = list;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder onlineMode(boolean bl) {
            this.onlineMode = bl;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder platformType(String string) {
            this.platformType = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder platformSubtype(String string) {
            this.platformSubtype = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder platformVersion(String string) {
            this.platformVersion = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder javaVersion(String string) {
            this.javaVersion = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder cpuArch(String string) {
            this.cpuArch = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder cpuCoreCount(int n) {
            this.cpuCoreCount = n;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder operatingSystem(String string) {
            this.operatingSystem = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder operatingSystemRelease(String string) {
            this.operatingSystemRelease = string;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder modules(List<String> list) {
            this.modules = list;
            return this;
        }

        @Generated
        public ServerStartRequestBuilder apolloVersion(String string) {
            this.apolloVersion = string;
            return this;
        }

        @Generated
        public ServerStartRequest build() {
            return new ServerStartRequest(this.serverInstallationId, this.serverSessionId, this.plugins, this.onlineMode, this.platformType, this.platformSubtype, this.platformVersion, this.javaVersion, this.cpuArch, this.cpuCoreCount, this.operatingSystem, this.operatingSystemRelease, this.modules, this.apolloVersion);
        }

        @Generated
        public String toString() {
            return "ServerStartRequest.ServerStartRequestBuilder(serverInstallationId=" + this.serverInstallationId + ", serverSessionId=" + this.serverSessionId + ", plugins=" + this.plugins + ", onlineMode=" + this.onlineMode + ", platformType=" + this.platformType + ", platformSubtype=" + this.platformSubtype + ", platformVersion=" + this.platformVersion + ", javaVersion=" + this.javaVersion + ", cpuArch=" + this.cpuArch + ", cpuCoreCount=" + this.cpuCoreCount + ", operatingSystem=" + this.operatingSystem + ", operatingSystemRelease=" + this.operatingSystemRelease + ", modules=" + this.modules + ", apolloVersion=" + this.apolloVersion + ")";
        }
    }
}

