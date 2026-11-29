/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.PlayerLocation;
import com.lunarclient.apollo.common.v1.PlayerLocationOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PlayerInfo
extends GeneratedMessageV3
implements PlayerInfoOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public static final int LOCATION_FIELD_NUMBER = 2;
    private PlayerLocation location_;
    public static final int SNEAKING_FIELD_NUMBER = 3;
    private boolean sneaking_ = false;
    public static final int SPRINTING_FIELD_NUMBER = 4;
    private boolean sprinting_ = false;
    public static final int JUMPING_FIELD_NUMBER = 5;
    private boolean jumping_ = false;
    public static final int FORWARD_SPEED_FIELD_NUMBER = 6;
    private float forwardSpeed_ = 0.0f;
    public static final int STRAFE_SPEED_FIELD_NUMBER = 7;
    private float strafeSpeed_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    private static final PlayerInfo DEFAULT_INSTANCE = new PlayerInfo();
    private static final Parser<PlayerInfo> PARSER = new AbstractParser<PlayerInfo>(){

        @Override
        public PlayerInfo com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerInfo.newBuilder();
            try {
                builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_buildPartial());
            }
            return builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PlayerInfo(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerInfo() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerInfo();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PlayerProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerInfo_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PlayerProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerInfo.class, Builder.class);
    }

    @Override
    public boolean hasPlayerUuid() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getPlayerUuid() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
    }

    @Override
    public UuidOrBuilder getPlayerUuidOrBuilder() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
    }

    @Override
    public boolean hasLocation() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public PlayerLocation getLocation() {
        return this.location_ == null ? PlayerLocation.getDefaultInstance() : this.location_;
    }

    @Override
    public PlayerLocationOrBuilder getLocationOrBuilder() {
        return this.location_ == null ? PlayerLocation.getDefaultInstance() : this.location_;
    }

    @Override
    public boolean getSneaking() {
        return this.sneaking_;
    }

    @Override
    public boolean getSprinting() {
        return this.sprinting_;
    }

    @Override
    public boolean getJumping() {
        return this.jumping_;
    }

    @Override
    public float getForwardSpeed() {
        return this.forwardSpeed_;
    }

    @Override
    public float getStrafeSpeed() {
        return this.strafeSpeed_;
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
            codedOutputStream.writeMessage(1, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getLocation());
        }
        if (this.sneaking_) {
            codedOutputStream.writeBool(3, this.sneaking_);
        }
        if (this.sprinting_) {
            codedOutputStream.writeBool(4, this.sprinting_);
        }
        if (this.jumping_) {
            codedOutputStream.writeBool(5, this.jumping_);
        }
        if (Float.floatToRawIntBits(this.forwardSpeed_) != 0) {
            codedOutputStream.writeFloat(6, this.forwardSpeed_);
        }
        if (Float.floatToRawIntBits(this.strafeSpeed_) != 0) {
            codedOutputStream.writeFloat(7, this.strafeSpeed_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getLocation());
        }
        if (this.sneaking_) {
            n += CodedOutputStream.computeBoolSize(3, this.sneaking_);
        }
        if (this.sprinting_) {
            n += CodedOutputStream.computeBoolSize(4, this.sprinting_);
        }
        if (this.jumping_) {
            n += CodedOutputStream.computeBoolSize(5, this.jumping_);
        }
        if (Float.floatToRawIntBits(this.forwardSpeed_) != 0) {
            n += CodedOutputStream.computeFloatSize(6, this.forwardSpeed_);
        }
        if (Float.floatToRawIntBits(this.strafeSpeed_) != 0) {
            n += CodedOutputStream.computeFloatSize(7, this.strafeSpeed_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerInfo)) {
            return super.equals(object);
        }
        PlayerInfo playerInfo = (PlayerInfo)object;
        if (this.hasPlayerUuid() != playerInfo.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(playerInfo.getPlayerUuid())) {
            return false;
        }
        if (this.hasLocation() != playerInfo.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(playerInfo.getLocation())) {
            return false;
        }
        if (this.getSneaking() != playerInfo.getSneaking()) {
            return false;
        }
        if (this.getSprinting() != playerInfo.getSprinting()) {
            return false;
        }
        if (this.getJumping() != playerInfo.getJumping()) {
            return false;
        }
        if (Float.floatToIntBits(this.getForwardSpeed()) != Float.floatToIntBits(playerInfo.getForwardSpeed())) {
            return false;
        }
        if (Float.floatToIntBits(this.getStrafeSpeed()) != Float.floatToIntBits(playerInfo.getStrafeSpeed())) {
            return false;
        }
        return this.getUnknownFields().equals(playerInfo.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerInfo.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.hasLocation()) {
            n = 37 * n + 2;
            n = 53 * n + this.getLocation().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getSneaking());
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getSprinting());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getJumping());
        n = 37 * n + 6;
        n = 53 * n + Float.floatToIntBits(this.getForwardSpeed());
        n = 37 * n + 7;
        n = 53 * n + Float.floatToIntBits(this.getStrafeSpeed());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerInfo parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerInfo parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerInfo parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerInfo parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerInfo parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerInfo parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerInfo parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_newBuilderForType() {
        return PlayerInfo.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_toBuilder();
    }

    public static Builder newBuilder(PlayerInfo playerInfo) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_toBuilder().mergeFrom(playerInfo);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PlayerInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerInfo> parser() {
        return PARSER;
    }

    public Parser<PlayerInfo> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerInfo com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerInfoOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private PlayerLocation location_;
        private SingleFieldBuilderV3<PlayerLocation, PlayerLocation.Builder, PlayerLocationOrBuilder> locationBuilder_;
        private boolean sneaking_;
        private boolean sprinting_;
        private boolean jumping_;
        private float forwardSpeed_;
        private float strafeSpeed_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PlayerProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerInfo_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PlayerProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerInfo.class, Builder.class);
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
                this.getPlayerUuidFieldBuilder();
                this.getLocationFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.sneaking_ = false;
            this.sprinting_ = false;
            this.jumping_ = false;
            this.forwardSpeed_ = 0.0f;
            this.strafeSpeed_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PlayerProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerInfo_descriptor;
        }

        @Override
        public PlayerInfo com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_getDefaultInstanceForType() {
            return PlayerInfo.getDefaultInstance();
        }

        @Override
        public PlayerInfo com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_build() {
            PlayerInfo playerInfo = this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_buildPartial();
            if (!playerInfo.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerInfo);
            }
            return playerInfo;
        }

        @Override
        public PlayerInfo com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_buildPartial() {
            PlayerInfo playerInfo = new PlayerInfo(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerInfo);
            }
            this.onBuilt();
            return playerInfo;
        }

        private void buildPartial0(PlayerInfo playerInfo) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                playerInfo.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                playerInfo.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                playerInfo.sneaking_ = this.sneaking_;
            }
            if ((n & 8) != 0) {
                playerInfo.sprinting_ = this.sprinting_;
            }
            if ((n & 0x10) != 0) {
                playerInfo.jumping_ = this.jumping_;
            }
            if ((n & 0x20) != 0) {
                playerInfo.forwardSpeed_ = this.forwardSpeed_;
            }
            if ((n & 0x40) != 0) {
                playerInfo.strafeSpeed_ = this.strafeSpeed_;
            }
            PlayerInfo playerInfo2 = playerInfo;
            playerInfo2.bitField0_ = playerInfo2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(Message message) {
            if (message instanceof PlayerInfo) {
                return this.mergeFrom((PlayerInfo)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerInfo playerInfo) {
            if (playerInfo == PlayerInfo.getDefaultInstance()) {
                return this;
            }
            if (playerInfo.hasPlayerUuid()) {
                this.mergePlayerUuid(playerInfo.getPlayerUuid());
            }
            if (playerInfo.hasLocation()) {
                this.mergeLocation(playerInfo.getLocation());
            }
            if (playerInfo.getSneaking()) {
                this.setSneaking(playerInfo.getSneaking());
            }
            if (playerInfo.getSprinting()) {
                this.setSprinting(playerInfo.getSprinting());
            }
            if (playerInfo.getJumping()) {
                this.setJumping(playerInfo.getJumping());
            }
            if (playerInfo.getForwardSpeed() != 0.0f) {
                this.setForwardSpeed(playerInfo.getForwardSpeed());
            }
            if (playerInfo.getStrafeSpeed() != 0.0f) {
                this.setStrafeSpeed(playerInfo.getStrafeSpeed());
            }
            this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeUnknownFields(playerInfo.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block15: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block15;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block15;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block15;
                        }
                        case 24: {
                            this.sneaking_ = codedInputStream.readBool();
                            this.bitField0_ |= 4;
                            continue block15;
                        }
                        case 32: {
                            this.sprinting_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block15;
                        }
                        case 40: {
                            this.jumping_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block15;
                        }
                        case 53: {
                            this.forwardSpeed_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x20;
                            continue block15;
                        }
                        case 61: {
                            this.strafeSpeed_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x40;
                            continue block15;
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
        public boolean hasPlayerUuid() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getPlayerUuid() {
            if (this.playerUuidBuilder_ == null) {
                return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
            }
            return this.playerUuidBuilder_.getMessage();
        }

        public Builder setPlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.playerUuid_ = uuid;
            } else {
                this.playerUuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPlayerUuid(Uuid.Builder builder) {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuid_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.playerUuid_ != null && this.playerUuid_ != Uuid.getDefaultInstance()) {
                    this.getPlayerUuidBuilder().mergeFrom(uuid);
                } else {
                    this.playerUuid_ = uuid;
                }
            } else {
                this.playerUuidBuilder_.mergeFrom(uuid);
            }
            if (this.playerUuid_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlayerUuid() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getPlayerUuidBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getPlayerUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getPlayerUuidOrBuilder() {
            if (this.playerUuidBuilder_ != null) {
                return this.playerUuidBuilder_.getMessageOrBuilder();
            }
            return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getPlayerUuidFieldBuilder() {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuidBuilder_ = new SingleFieldBuilderV3(this.getPlayerUuid(), this.getParentForChildren(), this.isClean());
                this.playerUuid_ = null;
            }
            return this.playerUuidBuilder_;
        }

        @Override
        public boolean hasLocation() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public PlayerLocation getLocation() {
            if (this.locationBuilder_ == null) {
                return this.location_ == null ? PlayerLocation.getDefaultInstance() : this.location_;
            }
            return this.locationBuilder_.getMessage();
        }

        public Builder setLocation(PlayerLocation playerLocation) {
            if (this.locationBuilder_ == null) {
                if (playerLocation == null) {
                    throw new NullPointerException();
                }
                this.location_ = playerLocation;
            } else {
                this.locationBuilder_.setMessage(playerLocation);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setLocation(PlayerLocation.Builder builder) {
            if (this.locationBuilder_ == null) {
                this.location_ = builder.com_lunarclient_apollo_common_v1_PlayerLocation_build();
            } else {
                this.locationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_PlayerLocation_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeLocation(PlayerLocation playerLocation) {
            if (this.locationBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.location_ != null && this.location_ != PlayerLocation.getDefaultInstance()) {
                    this.getLocationBuilder().mergeFrom(playerLocation);
                } else {
                    this.location_ = playerLocation;
                }
            } else {
                this.locationBuilder_.mergeFrom(playerLocation);
            }
            if (this.location_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLocation() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PlayerLocation.Builder getLocationBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getLocationFieldBuilder().getBuilder();
        }

        @Override
        public PlayerLocationOrBuilder getLocationOrBuilder() {
            if (this.locationBuilder_ != null) {
                return this.locationBuilder_.getMessageOrBuilder();
            }
            return this.location_ == null ? PlayerLocation.getDefaultInstance() : this.location_;
        }

        private SingleFieldBuilderV3<PlayerLocation, PlayerLocation.Builder, PlayerLocationOrBuilder> getLocationFieldBuilder() {
            if (this.locationBuilder_ == null) {
                this.locationBuilder_ = new SingleFieldBuilderV3(this.getLocation(), this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            return this.locationBuilder_;
        }

        @Override
        public boolean getSneaking() {
            return this.sneaking_;
        }

        public Builder setSneaking(boolean bl) {
            this.sneaking_ = bl;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearSneaking() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.sneaking_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getSprinting() {
            return this.sprinting_;
        }

        public Builder setSprinting(boolean bl) {
            this.sprinting_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearSprinting() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.sprinting_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getJumping() {
            return this.jumping_;
        }

        public Builder setJumping(boolean bl) {
            this.jumping_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearJumping() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.jumping_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public float getForwardSpeed() {
            return this.forwardSpeed_;
        }

        public Builder setForwardSpeed(float f) {
            this.forwardSpeed_ = f;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearForwardSpeed() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.forwardSpeed_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getStrafeSpeed() {
            return this.strafeSpeed_;
        }

        public Builder setStrafeSpeed(float f) {
            this.strafeSpeed_ = f;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearStrafeSpeed() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.strafeSpeed_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo$Builder_clone();
        }
    }
}

