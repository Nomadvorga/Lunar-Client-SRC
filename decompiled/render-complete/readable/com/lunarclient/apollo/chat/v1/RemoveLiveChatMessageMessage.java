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
import com.lunarclient.apollo.chat.v1.RemoveLiveChatMessageMessageOrBuilder;
import com.lunarclient.apollo.chat.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RemoveLiveChatMessageMessage
extends GeneratedMessageV3
implements RemoveLiveChatMessageMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int MESSAGE_ID_FIELD_NUMBER = 1;
    private int messageId_ = 0;
    private byte memoizedIsInitialized = -1;
    private static final RemoveLiveChatMessageMessage DEFAULT_INSTANCE = new RemoveLiveChatMessageMessage();
    private static final Parser<RemoveLiveChatMessageMessage> PARSER = new AbstractParser<RemoveLiveChatMessageMessage>(){

        @Override
        public RemoveLiveChatMessageMessage com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RemoveLiveChatMessageMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private RemoveLiveChatMessageMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RemoveLiveChatMessageMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RemoveLiveChatMessageMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoveLiveChatMessageMessage.class, Builder.class);
    }

    @Override
    public int getMessageId() {
        return this.messageId_;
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
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RemoveLiveChatMessageMessage)) {
            return super.equals(object);
        }
        RemoveLiveChatMessageMessage removeLiveChatMessageMessage = (RemoveLiveChatMessageMessage)object;
        if (this.getMessageId() != removeLiveChatMessageMessage.getMessageId()) {
            return false;
        }
        return this.getUnknownFields().equals(removeLiveChatMessageMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RemoveLiveChatMessageMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getMessageId();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RemoveLiveChatMessageMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RemoveLiveChatMessageMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RemoveLiveChatMessageMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RemoveLiveChatMessageMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RemoveLiveChatMessageMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RemoveLiveChatMessageMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RemoveLiveChatMessageMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RemoveLiveChatMessageMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemoveLiveChatMessageMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RemoveLiveChatMessageMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemoveLiveChatMessageMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RemoveLiveChatMessageMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_newBuilderForType() {
        return RemoveLiveChatMessageMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(RemoveLiveChatMessageMessage removeLiveChatMessageMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_toBuilder().mergeFrom(removeLiveChatMessageMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static RemoveLiveChatMessageMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RemoveLiveChatMessageMessage> parser() {
        return PARSER;
    }

    public Parser<RemoveLiveChatMessageMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public RemoveLiveChatMessageMessage com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RemoveLiveChatMessageMessageOrBuilder {
        private int bitField0_;
        private int messageId_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoveLiveChatMessageMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.messageId_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_descriptor;
        }

        @Override
        public RemoveLiveChatMessageMessage com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_getDefaultInstanceForType() {
            return RemoveLiveChatMessageMessage.getDefaultInstance();
        }

        @Override
        public RemoveLiveChatMessageMessage com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_build() {
            RemoveLiveChatMessageMessage removeLiveChatMessageMessage = this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_buildPartial();
            if (!removeLiveChatMessageMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(removeLiveChatMessageMessage);
            }
            return removeLiveChatMessageMessage;
        }

        @Override
        public RemoveLiveChatMessageMessage com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_buildPartial() {
            RemoveLiveChatMessageMessage removeLiveChatMessageMessage = new RemoveLiveChatMessageMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(removeLiveChatMessageMessage);
            }
            this.onBuilt();
            return removeLiveChatMessageMessage;
        }

        private void buildPartial0(RemoveLiveChatMessageMessage removeLiveChatMessageMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                removeLiveChatMessageMessage.messageId_ = this.messageId_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(Message message) {
            if (message instanceof RemoveLiveChatMessageMessage) {
                return this.mergeFrom((RemoveLiveChatMessageMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RemoveLiveChatMessageMessage removeLiveChatMessageMessage) {
            if (removeLiveChatMessageMessage == RemoveLiveChatMessageMessage.getDefaultInstance()) {
                return this;
            }
            if (removeLiveChatMessageMessage.getMessageId() != 0) {
                this.setMessageId(removeLiveChatMessageMessage.getMessageId());
            }
            this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeUnknownFields(removeLiveChatMessageMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 8: {
                            this.messageId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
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
        public final Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage$Builder_clone();
        }
    }
}

