/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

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
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int OUTFIT_ID_FIELD_NUMBER = 1;
    private Uuid outfitId_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final DeleteOutfitRequest DEFAULT_INSTANCE = new DeleteOutfitRequest();
    private static final Parser<DeleteOutfitRequest> PARSER = new AbstractParser<DeleteOutfitRequest>(){

        @Override
        public DeleteOutfitRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DeleteOutfitRequest.newBuilder();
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
    public Builder newBuilderForType() {
        return DeleteOutfitRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(DeleteOutfitRequest deleteOutfitRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(deleteOutfitRequest);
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
    public DeleteOutfitRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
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
        public Builder clear() {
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
        public DeleteOutfitRequest getDefaultInstanceForType() {
            return DeleteOutfitRequest.getDefaultInstance();
        }

        @Override
        public DeleteOutfitRequest build() {
            DeleteOutfitRequest deleteOutfitRequest = this.buildPartial();
            if (!deleteOutfitRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(deleteOutfitRequest);
            }
            return deleteOutfitRequest;
        }

        @Override
        public DeleteOutfitRequest buildPartial() {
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
            this.mergeUnknownFields(deleteOutfitRequest.getUnknownFields());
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

