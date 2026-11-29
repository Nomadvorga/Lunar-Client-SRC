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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.Color;
import com.lunarclient.common.v1.ColorOrBuilder;
import com.lunarclient.common.v1.LocationProto;
import com.lunarclient.common.v1.PublicServerColorsOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PublicServerColors
extends GeneratedMessageV3
implements PublicServerColorsOrBuilder {
    final static private long serialVersionUID = 0L;
    private int bitField0_;
    public final static int PRIMARY_FIELD_NUMBER = 1;
    private Color primary_;
    public final static int SECONDARY_FIELD_NUMBER = 2;
    private Color secondary_;
    private byte memoizedIsInitialized = -1;
    final static private PublicServerColors DEFAULT_INSTANCE = new PublicServerColors();
    final static private Parser<PublicServerColors> PARSER = new AbstractParser<PublicServerColors>(){

        @Override
        public PublicServerColors com_lunarclient_common_v1_PublicServerColors_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PublicServerColors.newBuilder();
            try {
                builder.com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_PublicServerColors_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_PublicServerColors_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_PublicServerColors_buildPartial());
            }
            return builder.com_lunarclient_common_v1_PublicServerColors_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServerColors_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PublicServerColors(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PublicServerColors() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PublicServerColors();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return LocationProto.internal_static_lunarclient_common_v1_PublicServerColors_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return LocationProto.internal_static_lunarclient_common_v1_PublicServerColors_fieldAccessorTable.ensureFieldAccessorsInitialized(PublicServerColors.class, Builder.class);
    }

    @Override
    public boolean hasPrimary() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Color getPrimary() {
        return this.primary_ == null ? Color.getDefaultInstance() : this.primary_;
    }

    @Override
    public ColorOrBuilder getPrimaryOrBuilder() {
        return this.primary_ == null ? Color.getDefaultInstance() : this.primary_;
    }

    @Override
    public boolean hasSecondary() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Color getSecondary() {
        return this.secondary_ == null ? Color.getDefaultInstance() : this.secondary_;
    }

    @Override
    public ColorOrBuilder getSecondaryOrBuilder() {
        return this.secondary_ == null ? Color.getDefaultInstance() : this.secondary_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getPrimary());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getSecondary());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(1, this.getPrimary());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getSecondary());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PublicServerColors)) {
            return super.equals(object);
        }
        PublicServerColors publicServerColors = (PublicServerColors)object;
        if (this.hasPrimary() != publicServerColors.hasPrimary()) {
            return false;
        }
        if (this.hasPrimary() && !this.getPrimary().equals(publicServerColors.getPrimary())) {
            return false;
        }
        if (this.hasSecondary() != publicServerColors.hasSecondary()) {
            return false;
        }
        if (this.hasSecondary() && !this.getSecondary().equals(publicServerColors.getSecondary())) {
            return false;
        }
        return this.getUnknownFields().equals(publicServerColors.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PublicServerColors.getDescriptor().hashCode();
        if (this.hasPrimary()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPrimary().hashCode();
        }
        if (this.hasSecondary()) {
            n = 37 * n + 2;
            n = 53 * n + this.getSecondary().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PublicServerColors parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PublicServerColors parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PublicServerColors parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PublicServerColors parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PublicServerColors parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PublicServerColors parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PublicServerColors parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PublicServerColors parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PublicServerColors parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PublicServerColors parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PublicServerColors parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PublicServerColors parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_PublicServerColors$Builder_newBuilderForType() {
        return PublicServerColors.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_PublicServerColors$Builder_toBuilder();
    }

    public static Builder newBuilder(PublicServerColors publicServerColors) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_PublicServerColors$Builder_toBuilder().mergeFrom(publicServerColors);
    }

    @Override
    public Builder com_lunarclient_common_v1_PublicServerColors$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_PublicServerColors$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PublicServerColors getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PublicServerColors> parser() {
        return PARSER;
    }

    public Parser<PublicServerColors> getParserForType() {
        return PARSER;
    }

    @Override
    public PublicServerColors com_lunarclient_common_v1_PublicServerColors_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_PublicServerColors$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_PublicServerColors$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_PublicServerColors$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_PublicServerColors$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_PublicServerColors$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_PublicServerColors_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_PublicServerColors_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PublicServerColorsOrBuilder {
        private int bitField0_;
        private Color primary_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> primaryBuilder_;
        private Color secondary_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> secondaryBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServerColors_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServerColors_fieldAccessorTable.ensureFieldAccessorsInitialized(PublicServerColors.class, Builder.class);
        }

        private Builder() {
            super();
            this.maybeForceBuilderInitialization();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (alwaysUseFieldBuilders) {
                this.getPrimaryFieldBuilder();
                this.getSecondaryFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.primary_ = null;
            if (this.primaryBuilder_ != null) {
                this.primaryBuilder_.dispose();
                this.primaryBuilder_ = null;
            }
            this.secondary_ = null;
            if (this.secondaryBuilder_ != null) {
                this.secondaryBuilder_.dispose();
                this.secondaryBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServerColors_descriptor;
        }

        @Override
        public PublicServerColors com_lunarclient_common_v1_PublicServerColors_getDefaultInstanceForType() {
            return PublicServerColors.getDefaultInstance();
        }

        @Override
        public PublicServerColors com_lunarclient_common_v1_PublicServerColors_build() {
            PublicServerColors publicServerColors = this.com_lunarclient_common_v1_PublicServerColors_buildPartial();
            if (!publicServerColors.isInitialized()) {
                throw Builder.newUninitializedMessageException(publicServerColors);
            }
            return publicServerColors;
        }

        @Override
        public PublicServerColors com_lunarclient_common_v1_PublicServerColors_buildPartial() {
            PublicServerColors publicServerColors = new PublicServerColors(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(publicServerColors);
            }
            this.onBuilt();
            return publicServerColors;
        }

        private void buildPartial0(PublicServerColors publicServerColors) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                publicServerColors.primary_ = this.primaryBuilder_ == null ? this.primary_ : this.primaryBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                publicServerColors.secondary_ = this.secondaryBuilder_ == null ? this.secondary_ : this.secondaryBuilder_.build();
                n2 |= 2;
            }
            PublicServerColors publicServerColors2 = publicServerColors;
            publicServerColors2.bitField0_ = publicServerColors2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(Message message) {
            if (message instanceof PublicServerColors) {
                return this.mergeFrom((PublicServerColors)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PublicServerColors publicServerColors) {
            if (publicServerColors == PublicServerColors.getDefaultInstance()) {
                return this;
            }
            if (publicServerColors.hasPrimary()) {
                this.mergePrimary(publicServerColors.getPrimary());
            }
            if (publicServerColors.hasSecondary()) {
                this.mergeSecondary(publicServerColors.getSecondary());
            }
            this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeUnknownFields(publicServerColors.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getPrimaryFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getSecondaryFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasPrimary() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Color getPrimary() {
            if (this.primaryBuilder_ == null) {
                return this.primary_ == null ? Color.getDefaultInstance() : this.primary_;
            }
            return this.primaryBuilder_.getMessage();
        }

        public Builder setPrimary(Color color) {
            if (this.primaryBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.primary_ = color;
            } else {
                this.primaryBuilder_.setMessage(color);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPrimary(Color.Builder builder) {
            if (this.primaryBuilder_ == null) {
                this.primary_ = builder.com_lunarclient_common_v1_Color_build();
            } else {
                this.primaryBuilder_.setMessage(builder.com_lunarclient_common_v1_Color_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePrimary(Color color) {
            if (this.primaryBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.primary_ != null && this.primary_ != Color.getDefaultInstance()) {
                    this.getPrimaryBuilder().mergeFrom(color);
                } else {
                    this.primary_ = color;
                }
            } else {
                this.primaryBuilder_.mergeFrom(color);
            }
            if (this.primary_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPrimary() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.primary_ = null;
            if (this.primaryBuilder_ != null) {
                this.primaryBuilder_.dispose();
                this.primaryBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getPrimaryBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getPrimaryFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getPrimaryOrBuilder() {
            if (this.primaryBuilder_ != null) {
                return this.primaryBuilder_.getMessageOrBuilder();
            }
            return this.primary_ == null ? Color.getDefaultInstance() : this.primary_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getPrimaryFieldBuilder() {
            if (this.primaryBuilder_ == null) {
                this.primaryBuilder_ = new SingleFieldBuilderV3(this.getPrimary(), this.getParentForChildren(), this.isClean());
                this.primary_ = null;
            }
            return this.primaryBuilder_;
        }

        @Override
        public boolean hasSecondary() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Color getSecondary() {
            if (this.secondaryBuilder_ == null) {
                return this.secondary_ == null ? Color.getDefaultInstance() : this.secondary_;
            }
            return this.secondaryBuilder_.getMessage();
        }

        public Builder setSecondary(Color color) {
            if (this.secondaryBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.secondary_ = color;
            } else {
                this.secondaryBuilder_.setMessage(color);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setSecondary(Color.Builder builder) {
            if (this.secondaryBuilder_ == null) {
                this.secondary_ = builder.com_lunarclient_common_v1_Color_build();
            } else {
                this.secondaryBuilder_.setMessage(builder.com_lunarclient_common_v1_Color_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeSecondary(Color color) {
            if (this.secondaryBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.secondary_ != null && this.secondary_ != Color.getDefaultInstance()) {
                    this.getSecondaryBuilder().mergeFrom(color);
                } else {
                    this.secondary_ = color;
                }
            } else {
                this.secondaryBuilder_.mergeFrom(color);
            }
            if (this.secondary_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearSecondary() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.secondary_ = null;
            if (this.secondaryBuilder_ != null) {
                this.secondaryBuilder_.dispose();
                this.secondaryBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getSecondaryBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getSecondaryFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getSecondaryOrBuilder() {
            if (this.secondaryBuilder_ != null) {
                return this.secondaryBuilder_.getMessageOrBuilder();
            }
            return this.secondary_ == null ? Color.getDefaultInstance() : this.secondary_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getSecondaryFieldBuilder() {
            if (this.secondaryBuilder_ == null) {
                this.secondaryBuilder_ = new SingleFieldBuilderV3(this.getSecondary(), this.getParentForChildren(), this.isClean());
                this.secondary_ = null;
            }
            return this.secondaryBuilder_;
        }

        @Override
        public final Builder com_lunarclient_common_v1_PublicServerColors$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_PublicServerColors$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_PublicServerColors_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_PublicServerColors_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_PublicServerColors_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_PublicServerColors_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_PublicServerColors_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_PublicServerColors_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_PublicServerColors$Builder_clone();
        }
    }
}

