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
import com.lunarclient.common.v1.Vector3fOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Vector3f
extends GeneratedMessageV3
implements Vector3fOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int X_FIELD_NUMBER = 1;
    private float x_ = 0.0f;
    public static final int Y_FIELD_NUMBER = 2;
    private float y_ = 0.0f;
    public static final int Z_FIELD_NUMBER = 3;
    private float z_ = 0.0f;
    private byte memoizedIsInitialized = (byte)-1;
    private static final Vector3f DEFAULT_INSTANCE = new Vector3f();
    private static final Parser<Vector3f> PARSER = new AbstractParser<Vector3f>(){

        @Override
        public Vector3f parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Vector3f.newBuilder();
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

    private Vector3f(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Vector3f() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Vector3f();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PositionProto.internal_static_lunarclient_common_v1_Vector3f_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PositionProto.internal_static_lunarclient_common_v1_Vector3f_fieldAccessorTable.ensureFieldAccessorsInitialized(Vector3f.class, Builder.class);
    }

    @Override
    public float getX() {
        return this.x_;
    }

    @Override
    public float getY() {
        return this.y_;
    }

    @Override
    public float getZ() {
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
        if (Float.floatToRawIntBits(this.x_) != 0) {
            codedOutputStream.writeFloat(1, this.x_);
        }
        if (Float.floatToRawIntBits(this.y_) != 0) {
            codedOutputStream.writeFloat(2, this.y_);
        }
        if (Float.floatToRawIntBits(this.z_) != 0) {
            codedOutputStream.writeFloat(3, this.z_);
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
        if (Float.floatToRawIntBits(this.x_) != 0) {
            n += CodedOutputStream.computeFloatSize(1, this.x_);
        }
        if (Float.floatToRawIntBits(this.y_) != 0) {
            n += CodedOutputStream.computeFloatSize(2, this.y_);
        }
        if (Float.floatToRawIntBits(this.z_) != 0) {
            n += CodedOutputStream.computeFloatSize(3, this.z_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Vector3f)) {
            return super.equals(object);
        }
        Vector3f vector3f = (Vector3f)object;
        if (Float.floatToIntBits(this.getX()) != Float.floatToIntBits(vector3f.getX())) {
            return false;
        }
        if (Float.floatToIntBits(this.getY()) != Float.floatToIntBits(vector3f.getY())) {
            return false;
        }
        if (Float.floatToIntBits(this.getZ()) != Float.floatToIntBits(vector3f.getZ())) {
            return false;
        }
        return this.getUnknownFields().equals(vector3f.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Vector3f.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + Float.floatToIntBits(this.getX());
        n = 37 * n + 2;
        n = 53 * n + Float.floatToIntBits(this.getY());
        n = 37 * n + 3;
        n = 53 * n + Float.floatToIntBits(this.getZ());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Vector3f parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Vector3f parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Vector3f parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Vector3f parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Vector3f parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Vector3f parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Vector3f parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Vector3f parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Vector3f parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Vector3f parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Vector3f parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Vector3f parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return Vector3f.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Vector3f vector3f) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(vector3f);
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

    public static Vector3f getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Vector3f> parser() {
        return PARSER;
    }

    public Parser<Vector3f> getParserForType() {
        return PARSER;
    }

    @Override
    public Vector3f getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements Vector3fOrBuilder {
        private int bitField0_;
        private float x_;
        private float y_;
        private float z_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector3f_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector3f_fieldAccessorTable.ensureFieldAccessorsInitialized(Vector3f.class, Builder.class);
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
            this.x_ = 0.0f;
            this.y_ = 0.0f;
            this.z_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector3f_descriptor;
        }

        @Override
        public Vector3f getDefaultInstanceForType() {
            return Vector3f.getDefaultInstance();
        }

        @Override
        public Vector3f build() {
            Vector3f vector3f = this.buildPartial();
            if (!vector3f.isInitialized()) {
                throw Builder.newUninitializedMessageException(vector3f);
            }
            return vector3f;
        }

        @Override
        public Vector3f buildPartial() {
            Vector3f vector3f = new Vector3f(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(vector3f);
            }
            this.onBuilt();
            return vector3f;
        }

        private void buildPartial0(Vector3f vector3f) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                vector3f.x_ = this.x_;
            }
            if ((n & 2) != 0) {
                vector3f.y_ = this.y_;
            }
            if ((n & 4) != 0) {
                vector3f.z_ = this.z_;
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
            if (message instanceof Vector3f) {
                return this.mergeFrom((Vector3f)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Vector3f vector3f) {
            if (vector3f == Vector3f.getDefaultInstance()) {
                return this;
            }
            if (vector3f.getX() != 0.0f) {
                this.setX(vector3f.getX());
            }
            if (vector3f.getY() != 0.0f) {
                this.setY(vector3f.getY());
            }
            if (vector3f.getZ() != 0.0f) {
                this.setZ(vector3f.getZ());
            }
            this.mergeUnknownFields(vector3f.getUnknownFields());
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
                        case 13: {
                            this.x_ = codedInputStream.readFloat();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 21: {
                            this.y_ = codedInputStream.readFloat();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 29: {
                            this.z_ = codedInputStream.readFloat();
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
        public float getX() {
            return this.x_;
        }

        public Builder setX(float f) {
            this.x_ = f;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearX() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.x_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getY() {
            return this.y_;
        }

        public Builder setY(float f) {
            this.y_ = f;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearY() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.y_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getZ() {
            return this.z_;
        }

        public Builder setZ(float f) {
            this.z_ = f;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearZ() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.z_ = 0.0f;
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

