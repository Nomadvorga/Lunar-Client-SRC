/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.roundtrip.pagination;

import com.lunarclient.apollo.roundtrip.ApolloResponse;
import java.util.List;
import java.util.UUID;
import lombok.Generated;

public abstract class ApolloPaginatedResponse<T>
extends ApolloResponse {
    int page;
    int totalPages;
    List<T> elements;

    public boolean isLastPage() {
        return this.page == this.totalPages - 1;
    }

    public abstract ApolloPaginatedResponse<T> combine(UUID var1, List<T> var2);

    @Generated
    protected ApolloPaginatedResponse(ApolloPaginatedResponseBuilder<T, ?, ?> apolloPaginatedResponseBuilder) {
        super(apolloPaginatedResponseBuilder);
        this.page = ((ApolloPaginatedResponseBuilder)apolloPaginatedResponseBuilder).page;
        this.totalPages = ((ApolloPaginatedResponseBuilder)apolloPaginatedResponseBuilder).totalPages;
        this.elements = ((ApolloPaginatedResponseBuilder)apolloPaginatedResponseBuilder).elements;
    }

    @Generated
    public List<T> getElements() {
        return this.elements;
    }

    @Generated
    protected int getPage() {
        return this.page;
    }

    @Generated
    protected int getTotalPages() {
        return this.totalPages;
    }

    @Generated
    public static abstract class ApolloPaginatedResponseBuilder<T, C extends ApolloPaginatedResponse<T>, B extends ApolloPaginatedResponseBuilder<T, C, B>>
    extends ApolloResponse.ApolloResponseBuilder<C, B> {
        @Generated
        private int page;
        @Generated
        private int totalPages;
        @Generated
        private List<T> elements;

        public ApolloPaginatedResponseBuilder() {
            super();
        }

        @Generated
        public B page(int n) {
            this.page = n;
            return (B)this.self();
        }

        @Generated
        public B totalPages(int n) {
            this.totalPages = n;
            return (B)this.self();
        }

        @Generated
        public B elements(List<T> list) {
            this.elements = list;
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
            return "ApolloPaginatedResponse.ApolloPaginatedResponseBuilder(super=" + super.toString() + ", page=" + this.page + ", totalPages=" + this.totalPages + ", elements=" + this.elements + ")";
        }

        @Override
        @Generated
        public ApolloResponse build() {
            return this.build();
        }

        @Override
        @Generated
        protected ApolloResponse.ApolloResponseBuilder self() {
            return this.self();
        }
    }
}

