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
import com.lunarclient.websocket.cosmetic.v2.Outfit;
import com.lunarclient.websocket.cosmetic.v2.OutfitOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
import com.lunarclient.websocket.cosmetic.v2.UpdateOutfitRequestOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UpdateOutfitRequest
extends GeneratedMessageV3
implements UpdateOutfitRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int OUTFIT_FIELD_NUMBER = 1;
    private Outfit outfit_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final UpdateOutfitRequest DEFAULT_INSTANCE = new UpdateOutfitRequest();
    private static final Parser<UpdateOutfitRequest> PARSER = new AbstractParser<UpdateOutfitRequest>(){

        @Override
        public UpdateOutfitRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdateOutfitRequest.newBuilder();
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

    private UpdateOutfitRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UpdateOutfitRequest() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UpdateOutfitRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateOutfitRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateOutfitRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateOutfitRequest.class, Builder.class);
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getOutfit());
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
            n += CodedOutputStream.computeMessageSize(1, this.getOutfit());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UpdateOutfitRequest)) {
            return super.equals(object);
        }
        UpdateOutfitRequest updateOutfitRequest = (UpdateOutfitRequest)object;
        if (this.hasOutfit() != updateOutfitRequest.hasOutfit()) {
            return false;
        }
        if (this.hasOutfit() && !this.getOutfit().equals(updateOutfitRequest.getOutfit())) {
            return false;
        }
        return this.getUnknownFields().equals(updateOutfitRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UpdateOutfitRequest.getDescriptor().hashCode();
        if (this.hasOutfit()) {
            n = 37 * n + 1;
            n = 53 * n + this.getOutfit().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UpdateOutfitRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UpdateOutfitRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UpdateOutfitRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UpdateOutfitRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UpdateOutfitRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UpdateOutfitRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UpdateOutfitRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateOutfitRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateOutfitRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateOutfitRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateOutfitRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UpdateOutfitRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return UpdateOutfitRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(UpdateOutfitRequest updateOutfitRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(updateOutfitRequest);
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

    public static UpdateOutfitRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UpdateOutfitRequest> parser() {
        return PARSER;
    }

    public Parser<UpdateOutfitRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public UpdateOutfitRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UpdateOutfitRequestOrBuilder {
        private int bitField0_;
        private Outfit outfit_;
        private SingleFieldBuilderV3<Outfit, Outfit.Builder, OutfitOrBuilder> outfitBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateOutfitRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateOutfitRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateOutfitRequest.class, Builder.class);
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
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.outfit_ = null;
            if (this.outfitBuilder_ != null) {
                this.outfitBuilder_.dispose();
                this.outfitBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateOutfitRequest_descriptor;
        }

        @Override
        public UpdateOutfitRequest getDefaultInstanceForType() {
            return UpdateOutfitRequest.getDefaultInstance();
        }

        @Override
        public UpdateOutfitRequest build() {
            UpdateOutfitRequest updateOutfitRequest = this.buildPartial();
            if (!updateOutfitRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(updateOutfitRequest);
            }
            return updateOutfitRequest;
        }

        @Override
        public UpdateOutfitRequest buildPartial() {
            UpdateOutfitRequest updateOutfitRequest = new UpdateOutfitRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(updateOutfitRequest);
            }
            this.onBuilt();
            return updateOutfitRequest;
        }

        private void buildPartial0(UpdateOutfitRequest updateOutfitRequest) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                updateOutfitRequest.outfit_ = this.outfitBuilder_ == null ? this.outfit_ : this.outfitBuilder_.build();
                n2 |= 1;
            }
            UpdateOutfitRequest updateOutfitRequest2 = updateOutfitRequest;
            updateOutfitRequest2.bitField0_ = updateOutfitRequest2.bitField0_ | n2;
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
            if (message instanceof UpdateOutfitRequest) {
                return this.mergeFrom((UpdateOutfitRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UpdateOutfitRequest updateOutfitRequest) {
            if (updateOutfitRequest == UpdateOutfitRequest.getDefaultInstance()) {
                return this;
            }
            if (updateOutfitRequest.hasOutfit()) {
                this.mergeOutfit(updateOutfitRequest.getOutfit());
            }
            this.mergeUnknownFields(updateOutfitRequest.getUnknownFields());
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
                            codedInputStream.readMessage(this.getOutfitFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasOutfit() {
            return (this.bitField0_ & 1) != 0;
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
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setOutfit(Outfit.Builder builder) {
            if (this.outfitBuilder_ == null) {
                this.outfit_ = builder.build();
            } else {
                this.outfitBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeOutfit(Outfit outfit) {
            if (this.outfitBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.outfit_ != null && this.outfit_ != Outfit.getDefaultInstance()) {
                    this.getOutfitBuilder().mergeFrom(outfit);
                } else {
                    this.outfit_ = outfit;
                }
            } else {
                this.outfitBuilder_.mergeFrom(outfit);
            }
            if (this.outfit_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearOutfit() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.outfit_ = null;
            if (this.outfitBuilder_ != null) {
                this.outfitBuilder_.dispose();
                this.outfitBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Outfit.Builder getOutfitBuilder() {
            this.bitField0_ |= 1;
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

