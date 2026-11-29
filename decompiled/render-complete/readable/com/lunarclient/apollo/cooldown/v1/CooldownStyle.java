/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cooldown.v1;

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
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.cooldown.v1.CooldownStyleOrBuilder;
import com.lunarclient.apollo.cooldown.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class CooldownStyle
extends GeneratedMessageV3
implements CooldownStyleOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int CIRCLE_START_COLOR_FIELD_NUMBER = 1;
    private Color circleStartColor_;
    public static final int CIRCLE_END_COLOR_FIELD_NUMBER = 2;
    private Color circleEndColor_;
    public static final int CIRCLE_EDGE_COLOR_FIELD_NUMBER = 3;
    private Color circleEdgeColor_;
    public static final int TEXT_COLOR_FIELD_NUMBER = 4;
    private Color textColor_;
    private byte memoizedIsInitialized = -1;
    private static final CooldownStyle DEFAULT_INSTANCE = new CooldownStyle();
    private static final Parser<CooldownStyle> PARSER = new AbstractParser<CooldownStyle>(){

        @Override
        public CooldownStyle com_lunarclient_apollo_cooldown_v1_CooldownStyle_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = CooldownStyle.newBuilder();
            try {
                builder.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_cooldown_v1_CooldownStyle_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_cooldown_v1_CooldownStyle_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_cooldown_v1_CooldownStyle_buildPartial());
            }
            return builder.com_lunarclient_apollo_cooldown_v1_CooldownStyle_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private CooldownStyle(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private CooldownStyle() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new CooldownStyle();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_CooldownStyle_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_CooldownStyle_fieldAccessorTable.ensureFieldAccessorsInitialized(CooldownStyle.class, Builder.class);
    }

    @Override
    public boolean hasCircleStartColor() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Color getCircleStartColor() {
        return this.circleStartColor_ == null ? Color.getDefaultInstance() : this.circleStartColor_;
    }

    @Override
    public ColorOrBuilder getCircleStartColorOrBuilder() {
        return this.circleStartColor_ == null ? Color.getDefaultInstance() : this.circleStartColor_;
    }

    @Override
    public boolean hasCircleEndColor() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Color getCircleEndColor() {
        return this.circleEndColor_ == null ? Color.getDefaultInstance() : this.circleEndColor_;
    }

    @Override
    public ColorOrBuilder getCircleEndColorOrBuilder() {
        return this.circleEndColor_ == null ? Color.getDefaultInstance() : this.circleEndColor_;
    }

    @Override
    public boolean hasCircleEdgeColor() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public Color getCircleEdgeColor() {
        return this.circleEdgeColor_ == null ? Color.getDefaultInstance() : this.circleEdgeColor_;
    }

    @Override
    public ColorOrBuilder getCircleEdgeColorOrBuilder() {
        return this.circleEdgeColor_ == null ? Color.getDefaultInstance() : this.circleEdgeColor_;
    }

    @Override
    public boolean hasTextColor() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override
    public Color getTextColor() {
        return this.textColor_ == null ? Color.getDefaultInstance() : this.textColor_;
    }

    @Override
    public ColorOrBuilder getTextColorOrBuilder() {
        return this.textColor_ == null ? Color.getDefaultInstance() : this.textColor_;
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
            codedOutputStream.writeMessage(1, this.getCircleStartColor());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getCircleEndColor());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(3, this.getCircleEdgeColor());
        }
        if ((this.bitField0_ & 8) != 0) {
            codedOutputStream.writeMessage(4, this.getTextColor());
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
            n += CodedOutputStream.computeMessageSize(1, this.getCircleStartColor());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getCircleEndColor());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getCircleEdgeColor());
        }
        if ((this.bitField0_ & 8) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getTextColor());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CooldownStyle)) {
            return super.equals(object);
        }
        CooldownStyle cooldownStyle = (CooldownStyle)object;
        if (this.hasCircleStartColor() != cooldownStyle.hasCircleStartColor()) {
            return false;
        }
        if (this.hasCircleStartColor() && !this.getCircleStartColor().equals(cooldownStyle.getCircleStartColor())) {
            return false;
        }
        if (this.hasCircleEndColor() != cooldownStyle.hasCircleEndColor()) {
            return false;
        }
        if (this.hasCircleEndColor() && !this.getCircleEndColor().equals(cooldownStyle.getCircleEndColor())) {
            return false;
        }
        if (this.hasCircleEdgeColor() != cooldownStyle.hasCircleEdgeColor()) {
            return false;
        }
        if (this.hasCircleEdgeColor() && !this.getCircleEdgeColor().equals(cooldownStyle.getCircleEdgeColor())) {
            return false;
        }
        if (this.hasTextColor() != cooldownStyle.hasTextColor()) {
            return false;
        }
        if (this.hasTextColor() && !this.getTextColor().equals(cooldownStyle.getTextColor())) {
            return false;
        }
        return this.getUnknownFields().equals(cooldownStyle.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + CooldownStyle.getDescriptor().hashCode();
        if (this.hasCircleStartColor()) {
            n = 37 * n + 1;
            n = 53 * n + this.getCircleStartColor().hashCode();
        }
        if (this.hasCircleEndColor()) {
            n = 37 * n + 2;
            n = 53 * n + this.getCircleEndColor().hashCode();
        }
        if (this.hasCircleEdgeColor()) {
            n = 37 * n + 3;
            n = 53 * n + this.getCircleEdgeColor().hashCode();
        }
        if (this.hasTextColor()) {
            n = 37 * n + 4;
            n = 53 * n + this.getTextColor().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static CooldownStyle parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static CooldownStyle parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CooldownStyle parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static CooldownStyle parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static CooldownStyle parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static CooldownStyle parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static CooldownStyle parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static CooldownStyle parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CooldownStyle parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CooldownStyle parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CooldownStyle parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CooldownStyle parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_newBuilderForType() {
        return CooldownStyle.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_toBuilder();
    }

    public static Builder newBuilder(CooldownStyle cooldownStyle) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_toBuilder().mergeFrom(cooldownStyle);
    }

    @Override
    public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static CooldownStyle getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<CooldownStyle> parser() {
        return PARSER;
    }

    public Parser<CooldownStyle> getParserForType() {
        return PARSER;
    }

    @Override
    public CooldownStyle com_lunarclient_apollo_cooldown_v1_CooldownStyle_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements CooldownStyleOrBuilder {
        private int bitField0_;
        private Color circleStartColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> circleStartColorBuilder_;
        private Color circleEndColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> circleEndColorBuilder_;
        private Color circleEdgeColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> circleEdgeColorBuilder_;
        private Color textColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> textColorBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_CooldownStyle_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_CooldownStyle_fieldAccessorTable.ensureFieldAccessorsInitialized(CooldownStyle.class, Builder.class);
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
                this.getCircleStartColorFieldBuilder();
                this.getCircleEndColorFieldBuilder();
                this.getCircleEdgeColorFieldBuilder();
                this.getTextColorFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.circleStartColor_ = null;
            if (this.circleStartColorBuilder_ != null) {
                this.circleStartColorBuilder_.dispose();
                this.circleStartColorBuilder_ = null;
            }
            this.circleEndColor_ = null;
            if (this.circleEndColorBuilder_ != null) {
                this.circleEndColorBuilder_.dispose();
                this.circleEndColorBuilder_ = null;
            }
            this.circleEdgeColor_ = null;
            if (this.circleEdgeColorBuilder_ != null) {
                this.circleEdgeColorBuilder_.dispose();
                this.circleEdgeColorBuilder_ = null;
            }
            this.textColor_ = null;
            if (this.textColorBuilder_ != null) {
                this.textColorBuilder_.dispose();
                this.textColorBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_CooldownStyle_descriptor;
        }

        @Override
        public CooldownStyle com_lunarclient_apollo_cooldown_v1_CooldownStyle_getDefaultInstanceForType() {
            return CooldownStyle.getDefaultInstance();
        }

        @Override
        public CooldownStyle com_lunarclient_apollo_cooldown_v1_CooldownStyle_build() {
            CooldownStyle cooldownStyle = this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_buildPartial();
            if (!cooldownStyle.isInitialized()) {
                throw Builder.newUninitializedMessageException(cooldownStyle);
            }
            return cooldownStyle;
        }

        @Override
        public CooldownStyle com_lunarclient_apollo_cooldown_v1_CooldownStyle_buildPartial() {
            CooldownStyle cooldownStyle = new CooldownStyle(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(cooldownStyle);
            }
            this.onBuilt();
            return cooldownStyle;
        }

        private void buildPartial0(CooldownStyle cooldownStyle) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                cooldownStyle.circleStartColor_ = this.circleStartColorBuilder_ == null ? this.circleStartColor_ : this.circleStartColorBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                cooldownStyle.circleEndColor_ = this.circleEndColorBuilder_ == null ? this.circleEndColor_ : this.circleEndColorBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                cooldownStyle.circleEdgeColor_ = this.circleEdgeColorBuilder_ == null ? this.circleEdgeColor_ : this.circleEdgeColorBuilder_.build();
                n2 |= 4;
            }
            if ((n & 8) != 0) {
                cooldownStyle.textColor_ = this.textColorBuilder_ == null ? this.textColor_ : this.textColorBuilder_.build();
                n2 |= 8;
            }
            CooldownStyle cooldownStyle2 = cooldownStyle;
            cooldownStyle2.bitField0_ = cooldownStyle2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(Message message) {
            if (message instanceof CooldownStyle) {
                return this.mergeFrom((CooldownStyle)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CooldownStyle cooldownStyle) {
            if (cooldownStyle == CooldownStyle.getDefaultInstance()) {
                return this;
            }
            if (cooldownStyle.hasCircleStartColor()) {
                this.mergeCircleStartColor(cooldownStyle.getCircleStartColor());
            }
            if (cooldownStyle.hasCircleEndColor()) {
                this.mergeCircleEndColor(cooldownStyle.getCircleEndColor());
            }
            if (cooldownStyle.hasCircleEdgeColor()) {
                this.mergeCircleEdgeColor(cooldownStyle.getCircleEdgeColor());
            }
            if (cooldownStyle.hasTextColor()) {
                this.mergeTextColor(cooldownStyle.getTextColor());
            }
            this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeUnknownFields(cooldownStyle.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getCircleStartColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getCircleEndColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getCircleEdgeColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getTextColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block12;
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
        public boolean hasCircleStartColor() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Color getCircleStartColor() {
            if (this.circleStartColorBuilder_ == null) {
                return this.circleStartColor_ == null ? Color.getDefaultInstance() : this.circleStartColor_;
            }
            return this.circleStartColorBuilder_.getMessage();
        }

        public Builder setCircleStartColor(Color color) {
            if (this.circleStartColorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.circleStartColor_ = color;
            } else {
                this.circleStartColorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setCircleStartColor(Color.Builder builder) {
            if (this.circleStartColorBuilder_ == null) {
                this.circleStartColor_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.circleStartColorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeCircleStartColor(Color color) {
            if (this.circleStartColorBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.circleStartColor_ != null && this.circleStartColor_ != Color.getDefaultInstance()) {
                    this.getCircleStartColorBuilder().mergeFrom(color);
                } else {
                    this.circleStartColor_ = color;
                }
            } else {
                this.circleStartColorBuilder_.mergeFrom(color);
            }
            if (this.circleStartColor_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearCircleStartColor() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.circleStartColor_ = null;
            if (this.circleStartColorBuilder_ != null) {
                this.circleStartColorBuilder_.dispose();
                this.circleStartColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getCircleStartColorBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getCircleStartColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getCircleStartColorOrBuilder() {
            if (this.circleStartColorBuilder_ != null) {
                return this.circleStartColorBuilder_.getMessageOrBuilder();
            }
            return this.circleStartColor_ == null ? Color.getDefaultInstance() : this.circleStartColor_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getCircleStartColorFieldBuilder() {
            if (this.circleStartColorBuilder_ == null) {
                this.circleStartColorBuilder_ = new SingleFieldBuilderV3(this.getCircleStartColor(), this.getParentForChildren(), this.isClean());
                this.circleStartColor_ = null;
            }
            return this.circleStartColorBuilder_;
        }

        @Override
        public boolean hasCircleEndColor() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Color getCircleEndColor() {
            if (this.circleEndColorBuilder_ == null) {
                return this.circleEndColor_ == null ? Color.getDefaultInstance() : this.circleEndColor_;
            }
            return this.circleEndColorBuilder_.getMessage();
        }

        public Builder setCircleEndColor(Color color) {
            if (this.circleEndColorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.circleEndColor_ = color;
            } else {
                this.circleEndColorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setCircleEndColor(Color.Builder builder) {
            if (this.circleEndColorBuilder_ == null) {
                this.circleEndColor_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.circleEndColorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeCircleEndColor(Color color) {
            if (this.circleEndColorBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.circleEndColor_ != null && this.circleEndColor_ != Color.getDefaultInstance()) {
                    this.getCircleEndColorBuilder().mergeFrom(color);
                } else {
                    this.circleEndColor_ = color;
                }
            } else {
                this.circleEndColorBuilder_.mergeFrom(color);
            }
            if (this.circleEndColor_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearCircleEndColor() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.circleEndColor_ = null;
            if (this.circleEndColorBuilder_ != null) {
                this.circleEndColorBuilder_.dispose();
                this.circleEndColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getCircleEndColorBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getCircleEndColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getCircleEndColorOrBuilder() {
            if (this.circleEndColorBuilder_ != null) {
                return this.circleEndColorBuilder_.getMessageOrBuilder();
            }
            return this.circleEndColor_ == null ? Color.getDefaultInstance() : this.circleEndColor_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getCircleEndColorFieldBuilder() {
            if (this.circleEndColorBuilder_ == null) {
                this.circleEndColorBuilder_ = new SingleFieldBuilderV3(this.getCircleEndColor(), this.getParentForChildren(), this.isClean());
                this.circleEndColor_ = null;
            }
            return this.circleEndColorBuilder_;
        }

        @Override
        public boolean hasCircleEdgeColor() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Color getCircleEdgeColor() {
            if (this.circleEdgeColorBuilder_ == null) {
                return this.circleEdgeColor_ == null ? Color.getDefaultInstance() : this.circleEdgeColor_;
            }
            return this.circleEdgeColorBuilder_.getMessage();
        }

        public Builder setCircleEdgeColor(Color color) {
            if (this.circleEdgeColorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.circleEdgeColor_ = color;
            } else {
                this.circleEdgeColorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setCircleEdgeColor(Color.Builder builder) {
            if (this.circleEdgeColorBuilder_ == null) {
                this.circleEdgeColor_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.circleEdgeColorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeCircleEdgeColor(Color color) {
            if (this.circleEdgeColorBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.circleEdgeColor_ != null && this.circleEdgeColor_ != Color.getDefaultInstance()) {
                    this.getCircleEdgeColorBuilder().mergeFrom(color);
                } else {
                    this.circleEdgeColor_ = color;
                }
            } else {
                this.circleEdgeColorBuilder_.mergeFrom(color);
            }
            if (this.circleEdgeColor_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearCircleEdgeColor() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.circleEdgeColor_ = null;
            if (this.circleEdgeColorBuilder_ != null) {
                this.circleEdgeColorBuilder_.dispose();
                this.circleEdgeColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getCircleEdgeColorBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getCircleEdgeColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getCircleEdgeColorOrBuilder() {
            if (this.circleEdgeColorBuilder_ != null) {
                return this.circleEdgeColorBuilder_.getMessageOrBuilder();
            }
            return this.circleEdgeColor_ == null ? Color.getDefaultInstance() : this.circleEdgeColor_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getCircleEdgeColorFieldBuilder() {
            if (this.circleEdgeColorBuilder_ == null) {
                this.circleEdgeColorBuilder_ = new SingleFieldBuilderV3(this.getCircleEdgeColor(), this.getParentForChildren(), this.isClean());
                this.circleEdgeColor_ = null;
            }
            return this.circleEdgeColorBuilder_;
        }

        @Override
        public boolean hasTextColor() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override
        public Color getTextColor() {
            if (this.textColorBuilder_ == null) {
                return this.textColor_ == null ? Color.getDefaultInstance() : this.textColor_;
            }
            return this.textColorBuilder_.getMessage();
        }

        public Builder setTextColor(Color color) {
            if (this.textColorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.textColor_ = color;
            } else {
                this.textColorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setTextColor(Color.Builder builder) {
            if (this.textColorBuilder_ == null) {
                this.textColor_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.textColorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeTextColor(Color color) {
            if (this.textColorBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.textColor_ != null && this.textColor_ != Color.getDefaultInstance()) {
                    this.getTextColorBuilder().mergeFrom(color);
                } else {
                    this.textColor_ = color;
                }
            } else {
                this.textColorBuilder_.mergeFrom(color);
            }
            if (this.textColor_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearTextColor() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.textColor_ = null;
            if (this.textColorBuilder_ != null) {
                this.textColorBuilder_.dispose();
                this.textColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getTextColorBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return this.getTextColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getTextColorOrBuilder() {
            if (this.textColorBuilder_ != null) {
                return this.textColorBuilder_.getMessageOrBuilder();
            }
            return this.textColor_ == null ? Color.getDefaultInstance() : this.textColor_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getTextColorFieldBuilder() {
            if (this.textColorBuilder_ == null) {
                this.textColorBuilder_ = new SingleFieldBuilderV3(this.getTextColor(), this.getParentForChildren(), this.isClean());
                this.textColor_ = null;
            }
            return this.textColorBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_CooldownStyle$Builder_clone();
        }
    }
}

