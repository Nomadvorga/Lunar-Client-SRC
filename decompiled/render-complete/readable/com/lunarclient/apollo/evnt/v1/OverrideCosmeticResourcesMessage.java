/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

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
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterType;
import com.lunarclient.apollo.evnt.v1.CosmeticsProto;
import com.lunarclient.apollo.evnt.v1.OverrideCosmeticResourcesMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OverrideCosmeticResourcesMessage
extends GeneratedMessageV3
implements OverrideCosmeticResourcesMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public static final int CHARACTER_TYPE_FIELD_NUMBER = 2;
    private int characterType_ = 0;
    public static final int MODEL_PATH_FIELD_NUMBER = 3;
    volatile private Object modelPath_ = "";
    public static final int ANIMATION_PATH_FIELD_NUMBER = 4;
    volatile private Object animationPath_ = "";
    public static final int TEXTURE_PATH_FIELD_NUMBER = 5;
    volatile private Object texturePath_ = "";
    private byte memoizedIsInitialized = -1;
    private static final OverrideCosmeticResourcesMessage DEFAULT_INSTANCE = new OverrideCosmeticResourcesMessage();
    private static final Parser<OverrideCosmeticResourcesMessage> PARSER = new AbstractParser<OverrideCosmeticResourcesMessage>(){

        @Override
        public OverrideCosmeticResourcesMessage com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideCosmeticResourcesMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OverrideCosmeticResourcesMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideCosmeticResourcesMessage() {
        super();
        this.characterType_ = 0;
        this.modelPath_ = "";
        this.animationPath_ = "";
        this.texturePath_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideCosmeticResourcesMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideCosmeticResourcesMessage.class, Builder.class);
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
    public int getCharacterTypeValue() {
        return this.characterType_;
    }

    @Override
    public CharacterType getCharacterType() {
        CharacterType characterType = CharacterType.forNumber(this.characterType_);
        return characterType == null ? CharacterType.UNRECOGNIZED : characterType;
    }

    @Override
    public String getModelPath() {
        Object object = this.modelPath_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.modelPath_ = string;
        return string;
    }

    @Override
    public ByteString getModelPathBytes() {
        Object object = this.modelPath_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.modelPath_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getAnimationPath() {
        Object object = this.animationPath_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.animationPath_ = string;
        return string;
    }

    @Override
    public ByteString getAnimationPathBytes() {
        Object object = this.animationPath_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.animationPath_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getTexturePath() {
        Object object = this.texturePath_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.texturePath_ = string;
        return string;
    }

    @Override
    public ByteString getTexturePathBytes() {
        Object object = this.texturePath_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.texturePath_ = byteString;
            return byteString;
        }
        return (ByteString)object;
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
        if (this.characterType_ != CharacterType.CHARACTER_TYPE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(2, this.characterType_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modelPath_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.modelPath_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.animationPath_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.animationPath_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.texturePath_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.texturePath_);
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
        if (this.characterType_ != CharacterType.CHARACTER_TYPE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(2, this.characterType_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modelPath_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.modelPath_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.animationPath_)) {
            n += GeneratedMessageV3.computeStringSize(4, this.animationPath_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.texturePath_)) {
            n += GeneratedMessageV3.computeStringSize(5, this.texturePath_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideCosmeticResourcesMessage)) {
            return super.equals(object);
        }
        OverrideCosmeticResourcesMessage overrideCosmeticResourcesMessage = (OverrideCosmeticResourcesMessage)object;
        if (this.hasPlayerUuid() != overrideCosmeticResourcesMessage.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(overrideCosmeticResourcesMessage.getPlayerUuid())) {
            return false;
        }
        if (this.characterType_ != overrideCosmeticResourcesMessage.characterType_) {
            return false;
        }
        if (!this.getModelPath().equals(overrideCosmeticResourcesMessage.getModelPath())) {
            return false;
        }
        if (!this.getAnimationPath().equals(overrideCosmeticResourcesMessage.getAnimationPath())) {
            return false;
        }
        if (!this.getTexturePath().equals(overrideCosmeticResourcesMessage.getTexturePath())) {
            return false;
        }
        return this.getUnknownFields().equals(overrideCosmeticResourcesMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideCosmeticResourcesMessage.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + this.characterType_;
        n = 37 * n + 3;
        n = 53 * n + this.getModelPath().hashCode();
        n = 37 * n + 4;
        n = 53 * n + this.getAnimationPath().hashCode();
        n = 37 * n + 5;
        n = 53 * n + this.getTexturePath().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideCosmeticResourcesMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideCosmeticResourcesMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideCosmeticResourcesMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideCosmeticResourcesMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_newBuilderForType() {
        return OverrideCosmeticResourcesMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OverrideCosmeticResourcesMessage overrideCosmeticResourcesMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_toBuilder().mergeFrom(overrideCosmeticResourcesMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OverrideCosmeticResourcesMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideCosmeticResourcesMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideCosmeticResourcesMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideCosmeticResourcesMessage com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideCosmeticResourcesMessageOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private int characterType_ = 0;
        private Object modelPath_ = "";
        private Object animationPath_ = "";
        private Object texturePath_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideCosmeticResourcesMessage.class, Builder.class);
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
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.characterType_ = 0;
            this.modelPath_ = "";
            this.animationPath_ = "";
            this.texturePath_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_descriptor;
        }

        @Override
        public OverrideCosmeticResourcesMessage com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_getDefaultInstanceForType() {
            return OverrideCosmeticResourcesMessage.getDefaultInstance();
        }

        @Override
        public OverrideCosmeticResourcesMessage com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_build() {
            OverrideCosmeticResourcesMessage overrideCosmeticResourcesMessage = this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_buildPartial();
            if (!overrideCosmeticResourcesMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideCosmeticResourcesMessage);
            }
            return overrideCosmeticResourcesMessage;
        }

        @Override
        public OverrideCosmeticResourcesMessage com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_buildPartial() {
            OverrideCosmeticResourcesMessage overrideCosmeticResourcesMessage = new OverrideCosmeticResourcesMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideCosmeticResourcesMessage);
            }
            this.onBuilt();
            return overrideCosmeticResourcesMessage;
        }

        private void buildPartial0(OverrideCosmeticResourcesMessage overrideCosmeticResourcesMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                overrideCosmeticResourcesMessage.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                overrideCosmeticResourcesMessage.characterType_ = this.characterType_;
            }
            if ((n & 4) != 0) {
                overrideCosmeticResourcesMessage.modelPath_ = this.modelPath_;
            }
            if ((n & 8) != 0) {
                overrideCosmeticResourcesMessage.animationPath_ = this.animationPath_;
            }
            if ((n & 0x10) != 0) {
                overrideCosmeticResourcesMessage.texturePath_ = this.texturePath_;
            }
            OverrideCosmeticResourcesMessage overrideCosmeticResourcesMessage2 = overrideCosmeticResourcesMessage;
            overrideCosmeticResourcesMessage2.bitField0_ = overrideCosmeticResourcesMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OverrideCosmeticResourcesMessage) {
                return this.mergeFrom((OverrideCosmeticResourcesMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideCosmeticResourcesMessage overrideCosmeticResourcesMessage) {
            if (overrideCosmeticResourcesMessage == OverrideCosmeticResourcesMessage.getDefaultInstance()) {
                return this;
            }
            if (overrideCosmeticResourcesMessage.hasPlayerUuid()) {
                this.mergePlayerUuid(overrideCosmeticResourcesMessage.getPlayerUuid());
            }
            if (overrideCosmeticResourcesMessage.characterType_ != 0) {
                this.setCharacterTypeValue(overrideCosmeticResourcesMessage.getCharacterTypeValue());
            }
            if (!overrideCosmeticResourcesMessage.getModelPath().isEmpty()) {
                this.modelPath_ = overrideCosmeticResourcesMessage.modelPath_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            if (!overrideCosmeticResourcesMessage.getAnimationPath().isEmpty()) {
                this.animationPath_ = overrideCosmeticResourcesMessage.animationPath_;
                this.bitField0_ |= 8;
                this.onChanged();
            }
            if (!overrideCosmeticResourcesMessage.getTexturePath().isEmpty()) {
                this.texturePath_ = overrideCosmeticResourcesMessage.texturePath_;
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeUnknownFields(overrideCosmeticResourcesMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.characterType_ = codedInputStream.readEnum();
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 26: {
                            this.modelPath_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
                            continue block13;
                        }
                        case 34: {
                            this.animationPath_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 8;
                            continue block13;
                        }
                        case 42: {
                            this.texturePath_ = codedInputStream.readStringRequireUtf8();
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
                this.playerUuid_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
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
        public int getCharacterTypeValue() {
            return this.characterType_;
        }

        public Builder setCharacterTypeValue(int n) {
            this.characterType_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public CharacterType getCharacterType() {
            CharacterType characterType = CharacterType.forNumber(this.characterType_);
            return characterType == null ? CharacterType.UNRECOGNIZED : characterType;
        }

        public Builder setCharacterType(CharacterType characterType) {
            if (characterType == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 2;
            this.characterType_ = characterType.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearCharacterType() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.characterType_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public String getModelPath() {
            Object object = this.modelPath_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.modelPath_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getModelPathBytes() {
            Object object = this.modelPath_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.modelPath_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setModelPath(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.modelPath_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearModelPath() {
            this.modelPath_ = OverrideCosmeticResourcesMessage.getDefaultInstance().getModelPath();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setModelPathBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            OverrideCosmeticResourcesMessage.checkByteStringIsUtf8(byteString);
            this.modelPath_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public String getAnimationPath() {
            Object object = this.animationPath_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.animationPath_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getAnimationPathBytes() {
            Object object = this.animationPath_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.animationPath_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setAnimationPath(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.animationPath_ = string;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearAnimationPath() {
            this.animationPath_ = OverrideCosmeticResourcesMessage.getDefaultInstance().getAnimationPath();
            this.bitField0_ &= 0xFFFFFFF7;
            this.onChanged();
            return this;
        }

        public Builder setAnimationPathBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            OverrideCosmeticResourcesMessage.checkByteStringIsUtf8(byteString);
            this.animationPath_ = byteString;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        @Override
        public String getTexturePath() {
            Object object = this.texturePath_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.texturePath_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getTexturePathBytes() {
            Object object = this.texturePath_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.texturePath_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setTexturePath(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.texturePath_ = string;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearTexturePath() {
            this.texturePath_ = OverrideCosmeticResourcesMessage.getDefaultInstance().getTexturePath();
            this.bitField0_ &= 0xFFFFFFEF;
            this.onChanged();
            return this;
        }

        public Builder setTexturePathBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            OverrideCosmeticResourcesMessage.checkByteStringIsUtf8(byteString);
            this.texturePath_ = byteString;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCosmeticResourcesMessage$Builder_clone();
        }
    }
}

