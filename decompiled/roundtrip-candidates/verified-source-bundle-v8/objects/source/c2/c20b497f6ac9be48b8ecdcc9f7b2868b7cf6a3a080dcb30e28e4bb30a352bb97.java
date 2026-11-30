/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.paynow.v1;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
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
    private volatile Object checkoutToken_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final OpenPayNowEmbeddedCheckoutMessage DEFAULT_INSTANCE = new OpenPayNowEmbeddedCheckoutMessage();
    private static final Parser<OpenPayNowEmbeddedCheckoutMessage> PARSER = new AbstractParser<OpenPayNowEmbeddedCheckoutMessage>(){

        @Override
        public OpenPayNowEmbeddedCheckoutMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OpenPayNowEmbeddedCheckoutMessage.newBuilder();
            try {
                builder.mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.buildPartial());
            }
            return builder.buildPartial();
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
    public Builder newBuilderForType() {
        return OpenPayNowEmbeddedCheckoutMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(openPayNowEmbeddedCheckoutMessage);
    }

    @Override
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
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
    public OpenPayNowEmbeddedCheckoutMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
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
        public Builder clear() {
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
        public OpenPayNowEmbeddedCheckoutMessage getDefaultInstanceForType() {
            return OpenPayNowEmbeddedCheckoutMessage.getDefaultInstance();
        }

        @Override
        public OpenPayNowEmbeddedCheckoutMessage build() {
            OpenPayNowEmbeddedCheckoutMessage openPayNowEmbeddedCheckoutMessage = this.buildPartial();
            if (!openPayNowEmbeddedCheckoutMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(openPayNowEmbeddedCheckoutMessage);
            }
            return openPayNowEmbeddedCheckoutMessage;
        }

        @Override
        public OpenPayNowEmbeddedCheckoutMessage buildPartial() {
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
        public Builder clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder mergeFrom(Message message) {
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
            this.mergeUnknownFields(openPayNowEmbeddedCheckoutMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

