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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmetic;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmeticOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.OutfitOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Outfit
extends GeneratedMessageV3
implements OutfitOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int ID_FIELD_NUMBER = 1;
    private Uuid id_;
    final public static int NAME_FIELD_NUMBER = 2;
    private volatile Object name_ = "";
    final public static int COSMETICS_FIELD_NUMBER = 3;
    private List<EquippedCosmetic> cosmetics_;
    final public static int FAVORITE_FIELD_NUMBER = 4;
    private boolean favorite_ = false;
    final public static int CREATED_AT_FIELD_NUMBER = 5;
    private Timestamp createdAt_;
    final public static int UPDATED_AT_FIELD_NUMBER = 6;
    private Timestamp updatedAt_;
    final public static int SKIN_HASH_FIELD_NUMBER = 7;
    private volatile Object skinHash_ = "";
    final public static int BADGE_ID_FIELD_NUMBER = 8;
    private int badgeId_ = 0;
    private byte memoizedIsInitialized = -1;
    final private static Outfit DEFAULT_INSTANCE = new Outfit();
    final private static Parser<Outfit> PARSER = new AbstractParser<Outfit>(){

        @Override
        public Outfit com_lunarclient_websocket_cosmetic_v2_Outfit_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Outfit.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_Outfit_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_Outfit_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_Outfit_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_Outfit_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private Outfit(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Outfit() {
        super();
        this.name_ = "";
        this.cosmetics_ = Collections.emptyList();
        this.skinHash_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Outfit();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_Outfit_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_Outfit_fieldAccessorTable.ensureFieldAccessorsInitialized(Outfit.class, Builder.class);
    }

    @Override
    public boolean hasId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getId() {
        return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
    }

    @Override
    public UuidOrBuilder getIdOrBuilder() {
        return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
    }

    @Override
    public String getName() {
        Object object = this.name_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.name_ = string;
        return string;
    }

    @Override
    public ByteString getNameBytes() {
        Object object = this.name_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.name_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public List<EquippedCosmetic> getCosmeticsList() {
        return this.cosmetics_;
    }

    @Override
    public List<? extends EquippedCosmeticOrBuilder> getCosmeticsOrBuilderList() {
        return this.cosmetics_;
    }

    @Override
    public int getCosmeticsCount() {
        return this.cosmetics_.size();
    }

    @Override
    public EquippedCosmetic getCosmetics(int n) {
        return this.cosmetics_.get(n);
    }

    @Override
    public EquippedCosmeticOrBuilder getCosmeticsOrBuilder(int n) {
        return this.cosmetics_.get(n);
    }

    @Override
    public boolean getFavorite() {
        return this.favorite_;
    }

    @Override
    public boolean hasCreatedAt() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Timestamp getCreatedAt() {
        return this.createdAt_ == null ? Timestamp.getDefaultInstance() : this.createdAt_;
    }

    @Override
    public TimestampOrBuilder getCreatedAtOrBuilder() {
        return this.createdAt_ == null ? Timestamp.getDefaultInstance() : this.createdAt_;
    }

    @Override
    public boolean hasUpdatedAt() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public Timestamp getUpdatedAt() {
        return this.updatedAt_ == null ? Timestamp.getDefaultInstance() : this.updatedAt_;
    }

    @Override
    public TimestampOrBuilder getUpdatedAtOrBuilder() {
        return this.updatedAt_ == null ? Timestamp.getDefaultInstance() : this.updatedAt_;
    }

    @Override
    public boolean hasSkinHash() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override
    public String getSkinHash() {
        Object object = this.skinHash_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.skinHash_ = string;
        return string;
    }

    @Override
    public ByteString getSkinHashBytes() {
        Object object = this.skinHash_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.skinHash_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasBadgeId() {
        return (this.bitField0_ & 0x10) != 0;
    }

    @Override
    public int getBadgeId() {
        return this.badgeId_;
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
            codedOutputStream.writeMessage(1, this.getId());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
        }
        for (int i = 0; i < this.cosmetics_.size(); ++i) {
            codedOutputStream.writeMessage(3, this.cosmetics_.get(i));
        }
        if (this.favorite_) {
            codedOutputStream.writeBool(4, this.favorite_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(5, this.getCreatedAt());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(6, this.getUpdatedAt());
        }
        if ((this.bitField0_ & 8) != 0) {
            GeneratedMessageV3.writeString(codedOutputStream, 7, this.skinHash_);
        }
        if ((this.bitField0_ & 0x10) != 0) {
            codedOutputStream.writeInt32(8, this.badgeId_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getId());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.name_);
        }
        for (int i = 0; i < this.cosmetics_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(3, this.cosmetics_.get(i));
        }
        if (this.favorite_) {
            n += CodedOutputStream.computeBoolSize(4, this.favorite_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(5, this.getCreatedAt());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(6, this.getUpdatedAt());
        }
        if ((this.bitField0_ & 8) != 0) {
            n += GeneratedMessageV3.computeStringSize(7, this.skinHash_);
        }
        if ((this.bitField0_ & 0x10) != 0) {
            n += CodedOutputStream.computeInt32Size(8, this.badgeId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Outfit)) {
            return super.equals(object);
        }
        Outfit outfit = (Outfit)object;
        if (this.hasId() != outfit.hasId()) {
            return false;
        }
        if (this.hasId() && !this.getId().equals(outfit.getId())) {
            return false;
        }
        if (!this.getName().equals(outfit.getName())) {
            return false;
        }
        if (!this.getCosmeticsList().equals(outfit.getCosmeticsList())) {
            return false;
        }
        if (this.getFavorite() != outfit.getFavorite()) {
            return false;
        }
        if (this.hasCreatedAt() != outfit.hasCreatedAt()) {
            return false;
        }
        if (this.hasCreatedAt() && !this.getCreatedAt().equals(outfit.getCreatedAt())) {
            return false;
        }
        if (this.hasUpdatedAt() != outfit.hasUpdatedAt()) {
            return false;
        }
        if (this.hasUpdatedAt() && !this.getUpdatedAt().equals(outfit.getUpdatedAt())) {
            return false;
        }
        if (this.hasSkinHash() != outfit.hasSkinHash()) {
            return false;
        }
        if (this.hasSkinHash() && !this.getSkinHash().equals(outfit.getSkinHash())) {
            return false;
        }
        if (this.hasBadgeId() != outfit.hasBadgeId()) {
            return false;
        }
        if (this.hasBadgeId() && this.getBadgeId() != outfit.getBadgeId()) {
            return false;
        }
        return this.getUnknownFields().equals(outfit.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Outfit.getDescriptor().hashCode();
        if (this.hasId()) {
            n = 37 * n + 1;
            n = 53 * n + this.getId().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + this.getName().hashCode();
        if (this.getCosmeticsCount() > 0) {
            n = 37 * n + 3;
            n = 53 * n + this.getCosmeticsList().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getFavorite());
        if (this.hasCreatedAt()) {
            n = 37 * n + 5;
            n = 53 * n + this.getCreatedAt().hashCode();
        }
        if (this.hasUpdatedAt()) {
            n = 37 * n + 6;
            n = 53 * n + this.getUpdatedAt().hashCode();
        }
        if (this.hasSkinHash()) {
            n = 37 * n + 7;
            n = 53 * n + this.getSkinHash().hashCode();
        }
        if (this.hasBadgeId()) {
            n = 37 * n + 8;
            n = 53 * n + this.getBadgeId();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Outfit parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Outfit parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Outfit parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Outfit parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Outfit parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Outfit parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Outfit parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Outfit parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Outfit parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Outfit parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Outfit parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Outfit parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_newBuilderForType() {
        return Outfit.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_toBuilder();
    }

    public static Builder newBuilder(Outfit outfit) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_toBuilder().mergeFrom(outfit);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static Outfit getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Outfit> parser() {
        return PARSER;
    }

    public Parser<Outfit> getParserForType() {
        return PARSER;
    }

    @Override
    public Outfit com_lunarclient_websocket_cosmetic_v2_Outfit_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_Outfit_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_Outfit_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OutfitOrBuilder {
        private int bitField0_;
        private Uuid id_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> idBuilder_;
        private Object name_ = "";
        private List<EquippedCosmetic> cosmetics_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EquippedCosmetic, EquippedCosmetic.Builder, EquippedCosmeticOrBuilder> cosmeticsBuilder_;
        private boolean favorite_;
        private Timestamp createdAt_;
        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> createdAtBuilder_;
        private Timestamp updatedAt_;
        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> updatedAtBuilder_;
        private Object skinHash_ = "";
        private int badgeId_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_Outfit_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_Outfit_fieldAccessorTable.ensureFieldAccessorsInitialized(Outfit.class, Builder.class);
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
                this.getIdFieldBuilder();
                this.getCosmeticsFieldBuilder();
                this.getCreatedAtFieldBuilder();
                this.getUpdatedAtFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = null;
            if (this.idBuilder_ != null) {
                this.idBuilder_.dispose();
                this.idBuilder_ = null;
            }
            this.name_ = "";
            if (this.cosmeticsBuilder_ == null) {
                this.cosmetics_ = Collections.emptyList();
            } else {
                this.cosmetics_ = null;
                this.cosmeticsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFB;
            this.favorite_ = false;
            this.createdAt_ = null;
            if (this.createdAtBuilder_ != null) {
                this.createdAtBuilder_.dispose();
                this.createdAtBuilder_ = null;
            }
            this.updatedAt_ = null;
            if (this.updatedAtBuilder_ != null) {
                this.updatedAtBuilder_.dispose();
                this.updatedAtBuilder_ = null;
            }
            this.skinHash_ = "";
            this.badgeId_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_Outfit_descriptor;
        }

        @Override
        public Outfit com_lunarclient_websocket_cosmetic_v2_Outfit_getDefaultInstanceForType() {
            return Outfit.getDefaultInstance();
        }

        @Override
        public Outfit com_lunarclient_websocket_cosmetic_v2_Outfit_build() {
            Outfit outfit = this.com_lunarclient_websocket_cosmetic_v2_Outfit_buildPartial();
            if (!outfit.isInitialized()) {
                throw Builder.newUninitializedMessageException(outfit);
            }
            return outfit;
        }

        @Override
        public Outfit com_lunarclient_websocket_cosmetic_v2_Outfit_buildPartial() {
            Outfit outfit = new Outfit(this);
            this.buildPartialRepeatedFields(outfit);
            if (this.bitField0_ != 0) {
                this.buildPartial0(outfit);
            }
            this.onBuilt();
            return outfit;
        }

        private void buildPartialRepeatedFields(Outfit outfit) {
            if (this.cosmeticsBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0) {
                    this.cosmetics_ = Collections.unmodifiableList(this.cosmetics_);
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                outfit.cosmetics_ = this.cosmetics_;
            } else {
                outfit.cosmetics_ = this.cosmeticsBuilder_.build();
            }
        }

        private void buildPartial0(Outfit outfit) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                outfit.id_ = this.idBuilder_ == null ? this.id_ : this.idBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                outfit.name_ = this.name_;
            }
            if ((n & 8) != 0) {
                outfit.favorite_ = this.favorite_;
            }
            if ((n & 0x10) != 0) {
                outfit.createdAt_ = this.createdAtBuilder_ == null ? this.createdAt_ : this.createdAtBuilder_.build();
                n2 |= 2;
            }
            if ((n & 0x20) != 0) {
                outfit.updatedAt_ = this.updatedAtBuilder_ == null ? this.updatedAt_ : this.updatedAtBuilder_.build();
                n2 |= 4;
            }
            if ((n & 0x40) != 0) {
                outfit.skinHash_ = this.skinHash_;
                n2 |= 8;
            }
            if ((n & 0x80) != 0) {
                outfit.badgeId_ = this.badgeId_;
                n2 |= 0x10;
            }
            Outfit outfit2 = outfit;
            outfit2.bitField0_ = outfit2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(Message message) {
            if (message instanceof Outfit) {
                return this.mergeFrom((Outfit)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Outfit outfit) {
            if (outfit == Outfit.getDefaultInstance()) {
                return this;
            }
            if (outfit.hasId()) {
                this.mergeId(outfit.getId());
            }
            if (!outfit.getName().isEmpty()) {
                this.name_ = outfit.name_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (this.cosmeticsBuilder_ == null) {
                if (!outfit.cosmetics_.isEmpty()) {
                    if (this.cosmetics_.isEmpty()) {
                        this.cosmetics_ = outfit.cosmetics_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    } else {
                        this.ensureCosmeticsIsMutable();
                        this.cosmetics_.addAll(outfit.cosmetics_);
                    }
                    this.onChanged();
                }
            } else if (!outfit.cosmetics_.isEmpty()) {
                if (this.cosmeticsBuilder_.isEmpty()) {
                    this.cosmeticsBuilder_.dispose();
                    this.cosmeticsBuilder_ = null;
                    this.cosmetics_ = outfit.cosmetics_;
                    this.bitField0_ &= 0xFFFFFFFB;
                    this.cosmeticsBuilder_ = alwaysUseFieldBuilders ? this.getCosmeticsFieldBuilder() : null;
                } else {
                    this.cosmeticsBuilder_.addAllMessages(outfit.cosmetics_);
                }
            }
            if (outfit.getFavorite()) {
                this.setFavorite(outfit.getFavorite());
            }
            if (outfit.hasCreatedAt()) {
                this.mergeCreatedAt(outfit.getCreatedAt());
            }
            if (outfit.hasUpdatedAt()) {
                this.mergeUpdatedAt(outfit.getUpdatedAt());
            }
            if (outfit.hasSkinHash()) {
                this.skinHash_ = outfit.skinHash_;
                this.bitField0_ |= 0x40;
                this.onChanged();
            }
            if (outfit.hasBadgeId()) {
                this.setBadgeId(outfit.getBadgeId());
            }
            this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeUnknownFields(outfit.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block16: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block16;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getIdFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block16;
                        }
                        case 18: {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block16;
                        }
                        case 26: {
                            EquippedCosmetic equippedCosmetic = codedInputStream.readMessage(EquippedCosmetic.parser(), extensionRegistryLite);
                            if (this.cosmeticsBuilder_ == null) {
                                this.ensureCosmeticsIsMutable();
                                this.cosmetics_.add(equippedCosmetic);
                                continue block16;
                            }
                            this.cosmeticsBuilder_.addMessage(equippedCosmetic);
                            continue block16;
                        }
                        case 32: {
                            this.favorite_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block16;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getCreatedAtFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x10;
                            continue block16;
                        }
                        case 50: {
                            codedInputStream.readMessage(this.getUpdatedAtFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x20;
                            continue block16;
                        }
                        case 58: {
                            this.skinHash_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x40;
                            continue block16;
                        }
                        case 64: {
                            this.badgeId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 0x80;
                            continue block16;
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
        public boolean hasId() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getId() {
            if (this.idBuilder_ == null) {
                return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
            }
            return this.idBuilder_.getMessage();
        }

        public Builder setId(Uuid uuid) {
            if (this.idBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.id_ = uuid;
            } else {
                this.idBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setId(Uuid.Builder builder) {
            if (this.idBuilder_ == null) {
                this.id_ = builder.build();
            } else {
                this.idBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeId(Uuid uuid) {
            if (this.idBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.id_ != null && this.id_ != Uuid.getDefaultInstance()) {
                    this.getIdBuilder().mergeFrom(uuid);
                } else {
                    this.id_ = uuid;
                }
            } else {
                this.idBuilder_.mergeFrom(uuid);
            }
            if (this.id_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.id_ = null;
            if (this.idBuilder_ != null) {
                this.idBuilder_.dispose();
                this.idBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getIdBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getIdFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getIdOrBuilder() {
            if (this.idBuilder_ != null) {
                return this.idBuilder_.getMessageOrBuilder();
            }
            return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getIdFieldBuilder() {
            if (this.idBuilder_ == null) {
                this.idBuilder_ = new SingleFieldBuilderV3(this.getId(), this.getParentForChildren(), this.isClean());
                this.id_ = null;
            }
            return this.idBuilder_;
        }

        @Override
        public String getName() {
            Object object = this.name_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.name_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getNameBytes() {
            Object object = this.name_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.name_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.name_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearName() {
            this.name_ = Outfit.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            Outfit.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        private void ensureCosmeticsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.cosmetics_ = new ArrayList<EquippedCosmetic>(this.cosmetics_);
                this.bitField0_ |= 4;
            }
        }

        @Override
        public List<EquippedCosmetic> getCosmeticsList() {
            if (this.cosmeticsBuilder_ == null) {
                return Collections.unmodifiableList(this.cosmetics_);
            }
            return this.cosmeticsBuilder_.getMessageList();
        }

        @Override
        public int getCosmeticsCount() {
            if (this.cosmeticsBuilder_ == null) {
                return this.cosmetics_.size();
            }
            return this.cosmeticsBuilder_.getCount();
        }

        @Override
        public EquippedCosmetic getCosmetics(int n) {
            if (this.cosmeticsBuilder_ == null) {
                return this.cosmetics_.get(n);
            }
            return this.cosmeticsBuilder_.getMessage(n);
        }

        public Builder setCosmetics(int n, EquippedCosmetic equippedCosmetic) {
            if (this.cosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.set(n, equippedCosmetic);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.setMessage(n, equippedCosmetic);
            }
            return this;
        }

        public Builder setCosmetics(int n, EquippedCosmetic.Builder builder) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.set(n, builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addCosmetics(EquippedCosmetic equippedCosmetic) {
            if (this.cosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.add(equippedCosmetic);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addMessage(equippedCosmetic);
            }
            return this;
        }

        public Builder addCosmetics(int n, EquippedCosmetic equippedCosmetic) {
            if (this.cosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.add(n, equippedCosmetic);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addMessage(n, equippedCosmetic);
            }
            return this;
        }

        public Builder addCosmetics(EquippedCosmetic.Builder builder) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.add(builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addCosmetics(int n, EquippedCosmetic.Builder builder) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.add(n, builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addAllCosmetics(Iterable<? extends EquippedCosmetic> iterable) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.cosmetics_);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearCosmetics() {
            if (this.cosmeticsBuilder_ == null) {
                this.cosmetics_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFB;
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.clear();
            }
            return this;
        }

        public Builder removeCosmetics(int n) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.remove(n);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.remove(n);
            }
            return this;
        }

        public EquippedCosmetic.Builder getCosmeticsBuilder(int n) {
            return this.getCosmeticsFieldBuilder().getBuilder(n);
        }

        @Override
        public EquippedCosmeticOrBuilder getCosmeticsOrBuilder(int n) {
            if (this.cosmeticsBuilder_ == null) {
                return this.cosmetics_.get(n);
            }
            return this.cosmeticsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends EquippedCosmeticOrBuilder> getCosmeticsOrBuilderList() {
            if (this.cosmeticsBuilder_ != null) {
                return this.cosmeticsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.cosmetics_);
        }

        public EquippedCosmetic.Builder addCosmeticsBuilder() {
            return this.getCosmeticsFieldBuilder().addBuilder(EquippedCosmetic.getDefaultInstance());
        }

        public EquippedCosmetic.Builder addCosmeticsBuilder(int n) {
            return this.getCosmeticsFieldBuilder().addBuilder(n, EquippedCosmetic.getDefaultInstance());
        }

        public List<EquippedCosmetic.Builder> getCosmeticsBuilderList() {
            return this.getCosmeticsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<EquippedCosmetic, EquippedCosmetic.Builder, EquippedCosmeticOrBuilder> getCosmeticsFieldBuilder() {
            if (this.cosmeticsBuilder_ == null) {
                this.cosmeticsBuilder_ = new RepeatedFieldBuilderV3(this.cosmetics_, (this.bitField0_ & 4) != 0, this.getParentForChildren(), this.isClean());
                this.cosmetics_ = null;
            }
            return this.cosmeticsBuilder_;
        }

        @Override
        public boolean getFavorite() {
            return this.favorite_;
        }

        public Builder setFavorite(boolean bl) {
            this.favorite_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearFavorite() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.favorite_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasCreatedAt() {
            return (this.bitField0_ & 0x10) != 0;
        }

        @Override
        public Timestamp getCreatedAt() {
            if (this.createdAtBuilder_ == null) {
                return this.createdAt_ == null ? Timestamp.getDefaultInstance() : this.createdAt_;
            }
            return this.createdAtBuilder_.getMessage();
        }

        public Builder setCreatedAt(Timestamp timestamp) {
            if (this.createdAtBuilder_ == null) {
                if (timestamp == null) {
                    throw new NullPointerException();
                }
                this.createdAt_ = timestamp;
            } else {
                this.createdAtBuilder_.setMessage(timestamp);
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder setCreatedAt(Timestamp.Builder builder) {
            if (this.createdAtBuilder_ == null) {
                this.createdAt_ = builder.build();
            } else {
                this.createdAtBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder mergeCreatedAt(Timestamp timestamp) {
            if (this.createdAtBuilder_ == null) {
                if ((this.bitField0_ & 0x10) != 0 && this.createdAt_ != null && this.createdAt_ != Timestamp.getDefaultInstance()) {
                    this.getCreatedAtBuilder().mergeFrom(timestamp);
                } else {
                    this.createdAt_ = timestamp;
                }
            } else {
                this.createdAtBuilder_.mergeFrom(timestamp);
            }
            if (this.createdAt_ != null) {
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            return this;
        }

        public Builder clearCreatedAt() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.createdAt_ = null;
            if (this.createdAtBuilder_ != null) {
                this.createdAtBuilder_.dispose();
                this.createdAtBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Timestamp.Builder getCreatedAtBuilder() {
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this.getCreatedAtFieldBuilder().getBuilder();
        }

        @Override
        public TimestampOrBuilder getCreatedAtOrBuilder() {
            if (this.createdAtBuilder_ != null) {
                return this.createdAtBuilder_.getMessageOrBuilder();
            }
            return this.createdAt_ == null ? Timestamp.getDefaultInstance() : this.createdAt_;
        }

        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getCreatedAtFieldBuilder() {
            if (this.createdAtBuilder_ == null) {
                this.createdAtBuilder_ = new SingleFieldBuilderV3(this.getCreatedAt(), this.getParentForChildren(), this.isClean());
                this.createdAt_ = null;
            }
            return this.createdAtBuilder_;
        }

        @Override
        public boolean hasUpdatedAt() {
            return (this.bitField0_ & 0x20) != 0;
        }

        @Override
        public Timestamp getUpdatedAt() {
            if (this.updatedAtBuilder_ == null) {
                return this.updatedAt_ == null ? Timestamp.getDefaultInstance() : this.updatedAt_;
            }
            return this.updatedAtBuilder_.getMessage();
        }

        public Builder setUpdatedAt(Timestamp timestamp) {
            if (this.updatedAtBuilder_ == null) {
                if (timestamp == null) {
                    throw new NullPointerException();
                }
                this.updatedAt_ = timestamp;
            } else {
                this.updatedAtBuilder_.setMessage(timestamp);
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder setUpdatedAt(Timestamp.Builder builder) {
            if (this.updatedAtBuilder_ == null) {
                this.updatedAt_ = builder.build();
            } else {
                this.updatedAtBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder mergeUpdatedAt(Timestamp timestamp) {
            if (this.updatedAtBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0 && this.updatedAt_ != null && this.updatedAt_ != Timestamp.getDefaultInstance()) {
                    this.getUpdatedAtBuilder().mergeFrom(timestamp);
                } else {
                    this.updatedAt_ = timestamp;
                }
            } else {
                this.updatedAtBuilder_.mergeFrom(timestamp);
            }
            if (this.updatedAt_ != null) {
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            return this;
        }

        public Builder clearUpdatedAt() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.updatedAt_ = null;
            if (this.updatedAtBuilder_ != null) {
                this.updatedAtBuilder_.dispose();
                this.updatedAtBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Timestamp.Builder getUpdatedAtBuilder() {
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this.getUpdatedAtFieldBuilder().getBuilder();
        }

        @Override
        public TimestampOrBuilder getUpdatedAtOrBuilder() {
            if (this.updatedAtBuilder_ != null) {
                return this.updatedAtBuilder_.getMessageOrBuilder();
            }
            return this.updatedAt_ == null ? Timestamp.getDefaultInstance() : this.updatedAt_;
        }

        private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getUpdatedAtFieldBuilder() {
            if (this.updatedAtBuilder_ == null) {
                this.updatedAtBuilder_ = new SingleFieldBuilderV3(this.getUpdatedAt(), this.getParentForChildren(), this.isClean());
                this.updatedAt_ = null;
            }
            return this.updatedAtBuilder_;
        }

        @Override
        public boolean hasSkinHash() {
            return (this.bitField0_ & 0x40) != 0;
        }

        @Override
        public String getSkinHash() {
            Object object = this.skinHash_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.skinHash_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getSkinHashBytes() {
            Object object = this.skinHash_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.skinHash_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setSkinHash(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.skinHash_ = string;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearSkinHash() {
            this.skinHash_ = Outfit.getDefaultInstance().getSkinHash();
            this.bitField0_ &= 0xFFFFFFBF;
            this.onChanged();
            return this;
        }

        public Builder setSkinHashBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            Outfit.checkByteStringIsUtf8(byteString);
            this.skinHash_ = byteString;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasBadgeId() {
            return (this.bitField0_ & 0x80) != 0;
        }

        @Override
        public int getBadgeId() {
            return this.badgeId_;
        }

        public Builder setBadgeId(int n) {
            this.badgeId_ = n;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearBadgeId() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.badgeId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_Outfit$Builder_clone();
        }
    }
}

