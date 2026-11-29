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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.Struct;
import com.google.protobuf.StructOrBuilder;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.cosmetic.v1.CommonProto;
import com.lunarclient.websocket.cosmetic.v1.EquippedCosmeticOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class EquippedCosmetic
extends GeneratedMessageV3
implements EquippedCosmeticOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int COSMETIC_ID_FIELD_NUMBER = 1;
    private int cosmeticId_ = 0;
    public static final int METADATA_FIELD_NUMBER = 2;
    private Struct metadata_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final EquippedCosmetic DEFAULT_INSTANCE = new EquippedCosmetic();
    private static final Parser<EquippedCosmetic> PARSER = new AbstractParser<EquippedCosmetic>(){

        @Override
        public EquippedCosmetic parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EquippedCosmetic.newBuilder();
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

    private EquippedCosmetic(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EquippedCosmetic() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EquippedCosmetic();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_fieldAccessorTable.ensureFieldAccessorsInitialized(EquippedCosmetic.class, Builder.class);
    }

    @Override
    public int getCosmeticId() {
        return this.cosmeticId_;
    }

    @Override
    public boolean hasMetadata() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Struct getMetadata() {
        return this.metadata_ == null ? Struct.getDefaultInstance() : this.metadata_;
    }

    @Override
    public StructOrBuilder getMetadataOrBuilder() {
        return this.metadata_ == null ? Struct.getDefaultInstance() : this.metadata_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getMetadata());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getMetadata());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EquippedCosmetic)) {
            return super.equals(object);
        }
        EquippedCosmetic equippedCosmetic = (EquippedCosmetic)object;
        if (this.getCosmeticId() != equippedCosmetic.getCosmeticId()) {
            return false;
        }
        if (this.hasMetadata() != equippedCosmetic.hasMetadata()) {
            return false;
        }
        if (this.hasMetadata() && !this.getMetadata().equals(equippedCosmetic.getMetadata())) {
            return false;
        }
        return this.getUnknownFields().equals(equippedCosmetic.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EquippedCosmetic.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getCosmeticId();
        if (this.hasMetadata()) {
            n = 37 * n + 2;
            n = 53 * n + this.getMetadata().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EquippedCosmetic parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EquippedCosmetic parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EquippedCosmetic parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EquippedCosmetic parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EquippedCosmetic parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EquippedCosmetic parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EquippedCosmetic parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EquippedCosmetic parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EquippedCosmetic parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EquippedCosmetic parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EquippedCosmetic parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EquippedCosmetic parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return EquippedCosmetic.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(EquippedCosmetic equippedCosmetic) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(equippedCosmetic);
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

    public static EquippedCosmetic getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EquippedCosmetic> parser() {
        return PARSER;
    }

    public Parser<EquippedCosmetic> getParserForType() {
        return PARSER;
    }

    @Override
    public EquippedCosmetic getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EquippedCosmeticOrBuilder {
        private int bitField0_;
        private int cosmeticId_;
        private Struct metadata_;
        private SingleFieldBuilderV3<Struct, Struct.Builder, StructOrBuilder> metadataBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_fieldAccessorTable.ensureFieldAccessorsInitialized(EquippedCosmetic.class, Builder.class);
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
                this.getMetadataFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.cosmeticId_ = 0;
            this.metadata_ = null;
            if (this.metadataBuilder_ != null) {
                this.metadataBuilder_.dispose();
                this.metadataBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v1_EquippedCosmetic_descriptor;
        }

        @Override
        public EquippedCosmetic getDefaultInstanceForType() {
            return EquippedCosmetic.getDefaultInstance();
        }

        @Override
        public EquippedCosmetic build() {
            EquippedCosmetic equippedCosmetic = this.buildPartial();
            if (!equippedCosmetic.isInitialized()) {
                throw Builder.newUninitializedMessageException(equippedCosmetic);
            }
            return equippedCosmetic;
        }

        @Override
        public EquippedCosmetic buildPartial() {
            EquippedCosmetic equippedCosmetic = new EquippedCosmetic(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(equippedCosmetic);
            }
            this.onBuilt();
            return equippedCosmetic;
        }

        private void buildPartial0(EquippedCosmetic equippedCosmetic) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                equippedCosmetic.cosmeticId_ = this.cosmeticId_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                equippedCosmetic.metadata_ = this.metadataBuilder_ == null ? this.metadata_ : this.metadataBuilder_.build();
                n2 |= 1;
            }
            EquippedCosmetic equippedCosmetic2 = equippedCosmetic;
            equippedCosmetic2.bitField0_ = equippedCosmetic2.bitField0_ | n2;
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
            if (message instanceof EquippedCosmetic) {
                return this.mergeFrom((EquippedCosmetic)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EquippedCosmetic equippedCosmetic) {
            if (equippedCosmetic == EquippedCosmetic.getDefaultInstance()) {
                return this;
            }
            if (equippedCosmetic.getCosmeticId() != 0) {
                this.setCosmeticId(equippedCosmetic.getCosmeticId());
            }
            if (equippedCosmetic.hasMetadata()) {
                this.mergeMetadata(equippedCosmetic.getMetadata());
            }
            this.mergeUnknownFields(equippedCosmetic.getUnknownFields());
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
                        case 8: {
                            this.cosmeticId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getMetadataFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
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
        public boolean hasMetadata() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Struct getMetadata() {
            if (this.metadataBuilder_ == null) {
                return this.metadata_ == null ? Struct.getDefaultInstance() : this.metadata_;
            }
            return this.metadataBuilder_.getMessage();
        }

        public Builder setMetadata(Struct struct) {
            if (this.metadataBuilder_ == null) {
                if (struct == null) {
                    throw new NullPointerException();
                }
                this.metadata_ = struct;
            } else {
                this.metadataBuilder_.setMessage(struct);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setMetadata(Struct.Builder builder) {
            if (this.metadataBuilder_ == null) {
                this.metadata_ = builder.build();
            } else {
                this.metadataBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeMetadata(Struct struct) {
            if (this.metadataBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.metadata_ != null && this.metadata_ != Struct.getDefaultInstance()) {
                    this.getMetadataBuilder().mergeFrom(struct);
                } else {
                    this.metadata_ = struct;
                }
            } else {
                this.metadataBuilder_.mergeFrom(struct);
            }
            if (this.metadata_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearMetadata() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.metadata_ = null;
            if (this.metadataBuilder_ != null) {
                this.metadataBuilder_.dispose();
                this.metadataBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Struct.Builder getMetadataBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getMetadataFieldBuilder().getBuilder();
        }

        @Override
        public StructOrBuilder getMetadataOrBuilder() {
            if (this.metadataBuilder_ != null) {
                return this.metadataBuilder_.getMessageOrBuilder();
            }
            return this.metadata_ == null ? Struct.getDefaultInstance() : this.metadata_;
        }

        private SingleFieldBuilderV3<Struct, Struct.Builder, StructOrBuilder> getMetadataFieldBuilder() {
            if (this.metadataBuilder_ == null) {
                this.metadataBuilder_ = new SingleFieldBuilderV3(this.getMetadata(), this.getParentForChildren(), this.isClean());
                this.metadata_ = null;
            }
            return this.metadataBuilder_;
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

