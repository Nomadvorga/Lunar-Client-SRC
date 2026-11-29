/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.transfer.v1;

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
import com.lunarclient.apollo.transfer.v1.SchemaProto;
import com.lunarclient.apollo.transfer.v1.TransferRequestOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class TransferRequest
extends GeneratedMessageV3
implements TransferRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private ByteString requestId_ = ByteString.EMPTY;
    public static final int SERVER_IP_FIELD_NUMBER = 2;
    volatile private Object serverIp_ = "";
    private byte memoizedIsInitialized = -1;
    private static final TransferRequest DEFAULT_INSTANCE = new TransferRequest();
    private static final Parser<TransferRequest> PARSER = new AbstractParser<TransferRequest>(){

        @Override
        public TransferRequest com_lunarclient_apollo_transfer_v1_TransferRequest_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = TransferRequest.newBuilder();
            try {
                builder.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_TransferRequest_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_TransferRequest_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_transfer_v1_TransferRequest_buildPartial());
            }
            return builder.com_lunarclient_apollo_transfer_v1_TransferRequest_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private TransferRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private TransferRequest() {
        super();
        this.requestId_ = ByteString.EMPTY;
        this.serverIp_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new TransferRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_TransferRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_TransferRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(TransferRequest.class, Builder.class);
    }

    @Override
    public ByteString getRequestId() {
        return this.requestId_;
    }

    @Override
    public String getServerIp() {
        Object object = this.serverIp_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.serverIp_ = string;
        return string;
    }

    @Override
    public ByteString getServerIpBytes() {
        Object object = this.serverIp_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.serverIp_ = byteString;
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
        if (!this.requestId_.isEmpty()) {
            codedOutputStream.writeBytes(1, this.requestId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.serverIp_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.serverIp_);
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
        if (!this.requestId_.isEmpty()) {
            n += CodedOutputStream.computeBytesSize(1, this.requestId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.serverIp_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.serverIp_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TransferRequest)) {
            return super.equals(object);
        }
        TransferRequest transferRequest = (TransferRequest)object;
        if (!this.getRequestId().equals(transferRequest.getRequestId())) {
            return false;
        }
        if (!this.getServerIp().equals(transferRequest.getServerIp())) {
            return false;
        }
        return this.getUnknownFields().equals(transferRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + TransferRequest.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getRequestId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getServerIp().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static TransferRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static TransferRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static TransferRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static TransferRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static TransferRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static TransferRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static TransferRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static TransferRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static TransferRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static TransferRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static TransferRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static TransferRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_newBuilderForType() {
        return TransferRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_toBuilder();
    }

    public static Builder newBuilder(TransferRequest transferRequest) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_toBuilder().mergeFrom(transferRequest);
    }

    @Override
    public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static TransferRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<TransferRequest> parser() {
        return PARSER;
    }

    public Parser<TransferRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public TransferRequest com_lunarclient_apollo_transfer_v1_TransferRequest_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_transfer_v1_TransferRequest_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_transfer_v1_TransferRequest_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements TransferRequestOrBuilder {
        private int bitField0_;
        private ByteString requestId_ = ByteString.EMPTY;
        private Object serverIp_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_TransferRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_TransferRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(TransferRequest.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.requestId_ = ByteString.EMPTY;
            this.serverIp_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_transfer_v1_TransferRequest_descriptor;
        }

        @Override
        public TransferRequest com_lunarclient_apollo_transfer_v1_TransferRequest_getDefaultInstanceForType() {
            return TransferRequest.getDefaultInstance();
        }

        @Override
        public TransferRequest com_lunarclient_apollo_transfer_v1_TransferRequest_build() {
            TransferRequest transferRequest = this.com_lunarclient_apollo_transfer_v1_TransferRequest_buildPartial();
            if (!transferRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(transferRequest);
            }
            return transferRequest;
        }

        @Override
        public TransferRequest com_lunarclient_apollo_transfer_v1_TransferRequest_buildPartial() {
            TransferRequest transferRequest = new TransferRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(transferRequest);
            }
            this.onBuilt();
            return transferRequest;
        }

        private void buildPartial0(TransferRequest transferRequest) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                transferRequest.requestId_ = this.requestId_;
            }
            if ((n & 2) != 0) {
                transferRequest.serverIp_ = this.serverIp_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(Message message) {
            if (message instanceof TransferRequest) {
                return this.mergeFrom((TransferRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(TransferRequest transferRequest) {
            if (transferRequest == TransferRequest.getDefaultInstance()) {
                return this;
            }
            if (transferRequest.getRequestId() != ByteString.EMPTY) {
                this.setRequestId(transferRequest.getRequestId());
            }
            if (!transferRequest.getServerIp().isEmpty()) {
                this.serverIp_ = transferRequest.serverIp_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeUnknownFields(transferRequest.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.requestId_ = codedInputStream.readBytes();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            this.serverIp_ = codedInputStream.readStringRequireUtf8();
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
        public ByteString getRequestId() {
            return this.requestId_;
        }

        public Builder setRequestId(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            this.requestId_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearRequestId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.requestId_ = TransferRequest.getDefaultInstance().getRequestId();
            this.onChanged();
            return this;
        }

        @Override
        public String getServerIp() {
            Object object = this.serverIp_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.serverIp_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getServerIpBytes() {
            Object object = this.serverIp_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.serverIp_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setServerIp(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.serverIp_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearServerIp() {
            this.serverIp_ = TransferRequest.getDefaultInstance().getServerIp();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setServerIpBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            TransferRequest.checkByteStringIsUtf8(byteString);
            this.serverIp_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_transfer_v1_TransferRequest$Builder_clone();
        }
    }
}

