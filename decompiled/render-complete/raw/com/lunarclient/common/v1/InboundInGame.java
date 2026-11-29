/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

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
import com.lunarclient.common.v1.InboundInGameOrBuilder;
import com.lunarclient.common.v1.InboundLocationProto;
import com.lunarclient.common.v1.MinecraftVersion;
import com.lunarclient.common.v1.MinecraftVersionOrBuilder;
import com.lunarclient.common.v1.PlayerModpack;
import com.lunarclient.common.v1.PlayerModpackOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class InboundInGame
extends GeneratedMessageV3
implements InboundInGameOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int MINECRAFT_VERSION_FIELD_NUMBER = 1;
    private MinecraftVersion minecraftVersion_;
    public static final int IS_LAUNCH_FIELD_NUMBER = 2;
    private boolean isLaunch_ = false;
    public static final int MODPACK_FIELD_NUMBER = 3;
    private PlayerModpack modpack_;
    public static final int IS_BADLION_FIELD_NUMBER = 4;
    private boolean isBadlion_ = false;
    private byte memoizedIsInitialized = (byte)-1;
    private static final InboundInGame DEFAULT_INSTANCE = new InboundInGame();
    private static final Parser<InboundInGame> PARSER = new AbstractParser<InboundInGame>(){

        @Override
        public InboundInGame parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = InboundInGame.newBuilder();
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

    private InboundInGame(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private InboundInGame() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new InboundInGame();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return InboundLocationProto.internal_static_lunarclient_common_v1_InboundInGame_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return InboundLocationProto.internal_static_lunarclient_common_v1_InboundInGame_fieldAccessorTable.ensureFieldAccessorsInitialized(InboundInGame.class, Builder.class);
    }

    @Override
    public boolean hasMinecraftVersion() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public MinecraftVersion getMinecraftVersion() {
        return this.minecraftVersion_ == null ? MinecraftVersion.getDefaultInstance() : this.minecraftVersion_;
    }

    @Override
    public MinecraftVersionOrBuilder getMinecraftVersionOrBuilder() {
        return this.minecraftVersion_ == null ? MinecraftVersion.getDefaultInstance() : this.minecraftVersion_;
    }

    @Override
    public boolean getIsLaunch() {
        return this.isLaunch_;
    }

    @Override
    public boolean hasModpack() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public PlayerModpack getModpack() {
        return this.modpack_ == null ? PlayerModpack.getDefaultInstance() : this.modpack_;
    }

    @Override
    public PlayerModpackOrBuilder getModpackOrBuilder() {
        return this.modpack_ == null ? PlayerModpack.getDefaultInstance() : this.modpack_;
    }

    @Override
    public boolean getIsBadlion() {
        return this.isBadlion_;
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
            codedOutputStream.writeMessage(1, this.getMinecraftVersion());
        }
        if (this.isLaunch_) {
            codedOutputStream.writeBool(2, this.isLaunch_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getModpack());
        }
        if (this.isBadlion_) {
            codedOutputStream.writeBool(4, this.isBadlion_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getMinecraftVersion());
        }
        if (this.isLaunch_) {
            n += CodedOutputStream.computeBoolSize(2, this.isLaunch_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getModpack());
        }
        if (this.isBadlion_) {
            n += CodedOutputStream.computeBoolSize(4, this.isBadlion_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof InboundInGame)) {
            return super.equals(object);
        }
        InboundInGame inboundInGame = (InboundInGame)object;
        if (this.hasMinecraftVersion() != inboundInGame.hasMinecraftVersion()) {
            return false;
        }
        if (this.hasMinecraftVersion() && !this.getMinecraftVersion().equals(inboundInGame.getMinecraftVersion())) {
            return false;
        }
        if (this.getIsLaunch() != inboundInGame.getIsLaunch()) {
            return false;
        }
        if (this.hasModpack() != inboundInGame.hasModpack()) {
            return false;
        }
        if (this.hasModpack() && !this.getModpack().equals(inboundInGame.getModpack())) {
            return false;
        }
        if (this.getIsBadlion() != inboundInGame.getIsBadlion()) {
            return false;
        }
        return this.getUnknownFields().equals(inboundInGame.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + InboundInGame.getDescriptor().hashCode();
        if (this.hasMinecraftVersion()) {
            n = 37 * n + 1;
            n = 53 * n + this.getMinecraftVersion().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + Internal.hashBoolean(this.getIsLaunch());
        if (this.hasModpack()) {
            n = 37 * n + 3;
            n = 53 * n + this.getModpack().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getIsBadlion());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static InboundInGame parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InboundInGame parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InboundInGame parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static InboundInGame parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static InboundInGame parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static InboundInGame parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static InboundInGame parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InboundInGame parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InboundInGame parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InboundInGame parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InboundInGame parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InboundInGame parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return InboundInGame.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(InboundInGame inboundInGame) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(inboundInGame);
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

    public static InboundInGame getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<InboundInGame> parser() {
        return PARSER;
    }

    public Parser<InboundInGame> getParserForType() {
        return PARSER;
    }

    @Override
    public InboundInGame getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements InboundInGameOrBuilder {
        private int bitField0_;
        private MinecraftVersion minecraftVersion_;
        private SingleFieldBuilderV3<MinecraftVersion, MinecraftVersion.Builder, MinecraftVersionOrBuilder> minecraftVersionBuilder_;
        private boolean isLaunch_;
        private PlayerModpack modpack_;
        private SingleFieldBuilderV3<PlayerModpack, PlayerModpack.Builder, PlayerModpackOrBuilder> modpackBuilder_;
        private boolean isBadlion_;

        public static final Descriptors.Descriptor getDescriptor() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundInGame_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundInGame_fieldAccessorTable.ensureFieldAccessorsInitialized(InboundInGame.class, Builder.class);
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
                this.getMinecraftVersionFieldBuilder();
                this.getModpackFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.minecraftVersion_ = null;
            if (this.minecraftVersionBuilder_ != null) {
                this.minecraftVersionBuilder_.dispose();
                this.minecraftVersionBuilder_ = null;
            }
            this.isLaunch_ = false;
            this.modpack_ = null;
            if (this.modpackBuilder_ != null) {
                this.modpackBuilder_.dispose();
                this.modpackBuilder_ = null;
            }
            this.isBadlion_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundInGame_descriptor;
        }

        @Override
        public InboundInGame getDefaultInstanceForType() {
            return InboundInGame.getDefaultInstance();
        }

        @Override
        public InboundInGame build() {
            InboundInGame inboundInGame = this.buildPartial();
            if (!inboundInGame.isInitialized()) {
                throw Builder.newUninitializedMessageException(inboundInGame);
            }
            return inboundInGame;
        }

        @Override
        public InboundInGame buildPartial() {
            InboundInGame inboundInGame = new InboundInGame(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(inboundInGame);
            }
            this.onBuilt();
            return inboundInGame;
        }

        private void buildPartial0(InboundInGame inboundInGame) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                inboundInGame.minecraftVersion_ = this.minecraftVersionBuilder_ == null ? this.minecraftVersion_ : this.minecraftVersionBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                inboundInGame.isLaunch_ = this.isLaunch_;
            }
            if ((n & 4) != 0) {
                inboundInGame.modpack_ = this.modpackBuilder_ == null ? this.modpack_ : this.modpackBuilder_.build();
                n2 |= 2;
            }
            if ((n & 8) != 0) {
                inboundInGame.isBadlion_ = this.isBadlion_;
            }
            InboundInGame inboundInGame2 = inboundInGame;
            inboundInGame2.bitField0_ = inboundInGame2.bitField0_ | n2;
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
            if (message instanceof InboundInGame) {
                return this.mergeFrom((InboundInGame)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InboundInGame inboundInGame) {
            if (inboundInGame == InboundInGame.getDefaultInstance()) {
                return this;
            }
            if (inboundInGame.hasMinecraftVersion()) {
                this.mergeMinecraftVersion(inboundInGame.getMinecraftVersion());
            }
            if (inboundInGame.getIsLaunch()) {
                this.setIsLaunch(inboundInGame.getIsLaunch());
            }
            if (inboundInGame.hasModpack()) {
                this.mergeModpack(inboundInGame.getModpack());
            }
            if (inboundInGame.getIsBadlion()) {
                this.setIsBadlion(inboundInGame.getIsBadlion());
            }
            this.mergeUnknownFields(inboundInGame.getUnknownFields());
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
                            codedInputStream.readMessage(this.getMinecraftVersionFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 16: {
                            this.isLaunch_ = codedInputStream.readBool();
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getModpackFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 32: {
                            this.isBadlion_ = codedInputStream.readBool();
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
        public boolean hasMinecraftVersion() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public MinecraftVersion getMinecraftVersion() {
            if (this.minecraftVersionBuilder_ == null) {
                return this.minecraftVersion_ == null ? MinecraftVersion.getDefaultInstance() : this.minecraftVersion_;
            }
            return this.minecraftVersionBuilder_.getMessage();
        }

        public Builder setMinecraftVersion(MinecraftVersion minecraftVersion) {
            if (this.minecraftVersionBuilder_ == null) {
                if (minecraftVersion == null) {
                    throw new NullPointerException();
                }
                this.minecraftVersion_ = minecraftVersion;
            } else {
                this.minecraftVersionBuilder_.setMessage(minecraftVersion);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setMinecraftVersion(MinecraftVersion.Builder builder) {
            if (this.minecraftVersionBuilder_ == null) {
                this.minecraftVersion_ = builder.build();
            } else {
                this.minecraftVersionBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeMinecraftVersion(MinecraftVersion minecraftVersion) {
            if (this.minecraftVersionBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.minecraftVersion_ != null && this.minecraftVersion_ != MinecraftVersion.getDefaultInstance()) {
                    this.getMinecraftVersionBuilder().mergeFrom(minecraftVersion);
                } else {
                    this.minecraftVersion_ = minecraftVersion;
                }
            } else {
                this.minecraftVersionBuilder_.mergeFrom(minecraftVersion);
            }
            if (this.minecraftVersion_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearMinecraftVersion() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.minecraftVersion_ = null;
            if (this.minecraftVersionBuilder_ != null) {
                this.minecraftVersionBuilder_.dispose();
                this.minecraftVersionBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public MinecraftVersion.Builder getMinecraftVersionBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getMinecraftVersionFieldBuilder().getBuilder();
        }

        @Override
        public MinecraftVersionOrBuilder getMinecraftVersionOrBuilder() {
            if (this.minecraftVersionBuilder_ != null) {
                return this.minecraftVersionBuilder_.getMessageOrBuilder();
            }
            return this.minecraftVersion_ == null ? MinecraftVersion.getDefaultInstance() : this.minecraftVersion_;
        }

        private SingleFieldBuilderV3<MinecraftVersion, MinecraftVersion.Builder, MinecraftVersionOrBuilder> getMinecraftVersionFieldBuilder() {
            if (this.minecraftVersionBuilder_ == null) {
                this.minecraftVersionBuilder_ = new SingleFieldBuilderV3(this.getMinecraftVersion(), this.getParentForChildren(), this.isClean());
                this.minecraftVersion_ = null;
            }
            return this.minecraftVersionBuilder_;
        }

        @Override
        public boolean getIsLaunch() {
            return this.isLaunch_;
        }

        public Builder setIsLaunch(boolean bl) {
            this.isLaunch_ = bl;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearIsLaunch() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.isLaunch_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasModpack() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public PlayerModpack getModpack() {
            if (this.modpackBuilder_ == null) {
                return this.modpack_ == null ? PlayerModpack.getDefaultInstance() : this.modpack_;
            }
            return this.modpackBuilder_.getMessage();
        }

        public Builder setModpack(PlayerModpack playerModpack) {
            if (this.modpackBuilder_ == null) {
                if (playerModpack == null) {
                    throw new NullPointerException();
                }
                this.modpack_ = playerModpack;
            } else {
                this.modpackBuilder_.setMessage(playerModpack);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setModpack(PlayerModpack.Builder builder) {
            if (this.modpackBuilder_ == null) {
                this.modpack_ = builder.build();
            } else {
                this.modpackBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeModpack(PlayerModpack playerModpack) {
            if (this.modpackBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.modpack_ != null && this.modpack_ != PlayerModpack.getDefaultInstance()) {
                    this.getModpackBuilder().mergeFrom(playerModpack);
                } else {
                    this.modpack_ = playerModpack;
                }
            } else {
                this.modpackBuilder_.mergeFrom(playerModpack);
            }
            if (this.modpack_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearModpack() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.modpack_ = null;
            if (this.modpackBuilder_ != null) {
                this.modpackBuilder_.dispose();
                this.modpackBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PlayerModpack.Builder getModpackBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getModpackFieldBuilder().getBuilder();
        }

        @Override
        public PlayerModpackOrBuilder getModpackOrBuilder() {
            if (this.modpackBuilder_ != null) {
                return this.modpackBuilder_.getMessageOrBuilder();
            }
            return this.modpack_ == null ? PlayerModpack.getDefaultInstance() : this.modpack_;
        }

        private SingleFieldBuilderV3<PlayerModpack, PlayerModpack.Builder, PlayerModpackOrBuilder> getModpackFieldBuilder() {
            if (this.modpackBuilder_ == null) {
                this.modpackBuilder_ = new SingleFieldBuilderV3(this.getModpack(), this.getParentForChildren(), this.isClean());
                this.modpack_ = null;
            }
            return this.modpackBuilder_;
        }

        @Override
        public boolean getIsBadlion() {
            return this.isBadlion_;
        }

        public Builder setIsBadlion(boolean bl) {
            this.isBadlion_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearIsBadlion() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.isBadlion_ = false;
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

