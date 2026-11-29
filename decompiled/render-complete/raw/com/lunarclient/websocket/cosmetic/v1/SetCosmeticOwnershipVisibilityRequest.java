/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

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
import com.lunarclient.websocket.cosmetic.v1.CosmeticOwnershipVisibility;
import com.lunarclient.websocket.cosmetic.v1.ServiceProto;
import com.lunarclient.websocket.cosmetic.v1.SetCosmeticOwnershipVisibilityRequestOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class SetCosmeticOwnershipVisibilityRequest
extends GeneratedMessageV3
implements SetCosmeticOwnershipVisibilityRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int VISIBILITY_FIELD_NUMBER = 1;
    private int visibility_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final SetCosmeticOwnershipVisibilityRequest DEFAULT_INSTANCE = new SetCosmeticOwnershipVisibilityRequest();
    private static final Parser<SetCosmeticOwnershipVisibilityRequest> PARSER = new AbstractParser<SetCosmeticOwnershipVisibilityRequest>(){

        @Override
        public SetCosmeticOwnershipVisibilityRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = SetCosmeticOwnershipVisibilityRequest.newBuilder();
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

    private SetCosmeticOwnershipVisibilityRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private SetCosmeticOwnershipVisibilityRequest() {
        super();
        this.visibility_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new SetCosmeticOwnershipVisibilityRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_SetCosmeticOwnershipVisibilityRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_SetCosmeticOwnershipVisibilityRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(SetCosmeticOwnershipVisibilityRequest.class, Builder.class);
    }

    @Override
    public int getVisibilityValue() {
        return this.visibility_;
    }

    @Override
    public CosmeticOwnershipVisibility getVisibility() {
        CosmeticOwnershipVisibility cosmeticOwnershipVisibility = CosmeticOwnershipVisibility.forNumber(this.visibility_);
        return cosmeticOwnershipVisibility == null ? CosmeticOwnershipVisibility.UNRECOGNIZED : cosmeticOwnershipVisibility;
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
        if (this.visibility_ != CosmeticOwnershipVisibility.COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.visibility_);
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
        if (this.visibility_ != CosmeticOwnershipVisibility.COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.visibility_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SetCosmeticOwnershipVisibilityRequest)) {
            return super.equals(object);
        }
        SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest = (SetCosmeticOwnershipVisibilityRequest)object;
        if (this.visibility_ != setCosmeticOwnershipVisibilityRequest.visibility_) {
            return false;
        }
        return this.getUnknownFields().equals(setCosmeticOwnershipVisibilityRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + SetCosmeticOwnershipVisibilityRequest.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.visibility_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static SetCosmeticOwnershipVisibilityRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return SetCosmeticOwnershipVisibilityRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setCosmeticOwnershipVisibilityRequest);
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

    public static SetCosmeticOwnershipVisibilityRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<SetCosmeticOwnershipVisibilityRequest> parser() {
        return PARSER;
    }

    public Parser<SetCosmeticOwnershipVisibilityRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public SetCosmeticOwnershipVisibilityRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements SetCosmeticOwnershipVisibilityRequestOrBuilder {
        private int bitField0_;
        private int visibility_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_SetCosmeticOwnershipVisibilityRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_SetCosmeticOwnershipVisibilityRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(SetCosmeticOwnershipVisibilityRequest.class, Builder.class);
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
            this.visibility_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v1_SetCosmeticOwnershipVisibilityRequest_descriptor;
        }

        @Override
        public SetCosmeticOwnershipVisibilityRequest getDefaultInstanceForType() {
            return SetCosmeticOwnershipVisibilityRequest.getDefaultInstance();
        }

        @Override
        public SetCosmeticOwnershipVisibilityRequest build() {
            SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest = this.buildPartial();
            if (!setCosmeticOwnershipVisibilityRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(setCosmeticOwnershipVisibilityRequest);
            }
            return setCosmeticOwnershipVisibilityRequest;
        }

        @Override
        public SetCosmeticOwnershipVisibilityRequest buildPartial() {
            SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest = new SetCosmeticOwnershipVisibilityRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(setCosmeticOwnershipVisibilityRequest);
            }
            this.onBuilt();
            return setCosmeticOwnershipVisibilityRequest;
        }

        private void buildPartial0(SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                setCosmeticOwnershipVisibilityRequest.visibility_ = this.visibility_;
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
            if (message instanceof SetCosmeticOwnershipVisibilityRequest) {
                return this.mergeFrom((SetCosmeticOwnershipVisibilityRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest) {
            if (setCosmeticOwnershipVisibilityRequest == SetCosmeticOwnershipVisibilityRequest.getDefaultInstance()) {
                return this;
            }
            if (setCosmeticOwnershipVisibilityRequest.visibility_ != 0) {
                this.setVisibilityValue(setCosmeticOwnershipVisibilityRequest.getVisibilityValue());
            }
            this.mergeUnknownFields(setCosmeticOwnershipVisibilityRequest.getUnknownFields());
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
                            this.visibility_ = codedInputStream.readEnum();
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
        public int getVisibilityValue() {
            return this.visibility_;
        }

        public Builder setVisibilityValue(int n) {
            this.visibility_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public CosmeticOwnershipVisibility getVisibility() {
            CosmeticOwnershipVisibility cosmeticOwnershipVisibility = CosmeticOwnershipVisibility.forNumber(this.visibility_);
            return cosmeticOwnershipVisibility == null ? CosmeticOwnershipVisibility.UNRECOGNIZED : cosmeticOwnershipVisibility;
        }

        public Builder setVisibility(CosmeticOwnershipVisibility cosmeticOwnershipVisibility) {
            if (cosmeticOwnershipVisibility == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.visibility_ = cosmeticOwnershipVisibility.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearVisibility() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.visibility_ = 0;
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

