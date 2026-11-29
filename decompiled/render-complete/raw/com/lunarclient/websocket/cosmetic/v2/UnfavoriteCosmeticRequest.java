/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
import com.lunarclient.websocket.cosmetic.v2.UnfavoriteCosmeticRequestOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UnfavoriteCosmeticRequest
extends GeneratedMessageV3
implements UnfavoriteCosmeticRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int COSMETIC_ID_FIELD_NUMBER = 1;
    private int cosmeticId_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final UnfavoriteCosmeticRequest DEFAULT_INSTANCE = new UnfavoriteCosmeticRequest();
    private static final Parser<UnfavoriteCosmeticRequest> PARSER = new AbstractParser<UnfavoriteCosmeticRequest>(){

        @Override
        public UnfavoriteCosmeticRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UnfavoriteCosmeticRequest.newBuilder();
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

    private UnfavoriteCosmeticRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UnfavoriteCosmeticRequest() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UnfavoriteCosmeticRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UnfavoriteCosmeticRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UnfavoriteCosmeticRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UnfavoriteCosmeticRequest.class, Builder.class);
    }

    @Override
    public int getCosmeticId() {
        return this.cosmeticId_;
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
        if (this.cosmeticId_ != 0) {
            codedOutputStream.writeInt32(1, this.cosmeticId_);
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
        if (this.cosmeticId_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.cosmeticId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UnfavoriteCosmeticRequest)) {
            return super.equals(object);
        }
        UnfavoriteCosmeticRequest unfavoriteCosmeticRequest = (UnfavoriteCosmeticRequest)object;
        if (this.getCosmeticId() != unfavoriteCosmeticRequest.getCosmeticId()) {
            return false;
        }
        return this.getUnknownFields().equals(unfavoriteCosmeticRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UnfavoriteCosmeticRequest.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getCosmeticId();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UnfavoriteCosmeticRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UnfavoriteCosmeticRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UnfavoriteCosmeticRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UnfavoriteCosmeticRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UnfavoriteCosmeticRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UnfavoriteCosmeticRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UnfavoriteCosmeticRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UnfavoriteCosmeticRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UnfavoriteCosmeticRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UnfavoriteCosmeticRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UnfavoriteCosmeticRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UnfavoriteCosmeticRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return UnfavoriteCosmeticRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(UnfavoriteCosmeticRequest unfavoriteCosmeticRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(unfavoriteCosmeticRequest);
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

    public static UnfavoriteCosmeticRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UnfavoriteCosmeticRequest> parser() {
        return PARSER;
    }

    public Parser<UnfavoriteCosmeticRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public UnfavoriteCosmeticRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UnfavoriteCosmeticRequestOrBuilder {
        private int bitField0_;
        private int cosmeticId_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UnfavoriteCosmeticRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UnfavoriteCosmeticRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UnfavoriteCosmeticRequest.class, Builder.class);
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
            this.cosmeticId_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UnfavoriteCosmeticRequest_descriptor;
        }

        @Override
        public UnfavoriteCosmeticRequest getDefaultInstanceForType() {
            return UnfavoriteCosmeticRequest.getDefaultInstance();
        }

        @Override
        public UnfavoriteCosmeticRequest build() {
            UnfavoriteCosmeticRequest unfavoriteCosmeticRequest = this.buildPartial();
            if (!unfavoriteCosmeticRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(unfavoriteCosmeticRequest);
            }
            return unfavoriteCosmeticRequest;
        }

        @Override
        public UnfavoriteCosmeticRequest buildPartial() {
            UnfavoriteCosmeticRequest unfavoriteCosmeticRequest = new UnfavoriteCosmeticRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(unfavoriteCosmeticRequest);
            }
            this.onBuilt();
            return unfavoriteCosmeticRequest;
        }

        private void buildPartial0(UnfavoriteCosmeticRequest unfavoriteCosmeticRequest) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                unfavoriteCosmeticRequest.cosmeticId_ = this.cosmeticId_;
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
            if (message instanceof UnfavoriteCosmeticRequest) {
                return this.mergeFrom((UnfavoriteCosmeticRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UnfavoriteCosmeticRequest unfavoriteCosmeticRequest) {
            if (unfavoriteCosmeticRequest == UnfavoriteCosmeticRequest.getDefaultInstance()) {
                return this;
            }
            if (unfavoriteCosmeticRequest.getCosmeticId() != 0) {
                this.setCosmeticId(unfavoriteCosmeticRequest.getCosmeticId());
            }
            this.mergeUnknownFields(unfavoriteCosmeticRequest.getUnknownFields());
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
                        case 8: {
                            this.cosmeticId_ = codedInputStream.readInt32();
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
        public int getCosmeticId() {
            return this.cosmeticId_;
        }

        public Builder setCosmeticId(int n) {
            this.cosmeticId_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearCosmeticId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.cosmeticId_ = 0;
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

