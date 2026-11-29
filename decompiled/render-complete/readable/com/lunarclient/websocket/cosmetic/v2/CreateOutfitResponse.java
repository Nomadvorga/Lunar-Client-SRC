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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.cosmetic.v2.CreateOutfitResponseOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.Outfit;
import com.lunarclient.websocket.cosmetic.v2.OutfitOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class CreateOutfitResponse
extends GeneratedMessageV3
implements CreateOutfitResponseOrBuilder {
    final private static long serialVersionUID = 0L;
    private int bitField0_;
    final public static int STATUS_FIELD_NUMBER = 1;
    private int status_ = 0;
    final public static int OUTFIT_FIELD_NUMBER = 2;
    private Outfit outfit_;
    private byte memoizedIsInitialized = -1;
    final private static CreateOutfitResponse DEFAULT_INSTANCE = new CreateOutfitResponse();
    final private static Parser<CreateOutfitResponse> PARSER = new AbstractParser<CreateOutfitResponse>(){

        @Override
        public CreateOutfitResponse com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = CreateOutfitResponse.newBuilder();
            try {
                builder.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_buildPartial());
            }
            return builder.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private CreateOutfitResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private CreateOutfitResponse() {
        super();
        this.status_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new CreateOutfitResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(CreateOutfitResponse.class, Builder.class);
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
    public boolean hasOutfit() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Outfit getOutfit() {
        return this.outfit_ == null ? Outfit.getDefaultInstance() : this.outfit_;
    }

    @Override
    public OutfitOrBuilder getOutfitOrBuilder() {
        return this.outfit_ == null ? Outfit.getDefaultInstance() : this.outfit_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getOutfit());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getOutfit());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CreateOutfitResponse)) {
            return super.equals(object);
        }
        CreateOutfitResponse createOutfitResponse = (CreateOutfitResponse)object;
        if (this.status_ != createOutfitResponse.status_) {
            return false;
        }
        if (this.hasOutfit() != createOutfitResponse.hasOutfit()) {
            return false;
        }
        if (this.hasOutfit() && !this.getOutfit().equals(createOutfitResponse.getOutfit())) {
            return false;
        }
        return this.getUnknownFields().equals(createOutfitResponse.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + CreateOutfitResponse.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.status_;
        if (this.hasOutfit()) {
            n = 37 * n + 2;
            n = 53 * n + this.getOutfit().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static CreateOutfitResponse parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static CreateOutfitResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CreateOutfitResponse parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static CreateOutfitResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static CreateOutfitResponse parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static CreateOutfitResponse parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static CreateOutfitResponse parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static CreateOutfitResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CreateOutfitResponse parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CreateOutfitResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CreateOutfitResponse parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CreateOutfitResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_newBuilderForType() {
        return CreateOutfitResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(CreateOutfitResponse createOutfitResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_toBuilder().mergeFrom(createOutfitResponse);
    }

    @Override
    public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static CreateOutfitResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<CreateOutfitResponse> parser() {
        return PARSER;
    }

    public Parser<CreateOutfitResponse> getParserForType() {
        return PARSER;
    }

    @Override
    public CreateOutfitResponse com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements CreateOutfitResponseOrBuilder {
        private int bitField0_;
        private int status_ = 0;
        private Outfit outfit_;
        private SingleFieldBuilderV3<Outfit, Outfit.Builder, OutfitOrBuilder> outfitBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(CreateOutfitResponse.class, Builder.class);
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
                this.getOutfitFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.status_ = 0;
            this.outfit_ = null;
            if (this.outfitBuilder_ != null) {
                this.outfitBuilder_.dispose();
                this.outfitBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_descriptor;
        }

        @Override
        public CreateOutfitResponse com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_getDefaultInstanceForType() {
            return CreateOutfitResponse.getDefaultInstance();
        }

        @Override
        public CreateOutfitResponse com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_build() {
            CreateOutfitResponse createOutfitResponse = this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_buildPartial();
            if (!createOutfitResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(createOutfitResponse);
            }
            return createOutfitResponse;
        }

        @Override
        public CreateOutfitResponse com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_buildPartial() {
            CreateOutfitResponse createOutfitResponse = new CreateOutfitResponse(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(createOutfitResponse);
            }
            this.onBuilt();
            return createOutfitResponse;
        }

        private void buildPartial0(CreateOutfitResponse createOutfitResponse) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                createOutfitResponse.status_ = this.status_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                createOutfitResponse.outfit_ = this.outfitBuilder_ == null ? this.outfit_ : this.outfitBuilder_.build();
                n2 |= 1;
            }
            CreateOutfitResponse createOutfitResponse2 = createOutfitResponse;
            createOutfitResponse2.bitField0_ = createOutfitResponse2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(Message message) {
            if (message instanceof CreateOutfitResponse) {
                return this.mergeFrom((CreateOutfitResponse)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CreateOutfitResponse createOutfitResponse) {
            if (createOutfitResponse == CreateOutfitResponse.getDefaultInstance()) {
                return this;
            }
            if (createOutfitResponse.status_ != 0) {
                this.setStatusValue(createOutfitResponse.getStatusValue());
            }
            if (createOutfitResponse.hasOutfit()) {
                this.mergeOutfit(createOutfitResponse.getOutfit());
            }
            this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeUnknownFields(createOutfitResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.status_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getOutfitFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasOutfit() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Outfit getOutfit() {
            if (this.outfitBuilder_ == null) {
                return this.outfit_ == null ? Outfit.getDefaultInstance() : this.outfit_;
            }
            return this.outfitBuilder_.getMessage();
        }

        public Builder setOutfit(Outfit outfit) {
            if (this.outfitBuilder_ == null) {
                if (outfit == null) {
                    throw new NullPointerException();
                }
                this.outfit_ = outfit;
            } else {
                this.outfitBuilder_.setMessage(outfit);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setOutfit(Outfit.Builder builder) {
            if (this.outfitBuilder_ == null) {
                this.outfit_ = builder.com_lunarclient_websocket_cosmetic_v2_Outfit_build();
            } else {
                this.outfitBuilder_.setMessage(builder.com_lunarclient_websocket_cosmetic_v2_Outfit_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeOutfit(Outfit outfit) {
            if (this.outfitBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.outfit_ != null && this.outfit_ != Outfit.getDefaultInstance()) {
                    this.getOutfitBuilder().mergeFrom(outfit);
                } else {
                    this.outfit_ = outfit;
                }
            } else {
                this.outfitBuilder_.mergeFrom(outfit);
            }
            if (this.outfit_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearOutfit() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.outfit_ = null;
            if (this.outfitBuilder_ != null) {
                this.outfitBuilder_.dispose();
                this.outfitBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Outfit.Builder getOutfitBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getOutfitFieldBuilder().getBuilder();
        }

        @Override
        public OutfitOrBuilder getOutfitOrBuilder() {
            if (this.outfitBuilder_ != null) {
                return this.outfitBuilder_.getMessageOrBuilder();
            }
            return this.outfit_ == null ? Outfit.getDefaultInstance() : this.outfit_;
        }

        private SingleFieldBuilderV3<Outfit, Outfit.Builder, OutfitOrBuilder> getOutfitFieldBuilder() {
            if (this.outfitBuilder_ == null) {
                this.outfitBuilder_ = new SingleFieldBuilderV3(this.getOutfit(), this.getParentForChildren(), this.isClean());
                this.outfit_ = null;
            }
            return this.outfitBuilder_;
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Builder_clone();
        }
    }

    public static enum Status implements ProtocolMessageEnum
    {
        STATUS_UNSPECIFIED(0),
        STATUS_OK(1),
        STATUS_OUTFIT_LIMIT_REACHED(2),
        UNRECOGNIZED(-1);

        final public static int STATUS_UNSPECIFIED_VALUE = 0;
        final public static int STATUS_OK_VALUE = 1;
        final public static int STATUS_OUTFIT_LIMIT_REACHED_VALUE = 2;
        final private static Internal.EnumLiteMap<Status> internalValueMap;
        final private static Status[] VALUES;
        final private int value;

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
                    return STATUS_OUTFIT_LIMIT_REACHED;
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
            return CreateOutfitResponse.getDescriptor().getEnumTypes().get(0);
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
                public Status com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Status_findValueByNumber(int n) {
                    return Status.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_websocket_cosmetic_v2_CreateOutfitResponse$Status_findValueByNumber(n);
                }
            };
            VALUES = Status.values();
        }
    }
}

