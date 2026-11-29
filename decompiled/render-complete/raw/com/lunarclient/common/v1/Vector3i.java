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
import com.lunarclient.common.v1.PositionProto;
import com.lunarclient.common.v1.Vector3iOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Vector3i
extends GeneratedMessageV3
implements Vector3iOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int X_FIELD_NUMBER = 1;
    private int x_ = 0;
    public static final int Y_FIELD_NUMBER = 2;
    private int y_ = 0;
    public static final int Z_FIELD_NUMBER = 3;
    private int z_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final Vector3i DEFAULT_INSTANCE = new Vector3i();
    private static final Parser<Vector3i> PARSER = new AbstractParser<Vector3i>(){

        @Override
        public Vector3i parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Vector3i.newBuilder();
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

    private Vector3i(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Vector3i() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Vector3i();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PositionProto.internal_static_lunarclient_common_v1_Vector3i_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PositionProto.internal_static_lunarclient_common_v1_Vector3i_fieldAccessorTable.ensureFieldAccessorsInitialized(Vector3i.class, Builder.class);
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
        if (this.x_ != 0) {
            codedOutputStream.writeInt32(1, this.x_);
        }
        if (this.y_ != 0) {
            codedOutputStream.writeInt32(2, this.y_);
        }
        if (this.z_ != 0) {
            codedOutputStream.writeInt32(3, this.z_);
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
        if (this.x_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.x_);
        }
        if (this.y_ != 0) {
            n += CodedOutputStream.computeInt32Size(2, this.y_);
        }
        if (this.z_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.z_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Vector3i)) {
            return super.equals(object);
        }
        Vector3i vector3i = (Vector3i)object;
        if (this.getX() != vector3i.getX()) {
            return false;
        }
        if (this.getY() != vector3i.getY()) {
            return false;
        }
        if (this.getZ() != vector3i.getZ()) {
            return false;
        }
        return this.getUnknownFields().equals(vector3i.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Vector3i.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getX();
        n = 37 * n + 2;
        n = 53 * n + this.getY();
        n = 37 * n + 3;
        n = 53 * n + this.getZ();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Vector3i parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Vector3i parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Vector3i parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Vector3i parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Vector3i parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Vector3i parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Vector3i parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Vector3i parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Vector3i parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Vector3i parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Vector3i parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Vector3i parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return Vector3i.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Vector3i vector3i) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(vector3i);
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

    public static Vector3i getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Vector3i> parser() {
        return PARSER;
    }

    public Parser<Vector3i> getParserForType() {
        return PARSER;
    }

    @Override
    public Vector3i getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements Vector3iOrBuilder {
        private int bitField0_;
        private int x_;
        private int y_;
        private int z_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector3i_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector3i_fieldAccessorTable.ensureFieldAccessorsInitialized(Vector3i.class, Builder.class);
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
            this.x_ = 0;
            this.y_ = 0;
            this.z_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector3i_descriptor;
        }

        @Override
        public Vector3i getDefaultInstanceForType() {
            return Vector3i.getDefaultInstance();
        }

        @Override
        public Vector3i build() {
            Vector3i vector3i = this.buildPartial();
            if (!vector3i.isInitialized()) {
                throw Builder.newUninitializedMessageException(vector3i);
            }
            return vector3i;
        }

        @Override
        public Vector3i buildPartial() {
            Vector3i vector3i = new Vector3i(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(vector3i);
            }
            this.onBuilt();
            return vector3i;
        }

        private void buildPartial0(Vector3i vector3i) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                vector3i.x_ = this.x_;
            }
            if ((n & 2) != 0) {
                vector3i.y_ = this.y_;
            }
            if ((n & 4) != 0) {
                vector3i.z_ = this.z_;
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
            if (message instanceof Vector3i) {
                return this.mergeFrom((Vector3i)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Vector3i vector3i) {
            if (vector3i == Vector3i.getDefaultInstance()) {
                return this;
            }
            if (vector3i.getX() != 0) {
                this.setX(vector3i.getX());
            }
            if (vector3i.getY() != 0) {
                this.setY(vector3i.getY());
            }
            if (vector3i.getZ() != 0) {
                this.setZ(vector3i.getZ());
            }
            this.mergeUnknownFields(vector3i.getUnknownFields());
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
                block11: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block11;
                        }
                        case 8: {
                            this.x_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            this.y_ = codedInputStream.readInt32();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 24: {
                            this.z_ = codedInputStream.readInt32();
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
        public int getX() {
            return this.x_;
        }

        public Builder setX(int n) {
            this.x_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearX() {
            this.bitField0_ &= 0xFFFFFFFE;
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearY() {
            this.bitField0_ &= 0xFFFFFFFD;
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
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearZ() {
            this.bitField0_ &= 0xFFFFFFFB;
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

