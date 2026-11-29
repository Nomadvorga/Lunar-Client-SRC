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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.DimensionConditionOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DimensionCondition
extends GeneratedMessageV3
implements DimensionConditionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int DIMENSION_ID_FIELD_NUMBER = 1;
    private volatile Object dimensionId_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final DimensionCondition DEFAULT_INSTANCE = new DimensionCondition();
    private static final Parser<DimensionCondition> PARSER = new AbstractParser<DimensionCondition>(){

        @Override
        public DimensionCondition parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DimensionCondition.newBuilder();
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

    private DimensionCondition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DimensionCondition() {
        super();
        this.dimensionId_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DimensionCondition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_DimensionCondition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_DimensionCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(DimensionCondition.class, Builder.class);
    }

    @Override
    public String getDimensionId() {
        Object object = this.dimensionId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.dimensionId_ = string;
        return string;
    }

    @Override
    public ByteString getDimensionIdBytes() {
        Object object = this.dimensionId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.dimensionId_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.dimensionId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.dimensionId_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.dimensionId_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.dimensionId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DimensionCondition)) {
            return super.equals(object);
        }
        DimensionCondition dimensionCondition = (DimensionCondition)object;
        if (!this.getDimensionId().equals(dimensionCondition.getDimensionId())) {
            return false;
        }
        return this.getUnknownFields().equals(dimensionCondition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DimensionCondition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getDimensionId().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DimensionCondition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DimensionCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DimensionCondition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DimensionCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DimensionCondition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DimensionCondition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DimensionCondition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DimensionCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DimensionCondition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DimensionCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DimensionCondition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DimensionCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return DimensionCondition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(DimensionCondition dimensionCondition) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(dimensionCondition);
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

    public static DimensionCondition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DimensionCondition> parser() {
        return PARSER;
    }

    public Parser<DimensionCondition> getParserForType() {
        return PARSER;
    }

    @Override
    public DimensionCondition getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DimensionConditionOrBuilder {
        private int bitField0_;
        private Object dimensionId_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_DimensionCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_DimensionCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(DimensionCondition.class, Builder.class);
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
            this.dimensionId_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_DimensionCondition_descriptor;
        }

        @Override
        public DimensionCondition getDefaultInstanceForType() {
            return DimensionCondition.getDefaultInstance();
        }

        @Override
        public DimensionCondition build() {
            DimensionCondition dimensionCondition = this.buildPartial();
            if (!dimensionCondition.isInitialized()) {
                throw Builder.newUninitializedMessageException(dimensionCondition);
            }
            return dimensionCondition;
        }

        @Override
        public DimensionCondition buildPartial() {
            DimensionCondition dimensionCondition = new DimensionCondition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(dimensionCondition);
            }
            this.onBuilt();
            return dimensionCondition;
        }

        private void buildPartial0(DimensionCondition dimensionCondition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                dimensionCondition.dimensionId_ = this.dimensionId_;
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
            if (message instanceof DimensionCondition) {
                return this.mergeFrom((DimensionCondition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DimensionCondition dimensionCondition) {
            if (dimensionCondition == DimensionCondition.getDefaultInstance()) {
                return this;
            }
            if (!dimensionCondition.getDimensionId().isEmpty()) {
                this.dimensionId_ = dimensionCondition.dimensionId_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            this.mergeUnknownFields(dimensionCondition.getUnknownFields());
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
                            this.dimensionId_ = codedInputStream.readStringRequireUtf8();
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
        public String getDimensionId() {
            Object object = this.dimensionId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.dimensionId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getDimensionIdBytes() {
            Object object = this.dimensionId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.dimensionId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setDimensionId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.dimensionId_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearDimensionId() {
            this.dimensionId_ = DimensionCondition.getDefaultInstance().getDimensionId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setDimensionIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DimensionCondition.checkByteStringIsUtf8(byteString);
            this.dimensionId_ = byteString;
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

