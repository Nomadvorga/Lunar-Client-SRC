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
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.EquipCondition;
import com.lunarclient.websocket.cosmetic.v2.EquipConditionOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmetic;
import com.lunarclient.websocket.cosmetic.v2.EquippedCosmeticOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.PlayerCosmeticsPushV2OrBuilder;
import com.lunarclient.websocket.cosmetic.v2.PushProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PlayerCosmeticsPushV2
extends GeneratedMessageV3
implements PlayerCosmeticsPushV2OrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    final public static int LOGO_COLOR_FIELD_NUMBER = 2;
    private Color logoColor_;
    final public static int LOGO_ALWAYS_SHOW_FIELD_NUMBER = 3;
    private boolean logoAlwaysShow_ = false;
    final public static int PLUS_COLOR_FIELD_NUMBER = 4;
    private Color plusColor_;
    final public static int CONDITIONAL_COSMETICS_FIELD_NUMBER = 5;
    private List<ConditionalCosmetics> conditionalCosmetics_;
    final public static int DEFAULT_COSMETICS_FIELD_NUMBER = 6;
    private List<EquippedCosmetic> defaultCosmetics_;
    final public static int BADGE_ID_FIELD_NUMBER = 7;
    private int badgeId_ = 0;
    final public static int OUTFIT_UUID_FIELD_NUMBER = 8;
    private Uuid outfitUuid_;
    private byte memoizedIsInitialized = -1;
    final private static PlayerCosmeticsPushV2 DEFAULT_INSTANCE = new PlayerCosmeticsPushV2();
    final private static Parser<PlayerCosmeticsPushV2> PARSER = new AbstractParser<PlayerCosmeticsPushV2>(){

        @Override
        public PlayerCosmeticsPushV2 com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerCosmeticsPushV2.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PlayerCosmeticsPushV2(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerCosmeticsPushV2() {
        super();
        this.conditionalCosmetics_ = Collections.emptyList();
        this.defaultCosmetics_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerCosmeticsPushV2();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerCosmeticsPushV2.class, Builder.class);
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
    public boolean hasLogoColor() {
        return (this.bitField0_ & 2) != 0;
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
    public boolean hasPlusColor() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public Color getPlusColor() {
        return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
    }

    @Override
    public ColorOrBuilder getPlusColorOrBuilder() {
        return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
    }

    @Override
    public List<ConditionalCosmetics> getConditionalCosmeticsList() {
        return this.conditionalCosmetics_;
    }

    @Override
    public List<? extends ConditionalCosmeticsOrBuilder> getConditionalCosmeticsOrBuilderList() {
        return this.conditionalCosmetics_;
    }

    @Override
    public int getConditionalCosmeticsCount() {
        return this.conditionalCosmetics_.size();
    }

    @Override
    public ConditionalCosmetics getConditionalCosmetics(int n) {
        return this.conditionalCosmetics_.get(n);
    }

    @Override
    public ConditionalCosmeticsOrBuilder getConditionalCosmeticsOrBuilder(int n) {
        return this.conditionalCosmetics_.get(n);
    }

    @Override
    public List<EquippedCosmetic> getDefaultCosmeticsList() {
        return this.defaultCosmetics_;
    }

    @Override
    public List<? extends EquippedCosmeticOrBuilder> getDefaultCosmeticsOrBuilderList() {
        return this.defaultCosmetics_;
    }

    @Override
    public int getDefaultCosmeticsCount() {
        return this.defaultCosmetics_.size();
    }

    @Override
    public EquippedCosmetic getDefaultCosmetics(int n) {
        return this.defaultCosmetics_.get(n);
    }

    @Override
    public EquippedCosmeticOrBuilder getDefaultCosmeticsOrBuilder(int n) {
        return this.defaultCosmetics_.get(n);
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
        int n;
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getLogoColor());
        }
        if (this.logoAlwaysShow_) {
            codedOutputStream.writeBool(3, this.logoAlwaysShow_);
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(4, this.getPlusColor());
        }
        for (n = 0; n < this.conditionalCosmetics_.size(); ++n) {
            codedOutputStream.writeMessage(5, this.conditionalCosmetics_.get(n));
        }
        for (n = 0; n < this.defaultCosmetics_.size(); ++n) {
            codedOutputStream.writeMessage(6, this.defaultCosmetics_.get(n));
        }
        if (this.badgeId_ != 0) {
            codedOutputStream.writeInt32(7, this.badgeId_);
        }
        if ((this.bitField0_ & 8) != 0) {
            codedOutputStream.writeMessage(8, this.getOutfitUuid());
        }
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n;
        int n2 = this.memoizedSize;
        if (n2 != -1) {
            return n2;
        }
        n2 = 0;
        if ((this.bitField0_ & 1) != 0) {
            n2 += CodedOutputStream.computeMessageSize(1, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            n2 += CodedOutputStream.computeMessageSize(2, this.getLogoColor());
        }
        if (this.logoAlwaysShow_) {
            n2 += CodedOutputStream.computeBoolSize(3, this.logoAlwaysShow_);
        }
        if ((this.bitField0_ & 4) != 0) {
            n2 += CodedOutputStream.computeMessageSize(4, this.getPlusColor());
        }
        for (n = 0; n < this.conditionalCosmetics_.size(); ++n) {
            n2 += CodedOutputStream.computeMessageSize(5, this.conditionalCosmetics_.get(n));
        }
        for (n = 0; n < this.defaultCosmetics_.size(); ++n) {
            n2 += CodedOutputStream.computeMessageSize(6, this.defaultCosmetics_.get(n));
        }
        if (this.badgeId_ != 0) {
            n2 += CodedOutputStream.computeInt32Size(7, this.badgeId_);
        }
        if ((this.bitField0_ & 8) != 0) {
            n2 += CodedOutputStream.computeMessageSize(8, this.getOutfitUuid());
        }
        this.memoizedSize = n2 += this.getUnknownFields().getSerializedSize();
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerCosmeticsPushV2)) {
            return super.equals(object);
        }
        PlayerCosmeticsPushV2 playerCosmeticsPushV2 = (PlayerCosmeticsPushV2)object;
        if (this.hasPlayerUuid() != playerCosmeticsPushV2.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(playerCosmeticsPushV2.getPlayerUuid())) {
            return false;
        }
        if (this.hasLogoColor() != playerCosmeticsPushV2.hasLogoColor()) {
            return false;
        }
        if (this.hasLogoColor() && !this.getLogoColor().equals(playerCosmeticsPushV2.getLogoColor())) {
            return false;
        }
        if (this.getLogoAlwaysShow() != playerCosmeticsPushV2.getLogoAlwaysShow()) {
            return false;
        }
        if (this.hasPlusColor() != playerCosmeticsPushV2.hasPlusColor()) {
            return false;
        }
        if (this.hasPlusColor() && !this.getPlusColor().equals(playerCosmeticsPushV2.getPlusColor())) {
            return false;
        }
        if (!this.getConditionalCosmeticsList().equals(playerCosmeticsPushV2.getConditionalCosmeticsList())) {
            return false;
        }
        if (!this.getDefaultCosmeticsList().equals(playerCosmeticsPushV2.getDefaultCosmeticsList())) {
            return false;
        }
        if (this.getBadgeId() != playerCosmeticsPushV2.getBadgeId()) {
            return false;
        }
        if (this.hasOutfitUuid() != playerCosmeticsPushV2.hasOutfitUuid()) {
            return false;
        }
        if (this.hasOutfitUuid() && !this.getOutfitUuid().equals(playerCosmeticsPushV2.getOutfitUuid())) {
            return false;
        }
        return this.getUnknownFields().equals(playerCosmeticsPushV2.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerCosmeticsPushV2.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.hasLogoColor()) {
            n = 37 * n + 2;
            n = 53 * n + this.getLogoColor().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getLogoAlwaysShow());
        if (this.hasPlusColor()) {
            n = 37 * n + 4;
            n = 53 * n + this.getPlusColor().hashCode();
        }
        if (this.getConditionalCosmeticsCount() > 0) {
            n = 37 * n + 5;
            n = 53 * n + this.getConditionalCosmeticsList().hashCode();
        }
        if (this.getDefaultCosmeticsCount() > 0) {
            n = 37 * n + 6;
            n = 53 * n + this.getDefaultCosmeticsList().hashCode();
        }
        n = 37 * n + 7;
        n = 53 * n + this.getBadgeId();
        if (this.hasOutfitUuid()) {
            n = 37 * n + 8;
            n = 53 * n + this.getOutfitUuid().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerCosmeticsPushV2 parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerCosmeticsPushV2 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerCosmeticsPushV2 parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerCosmeticsPushV2 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerCosmeticsPushV2 parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerCosmeticsPushV2 parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerCosmeticsPushV2 parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerCosmeticsPushV2 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerCosmeticsPushV2 parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerCosmeticsPushV2 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerCosmeticsPushV2 parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerCosmeticsPushV2 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_newBuilderForType() {
        return PlayerCosmeticsPushV2.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_toBuilder();
    }

    public static Builder newBuilder(PlayerCosmeticsPushV2 playerCosmeticsPushV2) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_toBuilder().mergeFrom(playerCosmeticsPushV2);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PlayerCosmeticsPushV2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerCosmeticsPushV2> parser() {
        return PARSER;
    }

    public Parser<PlayerCosmeticsPushV2> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerCosmeticsPushV2 com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerCosmeticsPushV2OrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private Color logoColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> logoColorBuilder_;
        private boolean logoAlwaysShow_;
        private Color plusColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> plusColorBuilder_;
        private List<ConditionalCosmetics> conditionalCosmetics_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<ConditionalCosmetics, ConditionalCosmetics.Builder, ConditionalCosmeticsOrBuilder> conditionalCosmeticsBuilder_;
        private List<EquippedCosmetic> defaultCosmetics_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EquippedCosmetic, EquippedCosmetic.Builder, EquippedCosmeticOrBuilder> defaultCosmeticsBuilder_;
        private int badgeId_;
        private Uuid outfitUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> outfitUuidBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerCosmeticsPushV2.class, Builder.class);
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
                this.getLogoColorFieldBuilder();
                this.getPlusColorFieldBuilder();
                this.getConditionalCosmeticsFieldBuilder();
                this.getDefaultCosmeticsFieldBuilder();
                this.getOutfitUuidFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.logoColor_ = null;
            if (this.logoColorBuilder_ != null) {
                this.logoColorBuilder_.dispose();
                this.logoColorBuilder_ = null;
            }
            this.logoAlwaysShow_ = false;
            this.plusColor_ = null;
            if (this.plusColorBuilder_ != null) {
                this.plusColorBuilder_.dispose();
                this.plusColorBuilder_ = null;
            }
            if (this.conditionalCosmeticsBuilder_ == null) {
                this.conditionalCosmetics_ = Collections.emptyList();
            } else {
                this.conditionalCosmetics_ = null;
                this.conditionalCosmeticsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFEF;
            if (this.defaultCosmeticsBuilder_ == null) {
                this.defaultCosmetics_ = Collections.emptyList();
            } else {
                this.defaultCosmetics_ = null;
                this.defaultCosmeticsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFDF;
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
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_descriptor;
        }

        @Override
        public PlayerCosmeticsPushV2 com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_getDefaultInstanceForType() {
            return PlayerCosmeticsPushV2.getDefaultInstance();
        }

        @Override
        public PlayerCosmeticsPushV2 com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_build() {
            PlayerCosmeticsPushV2 playerCosmeticsPushV2 = this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_buildPartial();
            if (!playerCosmeticsPushV2.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerCosmeticsPushV2);
            }
            return playerCosmeticsPushV2;
        }

        @Override
        public PlayerCosmeticsPushV2 com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_buildPartial() {
            PlayerCosmeticsPushV2 playerCosmeticsPushV2 = new PlayerCosmeticsPushV2(this);
            this.buildPartialRepeatedFields(playerCosmeticsPushV2);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerCosmeticsPushV2);
            }
            this.onBuilt();
            return playerCosmeticsPushV2;
        }

        private void buildPartialRepeatedFields(PlayerCosmeticsPushV2 playerCosmeticsPushV2) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                if ((this.bitField0_ & 0x10) != 0) {
                    this.conditionalCosmetics_ = Collections.unmodifiableList(this.conditionalCosmetics_);
                    this.bitField0_ &= 0xFFFFFFEF;
                }
                playerCosmeticsPushV2.conditionalCosmetics_ = this.conditionalCosmetics_;
            } else {
                playerCosmeticsPushV2.conditionalCosmetics_ = this.conditionalCosmeticsBuilder_.build();
            }
            if (this.defaultCosmeticsBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0) {
                    this.defaultCosmetics_ = Collections.unmodifiableList(this.defaultCosmetics_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                playerCosmeticsPushV2.defaultCosmetics_ = this.defaultCosmetics_;
            } else {
                playerCosmeticsPushV2.defaultCosmetics_ = this.defaultCosmeticsBuilder_.build();
            }
        }

        private void buildPartial0(PlayerCosmeticsPushV2 playerCosmeticsPushV2) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                playerCosmeticsPushV2.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                playerCosmeticsPushV2.logoColor_ = this.logoColorBuilder_ == null ? this.logoColor_ : this.logoColorBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                playerCosmeticsPushV2.logoAlwaysShow_ = this.logoAlwaysShow_;
            }
            if ((n & 8) != 0) {
                playerCosmeticsPushV2.plusColor_ = this.plusColorBuilder_ == null ? this.plusColor_ : this.plusColorBuilder_.build();
                n2 |= 4;
            }
            if ((n & 0x40) != 0) {
                playerCosmeticsPushV2.badgeId_ = this.badgeId_;
            }
            if ((n & 0x80) != 0) {
                playerCosmeticsPushV2.outfitUuid_ = this.outfitUuidBuilder_ == null ? this.outfitUuid_ : this.outfitUuidBuilder_.build();
                n2 |= 8;
            }
            PlayerCosmeticsPushV2 playerCosmeticsPushV22 = playerCosmeticsPushV2;
            playerCosmeticsPushV22.bitField0_ = playerCosmeticsPushV22.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(Message message) {
            if (message instanceof PlayerCosmeticsPushV2) {
                return this.mergeFrom((PlayerCosmeticsPushV2)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerCosmeticsPushV2 playerCosmeticsPushV2) {
            if (playerCosmeticsPushV2 == PlayerCosmeticsPushV2.getDefaultInstance()) {
                return this;
            }
            if (playerCosmeticsPushV2.hasPlayerUuid()) {
                this.mergePlayerUuid(playerCosmeticsPushV2.getPlayerUuid());
            }
            if (playerCosmeticsPushV2.hasLogoColor()) {
                this.mergeLogoColor(playerCosmeticsPushV2.getLogoColor());
            }
            if (playerCosmeticsPushV2.getLogoAlwaysShow()) {
                this.setLogoAlwaysShow(playerCosmeticsPushV2.getLogoAlwaysShow());
            }
            if (playerCosmeticsPushV2.hasPlusColor()) {
                this.mergePlusColor(playerCosmeticsPushV2.getPlusColor());
            }
            if (this.conditionalCosmeticsBuilder_ == null) {
                if (!playerCosmeticsPushV2.conditionalCosmetics_.isEmpty()) {
                    if (this.conditionalCosmetics_.isEmpty()) {
                        this.conditionalCosmetics_ = playerCosmeticsPushV2.conditionalCosmetics_;
                        this.bitField0_ &= 0xFFFFFFEF;
                    } else {
                        this.ensureConditionalCosmeticsIsMutable();
                        this.conditionalCosmetics_.addAll(playerCosmeticsPushV2.conditionalCosmetics_);
                    }
                    this.onChanged();
                }
            } else if (!playerCosmeticsPushV2.conditionalCosmetics_.isEmpty()) {
                if (this.conditionalCosmeticsBuilder_.isEmpty()) {
                    this.conditionalCosmeticsBuilder_.dispose();
                    this.conditionalCosmeticsBuilder_ = null;
                    this.conditionalCosmetics_ = playerCosmeticsPushV2.conditionalCosmetics_;
                    this.bitField0_ &= 0xFFFFFFEF;
                    this.conditionalCosmeticsBuilder_ = alwaysUseFieldBuilders ? this.getConditionalCosmeticsFieldBuilder() : null;
                } else {
                    this.conditionalCosmeticsBuilder_.addAllMessages(playerCosmeticsPushV2.conditionalCosmetics_);
                }
            }
            if (this.defaultCosmeticsBuilder_ == null) {
                if (!playerCosmeticsPushV2.defaultCosmetics_.isEmpty()) {
                    if (this.defaultCosmetics_.isEmpty()) {
                        this.defaultCosmetics_ = playerCosmeticsPushV2.defaultCosmetics_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    } else {
                        this.ensureDefaultCosmeticsIsMutable();
                        this.defaultCosmetics_.addAll(playerCosmeticsPushV2.defaultCosmetics_);
                    }
                    this.onChanged();
                }
            } else if (!playerCosmeticsPushV2.defaultCosmetics_.isEmpty()) {
                if (this.defaultCosmeticsBuilder_.isEmpty()) {
                    this.defaultCosmeticsBuilder_.dispose();
                    this.defaultCosmeticsBuilder_ = null;
                    this.defaultCosmetics_ = playerCosmeticsPushV2.defaultCosmetics_;
                    this.bitField0_ &= 0xFFFFFFDF;
                    this.defaultCosmeticsBuilder_ = alwaysUseFieldBuilders ? this.getDefaultCosmeticsFieldBuilder() : null;
                } else {
                    this.defaultCosmeticsBuilder_.addAllMessages(playerCosmeticsPushV2.defaultCosmetics_);
                }
            }
            if (playerCosmeticsPushV2.getBadgeId() != 0) {
                this.setBadgeId(playerCosmeticsPushV2.getBadgeId());
            }
            if (playerCosmeticsPushV2.hasOutfitUuid()) {
                this.mergeOutfitUuid(playerCosmeticsPushV2.getOutfitUuid());
            }
            this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeUnknownFields(playerCosmeticsPushV2.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block16;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getLogoColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block16;
                        }
                        case 24: {
                            this.logoAlwaysShow_ = codedInputStream.readBool();
                            this.bitField0_ |= 4;
                            continue block16;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getPlusColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block16;
                        }
                        case 42: {
                            GeneratedMessageV3 generatedMessageV3 = codedInputStream.readMessage(ConditionalCosmetics.parser(), extensionRegistryLite);
                            if (this.conditionalCosmeticsBuilder_ == null) {
                                this.ensureConditionalCosmeticsIsMutable();
                                this.conditionalCosmetics_.add((ConditionalCosmetics)generatedMessageV3);
                                continue block16;
                            }
                            this.conditionalCosmeticsBuilder_.addMessage((ConditionalCosmetics)generatedMessageV3);
                            continue block16;
                        }
                        case 50: {
                            GeneratedMessageV3 generatedMessageV3 = codedInputStream.readMessage(EquippedCosmetic.parser(), extensionRegistryLite);
                            if (this.defaultCosmeticsBuilder_ == null) {
                                this.ensureDefaultCosmeticsIsMutable();
                                this.defaultCosmetics_.add((EquippedCosmetic)generatedMessageV3);
                                continue block16;
                            }
                            this.defaultCosmeticsBuilder_.addMessage((EquippedCosmetic)generatedMessageV3);
                            continue block16;
                        }
                        case 56: {
                            this.badgeId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 0x40;
                            continue block16;
                        }
                        case 66: {
                            codedInputStream.readMessage(this.getOutfitUuidFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasLogoColor() {
            return (this.bitField0_ & 2) != 0;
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setLogoColor(Color.Builder builder) {
            if (this.logoColorBuilder_ == null) {
                this.logoColor_ = builder.build();
            } else {
                this.logoColorBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeLogoColor(Color color) {
            if (this.logoColorBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.logoColor_ != null && this.logoColor_ != Color.getDefaultInstance()) {
                    this.getLogoColorBuilder().mergeFrom(color);
                } else {
                    this.logoColor_ = color;
                }
            } else {
                this.logoColorBuilder_.mergeFrom(color);
            }
            if (this.logoColor_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLogoColor() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.logoColor_ = null;
            if (this.logoColorBuilder_ != null) {
                this.logoColorBuilder_.dispose();
                this.logoColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getLogoColorBuilder() {
            this.bitField0_ |= 2;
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
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearLogoAlwaysShow() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.logoAlwaysShow_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasPlusColor() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override
        public Color getPlusColor() {
            if (this.plusColorBuilder_ == null) {
                return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
            }
            return this.plusColorBuilder_.getMessage();
        }

        public Builder setPlusColor(Color color) {
            if (this.plusColorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.plusColor_ = color;
            } else {
                this.plusColorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setPlusColor(Color.Builder builder) {
            if (this.plusColorBuilder_ == null) {
                this.plusColor_ = builder.build();
            } else {
                this.plusColorBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergePlusColor(Color color) {
            if (this.plusColorBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.plusColor_ != null && this.plusColor_ != Color.getDefaultInstance()) {
                    this.getPlusColorBuilder().mergeFrom(color);
                } else {
                    this.plusColor_ = color;
                }
            } else {
                this.plusColorBuilder_.mergeFrom(color);
            }
            if (this.plusColor_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlusColor() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.plusColor_ = null;
            if (this.plusColorBuilder_ != null) {
                this.plusColorBuilder_.dispose();
                this.plusColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getPlusColorBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return this.getPlusColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getPlusColorOrBuilder() {
            if (this.plusColorBuilder_ != null) {
                return this.plusColorBuilder_.getMessageOrBuilder();
            }
            return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getPlusColorFieldBuilder() {
            if (this.plusColorBuilder_ == null) {
                this.plusColorBuilder_ = new SingleFieldBuilderV3(this.getPlusColor(), this.getParentForChildren(), this.isClean());
                this.plusColor_ = null;
            }
            return this.plusColorBuilder_;
        }

        private void ensureConditionalCosmeticsIsMutable() {
            if ((this.bitField0_ & 0x10) == 0) {
                this.conditionalCosmetics_ = new ArrayList<ConditionalCosmetics>(this.conditionalCosmetics_);
                this.bitField0_ |= 0x10;
            }
        }

        @Override
        public List<ConditionalCosmetics> getConditionalCosmeticsList() {
            if (this.conditionalCosmeticsBuilder_ == null) {
                return Collections.unmodifiableList(this.conditionalCosmetics_);
            }
            return this.conditionalCosmeticsBuilder_.getMessageList();
        }

        @Override
        public int getConditionalCosmeticsCount() {
            if (this.conditionalCosmeticsBuilder_ == null) {
                return this.conditionalCosmetics_.size();
            }
            return this.conditionalCosmeticsBuilder_.getCount();
        }

        @Override
        public ConditionalCosmetics getConditionalCosmetics(int n) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                return this.conditionalCosmetics_.get(n);
            }
            return this.conditionalCosmeticsBuilder_.getMessage(n);
        }

        public Builder setConditionalCosmetics(int n, ConditionalCosmetics conditionalCosmetics) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                if (conditionalCosmetics == null) {
                    throw new NullPointerException();
                }
                this.ensureConditionalCosmeticsIsMutable();
                this.conditionalCosmetics_.set(n, conditionalCosmetics);
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.setMessage(n, conditionalCosmetics);
            }
            return this;
        }

        public Builder setConditionalCosmetics(int n, ConditionalCosmetics.Builder builder) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                this.ensureConditionalCosmeticsIsMutable();
                this.conditionalCosmetics_.set(n, builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build());
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build());
            }
            return this;
        }

        public Builder addConditionalCosmetics(ConditionalCosmetics conditionalCosmetics) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                if (conditionalCosmetics == null) {
                    throw new NullPointerException();
                }
                this.ensureConditionalCosmeticsIsMutable();
                this.conditionalCosmetics_.add(conditionalCosmetics);
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.addMessage(conditionalCosmetics);
            }
            return this;
        }

        public Builder addConditionalCosmetics(int n, ConditionalCosmetics conditionalCosmetics) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                if (conditionalCosmetics == null) {
                    throw new NullPointerException();
                }
                this.ensureConditionalCosmeticsIsMutable();
                this.conditionalCosmetics_.add(n, conditionalCosmetics);
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.addMessage(n, conditionalCosmetics);
            }
            return this;
        }

        public Builder addConditionalCosmetics(ConditionalCosmetics.Builder builder) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                this.ensureConditionalCosmeticsIsMutable();
                this.conditionalCosmetics_.add(builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build());
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build());
            }
            return this;
        }

        public Builder addConditionalCosmetics(int n, ConditionalCosmetics.Builder builder) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                this.ensureConditionalCosmeticsIsMutable();
                this.conditionalCosmetics_.add(n, builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build());
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build());
            }
            return this;
        }

        public Builder addAllConditionalCosmetics(Iterable<? extends ConditionalCosmetics> iterable) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                this.ensureConditionalCosmeticsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.conditionalCosmetics_);
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearConditionalCosmetics() {
            if (this.conditionalCosmeticsBuilder_ == null) {
                this.conditionalCosmetics_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFEF;
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.clear();
            }
            return this;
        }

        public Builder removeConditionalCosmetics(int n) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                this.ensureConditionalCosmeticsIsMutable();
                this.conditionalCosmetics_.remove(n);
                this.onChanged();
            } else {
                this.conditionalCosmeticsBuilder_.remove(n);
            }
            return this;
        }

        public ConditionalCosmetics.Builder getConditionalCosmeticsBuilder(int n) {
            return this.getConditionalCosmeticsFieldBuilder().getBuilder(n);
        }

        @Override
        public ConditionalCosmeticsOrBuilder getConditionalCosmeticsOrBuilder(int n) {
            if (this.conditionalCosmeticsBuilder_ == null) {
                return this.conditionalCosmetics_.get(n);
            }
            return this.conditionalCosmeticsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends ConditionalCosmeticsOrBuilder> getConditionalCosmeticsOrBuilderList() {
            if (this.conditionalCosmeticsBuilder_ != null) {
                return this.conditionalCosmeticsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.conditionalCosmetics_);
        }

        public ConditionalCosmetics.Builder addConditionalCosmeticsBuilder() {
            return this.getConditionalCosmeticsFieldBuilder().addBuilder(ConditionalCosmetics.getDefaultInstance());
        }

        public ConditionalCosmetics.Builder addConditionalCosmeticsBuilder(int n) {
            return this.getConditionalCosmeticsFieldBuilder().addBuilder(n, ConditionalCosmetics.getDefaultInstance());
        }

        public List<ConditionalCosmetics.Builder> getConditionalCosmeticsBuilderList() {
            return this.getConditionalCosmeticsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<ConditionalCosmetics, ConditionalCosmetics.Builder, ConditionalCosmeticsOrBuilder> getConditionalCosmeticsFieldBuilder() {
            if (this.conditionalCosmeticsBuilder_ == null) {
                this.conditionalCosmeticsBuilder_ = new RepeatedFieldBuilderV3(this.conditionalCosmetics_, (this.bitField0_ & 0x10) != 0, this.getParentForChildren(), this.isClean());
                this.conditionalCosmetics_ = null;
            }
            return this.conditionalCosmeticsBuilder_;
        }

        private void ensureDefaultCosmeticsIsMutable() {
            if ((this.bitField0_ & 0x20) == 0) {
                this.defaultCosmetics_ = new ArrayList<EquippedCosmetic>(this.defaultCosmetics_);
                this.bitField0_ |= 0x20;
            }
        }

        @Override
        public List<EquippedCosmetic> getDefaultCosmeticsList() {
            if (this.defaultCosmeticsBuilder_ == null) {
                return Collections.unmodifiableList(this.defaultCosmetics_);
            }
            return this.defaultCosmeticsBuilder_.getMessageList();
        }

        @Override
        public int getDefaultCosmeticsCount() {
            if (this.defaultCosmeticsBuilder_ == null) {
                return this.defaultCosmetics_.size();
            }
            return this.defaultCosmeticsBuilder_.getCount();
        }

        @Override
        public EquippedCosmetic getDefaultCosmetics(int n) {
            if (this.defaultCosmeticsBuilder_ == null) {
                return this.defaultCosmetics_.get(n);
            }
            return this.defaultCosmeticsBuilder_.getMessage(n);
        }

        public Builder setDefaultCosmetics(int n, EquippedCosmetic equippedCosmetic) {
            if (this.defaultCosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureDefaultCosmeticsIsMutable();
                this.defaultCosmetics_.set(n, equippedCosmetic);
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.setMessage(n, equippedCosmetic);
            }
            return this;
        }

        public Builder setDefaultCosmetics(int n, EquippedCosmetic.Builder builder) {
            if (this.defaultCosmeticsBuilder_ == null) {
                this.ensureDefaultCosmeticsIsMutable();
                this.defaultCosmetics_.set(n, builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.setMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addDefaultCosmetics(EquippedCosmetic equippedCosmetic) {
            if (this.defaultCosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureDefaultCosmeticsIsMutable();
                this.defaultCosmetics_.add(equippedCosmetic);
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.addMessage(equippedCosmetic);
            }
            return this;
        }

        public Builder addDefaultCosmetics(int n, EquippedCosmetic equippedCosmetic) {
            if (this.defaultCosmeticsBuilder_ == null) {
                if (equippedCosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureDefaultCosmeticsIsMutable();
                this.defaultCosmetics_.add(n, equippedCosmetic);
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.addMessage(n, equippedCosmetic);
            }
            return this;
        }

        public Builder addDefaultCosmetics(EquippedCosmetic.Builder builder) {
            if (this.defaultCosmeticsBuilder_ == null) {
                this.ensureDefaultCosmeticsIsMutable();
                this.defaultCosmetics_.add(builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.addMessage(builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addDefaultCosmetics(int n, EquippedCosmetic.Builder builder) {
            if (this.defaultCosmeticsBuilder_ == null) {
                this.ensureDefaultCosmeticsIsMutable();
                this.defaultCosmetics_.add(n, builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.addMessage(n, builder.com_lunarclient_websocket_cosmetic_v2_EquippedCosmetic_build());
            }
            return this;
        }

        public Builder addAllDefaultCosmetics(Iterable<? extends EquippedCosmetic> iterable) {
            if (this.defaultCosmeticsBuilder_ == null) {
                this.ensureDefaultCosmeticsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.defaultCosmetics_);
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearDefaultCosmetics() {
            if (this.defaultCosmeticsBuilder_ == null) {
                this.defaultCosmetics_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFDF;
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.clear();
            }
            return this;
        }

        public Builder removeDefaultCosmetics(int n) {
            if (this.defaultCosmeticsBuilder_ == null) {
                this.ensureDefaultCosmeticsIsMutable();
                this.defaultCosmetics_.remove(n);
                this.onChanged();
            } else {
                this.defaultCosmeticsBuilder_.remove(n);
            }
            return this;
        }

        public EquippedCosmetic.Builder getDefaultCosmeticsBuilder(int n) {
            return this.getDefaultCosmeticsFieldBuilder().getBuilder(n);
        }

        @Override
        public EquippedCosmeticOrBuilder getDefaultCosmeticsOrBuilder(int n) {
            if (this.defaultCosmeticsBuilder_ == null) {
                return this.defaultCosmetics_.get(n);
            }
            return this.defaultCosmeticsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends EquippedCosmeticOrBuilder> getDefaultCosmeticsOrBuilderList() {
            if (this.defaultCosmeticsBuilder_ != null) {
                return this.defaultCosmeticsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.defaultCosmetics_);
        }

        public EquippedCosmetic.Builder addDefaultCosmeticsBuilder() {
            return this.getDefaultCosmeticsFieldBuilder().addBuilder(EquippedCosmetic.getDefaultInstance());
        }

        public EquippedCosmetic.Builder addDefaultCosmeticsBuilder(int n) {
            return this.getDefaultCosmeticsFieldBuilder().addBuilder(n, EquippedCosmetic.getDefaultInstance());
        }

        public List<EquippedCosmetic.Builder> getDefaultCosmeticsBuilderList() {
            return this.getDefaultCosmeticsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<EquippedCosmetic, EquippedCosmetic.Builder, EquippedCosmeticOrBuilder> getDefaultCosmeticsFieldBuilder() {
            if (this.defaultCosmeticsBuilder_ == null) {
                this.defaultCosmeticsBuilder_ = new RepeatedFieldBuilderV3(this.defaultCosmetics_, (this.bitField0_ & 0x20) != 0, this.getParentForChildren(), this.isClean());
                this.defaultCosmetics_ = null;
            }
            return this.defaultCosmeticsBuilder_;
        }

        @Override
        public int getBadgeId() {
            return this.badgeId_;
        }

        public Builder setBadgeId(int n) {
            this.badgeId_ = n;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearBadgeId() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.badgeId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasOutfitUuid() {
            return (this.bitField0_ & 0x80) != 0;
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
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder setOutfitUuid(Uuid.Builder builder) {
            if (this.outfitUuidBuilder_ == null) {
                this.outfitUuid_ = builder.build();
            } else {
                this.outfitUuidBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder mergeOutfitUuid(Uuid uuid) {
            if (this.outfitUuidBuilder_ == null) {
                if ((this.bitField0_ & 0x80) != 0 && this.outfitUuid_ != null && this.outfitUuid_ != Uuid.getDefaultInstance()) {
                    this.getOutfitUuidBuilder().mergeFrom(uuid);
                } else {
                    this.outfitUuid_ = uuid;
                }
            } else {
                this.outfitUuidBuilder_.mergeFrom(uuid);
            }
            if (this.outfitUuid_ != null) {
                this.bitField0_ |= 0x80;
                this.onChanged();
            }
            return this;
        }

        public Builder clearOutfitUuid() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.outfitUuid_ = null;
            if (this.outfitUuidBuilder_ != null) {
                this.outfitUuidBuilder_.dispose();
                this.outfitUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getOutfitUuidBuilder() {
            this.bitField0_ |= 0x80;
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
        public final Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$Builder_clone();
        }
    }

    public static final class ConditionalCosmetics
    extends GeneratedMessageV3
    implements ConditionalCosmeticsOrBuilder {
        final private static long serialVersionUID = 0L;
        private int bitField0_;
        final public static int EQUIP_CONDITION_FIELD_NUMBER = 1;
        private EquipCondition equipCondition_;
        final public static int COSMETICS_FIELD_NUMBER = 2;
        private List<EquippedCosmetic> cosmetics_;
        private byte memoizedIsInitialized = -1;
        final private static ConditionalCosmetics DEFAULT_INSTANCE = new ConditionalCosmetics();
        final private static Parser<ConditionalCosmetics> PARSER = new AbstractParser<ConditionalCosmetics>(){

            @Override
            public ConditionalCosmetics com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Builder builder = ConditionalCosmetics.newBuilder();
                try {
                    builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
                }
                catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                    throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_buildPartial());
                }
                catch (UninitializedMessageException uninitializedMessageException) {
                    throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_buildPartial());
                }
                catch (IOException iOException) {
                    throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_buildPartial());
                }
                return builder.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_buildPartial();
            }

            @Override
            public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_parsePartialFrom(codedInputStream, extensionRegistryLite);
            }
        };

        private ConditionalCosmetics(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private ConditionalCosmetics() {
            super();
            this.cosmetics_ = Collections.emptyList();
        }

        @Override
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ConditionalCosmetics();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_ConditionalCosmetics_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_ConditionalCosmetics_fieldAccessorTable.ensureFieldAccessorsInitialized(ConditionalCosmetics.class, Builder.class);
        }

        @Override
        public boolean hasEquipCondition() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public EquipCondition getEquipCondition() {
            return this.equipCondition_ == null ? EquipCondition.getDefaultInstance() : this.equipCondition_;
        }

        @Override
        public EquipConditionOrBuilder getEquipConditionOrBuilder() {
            return this.equipCondition_ == null ? EquipCondition.getDefaultInstance() : this.equipCondition_;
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
                codedOutputStream.writeMessage(1, this.getEquipCondition());
            }
            for (int i = 0; i < this.cosmetics_.size(); ++i) {
                codedOutputStream.writeMessage(2, this.cosmetics_.get(i));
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
                n += CodedOutputStream.computeMessageSize(1, this.getEquipCondition());
            }
            for (int i = 0; i < this.cosmetics_.size(); ++i) {
                n += CodedOutputStream.computeMessageSize(2, this.cosmetics_.get(i));
            }
            this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
            return n;
        }

        @Override
        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ConditionalCosmetics)) {
                return super.equals(object);
            }
            ConditionalCosmetics conditionalCosmetics = (ConditionalCosmetics)object;
            if (this.hasEquipCondition() != conditionalCosmetics.hasEquipCondition()) {
                return false;
            }
            if (this.hasEquipCondition() && !this.getEquipCondition().equals(conditionalCosmetics.getEquipCondition())) {
                return false;
            }
            if (!this.getCosmeticsList().equals(conditionalCosmetics.getCosmeticsList())) {
                return false;
            }
            return this.getUnknownFields().equals(conditionalCosmetics.getUnknownFields());
        }

        @Override
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int n = 41;
            n = 19 * n + ConditionalCosmetics.getDescriptor().hashCode();
            if (this.hasEquipCondition()) {
                n = 37 * n + 1;
                n = 53 * n + this.getEquipCondition().hashCode();
            }
            if (this.getCosmeticsCount() > 0) {
                n = 37 * n + 2;
                n = 53 * n + this.getCosmeticsList().hashCode();
            }
            this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
            return n;
        }

        public static ConditionalCosmetics parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static ConditionalCosmetics parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ConditionalCosmetics parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        public static ConditionalCosmetics parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ConditionalCosmetics parseFrom(byte[] byArray) {
            return PARSER.parseFrom(byArray);
        }

        public static ConditionalCosmetics parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byArray, extensionRegistryLite);
        }

        public static ConditionalCosmetics parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ConditionalCosmetics parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ConditionalCosmetics parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ConditionalCosmetics parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ConditionalCosmetics parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ConditionalCosmetics parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_newBuilderForType() {
            return ConditionalCosmetics.newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_toBuilder();
        }

        public static Builder newBuilder(ConditionalCosmetics conditionalCosmetics) {
            return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_toBuilder().mergeFrom(conditionalCosmetics);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            Builder builder = new Builder(builderParent);
            return builder;
        }

        public static ConditionalCosmetics getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ConditionalCosmetics> parser() {
            return PARSER;
        }

        public Parser<ConditionalCosmetics> getParserForType() {
            return PARSER;
        }

        @Override
        public ConditionalCosmetics com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override
        protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_newBuilderForType(builderParent);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_toBuilder();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_newBuilderForType();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_toBuilder();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_newBuilderForType();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_getDefaultInstanceForType();
        }

        static {
        }

        public static final class Builder
        extends GeneratedMessageV3.Builder<Builder>
        implements ConditionalCosmeticsOrBuilder {
            private int bitField0_;
            private EquipCondition equipCondition_;
            private SingleFieldBuilderV3<EquipCondition, EquipCondition.Builder, EquipConditionOrBuilder> equipConditionBuilder_;
            private List<EquippedCosmetic> cosmetics_ = Collections.emptyList();
            private RepeatedFieldBuilderV3<EquippedCosmetic, EquippedCosmetic.Builder, EquippedCosmeticOrBuilder> cosmeticsBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_ConditionalCosmetics_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_ConditionalCosmetics_fieldAccessorTable.ensureFieldAccessorsInitialized(ConditionalCosmetics.class, Builder.class);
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
                    this.getEquipConditionFieldBuilder();
                    this.getCosmeticsFieldBuilder();
                }
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clear() {
                super.clear();
                this.bitField0_ = 0;
                this.equipCondition_ = null;
                if (this.equipConditionBuilder_ != null) {
                    this.equipConditionBuilder_.dispose();
                    this.equipConditionBuilder_ = null;
                }
                if (this.cosmeticsBuilder_ == null) {
                    this.cosmetics_ = Collections.emptyList();
                } else {
                    this.cosmetics_ = null;
                    this.cosmeticsBuilder_.clear();
                }
                this.bitField0_ &= 0xFFFFFFFD;
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2_ConditionalCosmetics_descriptor;
            }

            @Override
            public ConditionalCosmetics com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_getDefaultInstanceForType() {
                return ConditionalCosmetics.getDefaultInstance();
            }

            @Override
            public ConditionalCosmetics com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build() {
                ConditionalCosmetics conditionalCosmetics = this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_buildPartial();
                if (!conditionalCosmetics.isInitialized()) {
                    throw Builder.newUninitializedMessageException(conditionalCosmetics);
                }
                return conditionalCosmetics;
            }

            @Override
            public ConditionalCosmetics com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_buildPartial() {
                ConditionalCosmetics conditionalCosmetics = new ConditionalCosmetics(this);
                this.buildPartialRepeatedFields(conditionalCosmetics);
                if (this.bitField0_ != 0) {
                    this.buildPartial0(conditionalCosmetics);
                }
                this.onBuilt();
                return conditionalCosmetics;
            }

            private void buildPartialRepeatedFields(ConditionalCosmetics conditionalCosmetics) {
                if (this.cosmeticsBuilder_ == null) {
                    if ((this.bitField0_ & 2) != 0) {
                        this.cosmetics_ = Collections.unmodifiableList(this.cosmetics_);
                        this.bitField0_ &= 0xFFFFFFFD;
                    }
                    conditionalCosmetics.cosmetics_ = this.cosmetics_;
                } else {
                    conditionalCosmetics.cosmetics_ = this.cosmeticsBuilder_.build();
                }
            }

            private void buildPartial0(ConditionalCosmetics conditionalCosmetics) {
                int n = this.bitField0_;
                int n2 = 0;
                if ((n & 1) != 0) {
                    conditionalCosmetics.equipCondition_ = this.equipConditionBuilder_ == null ? this.equipCondition_ : this.equipConditionBuilder_.build();
                    n2 |= 1;
                }
                ConditionalCosmetics conditionalCosmetics2 = conditionalCosmetics;
                conditionalCosmetics2.bitField0_ = conditionalCosmetics2.bitField0_ | n2;
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clone() {
                return (Builder)super.clone();
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return (Builder)super.setField(fieldDescriptor, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder)super.clearField(fieldDescriptor);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder)super.clearOneof(oneofDescriptor);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return (Builder)super.addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(Message message) {
                if (message instanceof ConditionalCosmetics) {
                    return this.mergeFrom((ConditionalCosmetics)message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ConditionalCosmetics conditionalCosmetics) {
                if (conditionalCosmetics == ConditionalCosmetics.getDefaultInstance()) {
                    return this;
                }
                if (conditionalCosmetics.hasEquipCondition()) {
                    this.mergeEquipCondition(conditionalCosmetics.getEquipCondition());
                }
                if (this.cosmeticsBuilder_ == null) {
                    if (!conditionalCosmetics.cosmetics_.isEmpty()) {
                        if (this.cosmetics_.isEmpty()) {
                            this.cosmetics_ = conditionalCosmetics.cosmetics_;
                            this.bitField0_ &= 0xFFFFFFFD;
                        } else {
                            this.ensureCosmeticsIsMutable();
                            this.cosmetics_.addAll(conditionalCosmetics.cosmetics_);
                        }
                        this.onChanged();
                    }
                } else if (!conditionalCosmetics.cosmetics_.isEmpty()) {
                    if (this.cosmeticsBuilder_.isEmpty()) {
                        this.cosmeticsBuilder_.dispose();
                        this.cosmeticsBuilder_ = null;
                        this.cosmetics_ = conditionalCosmetics.cosmetics_;
                        this.bitField0_ &= 0xFFFFFFFD;
                        this.cosmeticsBuilder_ = alwaysUseFieldBuilders ? this.getCosmeticsFieldBuilder() : null;
                    } else {
                        this.cosmeticsBuilder_.addAllMessages(conditionalCosmetics.cosmetics_);
                    }
                }
                this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeUnknownFields(conditionalCosmetics.getUnknownFields());
                this.onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                codedInputStream.readMessage(this.getEquipConditionFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 1;
                                continue block10;
                            }
                            case 18: {
                                EquippedCosmetic equippedCosmetic = codedInputStream.readMessage(EquippedCosmetic.parser(), extensionRegistryLite);
                                if (this.cosmeticsBuilder_ == null) {
                                    this.ensureCosmeticsIsMutable();
                                    this.cosmetics_.add(equippedCosmetic);
                                    continue block10;
                                }
                                this.cosmeticsBuilder_.addMessage(equippedCosmetic);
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
            public boolean hasEquipCondition() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override
            public EquipCondition getEquipCondition() {
                if (this.equipConditionBuilder_ == null) {
                    return this.equipCondition_ == null ? EquipCondition.getDefaultInstance() : this.equipCondition_;
                }
                return this.equipConditionBuilder_.getMessage();
            }

            public Builder setEquipCondition(EquipCondition equipCondition) {
                if (this.equipConditionBuilder_ == null) {
                    if (equipCondition == null) {
                        throw new NullPointerException();
                    }
                    this.equipCondition_ = equipCondition;
                } else {
                    this.equipConditionBuilder_.setMessage(equipCondition);
                }
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder setEquipCondition(EquipCondition.Builder builder) {
                if (this.equipConditionBuilder_ == null) {
                    this.equipCondition_ = builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition_build();
                } else {
                    this.equipConditionBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_EquipCondition_build());
                }
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder mergeEquipCondition(EquipCondition equipCondition) {
                if (this.equipConditionBuilder_ == null) {
                    if ((this.bitField0_ & 1) != 0 && this.equipCondition_ != null && this.equipCondition_ != EquipCondition.getDefaultInstance()) {
                        this.getEquipConditionBuilder().mergeFrom(equipCondition);
                    } else {
                        this.equipCondition_ = equipCondition;
                    }
                } else {
                    this.equipConditionBuilder_.mergeFrom(equipCondition);
                }
                if (this.equipCondition_ != null) {
                    this.bitField0_ |= 1;
                    this.onChanged();
                }
                return this;
            }

            public Builder clearEquipCondition() {
                this.bitField0_ &= 0xFFFFFFFE;
                this.equipCondition_ = null;
                if (this.equipConditionBuilder_ != null) {
                    this.equipConditionBuilder_.dispose();
                    this.equipConditionBuilder_ = null;
                }
                this.onChanged();
                return this;
            }

            public EquipCondition.Builder getEquipConditionBuilder() {
                this.bitField0_ |= 1;
                this.onChanged();
                return this.getEquipConditionFieldBuilder().getBuilder();
            }

            @Override
            public EquipConditionOrBuilder getEquipConditionOrBuilder() {
                if (this.equipConditionBuilder_ != null) {
                    return this.equipConditionBuilder_.getMessageOrBuilder();
                }
                return this.equipCondition_ == null ? EquipCondition.getDefaultInstance() : this.equipCondition_;
            }

            private SingleFieldBuilderV3<EquipCondition, EquipCondition.Builder, EquipConditionOrBuilder> getEquipConditionFieldBuilder() {
                if (this.equipConditionBuilder_ == null) {
                    this.equipConditionBuilder_ = new SingleFieldBuilderV3(this.getEquipCondition(), this.getParentForChildren(), this.isClean());
                    this.equipCondition_ = null;
                }
                return this.equipConditionBuilder_;
            }

            private void ensureCosmeticsIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.cosmetics_ = new ArrayList<EquippedCosmetic>(this.cosmetics_);
                    this.bitField0_ |= 2;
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
                    this.bitField0_ &= 0xFFFFFFFD;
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
                    this.cosmeticsBuilder_ = new RepeatedFieldBuilderV3(this.cosmetics_, (this.bitField0_ & 2) != 0, this.getParentForChildren(), this.isClean());
                    this.cosmetics_ = null;
                }
                return this.cosmeticsBuilder_;
            }

            @Override
            public final Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder)super.setUnknownFields(unknownFieldSet);
            }

            @Override
            public final Builder com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder)super.mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setUnknownFields(unknownFieldSet);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clearField(fieldDescriptor);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setField(fieldDescriptor, object);
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clear();
            }

            @Override
            public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clone();
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(message);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clear();
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clone();
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeUnknownFields(unknownFieldSet);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setUnknownFields(unknownFieldSet);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_addRepeatedField(fieldDescriptor, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setRepeatedField(fieldDescriptor, n, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clearOneof(oneofDescriptor);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clearField(fieldDescriptor);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_setField(fieldDescriptor, object);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clone();
            }

            @Override
            public Message com_google_protobuf_Message_buildPartial() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_buildPartial();
            }

            @Override
            public Message com_google_protobuf_Message_build() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build();
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(message);
            }

            @Override
            public Message.Builder com_google_protobuf_Message$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clear();
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clone();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_buildPartial() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_buildPartial();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_build() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_build();
            }

            @Override
            public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clear();
            }

            @Override
            public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_getDefaultInstanceForType();
            }

            @Override
            public Message com_google_protobuf_Message_getDefaultInstanceForType() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics_getDefaultInstanceForType();
            }

            @Override
            public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }

            @Override
            public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clone();
            }

            @Override
            public Object java_lang_Object_clone() {
                return this.com_lunarclient_websocket_cosmetic_v2_PlayerCosmeticsPushV2$ConditionalCosmetics$Builder_clone();
            }
        }
    }

    public static interface ConditionalCosmeticsOrBuilder
    extends MessageOrBuilder {
        public boolean hasEquipCondition();

        public EquipCondition getEquipCondition();

        public EquipConditionOrBuilder getEquipConditionOrBuilder();

        public List<EquippedCosmetic> getCosmeticsList();

        public EquippedCosmetic getCosmetics(int var1);

        public int getCosmeticsCount();

        public List<? extends EquippedCosmeticOrBuilder> getCosmeticsOrBuilderList();

        public EquippedCosmeticOrBuilder getCosmeticsOrBuilder(int var1);
    }
}

