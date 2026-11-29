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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.evnt.v1.GuiProto;
import com.lunarclient.apollo.evnt.v1.GuiType;
import com.lunarclient.apollo.evnt.v1.OpenGuiMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OpenGuiMessage
extends GeneratedMessageV3
implements OpenGuiMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int GUI_TYPE_FIELD_NUMBER = 1;
    private int guiType_ = 0;
    private byte memoizedIsInitialized = -1;
    private static final OpenGuiMessage DEFAULT_INSTANCE = new OpenGuiMessage();
    private static final Parser<OpenGuiMessage> PARSER = new AbstractParser<OpenGuiMessage>(){

        @Override
        public OpenGuiMessage com_lunarclient_apollo_evnt_v1_OpenGuiMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OpenGuiMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OpenGuiMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OpenGuiMessage() {
        super();
        this.guiType_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OpenGuiMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return GuiProto.internal_static_lunarclient_apollo_evnt_v1_OpenGuiMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return GuiProto.internal_static_lunarclient_apollo_evnt_v1_OpenGuiMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OpenGuiMessage.class, Builder.class);
    }

    @Override
    public int getGuiTypeValue() {
        return this.guiType_;
    }

    @Override
    public GuiType getGuiType() {
        GuiType guiType = GuiType.forNumber(this.guiType_);
        return guiType == null ? GuiType.UNRECOGNIZED : guiType;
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
        if (this.guiType_ != GuiType.GUI_TYPE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.guiType_);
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
        if (this.guiType_ != GuiType.GUI_TYPE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.guiType_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OpenGuiMessage)) {
            return super.equals(object);
        }
        OpenGuiMessage openGuiMessage = (OpenGuiMessage)object;
        if (this.guiType_ != openGuiMessage.guiType_) {
            return false;
        }
        return this.getUnknownFields().equals(openGuiMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OpenGuiMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.guiType_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OpenGuiMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OpenGuiMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OpenGuiMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OpenGuiMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OpenGuiMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OpenGuiMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OpenGuiMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OpenGuiMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OpenGuiMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OpenGuiMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OpenGuiMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OpenGuiMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_newBuilderForType() {
        return OpenGuiMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OpenGuiMessage openGuiMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_toBuilder().mergeFrom(openGuiMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OpenGuiMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OpenGuiMessage> parser() {
        return PARSER;
    }

    public Parser<OpenGuiMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OpenGuiMessage com_lunarclient_apollo_evnt_v1_OpenGuiMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OpenGuiMessageOrBuilder {
        private int bitField0_;
        private int guiType_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return GuiProto.internal_static_lunarclient_apollo_evnt_v1_OpenGuiMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return GuiProto.internal_static_lunarclient_apollo_evnt_v1_OpenGuiMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OpenGuiMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.guiType_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return GuiProto.internal_static_lunarclient_apollo_evnt_v1_OpenGuiMessage_descriptor;
        }

        @Override
        public OpenGuiMessage com_lunarclient_apollo_evnt_v1_OpenGuiMessage_getDefaultInstanceForType() {
            return OpenGuiMessage.getDefaultInstance();
        }

        @Override
        public OpenGuiMessage com_lunarclient_apollo_evnt_v1_OpenGuiMessage_build() {
            OpenGuiMessage openGuiMessage = this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_buildPartial();
            if (!openGuiMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(openGuiMessage);
            }
            return openGuiMessage;
        }

        @Override
        public OpenGuiMessage com_lunarclient_apollo_evnt_v1_OpenGuiMessage_buildPartial() {
            OpenGuiMessage openGuiMessage = new OpenGuiMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(openGuiMessage);
            }
            this.onBuilt();
            return openGuiMessage;
        }

        private void buildPartial0(OpenGuiMessage openGuiMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                openGuiMessage.guiType_ = this.guiType_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OpenGuiMessage) {
                return this.mergeFrom((OpenGuiMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OpenGuiMessage openGuiMessage) {
            if (openGuiMessage == OpenGuiMessage.getDefaultInstance()) {
                return this;
            }
            if (openGuiMessage.guiType_ != 0) {
                this.setGuiTypeValue(openGuiMessage.getGuiTypeValue());
            }
            this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeUnknownFields(openGuiMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.guiType_ = codedInputStream.readEnum();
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
        public int getGuiTypeValue() {
            return this.guiType_;
        }

        public Builder setGuiTypeValue(int n) {
            this.guiType_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public GuiType getGuiType() {
            GuiType guiType = GuiType.forNumber(this.guiType_);
            return guiType == null ? GuiType.UNRECOGNIZED : guiType;
        }

        public Builder setGuiType(GuiType guiType) {
            if (guiType == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.guiType_ = guiType.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearGuiType() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.guiType_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_OpenGuiMessage$Builder_clone();
        }
    }
}

