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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterProto;
import com.lunarclient.apollo.evnt.v1.CharacterType;
import com.lunarclient.apollo.evnt.v1.OverrideCharacterMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OverrideCharacterMessage
extends GeneratedMessageV3
implements OverrideCharacterMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int CHARACTER_TYPE_FIELD_NUMBER = 1;
    private int characterType_ = 0;
    public static final int PLAYER_UUID_FIELD_NUMBER = 2;
    private Uuid playerUuid_;
    public static final int COLOR_FIELD_NUMBER = 3;
    private Color color_;
    public static final int EQUIPPED_FIELD_NUMBER = 4;
    private boolean equipped_ = false;
    public static final int SUIT_NAME_FIELD_NUMBER = 5;
    volatile private Object suitName_ = "";
    private byte memoizedIsInitialized = -1;
    private static final OverrideCharacterMessage DEFAULT_INSTANCE = new OverrideCharacterMessage();
    private static final Parser<OverrideCharacterMessage> PARSER = new AbstractParser<OverrideCharacterMessage>(){

        @Override
        public OverrideCharacterMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideCharacterMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OverrideCharacterMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideCharacterMessage() {
        super();
        this.characterType_ = 0;
        this.suitName_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideCharacterMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideCharacterMessage.class, Builder.class);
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
    public boolean hasColor() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Color getColor() {
        return this.color_ == null ? Color.getDefaultInstance() : this.color_;
    }

    @Override
    public ColorOrBuilder getColorOrBuilder() {
        return this.color_ == null ? Color.getDefaultInstance() : this.color_;
    }

    @Override
    public boolean getEquipped() {
        return this.equipped_;
    }

    @Override
    public String getSuitName() {
        Object object = this.suitName_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.suitName_ = string;
        return string;
    }

    @Override
    public ByteString getSuitNameBytes() {
        Object object = this.suitName_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.suitName_ = byteString;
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
        if (this.characterType_ != CharacterType.CHARACTER_TYPE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.characterType_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getColor());
        }
        if (this.equipped_) {
            codedOutputStream.writeBool(4, this.equipped_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.suitName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.suitName_);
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
        if (this.characterType_ != CharacterType.CHARACTER_TYPE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.characterType_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getColor());
        }
        if (this.equipped_) {
            n += CodedOutputStream.computeBoolSize(4, this.equipped_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.suitName_)) {
            n += GeneratedMessageV3.computeStringSize(5, this.suitName_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideCharacterMessage)) {
            return super.equals(object);
        }
        OverrideCharacterMessage overrideCharacterMessage = (OverrideCharacterMessage)object;
        if (this.characterType_ != overrideCharacterMessage.characterType_) {
            return false;
        }
        if (this.hasPlayerUuid() != overrideCharacterMessage.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(overrideCharacterMessage.getPlayerUuid())) {
            return false;
        }
        if (this.hasColor() != overrideCharacterMessage.hasColor()) {
            return false;
        }
        if (this.hasColor() && !this.getColor().equals(overrideCharacterMessage.getColor())) {
            return false;
        }
        if (this.getEquipped() != overrideCharacterMessage.getEquipped()) {
            return false;
        }
        if (!this.getSuitName().equals(overrideCharacterMessage.getSuitName())) {
            return false;
        }
        return this.getUnknownFields().equals(overrideCharacterMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideCharacterMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.characterType_;
        if (this.hasPlayerUuid()) {
            n = 37 * n + 2;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.hasColor()) {
            n = 37 * n + 3;
            n = 53 * n + this.getColor().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getEquipped());
        n = 37 * n + 5;
        n = 53 * n + this.getSuitName().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideCharacterMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideCharacterMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideCharacterMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideCharacterMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideCharacterMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideCharacterMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideCharacterMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideCharacterMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideCharacterMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideCharacterMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideCharacterMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideCharacterMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_newBuilderForType() {
        return OverrideCharacterMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OverrideCharacterMessage overrideCharacterMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_toBuilder().mergeFrom(overrideCharacterMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OverrideCharacterMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideCharacterMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideCharacterMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideCharacterMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideCharacterMessageOrBuilder {
        private int bitField0_;
        private int characterType_ = 0;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private Color color_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> colorBuilder_;
        private boolean equipped_;
        private Object suitName_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideCharacterMessage.class, Builder.class);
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
                this.getColorFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.characterType_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.equipped_ = false;
            this.suitName_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_descriptor;
        }

        @Override
        public OverrideCharacterMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_getDefaultInstanceForType() {
            return OverrideCharacterMessage.getDefaultInstance();
        }

        @Override
        public OverrideCharacterMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_build() {
            OverrideCharacterMessage overrideCharacterMessage = this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_buildPartial();
            if (!overrideCharacterMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideCharacterMessage);
            }
            return overrideCharacterMessage;
        }

        @Override
        public OverrideCharacterMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_buildPartial() {
            OverrideCharacterMessage overrideCharacterMessage = new OverrideCharacterMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideCharacterMessage);
            }
            this.onBuilt();
            return overrideCharacterMessage;
        }

        private void buildPartial0(OverrideCharacterMessage overrideCharacterMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                overrideCharacterMessage.characterType_ = this.characterType_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                overrideCharacterMessage.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                overrideCharacterMessage.color_ = this.colorBuilder_ == null ? this.color_ : this.colorBuilder_.build();
                n2 |= 2;
            }
            if ((n & 8) != 0) {
                overrideCharacterMessage.equipped_ = this.equipped_;
            }
            if ((n & 0x10) != 0) {
                overrideCharacterMessage.suitName_ = this.suitName_;
            }
            OverrideCharacterMessage overrideCharacterMessage2 = overrideCharacterMessage;
            overrideCharacterMessage2.bitField0_ = overrideCharacterMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OverrideCharacterMessage) {
                return this.mergeFrom((OverrideCharacterMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideCharacterMessage overrideCharacterMessage) {
            if (overrideCharacterMessage == OverrideCharacterMessage.getDefaultInstance()) {
                return this;
            }
            if (overrideCharacterMessage.characterType_ != 0) {
                this.setCharacterTypeValue(overrideCharacterMessage.getCharacterTypeValue());
            }
            if (overrideCharacterMessage.hasPlayerUuid()) {
                this.mergePlayerUuid(overrideCharacterMessage.getPlayerUuid());
            }
            if (overrideCharacterMessage.hasColor()) {
                this.mergeColor(overrideCharacterMessage.getColor());
            }
            if (overrideCharacterMessage.getEquipped()) {
                this.setEquipped(overrideCharacterMessage.getEquipped());
            }
            if (!overrideCharacterMessage.getSuitName().isEmpty()) {
                this.suitName_ = overrideCharacterMessage.suitName_;
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeUnknownFields(overrideCharacterMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 8: {
                            this.characterType_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block13;
                        }
                        case 32: {
                            this.equipped_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block13;
                        }
                        case 42: {
                            this.suitName_ = codedInputStream.readStringRequireUtf8();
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
        public int getCharacterTypeValue() {
            return this.characterType_;
        }

        public Builder setCharacterTypeValue(int n) {
            this.characterType_ = n;
            this.bitField0_ |= 1;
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
            this.bitField0_ |= 1;
            this.characterType_ = characterType.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearCharacterType() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.characterType_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasPlayerUuid() {
            return (this.bitField0_ & 2) != 0;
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setPlayerUuid(Uuid.Builder builder) {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuid_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergePlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.playerUuid_ != null && this.playerUuid_ != Uuid.getDefaultInstance()) {
                    this.getPlayerUuidBuilder().mergeFrom(uuid);
                } else {
                    this.playerUuid_ = uuid;
                }
            } else {
                this.playerUuidBuilder_.mergeFrom(uuid);
            }
            if (this.playerUuid_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlayerUuid() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getPlayerUuidBuilder() {
            this.bitField0_ |= 2;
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
        public boolean hasColor() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Color getColor() {
            if (this.colorBuilder_ == null) {
                return this.color_ == null ? Color.getDefaultInstance() : this.color_;
            }
            return this.colorBuilder_.getMessage();
        }

        public Builder setColor(Color color) {
            if (this.colorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.color_ = color;
            } else {
                this.colorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setColor(Color.Builder builder) {
            if (this.colorBuilder_ == null) {
                this.color_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.colorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeColor(Color color) {
            if (this.colorBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.color_ != null && this.color_ != Color.getDefaultInstance()) {
                    this.getColorBuilder().mergeFrom(color);
                } else {
                    this.color_ = color;
                }
            } else {
                this.colorBuilder_.mergeFrom(color);
            }
            if (this.color_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearColor() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getColorBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getColorOrBuilder() {
            if (this.colorBuilder_ != null) {
                return this.colorBuilder_.getMessageOrBuilder();
            }
            return this.color_ == null ? Color.getDefaultInstance() : this.color_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getColorFieldBuilder() {
            if (this.colorBuilder_ == null) {
                this.colorBuilder_ = new SingleFieldBuilderV3(this.getColor(), this.getParentForChildren(), this.isClean());
                this.color_ = null;
            }
            return this.colorBuilder_;
        }

        @Override
        public boolean getEquipped() {
            return this.equipped_;
        }

        public Builder setEquipped(boolean bl) {
            this.equipped_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearEquipped() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.equipped_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public String getSuitName() {
            Object object = this.suitName_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.suitName_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getSuitNameBytes() {
            Object object = this.suitName_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.suitName_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setSuitName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.suitName_ = string;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearSuitName() {
            this.suitName_ = OverrideCharacterMessage.getDefaultInstance().getSuitName();
            this.bitField0_ &= 0xFFFFFFEF;
            this.onChanged();
            return this;
        }

        public Builder setSuitNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            OverrideCharacterMessage.checkByteStringIsUtf8(byteString);
            this.suitName_ = byteString;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterMessage$Builder_clone();
        }
    }
}

