/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.modsetting;

import com.lunarclient.apollo.client.mod.LunarClientMod;
import com.lunarclient.apollo.roundtrip.ApolloResponse;
import com.lunarclient.apollo.roundtrip.pagination.ApolloPaginatedResponse;
import java.util.List;
import java.util.UUID;
import lombok.Generated;

public final class InstalledModsResponse
extends ApolloPaginatedResponse<LunarClientMod> {
    @Override
    public ApolloPaginatedResponse<LunarClientMod> combine(UUID uUID, List<LunarClientMod> list) {
        return ((InstalledModsResponseBuilder)((InstalledModsResponseBuilder)InstalledModsResponse.builder().packetId(uUID)).elements(list)).com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse_build();
    }

    @Generated
    protected InstalledModsResponse(InstalledModsResponseBuilder<?, ?> installedModsResponseBuilder) {
        super(installedModsResponseBuilder);
    }

    @Generated
    public static InstalledModsResponseBuilder<?, ?> builder() {
        return new InstalledModsResponseBuilderImpl();
    }

    @Generated
    private static final class InstalledModsResponseBuilderImpl
    extends InstalledModsResponseBuilder<InstalledModsResponse, InstalledModsResponseBuilderImpl> {
        @Generated
        private InstalledModsResponseBuilderImpl() {
            super();
        }

        @Override
        @Generated
        protected InstalledModsResponseBuilderImpl com_lunarclient_apollo_module_modsetting_InstalledModsResponse$InstalledModsResponseBuilderImpl_self() {
            return this;
        }

        @Override
        @Generated
        public InstalledModsResponse com_lunarclient_apollo_module_modsetting_InstalledModsResponse_build() {
            return new InstalledModsResponse(this);
        }

        @Override
        @Generated
        protected InstalledModsResponseBuilder com_lunarclient_apollo_module_modsetting_InstalledModsResponse$InstalledModsResponseBuilder_self() {
            return this.com_lunarclient_apollo_module_modsetting_InstalledModsResponse$InstalledModsResponseBuilderImpl_self();
        }

        @Override
        @Generated
        public ApolloPaginatedResponse com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse_build() {
            return this.com_lunarclient_apollo_module_modsetting_InstalledModsResponse_build();
        }

        @Override
        @Generated
        protected ApolloPaginatedResponse.ApolloPaginatedResponseBuilder com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse$ApolloPaginatedResponseBuilder_self() {
            return this.com_lunarclient_apollo_module_modsetting_InstalledModsResponse$InstalledModsResponseBuilderImpl_self();
        }

        @Override
        @Generated
        public ApolloResponse com_lunarclient_apollo_roundtrip_ApolloResponse_build() {
            return this.com_lunarclient_apollo_module_modsetting_InstalledModsResponse_build();
        }

        @Override
        @Generated
        protected ApolloResponse.ApolloResponseBuilder com_lunarclient_apollo_roundtrip_ApolloResponse$ApolloResponseBuilder_self() {
            return this.com_lunarclient_apollo_module_modsetting_InstalledModsResponse$InstalledModsResponseBuilderImpl_self();
        }
    }

    @Generated
    public static abstract class InstalledModsResponseBuilder<C extends InstalledModsResponse, B extends InstalledModsResponseBuilder<C, B>>
    extends ApolloPaginatedResponse.ApolloPaginatedResponseBuilder<LunarClientMod, C, B> {
        public InstalledModsResponseBuilder() {
            super();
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
            return "InstalledModsResponse.InstalledModsResponseBuilder(super=" + super.toString() + ")";
        }

        @Override
        @Generated
        public ApolloPaginatedResponse com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse_build() {
            return this.com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse_build();
        }

        @Override
        @Generated
        protected ApolloPaginatedResponse.ApolloPaginatedResponseBuilder com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse$ApolloPaginatedResponseBuilder_self() {
            return this.com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse$ApolloPaginatedResponseBuilder_self();
        }

        @Override
        @Generated
        public ApolloResponse com_lunarclient_apollo_roundtrip_ApolloResponse_build() {
            return this.com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse_build();
        }

        @Override
        @Generated
        protected ApolloResponse.ApolloResponseBuilder com_lunarclient_apollo_roundtrip_ApolloResponse$ApolloResponseBuilder_self() {
            return this.com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse$ApolloPaginatedResponseBuilder_self();
        }
    }
}

