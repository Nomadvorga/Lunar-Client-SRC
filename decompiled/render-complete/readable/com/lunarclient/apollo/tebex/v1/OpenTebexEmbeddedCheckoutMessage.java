/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.tebex.v1;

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
import com.lunarclient.apollo.tebex.v1.OpenTebexEmbeddedCheckoutMessageOrBuilder;
import com.lunarclient.apollo.tebex.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OpenTebexEmbeddedCheckoutMessage
extends GeneratedMessageV3
implements OpenTebexEmbeddedCheckoutMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int BASKET_IDENT_FIELD_NUMBER = 1;
    volatile private Object basketIdent_ = "";
    public static final int LOCALE_FIELD_NUMBER = 2;
    volatile private Object locale_ = "";
    private byte memoizedIsInitialized = -1;
    private static final OpenTebexEmbeddedCheckoutMessage DEFAULT_INSTANCE = new OpenTebexEmbeddedCheckoutMessage();
    private static final Parser<OpenTebexEmbeddedCheckoutMessage> PARSER = new AbstractParser<OpenTebexEmbeddedCheckoutMessage>(){

        @Override
        public OpenTebexEmbeddedCheckoutMessage com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OpenTebexEmbeddedCheckoutMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OpenTebexEmbeddedCheckoutMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OpenTebexEmbeddedCheckoutMessage() {
        super();
        this.basketIdent_ = "";
        this.locale_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OpenTebexEmbeddedCheckoutMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OpenTebexEmbeddedCheckoutMessage.class, Builder.class);
    }

    @Override
    public String getBasketIdent() {
        Object object = this.basketIdent_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.basketIdent_ = string;
        return string;
    }

    @Override
    public ByteString getBasketIdentBytes() {
        Object object = this.basketIdent_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.basketIdent_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getLocale() {
        Object object = this.locale_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.locale_ = string;
        return string;
    }

    @Override
    public ByteString getLocaleBytes() {
        Object object = this.locale_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.locale_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.basketIdent_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.basketIdent_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.locale_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.locale_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.basketIdent_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.basketIdent_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.locale_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.locale_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OpenTebexEmbeddedCheckoutMessage)) {
            return super.equals(object);
        }
        OpenTebexEmbeddedCheckoutMessage openTebexEmbeddedCheckoutMessage = (OpenTebexEmbeddedCheckoutMessage)object;
        if (!this.getBasketIdent().equals(openTebexEmbeddedCheckoutMessage.getBasketIdent())) {
            return false;
        }
        if (!this.getLocale().equals(openTebexEmbeddedCheckoutMessage.getLocale())) {
            return false;
        }
        return this.getUnknownFields().equals(openTebexEmbeddedCheckoutMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OpenTebexEmbeddedCheckoutMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getBasketIdent().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getLocale().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OpenTebexEmbeddedCheckoutMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_newBuilderForType() {
        return OpenTebexEmbeddedCheckoutMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OpenTebexEmbeddedCheckoutMessage openTebexEmbeddedCheckoutMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_toBuilder().mergeFrom(openTebexEmbeddedCheckoutMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OpenTebexEmbeddedCheckoutMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OpenTebexEmbeddedCheckoutMessage> parser() {
        return PARSER;
    }

    public Parser<OpenTebexEmbeddedCheckoutMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OpenTebexEmbeddedCheckoutMessage com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OpenTebexEmbeddedCheckoutMessageOrBuilder {
        private int bitField0_;
        private Object basketIdent_ = "";
        private Object locale_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OpenTebexEmbeddedCheckoutMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.basketIdent_ = "";
            this.locale_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_descriptor;
        }

        @Override
        public OpenTebexEmbeddedCheckoutMessage com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_getDefaultInstanceForType() {
            return OpenTebexEmbeddedCheckoutMessage.getDefaultInstance();
        }

        @Override
        public OpenTebexEmbeddedCheckoutMessage com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_build() {
            OpenTebexEmbeddedCheckoutMessage openTebexEmbeddedCheckoutMessage = this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_buildPartial();
            if (!openTebexEmbeddedCheckoutMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(openTebexEmbeddedCheckoutMessage);
            }
            return openTebexEmbeddedCheckoutMessage;
        }

        @Override
        public OpenTebexEmbeddedCheckoutMessage com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_buildPartial() {
            OpenTebexEmbeddedCheckoutMessage openTebexEmbeddedCheckoutMessage = new OpenTebexEmbeddedCheckoutMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(openTebexEmbeddedCheckoutMessage);
            }
            this.onBuilt();
            return openTebexEmbeddedCheckoutMessage;
        }

        private void buildPartial0(OpenTebexEmbeddedCheckoutMessage openTebexEmbeddedCheckoutMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                openTebexEmbeddedCheckoutMessage.basketIdent_ = this.basketIdent_;
            }
            if ((n & 2) != 0) {
                openTebexEmbeddedCheckoutMessage.locale_ = this.locale_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OpenTebexEmbeddedCheckoutMessage) {
                return this.mergeFrom((OpenTebexEmbeddedCheckoutMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OpenTebexEmbeddedCheckoutMessage openTebexEmbeddedCheckoutMessage) {
            if (openTebexEmbeddedCheckoutMessage == OpenTebexEmbeddedCheckoutMessage.getDefaultInstance()) {
                return this;
            }
            if (!openTebexEmbeddedCheckoutMessage.getBasketIdent().isEmpty()) {
                this.basketIdent_ = openTebexEmbeddedCheckoutMessage.basketIdent_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!openTebexEmbeddedCheckoutMessage.getLocale().isEmpty()) {
                this.locale_ = openTebexEmbeddedCheckoutMessage.locale_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeUnknownFields(openTebexEmbeddedCheckoutMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 10: {
                            this.basketIdent_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            this.locale_ = codedInputStream.readStringRequireUtf8();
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
        public String getBasketIdent() {
            Object object = this.basketIdent_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.basketIdent_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getBasketIdentBytes() {
            Object object = this.basketIdent_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.basketIdent_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setBasketIdent(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.basketIdent_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearBasketIdent() {
            this.basketIdent_ = OpenTebexEmbeddedCheckoutMessage.getDefaultInstance().getBasketIdent();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setBasketIdentBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            OpenTebexEmbeddedCheckoutMessage.checkByteStringIsUtf8(byteString);
            this.basketIdent_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public String getLocale() {
            Object object = this.locale_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.locale_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getLocaleBytes() {
            Object object = this.locale_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.locale_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setLocale(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.locale_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearLocale() {
            this.locale_ = OpenTebexEmbeddedCheckoutMessage.getDefaultInstance().getLocale();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setLocaleBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            OpenTebexEmbeddedCheckoutMessage.checkByteStringIsUtf8(byteString);
            this.locale_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_tebex_v1_OpenTebexEmbeddedCheckoutMessage$Builder_clone();
        }
    }
}

