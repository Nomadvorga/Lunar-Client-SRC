/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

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
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.emote.v1.PushProto;
import com.lunarclient.websocket.emote.v1.UseEmotePushOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UseEmotePush
extends GeneratedMessageV3
implements UseEmotePushOrBuilder {
    private final static long serialVersionUID = 0L;
    private int bitField0_;
    public final static int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public final static int EMOTE_ID_FIELD_NUMBER = 2;
    private int emoteId_ = 0;
    public final static int EMOTE_METADATA_FIELD_NUMBER = 3;
    private int emoteMetadata_ = 0;
    public final static int EMOTE_SOUNDTRACK_URL_FIELD_NUMBER = 4;
    volatile private Object emoteSoundtrackUrl_ = "";
    public final static int EMOTE_JAM_ID_FIELD_NUMBER = 5;
    private int emoteJamId_ = 0;
    private byte memoizedIsInitialized = -1;
    private final static UseEmotePush DEFAULT_INSTANCE = new UseEmotePush();
    private final static Parser<UseEmotePush> PARSER = new AbstractParser<UseEmotePush>(){

        @Override
        public UseEmotePush com_lunarclient_websocket_emote_v1_UseEmotePush_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UseEmotePush.newBuilder();
            try {
                builder.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmotePush_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmotePush_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmotePush_buildPartial());
            }
            return builder.com_lunarclient_websocket_emote_v1_UseEmotePush_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UseEmotePush(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UseEmotePush() {
        super();
        this.emoteSoundtrackUrl_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UseEmotePush();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PushProto.internal_static_lunarclient_websocket_emote_v1_UseEmotePush_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PushProto.internal_static_lunarclient_websocket_emote_v1_UseEmotePush_fieldAccessorTable.ensureFieldAccessorsInitialized(UseEmotePush.class, Builder.class);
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
    public int getEmoteId() {
        return this.emoteId_;
    }

    @Override
    public int getEmoteMetadata() {
        return this.emoteMetadata_;
    }

    @Override
    public String getEmoteSoundtrackUrl() {
        Object object = this.emoteSoundtrackUrl_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.emoteSoundtrackUrl_ = string;
        return string;
    }

    @Override
    public ByteString getEmoteSoundtrackUrlBytes() {
        Object object = this.emoteSoundtrackUrl_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.emoteSoundtrackUrl_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getEmoteJamId() {
        return this.emoteJamId_;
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
        if (this.emoteId_ != 0) {
            codedOutputStream.writeInt32(2, this.emoteId_);
        }
        if (this.emoteMetadata_ != 0) {
            codedOutputStream.writeInt32(3, this.emoteMetadata_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.emoteSoundtrackUrl_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.emoteSoundtrackUrl_);
        }
        if (this.emoteJamId_ != 0) {
            codedOutputStream.writeInt32(5, this.emoteJamId_);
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
        if (this.emoteId_ != 0) {
            n += CodedOutputStream.computeInt32Size(2, this.emoteId_);
        }
        if (this.emoteMetadata_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.emoteMetadata_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.emoteSoundtrackUrl_)) {
            n += GeneratedMessageV3.computeStringSize(4, this.emoteSoundtrackUrl_);
        }
        if (this.emoteJamId_ != 0) {
            n += CodedOutputStream.computeInt32Size(5, this.emoteJamId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UseEmotePush)) {
            return super.equals(object);
        }
        UseEmotePush useEmotePush = (UseEmotePush)object;
        if (this.hasPlayerUuid() != useEmotePush.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(useEmotePush.getPlayerUuid())) {
            return false;
        }
        if (this.getEmoteId() != useEmotePush.getEmoteId()) {
            return false;
        }
        if (this.getEmoteMetadata() != useEmotePush.getEmoteMetadata()) {
            return false;
        }
        if (!this.getEmoteSoundtrackUrl().equals(useEmotePush.getEmoteSoundtrackUrl())) {
            return false;
        }
        if (this.getEmoteJamId() != useEmotePush.getEmoteJamId()) {
            return false;
        }
        return this.getUnknownFields().equals(useEmotePush.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UseEmotePush.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + this.getEmoteId();
        n = 37 * n + 3;
        n = 53 * n + this.getEmoteMetadata();
        n = 37 * n + 4;
        n = 53 * n + this.getEmoteSoundtrackUrl().hashCode();
        n = 37 * n + 5;
        n = 53 * n + this.getEmoteJamId();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UseEmotePush parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UseEmotePush parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UseEmotePush parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UseEmotePush parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UseEmotePush parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UseEmotePush parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UseEmotePush parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UseEmotePush parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UseEmotePush parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UseEmotePush parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UseEmotePush parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UseEmotePush parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_newBuilderForType() {
        return UseEmotePush.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_toBuilder();
    }

    public static Builder newBuilder(UseEmotePush useEmotePush) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_toBuilder().mergeFrom(useEmotePush);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UseEmotePush getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UseEmotePush> parser() {
        return PARSER;
    }

    public Parser<UseEmotePush> getParserForType() {
        return PARSER;
    }

    @Override
    public UseEmotePush com_lunarclient_websocket_emote_v1_UseEmotePush_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmotePush_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmotePush_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UseEmotePushOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private int emoteId_;
        private int emoteMetadata_;
        private Object emoteSoundtrackUrl_ = "";
        private int emoteJamId_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PushProto.internal_static_lunarclient_websocket_emote_v1_UseEmotePush_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PushProto.internal_static_lunarclient_websocket_emote_v1_UseEmotePush_fieldAccessorTable.ensureFieldAccessorsInitialized(UseEmotePush.class, Builder.class);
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
            }
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.emoteId_ = 0;
            this.emoteMetadata_ = 0;
            this.emoteSoundtrackUrl_ = "";
            this.emoteJamId_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PushProto.internal_static_lunarclient_websocket_emote_v1_UseEmotePush_descriptor;
        }

        @Override
        public UseEmotePush com_lunarclient_websocket_emote_v1_UseEmotePush_getDefaultInstanceForType() {
            return UseEmotePush.getDefaultInstance();
        }

        @Override
        public UseEmotePush com_lunarclient_websocket_emote_v1_UseEmotePush_build() {
            UseEmotePush useEmotePush = this.com_lunarclient_websocket_emote_v1_UseEmotePush_buildPartial();
            if (!useEmotePush.isInitialized()) {
                throw Builder.newUninitializedMessageException(useEmotePush);
            }
            return useEmotePush;
        }

        @Override
        public UseEmotePush com_lunarclient_websocket_emote_v1_UseEmotePush_buildPartial() {
            UseEmotePush useEmotePush = new UseEmotePush(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(useEmotePush);
            }
            this.onBuilt();
            return useEmotePush;
        }

        private void buildPartial0(UseEmotePush useEmotePush) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                useEmotePush.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                useEmotePush.emoteId_ = this.emoteId_;
            }
            if ((n & 4) != 0) {
                useEmotePush.emoteMetadata_ = this.emoteMetadata_;
            }
            if ((n & 8) != 0) {
                useEmotePush.emoteSoundtrackUrl_ = this.emoteSoundtrackUrl_;
            }
            if ((n & 0x10) != 0) {
                useEmotePush.emoteJamId_ = this.emoteJamId_;
            }
            UseEmotePush useEmotePush2 = useEmotePush;
            useEmotePush2.bitField0_ = useEmotePush2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(Message message) {
            if (message instanceof UseEmotePush) {
                return this.mergeFrom((UseEmotePush)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UseEmotePush useEmotePush) {
            if (useEmotePush == UseEmotePush.getDefaultInstance()) {
                return this;
            }
            if (useEmotePush.hasPlayerUuid()) {
                this.mergePlayerUuid(useEmotePush.getPlayerUuid());
            }
            if (useEmotePush.getEmoteId() != 0) {
                this.setEmoteId(useEmotePush.getEmoteId());
            }
            if (useEmotePush.getEmoteMetadata() != 0) {
                this.setEmoteMetadata(useEmotePush.getEmoteMetadata());
            }
            if (!useEmotePush.getEmoteSoundtrackUrl().isEmpty()) {
                this.emoteSoundtrackUrl_ = useEmotePush.emoteSoundtrackUrl_;
                this.bitField0_ |= 8;
                this.onChanged();
            }
            if (useEmotePush.getEmoteJamId() != 0) {
                this.setEmoteJamId(useEmotePush.getEmoteJamId());
            }
            this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeUnknownFields(useEmotePush.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block13: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block13;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 16: {
                            this.emoteId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 24: {
                            this.emoteMetadata_ = codedInputStream.readInt32();
                            this.bitField0_ |= 4;
                            continue block13;
                        }
                        case 34: {
                            this.emoteSoundtrackUrl_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 8;
                            continue block13;
                        }
                        case 40: {
                            this.emoteJamId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 0x10;
                            continue block13;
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
        public int getEmoteId() {
            return this.emoteId_;
        }

        public Builder setEmoteId(int n) {
            this.emoteId_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteId() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.emoteId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getEmoteMetadata() {
            return this.emoteMetadata_;
        }

        public Builder setEmoteMetadata(int n) {
            this.emoteMetadata_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteMetadata() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.emoteMetadata_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public String getEmoteSoundtrackUrl() {
            Object object = this.emoteSoundtrackUrl_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.emoteSoundtrackUrl_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getEmoteSoundtrackUrlBytes() {
            Object object = this.emoteSoundtrackUrl_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.emoteSoundtrackUrl_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setEmoteSoundtrackUrl(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.emoteSoundtrackUrl_ = string;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteSoundtrackUrl() {
            this.emoteSoundtrackUrl_ = UseEmotePush.getDefaultInstance().getEmoteSoundtrackUrl();
            this.bitField0_ &= 0xFFFFFFF7;
            this.onChanged();
            return this;
        }

        public Builder setEmoteSoundtrackUrlBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            UseEmotePush.checkByteStringIsUtf8(byteString);
            this.emoteSoundtrackUrl_ = byteString;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        @Override
        public int getEmoteJamId() {
            return this.emoteJamId_;
        }

        public Builder setEmoteJamId(int n) {
            this.emoteJamId_ = n;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteJamId() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.emoteJamId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmotePush$Builder_clone();
        }
    }
}

