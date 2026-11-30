/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.hud.v1;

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
import com.lunarclient.apollo.hud.v1.HudPositionOrBuilder;
import com.lunarclient.apollo.hud.v1.PositionProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class HudPosition
extends GeneratedMessageV3
implements HudPositionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int X_FIELD_NUMBER = 1;
    private float x_ = 0.0f;
    public static final int Y_FIELD_NUMBER = 2;
    private float y_ = 0.0f;
    private byte memoizedIsInitialized = (byte)-1;
    private static final HudPosition DEFAULT_INSTANCE = new HudPosition();
    private static final Parser<HudPosition> PARSER = new AbstractParser<HudPosition>(){

        @Override
        public HudPosition parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = HudPosition.newBuilder();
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

    private HudPosition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private HudPosition() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new HudPosition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_fieldAccessorTable.ensureFieldAccessorsInitialized(HudPosition.class, Builder.class);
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
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof HudPosition)) {
            return super.equals(object);
        }
        HudPosition hudPosition = (HudPosition)object;
        if (Float.floatToIntBits(this.getX()) != Float.floatToIntBits(hudPosition.getX())) {
            return false;
        }
        if (Float.floatToIntBits(this.getY()) != Float.floatToIntBits(hudPosition.getY())) {
            return false;
        }
        return this.getUnknownFields().equals(hudPosition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + HudPosition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + Float.floatToIntBits(this.getX());
        n = 37 * n + 2;
        n = 53 * n + Float.floatToIntBits(this.getY());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static HudPosition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static HudPosition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static HudPosition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static HudPosition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static HudPosition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static HudPosition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static HudPosition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static HudPosition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static HudPosition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static HudPosition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static HudPosition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static HudPosition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return HudPosition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(HudPosition hudPosition) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(hudPosition);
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

    public static HudPosition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<HudPosition> parser() {
        return PARSER;
    }

    public Parser<HudPosition> getParserForType() {
        return PARSER;
    }

    @Override
    public HudPosition getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements HudPositionOrBuilder {
        private int bitField0_;
        private float x_;
        private float y_;

        public static final Descriptors.Descriptor getDescriptor() {
            return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_fieldAccessorTable.ensureFieldAccessorsInitialized(HudPosition.class, Builder.class);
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
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return PositionProto.internal_static_lunarclient_apollo_hud_v1_HudPosition_descriptor;
        }

        @Override
        public HudPosition getDefaultInstanceForType() {
            return HudPosition.getDefaultInstance();
        }

        @Override
        public HudPosition build() {
            HudPosition hudPosition = this.buildPartial();
            if (!hudPosition.isInitialized()) {
                throw Builder.newUninitializedMessageException(hudPosition);
            }
            return hudPosition;
        }

        @Override
        public HudPosition buildPartial() {
            HudPosition hudPosition = new HudPosition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(hudPosition);
            }
            this.onBuilt();
            return hudPosition;
        }

        private void buildPartial0(HudPosition hudPosition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                hudPosition.x_ = this.x_;
            }
            if ((n & 2) != 0) {
                hudPosition.y_ = this.y_;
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
            if (message instanceof HudPosition) {
                return this.mergeFrom((HudPosition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(HudPosition hudPosition) {
            if (hudPosition == HudPosition.getDefaultInstance()) {
                return this;
            }
            if (hudPosition.getX() != 0.0f) {
                this.setX(hudPosition.getX());
            }
            if (hudPosition.getY() != 0.0f) {
                this.setY(hudPosition.getY());
            }
            this.mergeUnknownFields(hudPosition.getUnknownFields());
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
                        case 13: {
                            this.x_ = codedInputStream.readFloat();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 21: {
                            this.y_ = codedInputStream.readFloat();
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

