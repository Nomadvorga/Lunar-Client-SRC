/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.emote.v1.ServiceProto;
import com.lunarclient.websocket.emote.v1.UseEmoteResponseOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UseEmoteResponse
extends GeneratedMessageV3
implements UseEmoteResponseOrBuilder {
    private final static long serialVersionUID = 0L;
    public final static int STATUS_FIELD_NUMBER = 1;
    private int status_ = 0;
    public final static int EMOTE_ID_FIELD_NUMBER = 2;
    private int emoteId_ = 0;
    public final static int EMOTE_METADATA_FIELD_NUMBER = 3;
    private int emoteMetadata_ = 0;
    private byte memoizedIsInitialized = -1;
    private final static UseEmoteResponse DEFAULT_INSTANCE = new UseEmoteResponse();
    private final static Parser<UseEmoteResponse> PARSER = new AbstractParser<UseEmoteResponse>(){

        @Override
        public UseEmoteResponse com_lunarclient_websocket_emote_v1_UseEmoteResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UseEmoteResponse.newBuilder();
            try {
                builder.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmoteResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmoteResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_emote_v1_UseEmoteResponse_buildPartial());
            }
            return builder.com_lunarclient_websocket_emote_v1_UseEmoteResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UseEmoteResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UseEmoteResponse() {
        super();
        this.status_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UseEmoteResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(UseEmoteResponse.class, Builder.class);
    }

    @Override
    public int getStatusValue() {
        return this.status_;
    }

    @Override
    public Status getStatus() {
        Status status = Status.forNumber(this.status_);
        return status == null ? Status.UNRECOGNIZED : status;
    }

    @Override
    public int getEmoteId() {
        return this.emoteId_;
    }

    @Override
    public int getEmoteMetadata() {
        return this.emoteMetadata_;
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
        if (this.status_ != Status.STATUS_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.status_);
        }
        if (this.emoteId_ != 0) {
            codedOutputStream.writeInt32(2, this.emoteId_);
        }
        if (this.emoteMetadata_ != 0) {
            codedOutputStream.writeInt32(3, this.emoteMetadata_);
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
        if (this.status_ != Status.STATUS_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.status_);
        }
        if (this.emoteId_ != 0) {
            n += CodedOutputStream.computeInt32Size(2, this.emoteId_);
        }
        if (this.emoteMetadata_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.emoteMetadata_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UseEmoteResponse)) {
            return super.equals(object);
        }
        UseEmoteResponse useEmoteResponse = (UseEmoteResponse)object;
        if (this.status_ != useEmoteResponse.status_) {
            return false;
        }
        if (this.getEmoteId() != useEmoteResponse.getEmoteId()) {
            return false;
        }
        if (this.getEmoteMetadata() != useEmoteResponse.getEmoteMetadata()) {
            return false;
        }
        return this.getUnknownFields().equals(useEmoteResponse.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UseEmoteResponse.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.status_;
        n = 37 * n + 2;
        n = 53 * n + this.getEmoteId();
        n = 37 * n + 3;
        n = 53 * n + this.getEmoteMetadata();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UseEmoteResponse parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UseEmoteResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UseEmoteResponse parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UseEmoteResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UseEmoteResponse parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UseEmoteResponse parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UseEmoteResponse parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UseEmoteResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UseEmoteResponse parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UseEmoteResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UseEmoteResponse parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UseEmoteResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_newBuilderForType() {
        return UseEmoteResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(UseEmoteResponse useEmoteResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_toBuilder().mergeFrom(useEmoteResponse);
    }

    @Override
    public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UseEmoteResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UseEmoteResponse> parser() {
        return PARSER;
    }

    public Parser<UseEmoteResponse> getParserForType() {
        return PARSER;
    }

    @Override
    public UseEmoteResponse com_lunarclient_websocket_emote_v1_UseEmoteResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UseEmoteResponseOrBuilder {
        private int bitField0_;
        private int status_ = 0;
        private int emoteId_;
        private int emoteMetadata_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(UseEmoteResponse.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.status_ = 0;
            this.emoteId_ = 0;
            this.emoteMetadata_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_emote_v1_UseEmoteResponse_descriptor;
        }

        @Override
        public UseEmoteResponse com_lunarclient_websocket_emote_v1_UseEmoteResponse_getDefaultInstanceForType() {
            return UseEmoteResponse.getDefaultInstance();
        }

        @Override
        public UseEmoteResponse com_lunarclient_websocket_emote_v1_UseEmoteResponse_build() {
            UseEmoteResponse useEmoteResponse = this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_buildPartial();
            if (!useEmoteResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(useEmoteResponse);
            }
            return useEmoteResponse;
        }

        @Override
        public UseEmoteResponse com_lunarclient_websocket_emote_v1_UseEmoteResponse_buildPartial() {
            UseEmoteResponse useEmoteResponse = new UseEmoteResponse(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(useEmoteResponse);
            }
            this.onBuilt();
            return useEmoteResponse;
        }

        private void buildPartial0(UseEmoteResponse useEmoteResponse) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                useEmoteResponse.status_ = this.status_;
            }
            if ((n & 2) != 0) {
                useEmoteResponse.emoteId_ = this.emoteId_;
            }
            if ((n & 4) != 0) {
                useEmoteResponse.emoteMetadata_ = this.emoteMetadata_;
            }
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(Message message) {
            if (message instanceof UseEmoteResponse) {
                return this.mergeFrom((UseEmoteResponse)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UseEmoteResponse useEmoteResponse) {
            if (useEmoteResponse == UseEmoteResponse.getDefaultInstance()) {
                return this;
            }
            if (useEmoteResponse.status_ != 0) {
                this.setStatusValue(useEmoteResponse.getStatusValue());
            }
            if (useEmoteResponse.getEmoteId() != 0) {
                this.setEmoteId(useEmoteResponse.getEmoteId());
            }
            if (useEmoteResponse.getEmoteMetadata() != 0) {
                this.setEmoteMetadata(useEmoteResponse.getEmoteMetadata());
            }
            this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeUnknownFields(useEmoteResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block11: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block11;
                        }
                        case 8: {
                            this.status_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            this.emoteId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 24: {
                            this.emoteMetadata_ = codedInputStream.readInt32();
                            this.bitField0_ |= 4;
                            continue block11;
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
        public int getStatusValue() {
            return this.status_;
        }

        public Builder setStatusValue(int n) {
            this.status_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public Status getStatus() {
            Status status = Status.forNumber(this.status_);
            return status == null ? Status.UNRECOGNIZED : status;
        }

        public Builder setStatus(Status status) {
            if (status == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.status_ = status.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearStatus() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.status_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getEmoteId() {
            return this.emoteId_;
        }

        public Builder setEmoteId(int n) {
            this.emoteId_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteId() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.emoteId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getEmoteMetadata() {
            return this.emoteMetadata_;
        }

        public Builder setEmoteMetadata(int n) {
            this.emoteMetadata_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearEmoteMetadata() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.emoteMetadata_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Builder_clone();
        }
    }

    public static enum Status implements ProtocolMessageEnum
    {
        STATUS_UNSPECIFIED(0),
        STATUS_OK(1),
        STATUS_EMOTE_NOT_OWNED(2),
        STATUS_ILLEGAL_SOUNDTRACK(3),
        STATUS_RATE_LIMITED(4),
        UNRECOGNIZED(-1);

        public final static int STATUS_UNSPECIFIED_VALUE = 0;
        public final static int STATUS_OK_VALUE = 1;
        public final static int STATUS_EMOTE_NOT_OWNED_VALUE = 2;
        public final static int STATUS_ILLEGAL_SOUNDTRACK_VALUE = 3;
        public final static int STATUS_RATE_LIMITED_VALUE = 4;
        private final static Internal.EnumLiteMap<Status> internalValueMap;
        private final static Status[] VALUES;
        private final int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Status valueOf(int n) {
            return Status.forNumber(n);
        }

        public static Status forNumber(int n) {
            switch (n) {
                case 0: {
                    return STATUS_UNSPECIFIED;
                }
                case 1: {
                    return STATUS_OK;
                }
                case 2: {
                    return STATUS_EMOTE_NOT_OWNED;
                }
                case 3: {
                    return STATUS_ILLEGAL_SOUNDTRACK;
                }
                case 4: {
                    return STATUS_RATE_LIMITED;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<Status> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return Status.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return Status.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return UseEmoteResponse.getDescriptor().getEnumTypes().get(0);
        }

        public static Status valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != Status.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private Status(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<Status>(){

                @Override
                public Status com_lunarclient_websocket_emote_v1_UseEmoteResponse$Status_findValueByNumber(int n) {
                    return Status.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_websocket_emote_v1_UseEmoteResponse$Status_findValueByNumber(n);
                }
            };
            VALUES = Status.values();
        }
    }
}

