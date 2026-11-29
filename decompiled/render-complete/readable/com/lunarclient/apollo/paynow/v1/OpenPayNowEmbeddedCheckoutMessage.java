/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.paynow.v1;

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
import com.lunarclient.apollo.paynow.v1.OpenPayNowEmbeddedCheckoutMessageOrBuilder;
import com.lunarclient.apollo.paynow.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OpenPayNowEmbeddedCheckoutMessage
extends GeneratedMessageV3
implements OpenPayNowEmbeddedCheckoutMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int CHECKOUT_TOKEN_FIELD_NUMBER = 1;
    volatile private Object checkoutToken_ = "";
    private byte memoizedIsInitialized = -1;
    private static final OpenPayNowEmbeddedCheckoutMessage DEFAULT_INSTANCE = new OpenPayNowEmbeddedCheckoutMessage();
    private static final Parser<OpenPayNowEmbeddedCheckoutMessage> PARSER = new AbstractParser<OpenPayNowEmbeddedCheckoutMessage>(){

        @Override
        public OpenPayNowEmbeddedCheckoutMessage com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OpenPayNowEmbeddedCheckoutMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OpenPayNowEmbeddedCheckoutMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OpenPayNowEmbeddedCheckoutMessage() {
        super();
        this.checkoutToken_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OpenPayNowEmbeddedCheckoutMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OpenPayNowEmbeddedCheckoutMessage.class, Builder.class);
    }

    @Override
    public String getCheckoutToken() {
        Object object = this.checkoutToken_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.checkoutToken_ = string;
        return string;
    }

    @Override
    public ByteString getCheckoutTokenBytes() {
        Object object = this.checkoutToken_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.checkoutToken_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.checkoutToken_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.checkoutToken_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.checkoutToken_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.checkoutToken_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OpenPayNowEmbeddedCheckoutMessage)) {
            return super.equals(object);
        }
        OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage = (OpenPayNowEmbeddedCheckoutMessage)object;
        if (!this.getCheckoutToken().equals(openPayNowEmbeddedCheckoutMessage.getCheckoutToken())) {
            return false;
        }
        return this.getUnknownFields().equals(openPayNowEmbeddedCheckoutMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OpenPayNowEmbeddedCheckoutMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getCheckoutToken().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OpenPayNowEmbeddedCheckoutMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_newBuilderForType() {
        return OpenPayNowEmbeddedCheckoutMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_toBuilder().mergeFrom(openPayNowEmbeddedCheckoutMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OpenPayNowEmbeddedCheckoutMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OpenPayNowEmbeddedCheckoutMessage> parser() {
        return PARSER;
    }

    public Parser<OpenPayNowEmbeddedCheckoutMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OpenPayNowEmbeddedCheckoutMessage com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OpenPayNowEmbeddedCheckoutMessageOrBuilder {
        private int bitField0_;
        private Object checkoutToken_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OpenPayNowEmbeddedCheckoutMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.checkoutToken_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_descriptor;
        }

        @Override
        public OpenPayNowEmbeddedCheckoutMessage com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_getDefaultInstanceForType() {
            return OpenPayNowEmbeddedCheckoutMessage.getDefaultInstance();
        }

        @Override
        public OpenPayNowEmbeddedCheckoutMessage com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_build() {
            OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage = this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_buildPartial();
            if (!openPayNowEmbeddedCheckoutMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(openPayNowEmbeddedCheckoutMessage);
            }
            return openPayNowEmbeddedCheckoutMessage;
        }

        @Override
        public OpenPayNowEmbeddedCheckoutMessage com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_buildPartial() {
            OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage = new OpenPayNowEmbeddedCheckoutMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(openPayNowEmbeddedCheckoutMessage);
            }
            this.onBuilt();
            return openPayNowEmbeddedCheckoutMessage;
        }

        private void buildPartial0(OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                openPayNowEmbeddedCheckoutMessage.checkoutToken_ = this.checkoutToken_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OpenPayNowEmbeddedCheckoutMessage) {
                return this.mergeFrom((OpenPayNowEmbeddedCheckoutMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage) {
            if (openPayNowEmbeddedCheckoutMessage == OpenPayNowEmbeddedCheckoutMessage.getDefaultInstance()) {
                return this;
            }
            if (!openPayNowEmbeddedCheckoutMessage.getCheckoutToken().isEmpty()) {
                this.checkoutToken_ = openPayNowEmbeddedCheckoutMessage.checkoutToken_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeUnknownFields(openPayNowEmbeddedCheckoutMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.checkoutToken_ = codedInputStream.readStringRequireUtf8();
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
        public String getCheckoutToken() {
            Object object = this.checkoutToken_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.checkoutToken_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getCheckoutTokenBytes() {
            Object object = this.checkoutToken_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.checkoutToken_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setCheckoutToken(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.checkoutToken_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearCheckoutToken() {
            this.checkoutToken_ = OpenPayNowEmbeddedCheckoutMessage.getDefaultInstance().getCheckoutToken();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setCheckoutTokenBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            OpenPayNowEmbeddedCheckoutMessage.checkByteStringIsUtf8(byteString);
            this.checkoutToken_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_paynow_v1_OpenPayNowEmbeddedCheckoutMessage$Builder_clone();
        }
    }
}

