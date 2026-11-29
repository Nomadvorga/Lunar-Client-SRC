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
import com.lunarclient.common.v1.HostedWorld;
import com.lunarclient.common.v1.HostedWorldOrBuilder;
import com.lunarclient.common.v1.InGame;
import com.lunarclient.common.v1.InGameOrBuilder;
import com.lunarclient.common.v1.InLauncher;
import com.lunarclient.common.v1.InLauncherOrBuilder;
import com.lunarclient.common.v1.InMenus;
import com.lunarclient.common.v1.InMenusOrBuilder;
import com.lunarclient.common.v1.LocalServer;
import com.lunarclient.common.v1.LocalServerOrBuilder;
import com.lunarclient.common.v1.LocationOrBuilder;
import com.lunarclient.common.v1.LocationProto;
import com.lunarclient.common.v1.MinecraftRealms;
import com.lunarclient.common.v1.MinecraftRealmsOrBuilder;
import com.lunarclient.common.v1.PrivateServer;
import com.lunarclient.common.v1.PrivateServerOrBuilder;
import com.lunarclient.common.v1.PublicServer;
import com.lunarclient.common.v1.PublicServerOrBuilder;
import com.lunarclient.common.v1.ReplayWorld;
import com.lunarclient.common.v1.ReplayWorldOrBuilder;
import com.lunarclient.common.v1.RewindWorld;
import com.lunarclient.common.v1.RewindWorldOrBuilder;
import com.lunarclient.common.v1.SinglePlayer;
import com.lunarclient.common.v1.SinglePlayerOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Location
extends GeneratedMessageV3
implements LocationOrBuilder {
    final static private long serialVersionUID = 0L;
    private int locationCase_ = 0;
    private Object location_;
    public final static int PUBLIC_SERVER_FIELD_NUMBER = 1;
    public final static int PRIVATE_SERVER_FIELD_NUMBER = 2;
    public final static int LOCAL_SERVER_FIELD_NUMBER = 3;
    public final static int SINGLE_PLAYER_FIELD_NUMBER = 4;
    public final static int MINECRAFT_REALMS_FIELD_NUMBER = 5;
    public final static int IN_MENUS_FIELD_NUMBER = 6;
    public final static int IN_LAUNCHER_FIELD_NUMBER = 7;
    public final static int HOSTED_WORLD_FIELD_NUMBER = 8;
    public final static int REPLAY_WORLD_FIELD_NUMBER = 9;
    public final static int IN_GAME_FIELD_NUMBER = 10;
    public final static int REWIND_WORLD_FIELD_NUMBER = 11;
    private byte memoizedIsInitialized = -1;
    final static private Location DEFAULT_INSTANCE = new Location();
    final static private Parser<Location> PARSER = new AbstractParser<Location>(){

        @Override
        public Location com_lunarclient_common_v1_Location_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Location.newBuilder();
            try {
                builder.com_lunarclient_common_v1_Location$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_Location_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_Location_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_Location_buildPartial());
            }
            return builder.com_lunarclient_common_v1_Location_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Location_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private Location(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Location() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Location();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return LocationProto.internal_static_lunarclient_common_v1_Location_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return LocationProto.internal_static_lunarclient_common_v1_Location_fieldAccessorTable.ensureFieldAccessorsInitialized(Location.class, Builder.class);
    }

    @Override
    public LocationCase getLocationCase() {
        return LocationCase.forNumber(this.locationCase_);
    }

    @Override
    public boolean hasPublicServer() {
        return this.locationCase_ == 1;
    }

    @Override
    public PublicServer getPublicServer() {
        if (this.locationCase_ == 1) {
            return (PublicServer)this.location_;
        }
        return PublicServer.getDefaultInstance();
    }

    @Override
    public PublicServerOrBuilder getPublicServerOrBuilder() {
        if (this.locationCase_ == 1) {
            return (PublicServer)this.location_;
        }
        return PublicServer.getDefaultInstance();
    }

    @Override
    public boolean hasPrivateServer() {
        return this.locationCase_ == 2;
    }

    @Override
    public PrivateServer getPrivateServer() {
        if (this.locationCase_ == 2) {
            return (PrivateServer)this.location_;
        }
        return PrivateServer.getDefaultInstance();
    }

    @Override
    public PrivateServerOrBuilder getPrivateServerOrBuilder() {
        if (this.locationCase_ == 2) {
            return (PrivateServer)this.location_;
        }
        return PrivateServer.getDefaultInstance();
    }

    @Override
    public boolean hasLocalServer() {
        return this.locationCase_ == 3;
    }

    @Override
    public LocalServer getLocalServer() {
        if (this.locationCase_ == 3) {
            return (LocalServer)this.location_;
        }
        return LocalServer.getDefaultInstance();
    }

    @Override
    public LocalServerOrBuilder getLocalServerOrBuilder() {
        if (this.locationCase_ == 3) {
            return (LocalServer)this.location_;
        }
        return LocalServer.getDefaultInstance();
    }

    @Override
    public boolean hasSinglePlayer() {
        return this.locationCase_ == 4;
    }

    @Override
    public SinglePlayer getSinglePlayer() {
        if (this.locationCase_ == 4) {
            return (SinglePlayer)this.location_;
        }
        return SinglePlayer.getDefaultInstance();
    }

    @Override
    public SinglePlayerOrBuilder getSinglePlayerOrBuilder() {
        if (this.locationCase_ == 4) {
            return (SinglePlayer)this.location_;
        }
        return SinglePlayer.getDefaultInstance();
    }

    @Override
    public boolean hasMinecraftRealms() {
        return this.locationCase_ == 5;
    }

    @Override
    public MinecraftRealms getMinecraftRealms() {
        if (this.locationCase_ == 5) {
            return (MinecraftRealms)this.location_;
        }
        return MinecraftRealms.getDefaultInstance();
    }

    @Override
    public MinecraftRealmsOrBuilder getMinecraftRealmsOrBuilder() {
        if (this.locationCase_ == 5) {
            return (MinecraftRealms)this.location_;
        }
        return MinecraftRealms.getDefaultInstance();
    }

    @Override
    public boolean hasInMenus() {
        return this.locationCase_ == 6;
    }

    @Override
    public InMenus getInMenus() {
        if (this.locationCase_ == 6) {
            return (InMenus)this.location_;
        }
        return InMenus.getDefaultInstance();
    }

    @Override
    public InMenusOrBuilder getInMenusOrBuilder() {
        if (this.locationCase_ == 6) {
            return (InMenus)this.location_;
        }
        return InMenus.getDefaultInstance();
    }

    @Override
    public boolean hasInLauncher() {
        return this.locationCase_ == 7;
    }

    @Override
    public InLauncher getInLauncher() {
        if (this.locationCase_ == 7) {
            return (InLauncher)this.location_;
        }
        return InLauncher.getDefaultInstance();
    }

    @Override
    public InLauncherOrBuilder getInLauncherOrBuilder() {
        if (this.locationCase_ == 7) {
            return (InLauncher)this.location_;
        }
        return InLauncher.getDefaultInstance();
    }

    @Override
    public boolean hasHostedWorld() {
        return this.locationCase_ == 8;
    }

    @Override
    public HostedWorld getHostedWorld() {
        if (this.locationCase_ == 8) {
            return (HostedWorld)this.location_;
        }
        return HostedWorld.getDefaultInstance();
    }

    @Override
    public HostedWorldOrBuilder getHostedWorldOrBuilder() {
        if (this.locationCase_ == 8) {
            return (HostedWorld)this.location_;
        }
        return HostedWorld.getDefaultInstance();
    }

    @Override
    public boolean hasReplayWorld() {
        return this.locationCase_ == 9;
    }

    @Override
    public ReplayWorld getReplayWorld() {
        if (this.locationCase_ == 9) {
            return (ReplayWorld)this.location_;
        }
        return ReplayWorld.getDefaultInstance();
    }

    @Override
    public ReplayWorldOrBuilder getReplayWorldOrBuilder() {
        if (this.locationCase_ == 9) {
            return (ReplayWorld)this.location_;
        }
        return ReplayWorld.getDefaultInstance();
    }

    @Override
    public boolean hasInGame() {
        return this.locationCase_ == 10;
    }

    @Override
    public InGame getInGame() {
        if (this.locationCase_ == 10) {
            return (InGame)this.location_;
        }
        return InGame.getDefaultInstance();
    }

    @Override
    public InGameOrBuilder getInGameOrBuilder() {
        if (this.locationCase_ == 10) {
            return (InGame)this.location_;
        }
        return InGame.getDefaultInstance();
    }

    @Override
    public boolean hasRewindWorld() {
        return this.locationCase_ == 11;
    }

    @Override
    public RewindWorld getRewindWorld() {
        if (this.locationCase_ == 11) {
            return (RewindWorld)this.location_;
        }
        return RewindWorld.getDefaultInstance();
    }

    @Override
    public RewindWorldOrBuilder getRewindWorldOrBuilder() {
        if (this.locationCase_ == 11) {
            return (RewindWorld)this.location_;
        }
        return RewindWorld.getDefaultInstance();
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
            codedOutputStream.writeMessage(1, (PublicServer)this.location_);
        }
        if (this.locationCase_ == 2) {
            codedOutputStream.writeMessage(2, (PrivateServer)this.location_);
        }
        if (this.locationCase_ == 3) {
            codedOutputStream.writeMessage(3, (LocalServer)this.location_);
        }
        if (this.locationCase_ == 4) {
            codedOutputStream.writeMessage(4, (SinglePlayer)this.location_);
        }
        if (this.locationCase_ == 5) {
            codedOutputStream.writeMessage(5, (MinecraftRealms)this.location_);
        }
        if (this.locationCase_ == 6) {
            codedOutputStream.writeMessage(6, (InMenus)this.location_);
        }
        if (this.locationCase_ == 7) {
            codedOutputStream.writeMessage(7, (InLauncher)this.location_);
        }
        if (this.locationCase_ == 8) {
            codedOutputStream.writeMessage(8, (HostedWorld)this.location_);
        }
        if (this.locationCase_ == 9) {
            codedOutputStream.writeMessage(9, (ReplayWorld)this.location_);
        }
        if (this.locationCase_ == 10) {
            codedOutputStream.writeMessage(10, (InGame)this.location_);
        }
        if (this.locationCase_ == 11) {
            codedOutputStream.writeMessage(11, (RewindWorld)this.location_);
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
            n += CodedOutputStream.computeMessageSize(1, (PublicServer)this.location_);
        }
        if (this.locationCase_ == 2) {
            n += CodedOutputStream.computeMessageSize(2, (PrivateServer)this.location_);
        }
        if (this.locationCase_ == 3) {
            n += CodedOutputStream.computeMessageSize(3, (LocalServer)this.location_);
        }
        if (this.locationCase_ == 4) {
            n += CodedOutputStream.computeMessageSize(4, (SinglePlayer)this.location_);
        }
        if (this.locationCase_ == 5) {
            n += CodedOutputStream.computeMessageSize(5, (MinecraftRealms)this.location_);
        }
        if (this.locationCase_ == 6) {
            n += CodedOutputStream.computeMessageSize(6, (InMenus)this.location_);
        }
        if (this.locationCase_ == 7) {
            n += CodedOutputStream.computeMessageSize(7, (InLauncher)this.location_);
        }
        if (this.locationCase_ == 8) {
            n += CodedOutputStream.computeMessageSize(8, (HostedWorld)this.location_);
        }
        if (this.locationCase_ == 9) {
            n += CodedOutputStream.computeMessageSize(9, (ReplayWorld)this.location_);
        }
        if (this.locationCase_ == 10) {
            n += CodedOutputStream.computeMessageSize(10, (InGame)this.location_);
        }
        if (this.locationCase_ == 11) {
            n += CodedOutputStream.computeMessageSize(11, (RewindWorld)this.location_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Location)) {
            return super.equals(object);
        }
        Location location = (Location)object;
        if (!this.getLocationCase().equals(location.getLocationCase())) {
            return false;
        }
        switch (this.locationCase_) {
            case 1: {
                if (this.getPublicServer().equals(location.getPublicServer())) break;
                return false;
            }
            case 2: {
                if (this.getPrivateServer().equals(location.getPrivateServer())) break;
                return false;
            }
            case 3: {
                if (this.getLocalServer().equals(location.getLocalServer())) break;
                return false;
            }
            case 4: {
                if (this.getSinglePlayer().equals(location.getSinglePlayer())) break;
                return false;
            }
            case 5: {
                if (this.getMinecraftRealms().equals(location.getMinecraftRealms())) break;
                return false;
            }
            case 6: {
                if (this.getInMenus().equals(location.getInMenus())) break;
                return false;
            }
            case 7: {
                if (this.getInLauncher().equals(location.getInLauncher())) break;
                return false;
            }
            case 8: {
                if (this.getHostedWorld().equals(location.getHostedWorld())) break;
                return false;
            }
            case 9: {
                if (this.getReplayWorld().equals(location.getReplayWorld())) break;
                return false;
            }
            case 10: {
                if (this.getInGame().equals(location.getInGame())) break;
                return false;
            }
            case 11: {
                if (this.getRewindWorld().equals(location.getRewindWorld())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(location.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Location.getDescriptor().hashCode();
        switch (this.locationCase_) {
            case 1: {
                n = 37 * n + 1;
                n = 53 * n + this.getPublicServer().hashCode();
                break;
            }
            case 2: {
                n = 37 * n + 2;
                n = 53 * n + this.getPrivateServer().hashCode();
                break;
            }
            case 3: {
                n = 37 * n + 3;
                n = 53 * n + this.getLocalServer().hashCode();
                break;
            }
            case 4: {
                n = 37 * n + 4;
                n = 53 * n + this.getSinglePlayer().hashCode();
                break;
            }
            case 5: {
                n = 37 * n + 5;
                n = 53 * n + this.getMinecraftRealms().hashCode();
                break;
            }
            case 6: {
                n = 37 * n + 6;
                n = 53 * n + this.getInMenus().hashCode();
                break;
            }
            case 7: {
                n = 37 * n + 7;
                n = 53 * n + this.getInLauncher().hashCode();
                break;
            }
            case 8: {
                n = 37 * n + 8;
                n = 53 * n + this.getHostedWorld().hashCode();
                break;
            }
            case 9: {
                n = 37 * n + 9;
                n = 53 * n + this.getReplayWorld().hashCode();
                break;
            }
            case 10: {
                n = 37 * n + 10;
                n = 53 * n + this.getInGame().hashCode();
                break;
            }
            case 11: {
                n = 37 * n + 11;
                n = 53 * n + this.getRewindWorld().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Location parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Location parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Location parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Location parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Location parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Location parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Location parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Location parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Location parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Location parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Location parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Location parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_Location$Builder_newBuilderForType() {
        return Location.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_Location$Builder_toBuilder();
    }

    public static Builder newBuilder(Location location) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_Location$Builder_toBuilder().mergeFrom(location);
    }

    @Override
    public Builder com_lunarclient_common_v1_Location$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_Location$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static Location getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Location> parser() {
        return PARSER;
    }

    public Parser<Location> getParserForType() {
        return PARSER;
    }

    @Override
    public Location com_lunarclient_common_v1_Location_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_Location$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_Location$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_Location$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_Location$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_Location$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_Location_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_Location_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LocationOrBuilder {
        private int locationCase_ = 0;
        private Object location_;
        private int bitField0_;
        private SingleFieldBuilderV3<PublicServer, PublicServer.Builder, PublicServerOrBuilder> publicServerBuilder_;
        private SingleFieldBuilderV3<PrivateServer, PrivateServer.Builder, PrivateServerOrBuilder> privateServerBuilder_;
        private SingleFieldBuilderV3<LocalServer, LocalServer.Builder, LocalServerOrBuilder> localServerBuilder_;
        private SingleFieldBuilderV3<SinglePlayer, SinglePlayer.Builder, SinglePlayerOrBuilder> singlePlayerBuilder_;
        private SingleFieldBuilderV3<MinecraftRealms, MinecraftRealms.Builder, MinecraftRealmsOrBuilder> minecraftRealmsBuilder_;
        private SingleFieldBuilderV3<InMenus, InMenus.Builder, InMenusOrBuilder> inMenusBuilder_;
        private SingleFieldBuilderV3<InLauncher, InLauncher.Builder, InLauncherOrBuilder> inLauncherBuilder_;
        private SingleFieldBuilderV3<HostedWorld, HostedWorld.Builder, HostedWorldOrBuilder> hostedWorldBuilder_;
        private SingleFieldBuilderV3<ReplayWorld, ReplayWorld.Builder, ReplayWorldOrBuilder> replayWorldBuilder_;
        private SingleFieldBuilderV3<InGame, InGame.Builder, InGameOrBuilder> inGameBuilder_;
        private SingleFieldBuilderV3<RewindWorld, RewindWorld.Builder, RewindWorldOrBuilder> rewindWorldBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return LocationProto.internal_static_lunarclient_common_v1_Location_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LocationProto.internal_static_lunarclient_common_v1_Location_fieldAccessorTable.ensureFieldAccessorsInitialized(Location.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.publicServerBuilder_ != null) {
                this.publicServerBuilder_.clear();
            }
            if (this.privateServerBuilder_ != null) {
                this.privateServerBuilder_.clear();
            }
            if (this.localServerBuilder_ != null) {
                this.localServerBuilder_.clear();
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
            return LocationProto.internal_static_lunarclient_common_v1_Location_descriptor;
        }

        @Override
        public Location com_lunarclient_common_v1_Location_getDefaultInstanceForType() {
            return Location.getDefaultInstance();
        }

        @Override
        public Location com_lunarclient_common_v1_Location_build() {
            Location location = this.com_lunarclient_common_v1_Location_buildPartial();
            if (!location.isInitialized()) {
                throw Builder.newUninitializedMessageException(location);
            }
            return location;
        }

        @Override
        public Location com_lunarclient_common_v1_Location_buildPartial() {
            Location location = new Location(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(location);
            }
            this.buildPartialOneofs(location);
            this.onBuilt();
            return location;
        }

        private void buildPartial0(Location location) {
            int n = this.bitField0_;
        }

        private void buildPartialOneofs(Location location) {
            location.locationCase_ = this.locationCase_;
            location.location_ = this.location_;
            if (this.locationCase_ == 1 && this.publicServerBuilder_ != null) {
                location.location_ = this.publicServerBuilder_.build();
            }
            if (this.locationCase_ == 2 && this.privateServerBuilder_ != null) {
                location.location_ = this.privateServerBuilder_.build();
            }
            if (this.locationCase_ == 3 && this.localServerBuilder_ != null) {
                location.location_ = this.localServerBuilder_.build();
            }
            if (this.locationCase_ == 4 && this.singlePlayerBuilder_ != null) {
                location.location_ = this.singlePlayerBuilder_.build();
            }
            if (this.locationCase_ == 5 && this.minecraftRealmsBuilder_ != null) {
                location.location_ = this.minecraftRealmsBuilder_.build();
            }
            if (this.locationCase_ == 6 && this.inMenusBuilder_ != null) {
                location.location_ = this.inMenusBuilder_.build();
            }
            if (this.locationCase_ == 7 && this.inLauncherBuilder_ != null) {
                location.location_ = this.inLauncherBuilder_.build();
            }
            if (this.locationCase_ == 8 && this.hostedWorldBuilder_ != null) {
                location.location_ = this.hostedWorldBuilder_.build();
            }
            if (this.locationCase_ == 9 && this.replayWorldBuilder_ != null) {
                location.location_ = this.replayWorldBuilder_.build();
            }
            if (this.locationCase_ == 10 && this.inGameBuilder_ != null) {
                location.location_ = this.inGameBuilder_.build();
            }
            if (this.locationCase_ == 11 && this.rewindWorldBuilder_ != null) {
                location.location_ = this.rewindWorldBuilder_.build();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_mergeFrom(Message message) {
            if (message instanceof Location) {
                return this.mergeFrom((Location)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Location location) {
            if (location == Location.getDefaultInstance()) {
                return this;
            }
            switch (location.getLocationCase()) {
                case PUBLIC_SERVER: {
                    this.mergePublicServer(location.getPublicServer());
                    break;
                }
                case PRIVATE_SERVER: {
                    this.mergePrivateServer(location.getPrivateServer());
                    break;
                }
                case LOCAL_SERVER: {
                    this.mergeLocalServer(location.getLocalServer());
                    break;
                }
                case SINGLE_PLAYER: {
                    this.mergeSinglePlayer(location.getSinglePlayer());
                    break;
                }
                case MINECRAFT_REALMS: {
                    this.mergeMinecraftRealms(location.getMinecraftRealms());
                    break;
                }
                case IN_MENUS: {
                    this.mergeInMenus(location.getInMenus());
                    break;
                }
                case IN_LAUNCHER: {
                    this.mergeInLauncher(location.getInLauncher());
                    break;
                }
                case HOSTED_WORLD: {
                    this.mergeHostedWorld(location.getHostedWorld());
                    break;
                }
                case REPLAY_WORLD: {
                    this.mergeReplayWorld(location.getReplayWorld());
                    break;
                }
                case IN_GAME: {
                    this.mergeInGame(location.getInGame());
                    break;
                }
                case REWIND_WORLD: {
                    this.mergeRewindWorld(location.getRewindWorld());
                    break;
                }
            }
            this.com_lunarclient_common_v1_Location$Builder_mergeUnknownFields(location.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_Location$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block19: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block19;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPublicServerFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 1;
                            continue block19;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getPrivateServerFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 2;
                            continue block19;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getLocalServerFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 3;
                            continue block19;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getSinglePlayerFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 4;
                            continue block19;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getMinecraftRealmsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 5;
                            continue block19;
                        }
                        case 50: {
                            codedInputStream.readMessage(this.getInMenusFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 6;
                            continue block19;
                        }
                        case 58: {
                            codedInputStream.readMessage(this.getInLauncherFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 7;
                            continue block19;
                        }
                        case 66: {
                            codedInputStream.readMessage(this.getHostedWorldFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 8;
                            continue block19;
                        }
                        case 74: {
                            codedInputStream.readMessage(this.getReplayWorldFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 9;
                            continue block19;
                        }
                        case 82: {
                            codedInputStream.readMessage(this.getInGameFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 10;
                            continue block19;
                        }
                        case 90: {
                            codedInputStream.readMessage(this.getRewindWorldFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.locationCase_ = 11;
                            continue block19;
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
        public boolean hasPublicServer() {
            return this.locationCase_ == 1;
        }

        @Override
        public PublicServer getPublicServer() {
            if (this.publicServerBuilder_ == null) {
                if (this.locationCase_ == 1) {
                    return (PublicServer)this.location_;
                }
                return PublicServer.getDefaultInstance();
            }
            if (this.locationCase_ == 1) {
                return this.publicServerBuilder_.getMessage();
            }
            return PublicServer.getDefaultInstance();
        }

        public Builder setPublicServer(PublicServer publicServer) {
            if (this.publicServerBuilder_ == null) {
                if (publicServer == null) {
                    throw new NullPointerException();
                }
                this.location_ = publicServer;
                this.onChanged();
            } else {
                this.publicServerBuilder_.setMessage(publicServer);
            }
            this.locationCase_ = 1;
            return this;
        }

        public Builder setPublicServer(PublicServer.Builder builder) {
            if (this.publicServerBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_PublicServer_build();
                this.onChanged();
            } else {
                this.publicServerBuilder_.setMessage(builder.com_lunarclient_common_v1_PublicServer_build());
            }
            this.locationCase_ = 1;
            return this;
        }

        public Builder mergePublicServer(PublicServer publicServer) {
            if (this.publicServerBuilder_ == null) {
                this.location_ = this.locationCase_ == 1 && this.location_ != PublicServer.getDefaultInstance() ? PublicServer.newBuilder((PublicServer)this.location_).mergeFrom(publicServer).com_lunarclient_common_v1_PublicServer_buildPartial() : publicServer;
                this.onChanged();
            } else if (this.locationCase_ == 1) {
                this.publicServerBuilder_.mergeFrom(publicServer);
            } else {
                this.publicServerBuilder_.setMessage(publicServer);
            }
            this.locationCase_ = 1;
            return this;
        }

        public Builder clearPublicServer() {
            if (this.publicServerBuilder_ == null) {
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
                this.publicServerBuilder_.clear();
            }
            return this;
        }

        public PublicServer.Builder getPublicServerBuilder() {
            return this.getPublicServerFieldBuilder().getBuilder();
        }

        @Override
        public PublicServerOrBuilder getPublicServerOrBuilder() {
            if (this.locationCase_ == 1 && this.publicServerBuilder_ != null) {
                return this.publicServerBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 1) {
                return (PublicServer)this.location_;
            }
            return PublicServer.getDefaultInstance();
        }

        private SingleFieldBuilderV3<PublicServer, PublicServer.Builder, PublicServerOrBuilder> getPublicServerFieldBuilder() {
            if (this.publicServerBuilder_ == null) {
                if (this.locationCase_ != 1) {
                    this.location_ = PublicServer.getDefaultInstance();
                }
                this.publicServerBuilder_ = new SingleFieldBuilderV3((PublicServer)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 1;
            this.onChanged();
            return this.publicServerBuilder_;
        }

        @Override
        public boolean hasPrivateServer() {
            return this.locationCase_ == 2;
        }

        @Override
        public PrivateServer getPrivateServer() {
            if (this.privateServerBuilder_ == null) {
                if (this.locationCase_ == 2) {
                    return (PrivateServer)this.location_;
                }
                return PrivateServer.getDefaultInstance();
            }
            if (this.locationCase_ == 2) {
                return this.privateServerBuilder_.getMessage();
            }
            return PrivateServer.getDefaultInstance();
        }

        public Builder setPrivateServer(PrivateServer privateServer) {
            if (this.privateServerBuilder_ == null) {
                if (privateServer == null) {
                    throw new NullPointerException();
                }
                this.location_ = privateServer;
                this.onChanged();
            } else {
                this.privateServerBuilder_.setMessage(privateServer);
            }
            this.locationCase_ = 2;
            return this;
        }

        public Builder setPrivateServer(PrivateServer.Builder builder) {
            if (this.privateServerBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_PrivateServer_build();
                this.onChanged();
            } else {
                this.privateServerBuilder_.setMessage(builder.com_lunarclient_common_v1_PrivateServer_build());
            }
            this.locationCase_ = 2;
            return this;
        }

        public Builder mergePrivateServer(PrivateServer privateServer) {
            if (this.privateServerBuilder_ == null) {
                this.location_ = this.locationCase_ == 2 && this.location_ != PrivateServer.getDefaultInstance() ? PrivateServer.newBuilder((PrivateServer)this.location_).mergeFrom(privateServer).com_lunarclient_common_v1_PrivateServer_buildPartial() : privateServer;
                this.onChanged();
            } else if (this.locationCase_ == 2) {
                this.privateServerBuilder_.mergeFrom(privateServer);
            } else {
                this.privateServerBuilder_.setMessage(privateServer);
            }
            this.locationCase_ = 2;
            return this;
        }

        public Builder clearPrivateServer() {
            if (this.privateServerBuilder_ == null) {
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
                this.privateServerBuilder_.clear();
            }
            return this;
        }

        public PrivateServer.Builder getPrivateServerBuilder() {
            return this.getPrivateServerFieldBuilder().getBuilder();
        }

        @Override
        public PrivateServerOrBuilder getPrivateServerOrBuilder() {
            if (this.locationCase_ == 2 && this.privateServerBuilder_ != null) {
                return this.privateServerBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 2) {
                return (PrivateServer)this.location_;
            }
            return PrivateServer.getDefaultInstance();
        }

        private SingleFieldBuilderV3<PrivateServer, PrivateServer.Builder, PrivateServerOrBuilder> getPrivateServerFieldBuilder() {
            if (this.privateServerBuilder_ == null) {
                if (this.locationCase_ != 2) {
                    this.location_ = PrivateServer.getDefaultInstance();
                }
                this.privateServerBuilder_ = new SingleFieldBuilderV3((PrivateServer)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 2;
            this.onChanged();
            return this.privateServerBuilder_;
        }

        @Override
        public boolean hasLocalServer() {
            return this.locationCase_ == 3;
        }

        @Override
        public LocalServer getLocalServer() {
            if (this.localServerBuilder_ == null) {
                if (this.locationCase_ == 3) {
                    return (LocalServer)this.location_;
                }
                return LocalServer.getDefaultInstance();
            }
            if (this.locationCase_ == 3) {
                return this.localServerBuilder_.getMessage();
            }
            return LocalServer.getDefaultInstance();
        }

        public Builder setLocalServer(LocalServer localServer) {
            if (this.localServerBuilder_ == null) {
                if (localServer == null) {
                    throw new NullPointerException();
                }
                this.location_ = localServer;
                this.onChanged();
            } else {
                this.localServerBuilder_.setMessage(localServer);
            }
            this.locationCase_ = 3;
            return this;
        }

        public Builder setLocalServer(LocalServer.Builder builder) {
            if (this.localServerBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_LocalServer_build();
                this.onChanged();
            } else {
                this.localServerBuilder_.setMessage(builder.com_lunarclient_common_v1_LocalServer_build());
            }
            this.locationCase_ = 3;
            return this;
        }

        public Builder mergeLocalServer(LocalServer localServer) {
            if (this.localServerBuilder_ == null) {
                this.location_ = this.locationCase_ == 3 && this.location_ != LocalServer.getDefaultInstance() ? LocalServer.newBuilder((LocalServer)this.location_).mergeFrom(localServer).com_lunarclient_common_v1_LocalServer_buildPartial() : localServer;
                this.onChanged();
            } else if (this.locationCase_ == 3) {
                this.localServerBuilder_.mergeFrom(localServer);
            } else {
                this.localServerBuilder_.setMessage(localServer);
            }
            this.locationCase_ = 3;
            return this;
        }

        public Builder clearLocalServer() {
            if (this.localServerBuilder_ == null) {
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
                this.localServerBuilder_.clear();
            }
            return this;
        }

        public LocalServer.Builder getLocalServerBuilder() {
            return this.getLocalServerFieldBuilder().getBuilder();
        }

        @Override
        public LocalServerOrBuilder getLocalServerOrBuilder() {
            if (this.locationCase_ == 3 && this.localServerBuilder_ != null) {
                return this.localServerBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 3) {
                return (LocalServer)this.location_;
            }
            return LocalServer.getDefaultInstance();
        }

        private SingleFieldBuilderV3<LocalServer, LocalServer.Builder, LocalServerOrBuilder> getLocalServerFieldBuilder() {
            if (this.localServerBuilder_ == null) {
                if (this.locationCase_ != 3) {
                    this.location_ = LocalServer.getDefaultInstance();
                }
                this.localServerBuilder_ = new SingleFieldBuilderV3((LocalServer)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 3;
            this.onChanged();
            return this.localServerBuilder_;
        }

        @Override
        public boolean hasSinglePlayer() {
            return this.locationCase_ == 4;
        }

        @Override
        public SinglePlayer getSinglePlayer() {
            if (this.singlePlayerBuilder_ == null) {
                if (this.locationCase_ == 4) {
                    return (SinglePlayer)this.location_;
                }
                return SinglePlayer.getDefaultInstance();
            }
            if (this.locationCase_ == 4) {
                return this.singlePlayerBuilder_.getMessage();
            }
            return SinglePlayer.getDefaultInstance();
        }

        public Builder setSinglePlayer(SinglePlayer singlePlayer) {
            if (this.singlePlayerBuilder_ == null) {
                if (singlePlayer == null) {
                    throw new NullPointerException();
                }
                this.location_ = singlePlayer;
                this.onChanged();
            } else {
                this.singlePlayerBuilder_.setMessage(singlePlayer);
            }
            this.locationCase_ = 4;
            return this;
        }

        public Builder setSinglePlayer(SinglePlayer.Builder builder) {
            if (this.singlePlayerBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_SinglePlayer_build();
                this.onChanged();
            } else {
                this.singlePlayerBuilder_.setMessage(builder.com_lunarclient_common_v1_SinglePlayer_build());
            }
            this.locationCase_ = 4;
            return this;
        }

        public Builder mergeSinglePlayer(SinglePlayer singlePlayer) {
            if (this.singlePlayerBuilder_ == null) {
                this.location_ = this.locationCase_ == 4 && this.location_ != SinglePlayer.getDefaultInstance() ? SinglePlayer.newBuilder((SinglePlayer)this.location_).mergeFrom(singlePlayer).com_lunarclient_common_v1_SinglePlayer_buildPartial() : singlePlayer;
                this.onChanged();
            } else if (this.locationCase_ == 4) {
                this.singlePlayerBuilder_.mergeFrom(singlePlayer);
            } else {
                this.singlePlayerBuilder_.setMessage(singlePlayer);
            }
            this.locationCase_ = 4;
            return this;
        }

        public Builder clearSinglePlayer() {
            if (this.singlePlayerBuilder_ == null) {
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
                this.singlePlayerBuilder_.clear();
            }
            return this;
        }

        public SinglePlayer.Builder getSinglePlayerBuilder() {
            return this.getSinglePlayerFieldBuilder().getBuilder();
        }

        @Override
        public SinglePlayerOrBuilder getSinglePlayerOrBuilder() {
            if (this.locationCase_ == 4 && this.singlePlayerBuilder_ != null) {
                return this.singlePlayerBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 4) {
                return (SinglePlayer)this.location_;
            }
            return SinglePlayer.getDefaultInstance();
        }

        private SingleFieldBuilderV3<SinglePlayer, SinglePlayer.Builder, SinglePlayerOrBuilder> getSinglePlayerFieldBuilder() {
            if (this.singlePlayerBuilder_ == null) {
                if (this.locationCase_ != 4) {
                    this.location_ = SinglePlayer.getDefaultInstance();
                }
                this.singlePlayerBuilder_ = new SingleFieldBuilderV3((SinglePlayer)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 4;
            this.onChanged();
            return this.singlePlayerBuilder_;
        }

        @Override
        public boolean hasMinecraftRealms() {
            return this.locationCase_ == 5;
        }

        @Override
        public MinecraftRealms getMinecraftRealms() {
            if (this.minecraftRealmsBuilder_ == null) {
                if (this.locationCase_ == 5) {
                    return (MinecraftRealms)this.location_;
                }
                return MinecraftRealms.getDefaultInstance();
            }
            if (this.locationCase_ == 5) {
                return this.minecraftRealmsBuilder_.getMessage();
            }
            return MinecraftRealms.getDefaultInstance();
        }

        public Builder setMinecraftRealms(MinecraftRealms minecraftRealms) {
            if (this.minecraftRealmsBuilder_ == null) {
                if (minecraftRealms == null) {
                    throw new NullPointerException();
                }
                this.location_ = minecraftRealms;
                this.onChanged();
            } else {
                this.minecraftRealmsBuilder_.setMessage(minecraftRealms);
            }
            this.locationCase_ = 5;
            return this;
        }

        public Builder setMinecraftRealms(MinecraftRealms.Builder builder) {
            if (this.minecraftRealmsBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_MinecraftRealms_build();
                this.onChanged();
            } else {
                this.minecraftRealmsBuilder_.setMessage(builder.com_lunarclient_common_v1_MinecraftRealms_build());
            }
            this.locationCase_ = 5;
            return this;
        }

        public Builder mergeMinecraftRealms(MinecraftRealms minecraftRealms) {
            if (this.minecraftRealmsBuilder_ == null) {
                this.location_ = this.locationCase_ == 5 && this.location_ != MinecraftRealms.getDefaultInstance() ? MinecraftRealms.newBuilder((MinecraftRealms)this.location_).mergeFrom(minecraftRealms).com_lunarclient_common_v1_MinecraftRealms_buildPartial() : minecraftRealms;
                this.onChanged();
            } else if (this.locationCase_ == 5) {
                this.minecraftRealmsBuilder_.mergeFrom(minecraftRealms);
            } else {
                this.minecraftRealmsBuilder_.setMessage(minecraftRealms);
            }
            this.locationCase_ = 5;
            return this;
        }

        public Builder clearMinecraftRealms() {
            if (this.minecraftRealmsBuilder_ == null) {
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
                this.minecraftRealmsBuilder_.clear();
            }
            return this;
        }

        public MinecraftRealms.Builder getMinecraftRealmsBuilder() {
            return this.getMinecraftRealmsFieldBuilder().getBuilder();
        }

        @Override
        public MinecraftRealmsOrBuilder getMinecraftRealmsOrBuilder() {
            if (this.locationCase_ == 5 && this.minecraftRealmsBuilder_ != null) {
                return this.minecraftRealmsBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 5) {
                return (MinecraftRealms)this.location_;
            }
            return MinecraftRealms.getDefaultInstance();
        }

        private SingleFieldBuilderV3<MinecraftRealms, MinecraftRealms.Builder, MinecraftRealmsOrBuilder> getMinecraftRealmsFieldBuilder() {
            if (this.minecraftRealmsBuilder_ == null) {
                if (this.locationCase_ != 5) {
                    this.location_ = MinecraftRealms.getDefaultInstance();
                }
                this.minecraftRealmsBuilder_ = new SingleFieldBuilderV3((MinecraftRealms)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 5;
            this.onChanged();
            return this.minecraftRealmsBuilder_;
        }

        @Override
        public boolean hasInMenus() {
            return this.locationCase_ == 6;
        }

        @Override
        public InMenus getInMenus() {
            if (this.inMenusBuilder_ == null) {
                if (this.locationCase_ == 6) {
                    return (InMenus)this.location_;
                }
                return InMenus.getDefaultInstance();
            }
            if (this.locationCase_ == 6) {
                return this.inMenusBuilder_.getMessage();
            }
            return InMenus.getDefaultInstance();
        }

        public Builder setInMenus(InMenus inMenus) {
            if (this.inMenusBuilder_ == null) {
                if (inMenus == null) {
                    throw new NullPointerException();
                }
                this.location_ = inMenus;
                this.onChanged();
            } else {
                this.inMenusBuilder_.setMessage(inMenus);
            }
            this.locationCase_ = 6;
            return this;
        }

        public Builder setInMenus(InMenus.Builder builder) {
            if (this.inMenusBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InMenus_build();
                this.onChanged();
            } else {
                this.inMenusBuilder_.setMessage(builder.com_lunarclient_common_v1_InMenus_build());
            }
            this.locationCase_ = 6;
            return this;
        }

        public Builder mergeInMenus(InMenus inMenus) {
            if (this.inMenusBuilder_ == null) {
                this.location_ = this.locationCase_ == 6 && this.location_ != InMenus.getDefaultInstance() ? InMenus.newBuilder((InMenus)this.location_).mergeFrom(inMenus).com_lunarclient_common_v1_InMenus_buildPartial() : inMenus;
                this.onChanged();
            } else if (this.locationCase_ == 6) {
                this.inMenusBuilder_.mergeFrom(inMenus);
            } else {
                this.inMenusBuilder_.setMessage(inMenus);
            }
            this.locationCase_ = 6;
            return this;
        }

        public Builder clearInMenus() {
            if (this.inMenusBuilder_ == null) {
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
                this.inMenusBuilder_.clear();
            }
            return this;
        }

        public InMenus.Builder getInMenusBuilder() {
            return this.getInMenusFieldBuilder().getBuilder();
        }

        @Override
        public InMenusOrBuilder getInMenusOrBuilder() {
            if (this.locationCase_ == 6 && this.inMenusBuilder_ != null) {
                return this.inMenusBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 6) {
                return (InMenus)this.location_;
            }
            return InMenus.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InMenus, InMenus.Builder, InMenusOrBuilder> getInMenusFieldBuilder() {
            if (this.inMenusBuilder_ == null) {
                if (this.locationCase_ != 6) {
                    this.location_ = InMenus.getDefaultInstance();
                }
                this.inMenusBuilder_ = new SingleFieldBuilderV3((InMenus)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 6;
            this.onChanged();
            return this.inMenusBuilder_;
        }

        @Override
        public boolean hasInLauncher() {
            return this.locationCase_ == 7;
        }

        @Override
        public InLauncher getInLauncher() {
            if (this.inLauncherBuilder_ == null) {
                if (this.locationCase_ == 7) {
                    return (InLauncher)this.location_;
                }
                return InLauncher.getDefaultInstance();
            }
            if (this.locationCase_ == 7) {
                return this.inLauncherBuilder_.getMessage();
            }
            return InLauncher.getDefaultInstance();
        }

        public Builder setInLauncher(InLauncher inLauncher) {
            if (this.inLauncherBuilder_ == null) {
                if (inLauncher == null) {
                    throw new NullPointerException();
                }
                this.location_ = inLauncher;
                this.onChanged();
            } else {
                this.inLauncherBuilder_.setMessage(inLauncher);
            }
            this.locationCase_ = 7;
            return this;
        }

        public Builder setInLauncher(InLauncher.Builder builder) {
            if (this.inLauncherBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InLauncher_build();
                this.onChanged();
            } else {
                this.inLauncherBuilder_.setMessage(builder.com_lunarclient_common_v1_InLauncher_build());
            }
            this.locationCase_ = 7;
            return this;
        }

        public Builder mergeInLauncher(InLauncher inLauncher) {
            if (this.inLauncherBuilder_ == null) {
                this.location_ = this.locationCase_ == 7 && this.location_ != InLauncher.getDefaultInstance() ? InLauncher.newBuilder((InLauncher)this.location_).mergeFrom(inLauncher).com_lunarclient_common_v1_InLauncher_buildPartial() : inLauncher;
                this.onChanged();
            } else if (this.locationCase_ == 7) {
                this.inLauncherBuilder_.mergeFrom(inLauncher);
            } else {
                this.inLauncherBuilder_.setMessage(inLauncher);
            }
            this.locationCase_ = 7;
            return this;
        }

        public Builder clearInLauncher() {
            if (this.inLauncherBuilder_ == null) {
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
                this.inLauncherBuilder_.clear();
            }
            return this;
        }

        public InLauncher.Builder getInLauncherBuilder() {
            return this.getInLauncherFieldBuilder().getBuilder();
        }

        @Override
        public InLauncherOrBuilder getInLauncherOrBuilder() {
            if (this.locationCase_ == 7 && this.inLauncherBuilder_ != null) {
                return this.inLauncherBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 7) {
                return (InLauncher)this.location_;
            }
            return InLauncher.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InLauncher, InLauncher.Builder, InLauncherOrBuilder> getInLauncherFieldBuilder() {
            if (this.inLauncherBuilder_ == null) {
                if (this.locationCase_ != 7) {
                    this.location_ = InLauncher.getDefaultInstance();
                }
                this.inLauncherBuilder_ = new SingleFieldBuilderV3((InLauncher)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 7;
            this.onChanged();
            return this.inLauncherBuilder_;
        }

        @Override
        public boolean hasHostedWorld() {
            return this.locationCase_ == 8;
        }

        @Override
        public HostedWorld getHostedWorld() {
            if (this.hostedWorldBuilder_ == null) {
                if (this.locationCase_ == 8) {
                    return (HostedWorld)this.location_;
                }
                return HostedWorld.getDefaultInstance();
            }
            if (this.locationCase_ == 8) {
                return this.hostedWorldBuilder_.getMessage();
            }
            return HostedWorld.getDefaultInstance();
        }

        public Builder setHostedWorld(HostedWorld hostedWorld) {
            if (this.hostedWorldBuilder_ == null) {
                if (hostedWorld == null) {
                    throw new NullPointerException();
                }
                this.location_ = hostedWorld;
                this.onChanged();
            } else {
                this.hostedWorldBuilder_.setMessage(hostedWorld);
            }
            this.locationCase_ = 8;
            return this;
        }

        public Builder setHostedWorld(HostedWorld.Builder builder) {
            if (this.hostedWorldBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_HostedWorld_build();
                this.onChanged();
            } else {
                this.hostedWorldBuilder_.setMessage(builder.com_lunarclient_common_v1_HostedWorld_build());
            }
            this.locationCase_ = 8;
            return this;
        }

        public Builder mergeHostedWorld(HostedWorld hostedWorld) {
            if (this.hostedWorldBuilder_ == null) {
                this.location_ = this.locationCase_ == 8 && this.location_ != HostedWorld.getDefaultInstance() ? HostedWorld.newBuilder((HostedWorld)this.location_).mergeFrom(hostedWorld).com_lunarclient_common_v1_HostedWorld_buildPartial() : hostedWorld;
                this.onChanged();
            } else if (this.locationCase_ == 8) {
                this.hostedWorldBuilder_.mergeFrom(hostedWorld);
            } else {
                this.hostedWorldBuilder_.setMessage(hostedWorld);
            }
            this.locationCase_ = 8;
            return this;
        }

        public Builder clearHostedWorld() {
            if (this.hostedWorldBuilder_ == null) {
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
                this.hostedWorldBuilder_.clear();
            }
            return this;
        }

        public HostedWorld.Builder getHostedWorldBuilder() {
            return this.getHostedWorldFieldBuilder().getBuilder();
        }

        @Override
        public HostedWorldOrBuilder getHostedWorldOrBuilder() {
            if (this.locationCase_ == 8 && this.hostedWorldBuilder_ != null) {
                return this.hostedWorldBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 8) {
                return (HostedWorld)this.location_;
            }
            return HostedWorld.getDefaultInstance();
        }

        private SingleFieldBuilderV3<HostedWorld, HostedWorld.Builder, HostedWorldOrBuilder> getHostedWorldFieldBuilder() {
            if (this.hostedWorldBuilder_ == null) {
                if (this.locationCase_ != 8) {
                    this.location_ = HostedWorld.getDefaultInstance();
                }
                this.hostedWorldBuilder_ = new SingleFieldBuilderV3((HostedWorld)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 8;
            this.onChanged();
            return this.hostedWorldBuilder_;
        }

        @Override
        public boolean hasReplayWorld() {
            return this.locationCase_ == 9;
        }

        @Override
        public ReplayWorld getReplayWorld() {
            if (this.replayWorldBuilder_ == null) {
                if (this.locationCase_ == 9) {
                    return (ReplayWorld)this.location_;
                }
                return ReplayWorld.getDefaultInstance();
            }
            if (this.locationCase_ == 9) {
                return this.replayWorldBuilder_.getMessage();
            }
            return ReplayWorld.getDefaultInstance();
        }

        public Builder setReplayWorld(ReplayWorld replayWorld) {
            if (this.replayWorldBuilder_ == null) {
                if (replayWorld == null) {
                    throw new NullPointerException();
                }
                this.location_ = replayWorld;
                this.onChanged();
            } else {
                this.replayWorldBuilder_.setMessage(replayWorld);
            }
            this.locationCase_ = 9;
            return this;
        }

        public Builder setReplayWorld(ReplayWorld.Builder builder) {
            if (this.replayWorldBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_ReplayWorld_build();
                this.onChanged();
            } else {
                this.replayWorldBuilder_.setMessage(builder.com_lunarclient_common_v1_ReplayWorld_build());
            }
            this.locationCase_ = 9;
            return this;
        }

        public Builder mergeReplayWorld(ReplayWorld replayWorld) {
            if (this.replayWorldBuilder_ == null) {
                this.location_ = this.locationCase_ == 9 && this.location_ != ReplayWorld.getDefaultInstance() ? ReplayWorld.newBuilder((ReplayWorld)this.location_).mergeFrom(replayWorld).com_lunarclient_common_v1_ReplayWorld_buildPartial() : replayWorld;
                this.onChanged();
            } else if (this.locationCase_ == 9) {
                this.replayWorldBuilder_.mergeFrom(replayWorld);
            } else {
                this.replayWorldBuilder_.setMessage(replayWorld);
            }
            this.locationCase_ = 9;
            return this;
        }

        public Builder clearReplayWorld() {
            if (this.replayWorldBuilder_ == null) {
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
                this.replayWorldBuilder_.clear();
            }
            return this;
        }

        public ReplayWorld.Builder getReplayWorldBuilder() {
            return this.getReplayWorldFieldBuilder().getBuilder();
        }

        @Override
        public ReplayWorldOrBuilder getReplayWorldOrBuilder() {
            if (this.locationCase_ == 9 && this.replayWorldBuilder_ != null) {
                return this.replayWorldBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 9) {
                return (ReplayWorld)this.location_;
            }
            return ReplayWorld.getDefaultInstance();
        }

        private SingleFieldBuilderV3<ReplayWorld, ReplayWorld.Builder, ReplayWorldOrBuilder> getReplayWorldFieldBuilder() {
            if (this.replayWorldBuilder_ == null) {
                if (this.locationCase_ != 9) {
                    this.location_ = ReplayWorld.getDefaultInstance();
                }
                this.replayWorldBuilder_ = new SingleFieldBuilderV3((ReplayWorld)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 9;
            this.onChanged();
            return this.replayWorldBuilder_;
        }

        @Override
        public boolean hasInGame() {
            return this.locationCase_ == 10;
        }

        @Override
        public InGame getInGame() {
            if (this.inGameBuilder_ == null) {
                if (this.locationCase_ == 10) {
                    return (InGame)this.location_;
                }
                return InGame.getDefaultInstance();
            }
            if (this.locationCase_ == 10) {
                return this.inGameBuilder_.getMessage();
            }
            return InGame.getDefaultInstance();
        }

        public Builder setInGame(InGame inGame) {
            if (this.inGameBuilder_ == null) {
                if (inGame == null) {
                    throw new NullPointerException();
                }
                this.location_ = inGame;
                this.onChanged();
            } else {
                this.inGameBuilder_.setMessage(inGame);
            }
            this.locationCase_ = 10;
            return this;
        }

        public Builder setInGame(InGame.Builder builder) {
            if (this.inGameBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_InGame_build();
                this.onChanged();
            } else {
                this.inGameBuilder_.setMessage(builder.com_lunarclient_common_v1_InGame_build());
            }
            this.locationCase_ = 10;
            return this;
        }

        public Builder mergeInGame(InGame inGame) {
            if (this.inGameBuilder_ == null) {
                this.location_ = this.locationCase_ == 10 && this.location_ != InGame.getDefaultInstance() ? InGame.newBuilder((InGame)this.location_).mergeFrom(inGame).com_lunarclient_common_v1_InGame_buildPartial() : inGame;
                this.onChanged();
            } else if (this.locationCase_ == 10) {
                this.inGameBuilder_.mergeFrom(inGame);
            } else {
                this.inGameBuilder_.setMessage(inGame);
            }
            this.locationCase_ = 10;
            return this;
        }

        public Builder clearInGame() {
            if (this.inGameBuilder_ == null) {
                if (this.locationCase_ == 10) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 10) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.inGameBuilder_.clear();
            }
            return this;
        }

        public InGame.Builder getInGameBuilder() {
            return this.getInGameFieldBuilder().getBuilder();
        }

        @Override
        public InGameOrBuilder getInGameOrBuilder() {
            if (this.locationCase_ == 10 && this.inGameBuilder_ != null) {
                return this.inGameBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 10) {
                return (InGame)this.location_;
            }
            return InGame.getDefaultInstance();
        }

        private SingleFieldBuilderV3<InGame, InGame.Builder, InGameOrBuilder> getInGameFieldBuilder() {
            if (this.inGameBuilder_ == null) {
                if (this.locationCase_ != 10) {
                    this.location_ = InGame.getDefaultInstance();
                }
                this.inGameBuilder_ = new SingleFieldBuilderV3((InGame)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 10;
            this.onChanged();
            return this.inGameBuilder_;
        }

        @Override
        public boolean hasRewindWorld() {
            return this.locationCase_ == 11;
        }

        @Override
        public RewindWorld getRewindWorld() {
            if (this.rewindWorldBuilder_ == null) {
                if (this.locationCase_ == 11) {
                    return (RewindWorld)this.location_;
                }
                return RewindWorld.getDefaultInstance();
            }
            if (this.locationCase_ == 11) {
                return this.rewindWorldBuilder_.getMessage();
            }
            return RewindWorld.getDefaultInstance();
        }

        public Builder setRewindWorld(RewindWorld rewindWorld) {
            if (this.rewindWorldBuilder_ == null) {
                if (rewindWorld == null) {
                    throw new NullPointerException();
                }
                this.location_ = rewindWorld;
                this.onChanged();
            } else {
                this.rewindWorldBuilder_.setMessage(rewindWorld);
            }
            this.locationCase_ = 11;
            return this;
        }

        public Builder setRewindWorld(RewindWorld.Builder builder) {
            if (this.rewindWorldBuilder_ == null) {
                this.location_ = builder.com_lunarclient_common_v1_RewindWorld_build();
                this.onChanged();
            } else {
                this.rewindWorldBuilder_.setMessage(builder.com_lunarclient_common_v1_RewindWorld_build());
            }
            this.locationCase_ = 11;
            return this;
        }

        public Builder mergeRewindWorld(RewindWorld rewindWorld) {
            if (this.rewindWorldBuilder_ == null) {
                this.location_ = this.locationCase_ == 11 && this.location_ != RewindWorld.getDefaultInstance() ? RewindWorld.newBuilder((RewindWorld)this.location_).mergeFrom(rewindWorld).com_lunarclient_common_v1_RewindWorld_buildPartial() : rewindWorld;
                this.onChanged();
            } else if (this.locationCase_ == 11) {
                this.rewindWorldBuilder_.mergeFrom(rewindWorld);
            } else {
                this.rewindWorldBuilder_.setMessage(rewindWorld);
            }
            this.locationCase_ = 11;
            return this;
        }

        public Builder clearRewindWorld() {
            if (this.rewindWorldBuilder_ == null) {
                if (this.locationCase_ == 11) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                    this.onChanged();
                }
            } else {
                if (this.locationCase_ == 11) {
                    this.locationCase_ = 0;
                    this.location_ = null;
                }
                this.rewindWorldBuilder_.clear();
            }
            return this;
        }

        public RewindWorld.Builder getRewindWorldBuilder() {
            return this.getRewindWorldFieldBuilder().getBuilder();
        }

        @Override
        public RewindWorldOrBuilder getRewindWorldOrBuilder() {
            if (this.locationCase_ == 11 && this.rewindWorldBuilder_ != null) {
                return this.rewindWorldBuilder_.getMessageOrBuilder();
            }
            if (this.locationCase_ == 11) {
                return (RewindWorld)this.location_;
            }
            return RewindWorld.getDefaultInstance();
        }

        private SingleFieldBuilderV3<RewindWorld, RewindWorld.Builder, RewindWorldOrBuilder> getRewindWorldFieldBuilder() {
            if (this.rewindWorldBuilder_ == null) {
                if (this.locationCase_ != 11) {
                    this.location_ = RewindWorld.getDefaultInstance();
                }
                this.rewindWorldBuilder_ = new SingleFieldBuilderV3((RewindWorld)this.location_, this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            this.locationCase_ = 11;
            this.onChanged();
            return this.rewindWorldBuilder_;
        }

        @Override
        public final Builder com_lunarclient_common_v1_Location$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_Location$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Location$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_Location$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_Location$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_Location$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_Location$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_Location$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_Location$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_Location$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_Location$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_Location$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_Location$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Location$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_Location$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_Location$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_Location$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_Location$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_Location$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_Location$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_Location_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_Location_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_Location$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_Location$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_Location_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_Location_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_Location$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_Location_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_Location_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Location$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_Location$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_Location$Builder_clone();
        }
    }

    public static enum LocationCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        PUBLIC_SERVER(1),
        PRIVATE_SERVER(2),
        LOCAL_SERVER(3),
        SINGLE_PLAYER(4),
        MINECRAFT_REALMS(5),
        IN_MENUS(6),
        IN_LAUNCHER(7),
        HOSTED_WORLD(8),
        REPLAY_WORLD(9),
        IN_GAME(10),
        REWIND_WORLD(11),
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
                    return PUBLIC_SERVER;
                }
                case 2: {
                    return PRIVATE_SERVER;
                }
                case 3: {
                    return LOCAL_SERVER;
                }
                case 4: {
                    return SINGLE_PLAYER;
                }
                case 5: {
                    return MINECRAFT_REALMS;
                }
                case 6: {
                    return IN_MENUS;
                }
                case 7: {
                    return IN_LAUNCHER;
                }
                case 8: {
                    return HOSTED_WORLD;
                }
                case 9: {
                    return REPLAY_WORLD;
                }
                case 10: {
                    return IN_GAME;
                }
                case 11: {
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

