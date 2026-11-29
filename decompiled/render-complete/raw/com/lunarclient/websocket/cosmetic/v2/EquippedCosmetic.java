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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.Struct;
import com.google.protobuf.StructOrBuilder;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmeticOrBuilder;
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
    public static final int GECKOLIB_METADATA_FIELD_NUMBER = 2;
    private Struct geckolibMetadata_;
    public static final int CLOTH_CLOAK_FIELD_NUMBER = 3;
    private boolean clothCloak_ = false;
    public static final int SHOW_OVER_SKIN_LAYER_FIELD_NUMBER = 4;
    private boolean showOverSkinLayer_ = false;
    public static final int SHOW_OVER_HELMET_FIELD_NUMBER = 5;
    private boolean showOverHelmet_ = false;
    public static final int SHOW_OVER_CHESTPLATE_FIELD_NUMBER = 6;
    private boolean showOverChestplate_ = false;
    public static final int SHOW_OVER_LEGGINGS_FIELD_NUMBER = 7;
    private boolean showOverLeggings_ = false;
    public static final int SHOW_OVER_BOOTS_FIELD_NUMBER = 8;
    private boolean showOverBoots_ = false;
    public static final int HAT_HEIGHT_OFFSET_FIELD_NUMBER = 9;
    private float hatHeightOffset_ = 0.0f;
    public static final int FLIP_ARM_FIELD_NUMBER = 10;
    private boolean flipArm_ = false;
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
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_fieldAccessorTable.ensureFieldAccessorsInitialized(EquippedCosmetic.class, Builder.class);
    }

    @Override
    public int getCosmeticId() {
        return this.cosmeticId_;
    }

    @Override
    public boolean hasGeckolibMetadata() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Struct getGeckolibMetadata() {
        return this.geckolibMetadata_ == null ? Struct.getDefaultInstance() : this.geckolibMetadata_;
    }

    @Override
    public StructOrBuilder getGeckolibMetadataOrBuilder() {
        return this.geckolibMetadata_ == null ? Struct.getDefaultInstance() : this.geckolibMetadata_;
    }

    @Override
    public boolean getClothCloak() {
        return this.clothCloak_;
    }

    @Override
    public boolean getShowOverSkinLayer() {
        return this.showOverSkinLayer_;
    }

    @Override
    public boolean getShowOverHelmet() {
        return this.showOverHelmet_;
    }

    @Override
    public boolean getShowOverChestplate() {
        return this.showOverChestplate_;
    }

    @Override
    public boolean getShowOverLeggings() {
        return this.showOverLeggings_;
    }

    @Override
    public boolean getShowOverBoots() {
        return this.showOverBoots_;
    }

    @Override
    public float getHatHeightOffset() {
        return this.hatHeightOffset_;
    }

    @Override
    public boolean getFlipArm() {
        return this.flipArm_;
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
            codedOutputStream.writeMessage(2, this.getGeckolibMetadata());
        }
        if (this.clothCloak_) {
            codedOutputStream.writeBool(3, this.clothCloak_);
        }
        if (this.showOverSkinLayer_) {
            codedOutputStream.writeBool(4, this.showOverSkinLayer_);
        }
        if (this.showOverHelmet_) {
            codedOutputStream.writeBool(5, this.showOverHelmet_);
        }
        if (this.showOverChestplate_) {
            codedOutputStream.writeBool(6, this.showOverChestplate_);
        }
        if (this.showOverLeggings_) {
            codedOutputStream.writeBool(7, this.showOverLeggings_);
        }
        if (this.showOverBoots_) {
            codedOutputStream.writeBool(8, this.showOverBoots_);
        }
        if (Float.floatToRawIntBits(this.hatHeightOffset_) != 0) {
            codedOutputStream.writeFloat(9, this.hatHeightOffset_);
        }
        if (this.flipArm_) {
            codedOutputStream.writeBool(10, this.flipArm_);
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
            n += CodedOutputStream.computeMessageSize(2, this.getGeckolibMetadata());
        }
        if (this.clothCloak_) {
            n += CodedOutputStream.computeBoolSize(3, this.clothCloak_);
        }
        if (this.showOverSkinLayer_) {
            n += CodedOutputStream.computeBoolSize(4, this.showOverSkinLayer_);
        }
        if (this.showOverHelmet_) {
            n += CodedOutputStream.computeBoolSize(5, this.showOverHelmet_);
        }
        if (this.showOverChestplate_) {
            n += CodedOutputStream.computeBoolSize(6, this.showOverChestplate_);
        }
        if (this.showOverLeggings_) {
            n += CodedOutputStream.computeBoolSize(7, this.showOverLeggings_);
        }
        if (this.showOverBoots_) {
            n += CodedOutputStream.computeBoolSize(8, this.showOverBoots_);
        }
        if (Float.floatToRawIntBits(this.hatHeightOffset_) != 0) {
            n += CodedOutputStream.computeFloatSize(9, this.hatHeightOffset_);
        }
        if (this.flipArm_) {
            n += CodedOutputStream.computeBoolSize(10, this.flipArm_);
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
        if (this.hasGeckolibMetadata() != equippedCosmetic.hasGeckolibMetadata()) {
            return false;
        }
        if (this.hasGeckolibMetadata() && !this.getGeckolibMetadata().equals(equippedCosmetic.getGeckolibMetadata())) {
            return false;
        }
        if (this.getClothCloak() != equippedCosmetic.getClothCloak()) {
            return false;
        }
        if (this.getShowOverSkinLayer() != equippedCosmetic.getShowOverSkinLayer()) {
            return false;
        }
        if (this.getShowOverHelmet() != equippedCosmetic.getShowOverHelmet()) {
            return false;
        }
        if (this.getShowOverChestplate() != equippedCosmetic.getShowOverChestplate()) {
            return false;
        }
        if (this.getShowOverLeggings() != equippedCosmetic.getShowOverLeggings()) {
            return false;
        }
        if (this.getShowOverBoots() != equippedCosmetic.getShowOverBoots()) {
            return false;
        }
        if (Float.floatToIntBits(this.getHatHeightOffset()) != Float.floatToIntBits(equippedCosmetic.getHatHeightOffset())) {
            return false;
        }
        if (this.getFlipArm() != equippedCosmetic.getFlipArm()) {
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
        if (this.hasGeckolibMetadata()) {
            n = 37 * n + 2;
            n = 53 * n + this.getGeckolibMetadata().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getClothCloak());
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getShowOverSkinLayer());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getShowOverHelmet());
        n = 37 * n + 6;
        n = 53 * n + Internal.hashBoolean(this.getShowOverChestplate());
        n = 37 * n + 7;
        n = 53 * n + Internal.hashBoolean(this.getShowOverLeggings());
        n = 37 * n + 8;
        n = 53 * n + Internal.hashBoolean(this.getShowOverBoots());
        n = 37 * n + 9;
        n = 53 * n + Float.floatToIntBits(this.getHatHeightOffset());
        n = 37 * n + 10;
        n = 53 * n + Internal.hashBoolean(this.getFlipArm());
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
        private Struct geckolibMetadata_;
        private SingleFieldBuilderV3<Struct, Struct.Builder, StructOrBuilder> geckolibMetadataBuilder_;
        private boolean clothCloak_;
        private boolean showOverSkinLayer_;
        private boolean showOverHelmet_;
        private boolean showOverChestplate_;
        private boolean showOverLeggings_;
        private boolean showOverBoots_;
        private float hatHeightOffset_;
        private boolean flipArm_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_fieldAccessorTable.ensureFieldAccessorsInitialized(EquippedCosmetic.class, Builder.class);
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
                this.getGeckolibMetadataFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.cosmeticId_ = 0;
            this.geckolibMetadata_ = null;
            if (this.geckolibMetadataBuilder_ != null) {
                this.geckolibMetadataBuilder_.dispose();
                this.geckolibMetadataBuilder_ = null;
            }
            this.clothCloak_ = false;
            this.showOverSkinLayer_ = false;
            this.showOverHelmet_ = false;
            this.showOverChestplate_ = false;
            this.showOverLeggings_ = false;
            this.showOverBoots_ = false;
            this.hatHeightOffset_ = 0.0f;
            this.flipArm_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_descriptor;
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
                equippedCosmetic.geckolibMetadata_ = this.geckolibMetadataBuilder_ == null ? this.geckolibMetadata_ : this.geckolibMetadataBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                equippedCosmetic.clothCloak_ = this.clothCloak_;
            }
            if ((n & 8) != 0) {
                equippedCosmetic.showOverSkinLayer_ = this.showOverSkinLayer_;
            }
            if ((n & 0x10) != 0) {
                equippedCosmetic.showOverHelmet_ = this.showOverHelmet_;
            }
            if ((n & 0x20) != 0) {
                equippedCosmetic.showOverChestplate_ = this.showOverChestplate_;
            }
            if ((n & 0x40) != 0) {
                equippedCosmetic.showOverLeggings_ = this.showOverLeggings_;
            }
            if ((n & 0x80) != 0) {
                equippedCosmetic.showOverBoots_ = this.showOverBoots_;
            }
            if ((n & 0x100) != 0) {
                equippedCosmetic.hatHeightOffset_ = this.hatHeightOffset_;
            }
            if ((n & 0x200) != 0) {
                equippedCosmetic.flipArm_ = this.flipArm_;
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
            if (equippedCosmetic.hasGeckolibMetadata()) {
                this.mergeGeckolibMetadata(equippedCosmetic.getGeckolibMetadata());
            }
            if (equippedCosmetic.getClothCloak()) {
                this.setClothCloak(equippedCosmetic.getClothCloak());
            }
            if (equippedCosmetic.getShowOverSkinLayer()) {
                this.setShowOverSkinLayer(equippedCosmetic.getShowOverSkinLayer());
            }
            if (equippedCosmetic.getShowOverHelmet()) {
                this.setShowOverHelmet(equippedCosmetic.getShowOverHelmet());
            }
            if (equippedCosmetic.getShowOverChestplate()) {
                this.setShowOverChestplate(equippedCosmetic.getShowOverChestplate());
            }
            if (equippedCosmetic.getShowOverLeggings()) {
                this.setShowOverLeggings(equippedCosmetic.getShowOverLeggings());
            }
            if (equippedCosmetic.getShowOverBoots()) {
                this.setShowOverBoots(equippedCosmetic.getShowOverBoots());
            }
            if (equippedCosmetic.getHatHeightOffset() != 0.0f) {
                this.setHatHeightOffset(equippedCosmetic.getHatHeightOffset());
            }
            if (equippedCosmetic.getFlipArm()) {
                this.setFlipArm(equippedCosmetic.getFlipArm());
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
                block18: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block18;
                        }
                        case 8: {
                            this.cosmeticId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block18;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getGeckolibMetadataFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block18;
                        }
                        case 24: {
                            this.clothCloak_ = codedInputStream.readBool();
                            this.bitField0_ |= 4;
                            continue block18;
                        }
                        case 32: {
                            this.showOverSkinLayer_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block18;
                        }
                        case 40: {
                            this.showOverHelmet_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block18;
                        }
                        case 48: {
                            this.showOverChestplate_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x20;
                            continue block18;
                        }
                        case 56: {
                            this.showOverLeggings_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x40;
                            continue block18;
                        }
                        case 64: {
                            this.showOverBoots_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x80;
                            continue block18;
                        }
                        case 77: {
                            this.hatHeightOffset_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x100;
                            continue block18;
                        }
                        case 80: {
                            this.flipArm_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x200;
                            continue block18;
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
        public boolean hasGeckolibMetadata() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Struct getGeckolibMetadata() {
            if (this.geckolibMetadataBuilder_ == null) {
                return this.geckolibMetadata_ == null ? Struct.getDefaultInstance() : this.geckolibMetadata_;
            }
            return this.geckolibMetadataBuilder_.getMessage();
        }

        public Builder setGeckolibMetadata(Struct struct) {
            if (this.geckolibMetadataBuilder_ == null) {
                if (struct == null) {
                    throw new NullPointerException();
                }
                this.geckolibMetadata_ = struct;
            } else {
                this.geckolibMetadataBuilder_.setMessage(struct);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setGeckolibMetadata(Struct.Builder builder) {
            if (this.geckolibMetadataBuilder_ == null) {
                this.geckolibMetadata_ = builder.build();
            } else {
                this.geckolibMetadataBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeGeckolibMetadata(Struct struct) {
            if (this.geckolibMetadataBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.geckolibMetadata_ != null && this.geckolibMetadata_ != Struct.getDefaultInstance()) {
                    this.getGeckolibMetadataBuilder().mergeFrom(struct);
                } else {
                    this.geckolibMetadata_ = struct;
                }
            } else {
                this.geckolibMetadataBuilder_.mergeFrom(struct);
            }
            if (this.geckolibMetadata_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearGeckolibMetadata() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.geckolibMetadata_ = null;
            if (this.geckolibMetadataBuilder_ != null) {
                this.geckolibMetadataBuilder_.dispose();
                this.geckolibMetadataBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Struct.Builder getGeckolibMetadataBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getGeckolibMetadataFieldBuilder().getBuilder();
        }

        @Override
        public StructOrBuilder getGeckolibMetadataOrBuilder() {
            if (this.geckolibMetadataBuilder_ != null) {
                return this.geckolibMetadataBuilder_.getMessageOrBuilder();
            }
            return this.geckolibMetadata_ == null ? Struct.getDefaultInstance() : this.geckolibMetadata_;
        }

        private SingleFieldBuilderV3<Struct, Struct.Builder, StructOrBuilder> getGeckolibMetadataFieldBuilder() {
            if (this.geckolibMetadataBuilder_ == null) {
                this.geckolibMetadataBuilder_ = new SingleFieldBuilderV3(this.getGeckolibMetadata(), this.getParentForChildren(), this.isClean());
                this.geckolibMetadata_ = null;
            }
            return this.geckolibMetadataBuilder_;
        }

        @Override
        public boolean getClothCloak() {
            return this.clothCloak_;
        }

        public Builder setClothCloak(boolean bl) {
            this.clothCloak_ = bl;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearClothCloak() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.clothCloak_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverSkinLayer() {
            return this.showOverSkinLayer_;
        }

        public Builder setShowOverSkinLayer(boolean bl) {
            this.showOverSkinLayer_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverSkinLayer() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.showOverSkinLayer_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverHelmet() {
            return this.showOverHelmet_;
        }

        public Builder setShowOverHelmet(boolean bl) {
            this.showOverHelmet_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverHelmet() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.showOverHelmet_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverChestplate() {
            return this.showOverChestplate_;
        }

        public Builder setShowOverChestplate(boolean bl) {
            this.showOverChestplate_ = bl;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverChestplate() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.showOverChestplate_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverLeggings() {
            return this.showOverLeggings_;
        }

        public Builder setShowOverLeggings(boolean bl) {
            this.showOverLeggings_ = bl;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverLeggings() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.showOverLeggings_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverBoots() {
            return this.showOverBoots_;
        }

        public Builder setShowOverBoots(boolean bl) {
            this.showOverBoots_ = bl;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverBoots() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.showOverBoots_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public float getHatHeightOffset() {
            return this.hatHeightOffset_;
        }

        public Builder setHatHeightOffset(float f) {
            this.hatHeightOffset_ = f;
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        public Builder clearHatHeightOffset() {
            this.bitField0_ &= 0xFFFFFEFF;
            this.hatHeightOffset_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getFlipArm() {
            return this.flipArm_;
        }

        public Builder setFlipArm(boolean bl) {
            this.flipArm_ = bl;
            this.bitField0_ |= 0x200;
            this.onChanged();
            return this;
        }

        public Builder clearFlipArm() {
            this.bitField0_ &= 0xFFFFFDFF;
            this.flipArm_ = false;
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

