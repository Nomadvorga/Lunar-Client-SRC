/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.DeleteOutfitRequestOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DeleteOutfitRequest
extends GeneratedMessageV3
implements DeleteOutfitRequestOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int OUTFIT_ID_FIELD_NUMBER = 1;
    private Uuid outfitId_;
    private byte memoizedIsInitialized = -1;
    final private static DeleteOutfitRequest DEFAULT_INSTANCE = new DeleteOutfitRequest();
    final private static Parser<DeleteOutfitRequest> PARSER = new AbstractParser<DeleteOutfitRequest>(){

        @Override
        public DeleteOutfitRequest com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DeleteOutfitRequest.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DeleteOutfitRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DeleteOutfitRequest() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DeleteOutfitRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DeleteOutfitRequest.class, Builder.class);
    }

    @Override
    public boolean hasOutfitId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getOutfitId() {
        return this.outfitId_ == null ? Uuid.getDefaultInstance() : this.outfitId_;
    }

    @Override
    public UuidOrBuilder getOutfitIdOrBuilder() {
        return this.outfitId_ == null ? Uuid.getDefaultInstance() : this.outfitId_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getOutfitId());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(1, this.getOutfitId());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DeleteOutfitRequest)) {
            return super.equals(object);
        }
        DeleteOutfitRequest deleteOutfitRequest = (DeleteOutfitRequest)object;
        if (this.hasOutfitId() != deleteOutfitRequest.hasOutfitId()) {
            return false;
        }
        if (this.hasOutfitId() && !this.getOutfitId().equals(deleteOutfitRequest.getOutfitId())) {
            return false;
        }
        return this.getUnknownFields().equals(deleteOutfitRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DeleteOutfitRequest.getDescriptor().hashCode();
        if (this.hasOutfitId()) {
            n = 37 * n + 1;
            n = 53 * n + this.getOutfitId().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DeleteOutfitRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DeleteOutfitRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DeleteOutfitRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DeleteOutfitRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DeleteOutfitRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DeleteOutfitRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DeleteOutfitRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DeleteOutfitRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DeleteOutfitRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DeleteOutfitRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DeleteOutfitRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DeleteOutfitRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_newBuilderForType() {
        return DeleteOutfitRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_toBuilder();
    }

    public static Builder newBuilder(DeleteOutfitRequest deleteOutfitRequest) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_toBuilder().mergeFrom(deleteOutfitRequest);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DeleteOutfitRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DeleteOutfitRequest> parser() {
        return PARSER;
    }

    public Parser<DeleteOutfitRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public DeleteOutfitRequest com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DeleteOutfitRequestOrBuilder {
        private int bitField0_;
        private Uuid outfitId_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> outfitIdBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DeleteOutfitRequest.class, Builder.class);
        }

        private Builder() {
            super();
            this.maybeForceBuilderInitialization();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (alwaysUseFieldBuilders) {
                this.getOutfitIdFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.outfitId_ = null;
            if (this.outfitIdBuilder_ != null) {
                this.outfitIdBuilder_.dispose();
                this.outfitIdBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_descriptor;
        }

        @Override
        public DeleteOutfitRequest com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_getDefaultInstanceForType() {
            return DeleteOutfitRequest.getDefaultInstance();
        }

        @Override
        public DeleteOutfitRequest com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_build() {
            DeleteOutfitRequest deleteOutfitRequest = this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_buildPartial();
            if (!deleteOutfitRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(deleteOutfitRequest);
            }
            return deleteOutfitRequest;
        }

        @Override
        public DeleteOutfitRequest com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_buildPartial() {
            DeleteOutfitRequest deleteOutfitRequest = new DeleteOutfitRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(deleteOutfitRequest);
            }
            this.onBuilt();
            return deleteOutfitRequest;
        }

        private void buildPartial0(DeleteOutfitRequest deleteOutfitRequest) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                deleteOutfitRequest.outfitId_ = this.outfitIdBuilder_ == null ? this.outfitId_ : this.outfitIdBuilder_.build();
                n2 |= 1;
            }
            DeleteOutfitRequest deleteOutfitRequest2 = deleteOutfitRequest;
            deleteOutfitRequest2.bitField0_ = deleteOutfitRequest2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(Message message) {
            if (message instanceof DeleteOutfitRequest) {
                return this.mergeFrom((DeleteOutfitRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DeleteOutfitRequest deleteOutfitRequest) {
            if (deleteOutfitRequest == DeleteOutfitRequest.getDefaultInstance()) {
                return this;
            }
            if (deleteOutfitRequest.hasOutfitId()) {
                this.mergeOutfitId(deleteOutfitRequest.getOutfitId());
            }
            this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeUnknownFields(deleteOutfitRequest.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getOutfitIdFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasOutfitId() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getOutfitId() {
            if (this.outfitIdBuilder_ == null) {
                return this.outfitId_ == null ? Uuid.getDefaultInstance() : this.outfitId_;
            }
            return this.outfitIdBuilder_.getMessage();
        }

        public Builder setOutfitId(Uuid uuid) {
            if (this.outfitIdBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.outfitId_ = uuid;
            } else {
                this.outfitIdBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setOutfitId(Uuid.Builder builder) {
            if (this.outfitIdBuilder_ == null) {
                this.outfitId_ = builder.build();
            } else {
                this.outfitIdBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeOutfitId(Uuid uuid) {
            if (this.outfitIdBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.outfitId_ != null && this.outfitId_ != Uuid.getDefaultInstance()) {
                    this.getOutfitIdBuilder().mergeFrom(uuid);
                } else {
                    this.outfitId_ = uuid;
                }
            } else {
                this.outfitIdBuilder_.mergeFrom(uuid);
            }
            if (this.outfitId_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearOutfitId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.outfitId_ = null;
            if (this.outfitIdBuilder_ != null) {
                this.outfitIdBuilder_.dispose();
                this.outfitIdBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getOutfitIdBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getOutfitIdFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getOutfitIdOrBuilder() {
            if (this.outfitIdBuilder_ != null) {
                return this.outfitIdBuilder_.getMessageOrBuilder();
            }
            return this.outfitId_ == null ? Uuid.getDefaultInstance() : this.outfitId_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getOutfitIdFieldBuilder() {
            if (this.outfitIdBuilder_ == null) {
                this.outfitIdBuilder_ = new SingleFieldBuilderV3(this.getOutfitId(), this.getParentForChildren(), this.isClean());
                this.outfitId_ = null;
            }
            return this.outfitIdBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_DeleteOutfitRequest$Builder_clone();
        }
    }
}

