/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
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
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.GiftInfo;
import com.lunarclient.common.v1.GiftInfoOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.OwnedCosmeticOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OwnedCosmetic
extends GeneratedMessageV3
implements OwnedCosmeticOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int COSMETIC_ID_FIELD_NUMBER = 1;
    private int cosmeticId_ = 0;
    final public static int GRANTED_AT_FIELD_NUMBER = 2;
    private Timestamp grantedAt_;
    final public static int EXPIRES_AT_FIELD_NUMBER = 3;
    private Timestamp expiresAt_;
    final public static int EXPIRATION_REASON_FIELD_NUMBER = 4;
    private int expirationReason_ = 0;
    final public static int GIFT_INFO_FIELD_NUMBER = 5;
    private GiftInfo giftInfo_;
    private byte memoizedIsInitialized = -1;
    final private static OwnedCosmetic DEFAULT_INSTANCE = new OwnedCosmetic();
    final private static Parser<OwnedCosmetic> PARSER = new AbstractParser<OwnedCosmetic>(){

        @Override
        public OwnedCosmetic com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OwnedCosmetic.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OwnedCosmetic(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OwnedCosmetic() {
        super();
        this.expirationReason_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OwnedCosmetic();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_fieldAccessorTable.ensureFieldAccessorsInitialized(OwnedCosmetic.class, Builder.class);
    }

    @Override
    public int getCosmeticId() {
        return this.cosmeticId_;
    }

    @Override
    public boolean hasGrantedAt() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Timestamp getGrantedAt() {
        return this.grantedAt_ == null ? Timestamp.getDefaultInstance() : this.grantedAt_;
    }

    @Override
    public TimestampOrBuilder getGrantedAtOrBuilder() {
        return this.grantedAt_ == null ? Timestamp.getDefaultInstance() : this.grantedAt_;
    }

    @Override
    public boolean hasExpiresAt() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Timestamp getExpiresAt() {
        return this.expiresAt_ == null ? Timestamp.getDefaultInstance() : this.expiresAt_;
    }

    @Override
    public TimestampOrBuilder getExpiresAtOrBuilder() {
        return this.expiresAt_ == null ? Timestamp.getDefaultInstance() : this.expiresAt_;
    }

    @Override
    public int getExpirationReasonValue() {
        return this.expirationReason_;
    }

    @Override
    public ExpirationReason getExpirationReason() {
        ExpirationReason expirationReason = ExpirationReason.forNumber(this.expirationReason_);
        return expirationReason == null ? ExpirationReason.UNRECOGNIZED : expirationReason;
    }

    @Override
    public boolean hasGiftInfo() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public GiftInfo getGiftInfo() {
        return this.giftInfo_ == null ? GiftInfo.getDefaultInstance() : this.giftInfo_;
    }

    @Override
    public GiftInfoOrBuilder getGiftInfoOrBuilder() {
        return this.giftInfo_ == null ? GiftInfo.getDefaultInstance() : this.giftInfo_;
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
            codedOutputStream.writeMessage(2, this.getGrantedAt());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getExpiresAt());
        }
        if (this.expirationReason_ != ExpirationReason.EXPIRATION_REASON_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(4, this.expirationReason_);
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(5, this.getGiftInfo());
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
            n += CodedOutputStream.computeMessageSize(2, this.getGrantedAt());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getExpiresAt());
        }
        if (this.expirationReason_ != ExpirationReason.EXPIRATION_REASON_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(4, this.expirationReason_);
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(5, this.getGiftInfo());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OwnedCosmetic)) {
            return super.equals(object);
        }
        OwnedCosmetic ownedCosmetic = (OwnedCosmetic)object;
        if (this.getCosmeticId() != ownedCosmetic.getCosmeticId()) {
            return false;
        }
        if (this.hasGrantedAt() != ownedCosmetic.hasGrantedAt()) {
            return false;
        }
        if (this.hasGrantedAt() && !this.getGrantedAt().equals(ownedCosmetic.getGrantedAt())) {
            return false;
        }
        if (this.hasExpiresAt() != ownedCosmetic.hasExpiresAt()) {
            return false;
        }
        if (this.hasExpiresAt() && !this.getExpiresAt().equals(ownedCosmetic.getExpiresAt())) {
            return false;
        }
        if (this.expirationReason_ != ownedCosmetic.expirationReason_) {
            return false;
        }
        if (this.hasGiftInfo() != ownedCosmetic.hasGiftInfo()) {
            return false;
        }
        if (this.hasGiftInfo() && !this.getGiftInfo().equals(ownedCosmetic.getGiftInfo())) {
            return false;
        }
        return this.getUnknownFields().equals(ownedCosmetic.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OwnedCosmetic.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getCosmeticId();
        if (this.hasGrantedAt()) {
            n = 37 * n + 2;
            n = 53 * n + this.getGrantedAt().hashCode();
        }
        if (this.hasExpiresAt()) {
            n = 37 * n + 3;
            n = 53 * n + this.getExpiresAt().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + this.expirationReason_;
        if (this.hasGiftInfo()) {
            n = 37 * n + 5;
            n = 53 * n + this.getGiftInfo().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OwnedCosmetic parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OwnedCosmetic parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OwnedCosmetic parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OwnedCosmetic parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OwnedCosmetic parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OwnedCosmetic parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OwnedCosmetic parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OwnedCosmetic parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OwnedCosmetic parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OwnedCosmetic parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OwnedCosmetic parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OwnedCosmetic parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_newBuilderForType() {
        return OwnedCosmetic.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_toBuilder();
    }

    public static Builder newBuilder(OwnedCosmetic ownedCosmetic) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_toBuilder().mergeFrom(ownedCosmetic);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OwnedCosmetic getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OwnedCosmetic> parser() {
        return PARSER;
    }

    public Parser<OwnedCosmetic> getParserForType() {
        return PARSER;
    }

    @Override
    public OwnedCosmetic com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OwnedCosmeticOrBuilder {
        private int bitField0_;
        private int cosmeticId_;
        private Timestamp grantedAt_;
        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> grantedAtBuilder_;
        private Timestamp expiresAt_;
        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> expiresAtBuilder_;
        private int expirationReason_ = 0;
        private GiftInfo giftInfo_;
        private SingleFieldBuilderV3<GiftInfo, GiftInfo.Builder, GiftInfoOrBuilder> giftInfoBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_fieldAccessorTable.ensureFieldAccessorsInitialized(OwnedCosmetic.class, Builder.class);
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
                this.getGrantedAtFieldBuilder();
                this.getExpiresAtFieldBuilder();
                this.getGiftInfoFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.cosmeticId_ = 0;
            this.grantedAt_ = null;
            if (this.grantedAtBuilder_ != null) {
                this.grantedAtBuilder_.dispose();
                this.grantedAtBuilder_ = null;
            }
            this.expiresAt_ = null;
            if (this.expiresAtBuilder_ != null) {
                this.expiresAtBuilder_.dispose();
                this.expiresAtBuilder_ = null;
            }
            this.expirationReason_ = 0;
            this.giftInfo_ = null;
            if (this.giftInfoBuilder_ != null) {
                this.giftInfoBuilder_.dispose();
                this.giftInfoBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_descriptor;
        }

        @Override
        public OwnedCosmetic com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_getDefaultInstanceForType() {
            return OwnedCosmetic.getDefaultInstance();
        }

        @Override
        public OwnedCosmetic com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build() {
            OwnedCosmetic ownedCosmetic = this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_buildPartial();
            if (!ownedCosmetic.isInitialized()) {
                throw Builder.newUninitializedMessageException(ownedCosmetic);
            }
            return ownedCosmetic;
        }

        @Override
        public OwnedCosmetic com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_buildPartial() {
            OwnedCosmetic ownedCosmetic = new OwnedCosmetic(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(ownedCosmetic);
            }
            this.onBuilt();
            return ownedCosmetic;
        }

        private void buildPartial0(OwnedCosmetic ownedCosmetic) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                ownedCosmetic.cosmeticId_ = this.cosmeticId_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                ownedCosmetic.grantedAt_ = this.grantedAtBuilder_ == null ? this.grantedAt_ : this.grantedAtBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                ownedCosmetic.expiresAt_ = this.expiresAtBuilder_ == null ? this.expiresAt_ : this.expiresAtBuilder_.build();
                n2 |= 2;
            }
            if ((n & 8) != 0) {
                ownedCosmetic.expirationReason_ = this.expirationReason_;
            }
            if ((n & 0x10) != 0) {
                ownedCosmetic.giftInfo_ = this.giftInfoBuilder_ == null ? this.giftInfo_ : this.giftInfoBuilder_.build();
                n2 |= 4;
            }
            OwnedCosmetic ownedCosmetic2 = ownedCosmetic;
            ownedCosmetic2.bitField0_ = ownedCosmetic2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(Message message) {
            if (message instanceof OwnedCosmetic) {
                return this.mergeFrom((OwnedCosmetic)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OwnedCosmetic ownedCosmetic) {
            if (ownedCosmetic == OwnedCosmetic.getDefaultInstance()) {
                return this;
            }
            if (ownedCosmetic.getCosmeticId() != 0) {
                this.setCosmeticId(ownedCosmetic.getCosmeticId());
            }
            if (ownedCosmetic.hasGrantedAt()) {
                this.mergeGrantedAt(ownedCosmetic.getGrantedAt());
            }
            if (ownedCosmetic.hasExpiresAt()) {
                this.mergeExpiresAt(ownedCosmetic.getExpiresAt());
            }
            if (ownedCosmetic.expirationReason_ != 0) {
                this.setExpirationReasonValue(ownedCosmetic.getExpirationReasonValue());
            }
            if (ownedCosmetic.hasGiftInfo()) {
                this.mergeGiftInfo(ownedCosmetic.getGiftInfo());
            }
            this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeUnknownFields(ownedCosmetic.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block13: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block13;
                        }
                        case 8: {
                            this.cosmeticId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getGrantedAtFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getExpiresAtFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block13;
                        }
                        case 32: {
                            this.expirationReason_ = codedInputStream.readEnum();
                            this.bitField0_ |= 8;
                            continue block13;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getGiftInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x10;
                            continue block13;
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
        public boolean hasGrantedAt() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Timestamp getGrantedAt() {
            if (this.grantedAtBuilder_ == null) {
                return this.grantedAt_ == null ? Timestamp.getDefaultInstance() : this.grantedAt_;
            }
            return this.grantedAtBuilder_.getMessage();
        }

        public Builder setGrantedAt(Timestamp timestamp) {
            if (this.grantedAtBuilder_ == null) {
                if (timestamp == null) {
                    throw new NullPointerException();
                }
                this.grantedAt_ = timestamp;
            } else {
                this.grantedAtBuilder_.setMessage(timestamp);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setGrantedAt(Timestamp.Builder builder) {
            if (this.grantedAtBuilder_ == null) {
                this.grantedAt_ = builder.build();
            } else {
                this.grantedAtBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeGrantedAt(Timestamp timestamp) {
            if (this.grantedAtBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.grantedAt_ != null && this.grantedAt_ != Timestamp.getDefaultInstance()) {
                    this.getGrantedAtBuilder().mergeFrom(timestamp);
                } else {
                    this.grantedAt_ = timestamp;
                }
            } else {
                this.grantedAtBuilder_.mergeFrom(timestamp);
            }
            if (this.grantedAt_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearGrantedAt() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.grantedAt_ = null;
            if (this.grantedAtBuilder_ != null) {
                this.grantedAtBuilder_.dispose();
                this.grantedAtBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Timestamp.Builder getGrantedAtBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getGrantedAtFieldBuilder().getBuilder();
        }

        @Override
        public TimestampOrBuilder getGrantedAtOrBuilder() {
            if (this.grantedAtBuilder_ != null) {
                return this.grantedAtBuilder_.getMessageOrBuilder();
            }
            return this.grantedAt_ == null ? Timestamp.getDefaultInstance() : this.grantedAt_;
        }

        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getGrantedAtFieldBuilder() {
            if (this.grantedAtBuilder_ == null) {
                this.grantedAtBuilder_ = new SingleFieldBuilderV3(this.getGrantedAt(), this.getParentForChildren(), this.isClean());
                this.grantedAt_ = null;
            }
            return this.grantedAtBuilder_;
        }

        @Override
        public boolean hasExpiresAt() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Timestamp getExpiresAt() {
            if (this.expiresAtBuilder_ == null) {
                return this.expiresAt_ == null ? Timestamp.getDefaultInstance() : this.expiresAt_;
            }
            return this.expiresAtBuilder_.getMessage();
        }

        public Builder setExpiresAt(Timestamp timestamp) {
            if (this.expiresAtBuilder_ == null) {
                if (timestamp == null) {
                    throw new NullPointerException();
                }
                this.expiresAt_ = timestamp;
            } else {
                this.expiresAtBuilder_.setMessage(timestamp);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setExpiresAt(Timestamp.Builder builder) {
            if (this.expiresAtBuilder_ == null) {
                this.expiresAt_ = builder.build();
            } else {
                this.expiresAtBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeExpiresAt(Timestamp timestamp) {
            if (this.expiresAtBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.expiresAt_ != null && this.expiresAt_ != Timestamp.getDefaultInstance()) {
                    this.getExpiresAtBuilder().mergeFrom(timestamp);
                } else {
                    this.expiresAt_ = timestamp;
                }
            } else {
                this.expiresAtBuilder_.mergeFrom(timestamp);
            }
            if (this.expiresAt_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearExpiresAt() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.expiresAt_ = null;
            if (this.expiresAtBuilder_ != null) {
                this.expiresAtBuilder_.dispose();
                this.expiresAtBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Timestamp.Builder getExpiresAtBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getExpiresAtFieldBuilder().getBuilder();
        }

        @Override
        public TimestampOrBuilder getExpiresAtOrBuilder() {
            if (this.expiresAtBuilder_ != null) {
                return this.expiresAtBuilder_.getMessageOrBuilder();
            }
            return this.expiresAt_ == null ? Timestamp.getDefaultInstance() : this.expiresAt_;
        }

        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getExpiresAtFieldBuilder() {
            if (this.expiresAtBuilder_ == null) {
                this.expiresAtBuilder_ = new SingleFieldBuilderV3(this.getExpiresAt(), this.getParentForChildren(), this.isClean());
                this.expiresAt_ = null;
            }
            return this.expiresAtBuilder_;
        }

        @Override
        public int getExpirationReasonValue() {
            return this.expirationReason_;
        }

        public Builder setExpirationReasonValue(int n) {
            this.expirationReason_ = n;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        @Override
        public ExpirationReason getExpirationReason() {
            ExpirationReason expirationReason = ExpirationReason.forNumber(this.expirationReason_);
            return expirationReason == null ? ExpirationReason.UNRECOGNIZED : expirationReason;
        }

        public Builder setExpirationReason(ExpirationReason expirationReason) {
            if (expirationReason == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 8;
            this.expirationReason_ = expirationReason.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearExpirationReason() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.expirationReason_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasGiftInfo() {
            return (this.bitField0_ & 0x10) != 0;
        }

        @Override
        public GiftInfo getGiftInfo() {
            if (this.giftInfoBuilder_ == null) {
                return this.giftInfo_ == null ? GiftInfo.getDefaultInstance() : this.giftInfo_;
            }
            return this.giftInfoBuilder_.getMessage();
        }

        public Builder setGiftInfo(GiftInfo giftInfo) {
            if (this.giftInfoBuilder_ == null) {
                if (giftInfo == null) {
                    throw new NullPointerException();
                }
                this.giftInfo_ = giftInfo;
            } else {
                this.giftInfoBuilder_.setMessage(giftInfo);
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder setGiftInfo(GiftInfo.Builder builder) {
            if (this.giftInfoBuilder_ == null) {
                this.giftInfo_ = builder.build();
            } else {
                this.giftInfoBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder mergeGiftInfo(GiftInfo giftInfo) {
            if (this.giftInfoBuilder_ == null) {
                if ((this.bitField0_ & 0x10) != 0 && this.giftInfo_ != null && this.giftInfo_ != GiftInfo.getDefaultInstance()) {
                    this.getGiftInfoBuilder().mergeFrom(giftInfo);
                } else {
                    this.giftInfo_ = giftInfo;
                }
            } else {
                this.giftInfoBuilder_.mergeFrom(giftInfo);
            }
            if (this.giftInfo_ != null) {
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            return this;
        }

        public Builder clearGiftInfo() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.giftInfo_ = null;
            if (this.giftInfoBuilder_ != null) {
                this.giftInfoBuilder_.dispose();
                this.giftInfoBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public GiftInfo.Builder getGiftInfoBuilder() {
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this.getGiftInfoFieldBuilder().getBuilder();
        }

        @Override
        public GiftInfoOrBuilder getGiftInfoOrBuilder() {
            if (this.giftInfoBuilder_ != null) {
                return this.giftInfoBuilder_.getMessageOrBuilder();
            }
            return this.giftInfo_ == null ? GiftInfo.getDefaultInstance() : this.giftInfo_;
        }

        private SingleFieldBuilderV3<GiftInfo, GiftInfo.Builder, GiftInfoOrBuilder> getGiftInfoFieldBuilder() {
            if (this.giftInfoBuilder_ == null) {
                this.giftInfoBuilder_ = new SingleFieldBuilderV3(this.getGiftInfo(), this.getParentForChildren(), this.isClean());
                this.giftInfo_ = null;
            }
            return this.giftInfoBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$Builder_clone();
        }
    }

    public static enum ExpirationReason implements ProtocolMessageEnum
    {
        EXPIRATION_REASON_UNSPECIFIED(0),
        EXPIRATION_REASON_TIME_LAPSED(1),
        EXPIRATION_REASON_LEFT_LC_DISCORD(2),
        UNRECOGNIZED(-1);

        final public static int EXPIRATION_REASON_UNSPECIFIED_VALUE = 0;
        final public static int EXPIRATION_REASON_TIME_LAPSED_VALUE = 1;
        final public static int EXPIRATION_REASON_LEFT_LC_DISCORD_VALUE = 2;
        final private static Internal.EnumLiteMap<ExpirationReason> internalValueMap;
        final private static ExpirationReason[] VALUES;
        final private int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static ExpirationReason valueOf(int n) {
            return ExpirationReason.forNumber(n);
        }

        public static ExpirationReason forNumber(int n) {
            switch (n) {
                case 0: {
                    return EXPIRATION_REASON_UNSPECIFIED;
                }
                case 1: {
                    return EXPIRATION_REASON_TIME_LAPSED;
                }
                case 2: {
                    return EXPIRATION_REASON_LEFT_LC_DISCORD;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<ExpirationReason> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return ExpirationReason.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return ExpirationReason.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return OwnedCosmetic.getDescriptor().getEnumTypes().get(0);
        }

        public static ExpirationReason valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != ExpirationReason.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private ExpirationReason(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<ExpirationReason>(){

                @Override
                public ExpirationReason com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$ExpirationReason_findValueByNumber(int n) {
                    return ExpirationReason.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_websocket_cosmetic_v2_OwnedCosmetic$ExpirationReason_findValueByNumber(n);
                }
            };
            VALUES = ExpirationReason.values();
        }
    }
}

