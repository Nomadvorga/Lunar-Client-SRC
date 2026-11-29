/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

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
import com.lunarclient.common.v1.InboundHostedWorld;
import com.lunarclient.common.v1.InboundHostedWorldOrBuilder;
import com.lunarclient.common.v1.InboundInGame;
import com.lunarclient.common.v1.InboundInGameOrBuilder;
import com.lunarclient.common.v1.InboundInLauncher;
import com.lunarclient.common.v1.InboundInLauncherOrBuilder;
import com.lunarclient.common.v1.InboundInMenus;
import com.lunarclient.common.v1.InboundInMenusOrBuilder;
import com.lunarclient.common.v1.InboundLocationOrBuilder;
import com.lunarclient.common.v1.InboundLocationProto;
import com.lunarclient.common.v1.InboundMinecraftRealms;
import com.lunarclient.common.v1.InboundMinecraftRealmsOrBuilder;
import com.lunarclient.common.v1.InboundReplayWorld;
import com.lunarclient.common.v1.InboundReplayWorldOrBuilder;
import com.lunarclient.common.v1.InboundRewindWorld;
import com.lunarclient.common.v1.InboundRewindWorldOrBuilder;
import com.lunarclient.common.v1.InboundServer;
import com.lunarclient.common.v1.InboundServerOrBuilder;
import com.lunarclient.common.v1.InboundSinglePlayer;
import com.lunarclient.common.v1.InboundSinglePlayerOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class InboundLocation
extends GeneratedMessageV3
implements InboundLocationOrBuilder {
    final static private long serialVersionUID = 0L;
    private int locationCase_ = 0;
    private Object location_;
    public final static int SERVER_FIELD_NUMBER = 1;
    public final static int SINGLE_PLAYER_FIELD_NUMBER = 2;
    public final static int MINECRAFT_REALMS_FIELD_NUMBER = 3;
    public final static int IN_MENUS_FIELD_NUMBER = 4;
    public final static int IN_LAUNCHER_FIELD_NUMBER = 5;
    public final static int HOSTED_WORLD_FIELD_NUMBER = 6;
    public final static int REPLAY_WORLD_FIELD_NUMBER = 7;
    public final static int IN_GAME_FIELD_NUMBER = 8;
    public final static int REWIND_WORLD_FIELD_NUMBER = 9;
    private byte memoizedIsInitialized = -1;
    final static private InboundLocation DEFAULT_INSTANCE = new InboundLocation();
    final static private Parser<InboundLocation> PARSER = new AbstractParser<InboundLocation>(){

        @Override
        public InboundLocation com_lunarclient_common_v1_InboundLocation_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = InboundLocation.newBuilder();
            try {
                builder.com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundLocation_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundLocation_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundLocation_buildPartial());
            }
            return builder.com_lunarclient_common_v1_InboundLocation_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundLocation_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private InboundLocation(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private InboundLocation() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new InboundLocation();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return InboundLocationProto.internal_static_lunarclient_common_v1_InboundLocation_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return InboundLocationProto.internal_static_lunarclient_common_v1_InboundLocation_fieldAccessorTable.ensureFieldAccessorsInitialized(InboundLocation.class, Builder.class);
    }

    @Override
    public LocationCase getLocationCase() {
        return LocationCase.forNumber(this.locationCase_);
    }

    @Override
    public boolean hasServer() {
        return this.locationCase_ == 1;
    }

    @Override
    public InboundServer getServer() {
        if (this.locationCase_ == 1) {
            return (InboundServer)this.location_;
        }
        return InboundServer.getDefaultInstance();
    }

    @Override
    public InboundServerOrBuilder getServerOrBuilder() {
        if (this.locationCase_ == 1) {
            return (InboundServer)this.location_;
        }
        return InboundServer.getDefaultInstance();
    }

    @Override
    public boolean hasSinglePlayer() {
        return this.locationCase_ == 2;
    }

    @Override
    public InboundSinglePlayer getSinglePlayer() {
        if (this.locationCase_ == 2) {
            return (InboundSinglePlayer)this.location_;
        }
        return InboundSinglePlayer.getDefaultInstance();
    }

    @Override
    public InboundSinglePlayerOrBuilder getSinglePlayerOrBuilder() {
        if (this.locationCase_ == 2) {
            return (InboundSinglePlayer)this.location_;
        }
        return InboundSinglePlayer.getDefaultInstance();
    }

    @Override
    public boolean hasMinecraftRealms() {
        return this.locationCase_ == 3;
    }

    @Override
    public InboundMinecraftRealms getMinecraftRealms() {
        if (this.locationCase_ == 3) {
            return (InboundMinecraftRealms)this.location_;
        }
        return InboundMinecraftRealms.getDefaultInstance();
    }

    @Override
    public InboundMinecraftRealmsOrBuilder getMinecraftRealmsOrBuilder() {
        if (this.locationCase_ == 3) {
            return (InboundMinecraftRealms)this.location_;
        }
        return InboundMinecraftRealms.getDefaultInstance();
    }

    @Override
    public boolean hasInMenus() {
        return this.locationCase_ == 4;
    }

    @Override
    public InboundInMenus getInMenus() {
        if (this.locationCase_ == 4) {
            return (InboundInMenus)this.location_;
        }
        return InboundInMenus.getDefaultInstance();
    }

    @Override
    public InboundInMenusOrBuilder getInMenusOrBuilder() {
        if (this.locationCase_ == 4) {
            return (InboundInMenus)this.location_;
        }
        return InboundInMenus.getDefaultInstance();
    }

    @Override
    public boolean hasInLauncher() {
        return this.locationCase_ == 5;
    }

    @Override
    public InboundInLauncher getInLauncher() {
        if (this.locationCase_ == 5) {
            return (InboundInLauncher)this.location_;
        }
        return InboundInLauncher.getDefaultInstance();
    }

    @Override
    public InboundInLauncherOrBuilder getInLauncherOrBuilder() {
        if (this.locationCase_ == 5) {
            return (InboundInLauncher)this.location_;
        }
        return InboundInLauncher.getDefaultInstance();
    }

    @Override
    public boolean hasHostedWorld() {
        return this.locationCase_ == 6;
    }

    @Override
    public InboundHostedWorld getHostedWorld() {
        if (this.locationCase_ == 6) {
            return (InboundHostedWorld)this.location_;
        }
        return InboundHostedWorld.getDefaultInstance();
    }

    @Override
    public InboundHostedWorldOrBuilder getHostedWorldOrBuilder() {
        if (this.locationCase_ == 6) {
            return (InboundHostedWorld)this.location_;
        }
        return InboundHostedWorld.getDefaultInstance();
    }

    @Override
    public boolean hasReplayWorld() {
        return this.locationCase_ == 7;
    }

    @Override
    public InboundReplayWorld getReplayWorld() {
        if (this.locationCase_ == 7) {
            return (InboundReplayWorld)this.location_;
        }
        return InboundReplayWorld.getDefaultInstance();
    }

    @Override
    public InboundReplayWorldOrBuilder getReplayWorldOrBuilder() {
        if (this.locationCase_ == 7) {
            return (InboundReplayWorld)this.location_;
        }
        return InboundReplayWorld.getDefaultInstance();
    }

    @Override
    public boolean hasInGame() {
        return this.locationCase_ == 8;
    }

    @Override
    public InboundInGame getInGame() {
        if (this.locationCase_ == 8) {
            return (InboundInGame)this.location_;
        }
        return InboundInGame.getDefaultInstance();
    }

    @Override
    public InboundInGameOrBuilder getInGameOrBuilder() {
        if (this.locationCase_ == 8) {
            return (InboundInGame)this.location_;
        }
        return InboundInGame.getDefaultInstance();
    }

    @Override
    public boolean hasRewindWorld() {
        return this.locationCase_ == 9;
    }

    @Override
    public InboundRewindWorld getRewindWorld() {
        if (this.locationCase_ == 9) {
            return (InboundRewindWorld)this.location_;
        }
        return InboundRewindWorld.getDefaultInstance();
    }

    @Override
    public InboundRewindWorldOrBuilder getRewindWorldOrBuilder() {
        if (this.locationCase_ == 9) {
            return (InboundRewindWorld)this.location_;
        }
        return InboundRewindWorld.getDefaultInstance();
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
        if (this.locationCase_ == 1) {
            codedOutputStream.writeMessage(1, (InboundServer)this.location_);
        }
        if (this.locationCase_ == 2) {
            codedOutputStream.writeMessage(2, (InboundSinglePlayer)this.location_);
        }
        if (this.locationCase_ == 3) {
            codedOutputStream.writeMessage(3, (InboundMinecraftRealms)this.location_);
        }
        if (this.locationCase_ == 4) {
            codedOutputStream.writeMessage(4, (InboundInMenus)this.location_);
        }
        if (this.locationCase_ == 5) {
            codedOutputStream.writeMessage(5, (InboundInLauncher)this.location_);
        }
        if (this.locationCase_ == 6) {
            codedOutputStream.writeMessage(6, (InboundHostedWorld)this.location_);
        }
        if (this.locationCase_ == 7) {
            codedOutputStream.writeMessage(7, (InboundReplayWorld)this.location_);
        }
        if (this.locationCase_ == 8) {
            codedOutputStream.writeMessage(8, (InboundInGame)this.location_);
        }
        if (this.locationCase_ == 9) {
            codedOutputStream.writeMessage(9, (InboundRewindWorld)this.location_);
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
        if (this.locationCase_ == 1) {
            n += CodedOutputStream.computeMessageSize(1, (InboundServer)this.location_);
        }
        if (this.locationCase_ == 2) {
            n += CodedOutputStream.computeMessageSize(2, (InboundSinglePlayer)this.location_);
        }
        if (this.locationCase_ == 3) {
            n += CodedOutputStream.computeMessageSize(3, (InboundMinecraftRealms)this.location_);
        }
        if (this.locationCase_ == 4) {
            n += CodedOutputStream.computeMessageSize(4, (InboundInMenus)this.location_);
        }
        if (this.locationCase_ == 5) {
            n += CodedOutputStream.computeMessageSize(5, (InboundInLauncher)this.location_);
        }
        if (this.locationCase_ == 6) {
            n += CodedOutputStream.computeMessageSize(6, (InboundHostedWorld)this.location_);
        }
        if (this.locationCase_ == 7) {
            n += CodedOutputStream.computeMessageSize(7, (InboundReplayWorld)this.location_);
        }
        if (this.locationCase_ == 8) {
            n += CodedOutputStream.computeMessageSize(8, (InboundInGame)this.location_);
        }
        if (this.locationCase_ == 9) {
            n += CodedOutputStream.computeMessageSize(9, (InboundRewindWorld)this.location_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof InboundLocation)) {
            return super.equals(object);
        }
        InboundLocation inboundLocation = (InboundLocation)object;
        if (!this.getLocationCase().equals(inboundLocation.getLocationCase())) {
            return false;
        }
        switch (this.locationCase_) {
            case 1: {
                if (this.getServer().equals(inboundLocation.getServer())) break;
                return false;
            }
            case 2: {
                if (this.getSinglePlayer().equals(inboundLocation.getSinglePlayer())) break;
                return false;
            }
            case 3: {
                if (this.getMinecraftRealms().equals(inboundLocation.getMinecraftRealms())) break;
                return false;
            }
            case 4: {
                if (this.getInMenus().equals(inboundLocation.getInMenus())) break;
                return false;
            }
            case 5: {
                if (this.getInLauncher().equals(inboundLocation.getInLauncher())) break;
                return false;
            }
            case 6: {
                if (this.getHostedWorld().equals(inboundLocation.getHostedWorld())) break;
                return false;
            }
            case 7: {
                if (this.getReplayWorld().equals(inboundLocation.getReplayWorld())) break;
                return false;
            }
            case 8: {
                if (this.getInGame().equals(inboundLocation.getInGame())) break;
                return false;
            }
            case 9: {
                if (this.getRewindWorld().equals(inboundLocation.getRewindWorld())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(inboundLocation.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + InboundLocation.getDescriptor().hashCode();
        switch (this.locationCase_) {
            case 1: {
                n = 37 * n + 1;
                n = 53 * n + this.getServer().hashCode();
                break;
            }
            case 2: {
                n = 37 * n + 2;
                n = 53 * n + this.getSinglePlayer().hashCode();
                break;
            }
            case 3: {
                n = 37 * n + 3;
                n = 53 * n + this.getMinecraftRealms().hashCode();
                break;
            }
            case 4: {
                n = 37 * n + 4;
                n = 53 * n + this.getInMenus().hashCode();
                break;
            }
            case 5: {
                n = 37 * n + 5;
                n = 53 * n + this.getInLauncher().hashCode();
                break;
            }
            case 6: {
                n = 37 * n + 6;
                n = 53 * n + this.getHostedWorld().hashCode();
                break;
            }
            case 7: {
                n = 37 * n + 7;
                n = 53 * n + this.getReplayWorld().hashCode();
                break;
            }
            case 8: {
                n = 37 * n + 8;
                n = 53 * n + this.getInGame().hashCode();
                break;
            }
            case 9: {
                n = 37 * n + 9;
                n = 53 * n + this.getRewindWorld().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static InboundLocation parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InboundLocation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InboundLocation parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static InboundLocation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static InboundLocation parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static InboundLocation parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static InboundLocation parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InboundLocation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InboundLocation parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InboundLocation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InboundLocation parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InboundLocation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_InboundLocation$Builder_newBuilderForType() {
        return InboundLocation.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_InboundLocation$Builder_toBuilder();
    }

    public static Builder newBuilder(InboundLocation inboundLocation) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_InboundLocation$Builder_toBuilder().mergeFrom(inboundLocation);
    }

    @Override
    public Builder com_lunarclient_common_v1_InboundLocation$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_InboundLocation$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static InboundLocation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<InboundLocation> parser() {
        return PARSER;
    }

    public Parser<InboundLocation> getParserForType() {
        return PARSER;
    }

    @Override
    public InboundLocation com_lunarclient_common_v1_InboundLocation_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_InboundLocation$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_InboundLocation$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_InboundLocation$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_InboundLocation$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_InboundLocation$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_InboundLocation_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_InboundLocation_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements InboundLocationOrBuilder {
        private int locationCase_ = 0;
        private Object location_;
        private int bitField0_;
        private SingleFieldBuilderV3<InboundServer, InboundServer.Builder, InboundServerOrBuilder> serverBuilder_;
        private SingleFieldBuilderV3<InboundSinglePlayer, InboundSinglePlayer.Builder, InboundSinglePlayerOrBuilder> singlePlayerBuilder_;
        private SingleFieldBuilderV3<InboundMinecraftRealms, InboundMinecraftRealms.Builder, InboundMinecraftRealmsOrBuilder> minecraftRealmsBuilder_;
        private SingleFieldBuilderV3<InboundInMenus, InboundInMenus.Builder, InboundInMenusOrBuilder> inMenusBuilder_;
        private SingleFieldBuilderV3<InboundInLauncher, InboundInLauncher.Builder, InboundInLauncherOrBuilder> inLauncherBuilder_;
        private SingleFieldBuilderV3<InboundHostedWorld, InboundHostedWorld.Builder, InboundHostedWorldOrBuilder> hostedWorldBuilder_;
        private SingleFieldBuilderV3<InboundReplayWorld, InboundReplayWorld.Builder, InboundReplayWorldOrBuilder> replayWorldBuilder_;
        private SingleFieldBuilderV3<InboundInGame, InboundInGame.Builder, InboundInGameOrBuilder> inGameBuilder_;
        private SingleFieldBuilderV3<InboundRewindWorld, InboundRewindWorld.Builder, InboundRewindWorldOrBuilder> rewindWorldBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundLocation_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundLocation_fieldAccessorTable.ensureFieldAccessorsInitialized(InboundLocation.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.serverBuilder_ != null) {
                this.serverBuilder_.clear();
            }
            if (this.singlePlayerBuilder_ != null) {
                this.singlePlayerBuilder_.clear();
            }
            if (this.minecraftRealmsBuilder_ != null) {
                this.minecraftRealmsBuilder_.clear();
            }
            if (this.inMenusBuilder_ != null) {
                this.inMenusBuilder_.clear();
            }
            if (this.inLauncherBuilder_ != null) {
                this.inLauncherBuilder_.clear();
            }
            if (this.hostedWorldBuilder_ != null) {
                this.hostedWorldBuilder_.clear();
            }
            if (this.replayWorldBuilder_ != null) {
                this.replayWorldBuilder_.clear();
            }
            if (this.inGameBuilder_ != null) {
                this.inGameBuilder_.clear();
            }
            if (this.rewindWorldBuilder_ != null) {
                this.rewindWorldBuilder_.clear();
            }
            this.locationCase_ = 0;
            this.location_ = null;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundLocation_descriptor;
        }

        @Override
        public InboundLocation com_lunarclient_common_v1_InboundLocation_getDefaultInstanceForType() {
            return InboundLocation.getDefaultInstance();
        }

        @Override
        public InboundLocation com_lunarclient_common_v1_InboundLocation_build() {
            InboundLocation inboundLocation = this.com_lunarclient_common_v1_InboundLocation_buildPartial();
            if (!inboundLocation.isInitialized()) {
                throw Builder.newUninitializedMessageException(inboundLocation);
            }
            return inboundLocation;
        }

        @Override
        public InboundLocation com_lunarclient_common_v1_InboundLocation_buildPartial() {
            InboundLocation inboundLocation = new InboundLocation(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(inboundLocation);
            }
            this.buildPartialOneofs(inboundLocation);
            this.onBuilt();
            return inboundLocation;
        }

        private void buildPartial0(InboundLocation inboundLocation) {
            int n = this.bitField0_;
        }

        private void buildPartialOneofs(InboundLocation inboundLocation) {
            inboundLocation.locationCase_ = this.locationCase_;
            inboundLocation.location_ = this.location_;
            if (this.locationCase_ == 1 && this.serverBuilder_ != null) {
                inboundLocation.location_ = this.serverBuilder_.build();
            }
            if (this.locationCase_ == 2 && this.singlePlayerBuilder_ != null) {
                inboundLocation.location_ = this.singlePlayerBuilder_.build();
            }
            if (this.locationCase_ == 3 && this.minecraftRealmsBuilder_ != null) {
                inboundLocation.location_ = this.minecraftRealmsBuilder_.build();
            }
            if (this.locationCase_ == 4 && this.inMenusBuilder_ != null) {
                inboundLocation.location_ = this.inMenusBuilder_.build();
            }
            if (this.locationCase_ == 5 && this.inLauncherBuilder_ != null) {
                inboundLocation.location_ = this.inLauncherBuilder_.build();
            }
            if (this.locationCase_ == 6 && this.hostedWorldBuilder_ != null) {
                inboundLocation.location_ = this.hostedWorldBuilder_.build();
            }
            if (this.locationCase_ == 7 && this.replayWorldBuilder_ != null) {
                inboundLocation.location_ = this.replayWorldBuilder_.build();
            }
            if (this.locationCase_ == 8 && this.inGameBuilder_ != null) {
                inboundLocation.location_ = this.inGameBuilder_.build();
            }
            if (this.locationCase_ == 9 && this.rewindWorldBuilder_ != null) {
                inboundLocation.location_ = this.rewindWorldBuilder_.build();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(Message message) {
            if (message instanceof InboundLocation) {
                return this.mergeFrom((InboundLocation)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InboundLocation inboundLocation) {
            if (inboundLocation == InboundLocation.getDefaultInstance()) {
                return this;
            }
            switch (inboundLocation.getLocationCase()) {
                case SERVER: {
                    this.mergeServer(inboundLocation.getServer());
                    break;
                }
                case SINGLE_PLAYER: {
                    this.mergeSinglePlayer(inboundLocation.getSinglePlayer());
                    break;
                }
                case MINECRAFT_REALMS: {
                    this.mergeMinecraftRealms(inboundLocation.getMinecraftRealms());
                    break;
                }
                case IN_MENUS: {
                    this.mergeInMenus(inboundLocation.getInMenus());
                    break;
                }
                case IN_LAUNCHER: {
                    this.mergeInLauncher(inboundLocation.getInLauncher());
                    break;
                }
                case HOSTED_WORLD: {
                    this.mergeHostedWorld(inboundLocation.getHostedWorld());
                    break;
                }
                case REPLAY_WORLD: {
                    this.mergeReplayWorld(inboundLocation.getReplayWorld());
                    break;
                }
                case IN_GAME: {
                    this.mergeInGame(inboundLocation.getInGame());
                    break;
                }
                case REWIND_WORLD: {
                    this.mergeRewindWorld(inboundLocation.getRewindWorld());
                    break;
                }
            }
            this.com_lunarclient_common_v1_InboundLocation$Builder_mergeUnknownFields(inboundLocation.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block17: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block17;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getServerFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 1;
                            continue block17;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getSinglePlayerFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 2;
                            continue block17;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getMinecraftRealmsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 3;
                            continue block17;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getInMenusFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 4;
                            continue block17;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getInLauncherFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 5;
                            continue block17;
                        }
                        case 50: {
                            codedInputStream.readMessage(this.getHostedWorldFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 6;
                            continue block17;
                        }
                        case 58: {
                            codedInputStream.readMessage(this.getReplayWorldFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 7;
                            continue block17;
                        }
                        case 66: {
                            codedInputStream.readMessage(this.getInGameFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 8;
                            continue block17;
                        }
                        case 74: {
                            codedInputStream.readMessage(this.getRewindWorldFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 9;
                            continue block17;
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
        public LocationCase getLocationCase() {
            return LocationCase.forNumber(this.locationCase_);
        }

        public Builder clearLocation() {
            this.locationCase_ = 0;
            this.location_ = null;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasServer() {
            return this.locationCase_ == 1;
        }

        @Override
        public InboundServer getServer() {
            if (this.serverBuilder_ == null) {
                if (this.locationCase_ == 1) {
                    return (InboundServer)this.location_;
                }
                return InboundServer.getDefaultInstance();
            }
            if (this.locationCase_ == 1) {
                return this.serverBuilder_.getMessage();
            }
            return InboundServer.getDefaultInstance();
        }

        public Builder setServer(InboundServer inboundServer) {
            if (this.serverBuilder_ == null) {
                if (inboundServer == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundServer;
                this.onChanged();
            } else {
                this.serverBuilder_.setMessage(inboundServer);
            }
            this.locationCase_ = 1;
            return this;
        }

        public Builder setServer(InboundServer.Builder builder) {
            if (this.serverBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundServer_build();
                this.onChanged();
            } else {
                this.serverBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundServer_build());
            }
            this.locationCase_ = 1;
            return this;
        }

        public Builder mergeServer(InboundServer inboundServer) {
            if (this.serverBuilder_ == null) {
                this.location_ = this.locationCase_ == 1 && this.location_ != InboundServer.getDefaultInstance() ? InboundServer.newBuilder((InboundServer)this.location_).mergeFrom(inboundServer).com_lunarclient_common_v1_InboundServer_buildPartial() : inboundServer;
                this.onChanged();
            } else if (this.locationCase_ == 1) {
                this.serverBuilder_.mergeFrom(inboundServer);
            } else {
                this.serverBuilder_.setMessage(inboundServer);
            }
            this.locationCase_ = 1;
            return this;
        }

        public Builder clearServer() {
            if (this.serverBuilder_ == null) {
                if (this.locationCase_ == 1) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 1) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.serverBuilder_.clear();
            }
            return this;
        }

        public InboundServer.Builder getServerBuilder() {
            return this.getServerFieldBuilder().getBuilder();
        }

        @Override
        public InboundServerOrBuilder getServerOrBuilder() {
            if (this.locationCase_ == 1 && this.serverBuilder_ != null) {
                return this.serverBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 1) {
                return (InboundServer)this.location_;
            }
            return InboundServer.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundServer, InboundServer.Builder, InboundServerOrBuilder> getServerFieldBuilder() {
            if (this.serverBuilder_ == null) {
                if (this.locationCase_ != 1) {
                    this.location_ = InboundServer.getDefaultInstance();
                }
                this.serverBuilder_ = new SingleFieldBuilderV3((InboundServer)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 1;
            this.onChanged();
            return this.serverBuilder_;
        }

        @Override
        public boolean hasSinglePlayer() {
            return this.locationCase_ == 2;
        }

        @Override
        public InboundSinglePlayer getSinglePlayer() {
            if (this.singlePlayerBuilder_ == null) {
                if (this.locationCase_ == 2) {
                    return (InboundSinglePlayer)this.location_;
                }
                return InboundSinglePlayer.getDefaultInstance();
            }
            if (this.locationCase_ == 2) {
                return this.singlePlayerBuilder_.getMessage();
            }
            return InboundSinglePlayer.getDefaultInstance();
        }

        public Builder setSinglePlayer(InboundSinglePlayer inboundSinglePlayer) {
            if (this.singlePlayerBuilder_ == null) {
                if (inboundSinglePlayer == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundSinglePlayer;
                this.onChanged();
            } else {
                this.singlePlayerBuilder_.setMessage(inboundSinglePlayer);
            }
            this.locationCase_ = 2;
            return this;
        }

        public Builder setSinglePlayer(InboundSinglePlayer.Builder builder) {
            if (this.singlePlayerBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundSinglePlayer_build();
                this.onChanged();
            } else {
                this.singlePlayerBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundSinglePlayer_build());
            }
            this.locationCase_ = 2;
            return this;
        }

        public Builder mergeSinglePlayer(InboundSinglePlayer inboundSinglePlayer) {
            if (this.singlePlayerBuilder_ == null) {
                this.location_ = this.locationCase_ == 2 && this.location_ != InboundSinglePlayer.getDefaultInstance() ? InboundSinglePlayer.newBuilder((InboundSinglePlayer)this.location_).mergeFrom(inboundSinglePlayer).com_lunarclient_common_v1_InboundSinglePlayer_buildPartial() : inboundSinglePlayer;
                this.onChanged();
            } else if (this.locationCase_ == 2) {
                this.singlePlayerBuilder_.mergeFrom(inboundSinglePlayer);
            } else {
                this.singlePlayerBuilder_.setMessage(inboundSinglePlayer);
            }
            this.locationCase_ = 2;
            return this;
        }

        public Builder clearSinglePlayer() {
            if (this.singlePlayerBuilder_ == null) {
                if (this.locationCase_ == 2) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 2) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.singlePlayerBuilder_.clear();
            }
            return this;
        }

        public InboundSinglePlayer.Builder getSinglePlayerBuilder() {
            return this.getSinglePlayerFieldBuilder().getBuilder();
        }

        @Override
        public InboundSinglePlayerOrBuilder getSinglePlayerOrBuilder() {
            if (this.locationCase_ == 2 && this.singlePlayerBuilder_ != null) {
                return this.singlePlayerBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 2) {
                return (InboundSinglePlayer)this.location_;
            }
            return InboundSinglePlayer.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundSinglePlayer, InboundSinglePlayer.Builder, InboundSinglePlayerOrBuilder> getSinglePlayerFieldBuilder() {
            if (this.singlePlayerBuilder_ == null) {
                if (this.locationCase_ != 2) {
                    this.location_ = InboundSinglePlayer.getDefaultInstance();
                }
                this.singlePlayerBuilder_ = new SingleFieldBuilderV3((InboundSinglePlayer)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 2;
            this.onChanged();
            return this.singlePlayerBuilder_;
        }

        @Override
        public boolean hasMinecraftRealms() {
            return this.locationCase_ == 3;
        }

        @Override
        public InboundMinecraftRealms getMinecraftRealms() {
            if (this.minecraftRealmsBuilder_ == null) {
                if (this.locationCase_ == 3) {
                    return (InboundMinecraftRealms)this.location_;
                }
                return InboundMinecraftRealms.getDefaultInstance();
            }
            if (this.locationCase_ == 3) {
                return this.minecraftRealmsBuilder_.getMessage();
            }
            return InboundMinecraftRealms.getDefaultInstance();
        }

        public Builder setMinecraftRealms(InboundMinecraftRealms inboundMinecraftRealms) {
            if (this.minecraftRealmsBuilder_ == null) {
                if (inboundMinecraftRealms == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundMinecraftRealms;
                this.onChanged();
            } else {
                this.minecraftRealmsBuilder_.setMessage(inboundMinecraftRealms);
            }
            this.locationCase_ = 3;
            return this;
        }

        public Builder setMinecraftRealms(InboundMinecraftRealms.Builder builder) {
            if (this.minecraftRealmsBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundMinecraftRealms_build();
                this.onChanged();
            } else {
                this.minecraftRealmsBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundMinecraftRealms_build());
            }
            this.locationCase_ = 3;
            return this;
        }

        public Builder mergeMinecraftRealms(InboundMinecraftRealms inboundMinecraftRealms) {
            if (this.minecraftRealmsBuilder_ == null) {
                this.location_ = this.locationCase_ == 3 && this.location_ != InboundMinecraftRealms.getDefaultInstance() ? InboundMinecraftRealms.newBuilder((InboundMinecraftRealms)this.location_).mergeFrom(inboundMinecraftRealms).com_lunarclient_common_v1_InboundMinecraftRealms_buildPartial() : inboundMinecraftRealms;
                this.onChanged();
            } else if (this.locationCase_ == 3) {
                this.minecraftRealmsBuilder_.mergeFrom(inboundMinecraftRealms);
            } else {
                this.minecraftRealmsBuilder_.setMessage(inboundMinecraftRealms);
            }
            this.locationCase_ = 3;
            return this;
        }

        public Builder clearMinecraftRealms() {
            if (this.minecraftRealmsBuilder_ == null) {
                if (this.locationCase_ == 3) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 3) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.minecraftRealmsBuilder_.clear();
            }
            return this;
        }

        public InboundMinecraftRealms.Builder getMinecraftRealmsBuilder() {
            return this.getMinecraftRealmsFieldBuilder().getBuilder();
        }

        @Override
        public InboundMinecraftRealmsOrBuilder getMinecraftRealmsOrBuilder() {
            if (this.locationCase_ == 3 && this.minecraftRealmsBuilder_ != null) {
                return this.minecraftRealmsBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 3) {
                return (InboundMinecraftRealms)this.location_;
            }
            return InboundMinecraftRealms.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundMinecraftRealms, InboundMinecraftRealms.Builder, InboundMinecraftRealmsOrBuilder> getMinecraftRealmsFieldBuilder() {
            if (this.minecraftRealmsBuilder_ == null) {
                if (this.locationCase_ != 3) {
                    this.location_ = InboundMinecraftRealms.getDefaultInstance();
                }
                this.minecraftRealmsBuilder_ = new SingleFieldBuilderV3((InboundMinecraftRealms)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 3;
            this.onChanged();
            return this.minecraftRealmsBuilder_;
        }

        @Override
        public boolean hasInMenus() {
            return this.locationCase_ == 4;
        }

        @Override
        public InboundInMenus getInMenus() {
            if (this.inMenusBuilder_ == null) {
                if (this.locationCase_ == 4) {
                    return (InboundInMenus)this.location_;
                }
                return InboundInMenus.getDefaultInstance();
            }
            if (this.locationCase_ == 4) {
                return this.inMenusBuilder_.getMessage();
            }
            return InboundInMenus.getDefaultInstance();
        }

        public Builder setInMenus(InboundInMenus inboundInMenus) {
            if (this.inMenusBuilder_ == null) {
                if (inboundInMenus == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundInMenus;
                this.onChanged();
            } else {
                this.inMenusBuilder_.setMessage(inboundInMenus);
            }
            this.locationCase_ = 4;
            return this;
        }

        public Builder setInMenus(InboundInMenus.Builder builder) {
            if (this.inMenusBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundInMenus_build();
                this.onChanged();
            } else {
                this.inMenusBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundInMenus_build());
            }
            this.locationCase_ = 4;
            return this;
        }

        public Builder mergeInMenus(InboundInMenus inboundInMenus) {
            if (this.inMenusBuilder_ == null) {
                this.location_ = this.locationCase_ == 4 && this.location_ != InboundInMenus.getDefaultInstance() ? InboundInMenus.newBuilder((InboundInMenus)this.location_).mergeFrom(inboundInMenus).com_lunarclient_common_v1_InboundInMenus_buildPartial() : inboundInMenus;
                this.onChanged();
            } else if (this.locationCase_ == 4) {
                this.inMenusBuilder_.mergeFrom(inboundInMenus);
            } else {
                this.inMenusBuilder_.setMessage(inboundInMenus);
            }
            this.locationCase_ = 4;
            return this;
        }

        public Builder clearInMenus() {
            if (this.inMenusBuilder_ == null) {
                if (this.locationCase_ == 4) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 4) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.inMenusBuilder_.clear();
            }
            return this;
        }

        public InboundInMenus.Builder getInMenusBuilder() {
            return this.getInMenusFieldBuilder().getBuilder();
        }

        @Override
        public InboundInMenusOrBuilder getInMenusOrBuilder() {
            if (this.locationCase_ == 4 && this.inMenusBuilder_ != null) {
                return this.inMenusBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 4) {
                return (InboundInMenus)this.location_;
            }
            return InboundInMenus.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundInMenus, InboundInMenus.Builder, InboundInMenusOrBuilder> getInMenusFieldBuilder() {
            if (this.inMenusBuilder_ == null) {
                if (this.locationCase_ != 4) {
                    this.location_ = InboundInMenus.getDefaultInstance();
                }
                this.inMenusBuilder_ = new SingleFieldBuilderV3((InboundInMenus)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 4;
            this.onChanged();
            return this.inMenusBuilder_;
        }

        @Override
        public boolean hasInLauncher() {
            return this.locationCase_ == 5;
        }

        @Override
        public InboundInLauncher getInLauncher() {
            if (this.inLauncherBuilder_ == null) {
                if (this.locationCase_ == 5) {
                    return (InboundInLauncher)this.location_;
                }
                return InboundInLauncher.getDefaultInstance();
            }
            if (this.locationCase_ == 5) {
                return this.inLauncherBuilder_.getMessage();
            }
            return InboundInLauncher.getDefaultInstance();
        }

        public Builder setInLauncher(InboundInLauncher inboundInLauncher) {
            if (this.inLauncherBuilder_ == null) {
                if (inboundInLauncher == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundInLauncher;
                this.onChanged();
            } else {
                this.inLauncherBuilder_.setMessage(inboundInLauncher);
            }
            this.locationCase_ = 5;
            return this;
        }

        public Builder setInLauncher(InboundInLauncher.Builder builder) {
            if (this.inLauncherBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundInLauncher_build();
                this.onChanged();
            } else {
                this.inLauncherBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundInLauncher_build());
            }
            this.locationCase_ = 5;
            return this;
        }

        public Builder mergeInLauncher(InboundInLauncher inboundInLauncher) {
            if (this.inLauncherBuilder_ == null) {
                this.location_ = this.locationCase_ == 5 && this.location_ != InboundInLauncher.getDefaultInstance() ? InboundInLauncher.newBuilder((InboundInLauncher)this.location_).mergeFrom(inboundInLauncher).com_lunarclient_common_v1_InboundInLauncher_buildPartial() : inboundInLauncher;
                this.onChanged();
            } else if (this.locationCase_ == 5) {
                this.inLauncherBuilder_.mergeFrom(inboundInLauncher);
            } else {
                this.inLauncherBuilder_.setMessage(inboundInLauncher);
            }
            this.locationCase_ = 5;
            return this;
        }

        public Builder clearInLauncher() {
            if (this.inLauncherBuilder_ == null) {
                if (this.locationCase_ == 5) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 5) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.inLauncherBuilder_.clear();
            }
            return this;
        }

        public InboundInLauncher.Builder getInLauncherBuilder() {
            return this.getInLauncherFieldBuilder().getBuilder();
        }

        @Override
        public InboundInLauncherOrBuilder getInLauncherOrBuilder() {
            if (this.locationCase_ == 5 && this.inLauncherBuilder_ != null) {
                return this.inLauncherBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 5) {
                return (InboundInLauncher)this.location_;
            }
            return InboundInLauncher.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundInLauncher, InboundInLauncher.Builder, InboundInLauncherOrBuilder> getInLauncherFieldBuilder() {
            if (this.inLauncherBuilder_ == null) {
                if (this.locationCase_ != 5) {
                    this.location_ = InboundInLauncher.getDefaultInstance();
                }
                this.inLauncherBuilder_ = new SingleFieldBuilderV3((InboundInLauncher)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 5;
            this.onChanged();
            return this.inLauncherBuilder_;
        }

        @Override
        public boolean hasHostedWorld() {
            return this.locationCase_ == 6;
        }

        @Override
        public InboundHostedWorld getHostedWorld() {
            if (this.hostedWorldBuilder_ == null) {
                if (this.locationCase_ == 6) {
                    return (InboundHostedWorld)this.location_;
                }
                return InboundHostedWorld.getDefaultInstance();
            }
            if (this.locationCase_ == 6) {
                return this.hostedWorldBuilder_.getMessage();
            }
            return InboundHostedWorld.getDefaultInstance();
        }

        public Builder setHostedWorld(InboundHostedWorld inboundHostedWorld) {
            if (this.hostedWorldBuilder_ == null) {
                if (inboundHostedWorld == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundHostedWorld;
                this.onChanged();
            } else {
                this.hostedWorldBuilder_.setMessage(inboundHostedWorld);
            }
            this.locationCase_ = 6;
            return this;
        }

        public Builder setHostedWorld(InboundHostedWorld.Builder builder) {
            if (this.hostedWorldBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundHostedWorld_build();
                this.onChanged();
            } else {
                this.hostedWorldBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundHostedWorld_build());
            }
            this.locationCase_ = 6;
            return this;
        }

        public Builder mergeHostedWorld(InboundHostedWorld inboundHostedWorld) {
            if (this.hostedWorldBuilder_ == null) {
                this.location_ = this.locationCase_ == 6 && this.location_ != InboundHostedWorld.getDefaultInstance() ? InboundHostedWorld.newBuilder((InboundHostedWorld)this.location_).mergeFrom(inboundHostedWorld).com_lunarclient_common_v1_InboundHostedWorld_buildPartial() : inboundHostedWorld;
                this.onChanged();
            } else if (this.locationCase_ == 6) {
                this.hostedWorldBuilder_.mergeFrom(inboundHostedWorld);
            } else {
                this.hostedWorldBuilder_.setMessage(inboundHostedWorld);
            }
            this.locationCase_ = 6;
            return this;
        }

        public Builder clearHostedWorld() {
            if (this.hostedWorldBuilder_ == null) {
                if (this.locationCase_ == 6) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 6) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.hostedWorldBuilder_.clear();
            }
            return this;
        }

        public InboundHostedWorld.Builder getHostedWorldBuilder() {
            return this.getHostedWorldFieldBuilder().getBuilder();
        }

        @Override
        public InboundHostedWorldOrBuilder getHostedWorldOrBuilder() {
            if (this.locationCase_ == 6 && this.hostedWorldBuilder_ != null) {
                return this.hostedWorldBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 6) {
                return (InboundHostedWorld)this.location_;
            }
            return InboundHostedWorld.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundHostedWorld, InboundHostedWorld.Builder, InboundHostedWorldOrBuilder> getHostedWorldFieldBuilder() {
            if (this.hostedWorldBuilder_ == null) {
                if (this.locationCase_ != 6) {
                    this.location_ = InboundHostedWorld.getDefaultInstance();
                }
                this.hostedWorldBuilder_ = new SingleFieldBuilderV3((InboundHostedWorld)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 6;
            this.onChanged();
            return this.hostedWorldBuilder_;
        }

        @Override
        public boolean hasReplayWorld() {
            return this.locationCase_ == 7;
        }

        @Override
        public InboundReplayWorld getReplayWorld() {
            if (this.replayWorldBuilder_ == null) {
                if (this.locationCase_ == 7) {
                    return (InboundReplayWorld)this.location_;
                }
                return InboundReplayWorld.getDefaultInstance();
            }
            if (this.locationCase_ == 7) {
                return this.replayWorldBuilder_.getMessage();
            }
            return InboundReplayWorld.getDefaultInstance();
        }

        public Builder setReplayWorld(InboundReplayWorld inboundReplayWorld) {
            if (this.replayWorldBuilder_ == null) {
                if (inboundReplayWorld == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundReplayWorld;
                this.onChanged();
            } else {
                this.replayWorldBuilder_.setMessage(inboundReplayWorld);
            }
            this.locationCase_ = 7;
            return this;
        }

        public Builder setReplayWorld(InboundReplayWorld.Builder builder) {
            if (this.replayWorldBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundReplayWorld_build();
                this.onChanged();
            } else {
                this.replayWorldBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundReplayWorld_build());
            }
            this.locationCase_ = 7;
            return this;
        }

        public Builder mergeReplayWorld(InboundReplayWorld inboundReplayWorld) {
            if (this.replayWorldBuilder_ == null) {
                this.location_ = this.locationCase_ == 7 && this.location_ != InboundReplayWorld.getDefaultInstance() ? InboundReplayWorld.newBuilder((InboundReplayWorld)this.location_).mergeFrom(inboundReplayWorld).com_lunarclient_common_v1_InboundReplayWorld_buildPartial() : inboundReplayWorld;
                this.onChanged();
            } else if (this.locationCase_ == 7) {
                this.replayWorldBuilder_.mergeFrom(inboundReplayWorld);
            } else {
                this.replayWorldBuilder_.setMessage(inboundReplayWorld);
            }
            this.locationCase_ = 7;
            return this;
        }

        public Builder clearReplayWorld() {
            if (this.replayWorldBuilder_ == null) {
                if (this.locationCase_ == 7) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 7) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.replayWorldBuilder_.clear();
            }
            return this;
        }

        public InboundReplayWorld.Builder getReplayWorldBuilder() {
            return this.getReplayWorldFieldBuilder().getBuilder();
        }

        @Override
        public InboundReplayWorldOrBuilder getReplayWorldOrBuilder() {
            if (this.locationCase_ == 7 && this.replayWorldBuilder_ != null) {
                return this.replayWorldBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 7) {
                return (InboundReplayWorld)this.location_;
            }
            return InboundReplayWorld.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundReplayWorld, InboundReplayWorld.Builder, InboundReplayWorldOrBuilder> getReplayWorldFieldBuilder() {
            if (this.replayWorldBuilder_ == null) {
                if (this.locationCase_ != 7) {
                    this.location_ = InboundReplayWorld.getDefaultInstance();
                }
                this.replayWorldBuilder_ = new SingleFieldBuilderV3((InboundReplayWorld)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 7;
            this.onChanged();
            return this.replayWorldBuilder_;
        }

        @Override
        public boolean hasInGame() {
            return this.locationCase_ == 8;
        }

        @Override
        public InboundInGame getInGame() {
            if (this.inGameBuilder_ == null) {
                if (this.locationCase_ == 8) {
                    return (InboundInGame)this.location_;
                }
                return InboundInGame.getDefaultInstance();
            }
            if (this.locationCase_ == 8) {
                return this.inGameBuilder_.getMessage();
            }
            return InboundInGame.getDefaultInstance();
        }

        public Builder setInGame(InboundInGame inboundInGame) {
            if (this.inGameBuilder_ == null) {
                if (inboundInGame == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundInGame;
                this.onChanged();
            } else {
                this.inGameBuilder_.setMessage(inboundInGame);
            }
            this.locationCase_ = 8;
            return this;
        }

        public Builder setInGame(InboundInGame.Builder builder) {
            if (this.inGameBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundInGame_build();
                this.onChanged();
            } else {
                this.inGameBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundInGame_build());
            }
            this.locationCase_ = 8;
            return this;
        }

        public Builder mergeInGame(InboundInGame inboundInGame) {
            if (this.inGameBuilder_ == null) {
                this.location_ = this.locationCase_ == 8 && this.location_ != InboundInGame.getDefaultInstance() ? InboundInGame.newBuilder((InboundInGame)this.location_).mergeFrom(inboundInGame).com_lunarclient_common_v1_InboundInGame_buildPartial() : inboundInGame;
                this.onChanged();
            } else if (this.locationCase_ == 8) {
                this.inGameBuilder_.mergeFrom(inboundInGame);
            } else {
                this.inGameBuilder_.setMessage(inboundInGame);
            }
            this.locationCase_ = 8;
            return this;
        }

        public Builder clearInGame() {
            if (this.inGameBuilder_ == null) {
                if (this.locationCase_ == 8) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 8) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.inGameBuilder_.clear();
            }
            return this;
        }

        public InboundInGame.Builder getInGameBuilder() {
            return this.getInGameFieldBuilder().getBuilder();
        }

        @Override
        public InboundInGameOrBuilder getInGameOrBuilder() {
            if (this.locationCase_ == 8 && this.inGameBuilder_ != null) {
                return this.inGameBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 8) {
                return (InboundInGame)this.location_;
            }
            return InboundInGame.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundInGame, InboundInGame.Builder, InboundInGameOrBuilder> getInGameFieldBuilder() {
            if (this.inGameBuilder_ == null) {
                if (this.locationCase_ != 8) {
                    this.location_ = InboundInGame.getDefaultInstance();
                }
                this.inGameBuilder_ = new SingleFieldBuilderV3((InboundInGame)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 8;
            this.onChanged();
            return this.inGameBuilder_;
        }

        @Override
        public boolean hasRewindWorld() {
            return this.locationCase_ == 9;
        }

        @Override
        public InboundRewindWorld getRewindWorld() {
            if (this.rewindWorldBuilder_ == null) {
                if (this.locationCase_ == 9) {
                    return (InboundRewindWorld)this.location_;
                }
                return InboundRewindWorld.getDefaultInstance();
            }
            if (this.locationCase_ == 9) {
                return this.rewindWorldBuilder_.getMessage();
            }
            return InboundRewindWorld.getDefaultInstance();
        }

        public Builder setRewindWorld(InboundRewindWorld inboundRewindWorld) {
            if (this.rewindWorldBuilder_ == null) {
                if (inboundRewindWorld == null) {
                    throw new NullPointerException();
                }
                this.location_ = inboundRewindWorld;
                this.onChanged();
            } else {
                this.rewindWorldBuilder_.setMessage(inboundRewindWorld);
            }
            this.locationCase_ = 9;
            return this;
        }

        public Builder setRewindWorld(InboundRewindWorld.Builder builder) {
            if (this.rewindWorldBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InboundRewindWorld_build();
                this.onChanged();
            } else {
                this.rewindWorldBuilder_.setMessage(builder.com_lunarclient_common_v1_InboundRewindWorld_build());
            }
            this.locationCase_ = 9;
            return this;
        }

        public Builder mergeRewindWorld(InboundRewindWorld inboundRewindWorld) {
            if (this.rewindWorldBuilder_ == null) {
                this.location_ = this.locationCase_ == 9 && this.location_ != InboundRewindWorld.getDefaultInstance() ? InboundRewindWorld.newBuilder((InboundRewindWorld)this.location_).mergeFrom(inboundRewindWorld).com_lunarclient_common_v1_InboundRewindWorld_buildPartial() : inboundRewindWorld;
                this.onChanged();
            } else if (this.locationCase_ == 9) {
                this.rewindWorldBuilder_.mergeFrom(inboundRewindWorld);
            } else {
                this.rewindWorldBuilder_.setMessage(inboundRewindWorld);
            }
            this.locationCase_ = 9;
            return this;
        }

        public Builder clearRewindWorld() {
            if (this.rewindWorldBuilder_ == null) {
                if (this.locationCase_ == 9) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 9) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.rewindWorldBuilder_.clear();
            }
            return this;
        }

        public InboundRewindWorld.Builder getRewindWorldBuilder() {
            return this.getRewindWorldFieldBuilder().getBuilder();
        }

        @Override
        public InboundRewindWorldOrBuilder getRewindWorldOrBuilder() {
            if (this.locationCase_ == 9 && this.rewindWorldBuilder_ != null) {
                return this.rewindWorldBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 9) {
                return (InboundRewindWorld)this.location_;
            }
            return InboundRewindWorld.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InboundRewindWorld, InboundRewindWorld.Builder, InboundRewindWorldOrBuilder> getRewindWorldFieldBuilder() {
            if (this.rewindWorldBuilder_ == null) {
                if (this.locationCase_ != 9) {
                    this.location_ = InboundRewindWorld.getDefaultInstance();
                }
                this.rewindWorldBuilder_ = new SingleFieldBuilderV3((InboundRewindWorld)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 9;
            this.onChanged();
            return this.rewindWorldBuilder_;
        }

        @Override
        public final Builder com_lunarclient_common_v1_InboundLocation$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_InboundLocation$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_InboundLocation_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_InboundLocation_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_InboundLocation_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_InboundLocation_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_InboundLocation_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_InboundLocation_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_InboundLocation$Builder_clone();
        }
    }

    public static enum LocationCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        SERVER(1),
        SINGLE_PLAYER(2),
        MINECRAFT_REALMS(3),
        IN_MENUS(4),
        IN_LAUNCHER(5),
        HOSTED_WORLD(6),
        REPLAY_WORLD(7),
        IN_GAME(8),
        REWIND_WORLD(9),
        LOCATION_NOT_SET(0);

        final private int value;

        private LocationCase(int n2) {
            this.value = n2;
        }

        @Deprecated
        public static LocationCase valueOf(int n) {
            return LocationCase.forNumber(n);
        }

        public static LocationCase forNumber(int n) {
            switch (n) {
                case 1: {
                    return SERVER;
                }
                case 2: {
                    return SINGLE_PLAYER;
                }
                case 3: {
                    return MINECRAFT_REALMS;
                }
                case 4: {
                    return IN_MENUS;
                }
                case 5: {
                    return IN_LAUNCHER;
                }
                case 6: {
                    return HOSTED_WORLD;
                }
                case 7: {
                    return REPLAY_WORLD;
                }
                case 8: {
                    return IN_GAME;
                }
                case 9: {
                    return REWIND_WORLD;
                }
                case 0: {
                    return LOCATION_NOT_SET;
                }
            }
            return null;
        }

        @Override
        public int getNumber() {
            return this.value;
        }

        static {
        }
    }
}

