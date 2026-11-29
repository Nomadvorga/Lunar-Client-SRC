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
import com.lunarclient.websocket.cosmetic.v2.OutfitTree;
import com.lunarclient.websocket.cosmetic.v2.OutfitTreeOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.SelectOutfitRequestOrBuilder;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class SelectOutfitRequest
extends GeneratedMessageV3
implements SelectOutfitRequestOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int OUTFIT_TREE_FIELD_NUMBER = 1;
    private OutfitTree outfitTree_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final SelectOutfitRequest DEFAULT_INSTANCE = new SelectOutfitRequest();
    private static final Parser<SelectOutfitRequest> PARSER = new AbstractParser<SelectOutfitRequest>(){

        @Override
        public SelectOutfitRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = SelectOutfitRequest.newBuilder();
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

    private SelectOutfitRequest(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private SelectOutfitRequest() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new SelectOutfitRequest();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_SelectOutfitRequest_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_SelectOutfitRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(SelectOutfitRequest.class, Builder.class);
    }

    @Override
    public boolean hasOutfitTree() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public OutfitTree getOutfitTree() {
        return this.outfitTree_ == null ? OutfitTree.getDefaultInstance() : this.outfitTree_;
    }

    @Override
    public OutfitTreeOrBuilder getOutfitTreeOrBuilder() {
        return this.outfitTree_ == null ? OutfitTree.getDefaultInstance() : this.outfitTree_;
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
            codedOutputStream.writeMessage(1, this.getOutfitTree());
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
            n += CodedOutputStream.computeMessageSize(1, this.getOutfitTree());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SelectOutfitRequest)) {
            return super.equals(object);
        }
        SelectOutfitRequest selectOutfitRequest = (SelectOutfitRequest)object;
        if (this.hasOutfitTree() != selectOutfitRequest.hasOutfitTree()) {
            return false;
        }
        if (this.hasOutfitTree() && !this.getOutfitTree().equals(selectOutfitRequest.getOutfitTree())) {
            return false;
        }
        return this.getUnknownFields().equals(selectOutfitRequest.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + SelectOutfitRequest.getDescriptor().hashCode();
        if (this.hasOutfitTree()) {
            n = 37 * n + 1;
            n = 53 * n + this.getOutfitTree().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static SelectOutfitRequest parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static SelectOutfitRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static SelectOutfitRequest parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static SelectOutfitRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static SelectOutfitRequest parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static SelectOutfitRequest parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static SelectOutfitRequest parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static SelectOutfitRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SelectOutfitRequest parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SelectOutfitRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SelectOutfitRequest parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static SelectOutfitRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return SelectOutfitRequest.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(SelectOutfitRequest selectOutfitRequest) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(selectOutfitRequest);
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

    public static SelectOutfitRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<SelectOutfitRequest> parser() {
        return PARSER;
    }

    public Parser<SelectOutfitRequest> getParserForType() {
        return PARSER;
    }

    @Override
    public SelectOutfitRequest getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements SelectOutfitRequestOrBuilder {
        private int bitField0_;
        private OutfitTree outfitTree_;
        private SingleFieldBuilderV3<OutfitTree, OutfitTree.Builder, OutfitTreeOrBuilder> outfitTreeBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_SelectOutfitRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_SelectOutfitRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(SelectOutfitRequest.class, Builder.class);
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
                this.getOutfitTreeFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.outfitTree_ = null;
            if (this.outfitTreeBuilder_ != null) {
                this.outfitTreeBuilder_.dispose();
                this.outfitTreeBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServiceProto.internal_static_lunarclient_websocket_cosmetic_v2_SelectOutfitRequest_descriptor;
        }

        @Override
        public SelectOutfitRequest getDefaultInstanceForType() {
            return SelectOutfitRequest.getDefaultInstance();
        }

        @Override
        public SelectOutfitRequest build() {
            SelectOutfitRequest selectOutfitRequest = this.buildPartial();
            if (!selectOutfitRequest.isInitialized()) {
                throw Builder.newUninitializedMessageException(selectOutfitRequest);
            }
            return selectOutfitRequest;
        }

        @Override
        public SelectOutfitRequest buildPartial() {
            SelectOutfitRequest selectOutfitRequest = new SelectOutfitRequest(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(selectOutfitRequest);
            }
            this.onBuilt();
            return selectOutfitRequest;
        }

        private void buildPartial0(SelectOutfitRequest selectOutfitRequest) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                selectOutfitRequest.outfitTree_ = this.outfitTreeBuilder_ == null ? this.outfitTree_ : this.outfitTreeBuilder_.build();
                n2 |= 1;
            }
            SelectOutfitRequest selectOutfitRequest2 = selectOutfitRequest;
            selectOutfitRequest2.bitField0_ = selectOutfitRequest2.bitField0_ | n2;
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
            if (message instanceof SelectOutfitRequest) {
                return this.mergeFrom((SelectOutfitRequest)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(SelectOutfitRequest selectOutfitRequest) {
            if (selectOutfitRequest == SelectOutfitRequest.getDefaultInstance()) {
                return this;
            }
            if (selectOutfitRequest.hasOutfitTree()) {
                this.mergeOutfitTree(selectOutfitRequest.getOutfitTree());
            }
            this.mergeUnknownFields(selectOutfitRequest.getUnknownFields());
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
                            codedInputStream.readMessage(this.getOutfitTreeFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasOutfitTree() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public OutfitTree getOutfitTree() {
            if (this.outfitTreeBuilder_ == null) {
                return this.outfitTree_ == null ? OutfitTree.getDefaultInstance() : this.outfitTree_;
            }
            return this.outfitTreeBuilder_.getMessage();
        }

        public Builder setOutfitTree(OutfitTree outfitTree) {
            if (this.outfitTreeBuilder_ == null) {
                if (outfitTree == null) {
                    throw new NullPointerException();
                }
                this.outfitTree_ = outfitTree;
            } else {
                this.outfitTreeBuilder_.setMessage(outfitTree);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setOutfitTree(OutfitTree.Builder builder) {
            if (this.outfitTreeBuilder_ == null) {
                this.outfitTree_ = builder.build();
            } else {
                this.outfitTreeBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeOutfitTree(OutfitTree outfitTree) {
            if (this.outfitTreeBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.outfitTree_ != null && this.outfitTree_ != OutfitTree.getDefaultInstance()) {
                    this.getOutfitTreeBuilder().mergeFrom(outfitTree);
                } else {
                    this.outfitTree_ = outfitTree;
                }
            } else {
                this.outfitTreeBuilder_.mergeFrom(outfitTree);
            }
            if (this.outfitTree_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearOutfitTree() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.outfitTree_ = null;
            if (this.outfitTreeBuilder_ != null) {
                this.outfitTreeBuilder_.dispose();
                this.outfitTreeBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public OutfitTree.Builder getOutfitTreeBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getOutfitTreeFieldBuilder().getBuilder();
        }

        @Override
        public OutfitTreeOrBuilder getOutfitTreeOrBuilder() {
            if (this.outfitTreeBuilder_ != null) {
                return this.outfitTreeBuilder_.getMessageOrBuilder();
            }
            return this.outfitTree_ == null ? OutfitTree.getDefaultInstance() : this.outfitTree_;
        }

        private SingleFieldBuilderV3<OutfitTree, OutfitTree.Builder, OutfitTreeOrBuilder> getOutfitTreeFieldBuilder() {
            if (this.outfitTreeBuilder_ == null) {
                this.outfitTreeBuilder_ = new SingleFieldBuilderV3(this.getOutfitTree(), this.getParentForChildren(), this.isClean());
                this.outfitTree_ = null;
            }
            return this.outfitTreeBuilder_;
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

