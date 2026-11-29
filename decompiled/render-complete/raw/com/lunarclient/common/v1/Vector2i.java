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
import com.lunarclient.common.v1.Vector2iOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Vector2i
extends GeneratedMessageV3
implements Vector2iOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int X_FIELD_NUMBER = 1;
    private int x_ = 0;
    public static final int Z_FIELD_NUMBER = 3;
    private int z_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final Vector2i DEFAULT_INSTANCE = new Vector2i();
    private static final Parser<Vector2i> PARSER = new AbstractParser<Vector2i>(){

        @Override
        public Vector2i parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Vector2i.newBuilder();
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

    private Vector2i(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Vector2i() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Vector2i();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PositionProto.internal_static_lunarclient_common_v1_Vector2i_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PositionProto.internal_static_lunarclient_common_v1_Vector2i_fieldAccessorTable.ensureFieldAccessorsInitialized(Vector2i.class, Builder.class);
    }

    @Override
    public int getX() {
        return this.x_;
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
        if (!(object instanceof Vector2i)) {
            return super.equals(object);
        }
        Vector2i vector2i = (Vector2i)object;
        if (this.getX() != vector2i.getX()) {
            return false;
        }
        if (this.getZ() != vector2i.getZ()) {
            return false;
        }
        return this.getUnknownFields().equals(vector2i.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Vector2i.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getX();
        n = 37 * n + 3;
        n = 53 * n + this.getZ();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Vector2i parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Vector2i parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Vector2i parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Vector2i parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Vector2i parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Vector2i parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Vector2i parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Vector2i parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Vector2i parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Vector2i parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Vector2i parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Vector2i parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return Vector2i.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Vector2i vector2i) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(vector2i);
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

    public static Vector2i getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Vector2i> parser() {
        return PARSER;
    }

    public Parser<Vector2i> getParserForType() {
        return PARSER;
    }

    @Override
    public Vector2i getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements Vector2iOrBuilder {
        private int bitField0_;
        private int x_;
        private int z_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector2i_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector2i_fieldAccessorTable.ensureFieldAccessorsInitialized(Vector2i.class, Builder.class);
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
            this.z_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PositionProto.internal_static_lunarclient_common_v1_Vector2i_descriptor;
        }

        @Override
        public Vector2i getDefaultInstanceForType() {
            return Vector2i.getDefaultInstance();
        }

        @Override
        public Vector2i build() {
            Vector2i vector2i = this.buildPartial();
            if (!vector2i.isInitialized()) {
                throw Builder.newUninitializedMessageException(vector2i);
            }
            return vector2i;
        }

        @Override
        public Vector2i buildPartial() {
            Vector2i vector2i = new Vector2i(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(vector2i);
            }
            this.onBuilt();
            return vector2i;
        }

        private void buildPartial0(Vector2i vector2i) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                vector2i.x_ = this.x_;
            }
            if ((n & 2) != 0) {
                vector2i.z_ = this.z_;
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
            if (message instanceof Vector2i) {
                return this.mergeFrom((Vector2i)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Vector2i vector2i) {
            if (vector2i == Vector2i.getDefaultInstance()) {
                return this;
            }
            if (vector2i.getX() != 0) {
                this.setX(vector2i.getX());
            }
            if (vector2i.getZ() != 0) {
                this.setZ(vector2i.getZ());
            }
            this.mergeUnknownFields(vector2i.getUnknownFields());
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
                block10: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block10;
                        }
                        case 8: {
                            this.x_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 24: {
                            this.z_ = codedInputStream.readInt32();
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
        public int getZ() {
            return this.z_;
        }

        public Builder setZ(int n) {
            this.z_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearZ() {
            this.bitField0_ &= 0xFFFFFFFD;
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

