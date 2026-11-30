/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.packetenrichment.v1.MeleeProto;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfo;
import com.lunarclient.apollo.packetenrichment.v1.PacketInfoOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerAttackMessageOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfo;
import com.lunarclient.apollo.packetenrichment.v1.PlayerInfoOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PlayerAttackMessage
extends GeneratedMessageV3
implements PlayerAttackMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PACKET_INFO_FIELD_NUMBER = 1;
    private PacketInfo packetInfo_;
    public static final int TARGET_INFO_FIELD_NUMBER = 2;
    private PlayerInfo targetInfo_;
    public static final int ATTACKER_INFO_FIELD_NUMBER = 3;
    private PlayerInfo attackerInfo_;
    public static final int DISTANCE_FIELD_NUMBER = 4;
    private double distance_ = 0.0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final PlayerAttackMessage DEFAULT_INSTANCE = new PlayerAttackMessage();
    private static final Parser<PlayerAttackMessage> PARSER = new AbstractParser<PlayerAttackMessage>(){

        @Override
        public PlayerAttackMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerAttackMessage.newBuilder();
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

    private PlayerAttackMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerAttackMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerAttackMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return MeleeProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerAttackMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return MeleeProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerAttackMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerAttackMessage.class, Builder.class);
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
    public boolean hasTargetInfo() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public PlayerInfo getTargetInfo() {
        return this.targetInfo_ == null ? PlayerInfo.getDefaultInstance() : this.targetInfo_;
    }

    @Override
    public PlayerInfoOrBuilder getTargetInfoOrBuilder() {
        return this.targetInfo_ == null ? PlayerInfo.getDefaultInstance() : this.targetInfo_;
    }

    @Override
    public boolean hasAttackerInfo() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public PlayerInfo getAttackerInfo() {
        return this.attackerInfo_ == null ? PlayerInfo.getDefaultInstance() : this.attackerInfo_;
    }

    @Override
    public PlayerInfoOrBuilder getAttackerInfoOrBuilder() {
        return this.attackerInfo_ == null ? PlayerInfo.getDefaultInstance() : this.attackerInfo_;
    }

    @Override
    public double getDistance() {
        return this.distance_;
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
            codedOutputStream.writeMessage(2, this.getTargetInfo());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(3, this.getAttackerInfo());
        }
        if (Double.doubleToRawLongBits(this.distance_) != 0L) {
            codedOutputStream.writeDouble(4, this.distance_);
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
            n += CodedOutputStream.computeMessageSize(2, this.getTargetInfo());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getAttackerInfo());
        }
        if (Double.doubleToRawLongBits(this.distance_) != 0L) {
            n += CodedOutputStream.computeDoubleSize(4, this.distance_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerAttackMessage)) {
            return super.equals(object);
        }
        PlayerAttackMessage playerAttackMessage = (PlayerAttackMessage)object;
        if (this.hasPacketInfo() != playerAttackMessage.hasPacketInfo()) {
            return false;
        }
        if (this.hasPacketInfo() && !this.getPacketInfo().equals(playerAttackMessage.getPacketInfo())) {
            return false;
        }
        if (this.hasTargetInfo() != playerAttackMessage.hasTargetInfo()) {
            return false;
        }
        if (this.hasTargetInfo() && !this.getTargetInfo().equals(playerAttackMessage.getTargetInfo())) {
            return false;
        }
        if (this.hasAttackerInfo() != playerAttackMessage.hasAttackerInfo()) {
            return false;
        }
        if (this.hasAttackerInfo() && !this.getAttackerInfo().equals(playerAttackMessage.getAttackerInfo())) {
            return false;
        }
        if (Double.doubleToLongBits(this.getDistance()) != Double.doubleToLongBits(playerAttackMessage.getDistance())) {
            return false;
        }
        return this.getUnknownFields().equals(playerAttackMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerAttackMessage.getDescriptor().hashCode();
        if (this.hasPacketInfo()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPacketInfo().hashCode();
        }
        if (this.hasTargetInfo()) {
            n = 37 * n + 2;
            n = 53 * n + this.getTargetInfo().hashCode();
        }
        if (this.hasAttackerInfo()) {
            n = 37 * n + 3;
            n = 53 * n + this.getAttackerInfo().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashLong(Double.doubleToLongBits(this.getDistance()));
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerAttackMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerAttackMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerAttackMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerAttackMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerAttackMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerAttackMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerAttackMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerAttackMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerAttackMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerAttackMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerAttackMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerAttackMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return PlayerAttackMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(PlayerAttackMessage playerAttackMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playerAttackMessage);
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

    public static PlayerAttackMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerAttackMessage> parser() {
        return PARSER;
    }

    public Parser<PlayerAttackMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerAttackMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerAttackMessageOrBuilder {
        private int bitField0_;
        private PacketInfo packetInfo_;
        private SingleFieldBuilderV3<PacketInfo, PacketInfo.Builder, PacketInfoOrBuilder> packetInfoBuilder_;
        private PlayerInfo targetInfo_;
        private SingleFieldBuilderV3<PlayerInfo, PlayerInfo.Builder, PlayerInfoOrBuilder> targetInfoBuilder_;
        private PlayerInfo attackerInfo_;
        private SingleFieldBuilderV3<PlayerInfo, PlayerInfo.Builder, PlayerInfoOrBuilder> attackerInfoBuilder_;
        private double distance_;

        public static final Descriptors.Descriptor getDescriptor() {
            return MeleeProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerAttackMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MeleeProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerAttackMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerAttackMessage.class, Builder.class);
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
                this.getTargetInfoFieldBuilder();
                this.getAttackerInfoFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.packetInfo_ = null;
            if (this.packetInfoBuilder_ != null) {
                this.packetInfoBuilder_.dispose();
                this.packetInfoBuilder_ = null;
            }
            this.targetInfo_ = null;
            if (this.targetInfoBuilder_ != null) {
                this.targetInfoBuilder_.dispose();
                this.targetInfoBuilder_ = null;
            }
            this.attackerInfo_ = null;
            if (this.attackerInfoBuilder_ != null) {
                this.attackerInfoBuilder_.dispose();
                this.attackerInfoBuilder_ = null;
            }
            this.distance_ = 0.0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return MeleeProto.internal_static_lunarclient_apollo_packetenrichment_v1_PlayerAttackMessage_descriptor;
        }

        @Override
        public PlayerAttackMessage getDefaultInstanceForType() {
            return PlayerAttackMessage.getDefaultInstance();
        }

        @Override
        public PlayerAttackMessage build() {
            PlayerAttackMessage playerAttackMessage = this.buildPartial();
            if (!playerAttackMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerAttackMessage);
            }
            return playerAttackMessage;
        }

        @Override
        public PlayerAttackMessage buildPartial() {
            PlayerAttackMessage playerAttackMessage = new PlayerAttackMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerAttackMessage);
            }
            this.onBuilt();
            return playerAttackMessage;
        }

        private void buildPartial0(PlayerAttackMessage playerAttackMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                playerAttackMessage.packetInfo_ = this.packetInfoBuilder_ == null ? this.packetInfo_ : this.packetInfoBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                playerAttackMessage.targetInfo_ = this.targetInfoBuilder_ == null ? this.targetInfo_ : this.targetInfoBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                playerAttackMessage.attackerInfo_ = this.attackerInfoBuilder_ == null ? this.attackerInfo_ : this.attackerInfoBuilder_.build();
                n2 |= 4;
            }
            if ((n & 8) != 0) {
                playerAttackMessage.distance_ = this.distance_;
            }
            PlayerAttackMessage playerAttackMessage2 = playerAttackMessage;
            playerAttackMessage2.bitField0_ = playerAttackMessage2.bitField0_ | n2;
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
            if (message instanceof PlayerAttackMessage) {
                return this.mergeFrom((PlayerAttackMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerAttackMessage playerAttackMessage) {
            if (playerAttackMessage == PlayerAttackMessage.getDefaultInstance()) {
                return this;
            }
            if (playerAttackMessage.hasPacketInfo()) {
                this.mergePacketInfo(playerAttackMessage.getPacketInfo());
            }
            if (playerAttackMessage.hasTargetInfo()) {
                this.mergeTargetInfo(playerAttackMessage.getTargetInfo());
            }
            if (playerAttackMessage.hasAttackerInfo()) {
                this.mergeAttackerInfo(playerAttackMessage.getAttackerInfo());
            }
            if (playerAttackMessage.getDistance() != 0.0) {
                this.setDistance(playerAttackMessage.getDistance());
            }
            this.mergeUnknownFields(playerAttackMessage.getUnknownFields());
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
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPacketInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getTargetInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getAttackerInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 33: {
                            this.distance_ = codedInputStream.readDouble();
                            this.bitField0_ |= 8;
                            continue block12;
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
                this.packetInfo_ = builder.build();
            } else {
                this.packetInfoBuilder_.setMessage(builder.build());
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
        public boolean hasTargetInfo() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public PlayerInfo getTargetInfo() {
            if (this.targetInfoBuilder_ == null) {
                return this.targetInfo_ == null ? PlayerInfo.getDefaultInstance() : this.targetInfo_;
            }
            return this.targetInfoBuilder_.getMessage();
        }

        public Builder setTargetInfo(PlayerInfo playerInfo) {
            if (this.targetInfoBuilder_ == null) {
                if (playerInfo == null) {
                    throw new NullPointerException();
                }
                this.targetInfo_ = playerInfo;
            } else {
                this.targetInfoBuilder_.setMessage(playerInfo);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setTargetInfo(PlayerInfo.Builder builder) {
            if (this.targetInfoBuilder_ == null) {
                this.targetInfo_ = builder.build();
            } else {
                this.targetInfoBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeTargetInfo(PlayerInfo playerInfo) {
            if (this.targetInfoBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.targetInfo_ != null && this.targetInfo_ != PlayerInfo.getDefaultInstance()) {
                    this.getTargetInfoBuilder().mergeFrom(playerInfo);
                } else {
                    this.targetInfo_ = playerInfo;
                }
            } else {
                this.targetInfoBuilder_.mergeFrom(playerInfo);
            }
            if (this.targetInfo_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearTargetInfo() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.targetInfo_ = null;
            if (this.targetInfoBuilder_ != null) {
                this.targetInfoBuilder_.dispose();
                this.targetInfoBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PlayerInfo.Builder getTargetInfoBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getTargetInfoFieldBuilder().getBuilder();
        }

        @Override
        public PlayerInfoOrBuilder getTargetInfoOrBuilder() {
            if (this.targetInfoBuilder_ != null) {
                return this.targetInfoBuilder_.getMessageOrBuilder();
            }
            return this.targetInfo_ == null ? PlayerInfo.getDefaultInstance() : this.targetInfo_;
        }

        private SingleFieldBuilderV3<PlayerInfo, PlayerInfo.Builder, PlayerInfoOrBuilder> getTargetInfoFieldBuilder() {
            if (this.targetInfoBuilder_ == null) {
                this.targetInfoBuilder_ = new SingleFieldBuilderV3(this.getTargetInfo(), this.getParentForChildren(), this.isClean());
                this.targetInfo_ = null;
            }
            return this.targetInfoBuilder_;
        }

        @Override
        public boolean hasAttackerInfo() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public PlayerInfo getAttackerInfo() {
            if (this.attackerInfoBuilder_ == null) {
                return this.attackerInfo_ == null ? PlayerInfo.getDefaultInstance() : this.attackerInfo_;
            }
            return this.attackerInfoBuilder_.getMessage();
        }

        public Builder setAttackerInfo(PlayerInfo playerInfo) {
            if (this.attackerInfoBuilder_ == null) {
                if (playerInfo == null) {
                    throw new NullPointerException();
                }
                this.attackerInfo_ = playerInfo;
            } else {
                this.attackerInfoBuilder_.setMessage(playerInfo);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setAttackerInfo(PlayerInfo.Builder builder) {
            if (this.attackerInfoBuilder_ == null) {
                this.attackerInfo_ = builder.build();
            } else {
                this.attackerInfoBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeAttackerInfo(PlayerInfo playerInfo) {
            if (this.attackerInfoBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.attackerInfo_ != null && this.attackerInfo_ != PlayerInfo.getDefaultInstance()) {
                    this.getAttackerInfoBuilder().mergeFrom(playerInfo);
                } else {
                    this.attackerInfo_ = playerInfo;
                }
            } else {
                this.attackerInfoBuilder_.mergeFrom(playerInfo);
            }
            if (this.attackerInfo_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearAttackerInfo() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.attackerInfo_ = null;
            if (this.attackerInfoBuilder_ != null) {
                this.attackerInfoBuilder_.dispose();
                this.attackerInfoBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PlayerInfo.Builder getAttackerInfoBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getAttackerInfoFieldBuilder().getBuilder();
        }

        @Override
        public PlayerInfoOrBuilder getAttackerInfoOrBuilder() {
            if (this.attackerInfoBuilder_ != null) {
                return this.attackerInfoBuilder_.getMessageOrBuilder();
            }
            return this.attackerInfo_ == null ? PlayerInfo.getDefaultInstance() : this.attackerInfo_;
        }

        private SingleFieldBuilderV3<PlayerInfo, PlayerInfo.Builder, PlayerInfoOrBuilder> getAttackerInfoFieldBuilder() {
            if (this.attackerInfoBuilder_ == null) {
                this.attackerInfoBuilder_ = new SingleFieldBuilderV3(this.getAttackerInfo(), this.getParentForChildren(), this.isClean());
                this.attackerInfo_ = null;
            }
            return this.attackerInfoBuilder_;
        }

        @Override
        public double getDistance() {
            return this.distance_;
        }

        public Builder setDistance(double d) {
            this.distance_ = d;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearDistance() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.distance_ = 0.0;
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

