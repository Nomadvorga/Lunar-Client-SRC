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
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.AdvancedResourceLocationIconOrBuilder;
import com.lunarclient.apollo.common.v1.IconProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AdvancedResourceLocationIcon
extends GeneratedMessageV3
implements AdvancedResourceLocationIconOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int RESOURCE_LOCATION_FIELD_NUMBER = 1;
    volatile private Object resourceLocation_ = "";
    public static final int WIDTH_FIELD_NUMBER = 2;
    private float width_ = 0.0f;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    private float height_ = 0.0f;
    public static final int MIN_U_FIELD_NUMBER = 4;
    private float minU_ = 0.0f;
    public static final int MAX_U_FIELD_NUMBER = 5;
    private float maxU_ = 0.0f;
    public static final int MIN_V_FIELD_NUMBER = 6;
    private float minV_ = 0.0f;
    public static final int MAX_V_FIELD_NUMBER = 7;
    private float maxV_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    private static final AdvancedResourceLocationIcon DEFAULT_INSTANCE = new AdvancedResourceLocationIcon();
    private static final Parser<AdvancedResourceLocationIcon> PARSER = new AbstractParser<AdvancedResourceLocationIcon>(){

        @Override
        public AdvancedResourceLocationIcon com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = AdvancedResourceLocationIcon.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private AdvancedResourceLocationIcon(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private AdvancedResourceLocationIcon() {
        super();
        this.resourceLocation_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new AdvancedResourceLocationIcon();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return IconProto.internal_static_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return IconProto.internal_static_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_fieldAccessorTable.ensureFieldAccessorsInitialized(AdvancedResourceLocationIcon.class, Builder.class);
    }

    @Override
    public String getResourceLocation() {
        Object object = this.resourceLocation_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.resourceLocation_ = string;
        return string;
    }

    @Override
    public ByteString getResourceLocationBytes() {
        Object object = this.resourceLocation_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.resourceLocation_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public float getWidth() {
        return this.width_;
    }

    @Override
    public float getHeight() {
        return this.height_;
    }

    @Override
    public float getMinU() {
        return this.minU_;
    }

    @Override
    public float getMaxU() {
        return this.maxU_;
    }

    @Override
    public float getMinV() {
        return this.minV_;
    }

    @Override
    public float getMaxV() {
        return this.maxV_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.resourceLocation_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.resourceLocation_);
        }
        if (Float.floatToRawIntBits(this.width_) != 0) {
            codedOutputStream.writeFloat(2, this.width_);
        }
        if (Float.floatToRawIntBits(this.height_) != 0) {
            codedOutputStream.writeFloat(3, this.height_);
        }
        if (Float.floatToRawIntBits(this.minU_) != 0) {
            codedOutputStream.writeFloat(4, this.minU_);
        }
        if (Float.floatToRawIntBits(this.maxU_) != 0) {
            codedOutputStream.writeFloat(5, this.maxU_);
        }
        if (Float.floatToRawIntBits(this.minV_) != 0) {
            codedOutputStream.writeFloat(6, this.minV_);
        }
        if (Float.floatToRawIntBits(this.maxV_) != 0) {
            codedOutputStream.writeFloat(7, this.maxV_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.resourceLocation_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.resourceLocation_);
        }
        if (Float.floatToRawIntBits(this.width_) != 0) {
            n += CodedOutputStream.computeFloatSize(2, this.width_);
        }
        if (Float.floatToRawIntBits(this.height_) != 0) {
            n += CodedOutputStream.computeFloatSize(3, this.height_);
        }
        if (Float.floatToRawIntBits(this.minU_) != 0) {
            n += CodedOutputStream.computeFloatSize(4, this.minU_);
        }
        if (Float.floatToRawIntBits(this.maxU_) != 0) {
            n += CodedOutputStream.computeFloatSize(5, this.maxU_);
        }
        if (Float.floatToRawIntBits(this.minV_) != 0) {
            n += CodedOutputStream.computeFloatSize(6, this.minV_);
        }
        if (Float.floatToRawIntBits(this.maxV_) != 0) {
            n += CodedOutputStream.computeFloatSize(7, this.maxV_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AdvancedResourceLocationIcon)) {
            return super.equals(object);
        }
        AdvancedResourceLocationIcon advancedResourceLocationIcon = (AdvancedResourceLocationIcon)object;
        if (!this.getResourceLocation().equals(advancedResourceLocationIcon.getResourceLocation())) {
            return false;
        }
        if (Float.floatToIntBits(this.getWidth()) != Float.floatToIntBits(advancedResourceLocationIcon.getWidth())) {
            return false;
        }
        if (Float.floatToIntBits(this.getHeight()) != Float.floatToIntBits(advancedResourceLocationIcon.getHeight())) {
            return false;
        }
        if (Float.floatToIntBits(this.getMinU()) != Float.floatToIntBits(advancedResourceLocationIcon.getMinU())) {
            return false;
        }
        if (Float.floatToIntBits(this.getMaxU()) != Float.floatToIntBits(advancedResourceLocationIcon.getMaxU())) {
            return false;
        }
        if (Float.floatToIntBits(this.getMinV()) != Float.floatToIntBits(advancedResourceLocationIcon.getMinV())) {
            return false;
        }
        if (Float.floatToIntBits(this.getMaxV()) != Float.floatToIntBits(advancedResourceLocationIcon.getMaxV())) {
            return false;
        }
        return this.getUnknownFields().equals(advancedResourceLocationIcon.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + AdvancedResourceLocationIcon.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getResourceLocation().hashCode();
        n = 37 * n + 2;
        n = 53 * n + Float.floatToIntBits(this.getWidth());
        n = 37 * n + 3;
        n = 53 * n + Float.floatToIntBits(this.getHeight());
        n = 37 * n + 4;
        n = 53 * n + Float.floatToIntBits(this.getMinU());
        n = 37 * n + 5;
        n = 53 * n + Float.floatToIntBits(this.getMaxU());
        n = 37 * n + 6;
        n = 53 * n + Float.floatToIntBits(this.getMinV());
        n = 37 * n + 7;
        n = 53 * n + Float.floatToIntBits(this.getMaxV());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static AdvancedResourceLocationIcon parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static AdvancedResourceLocationIcon parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static AdvancedResourceLocationIcon parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static AdvancedResourceLocationIcon parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static AdvancedResourceLocationIcon parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static AdvancedResourceLocationIcon parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static AdvancedResourceLocationIcon parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static AdvancedResourceLocationIcon parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AdvancedResourceLocationIcon parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AdvancedResourceLocationIcon parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AdvancedResourceLocationIcon parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static AdvancedResourceLocationIcon parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_newBuilderForType() {
        return AdvancedResourceLocationIcon.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_toBuilder();
    }

    public static Builder newBuilder(AdvancedResourceLocationIcon advancedResourceLocationIcon) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_toBuilder().mergeFrom(advancedResourceLocationIcon);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static AdvancedResourceLocationIcon getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<AdvancedResourceLocationIcon> parser() {
        return PARSER;
    }

    public Parser<AdvancedResourceLocationIcon> getParserForType() {
        return PARSER;
    }

    @Override
    public AdvancedResourceLocationIcon com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements AdvancedResourceLocationIconOrBuilder {
        private int bitField0_;
        private Object resourceLocation_ = "";
        private float width_;
        private float height_;
        private float minU_;
        private float maxU_;
        private float minV_;
        private float maxV_;

        public static final Descriptors.Descriptor getDescriptor() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_fieldAccessorTable.ensureFieldAccessorsInitialized(AdvancedResourceLocationIcon.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.resourceLocation_ = "";
            this.width_ = 0.0f;
            this.height_ = 0.0f;
            this.minU_ = 0.0f;
            this.maxU_ = 0.0f;
            this.minV_ = 0.0f;
            this.maxV_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_descriptor;
        }

        @Override
        public AdvancedResourceLocationIcon com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_getDefaultInstanceForType() {
            return AdvancedResourceLocationIcon.getDefaultInstance();
        }

        @Override
        public AdvancedResourceLocationIcon com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_build() {
            AdvancedResourceLocationIcon advancedResourceLocationIcon = this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial();
            if (!advancedResourceLocationIcon.isInitialized()) {
                throw Builder.newUninitializedMessageException(advancedResourceLocationIcon);
            }
            return advancedResourceLocationIcon;
        }

        @Override
        public AdvancedResourceLocationIcon com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial() {
            AdvancedResourceLocationIcon advancedResourceLocationIcon = new AdvancedResourceLocationIcon(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(advancedResourceLocationIcon);
            }
            this.onBuilt();
            return advancedResourceLocationIcon;
        }

        private void buildPartial0(AdvancedResourceLocationIcon advancedResourceLocationIcon) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                advancedResourceLocationIcon.resourceLocation_ = this.resourceLocation_;
            }
            if ((n & 2) != 0) {
                advancedResourceLocationIcon.width_ = this.width_;
            }
            if ((n & 4) != 0) {
                advancedResourceLocationIcon.height_ = this.height_;
            }
            if ((n & 8) != 0) {
                advancedResourceLocationIcon.minU_ = this.minU_;
            }
            if ((n & 0x10) != 0) {
                advancedResourceLocationIcon.maxU_ = this.maxU_;
            }
            if ((n & 0x20) != 0) {
                advancedResourceLocationIcon.minV_ = this.minV_;
            }
            if ((n & 0x40) != 0) {
                advancedResourceLocationIcon.maxV_ = this.maxV_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(Message message) {
            if (message instanceof AdvancedResourceLocationIcon) {
                return this.mergeFrom((AdvancedResourceLocationIcon)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(AdvancedResourceLocationIcon advancedResourceLocationIcon) {
            if (advancedResourceLocationIcon == AdvancedResourceLocationIcon.getDefaultInstance()) {
                return this;
            }
            if (!advancedResourceLocationIcon.getResourceLocation().isEmpty()) {
                this.resourceLocation_ = advancedResourceLocationIcon.resourceLocation_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (advancedResourceLocationIcon.getWidth() != 0.0f) {
                this.setWidth(advancedResourceLocationIcon.getWidth());
            }
            if (advancedResourceLocationIcon.getHeight() != 0.0f) {
                this.setHeight(advancedResourceLocationIcon.getHeight());
            }
            if (advancedResourceLocationIcon.getMinU() != 0.0f) {
                this.setMinU(advancedResourceLocationIcon.getMinU());
            }
            if (advancedResourceLocationIcon.getMaxU() != 0.0f) {
                this.setMaxU(advancedResourceLocationIcon.getMaxU());
            }
            if (advancedResourceLocationIcon.getMinV() != 0.0f) {
                this.setMinV(advancedResourceLocationIcon.getMinV());
            }
            if (advancedResourceLocationIcon.getMaxV() != 0.0f) {
                this.setMaxV(advancedResourceLocationIcon.getMaxV());
            }
            this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeUnknownFields(advancedResourceLocationIcon.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block15: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block15;
                        }
                        case 10: {
                            this.resourceLocation_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block15;
                        }
                        case 21: {
                            this.width_ = codedInputStream.readFloat();
                            this.bitField0_ |= 2;
                            continue block15;
                        }
                        case 29: {
                            this.height_ = codedInputStream.readFloat();
                            this.bitField0_ |= 4;
                            continue block15;
                        }
                        case 37: {
                            this.minU_ = codedInputStream.readFloat();
                            this.bitField0_ |= 8;
                            continue block15;
                        }
                        case 45: {
                            this.maxU_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x10;
                            continue block15;
                        }
                        case 53: {
                            this.minV_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x20;
                            continue block15;
                        }
                        case 61: {
                            this.maxV_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x40;
                            continue block15;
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
        public String getResourceLocation() {
            Object object = this.resourceLocation_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.resourceLocation_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getResourceLocationBytes() {
            Object object = this.resourceLocation_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.resourceLocation_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setResourceLocation(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.resourceLocation_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearResourceLocation() {
            this.resourceLocation_ = AdvancedResourceLocationIcon.getDefaultInstance().getResourceLocation();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setResourceLocationBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            AdvancedResourceLocationIcon.checkByteStringIsUtf8(byteString);
            this.resourceLocation_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public float getWidth() {
            return this.width_;
        }

        public Builder setWidth(float f) {
            this.width_ = f;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearWidth() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.width_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getHeight() {
            return this.height_;
        }

        public Builder setHeight(float f) {
            this.height_ = f;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearHeight() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.height_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getMinU() {
            return this.minU_;
        }

        public Builder setMinU(float f) {
            this.minU_ = f;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearMinU() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.minU_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getMaxU() {
            return this.maxU_;
        }

        public Builder setMaxU(float f) {
            this.maxU_ = f;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearMaxU() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.maxU_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getMinV() {
            return this.minV_;
        }

        public Builder setMinV(float f) {
            this.minV_ = f;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearMinV() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.minV_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getMaxV() {
            return this.maxV_;
        }

        public Builder setMaxV(float f) {
            this.maxV_ = f;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearMaxV() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.maxV_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon$Builder_clone();
        }
    }
}

