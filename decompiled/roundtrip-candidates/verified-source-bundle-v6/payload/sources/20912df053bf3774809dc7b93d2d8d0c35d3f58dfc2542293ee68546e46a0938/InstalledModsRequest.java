/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.modsetting;

import com.lunarclient.apollo.module.modsetting.InstalledModsResponse;
import com.lunarclient.apollo.roundtrip.ApolloRequest;
import lombok.Generated;

public final class InstalledModsRequest
extends ApolloRequest<InstalledModsResponse> {
    @Generated
    InstalledModsRequest() {
        super();
    }

    @Generated
    public static InstalledModsRequestBuilder builder() {
        return new InstalledModsRequestBuilder();
    }

    @Generated
    public static class InstalledModsRequestBuilder {
        @Generated
        InstalledModsRequestBuilder() {
            super();
        }

        @Generated
        public InstalledModsRequest build() {
            return new InstalledModsRequest();
        }

        @Generated
        public String toString() {
            return "InstalledModsRequest.InstalledModsRequestBuilder()";
        }
    }
}

