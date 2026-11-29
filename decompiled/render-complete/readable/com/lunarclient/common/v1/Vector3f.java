/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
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
    final static private long serialVersionUID = 0L;
    public final static int X_FIELD_NUMBER = 1;
    private float x_ = 0.0f;
    public final static int Y_FIELD_NUMBER = 2;
    private float y_ = 0.0f;
    public final static int Z_FIELD_NUMBER = 3;
    private float z_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    final static private Vector3f DEFAULT_INSTANCE = new Vector3f();
    final static private Parser<Vector3f> PARSER = new AbstractParser<Vector3f>(){

        @Override
        public Vector3f com_lunarclient_common_v1_Vector3f_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Vector3f.newBuilder();
            try {
                builder.com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_Vector3f_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_Vector3f_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_Vector3f_buildPartial());
            }
            return builder.com_lunarclient_common_v1_Vector3f_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Vector3f_parsePartialFrom(codedInputStream, extensionRegistryLite);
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
    public Builder com_lunarclient_common_v1_Vector3f$Builder_newBuilderForType() {
        return Vector3f.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_Vector3f$Builder_toBuilder();
    }

    public static Builder newBuilder(Vector3f vector3f) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_Vector3f$Builder_toBuilder().mergeFrom(vector3f);
    }

    @Override
    public Builder com_lunarclient_common_v1_Vector3f$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_Vector3f$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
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
    public Vector3f com_lunarclient_common_v1_Vector3f_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_Vector3f$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_Vector3f$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_Vector3f$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_Vector3f$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_Vector3f$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_Vector3f_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_Vector3f_getDefaultInstanceForType();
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
        public Builder com_lunarclient_common_v1_Vector3f$Builder_clear() {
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
        public Vector3f com_lunarclient_common_v1_Vector3f_getDefaultInstanceForType() {
            return Vector3f.getDefaultInstance();
        }

        @Override
        public Vector3f com_lunarclient_common_v1_Vector3f_build() {
            Vector3f vector3f = this.com_lunarclient_common_v1_Vector3f_buildPartial();
            if (!vector3f.isInitialized()) {
                throw Builder.newUninitializedMessageException(vector3f);
            }
            return vector3f;
        }

        @Override
        public Vector3f com_lunarclient_common_v1_Vector3f_buildPartial() {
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
        public Builder com_lunarclient_common_v1_Vector3f$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_Vector3f$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_Vector3f$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_Vector3f$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_Vector3f$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_Vector3f$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(Message message) {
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
            this.com_lunarclient_common_v1_Vector3f$Builder_mergeUnknownFields(vector3f.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
        public final Builder com_lunarclient_common_v1_Vector3f$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_Vector3f$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_Vector3f_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_Vector3f_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_Vector3f_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_Vector3f_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_Vector3f_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_Vector3f_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_Vector3f$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_Vector3f$Builder_clone();
        }
    }
}

