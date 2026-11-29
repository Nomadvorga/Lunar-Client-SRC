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
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
import com.lunarclient.websocket.cosmetic.v2.UpdateLunarPlusColorRequestOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UpdateLunarPlusColorRequest
extends GeneratedMessageV3
implements UpdateLunarPlusColorRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLUS_COLOR_FIELD_NUMBER = 3;
    private Color plusColor_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final UpdateLunarPlusColorRequest DEFAULT_INSTANCE = new UpdateLunarPlusColorRequest();
    private static final Parser<UpdateLunarPlusColorRequest> PARSER = new AbstractParser<UpdateLunarPlusColorRequest>(){

        @Override
        public UpdateLunarPlusColorRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdateLunarPlusColorRequest.newBuilder();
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

    private UpdateLunarPlusColorRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UpdateLunarPlusColorRequest() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UpdateLunarPlusColorRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateLunarPlusColorRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateLunarPlusColorRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateLunarPlusColorRequest.class, Builder.class);
    }

    @Override
    public boolean hasPlusColor() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Color getPlusColor() {
        return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
    }

    @Override
    public ColorOrBuilder getPlusColorOrBuilder() {
        return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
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
            codedOutputStream.writeMessage(3, this.getPlusColor());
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
            n += CodedOutputStream.computeMessageSize(3, this.getPlusColor());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UpdateLunarPlusColorRequest)) {
            return super.equals(object);
        }
        UpdateLunarPlusColorRequest updateLunarPlusColorRequest = (UpdateLunarPlusColorRequest)object;
        if (this.hasPlusColor() != updateLunarPlusColorRequest.hasPlusColor()) {
            return false;
        }
        if (this.hasPlusColor() && !this.getPlusColor().equals(updateLunarPlusColorRequest.getPlusColor())) {
            return false;
        }
        return this.getUnknownFields().equals(updateLunarPlusColorRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UpdateLunarPlusColorRequest.getDescriptor().hashCode();
        if (this.hasPlusColor()) {
            n = 37 * n + 3;
            n = 53 * n + this.getPlusColor().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UpdateLunarPlusColorRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UpdateLunarPlusColorRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UpdateLunarPlusColorRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UpdateLunarPlusColorRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UpdateLunarPlusColorRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UpdateLunarPlusColorRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UpdateLunarPlusColorRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateLunarPlusColorRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateLunarPlusColorRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateLunarPlusColorRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateLunarPlusColorRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UpdateLunarPlusColorRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return UpdateLunarPlusColorRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(UpdateLunarPlusColorRequest updateLunarPlusColorRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(updateLunarPlusColorRequest);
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

    public static UpdateLunarPlusColorRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UpdateLunarPlusColorRequest> parser() {
        return PARSER;
    }

    public Parser<UpdateLunarPlusColorRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public UpdateLunarPlusColorRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UpdateLunarPlusColorRequestOrBuilder {
        private int bitField0_;
        private Color plusColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> plusColorBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateLunarPlusColorRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateLunarPlusColorRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateLunarPlusColorRequest.class, Builder.class);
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
                this.getPlusColorFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.plusColor_ = null;
            if (this.plusColorBuilder_ != null) {
                this.plusColorBuilder_.dispose();
                this.plusColorBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_UpdateLunarPlusColorRequest_descriptor;
        }

        @Override
        public UpdateLunarPlusColorRequest getDefaultInstanceForType() {
            return UpdateLunarPlusColorRequest.getDefaultInstance();
        }

        @Override
        public UpdateLunarPlusColorRequest build() {
            UpdateLunarPlusColorRequest updateLunarPlusColorRequest = this.buildPartial();
            if (!updateLunarPlusColorRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(updateLunarPlusColorRequest);
            }
            return updateLunarPlusColorRequest;
        }

        @Override
        public UpdateLunarPlusColorRequest buildPartial() {
            UpdateLunarPlusColorRequest updateLunarPlusColorRequest = new UpdateLunarPlusColorRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(updateLunarPlusColorRequest);
            }
            this.onBuilt();
            return updateLunarPlusColorRequest;
        }

        private void buildPartial0(UpdateLunarPlusColorRequest updateLunarPlusColorRequest) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                updateLunarPlusColorRequest.plusColor_ = this.plusColorBuilder_ == null ? this.plusColor_ : this.plusColorBuilder_.build();
                n2 |= 1;
            }
            UpdateLunarPlusColorRequest updateLunarPlusColorRequest2 = updateLunarPlusColorRequest;
            updateLunarPlusColorRequest2.bitField0_ = updateLunarPlusColorRequest2.bitField0_ | n2;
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
            if (message instanceof UpdateLunarPlusColorRequest) {
                return this.mergeFrom((UpdateLunarPlusColorRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UpdateLunarPlusColorRequest updateLunarPlusColorRequest) {
            if (updateLunarPlusColorRequest == UpdateLunarPlusColorRequest.getDefaultInstance()) {
                return this;
            }
            if (updateLunarPlusColorRequest.hasPlusColor()) {
                this.mergePlusColor(updateLunarPlusColorRequest.getPlusColor());
            }
            this.mergeUnknownFields(updateLunarPlusColorRequest.getUnknownFields());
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
                        case 26: {
                            codedInputStream.readMessage(this.getPlusColorFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasPlusColor() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Color getPlusColor() {
            if (this.plusColorBuilder_ == null) {
                return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
            }
            return this.plusColorBuilder_.getMessage();
        }

        public Builder setPlusColor(Color color) {
            if (this.plusColorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.plusColor_ = color;
            } else {
                this.plusColorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPlusColor(Color.Builder builder) {
            if (this.plusColorBuilder_ == null) {
                this.plusColor_ = builder.build();
            } else {
                this.plusColorBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePlusColor(Color color) {
            if (this.plusColorBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.plusColor_ != null && this.plusColor_ != Color.getDefaultInstance()) {
                    this.getPlusColorBuilder().mergeFrom(color);
                } else {
                    this.plusColor_ = color;
                }
            } else {
                this.plusColorBuilder_.mergeFrom(color);
            }
            if (this.plusColor_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlusColor() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.plusColor_ = null;
            if (this.plusColorBuilder_ != null) {
                this.plusColorBuilder_.dispose();
                this.plusColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getPlusColorBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getPlusColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getPlusColorOrBuilder() {
            if (this.plusColorBuilder_ != null) {
                return this.plusColorBuilder_.getMessageOrBuilder();
            }
            return this.plusColor_ == null ? Color.getDefaultInstance() : this.plusColor_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getPlusColorFieldBuilder() {
            if (this.plusColorBuilder_ == null) {
                this.plusColorBuilder_ = new SingleFieldBuilderV3(this.getPlusColor(), this.getParentForChildren(), this.isClean());
                this.plusColor_ = null;
            }
            return this.plusColorBuilder_;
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

