/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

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
import com.lunarclient.apollo.cosmetic.v1.HatOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class HatOptions
extends GeneratedMessageV3
implements HatOptionsOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int SHOW_OVER_HELMET_FIELD_NUMBER = 1;
    private boolean showOverHelmet_ = false;
    public static final int SHOW_OVER_SKIN_LAYER_FIELD_NUMBER = 2;
    private boolean showOverSkinLayer_ = false;
    public static final int HEIGHT_OFFSET_FIELD_NUMBER = 3;
    private float heightOffset_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    private static final HatOptions DEFAULT_INSTANCE = new HatOptions();
    private static final Parser<HatOptions> PARSER = new AbstractParser<HatOptions>(){

        @Override
        public HatOptions com_lunarclient_apollo_cosmetic_v1_HatOptions_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = HatOptions.newBuilder();
            try {
                builder.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial());
            }
            return builder.com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private HatOptions(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private HatOptions() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new HatOptions();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_HatOptions_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_HatOptions_fieldAccessorTable.ensureFieldAccessorsInitialized(HatOptions.class, Builder.class);
    }

    @Override
    public boolean getShowOverHelmet() {
        return this.showOverHelmet_;
    }

    @Override
    public boolean getShowOverSkinLayer() {
        return this.showOverSkinLayer_;
    }

    @Override
    public float getHeightOffset() {
        return this.heightOffset_;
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
        if (this.showOverHelmet_) {
            codedOutputStream.writeBool(1, this.showOverHelmet_);
        }
        if (this.showOverSkinLayer_) {
            codedOutputStream.writeBool(2, this.showOverSkinLayer_);
        }
        if (Float.floatToRawIntBits(this.heightOffset_) != 0) {
            codedOutputStream.writeFloat(3, this.heightOffset_);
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
        if (this.showOverHelmet_) {
            n += CodedOutputStream.computeBoolSize(1, this.showOverHelmet_);
        }
        if (this.showOverSkinLayer_) {
            n += CodedOutputStream.computeBoolSize(2, this.showOverSkinLayer_);
        }
        if (Float.floatToRawIntBits(this.heightOffset_) != 0) {
            n += CodedOutputStream.computeFloatSize(3, this.heightOffset_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof HatOptions)) {
            return super.equals(object);
        }
        HatOptions hatOptions = (HatOptions)object;
        if (this.getShowOverHelmet() != hatOptions.getShowOverHelmet()) {
            return false;
        }
        if (this.getShowOverSkinLayer() != hatOptions.getShowOverSkinLayer()) {
            return false;
        }
        if (Float.floatToIntBits(this.getHeightOffset()) != Float.floatToIntBits(hatOptions.getHeightOffset())) {
            return false;
        }
        return this.getUnknownFields().equals(hatOptions.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + HatOptions.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + Internal.hashBoolean(this.getShowOverHelmet());
        n = 37 * n + 2;
        n = 53 * n + Internal.hashBoolean(this.getShowOverSkinLayer());
        n = 37 * n + 3;
        n = 53 * n + Float.floatToIntBits(this.getHeightOffset());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static HatOptions parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static HatOptions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static HatOptions parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static HatOptions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static HatOptions parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static HatOptions parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static HatOptions parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static HatOptions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static HatOptions parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static HatOptions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static HatOptions parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static HatOptions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_newBuilderForType() {
        return HatOptions.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_toBuilder();
    }

    public static Builder newBuilder(HatOptions hatOptions) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_toBuilder().mergeFrom(hatOptions);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static HatOptions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<HatOptions> parser() {
        return PARSER;
    }

    public Parser<HatOptions> getParserForType() {
        return PARSER;
    }

    @Override
    public HatOptions com_lunarclient_apollo_cosmetic_v1_HatOptions_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements HatOptionsOrBuilder {
        private int bitField0_;
        private boolean showOverHelmet_;
        private boolean showOverSkinLayer_;
        private float heightOffset_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_HatOptions_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_HatOptions_fieldAccessorTable.ensureFieldAccessorsInitialized(HatOptions.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.showOverHelmet_ = false;
            this.showOverSkinLayer_ = false;
            this.heightOffset_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_HatOptions_descriptor;
        }

        @Override
        public HatOptions com_lunarclient_apollo_cosmetic_v1_HatOptions_getDefaultInstanceForType() {
            return HatOptions.getDefaultInstance();
        }

        @Override
        public HatOptions com_lunarclient_apollo_cosmetic_v1_HatOptions_build() {
            HatOptions hatOptions = this.com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial();
            if (!hatOptions.isInitialized()) {
                throw Builder.newUninitializedMessageException(hatOptions);
            }
            return hatOptions;
        }

        @Override
        public HatOptions com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial() {
            HatOptions hatOptions = new HatOptions(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(hatOptions);
            }
            this.onBuilt();
            return hatOptions;
        }

        private void buildPartial0(HatOptions hatOptions) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                hatOptions.showOverHelmet_ = this.showOverHelmet_;
            }
            if ((n & 2) != 0) {
                hatOptions.showOverSkinLayer_ = this.showOverSkinLayer_;
            }
            if ((n & 4) != 0) {
                hatOptions.heightOffset_ = this.heightOffset_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(Message message) {
            if (message instanceof HatOptions) {
                return this.mergeFrom((HatOptions)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(HatOptions hatOptions) {
            if (hatOptions == HatOptions.getDefaultInstance()) {
                return this;
            }
            if (hatOptions.getShowOverHelmet()) {
                this.setShowOverHelmet(hatOptions.getShowOverHelmet());
            }
            if (hatOptions.getShowOverSkinLayer()) {
                this.setShowOverSkinLayer(hatOptions.getShowOverSkinLayer());
            }
            if (hatOptions.getHeightOffset() != 0.0f) {
                this.setHeightOffset(hatOptions.getHeightOffset());
            }
            this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeUnknownFields(hatOptions.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.showOverHelmet_ = codedInputStream.readBool();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            this.showOverSkinLayer_ = codedInputStream.readBool();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 29: {
                            this.heightOffset_ = codedInputStream.readFloat();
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
        public boolean getShowOverHelmet() {
            return this.showOverHelmet_;
        }

        public Builder setShowOverHelmet(boolean bl) {
            this.showOverHelmet_ = bl;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverHelmet() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.showOverHelmet_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverSkinLayer() {
            return this.showOverSkinLayer_;
        }

        public Builder setShowOverSkinLayer(boolean bl) {
            this.showOverSkinLayer_ = bl;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverSkinLayer() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.showOverSkinLayer_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public float getHeightOffset() {
            return this.heightOffset_;
        }

        public Builder setHeightOffset(float f) {
            this.heightOffset_ = f;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearHeightOffset() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.heightOffset_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_HatOptions$Builder_clone();
        }
    }
}

