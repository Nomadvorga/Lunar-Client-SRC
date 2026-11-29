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
import com.lunarclient.apollo.api.response.VersionResponse;
import lombok.Generated;

public final class VersionRequest
implements ApiRequest<VersionResponse> {
    @Override
    public ApiServiceType getService() {
        return ApiServiceType.API;
    }

    @Override
    public ApiRequestType getType() {
        return ApiRequestType.GET;
    }

    @Override
    public String getRoute() {
        return "updates";
    }

    @Generated
    VersionRequest() {
        super();
    }

    @Generated
    public static VersionRequestBuilder builder() {
        return new VersionRequestBuilder();
    }

    @Generated
    public String toString() {
        return "VersionRequest()";
    }

    @Generated
    public static class VersionRequestBuilder {
        @Generated
        VersionRequestBuilder() {
            super();
        }

        @Generated
        public VersionRequest build() {
            return new VersionRequest();
        }

        @Generated
        public String toString() {
            return "VersionRequest.VersionRequestBuilder()";
        }
    }
}

