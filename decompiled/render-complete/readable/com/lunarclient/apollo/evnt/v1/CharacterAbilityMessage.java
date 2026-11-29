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
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.evnt.v1.CharacterAbilityMessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterProto;
import com.lunarclient.apollo.evnt.v1.CharacterType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class CharacterAbilityMessage
extends GeneratedMessageV3
implements CharacterAbilityMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int CHARACTER_TYPE_FIELD_NUMBER = 1;
    private int characterType_ = 0;
    public static final int ABILITIES_ADVENTURE_FIELD_NUMBER = 2;
    private LazyStringArrayList abilitiesAdventure_ = LazyStringArrayList.emptyList();
    private byte memoizedIsInitialized = -1;
    private static final CharacterAbilityMessage DEFAULT_INSTANCE = new CharacterAbilityMessage();
    private static final Parser<CharacterAbilityMessage> PARSER = new AbstractParser<CharacterAbilityMessage>(){

        @Override
        public CharacterAbilityMessage com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = CharacterAbilityMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private CharacterAbilityMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private CharacterAbilityMessage() {
        super();
        this.characterType_ = 0;
        this.abilitiesAdventure_ = LazyStringArrayList.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new CharacterAbilityMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(CharacterAbilityMessage.class, Builder.class);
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

    public ProtocolStringList com_google_protobuf_ProtocolStringList_getAbilitiesAdventureList() {
        return this.abilitiesAdventure_;
    }

    @Override
    public int getAbilitiesAdventureCount() {
        return this.abilitiesAdventure_.size();
    }

    @Override
    public String getAbilitiesAdventure(int n) {
        return this.abilitiesAdventure_.get(n);
    }

    @Override
    public ByteString getAbilitiesAdventureBytes(int n) {
        return this.abilitiesAdventure_.getByteString(n);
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
        for (int i = 0; i < this.abilitiesAdventure_.size(); ++i) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.abilitiesAdventure_.getRaw(i));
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
        int n2 = 0;
        for (int i = 0; i < this.abilitiesAdventure_.size(); ++i) {
            n2 += CharacterAbilityMessage.computeStringSizeNoTag(this.abilitiesAdventure_.getRaw(i));
        }
        n += n2;
        n += 1 * this.com_google_protobuf_ProtocolStringList_getAbilitiesAdventureList().size();
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CharacterAbilityMessage)) {
            return super.equals(object);
        }
        CharacterAbilityMessage characterAbilityMessage = (CharacterAbilityMessage)object;
        if (this.characterType_ != characterAbilityMessage.characterType_) {
            return false;
        }
        if (!this.com_google_protobuf_ProtocolStringList_getAbilitiesAdventureList().equals(characterAbilityMessage.com_google_protobuf_ProtocolStringList_getAbilitiesAdventureList())) {
            return false;
        }
        return this.getUnknownFields().equals(characterAbilityMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + CharacterAbilityMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.characterType_;
        if (this.getAbilitiesAdventureCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.com_google_protobuf_ProtocolStringList_getAbilitiesAdventureList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static CharacterAbilityMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static CharacterAbilityMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CharacterAbilityMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static CharacterAbilityMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static CharacterAbilityMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static CharacterAbilityMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static CharacterAbilityMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static CharacterAbilityMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CharacterAbilityMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CharacterAbilityMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CharacterAbilityMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CharacterAbilityMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_newBuilderForType() {
        return CharacterAbilityMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(CharacterAbilityMessage characterAbilityMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_toBuilder().mergeFrom(characterAbilityMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static CharacterAbilityMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<CharacterAbilityMessage> parser() {
        return PARSER;
    }

    public Parser<CharacterAbilityMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public CharacterAbilityMessage com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_getDefaultInstanceForType();
    }

    public List java_util_List_getAbilitiesAdventureList() {
        return this.com_google_protobuf_ProtocolStringList_getAbilitiesAdventureList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements CharacterAbilityMessageOrBuilder {
        private int bitField0_;
        private int characterType_ = 0;
        private LazyStringArrayList abilitiesAdventure_ = LazyStringArrayList.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(CharacterAbilityMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.characterType_ = 0;
            this.abilitiesAdventure_ = LazyStringArrayList.emptyList();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_descriptor;
        }

        @Override
        public CharacterAbilityMessage com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_getDefaultInstanceForType() {
            return CharacterAbilityMessage.getDefaultInstance();
        }

        @Override
        public CharacterAbilityMessage com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build() {
            CharacterAbilityMessage characterAbilityMessage = this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_buildPartial();
            if (!characterAbilityMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(characterAbilityMessage);
            }
            return characterAbilityMessage;
        }

        @Override
        public CharacterAbilityMessage com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_buildPartial() {
            CharacterAbilityMessage characterAbilityMessage = new CharacterAbilityMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(characterAbilityMessage);
            }
            this.onBuilt();
            return characterAbilityMessage;
        }

        private void buildPartial0(CharacterAbilityMessage characterAbilityMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                characterAbilityMessage.characterType_ = this.characterType_;
            }
            if ((n & 2) != 0) {
                this.abilitiesAdventure_.makeImmutable();
                characterAbilityMessage.abilitiesAdventure_ = this.abilitiesAdventure_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(Message message) {
            if (message instanceof CharacterAbilityMessage) {
                return this.mergeFrom((CharacterAbilityMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CharacterAbilityMessage characterAbilityMessage) {
            if (characterAbilityMessage == CharacterAbilityMessage.getDefaultInstance()) {
                return this;
            }
            if (characterAbilityMessage.characterType_ != 0) {
                this.setCharacterTypeValue(characterAbilityMessage.getCharacterTypeValue());
            }
            if (!characterAbilityMessage.abilitiesAdventure_.isEmpty()) {
                if (this.abilitiesAdventure_.isEmpty()) {
                    this.abilitiesAdventure_ = characterAbilityMessage.abilitiesAdventure_;
                    this.bitField0_ |= 2;
                } else {
                    this.ensureAbilitiesAdventureIsMutable();
                    this.abilitiesAdventure_.addAll(characterAbilityMessage.abilitiesAdventure_);
                }
                this.onChanged();
            }
            this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeUnknownFields(characterAbilityMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 8: {
                            this.characterType_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            String string = codedInputStream.readStringRequireUtf8();
                            this.ensureAbilitiesAdventureIsMutable();
                            this.abilitiesAdventure_.add(string);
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

        private void ensureAbilitiesAdventureIsMutable() {
            if (!this.abilitiesAdventure_.isModifiable()) {
                this.abilitiesAdventure_ = new LazyStringArrayList(this.abilitiesAdventure_);
            }
            this.bitField0_ |= 2;
        }

        public ProtocolStringList com_google_protobuf_ProtocolStringList_getAbilitiesAdventureList() {
            this.abilitiesAdventure_.makeImmutable();
            return this.abilitiesAdventure_;
        }

        @Override
        public int getAbilitiesAdventureCount() {
            return this.abilitiesAdventure_.size();
        }

        @Override
        public String getAbilitiesAdventure(int n) {
            return this.abilitiesAdventure_.get(n);
        }

        @Override
        public ByteString getAbilitiesAdventureBytes(int n) {
            return this.abilitiesAdventure_.getByteString(n);
        }

        public Builder setAbilitiesAdventure(int n, String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureAbilitiesAdventureIsMutable();
            this.abilitiesAdventure_.set(n, string);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addAbilitiesAdventure(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureAbilitiesAdventureIsMutable();
            this.abilitiesAdventure_.add(string);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addAllAbilitiesAdventure(Iterable<String> iterable) {
            this.ensureAbilitiesAdventureIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.abilitiesAdventure_);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearAbilitiesAdventure() {
            this.abilitiesAdventure_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder addAbilitiesAdventureBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            CharacterAbilityMessage.checkByteStringIsUtf8(byteString);
            this.ensureAbilitiesAdventureIsMutable();
            this.abilitiesAdventure_.add(byteString);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage$Builder_clone();
        }

        public List java_util_List_getAbilitiesAdventureList() {
            return this.com_google_protobuf_ProtocolStringList_getAbilitiesAdventureList();
        }
    }
}

