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
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.packetenrichment.v1.ChatProto;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfo;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerChatCloseMessageOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfo;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfoOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PlayerChatCloseMessage
extends GeneratedMessageV3
implements PlayerChatCloseMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_INFO_FIELD_NUMBER = 1;
    private PlayerInfo playerInfo_;
    public static final int PACKET_INFO_FIELD_NUMBER = 2;
    private PacketInfo packetInfo_;
    private byte memoizedIsInitialized = -1;
    private static final PlayerChatCloseMessage DEFAULT_INSTANCE = new PlayerChatCloseMessage();
    private static final Parser<PlayerChatCloseMessage> PARSER = new AbstractParser<PlayerChatCloseMessage>(){

        @Override
        public PlayerChatCloseMessage com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerChatCloseMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PlayerChatCloseMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerChatCloseMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerChatCloseMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ChatProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ChatProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerChatCloseMessage.class, Builder.class);
    }

    @Override
    public boolean hasPlayerInfo() {
        return (this.bitField0_ & 1) != 0;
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
    public boolean hasPacketInfo() {
        return (this.bitField0_ & 2) != 0;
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
            codedOutputStream.writeMessage(1, this.getPlayerInfo());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getPacketInfo());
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
            n += CodedOutputStream.computeMessageSize(1, this.getPlayerInfo());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getPacketInfo());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerChatCloseMessage)) {
            return super.equals(object);
        }
        PlayerChatCloseMessage playerChatCloseMessage = (PlayerChatCloseMessage)object;
        if (this.hasPlayerInfo() != playerChatCloseMessage.hasPlayerInfo()) {
            return false;
        }
        if (this.hasPlayerInfo() && !this.getPlayerInfo().equals(playerChatCloseMessage.getPlayerInfo())) {
            return false;
        }
        if (this.hasPacketInfo() != playerChatCloseMessage.hasPacketInfo()) {
            return false;
        }
        if (this.hasPacketInfo() && !this.getPacketInfo().equals(playerChatCloseMessage.getPacketInfo())) {
            return false;
        }
        return this.getUnknownFields().equals(playerChatCloseMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerChatCloseMessage.getDescriptor().hashCode();
        if (this.hasPlayerInfo()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerInfo().hashCode();
        }
        if (this.hasPacketInfo()) {
            n = 37 * n + 2;
            n = 53 * n + this.getPacketInfo().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerChatCloseMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerChatCloseMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerChatCloseMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerChatCloseMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerChatCloseMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerChatCloseMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerChatCloseMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerChatCloseMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerChatCloseMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerChatCloseMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerChatCloseMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerChatCloseMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_newBuilderForType() {
        return PlayerChatCloseMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(PlayerChatCloseMessage playerChatCloseMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_toBuilder().mergeFrom(playerChatCloseMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PlayerChatCloseMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerChatCloseMessage> parser() {
        return PARSER;
    }

    public Parser<PlayerChatCloseMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerChatCloseMessage com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerChatCloseMessageOrBuilder {
        private int bitField0_;
        private PlayerInfo playerInfo_;
        private SingleFieldBuilderV3<PlayerInfo, PlayerInfo.Builder, PlayerInfoOrBuilder> playerInfoBuilder_;
        private PacketInfo packetInfo_;
        private SingleFieldBuilderV3<PacketInfo, PacketInfo.Builder, PacketInfoOrBuilder> packetInfoBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ChatProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ChatProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerChatCloseMessage.class, Builder.class);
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
                this.getPlayerInfoFieldBuilder();
                this.getPacketInfoFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerInfo_ = null;
            if (this.playerInfoBuilder_ != null) {
                this.playerInfoBuilder_.dispose();
                this.playerInfoBuilder_ = null;
            }
            this.packetInfo_ = null;
            if (this.packetInfoBuilder_ != null) {
                this.packetInfoBuilder_.dispose();
                this.packetInfoBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ChatProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_descriptor;
        }

        @Override
        public PlayerChatCloseMessage com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_getDefaultInstanceForType() {
            return PlayerChatCloseMessage.getDefaultInstance();
        }

        @Override
        public PlayerChatCloseMessage com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_build() {
            PlayerChatCloseMessage playerChatCloseMessage = this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_buildPartial();
            if (!playerChatCloseMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerChatCloseMessage);
            }
            return playerChatCloseMessage;
        }

        @Override
        public PlayerChatCloseMessage com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_buildPartial() {
            PlayerChatCloseMessage playerChatCloseMessage = new PlayerChatCloseMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerChatCloseMessage);
            }
            this.onBuilt();
            return playerChatCloseMessage;
        }

        private void buildPartial0(PlayerChatCloseMessage playerChatCloseMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                playerChatCloseMessage.playerInfo_ = this.playerInfoBuilder_ == null ? this.playerInfo_ : this.playerInfoBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                playerChatCloseMessage.packetInfo_ = this.packetInfoBuilder_ == null ? this.packetInfo_ : this.packetInfoBuilder_.build();
                n2 |= 2;
            }
            PlayerChatCloseMessage playerChatCloseMessage2 = playerChatCloseMessage;
            playerChatCloseMessage2.bitField0_ = playerChatCloseMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(Message message) {
            if (message instanceof PlayerChatCloseMessage) {
                return this.mergeFrom((PlayerChatCloseMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerChatCloseMessage playerChatCloseMessage) {
            if (playerChatCloseMessage == PlayerChatCloseMessage.getDefaultInstance()) {
                return this;
            }
            if (playerChatCloseMessage.hasPlayerInfo()) {
                this.mergePlayerInfo(playerChatCloseMessage.getPlayerInfo());
            }
            if (playerChatCloseMessage.hasPacketInfo()) {
                this.mergePacketInfo(playerChatCloseMessage.getPacketInfo());
            }
            this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeUnknownFields(playerChatCloseMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getPlayerInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getPacketInfoFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasPlayerInfo() {
            return (this.bitField0_ & 1) != 0;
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
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPlayerInfo(PlayerInfo.Builder builder) {
            if (this.playerInfoBuilder_ == null) {
                this.playerInfo_ = builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_build();
            } else {
                this.playerInfoBuilder_.setMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePlayerInfo(PlayerInfo playerInfo) {
            if (this.playerInfoBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.playerInfo_ != null && this.playerInfo_ != PlayerInfo.getDefaultInstance()) {
                    this.getPlayerInfoBuilder().mergeFrom(playerInfo);
                } else {
                    this.playerInfo_ = playerInfo;
                }
            } else {
                this.playerInfoBuilder_.mergeFrom(playerInfo);
            }
            if (this.playerInfo_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlayerInfo() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.playerInfo_ = null;
            if (this.playerInfoBuilder_ != null) {
                this.playerInfoBuilder_.dispose();
                this.playerInfoBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PlayerInfo.Builder getPlayerInfoBuilder() {
            this.bitField0_ |= 1;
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
        public boolean hasPacketInfo() {
            return (this.bitField0_ & 2) != 0;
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setPacketInfo(PacketInfo.Builder builder) {
            if (this.packetInfoBuilder_ == null) {
                this.packetInfo_ = builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_build();
            } else {
                this.packetInfoBuilder_.setMessage(builder.com_lunarclient_apollo_packetenrichment_v1_PacketInfo_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergePacketInfo(PacketInfo packetInfo) {
            if (this.packetInfoBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.packetInfo_ != null && this.packetInfo_ != PacketInfo.getDefaultInstance()) {
                    this.getPacketInfoBuilder().mergeFrom(packetInfo);
                } else {
                    this.packetInfo_ = packetInfo;
                }
            } else {
                this.packetInfoBuilder_.mergeFrom(packetInfo);
            }
            if (this.packetInfo_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPacketInfo() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.packetInfo_ = null;
            if (this.packetInfoBuilder_ != null) {
                this.packetInfoBuilder_.dispose();
                this.packetInfoBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PacketInfo.Builder getPacketInfoBuilder() {
            this.bitField0_ |= 2;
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
        public final Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_PlayerChatCloseMessage$Builder_clone();
        }
    }
}

