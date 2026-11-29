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
import com.lunarclient.apollo.packetenrichment.v1.PacketInfo;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfo;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerUseItemMessageOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.WorldProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PlayerUseItemMessage
extends GeneratedMessageV3
implements PlayerUseItemMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PACKET_INFO_FIELD_NUMBER = 1;
    private PacketInfo packetInfo_;
    public static final int PLAYER_INFO_FIELD_NUMBER = 2;
    private PlayerInfo playerInfo_;
    public static final int MAIN_HAND_FIELD_NUMBER = 3;
    private boolean mainHand_ = false;
    private byte memoizedIsInitialized = -1;
    private static final PlayerUseItemMessage DEFAULT_INSTANCE = new PlayerUseItemMessage();
    private static final Parser<PlayerUseItemMessage> PARSER = new AbstractParser<PlayerUseItemMessage>(){

        @Override
        public PlayerUseItemMessage com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerUseItemMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PlayerUseItemMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerUseItemMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerUseItemMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return WorldProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return WorldProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerUseItemMessage.class, Builder.class);
    }

    @Override
    public boolean hasPacketInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public PacketInfo getPacketInfo() {
        return this.packetInfo_ == null ? PacketInfo.getDefaultInstance() : this.packetInfo_;
    }

    @Override
    public PacketInfoOrBuilder getPacketInfoOrBuilder() {
        return this.packetInfo_ == null ? PacketInfo.getDefaultInstance() : this.packetInfo_;
    }

    @Override
    public boolean hasPlayerInfo() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public PlayerInfo getPlayerInfo() {
        return this.playerInfo_ == null ? PlayerInfo.getDefaultInstance() : this.playerInfo_;
    }

    @Override
    public PlayerInfoOrBuilder getPlayerInfoOrBuilder() {
        return this.playerInfo_ == null ? PlayerInfo.getDefaultInstance() : this.playerInfo_;
    }

    @Override
    public boolean getMainHand() {
        return this.mainHand_;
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
            codedOutputStream.writeMessage(1, this.getPacketInfo());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getPlayerInfo());
        }
        if (this.mainHand_) {
            codedOutputStream.writeBool(3, this.mainHand_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getPacketInfo());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getPlayerInfo());
        }
        if (this.mainHand_) {
            n += CodedOutputStream.computeBoolSize(3, this.mainHand_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerUseItemMessage)) {
            return super.equals(object);
        }
        PlayerUseItemMessage playerUseItemMessage = (PlayerUseItemMessage)object;
        if (this.hasPacketInfo() != playerUseItemMessage.hasPacketInfo()) {
            return false;
        }
        if (this.hasPacketInfo() && !this.getPacketInfo().equals(playerUseItemMessage.getPacketInfo())) {
            return false;
        }
        if (this.hasPlayerInfo() != playerUseItemMessage.hasPlayerInfo()) {
            return false;
        }
        if (this.hasPlayerInfo() && !this.getPlayerInfo().equals(playerUseItemMessage.getPlayerInfo())) {
            return false;
        }
        if (this.getMainHand() != playerUseItemMessage.getMainHand()) {
            return false;
        }
        return this.getUnknownFields().equals(playerUseItemMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerUseItemMessage.getDescriptor().hashCode();
        if (this.hasPacketInfo()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPacketInfo().hashCode();
        }
        if (this.hasPlayerInfo()) {
            n = 37 * n + 2;
            n = 53 * n + this.getPlayerInfo().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getMainHand());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerUseItemMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerUseItemMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerUseItemMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerUseItemMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerUseItemMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerUseItemMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerUseItemMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerUseItemMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerUseItemMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerUseItemMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerUseItemMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerUseItemMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_newBuilderForType() {
        return PlayerUseItemMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(PlayerUseItemMessage playerUseItemMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_toBuilder().mergeFrom(playerUseItemMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PlayerUseItemMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerUseItemMessage> parser() {
        return PARSER;
    }

    public Parser<PlayerUseItemMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerUseItemMessage com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerUseItemMessageOrBuilder {
        private int bitField0_;
        private PacketInfo packetInfo_;
        private SingleFieldBuilderV3<PacketInfo, PacketInfo.Builder, PacketInfoOrBuilder> packetInfoBuilder_;
        private PlayerInfo playerInfo_;
        private SingleFieldBuilderV3<PlayerInfo, PlayerInfo.Builder, PlayerInfoOrBuilder> playerInfoBuilder_;
        private boolean mainHand_;

        public static final Descriptors.Descriptor getDescriptor() {
            return WorldProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return WorldProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerUseItemMessage.class, Builder.class);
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
                this.getPacketInfoFieldBuilder();
                this.getPlayerInfoFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.packetInfo_ = null;
            if (this.packetInfoBuilder_ != null) {
                this.packetInfoBuilder_.dispose();
                this.packetInfoBuilder_ = null;
            }
            this.playerInfo_ = null;
            if (this.playerInfoBuilder_ != null) {
                this.playerInfoBuilder_.dispose();
                this.playerInfoBuilder_ = null;
            }
            this.mainHand_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return WorldProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_descriptor;
        }

        @Override
        public PlayerUseItemMessage com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_getDefaultInstanceForType() {
            return PlayerUseItemMessage.getDefaultInstance();
        }

        @Override
        public PlayerUseItemMessage com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_build() {
            PlayerUseItemMessage playerUseItemMessage = this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_buildPartial();
            if (!playerUseItemMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerUseItemMessage);
            }
            return playerUseItemMessage;
        }

        @Override
        public PlayerUseItemMessage com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_buildPartial() {
            PlayerUseItemMessage playerUseItemMessage = new PlayerUseItemMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerUseItemMessage);
            }
            this.onBuilt();
            return playerUseItemMessage;
        }

        private void buildPartial0(PlayerUseItemMessage playerUseItemMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                playerUseItemMessage.packetInfo_ = this.packetInfoBuilder_ == null ? this.packetInfo_ : this.packetInfoBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                playerUseItemMessage.playerInfo_ = this.playerInfoBuilder_ == null ? this.playerInfo_ : this.playerInfoBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                playerUseItemMessage.mainHand_ = this.mainHand_;
            }
            PlayerUseItemMessage playerUseItemMessage2 = playerUseItemMessage;
            playerUseItemMessage2.bitField0_ = playerUseItemMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(Message message) {
            if (message instanceof PlayerUseItemMessage) {
                return this.mergeFrom((PlayerUseItemMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerUseItemMessage playerUseItemMessage) {
            if (playerUseItemMessage == PlayerUseItemMessage.getDefaultInstance()) {
                return this;
            }
            if (playerUseItemMessage.hasPacketInfo()) {
                this.mergePacketInfo(playerUseItemMessage.getPacketInfo());
            }
            if (playerUseItemMessage.hasPlayerInfo()) {
                this.mergePlayerInfo(playerUseItemMessage.getPlayerInfo());
            }
            if (playerUseItemMessage.getMainHand()) {
                this.setMainHand(playerUseItemMessage.getMainHand());
            }
            this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeUnknownFields(playerUseItemMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block11: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block11;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPacketInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getPlayerInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 24: {
                            this.mainHand_ = codedInputStream.readBool();
                            this.bitField0_ |= 4;
                            continue block11;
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
        public boolean hasPacketInfo() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public PacketInfo getPacketInfo() {
            if (this.packetInfoBuilder_ == null) {
                return this.packetInfo_ == null ? PacketInfo.getDefaultInstance() : this.packetInfo_;
            }
            return this.packetInfoBuilder_.getMessage();
        }

        public Builder setPacketInfo(PacketInfo packetInfo) {
            if (this.packetInfoBuilder_ == null) {
                if (packetInfo == null) {
                    throw new NullPointerException();
                }
                this.packetInfo_ = packetInfo;
            } else {
                this.packetInfoBuilder_.setMessage(packetInfo);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPacketInfo(PacketInfo.Builder builder) {
            if (this.packetInfoBuilder_ == null) {
                this.packetInfo_ = builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_build();
            } else {
                this.packetInfoBuilder_.setMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePacketInfo(PacketInfo packetInfo) {
            if (this.packetInfoBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.packetInfo_ != null && this.packetInfo_ != PacketInfo.getDefaultInstance()) {
                    this.getPacketInfoBuilder().mergeFrom(packetInfo);
                } else {
                    this.packetInfo_ = packetInfo;
                }
            } else {
                this.packetInfoBuilder_.mergeFrom(packetInfo);
            }
            if (this.packetInfo_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPacketInfo() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.packetInfo_ = null;
            if (this.packetInfoBuilder_ != null) {
                this.packetInfoBuilder_.dispose();
                this.packetInfoBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PacketInfo.Builder getPacketInfoBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getPacketInfoFieldBuilder().getBuilder();
        }

        @Override
        public PacketInfoOrBuilder getPacketInfoOrBuilder() {
            if (this.packetInfoBuilder_ != null) {
                return this.packetInfoBuilder_.getMessageOrBuilder();
            }
            return this.packetInfo_ == null ? PacketInfo.getDefaultInstance() : this.packetInfo_;
        }

        private SingleFieldBuilderV3<PacketInfo, PacketInfo.Builder, PacketInfoOrBuilder> getPacketInfoFieldBuilder() {
            if (this.packetInfoBuilder_ == null) {
                this.packetInfoBuilder_ = new SingleFieldBuilderV3(this.getPacketInfo(), this.getParentForChildren(), this.isClean());
                this.packetInfo_ = null;
            }
            return this.packetInfoBuilder_;
        }

        @Override
        public boolean hasPlayerInfo() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public PlayerInfo getPlayerInfo() {
            if (this.playerInfoBuilder_ == null) {
                return this.playerInfo_ == null ? PlayerInfo.getDefaultInstance() : this.playerInfo_;
            }
            return this.playerInfoBuilder_.getMessage();
        }

        public Builder setPlayerInfo(PlayerInfo playerInfo) {
            if (this.playerInfoBuilder_ == null) {
                if (playerInfo == null) {
                    throw new NullPointerException();
                }
                this.playerInfo_ = playerInfo;
            } else {
                this.playerInfoBuilder_.setMessage(playerInfo);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setPlayerInfo(PlayerInfo.Builder builder) {
            if (this.playerInfoBuilder_ == null) {
                this.playerInfo_ = builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_build();
            } else {
                this.playerInfoBuilder_.setMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergePlayerInfo(PlayerInfo playerInfo) {
            if (this.playerInfoBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.playerInfo_ != null && this.playerInfo_ != PlayerInfo.getDefaultInstance()) {
                    this.getPlayerInfoBuilder().mergeFrom(playerInfo);
                } else {
                    this.playerInfo_ = playerInfo;
                }
            } else {
                this.playerInfoBuilder_.mergeFrom(playerInfo);
            }
            if (this.playerInfo_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlayerInfo() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.playerInfo_ = null;
            if (this.playerInfoBuilder_ != null) {
                this.playerInfoBuilder_.dispose();
                this.playerInfoBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PlayerInfo.Builder getPlayerInfoBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getPlayerInfoFieldBuilder().getBuilder();
        }

        @Override
        public PlayerInfoOrBuilder getPlayerInfoOrBuilder() {
            if (this.playerInfoBuilder_ != null) {
                return this.playerInfoBuilder_.getMessageOrBuilder();
            }
            return this.playerInfo_ == null ? PlayerInfo.getDefaultInstance() : this.playerInfo_;
        }

        private SingleFieldBuilderV3<PlayerInfo, PlayerInfo.Builder, PlayerInfoOrBuilder> getPlayerInfoFieldBuilder() {
            if (this.playerInfoBuilder_ == null) {
                this.playerInfoBuilder_ = new SingleFieldBuilderV3(this.getPlayerInfo(), this.getParentForChildren(), this.isClean());
                this.playerInfo_ = null;
            }
            return this.playerInfoBuilder_;
        }

        @Override
        public boolean getMainHand() {
            return this.mainHand_;
        }

        public Builder setMainHand(boolean bl) {
            this.mainHand_ = bl;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearMainHand() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.mainHand_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerUseItemMessage$Builder_clone();
        }
    }
}

