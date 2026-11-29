/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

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
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettings;
import com.lunarclient.websocket.cosmetic.v1.CustomizableCosmeticSettingsOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.PlayerCosmeticsPushOrBuilder;
import com.lunarclient.websocket.cosmetic.v1.PushProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PlayerCosmeticsPush
extends GeneratedMessageV3
implements PlayerCosmeticsPushOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    final public static int SETTINGS_FIELD_NUMBER = 2;
    private CustomizableCosmeticSettings settings_;
    final public static int LOGO_COLOR_FIELD_NUMBER = 3;
    private Color logoColor_;
    final public static int LOGO_ALWAYS_SHOW_FIELD_NUMBER = 4;
    private boolean logoAlwaysShow_ = false;
    final public static int BADGE_ID_FIELD_NUMBER = 5;
    private int badgeId_ = 0;
    final public static int OUTFIT_UUID_FIELD_NUMBER = 6;
    private Uuid outfitUuid_;
    private byte memoizedIsInitialized = -1;
    final private static PlayerCosmeticsPush DEFAULT_INSTANCE = new PlayerCosmeticsPush();
    final private static Parser<PlayerCosmeticsPush> PARSER = new AbstractParser<PlayerCosmeticsPush>(){

        @Override
        public PlayerCosmeticsPush com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerCosmeticsPush.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PlayerCosmeticsPush(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerCosmeticsPush() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerCosmeticsPush();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PushProto.internal_static_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PushProto.internal_static_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerCosmeticsPush.class, Builder.class);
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
    public boolean hasSettings() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public CustomizableCosmeticSettings getSettings() {
        return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
    }

    @Override
    public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder() {
        return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
    }

    @Override
    public boolean hasLogoColor() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public Color getLogoColor() {
        return this.logoColor_ == null ? Color.getDefaultInstance() : this.logoColor_;
    }

    @Override
    public ColorOrBuilder getLogoColorOrBuilder() {
        return this.logoColor_ == null ? Color.getDefaultInstance() : this.logoColor_;
    }

    @Override
    public boolean getLogoAlwaysShow() {
        return this.logoAlwaysShow_;
    }

    @Override
    public int getBadgeId() {
        return this.badgeId_;
    }

    @Override
    public boolean hasOutfitUuid() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override
    public Uuid getOutfitUuid() {
        return this.outfitUuid_ == null ? Uuid.getDefaultInstance() : this.outfitUuid_;
    }

    @Override
    public UuidOrBuilder getOutfitUuidOrBuilder() {
        return this.outfitUuid_ == null ? Uuid.getDefaultInstance() : this.outfitUuid_;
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
            codedOutputStream.writeMessage(2, this.getSettings());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(3, this.getLogoColor());
        }
        if (this.logoAlwaysShow_) {
            codedOutputStream.writeBool(4, this.logoAlwaysShow_);
        }
        if (this.badgeId_ != 0) {
            codedOutputStream.writeInt32(5, this.badgeId_);
        }
        if ((this.bitField0_ & 8) != 0) {
            codedOutputStream.writeMessage(6, this.getOutfitUuid());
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
            n += CodedOutputStream.computeMessageSize(2, this.getSettings());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getLogoColor());
        }
        if (this.logoAlwaysShow_) {
            n += CodedOutputStream.computeBoolSize(4, this.logoAlwaysShow_);
        }
        if (this.badgeId_ != 0) {
            n += CodedOutputStream.computeInt32Size(5, this.badgeId_);
        }
        if ((this.bitField0_ & 8) != 0) {
            n += CodedOutputStream.computeMessageSize(6, this.getOutfitUuid());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerCosmeticsPush)) {
            return super.equals(object);
        }
        PlayerCosmeticsPush playerCosmeticsPush = (PlayerCosmeticsPush)object;
        if (this.hasPlayerUuid() != playerCosmeticsPush.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(playerCosmeticsPush.getPlayerUuid())) {
            return false;
        }
        if (this.hasSettings() != playerCosmeticsPush.hasSettings()) {
            return false;
        }
        if (this.hasSettings() && !this.getSettings().equals(playerCosmeticsPush.getSettings())) {
            return false;
        }
        if (this.hasLogoColor() != playerCosmeticsPush.hasLogoColor()) {
            return false;
        }
        if (this.hasLogoColor() && !this.getLogoColor().equals(playerCosmeticsPush.getLogoColor())) {
            return false;
        }
        if (this.getLogoAlwaysShow() != playerCosmeticsPush.getLogoAlwaysShow()) {
            return false;
        }
        if (this.getBadgeId() != playerCosmeticsPush.getBadgeId()) {
            return false;
        }
        if (this.hasOutfitUuid() != playerCosmeticsPush.hasOutfitUuid()) {
            return false;
        }
        if (this.hasOutfitUuid() && !this.getOutfitUuid().equals(playerCosmeticsPush.getOutfitUuid())) {
            return false;
        }
        return this.getUnknownFields().equals(playerCosmeticsPush.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerCosmeticsPush.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.hasSettings()) {
            n = 37 * n + 2;
            n = 53 * n + this.getSettings().hashCode();
        }
        if (this.hasLogoColor()) {
            n = 37 * n + 3;
            n = 53 * n + this.getLogoColor().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getLogoAlwaysShow());
        n = 37 * n + 5;
        n = 53 * n + this.getBadgeId();
        if (this.hasOutfitUuid()) {
            n = 37 * n + 6;
            n = 53 * n + this.getOutfitUuid().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerCosmeticsPush parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerCosmeticsPush parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerCosmeticsPush parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerCosmeticsPush parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerCosmeticsPush parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerCosmeticsPush parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerCosmeticsPush parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerCosmeticsPush parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerCosmeticsPush parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerCosmeticsPush parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerCosmeticsPush parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerCosmeticsPush parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_newBuilderForType() {
        return PlayerCosmeticsPush.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_toBuilder();
    }

    public static Builder newBuilder(PlayerCosmeticsPush playerCosmeticsPush) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_toBuilder().mergeFrom(playerCosmeticsPush);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PlayerCosmeticsPush getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerCosmeticsPush> parser() {
        return PARSER;
    }

    public Parser<PlayerCosmeticsPush> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerCosmeticsPush com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerCosmeticsPushOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private CustomizableCosmeticSettings settings_;
        private SingleFieldBuilderV3<CustomizableCosmeticSettings, CustomizableCosmeticSettings.Builder, CustomizableCosmeticSettingsOrBuilder> settingsBuilder_;
        private Color logoColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> logoColorBuilder_;
        private boolean logoAlwaysShow_;
        private int badgeId_;
        private Uuid outfitUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> outfitUuidBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerCosmeticsPush.class, Builder.class);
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
                this.getSettingsFieldBuilder();
                this.getLogoColorFieldBuilder();
                this.getOutfitUuidFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.settings_ = null;
            if (this.settingsBuilder_ != null) {
                this.settingsBuilder_.dispose();
                this.settingsBuilder_ = null;
            }
            this.logoColor_ = null;
            if (this.logoColorBuilder_ != null) {
                this.logoColorBuilder_.dispose();
                this.logoColorBuilder_ = null;
            }
            this.logoAlwaysShow_ = false;
            this.badgeId_ = 0;
            this.outfitUuid_ = null;
            if (this.outfitUuidBuilder_ != null) {
                this.outfitUuidBuilder_.dispose();
                this.outfitUuidBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_descriptor;
        }

        @Override
        public PlayerCosmeticsPush com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_getDefaultInstanceForType() {
            return PlayerCosmeticsPush.getDefaultInstance();
        }

        @Override
        public PlayerCosmeticsPush com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_build() {
            PlayerCosmeticsPush playerCosmeticsPush = this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_buildPartial();
            if (!playerCosmeticsPush.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerCosmeticsPush);
            }
            return playerCosmeticsPush;
        }

        @Override
        public PlayerCosmeticsPush com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_buildPartial() {
            PlayerCosmeticsPush playerCosmeticsPush = new PlayerCosmeticsPush(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerCosmeticsPush);
            }
            this.onBuilt();
            return playerCosmeticsPush;
        }

        private void buildPartial0(PlayerCosmeticsPush playerCosmeticsPush) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                playerCosmeticsPush.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                playerCosmeticsPush.settings_ = this.settingsBuilder_ == null ? this.settings_ : this.settingsBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                playerCosmeticsPush.logoColor_ = this.logoColorBuilder_ == null ? this.logoColor_ : this.logoColorBuilder_.build();
                n2 |= 4;
            }
            if ((n & 8) != 0) {
                playerCosmeticsPush.logoAlwaysShow_ = this.logoAlwaysShow_;
            }
            if ((n & 0x10) != 0) {
                playerCosmeticsPush.badgeId_ = this.badgeId_;
            }
            if ((n & 0x20) != 0) {
                playerCosmeticsPush.outfitUuid_ = this.outfitUuidBuilder_ == null ? this.outfitUuid_ : this.outfitUuidBuilder_.build();
                n2 |= 8;
            }
            PlayerCosmeticsPush playerCosmeticsPush2 = playerCosmeticsPush;
            playerCosmeticsPush2.bitField0_ = playerCosmeticsPush2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(Message message) {
            if (message instanceof PlayerCosmeticsPush) {
                return this.mergeFrom((PlayerCosmeticsPush)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerCosmeticsPush playerCosmeticsPush) {
            if (playerCosmeticsPush == PlayerCosmeticsPush.getDefaultInstance()) {
                return this;
            }
            if (playerCosmeticsPush.hasPlayerUuid()) {
                this.mergePlayerUuid(playerCosmeticsPush.getPlayerUuid());
            }
            if (playerCosmeticsPush.hasSettings()) {
                this.mergeSettings(playerCosmeticsPush.getSettings());
            }
            if (playerCosmeticsPush.hasLogoColor()) {
                this.mergeLogoColor(playerCosmeticsPush.getLogoColor());
            }
            if (playerCosmeticsPush.getLogoAlwaysShow()) {
                this.setLogoAlwaysShow(playerCosmeticsPush.getLogoAlwaysShow());
            }
            if (playerCosmeticsPush.getBadgeId() != 0) {
                this.setBadgeId(playerCosmeticsPush.getBadgeId());
            }
            if (playerCosmeticsPush.hasOutfitUuid()) {
                this.mergeOutfitUuid(playerCosmeticsPush.getOutfitUuid());
            }
            this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeUnknownFields(playerCosmeticsPush.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block14: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block14;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block14;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getSettingsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block14;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getLogoColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block14;
                        }
                        case 32: {
                            this.logoAlwaysShow_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block14;
                        }
                        case 40: {
                            this.badgeId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 0x10;
                            continue block14;
                        }
                        case 50: {
                            codedInputStream.readMessage(this.getOutfitUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x20;
                            continue block14;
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
                this.playerUuid_ = builder.build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.build());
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
        public boolean hasSettings() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public CustomizableCosmeticSettings getSettings() {
            if (this.settingsBuilder_ == null) {
                return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
            }
            return this.settingsBuilder_.getMessage();
        }

        public Builder setSettings(CustomizableCosmeticSettings customizableCosmeticSettings) {
            if (this.settingsBuilder_ == null) {
                if (customizableCosmeticSettings == null) {
                    throw new NullPointerException();
                }
                this.settings_ = customizableCosmeticSettings;
            } else {
                this.settingsBuilder_.setMessage(customizableCosmeticSettings);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setSettings(CustomizableCosmeticSettings.Builder builder) {
            if (this.settingsBuilder_ == null) {
                this.settings_ = builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build();
            } else {
                this.settingsBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v1_CustomizableCosmeticSettings_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeSettings(CustomizableCosmeticSettings customizableCosmeticSettings) {
            if (this.settingsBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.settings_ != null && this.settings_ != CustomizableCosmeticSettings.getDefaultInstance()) {
                    this.getSettingsBuilder().mergeFrom(customizableCosmeticSettings);
                } else {
                    this.settings_ = customizableCosmeticSettings;
                }
            } else {
                this.settingsBuilder_.mergeFrom(customizableCosmeticSettings);
            }
            if (this.settings_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearSettings() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.settings_ = null;
            if (this.settingsBuilder_ != null) {
                this.settingsBuilder_.dispose();
                this.settingsBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public CustomizableCosmeticSettings.Builder getSettingsBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getSettingsFieldBuilder().getBuilder();
        }

        @Override
        public CustomizableCosmeticSettingsOrBuilder getSettingsOrBuilder() {
            if (this.settingsBuilder_ != null) {
                return this.settingsBuilder_.getMessageOrBuilder();
            }
            return this.settings_ == null ? CustomizableCosmeticSettings.getDefaultInstance() : this.settings_;
        }

        private SingleFieldBuilderV3<CustomizableCosmeticSettings, CustomizableCosmeticSettings.Builder, CustomizableCosmeticSettingsOrBuilder> getSettingsFieldBuilder() {
            if (this.settingsBuilder_ == null) {
                this.settingsBuilder_ = new SingleFieldBuilderV3(this.getSettings(), this.getParentForChildren(), this.isClean());
                this.settings_ = null;
            }
            return this.settingsBuilder_;
        }

        @Override
        public boolean hasLogoColor() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Color getLogoColor() {
            if (this.logoColorBuilder_ == null) {
                return this.logoColor_ == null ? Color.getDefaultInstance() : this.logoColor_;
            }
            return this.logoColorBuilder_.getMessage();
        }

        public Builder setLogoColor(Color color) {
            if (this.logoColorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.logoColor_ = color;
            } else {
                this.logoColorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setLogoColor(Color.Builder builder) {
            if (this.logoColorBuilder_ == null) {
                this.logoColor_ = builder.build();
            } else {
                this.logoColorBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeLogoColor(Color color) {
            if (this.logoColorBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.logoColor_ != null && this.logoColor_ != Color.getDefaultInstance()) {
                    this.getLogoColorBuilder().mergeFrom(color);
                } else {
                    this.logoColor_ = color;
                }
            } else {
                this.logoColorBuilder_.mergeFrom(color);
            }
            if (this.logoColor_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLogoColor() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.logoColor_ = null;
            if (this.logoColorBuilder_ != null) {
                this.logoColorBuilder_.dispose();
                this.logoColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getLogoColorBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getLogoColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getLogoColorOrBuilder() {
            if (this.logoColorBuilder_ != null) {
                return this.logoColorBuilder_.getMessageOrBuilder();
            }
            return this.logoColor_ == null ? Color.getDefaultInstance() : this.logoColor_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getLogoColorFieldBuilder() {
            if (this.logoColorBuilder_ == null) {
                this.logoColorBuilder_ = new SingleFieldBuilderV3(this.getLogoColor(), this.getParentForChildren(), this.isClean());
                this.logoColor_ = null;
            }
            return this.logoColorBuilder_;
        }

        @Override
        public boolean getLogoAlwaysShow() {
            return this.logoAlwaysShow_;
        }

        public Builder setLogoAlwaysShow(boolean bl) {
            this.logoAlwaysShow_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearLogoAlwaysShow() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.logoAlwaysShow_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public int getBadgeId() {
            return this.badgeId_;
        }

        public Builder setBadgeId(int n) {
            this.badgeId_ = n;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearBadgeId() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.badgeId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasOutfitUuid() {
            return (this.bitField0_ & 0x20) != 0;
        }

        @Override
        public Uuid getOutfitUuid() {
            if (this.outfitUuidBuilder_ == null) {
                return this.outfitUuid_ == null ? Uuid.getDefaultInstance() : this.outfitUuid_;
            }
            return this.outfitUuidBuilder_.getMessage();
        }

        public Builder setOutfitUuid(Uuid uuid) {
            if (this.outfitUuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.outfitUuid_ = uuid;
            } else {
                this.outfitUuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder setOutfitUuid(Uuid.Builder builder) {
            if (this.outfitUuidBuilder_ == null) {
                this.outfitUuid_ = builder.build();
            } else {
                this.outfitUuidBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder mergeOutfitUuid(Uuid uuid) {
            if (this.outfitUuidBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0 && this.outfitUuid_ != null && this.outfitUuid_ != Uuid.getDefaultInstance()) {
                    this.getOutfitUuidBuilder().mergeFrom(uuid);
                } else {
                    this.outfitUuid_ = uuid;
                }
            } else {
                this.outfitUuidBuilder_.mergeFrom(uuid);
            }
            if (this.outfitUuid_ != null) {
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            return this;
        }

        public Builder clearOutfitUuid() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.outfitUuid_ = null;
            if (this.outfitUuidBuilder_ != null) {
                this.outfitUuidBuilder_.dispose();
                this.outfitUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getOutfitUuidBuilder() {
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this.getOutfitUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getOutfitUuidOrBuilder() {
            if (this.outfitUuidBuilder_ != null) {
                return this.outfitUuidBuilder_.getMessageOrBuilder();
            }
            return this.outfitUuid_ == null ? Uuid.getDefaultInstance() : this.outfitUuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getOutfitUuidFieldBuilder() {
            if (this.outfitUuidBuilder_ == null) {
                this.outfitUuidBuilder_ = new SingleFieldBuilderV3(this.getOutfitUuid(), this.getParentForChildren(), this.isClean());
                this.outfitUuid_ = null;
            }
            return this.outfitUuidBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v1_PlayerCosmeticsPush$Builder_clone();
        }
    }
}

