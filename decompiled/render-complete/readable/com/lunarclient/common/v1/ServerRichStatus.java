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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.LocationProto;
import com.lunarclient.common.v1.ServerRichStatusOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ServerRichStatus
extends GeneratedMessageV3
implements ServerRichStatusOrBuilder {
    final static private long serialVersionUID = 0L;
    public final static int SOURCE_FIELD_NUMBER = 8;
    private int source_ = 0;
    public final static int GAME_NAME_FIELD_NUMBER = 1;
    private volatile Object gameName_ = "";
    public final static int GAME_VARIANT_NAME_FIELD_NUMBER = 9;
    private volatile Object gameVariantName_ = "";
    public final static int GAME_STATE_FIELD_NUMBER = 2;
    private volatile Object gameState_ = "";
    public final static int PLAYER_STATE_FIELD_NUMBER = 3;
    private volatile Object playerState_ = "";
    public final static int MAP_NAME_FIELD_NUMBER = 4;
    private volatile Object mapName_ = "";
    public final static int SUB_SERVER_FIELD_NUMBER = 5;
    private volatile Object subServer_ = "";
    public final static int TEAM_CURRENT_SIZE_FIELD_NUMBER = 6;
    private int teamCurrentSize_ = 0;
    public final static int TEAM_MAX_SIZE_FIELD_NUMBER = 7;
    private int teamMaxSize_ = 0;
    private byte memoizedIsInitialized = -1;
    final static private ServerRichStatus DEFAULT_INSTANCE = new ServerRichStatus();
    final static private Parser<ServerRichStatus> PARSER = new AbstractParser<ServerRichStatus>(){

        @Override
        public ServerRichStatus com_lunarclient_common_v1_ServerRichStatus_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ServerRichStatus.newBuilder();
            try {
                builder.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_ServerRichStatus_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_ServerRichStatus_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_ServerRichStatus_buildPartial());
            }
            return builder.com_lunarclient_common_v1_ServerRichStatus_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_ServerRichStatus_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private ServerRichStatus(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ServerRichStatus() {
        super();
        this.source_ = 0;
        this.gameName_ = "";
        this.gameVariantName_ = "";
        this.gameState_ = "";
        this.playerState_ = "";
        this.mapName_ = "";
        this.subServer_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ServerRichStatus();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return LocationProto.internal_static_lunarclient_common_v1_ServerRichStatus_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return LocationProto.internal_static_lunarclient_common_v1_ServerRichStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(ServerRichStatus.class, Builder.class);
    }

    @Override
    public int getSourceValue() {
        return this.source_;
    }

    @Override
    public Source getSource() {
        Source source = Source.forNumber(this.source_);
        return source == null ? Source.UNRECOGNIZED : source;
    }

    @Override
    public String getGameName() {
        Object object = this.gameName_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.gameName_ = string;
        return string;
    }

    @Override
    public ByteString getGameNameBytes() {
        Object object = this.gameName_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.gameName_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getGameVariantName() {
        Object object = this.gameVariantName_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.gameVariantName_ = string;
        return string;
    }

    @Override
    public ByteString getGameVariantNameBytes() {
        Object object = this.gameVariantName_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.gameVariantName_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getGameState() {
        Object object = this.gameState_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.gameState_ = string;
        return string;
    }

    @Override
    public ByteString getGameStateBytes() {
        Object object = this.gameState_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.gameState_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getPlayerState() {
        Object object = this.playerState_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.playerState_ = string;
        return string;
    }

    @Override
    public ByteString getPlayerStateBytes() {
        Object object = this.playerState_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.playerState_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getMapName() {
        Object object = this.mapName_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.mapName_ = string;
        return string;
    }

    @Override
    public ByteString getMapNameBytes() {
        Object object = this.mapName_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.mapName_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getSubServer() {
        Object object = this.subServer_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.subServer_ = string;
        return string;
    }

    @Override
    public ByteString getSubServerBytes() {
        Object object = this.subServer_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.subServer_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getTeamCurrentSize() {
        return this.teamCurrentSize_;
    }

    @Override
    public int getTeamMaxSize() {
        return this.teamMaxSize_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.gameName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.gameName_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.gameState_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.gameState_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.playerState_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.playerState_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.mapName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.mapName_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.subServer_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.subServer_);
        }
        if (this.teamCurrentSize_ != 0) {
            codedOutputStream.writeInt32(6, this.teamCurrentSize_);
        }
        if (this.teamMaxSize_ != 0) {
            codedOutputStream.writeInt32(7, this.teamMaxSize_);
        }
        if (this.source_ != Source.SOURCE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(8, this.source_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.gameVariantName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 9, this.gameVariantName_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.gameName_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.gameName_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.gameState_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.gameState_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.playerState_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.playerState_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.mapName_)) {
            n += GeneratedMessageV3.computeStringSize(4, this.mapName_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.subServer_)) {
            n += GeneratedMessageV3.computeStringSize(5, this.subServer_);
        }
        if (this.teamCurrentSize_ != 0) {
            n += CodedOutputStream.computeInt32Size(6, this.teamCurrentSize_);
        }
        if (this.teamMaxSize_ != 0) {
            n += CodedOutputStream.computeInt32Size(7, this.teamMaxSize_);
        }
        if (this.source_ != Source.SOURCE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(8, this.source_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.gameVariantName_)) {
            n += GeneratedMessageV3.computeStringSize(9, this.gameVariantName_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerRichStatus)) {
            return super.equals(object);
        }
        ServerRichStatus serverRichStatus = (ServerRichStatus)object;
        if (this.source_ != serverRichStatus.source_) {
            return false;
        }
        if (!this.getGameName().equals(serverRichStatus.getGameName())) {
            return false;
        }
        if (!this.getGameVariantName().equals(serverRichStatus.getGameVariantName())) {
            return false;
        }
        if (!this.getGameState().equals(serverRichStatus.getGameState())) {
            return false;
        }
        if (!this.getPlayerState().equals(serverRichStatus.getPlayerState())) {
            return false;
        }
        if (!this.getMapName().equals(serverRichStatus.getMapName())) {
            return false;
        }
        if (!this.getSubServer().equals(serverRichStatus.getSubServer())) {
            return false;
        }
        if (this.getTeamCurrentSize() != serverRichStatus.getTeamCurrentSize()) {
            return false;
        }
        if (this.getTeamMaxSize() != serverRichStatus.getTeamMaxSize()) {
            return false;
        }
        return this.getUnknownFields().equals(serverRichStatus.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ServerRichStatus.getDescriptor().hashCode();
        n = 37 * n + 8;
        n = 53 * n + this.source_;
        n = 37 * n + 1;
        n = 53 * n + this.getGameName().hashCode();
        n = 37 * n + 9;
        n = 53 * n + this.getGameVariantName().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getGameState().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getPlayerState().hashCode();
        n = 37 * n + 4;
        n = 53 * n + this.getMapName().hashCode();
        n = 37 * n + 5;
        n = 53 * n + this.getSubServer().hashCode();
        n = 37 * n + 6;
        n = 53 * n + this.getTeamCurrentSize();
        n = 37 * n + 7;
        n = 53 * n + this.getTeamMaxSize();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ServerRichStatus parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ServerRichStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ServerRichStatus parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ServerRichStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ServerRichStatus parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ServerRichStatus parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ServerRichStatus parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ServerRichStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServerRichStatus parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ServerRichStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServerRichStatus parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ServerRichStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_newBuilderForType() {
        return ServerRichStatus.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_ServerRichStatus$Builder_toBuilder();
    }

    public static Builder newBuilder(ServerRichStatus serverRichStatus) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_ServerRichStatus$Builder_toBuilder().mergeFrom(serverRichStatus);
    }

    @Override
    public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_ServerRichStatus$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static ServerRichStatus getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ServerRichStatus> parser() {
        return PARSER;
    }

    public Parser<ServerRichStatus> getParserForType() {
        return PARSER;
    }

    @Override
    public ServerRichStatus com_lunarclient_common_v1_ServerRichStatus_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_ServerRichStatus$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_ServerRichStatus$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_ServerRichStatus$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_ServerRichStatus$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_ServerRichStatus$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_ServerRichStatus_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_ServerRichStatus_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ServerRichStatusOrBuilder {
        private int bitField0_;
        private int source_ = 0;
        private Object gameName_ = "";
        private Object gameVariantName_ = "";
        private Object gameState_ = "";
        private Object playerState_ = "";
        private Object mapName_ = "";
        private Object subServer_ = "";
        private int teamCurrentSize_;
        private int teamMaxSize_;

        public static final Descriptors.Descriptor getDescriptor() {
            return LocationProto.internal_static_lunarclient_common_v1_ServerRichStatus_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LocationProto.internal_static_lunarclient_common_v1_ServerRichStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(ServerRichStatus.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.source_ = 0;
            this.gameName_ = "";
            this.gameVariantName_ = "";
            this.gameState_ = "";
            this.playerState_ = "";
            this.mapName_ = "";
            this.subServer_ = "";
            this.teamCurrentSize_ = 0;
            this.teamMaxSize_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return LocationProto.internal_static_lunarclient_common_v1_ServerRichStatus_descriptor;
        }

        @Override
        public ServerRichStatus com_lunarclient_common_v1_ServerRichStatus_getDefaultInstanceForType() {
            return ServerRichStatus.getDefaultInstance();
        }

        @Override
        public ServerRichStatus com_lunarclient_common_v1_ServerRichStatus_build() {
            ServerRichStatus serverRichStatus = this.com_lunarclient_common_v1_ServerRichStatus_buildPartial();
            if (!serverRichStatus.isInitialized()) {
                throw Builder.newUninitializedMessageException(serverRichStatus);
            }
            return serverRichStatus;
        }

        @Override
        public ServerRichStatus com_lunarclient_common_v1_ServerRichStatus_buildPartial() {
            ServerRichStatus serverRichStatus = new ServerRichStatus(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(serverRichStatus);
            }
            this.onBuilt();
            return serverRichStatus;
        }

        private void buildPartial0(ServerRichStatus serverRichStatus) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                serverRichStatus.source_ = this.source_;
            }
            if ((n & 2) != 0) {
                serverRichStatus.gameName_ = this.gameName_;
            }
            if ((n & 4) != 0) {
                serverRichStatus.gameVariantName_ = this.gameVariantName_;
            }
            if ((n & 8) != 0) {
                serverRichStatus.gameState_ = this.gameState_;
            }
            if ((n & 0x10) != 0) {
                serverRichStatus.playerState_ = this.playerState_;
            }
            if ((n & 0x20) != 0) {
                serverRichStatus.mapName_ = this.mapName_;
            }
            if ((n & 0x40) != 0) {
                serverRichStatus.subServer_ = this.subServer_;
            }
            if ((n & 0x80) != 0) {
                serverRichStatus.teamCurrentSize_ = this.teamCurrentSize_;
            }
            if ((n & 0x100) != 0) {
                serverRichStatus.teamMaxSize_ = this.teamMaxSize_;
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(Message message) {
            if (message instanceof ServerRichStatus) {
                return this.mergeFrom((ServerRichStatus)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ServerRichStatus serverRichStatus) {
            if (serverRichStatus == ServerRichStatus.getDefaultInstance()) {
                return this;
            }
            if (serverRichStatus.source_ != 0) {
                this.setSourceValue(serverRichStatus.getSourceValue());
            }
            if (!serverRichStatus.getGameName().isEmpty()) {
                this.gameName_ = serverRichStatus.gameName_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (!serverRichStatus.getGameVariantName().isEmpty()) {
                this.gameVariantName_ = serverRichStatus.gameVariantName_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            if (!serverRichStatus.getGameState().isEmpty()) {
                this.gameState_ = serverRichStatus.gameState_;
                this.bitField0_ |= 8;
                this.onChanged();
            }
            if (!serverRichStatus.getPlayerState().isEmpty()) {
                this.playerState_ = serverRichStatus.playerState_;
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            if (!serverRichStatus.getMapName().isEmpty()) {
                this.mapName_ = serverRichStatus.mapName_;
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            if (!serverRichStatus.getSubServer().isEmpty()) {
                this.subServer_ = serverRichStatus.subServer_;
                this.bitField0_ |= 0x40;
                this.onChanged();
            }
            if (serverRichStatus.getTeamCurrentSize() != 0) {
                this.setTeamCurrentSize(serverRichStatus.getTeamCurrentSize());
            }
            if (serverRichStatus.getTeamMaxSize() != 0) {
                this.setTeamMaxSize(serverRichStatus.getTeamMaxSize());
            }
            this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeUnknownFields(serverRichStatus.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.gameName_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block17;
                        }
                        case 18: {
                            this.gameState_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 8;
                            continue block17;
                        }
                        case 26: {
                            this.playerState_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x10;
                            continue block17;
                        }
                        case 34: {
                            this.mapName_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x20;
                            continue block17;
                        }
                        case 42: {
                            this.subServer_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x40;
                            continue block17;
                        }
                        case 48: {
                            this.teamCurrentSize_ = codedInputStream.readInt32();
                            this.bitField0_ |= 0x80;
                            continue block17;
                        }
                        case 56: {
                            this.teamMaxSize_ = codedInputStream.readInt32();
                            this.bitField0_ |= 0x100;
                            continue block17;
                        }
                        case 64: {
                            this.source_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
                            continue block17;
                        }
                        case 74: {
                            this.gameVariantName_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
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
        public int getSourceValue() {
            return this.source_;
        }

        public Builder setSourceValue(int n) {
            this.source_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public Source getSource() {
            Source source = Source.forNumber(this.source_);
            return source == null ? Source.UNRECOGNIZED : source;
        }

        public Builder setSource(Source source) {
            if (source == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.source_ = source.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearSource() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.source_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public String getGameName() {
            Object object = this.gameName_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.gameName_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getGameNameBytes() {
            Object object = this.gameName_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.gameName_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setGameName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.gameName_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearGameName() {
            this.gameName_ = ServerRichStatus.getDefaultInstance().getGameName();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setGameNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerRichStatus.checkByteStringIsUtf8(byteString);
            this.gameName_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public String getGameVariantName() {
            Object object = this.gameVariantName_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.gameVariantName_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getGameVariantNameBytes() {
            Object object = this.gameVariantName_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.gameVariantName_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setGameVariantName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.gameVariantName_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearGameVariantName() {
            this.gameVariantName_ = ServerRichStatus.getDefaultInstance().getGameVariantName();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setGameVariantNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerRichStatus.checkByteStringIsUtf8(byteString);
            this.gameVariantName_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public String getGameState() {
            Object object = this.gameState_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.gameState_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getGameStateBytes() {
            Object object = this.gameState_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.gameState_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setGameState(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.gameState_ = string;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearGameState() {
            this.gameState_ = ServerRichStatus.getDefaultInstance().getGameState();
            this.bitField0_ &= 0xFFFFFFF7;
            this.onChanged();
            return this;
        }

        public Builder setGameStateBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerRichStatus.checkByteStringIsUtf8(byteString);
            this.gameState_ = byteString;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        @Override
        public String getPlayerState() {
            Object object = this.playerState_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.playerState_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getPlayerStateBytes() {
            Object object = this.playerState_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.playerState_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setPlayerState(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.playerState_ = string;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearPlayerState() {
            this.playerState_ = ServerRichStatus.getDefaultInstance().getPlayerState();
            this.bitField0_ &= 0xFFFFFFEF;
            this.onChanged();
            return this;
        }

        public Builder setPlayerStateBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerRichStatus.checkByteStringIsUtf8(byteString);
            this.playerState_ = byteString;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        @Override
        public String getMapName() {
            Object object = this.mapName_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.mapName_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getMapNameBytes() {
            Object object = this.mapName_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.mapName_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setMapName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.mapName_ = string;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearMapName() {
            this.mapName_ = ServerRichStatus.getDefaultInstance().getMapName();
            this.bitField0_ &= 0xFFFFFFDF;
            this.onChanged();
            return this;
        }

        public Builder setMapNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerRichStatus.checkByteStringIsUtf8(byteString);
            this.mapName_ = byteString;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        @Override
        public String getSubServer() {
            Object object = this.subServer_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.subServer_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getSubServerBytes() {
            Object object = this.subServer_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.subServer_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setSubServer(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.subServer_ = string;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearSubServer() {
            this.subServer_ = ServerRichStatus.getDefaultInstance().getSubServer();
            this.bitField0_ &= 0xFFFFFFBF;
            this.onChanged();
            return this;
        }

        public Builder setSubServerBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerRichStatus.checkByteStringIsUtf8(byteString);
            this.subServer_ = byteString;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        @Override
        public int getTeamCurrentSize() {
            return this.teamCurrentSize_;
        }

        public Builder setTeamCurrentSize(int n) {
            this.teamCurrentSize_ = n;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearTeamCurrentSize() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.teamCurrentSize_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getTeamMaxSize() {
            return this.teamMaxSize_;
        }

        public Builder setTeamMaxSize(int n) {
            this.teamMaxSize_ = n;
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        public Builder clearTeamMaxSize() {
            this.bitField0_ &= 0xFFFFFEFF;
            this.teamMaxSize_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_common_v1_ServerRichStatus$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_ServerRichStatus$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_ServerRichStatus_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_ServerRichStatus_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_ServerRichStatus_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_ServerRichStatus_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_ServerRichStatus_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_ServerRichStatus_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_ServerRichStatus$Builder_clone();
        }
    }

    public static enum Source implements ProtocolMessageEnum
    {
        SOURCE_UNSPECIFIED(0),
        SOURCE_APOLLO(1),
        SOURCE_LUNAR_CLIENT_PARSED(2),
        UNRECOGNIZED(-1);

        public final static int SOURCE_UNSPECIFIED_VALUE = 0;
        public final static int SOURCE_APOLLO_VALUE = 1;
        public final static int SOURCE_LUNAR_CLIENT_PARSED_VALUE = 2;
        final static private Internal.EnumLiteMap<Source> internalValueMap;
        final static private Source[] VALUES;
        final private int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Source valueOf(int n) {
            return Source.forNumber(n);
        }

        public static Source forNumber(int n) {
            switch (n) {
                case 0: {
                    return SOURCE_UNSPECIFIED;
                }
                case 1: {
                    return SOURCE_APOLLO;
                }
                case 2: {
                    return SOURCE_LUNAR_CLIENT_PARSED;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<Source> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return Source.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return Source.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return ServerRichStatus.getDescriptor().getEnumTypes().get(0);
        }

        public static Source valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != Source.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private Source(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<Source>(){

                @Override
                public Source com_lunarclient_common_v1_ServerRichStatus$Source_findValueByNumber(int n) {
                    return Source.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_common_v1_ServerRichStatus$Source_findValueByNumber(n);
                }
            };
            VALUES = Source.values();
        }
    }
}

