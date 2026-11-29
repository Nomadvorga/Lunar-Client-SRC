/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.chat.v1;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.chat.v1.DisplayLiveChatMessageMessageOrBuilder;
import com.lunarclient.apollo.chat.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayLiveChatMessageMessage
extends GeneratedMessageV3
implements DisplayLiveChatMessageMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int MESSAGE_ID_FIELD_NUMBER = 1;
    private int messageId_ = 0;
    public static final int ADVENTURE_JSON_LINES_FIELD_NUMBER = 2;
    volatile private Object adventureJsonLines_ = "";
    private byte memoizedIsInitialized = -1;
    private static final DisplayLiveChatMessageMessage DEFAULT_INSTANCE = new DisplayLiveChatMessageMessage();
    private static final Parser<DisplayLiveChatMessageMessage> PARSER = new AbstractParser<DisplayLiveChatMessageMessage>(){

        @Override
        public DisplayLiveChatMessageMessage com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayLiveChatMessageMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayLiveChatMessageMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayLiveChatMessageMessage() {
        super();
        this.adventureJsonLines_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayLiveChatMessageMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayLiveChatMessageMessage.class, Builder.class);
    }

    @Override
    public int getMessageId() {
        return this.messageId_;
    }

    @Override
    public String getAdventureJsonLines() {
        Object object = this.adventureJsonLines_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.adventureJsonLines_ = string;
        return string;
    }

    @Override
    public ByteString getAdventureJsonLinesBytes() {
        Object object = this.adventureJsonLines_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.adventureJsonLines_ = byteString;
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
        if (this.messageId_ != 0) {
            codedOutputStream.writeInt32(1, this.messageId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.adventureJsonLines_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.adventureJsonLines_);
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
        if (this.messageId_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.messageId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.adventureJsonLines_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.adventureJsonLines_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayLiveChatMessageMessage)) {
            return super.equals(object);
        }
        DisplayLiveChatMessageMessage displayLiveChatMessageMessage = (DisplayLiveChatMessageMessage)object;
        if (this.getMessageId() != displayLiveChatMessageMessage.getMessageId()) {
            return false;
        }
        if (!this.getAdventureJsonLines().equals(displayLiveChatMessageMessage.getAdventureJsonLines())) {
            return false;
        }
        return this.getUnknownFields().equals(displayLiveChatMessageMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayLiveChatMessageMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getMessageId();
        n = 37 * n + 2;
        n = 53 * n + this.getAdventureJsonLines().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayLiveChatMessageMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayLiveChatMessageMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayLiveChatMessageMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayLiveChatMessageMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayLiveChatMessageMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayLiveChatMessageMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayLiveChatMessageMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayLiveChatMessageMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayLiveChatMessageMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayLiveChatMessageMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayLiveChatMessageMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayLiveChatMessageMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_newBuilderForType() {
        return DisplayLiveChatMessageMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayLiveChatMessageMessage displayLiveChatMessageMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_toBuilder().mergeFrom(displayLiveChatMessageMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayLiveChatMessageMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayLiveChatMessageMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayLiveChatMessageMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayLiveChatMessageMessage com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayLiveChatMessageMessageOrBuilder {
        private int bitField0_;
        private int messageId_;
        private Object adventureJsonLines_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayLiveChatMessageMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.messageId_ = 0;
            this.adventureJsonLines_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_descriptor;
        }

        @Override
        public DisplayLiveChatMessageMessage com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_getDefaultInstanceForType() {
            return DisplayLiveChatMessageMessage.getDefaultInstance();
        }

        @Override
        public DisplayLiveChatMessageMessage com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_build() {
            DisplayLiveChatMessageMessage displayLiveChatMessageMessage = this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_buildPartial();
            if (!displayLiveChatMessageMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayLiveChatMessageMessage);
            }
            return displayLiveChatMessageMessage;
        }

        @Override
        public DisplayLiveChatMessageMessage com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_buildPartial() {
            DisplayLiveChatMessageMessage displayLiveChatMessageMessage = new DisplayLiveChatMessageMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayLiveChatMessageMessage);
            }
            this.onBuilt();
            return displayLiveChatMessageMessage;
        }

        private void buildPartial0(DisplayLiveChatMessageMessage displayLiveChatMessageMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayLiveChatMessageMessage.messageId_ = this.messageId_;
            }
            if ((n & 2) != 0) {
                displayLiveChatMessageMessage.adventureJsonLines_ = this.adventureJsonLines_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayLiveChatMessageMessage) {
                return this.mergeFrom((DisplayLiveChatMessageMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayLiveChatMessageMessage displayLiveChatMessageMessage) {
            if (displayLiveChatMessageMessage == DisplayLiveChatMessageMessage.getDefaultInstance()) {
                return this;
            }
            if (displayLiveChatMessageMessage.getMessageId() != 0) {
                this.setMessageId(displayLiveChatMessageMessage.getMessageId());
            }
            if (!displayLiveChatMessageMessage.getAdventureJsonLines().isEmpty()) {
                this.adventureJsonLines_ = displayLiveChatMessageMessage.adventureJsonLines_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeUnknownFields(displayLiveChatMessageMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.messageId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            this.adventureJsonLines_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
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
        public int getMessageId() {
            return this.messageId_;
        }

        public Builder setMessageId(int n) {
            this.messageId_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearMessageId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.messageId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public String getAdventureJsonLines() {
            Object object = this.adventureJsonLines_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.adventureJsonLines_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getAdventureJsonLinesBytes() {
            Object object = this.adventureJsonLines_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.adventureJsonLines_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setAdventureJsonLines(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.adventureJsonLines_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearAdventureJsonLines() {
            this.adventureJsonLines_ = DisplayLiveChatMessageMessage.getDefaultInstance().getAdventureJsonLines();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setAdventureJsonLinesBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayLiveChatMessageMessage.checkByteStringIsUtf8(byteString);
            this.adventureJsonLines_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage$Builder_clone();
        }
    }
}

