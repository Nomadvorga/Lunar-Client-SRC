/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Cuboid3DOrBuilder;
import com.lunarclient.apollo.common.v1.CuboidProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Cuboid3D
extends GeneratedMessageV3
implements Cuboid3DOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int MIN_X_FIELD_NUMBER = 1;
    private double minX_ = 0.0;
    public static final int MIN_Y_FIELD_NUMBER = 2;
    private double minY_ = 0.0;
    public static final int MIN_Z_FIELD_NUMBER = 3;
    private double minZ_ = 0.0;
    public static final int MAX_X_FIELD_NUMBER = 4;
    private double maxX_ = 0.0;
    public static final int MAX_Y_FIELD_NUMBER = 5;
    private double maxY_ = 0.0;
    public static final int MAX_Z_FIELD_NUMBER = 6;
    private double maxZ_ = 0.0;
    private byte memoizedIsInitialized = -1;
    private static final Cuboid3D DEFAULT_INSTANCE = new Cuboid3D();
    private static final Parser<Cuboid3D> PARSER = new AbstractParser<Cuboid3D>(){

        @Override
        public Cuboid3D com_lunarclient_apollo_common_v1_Cuboid3D_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Cuboid3D.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Cuboid3D_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Cuboid3D_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Cuboid3D_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_Cuboid3D_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private Cuboid3D(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Cuboid3D() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Cuboid3D();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CuboidProto.internal_static_lunarclient_apollo_common_v1_Cuboid3D_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CuboidProto.internal_static_lunarclient_apollo_common_v1_Cuboid3D_fieldAccessorTable.ensureFieldAccessorsInitialized(Cuboid3D.class, Builder.class);
    }

    @Override
    public double getMinX() {
        return this.minX_;
    }

    @Override
    public double getMinY() {
        return this.minY_;
    }

    @Override
    public double getMinZ() {
        return this.minZ_;
    }

    @Override
    public double getMaxX() {
        return this.maxX_;
    }

    @Override
    public double getMaxY() {
        return this.maxY_;
    }

    @Override
    public double getMaxZ() {
        return this.maxZ_;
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
        if (Double.doubleToRawLongBits(this.minX_) != 0L) {
            codedOutputStream.writeDouble(1, this.minX_);
        }
        if (Double.doubleToRawLongBits(this.minY_) != 0L) {
            codedOutputStream.writeDouble(2, this.minY_);
        }
        if (Double.doubleToRawLongBits(this.minZ_) != 0L) {
            codedOutputStream.writeDouble(3, this.minZ_);
        }
        if (Double.doubleToRawLongBits(this.maxX_) != 0L) {
            codedOutputStream.writeDouble(4, this.maxX_);
        }
        if (Double.doubleToRawLongBits(this.maxY_) != 0L) {
            codedOutputStream.writeDouble(5, this.maxY_);
        }
        if (Double.doubleToRawLongBits(this.maxZ_) != 0L) {
            codedOutputStream.writeDouble(6, this.maxZ_);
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
        if (Double.doubleToRawLongBits(this.minX_) != 0L) {
            n += CodedOutputStream.computeDoubleSize(1, this.minX_);
        }
        if (Double.doubleToRawLongBits(this.minY_) != 0L) {
            n += CodedOutputStream.computeDoubleSize(2, this.minY_);
        }
        if (Double.doubleToRawLongBits(this.minZ_) != 0L) {
            n += CodedOutputStream.computeDoubleSize(3, this.minZ_);
        }
        if (Double.doubleToRawLongBits(this.maxX_) != 0L) {
            n += CodedOutputStream.computeDoubleSize(4, this.maxX_);
        }
        if (Double.doubleToRawLongBits(this.maxY_) != 0L) {
            n += CodedOutputStream.computeDoubleSize(5, this.maxY_);
        }
        if (Double.doubleToRawLongBits(this.maxZ_) != 0L) {
            n += CodedOutputStream.computeDoubleSize(6, this.maxZ_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Cuboid3D)) {
            return super.equals(object);
        }
        Cuboid3D cuboid3D = (Cuboid3D)object;
        if (Double.doubleToLongBits(this.getMinX()) != Double.doubleToLongBits(cuboid3D.getMinX())) {
            return false;
        }
        if (Double.doubleToLongBits(this.getMinY()) != Double.doubleToLongBits(cuboid3D.getMinY())) {
            return false;
        }
        if (Double.doubleToLongBits(this.getMinZ()) != Double.doubleToLongBits(cuboid3D.getMinZ())) {
            return false;
        }
        if (Double.doubleToLongBits(this.getMaxX()) != Double.doubleToLongBits(cuboid3D.getMaxX())) {
            return false;
        }
        if (Double.doubleToLongBits(this.getMaxY()) != Double.doubleToLongBits(cuboid3D.getMaxY())) {
            return false;
        }
        if (Double.doubleToLongBits(this.getMaxZ()) != Double.doubleToLongBits(cuboid3D.getMaxZ())) {
            return false;
        }
        return this.getUnknownFields().equals(cuboid3D.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Cuboid3D.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + Internal.hashLong(Double.doubleToLongBits(this.getMinX()));
        n = 37 * n + 2;
        n = 53 * n + Internal.hashLong(Double.doubleToLongBits(this.getMinY()));
        n = 37 * n + 3;
        n = 53 * n + Internal.hashLong(Double.doubleToLongBits(this.getMinZ()));
        n = 37 * n + 4;
        n = 53 * n + Internal.hashLong(Double.doubleToLongBits(this.getMaxX()));
        n = 37 * n + 5;
        n = 53 * n + Internal.hashLong(Double.doubleToLongBits(this.getMaxY()));
        n = 37 * n + 6;
        n = 53 * n + Internal.hashLong(Double.doubleToLongBits(this.getMaxZ()));
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Cuboid3D parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Cuboid3D parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Cuboid3D parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Cuboid3D parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Cuboid3D parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Cuboid3D parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Cuboid3D parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Cuboid3D parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Cuboid3D parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Cuboid3D parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Cuboid3D parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Cuboid3D parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_newBuilderForType() {
        return Cuboid3D.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_toBuilder();
    }

    public static Builder newBuilder(Cuboid3D cuboid3D) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_toBuilder().mergeFrom(cuboid3D);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static Cuboid3D getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Cuboid3D> parser() {
        return PARSER;
    }

    public Parser<Cuboid3D> getParserForType() {
        return PARSER;
    }

    @Override
    public Cuboid3D com_lunarclient_apollo_common_v1_Cuboid3D_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_Cuboid3D_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_Cuboid3D_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements Cuboid3DOrBuilder {
        private int bitField0_;
        private double minX_;
        private double minY_;
        private double minZ_;
        private double maxX_;
        private double maxY_;
        private double maxZ_;

        public static final Descriptors.Descriptor getDescriptor() {
            return CuboidProto.internal_static_lunarclient_apollo_common_v1_Cuboid3D_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CuboidProto.internal_static_lunarclient_apollo_common_v1_Cuboid3D_fieldAccessorTable.ensureFieldAccessorsInitialized(Cuboid3D.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.minX_ = 0.0;
            this.minY_ = 0.0;
            this.minZ_ = 0.0;
            this.maxX_ = 0.0;
            this.maxY_ = 0.0;
            this.maxZ_ = 0.0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CuboidProto.internal_static_lunarclient_apollo_common_v1_Cuboid3D_descriptor;
        }

        @Override
        public Cuboid3D com_lunarclient_apollo_common_v1_Cuboid3D_getDefaultInstanceForType() {
            return Cuboid3D.getDefaultInstance();
        }

        @Override
        public Cuboid3D com_lunarclient_apollo_common_v1_Cuboid3D_build() {
            Cuboid3D cuboid3D = this.com_lunarclient_apollo_common_v1_Cuboid3D_buildPartial();
            if (!cuboid3D.isInitialized()) {
                throw Builder.newUninitializedMessageException(cuboid3D);
            }
            return cuboid3D;
        }

        @Override
        public Cuboid3D com_lunarclient_apollo_common_v1_Cuboid3D_buildPartial() {
            Cuboid3D cuboid3D = new Cuboid3D(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(cuboid3D);
            }
            this.onBuilt();
            return cuboid3D;
        }

        private void buildPartial0(Cuboid3D cuboid3D) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                cuboid3D.minX_ = this.minX_;
            }
            if ((n & 2) != 0) {
                cuboid3D.minY_ = this.minY_;
            }
            if ((n & 4) != 0) {
                cuboid3D.minZ_ = this.minZ_;
            }
            if ((n & 8) != 0) {
                cuboid3D.maxX_ = this.maxX_;
            }
            if ((n & 0x10) != 0) {
                cuboid3D.maxY_ = this.maxY_;
            }
            if ((n & 0x20) != 0) {
                cuboid3D.maxZ_ = this.maxZ_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(Message message) {
            if (message instanceof Cuboid3D) {
                return this.mergeFrom((Cuboid3D)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Cuboid3D cuboid3D) {
            if (cuboid3D == Cuboid3D.getDefaultInstance()) {
                return this;
            }
            if (cuboid3D.getMinX() != 0.0) {
                this.setMinX(cuboid3D.getMinX());
            }
            if (cuboid3D.getMinY() != 0.0) {
                this.setMinY(cuboid3D.getMinY());
            }
            if (cuboid3D.getMinZ() != 0.0) {
                this.setMinZ(cuboid3D.getMinZ());
            }
            if (cuboid3D.getMaxX() != 0.0) {
                this.setMaxX(cuboid3D.getMaxX());
            }
            if (cuboid3D.getMaxY() != 0.0) {
                this.setMaxY(cuboid3D.getMaxY());
            }
            if (cuboid3D.getMaxZ() != 0.0) {
                this.setMaxZ(cuboid3D.getMaxZ());
            }
            this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeUnknownFields(cuboid3D.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block14: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block14;
                        }
                        case 9: {
                            this.minX_ = codedInputStream.readDouble();
                            this.bitField0_ |= 1;
                            continue block14;
                        }
                        case 17: {
                            this.minY_ = codedInputStream.readDouble();
                            this.bitField0_ |= 2;
                            continue block14;
                        }
                        case 25: {
                            this.minZ_ = codedInputStream.readDouble();
                            this.bitField0_ |= 4;
                            continue block14;
                        }
                        case 33: {
                            this.maxX_ = codedInputStream.readDouble();
                            this.bitField0_ |= 8;
                            continue block14;
                        }
                        case 41: {
                            this.maxY_ = codedInputStream.readDouble();
                            this.bitField0_ |= 0x10;
                            continue block14;
                        }
                        case 49: {
                            this.maxZ_ = codedInputStream.readDouble();
                            this.bitField0_ |= 0x20;
                            continue block14;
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
        public double getMinX() {
            return this.minX_;
        }

        public Builder setMinX(double d) {
            this.minX_ = d;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearMinX() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.minX_ = 0.0;
            this.onChanged();
            return this;
        }

        @Override
        public double getMinY() {
            return this.minY_;
        }

        public Builder setMinY(double d) {
            this.minY_ = d;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearMinY() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.minY_ = 0.0;
            this.onChanged();
            return this;
        }

        @Override
        public double getMinZ() {
            return this.minZ_;
        }

        public Builder setMinZ(double d) {
            this.minZ_ = d;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearMinZ() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.minZ_ = 0.0;
            this.onChanged();
            return this;
        }

        @Override
        public double getMaxX() {
            return this.maxX_;
        }

        public Builder setMaxX(double d) {
            this.maxX_ = d;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearMaxX() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.maxX_ = 0.0;
            this.onChanged();
            return this;
        }

        @Override
        public double getMaxY() {
            return this.maxY_;
        }

        public Builder setMaxY(double d) {
            this.maxY_ = d;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearMaxY() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.maxY_ = 0.0;
            this.onChanged();
            return this;
        }

        @Override
        public double getMaxZ() {
            return this.maxZ_;
        }

        public Builder setMaxZ(double d) {
            this.maxZ_ = d;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearMaxZ() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.maxZ_ = 0.0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_Cuboid3D$Builder_clone();
        }
    }
}

