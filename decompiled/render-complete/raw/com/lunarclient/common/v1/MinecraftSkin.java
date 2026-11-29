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
import com.lunarclient.common.v1.MinecraftSkinModel;
import com.lunarclient.common.v1.MinecraftSkinOrBuilder;
import com.lunarclient.common.v1.SkinProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MinecraftSkin
extends GeneratedMessageV3
implements MinecraftSkinOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int TEXTURE_ID_FIELD_NUMBER = 1;
    private volatile Object textureId_ = "";
    public static final int MODEL_FIELD_NUMBER = 2;
    private int model_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final MinecraftSkin DEFAULT_INSTANCE = new MinecraftSkin();
    private static final Parser<MinecraftSkin> PARSER = new AbstractParser<MinecraftSkin>(){

        @Override
        public MinecraftSkin parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = MinecraftSkin.newBuilder();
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

    private MinecraftSkin(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private MinecraftSkin() {
        super();
        this.textureId_ = "";
        this.model_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new MinecraftSkin();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SkinProto.internal_static_lunarclient_common_v1_MinecraftSkin_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SkinProto.internal_static_lunarclient_common_v1_MinecraftSkin_fieldAccessorTable.ensureFieldAccessorsInitialized(MinecraftSkin.class, Builder.class);
    }

    @Override
    public String getTextureId() {
        Object object = this.textureId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.textureId_ = string;
        return string;
    }

    @Override
    public ByteString getTextureIdBytes() {
        Object object = this.textureId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.textureId_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getModelValue() {
        return this.model_;
    }

    @Override
    public MinecraftSkinModel getModel() {
        MinecraftSkinModel minecraftSkinModel = MinecraftSkinModel.forNumber(this.model_);
        return minecraftSkinModel == null ? MinecraftSkinModel.UNRECOGNIZED : minecraftSkinModel;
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
        if (!GeneratedMessageV3.isStringEmpty(this.textureId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.textureId_);
        }
        if (this.model_ != MinecraftSkinModel.MINECRAFT_SKIN_MODEL_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(2, this.model_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.textureId_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.textureId_);
        }
        if (this.model_ != MinecraftSkinModel.MINECRAFT_SKIN_MODEL_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(2, this.model_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof MinecraftSkin)) {
            return super.equals(object);
        }
        MinecraftSkin minecraftSkin = (MinecraftSkin)object;
        if (!this.getTextureId().equals(minecraftSkin.getTextureId())) {
            return false;
        }
        if (this.model_ != minecraftSkin.model_) {
            return false;
        }
        return this.getUnknownFields().equals(minecraftSkin.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + MinecraftSkin.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getTextureId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.model_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static MinecraftSkin parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static MinecraftSkin parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static MinecraftSkin parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static MinecraftSkin parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static MinecraftSkin parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static MinecraftSkin parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static MinecraftSkin parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static MinecraftSkin parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static MinecraftSkin parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static MinecraftSkin parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static MinecraftSkin parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static MinecraftSkin parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return MinecraftSkin.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(MinecraftSkin minecraftSkin) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(minecraftSkin);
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

    public static MinecraftSkin getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<MinecraftSkin> parser() {
        return PARSER;
    }

    public Parser<MinecraftSkin> getParserForType() {
        return PARSER;
    }

    @Override
    public MinecraftSkin getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements MinecraftSkinOrBuilder {
        private int bitField0_;
        private Object textureId_ = "";
        private int model_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return SkinProto.internal_static_lunarclient_common_v1_MinecraftSkin_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SkinProto.internal_static_lunarclient_common_v1_MinecraftSkin_fieldAccessorTable.ensureFieldAccessorsInitialized(MinecraftSkin.class, Builder.class);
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
            this.textureId_ = "";
            this.model_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SkinProto.internal_static_lunarclient_common_v1_MinecraftSkin_descriptor;
        }

        @Override
        public MinecraftSkin getDefaultInstanceForType() {
            return MinecraftSkin.getDefaultInstance();
        }

        @Override
        public MinecraftSkin build() {
            MinecraftSkin minecraftSkin = this.buildPartial();
            if (!minecraftSkin.isInitialized()) {
                throw Builder.newUninitializedMessageException(minecraftSkin);
            }
            return minecraftSkin;
        }

        @Override
        public MinecraftSkin buildPartial() {
            MinecraftSkin minecraftSkin = new MinecraftSkin(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(minecraftSkin);
            }
            this.onBuilt();
            return minecraftSkin;
        }

        private void buildPartial0(MinecraftSkin minecraftSkin) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                minecraftSkin.textureId_ = this.textureId_;
            }
            if ((n & 2) != 0) {
                minecraftSkin.model_ = this.model_;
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
            if (message instanceof MinecraftSkin) {
                return this.mergeFrom((MinecraftSkin)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(MinecraftSkin minecraftSkin) {
            if (minecraftSkin == MinecraftSkin.getDefaultInstance()) {
                return this;
            }
            if (!minecraftSkin.getTextureId().isEmpty()) {
                this.textureId_ = minecraftSkin.textureId_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (minecraftSkin.model_ != 0) {
                this.setModelValue(minecraftSkin.getModelValue());
            }
            this.mergeUnknownFields(minecraftSkin.getUnknownFields());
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
                        case 10: {
                            this.textureId_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 16: {
                            this.model_ = codedInputStream.readEnum();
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
        public String getTextureId() {
            Object object = this.textureId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.textureId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getTextureIdBytes() {
            Object object = this.textureId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.textureId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setTextureId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.textureId_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearTextureId() {
            this.textureId_ = MinecraftSkin.getDefaultInstance().getTextureId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setTextureIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            MinecraftSkin.checkByteStringIsUtf8(byteString);
            this.textureId_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public int getModelValue() {
            return this.model_;
        }

        public Builder setModelValue(int n) {
            this.model_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public MinecraftSkinModel getModel() {
            MinecraftSkinModel minecraftSkinModel = MinecraftSkinModel.forNumber(this.model_);
            return minecraftSkinModel == null ? MinecraftSkinModel.UNRECOGNIZED : minecraftSkinModel;
        }

        public Builder setModel(MinecraftSkinModel minecraftSkinModel) {
            if (minecraftSkinModel == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 2;
            this.model_ = minecraftSkinModel.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearModel() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.model_ = 0;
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

