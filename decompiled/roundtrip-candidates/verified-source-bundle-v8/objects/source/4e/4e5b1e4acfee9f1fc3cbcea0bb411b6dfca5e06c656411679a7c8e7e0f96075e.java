/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.transfer;

import com.lunarclient.apollo.roundtrip.ApolloResponse;
import java.util.List;
import lombok.Generated;
import org.jetbrains.annotations.Range;

public final class PingResponse
extends ApolloResponse {
    List<PingData> data;

    @Generated
    protected PingResponse(PingResponseBuilder<?, ?> pingResponseBuilder) {
        super(pingResponseBuilder);
        this.data = ((PingResponseBuilder)pingResponseBuilder).data;
    }

    @Generated
    public static PingResponseBuilder<?, ?> builder() {
        return new PingResponseBuilderImpl();
    }

    @Generated
    public List<PingData> getData() {
        return this.data;
    }

    @Generated
    private static final class PingResponseBuilderImpl
    extends PingResponseBuilder<PingResponse, PingResponseBuilderImpl> {
        @Generated
        private PingResponseBuilderImpl() {
            super();
        }

        @Override
        @Generated
        protected PingResponseBuilderImpl self() {
            return this;
        }

        @Override
        @Generated
        public PingResponse build() {
            return new PingResponse(this);
        }
    }

    @Generated
    public static abstract class PingResponseBuilder<C extends PingResponse, B extends PingResponseBuilder<C, B>>
    extends ApolloResponse.ApolloResponseBuilder<C, B> {
        @Generated
        private List<PingData> data;

        public PingResponseBuilder() {
            super();
        }

        @Generated
        public B data(List<PingData> list) {
            this.data = list;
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
            return "PingResponse.PingResponseBuilder(super=" + super.toString() + ", data=" + this.data + ")";
        }
    }

    public static class PingData {
        String serverIp;
        Status status;
        @Range(from=0L, to=0x7FFFFFFFL) int pingMillis;

        @Generated
        PingData(String string, Status status, int n) {
            super();
            this.serverIp = string;
            this.status = status;
            this.pingMillis = n;
        }

        @Generated
        public static PingDataBuilder builder() {
            return new PingDataBuilder();
        }

        @Generated
        public String getServerIp() {
            return this.serverIp;
        }

        @Generated
        public Status getStatus() {
            return this.status;
        }

        @Generated
        public int getPingMillis() {
            return this.pingMillis;
        }

        @Generated
        public static class PingDataBuilder {
            @Generated
            private String serverIp;
            @Generated
            private Status status;
            @Generated
            private int pingMillis;

            @Generated
            PingDataBuilder() {
                super();
            }

            @Generated
            public PingDataBuilder serverIp(String string) {
                this.serverIp = string;
                return this;
            }

            @Generated
            public PingDataBuilder status(Status status) {
                this.status = status;
                return this;
            }

            @Generated
            public PingDataBuilder pingMillis(int n) {
                this.pingMillis = n;
                return this;
            }

            @Generated
            public PingData build() {
                return new PingData(this.serverIp, this.status, this.pingMillis);
            }

            @Generated
            public String toString() {
                return "PingResponse.PingData.PingDataBuilder(serverIp=" + this.serverIp + ", status=" + (Object)((Object)this.status) + ", pingMillis=" + this.pingMillis + ")";
            }
        }

        public static enum Status {
            SUCCESS,
            TIMED_OUT;


            private Status() {
            }

            static {
            }
        }
    }
}

