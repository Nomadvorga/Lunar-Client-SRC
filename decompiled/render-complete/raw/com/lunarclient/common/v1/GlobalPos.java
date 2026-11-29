/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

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
import com.lunarclient.common.v1.GlobalPosOrBuilder;
import com.lunarclient.common.v1.PositionProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class GlobalPos
extends GeneratedMessageV3
implements GlobalPosOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int DIMENSION_FIELD_NUMBER = 1;
    private volatile Object dimension_ = "";
    public static final int X_FIELD_NUMBER = 2;
    private int x_ = 0;
    public static final int Y_FIELD_NUMBER = 3;
    private int y_ = 0;
    public static final int Z_FIELD_NUMBER = 4;
    private int z_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final GlobalPos DEFAULT_INSTANCE = new GlobalPos();
    private static final Parser<GlobalPos> PARSER = new AbstractParser<GlobalPos>(){

        @Override
        public GlobalPos parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = GlobalPos.newBuilder();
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

    private GlobalPos(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private GlobalPos() {
        super();
        this.dimension_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new GlobalPos();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PositionProto.internal_static_lunarclient_common_v1_GlobalPos_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PositionProto.internal_static_lunarclient_common_v1_GlobalPos_fieldAccessorTable.ensureFieldAccessorsInitialized(GlobalPos.class, Builder.class);
    }

    @Override
    public String getDimension() {
        Object object = this.dimension_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.dimension_ = string;
        return string;
    }

    @Override
    public ByteString getDimensionBytes() {
        Object object = this.dimension_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.dimension_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getX() {
        return this.x_;
    }

    @Override
    public int getY() {
        return this.y_;
    }

    @Override
    public int getZ() {
        return this.z_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.dimension_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.dimension_);
        }
        if (this.x_ != 0) {
            codedOutputStream.writeInt32(2, this.x_);
        }
        if (this.y_ != 0) {
            codedOutputStream.writeInt32(3, this.y_);
        }
        if (this.z_ != 0) {
            codedOutputStream.writeInt32(4, this.z_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.dimension_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.dimension_);
        }
        if (this.x_ != 0) {
            n += CodedOutputStream.computeInt32Size(2, this.x_);
        }
        if (this.y_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.y_);
        }
        if (this.z_ != 0) {
            n += CodedOutputStream.computeInt32Size(4, this.z_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof GlobalPos)) {
            return super.equals(object);
        }
        GlobalPos globalPos = (GlobalPos)object;
        if (!this.getDimension().equals(globalPos.getDimension())) {
            return false;
        }
        if (this.getX() != globalPos.getX()) {
            return false;
        }
        if (this.getY() != globalPos.getY()) {
            return false;
        }
        if (this.getZ() != globalPos.getZ()) {
            return false;
        }
        return this.getUnknownFields().equals(globalPos.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + GlobalPos.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getDimension().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getX();
        n = 37 * n + 3;
        n = 53 * n + this.getY();
        n = 37 * n + 4;
        n = 53 * n + this.getZ();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static GlobalPos parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static GlobalPos parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static GlobalPos parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static GlobalPos parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static GlobalPos parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static GlobalPos parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static GlobalPos parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static GlobalPos parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static GlobalPos parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GlobalPos parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static GlobalPos parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static GlobalPos parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return GlobalPos.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(GlobalPos globalPos) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(globalPos);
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

    public static GlobalPos getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<GlobalPos> parser() {
        return PARSER;
    }

    public Parser<GlobalPos> getParserForType() {
        return PARSER;
    }

    @Override
    public GlobalPos getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements GlobalPosOrBuilder {
        private int bitField0_;
        private Object dimension_ = "";
        private int x_;
        private int y_;
        private int z_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PositionProto.internal_static_lunarclient_common_v1_GlobalPos_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PositionProto.internal_static_lunarclient_common_v1_GlobalPos_fieldAccessorTable.ensureFieldAccessorsInitialized(GlobalPos.class, Builder.class);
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
            this.dimension_ = "";
            this.x_ = 0;
            this.y_ = 0;
            this.z_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PositionProto.internal_static_lunarclient_common_v1_GlobalPos_descriptor;
        }

        @Override
        public GlobalPos getDefaultInstanceForType() {
            return GlobalPos.getDefaultInstance();
        }

        @Override
        public GlobalPos build() {
            GlobalPos globalPos = this.buildPartial();
            if (!globalPos.isInitialized()) {
                throw Builder.newUninitializedMessageException(globalPos);
            }
            return globalPos;
        }

        @Override
        public GlobalPos buildPartial() {
            GlobalPos globalPos = new GlobalPos(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(globalPos);
            }
            this.onBuilt();
            return globalPos;
        }

        private void buildPartial0(GlobalPos globalPos) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                globalPos.dimension_ = this.dimension_;
            }
            if ((n & 2) != 0) {
                globalPos.x_ = this.x_;
            }
            if ((n & 4) != 0) {
                globalPos.y_ = this.y_;
            }
            if ((n & 8) != 0) {
                globalPos.z_ = this.z_;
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
            if (message instanceof GlobalPos) {
                return this.mergeFrom((GlobalPos)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(GlobalPos globalPos) {
            if (globalPos == GlobalPos.getDefaultInstance()) {
                return this;
            }
            if (!globalPos.getDimension().isEmpty()) {
                this.dimension_ = globalPos.dimension_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (globalPos.getX() != 0) {
                this.setX(globalPos.getX());
            }
            if (globalPos.getY() != 0) {
                this.setY(globalPos.getY());
            }
            if (globalPos.getZ() != 0) {
                this.setZ(globalPos.getZ());
            }
            this.mergeUnknownFields(globalPos.getUnknownFields());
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
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 10: {
                            this.dimension_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 16: {
                            this.x_ = codedInputStream.readInt32();
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 24: {
                            this.y_ = codedInputStream.readInt32();
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 32: {
                            this.z_ = codedInputStream.readInt32();
                            this.bitField0_ |= 8;
                            continue block12;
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
        public String getDimension() {
            Object object = this.dimension_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.dimension_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getDimensionBytes() {
            Object object = this.dimension_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.dimension_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setDimension(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.dimension_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearDimension() {
            this.dimension_ = GlobalPos.getDefaultInstance().getDimension();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setDimensionBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            GlobalPos.checkByteStringIsUtf8(byteString);
            this.dimension_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public int getX() {
            return this.x_;
        }

        public Builder setX(int n) {
            this.x_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearX() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.x_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getY() {
            return this.y_;
        }

        public Builder setY(int n) {
            this.y_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearY() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.y_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getZ() {
            return this.z_;
        }

        public Builder setZ(int n) {
            this.z_ = n;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearZ() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.z_ = 0;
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

