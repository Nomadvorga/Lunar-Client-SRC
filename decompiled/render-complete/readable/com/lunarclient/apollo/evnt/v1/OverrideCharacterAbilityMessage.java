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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.evnt.v1.CharacterAbilityMessage;
import com.lunarclient.apollo.evnt.v1.CharacterAbilityMessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.CharacterProto;
import com.lunarclient.apollo.evnt.v1.OverrideCharacterAbilityMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OverrideCharacterAbilityMessage
extends GeneratedMessageV3
implements OverrideCharacterAbilityMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int ABILITIES_FIELD_NUMBER = 1;
    private List<CharacterAbilityMessage> abilities_;
    private byte memoizedIsInitialized = -1;
    private static final OverrideCharacterAbilityMessage DEFAULT_INSTANCE = new OverrideCharacterAbilityMessage();
    private static final Parser<OverrideCharacterAbilityMessage> PARSER = new AbstractParser<OverrideCharacterAbilityMessage>(){

        @Override
        public OverrideCharacterAbilityMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideCharacterAbilityMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OverrideCharacterAbilityMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideCharacterAbilityMessage() {
        super();
        this.abilities_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideCharacterAbilityMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideCharacterAbilityMessage.class, Builder.class);
    }

    @Override
    public List<CharacterAbilityMessage> getAbilitiesList() {
        return this.abilities_;
    }

    @Override
    public List<? extends CharacterAbilityMessageOrBuilder> getAbilitiesOrBuilderList() {
        return this.abilities_;
    }

    @Override
    public int getAbilitiesCount() {
        return this.abilities_.size();
    }

    @Override
    public CharacterAbilityMessage getAbilities(int n) {
        return this.abilities_.get(n);
    }

    @Override
    public CharacterAbilityMessageOrBuilder getAbilitiesOrBuilder(int n) {
        return this.abilities_.get(n);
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
        for (int i = 0; i < this.abilities_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.abilities_.get(i));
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
        for (int i = 0; i < this.abilities_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.abilities_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideCharacterAbilityMessage)) {
            return super.equals(object);
        }
        OverrideCharacterAbilityMessage overrideCharacterAbilityMessage = (OverrideCharacterAbilityMessage)object;
        if (!this.getAbilitiesList().equals(overrideCharacterAbilityMessage.getAbilitiesList())) {
            return false;
        }
        return this.getUnknownFields().equals(overrideCharacterAbilityMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideCharacterAbilityMessage.getDescriptor().hashCode();
        if (this.getAbilitiesCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getAbilitiesList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideCharacterAbilityMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideCharacterAbilityMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideCharacterAbilityMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideCharacterAbilityMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideCharacterAbilityMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideCharacterAbilityMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideCharacterAbilityMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideCharacterAbilityMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideCharacterAbilityMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideCharacterAbilityMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideCharacterAbilityMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideCharacterAbilityMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_newBuilderForType() {
        return OverrideCharacterAbilityMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OverrideCharacterAbilityMessage overrideCharacterAbilityMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_toBuilder().mergeFrom(overrideCharacterAbilityMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OverrideCharacterAbilityMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideCharacterAbilityMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideCharacterAbilityMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideCharacterAbilityMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideCharacterAbilityMessageOrBuilder {
        private int bitField0_;
        private List<CharacterAbilityMessage> abilities_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<CharacterAbilityMessage, CharacterAbilityMessage.Builder, CharacterAbilityMessageOrBuilder> abilitiesBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideCharacterAbilityMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.abilitiesBuilder_ == null) {
                this.abilities_ = Collections.emptyList();
            } else {
                this.abilities_ = null;
                this.abilitiesBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CharacterProto.internal_static_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_descriptor;
        }

        @Override
        public OverrideCharacterAbilityMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_getDefaultInstanceForType() {
            return OverrideCharacterAbilityMessage.getDefaultInstance();
        }

        @Override
        public OverrideCharacterAbilityMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_build() {
            OverrideCharacterAbilityMessage overrideCharacterAbilityMessage = this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_buildPartial();
            if (!overrideCharacterAbilityMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideCharacterAbilityMessage);
            }
            return overrideCharacterAbilityMessage;
        }

        @Override
        public OverrideCharacterAbilityMessage com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_buildPartial() {
            OverrideCharacterAbilityMessage overrideCharacterAbilityMessage = new OverrideCharacterAbilityMessage(this);
            this.buildPartialRepeatedFields(overrideCharacterAbilityMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideCharacterAbilityMessage);
            }
            this.onBuilt();
            return overrideCharacterAbilityMessage;
        }

        private void buildPartialRepeatedFields(OverrideCharacterAbilityMessage overrideCharacterAbilityMessage) {
            if (this.abilitiesBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.abilities_ = Collections.unmodifiableList(this.abilities_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                overrideCharacterAbilityMessage.abilities_ = this.abilities_;
            } else {
                overrideCharacterAbilityMessage.abilities_ = this.abilitiesBuilder_.build();
            }
        }

        private void buildPartial0(OverrideCharacterAbilityMessage overrideCharacterAbilityMessage) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OverrideCharacterAbilityMessage) {
                return this.mergeFrom((OverrideCharacterAbilityMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideCharacterAbilityMessage overrideCharacterAbilityMessage) {
            if (overrideCharacterAbilityMessage == OverrideCharacterAbilityMessage.getDefaultInstance()) {
                return this;
            }
            if (this.abilitiesBuilder_ == null) {
                if (!overrideCharacterAbilityMessage.abilities_.isEmpty()) {
                    if (this.abilities_.isEmpty()) {
                        this.abilities_ = overrideCharacterAbilityMessage.abilities_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureAbilitiesIsMutable();
                        this.abilities_.addAll(overrideCharacterAbilityMessage.abilities_);
                    }
                    this.onChanged();
                }
            } else if (!overrideCharacterAbilityMessage.abilities_.isEmpty()) {
                if (this.abilitiesBuilder_.isEmpty()) {
                    this.abilitiesBuilder_.dispose();
                    this.abilitiesBuilder_ = null;
                    this.abilities_ = overrideCharacterAbilityMessage.abilities_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.abilitiesBuilder_ = alwaysUseFieldBuilders ? this.getAbilitiesFieldBuilder() : null;
                } else {
                    this.abilitiesBuilder_.addAllMessages(overrideCharacterAbilityMessage.abilities_);
                }
            }
            this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeUnknownFields(overrideCharacterAbilityMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block9: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block9;
                        }
                        case 10: {
                            CharacterAbilityMessage characterAbilityMessage = codedInputStream.readMessage(CharacterAbilityMessage.parser(), extensionRegistryLite);
                            if (this.abilitiesBuilder_ == null) {
                                this.ensureAbilitiesIsMutable();
                                this.abilities_.add(characterAbilityMessage);
                                continue block9;
                            }
                            this.abilitiesBuilder_.addMessage(characterAbilityMessage);
                            continue block9;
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

        private void ensureAbilitiesIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.abilities_ = new ArrayList<CharacterAbilityMessage>(this.abilities_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<CharacterAbilityMessage> getAbilitiesList() {
            if (this.abilitiesBuilder_ == null) {
                return Collections.unmodifiableList(this.abilities_);
            }
            return this.abilitiesBuilder_.getMessageList();
        }

        @Override
        public int getAbilitiesCount() {
            if (this.abilitiesBuilder_ == null) {
                return this.abilities_.size();
            }
            return this.abilitiesBuilder_.getCount();
        }

        @Override
        public CharacterAbilityMessage getAbilities(int n) {
            if (this.abilitiesBuilder_ == null) {
                return this.abilities_.get(n);
            }
            return this.abilitiesBuilder_.getMessage(n);
        }

        public Builder setAbilities(int n, CharacterAbilityMessage characterAbilityMessage) {
            if (this.abilitiesBuilder_ == null) {
                if (characterAbilityMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureAbilitiesIsMutable();
                this.abilities_.set(n, characterAbilityMessage);
                this.onChanged();
            } else {
                this.abilitiesBuilder_.setMessage(n, characterAbilityMessage);
            }
            return this;
        }

        public Builder setAbilities(int n, CharacterAbilityMessage.Builder builder) {
            if (this.abilitiesBuilder_ == null) {
                this.ensureAbilitiesIsMutable();
                this.abilities_.set(n, builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build());
                this.onChanged();
            } else {
                this.abilitiesBuilder_.setMessage(n, builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build());
            }
            return this;
        }

        public Builder addAbilities(CharacterAbilityMessage characterAbilityMessage) {
            if (this.abilitiesBuilder_ == null) {
                if (characterAbilityMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureAbilitiesIsMutable();
                this.abilities_.add(characterAbilityMessage);
                this.onChanged();
            } else {
                this.abilitiesBuilder_.addMessage(characterAbilityMessage);
            }
            return this;
        }

        public Builder addAbilities(int n, CharacterAbilityMessage characterAbilityMessage) {
            if (this.abilitiesBuilder_ == null) {
                if (characterAbilityMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureAbilitiesIsMutable();
                this.abilities_.add(n, characterAbilityMessage);
                this.onChanged();
            } else {
                this.abilitiesBuilder_.addMessage(n, characterAbilityMessage);
            }
            return this;
        }

        public Builder addAbilities(CharacterAbilityMessage.Builder builder) {
            if (this.abilitiesBuilder_ == null) {
                this.ensureAbilitiesIsMutable();
                this.abilities_.add(builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build());
                this.onChanged();
            } else {
                this.abilitiesBuilder_.addMessage(builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build());
            }
            return this;
        }

        public Builder addAbilities(int n, CharacterAbilityMessage.Builder builder) {
            if (this.abilitiesBuilder_ == null) {
                this.ensureAbilitiesIsMutable();
                this.abilities_.add(n, builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build());
                this.onChanged();
            } else {
                this.abilitiesBuilder_.addMessage(n, builder.com_lunarclient_apollo_evnt_v1_CharacterAbilityMessage_build());
            }
            return this;
        }

        public Builder addAllAbilities(Iterable<? extends CharacterAbilityMessage> iterable) {
            if (this.abilitiesBuilder_ == null) {
                this.ensureAbilitiesIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.abilities_);
                this.onChanged();
            } else {
                this.abilitiesBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearAbilities() {
            if (this.abilitiesBuilder_ == null) {
                this.abilities_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.abilitiesBuilder_.clear();
            }
            return this;
        }

        public Builder removeAbilities(int n) {
            if (this.abilitiesBuilder_ == null) {
                this.ensureAbilitiesIsMutable();
                this.abilities_.remove(n);
                this.onChanged();
            } else {
                this.abilitiesBuilder_.remove(n);
            }
            return this;
        }

        public CharacterAbilityMessage.Builder getAbilitiesBuilder(int n) {
            return this.getAbilitiesFieldBuilder().getBuilder(n);
        }

        @Override
        public CharacterAbilityMessageOrBuilder getAbilitiesOrBuilder(int n) {
            if (this.abilitiesBuilder_ == null) {
                return this.abilities_.get(n);
            }
            return this.abilitiesBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends CharacterAbilityMessageOrBuilder> getAbilitiesOrBuilderList() {
            if (this.abilitiesBuilder_ != null) {
                return this.abilitiesBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.abilities_);
        }

        public CharacterAbilityMessage.Builder addAbilitiesBuilder() {
            return this.getAbilitiesFieldBuilder().addBuilder(CharacterAbilityMessage.getDefaultInstance());
        }

        public CharacterAbilityMessage.Builder addAbilitiesBuilder(int n) {
            return this.getAbilitiesFieldBuilder().addBuilder(n, CharacterAbilityMessage.getDefaultInstance());
        }

        public List<CharacterAbilityMessage.Builder> getAbilitiesBuilderList() {
            return this.getAbilitiesFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<CharacterAbilityMessage, CharacterAbilityMessage.Builder, CharacterAbilityMessageOrBuilder> getAbilitiesFieldBuilder() {
            if (this.abilitiesBuilder_ == null) {
                this.abilitiesBuilder_ = new RepeatedFieldBuilderV3(this.abilities_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.abilities_ = null;
            }
            return this.abilitiesBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OverrideCharacterAbilityMessage$Builder_clone();
        }
    }
}

