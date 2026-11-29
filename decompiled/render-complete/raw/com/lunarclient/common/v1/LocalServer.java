/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.LocalServerOrBuilder;
import com.lunarclient.common.v1.LocationProto;
import com.lunarclient.common.v1.ServerRichStatus;
import com.lunarclient.common.v1.ServerRichStatusOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class LocalServer
extends GeneratedMessageV3
implements LocalServerOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int RICH_STATUS_FIELD_NUMBER = 1;
    private ServerRichStatus richStatus_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final LocalServer DEFAULT_INSTANCE = new LocalServer();
    private static final Parser<LocalServer> PARSER = new AbstractParser<LocalServer>(){

        @Override
        public LocalServer parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = LocalServer.newBuilder();
            try {
                builder.mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.buildPartial());
            }
            return builder.buildPartial();
        }
    };

    private LocalServer(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private LocalServer() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new LocalServer();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return LocationProto.internal_static_lunarclient_common_v1_LocalServer_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return LocationProto.internal_static_lunarclient_common_v1_LocalServer_fieldAccessorTable.ensureFieldAccessorsInitialized(LocalServer.class, Builder.class);
    }

    @Override
    public boolean hasRichStatus() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public ServerRichStatus getRichStatus() {
        return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
    }

    @Override
    public ServerRichStatusOrBuilder getRichStatusOrBuilder() {
        return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
    }

    @Override
    public final boolean isInitialized() {
        byte by = this.memoizedIsInitialized;
        if (by == 1) {
            return true;
        }
        if (by == 0) {
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    @Override
    public void writeTo(CodedOutputStream codedOutputStream) {
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getRichStatus());
        }
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n = this.memoizedSize;
        if (n != -1) {
            return n;
        }
        n = 0;
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(1, this.getRichStatus());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LocalServer)) {
            return super.equals(object);
        }
        LocalServer localServer = (LocalServer)object;
        if (this.hasRichStatus() != localServer.hasRichStatus()) {
            return false;
        }
        if (this.hasRichStatus() && !this.getRichStatus().equals(localServer.getRichStatus())) {
            return false;
        }
        return this.getUnknownFields().equals(localServer.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + LocalServer.getDescriptor().hashCode();
        if (this.hasRichStatus()) {
            n = 37 * n + 1;
            n = 53 * n + this.getRichStatus().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static LocalServer parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static LocalServer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LocalServer parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static LocalServer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static LocalServer parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static LocalServer parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static LocalServer parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LocalServer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LocalServer parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LocalServer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LocalServer parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LocalServer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return LocalServer.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(LocalServer localServer) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(localServer);
    }

    @Override
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static LocalServer getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<LocalServer> parser() {
        return PARSER;
    }

    public Parser<LocalServer> getParserForType() {
        return PARSER;
    }

    @Override
    public LocalServer getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LocalServerOrBuilder {
        private int bitField0_;
        private ServerRichStatus richStatus_;
        private SingleFieldBuilderV3<ServerRichStatus, ServerRichStatus.Builder, ServerRichStatusOrBuilder> richStatusBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return LocationProto.internal_static_lunarclient_common_v1_LocalServer_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LocationProto.internal_static_lunarclient_common_v1_LocalServer_fieldAccessorTable.ensureFieldAccessorsInitialized(LocalServer.class, Builder.class);
        }

        private Builder() {
            super();
            this.maybeForceBuilderInitialization();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (alwaysUseFieldBuilders) {
                this.getRichStatusFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.richStatus_ = null;
            if (this.richStatusBuilder_ != null) {
                this.richStatusBuilder_.dispose();
                this.richStatusBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return LocationProto.internal_static_lunarclient_common_v1_LocalServer_descriptor;
        }

        @Override
        public LocalServer getDefaultInstanceForType() {
            return LocalServer.getDefaultInstance();
        }

        @Override
        public LocalServer build() {
            LocalServer localServer = this.buildPartial();
            if (!localServer.isInitialized()) {
                throw Builder.newUninitializedMessageException(localServer);
            }
            return localServer;
        }

        @Override
        public LocalServer buildPartial() {
            LocalServer localServer = new LocalServer(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(localServer);
            }
            this.onBuilt();
            return localServer;
        }

        private void buildPartial0(LocalServer localServer) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                localServer.richStatus_ = this.richStatusBuilder_ == null ? this.richStatus_ : this.richStatusBuilder_.build();
                n2 |= 1;
            }
            LocalServer localServer2 = localServer;
            localServer2.bitField0_ = localServer2.bitField0_ | n2;
        }

        @Override
        public Builder clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder mergeFrom(Message message) {
            if (message instanceof LocalServer) {
                return this.mergeFrom((LocalServer)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(LocalServer localServer) {
            if (localServer == LocalServer.getDefaultInstance()) {
                return this;
            }
            if (localServer.hasRichStatus()) {
                this.mergeRichStatus(localServer.getRichStatus());
            }
            this.mergeUnknownFields(localServer.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block9: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block9;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getRichStatusFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block9;
                        }
                    }
                    if (super.parseUnknownField(codedInputStream, extensionRegistryLite, n)) continue;
                    bl = true;
                }
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.unwrapIOException();
            }
            finally {
                this.onChanged();
            }
            return this;
        }

        @Override
        public boolean hasRichStatus() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public ServerRichStatus getRichStatus() {
            if (this.richStatusBuilder_ == null) {
                return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
            }
            return this.richStatusBuilder_.getMessage();
        }

        public Builder setRichStatus(ServerRichStatus serverRichStatus) {
            if (this.richStatusBuilder_ == null) {
                if (serverRichStatus == null) {
                    throw new NullPointerException();
                }
                this.richStatus_ = serverRichStatus;
            } else {
                this.richStatusBuilder_.setMessage(serverRichStatus);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setRichStatus(ServerRichStatus.Builder builder) {
            if (this.richStatusBuilder_ == null) {
                this.richStatus_ = builder.build();
            } else {
                this.richStatusBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeRichStatus(ServerRichStatus serverRichStatus) {
            if (this.richStatusBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.richStatus_ != null && this.richStatus_ != ServerRichStatus.getDefaultInstance()) {
                    this.getRichStatusBuilder().mergeFrom(serverRichStatus);
                } else {
                    this.richStatus_ = serverRichStatus;
                }
            } else {
                this.richStatusBuilder_.mergeFrom(serverRichStatus);
            }
            if (this.richStatus_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearRichStatus() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.richStatus_ = null;
            if (this.richStatusBuilder_ != null) {
                this.richStatusBuilder_.dispose();
                this.richStatusBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public ServerRichStatus.Builder getRichStatusBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getRichStatusFieldBuilder().getBuilder();
        }

        @Override
        public ServerRichStatusOrBuilder getRichStatusOrBuilder() {
            if (this.richStatusBuilder_ != null) {
                return this.richStatusBuilder_.getMessageOrBuilder();
            }
            return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
        }

        private SingleFieldBuilderV3<ServerRichStatus, ServerRichStatus.Builder, ServerRichStatusOrBuilder> getRichStatusFieldBuilder() {
            if (this.richStatusBuilder_ == null) {
                this.richStatusBuilder_ = new SingleFieldBuilderV3(this.getRichStatus(), this.getParentForChildren(), this.isClean());
                this.richStatus_ = null;
            }
            return this.richStatusBuilder_;
        }

        @Override
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

