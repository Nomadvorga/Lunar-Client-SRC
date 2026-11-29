/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.transfer.v1.PingRequestOrBuilder;
import com.lunarclient.apollo.transfer.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PingRequest
extends GeneratedMessageV3
implements PingRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private ByteString requestId_ = ByteString.EMPTY;
    public static final int SERVER_IPS_FIELD_NUMBER = 2;
    private LazyStringArrayList serverIps_ = LazyStringArrayList.emptyList();
    private byte memoizedIsInitialized = (byte)-1;
    private static final PingRequest DEFAULT_INSTANCE = new PingRequest();
    private static final Parser<PingRequest> PARSER = new AbstractParser<PingRequest>(){

        @Override
        public PingRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PingRequest.newBuilder();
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

    private PingRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PingRequest() {
        super();
        this.requestId_ = ByteString.EMPTY;
        this.serverIps_ = LazyStringArrayList.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PingRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(PingRequest.class, Builder.class);
    }

    @Override
    public ByteString getRequestId() {
        return this.requestId_;
    }

    public ProtocolStringList getServerIpsList() {
        return this.serverIps_;
    }

    @Override
    public int getServerIpsCount() {
        return this.serverIps_.size();
    }

    @Override
    public String getServerIps(int n) {
        return this.serverIps_.get(n);
    }

    @Override
    public ByteString getServerIpsBytes(int n) {
        return this.serverIps_.getByteString(n);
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
        if (!this.requestId_.isEmpty()) {
            codedOutputStream.writeBytes(1, this.requestId_);
        }
        for (int i = 0; i < this.serverIps_.size(); ++i) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.serverIps_.getRaw(i));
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
        if (!this.requestId_.isEmpty()) {
            n += CodedOutputStream.computeBytesSize(1, this.requestId_);
        }
        int n2 = 0;
        for (int i = 0; i < this.serverIps_.size(); ++i) {
            n2 += PingRequest.computeStringSizeNoTag(this.serverIps_.getRaw(i));
        }
        n += n2;
        n += 1 * this.getServerIpsList().size();
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PingRequest)) {
            return super.equals(object);
        }
        PingRequest pingRequest = (PingRequest)object;
        if (!this.getRequestId().equals(pingRequest.getRequestId())) {
            return false;
        }
        if (!this.getServerIpsList().equals(pingRequest.getServerIpsList())) {
            return false;
        }
        return this.getUnknownFields().equals(pingRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PingRequest.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getRequestId().hashCode();
        if (this.getServerIpsCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getServerIpsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PingRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PingRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PingRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PingRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PingRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PingRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PingRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PingRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PingRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PingRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PingRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PingRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return PingRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(PingRequest pingRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(pingRequest);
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

    public static PingRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PingRequest> parser() {
        return PARSER;
    }

    public Parser<PingRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public PingRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PingRequestOrBuilder {
        private int bitField0_;
        private ByteString requestId_ = ByteString.EMPTY;
        private LazyStringArrayList serverIps_ = LazyStringArrayList.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(PingRequest.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.requestId_ = ByteString.EMPTY;
            this.serverIps_ = LazyStringArrayList.emptyList();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_PingRequest_descriptor;
        }

        @Override
        public PingRequest getDefaultInstanceForType() {
            return PingRequest.getDefaultInstance();
        }

        @Override
        public PingRequest build() {
            PingRequest pingRequest = this.buildPartial();
            if (!pingRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(pingRequest);
            }
            return pingRequest;
        }

        @Override
        public PingRequest buildPartial() {
            PingRequest pingRequest = new PingRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(pingRequest);
            }
            this.onBuilt();
            return pingRequest;
        }

        private void buildPartial0(PingRequest pingRequest) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                pingRequest.requestId_ = this.requestId_;
            }
            if ((n & 2) != 0) {
                this.serverIps_.makeImmutable();
                pingRequest.serverIps_ = this.serverIps_;
            }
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
            if (message instanceof PingRequest) {
                return this.mergeFrom((PingRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PingRequest pingRequest) {
            if (pingRequest == PingRequest.getDefaultInstance()) {
                return this;
            }
            if (pingRequest.getRequestId() != ByteString.EMPTY) {
                this.setRequestId(pingRequest.getRequestId());
            }
            if (!pingRequest.serverIps_.isEmpty()) {
                if (this.serverIps_.isEmpty()) {
                    this.serverIps_ = pingRequest.serverIps_;
                    this.bitField0_ |= 2;
                } else {
                    this.ensureServerIpsIsMutable();
                    this.serverIps_.addAll(pingRequest.serverIps_);
                }
                this.onChanged();
            }
            this.mergeUnknownFields(pingRequest.getUnknownFields());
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
                block10: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block10;
                        }
                        case 10: {
                            this.requestId_ = codedInputStream.readBytes();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            String string = codedInputStream.readStringRequireUtf8();
                            this.ensureServerIpsIsMutable();
                            this.serverIps_.add(string);
                            continue block10;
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
        public ByteString getRequestId() {
            return this.requestId_;
        }

        public Builder setRequestId(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            this.requestId_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearRequestId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.requestId_ = PingRequest.getDefaultInstance().getRequestId();
            this.onChanged();
            return this;
        }

        private void ensureServerIpsIsMutable() {
            if (!this.serverIps_.isModifiable()) {
                this.serverIps_ = new LazyStringArrayList(this.serverIps_);
            }
            this.bitField0_ |= 2;
        }

        public ProtocolStringList getServerIpsList() {
            this.serverIps_.makeImmutable();
            return this.serverIps_;
        }

        @Override
        public int getServerIpsCount() {
            return this.serverIps_.size();
        }

        @Override
        public String getServerIps(int n) {
            return this.serverIps_.get(n);
        }

        @Override
        public ByteString getServerIpsBytes(int n) {
            return this.serverIps_.getByteString(n);
        }

        public Builder setServerIps(int n, String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureServerIpsIsMutable();
            this.serverIps_.set(n, string);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addServerIps(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureServerIpsIsMutable();
            this.serverIps_.add(string);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addAllServerIps(Iterable<String> iterable) {
            this.ensureServerIpsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.serverIps_);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearServerIps() {
            this.serverIps_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder addServerIpsBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PingRequest.checkByteStringIsUtf8(byteString);
            this.ensureServerIpsIsMutable();
            this.serverIps_.add(byteString);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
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

