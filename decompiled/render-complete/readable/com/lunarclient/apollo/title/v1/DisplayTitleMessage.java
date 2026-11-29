/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.title.v1;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.Duration;
import com.google.protobuf.DurationOrBuilder;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Component;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.title.v1.DisplayTitleMessageOrBuilder;
import com.lunarclient.apollo.title.v1.SchemaProto;
import com.lunarclient.apollo.title.v1.TitleType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayTitleMessage
extends GeneratedMessageV3
implements DisplayTitleMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int TITLE_TYPE_FIELD_NUMBER = 1;
    private int titleType_ = 0;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private Component message_;
    public static final int SCALE_FIELD_NUMBER = 3;
    private float scale_ = 0.0f;
    public static final int FADE_IN_TIME_FIELD_NUMBER = 4;
    private Duration fadeInTime_;
    public static final int DISPLAY_TIME_FIELD_NUMBER = 5;
    private Duration displayTime_;
    public static final int FADE_OUT_TIME_FIELD_NUMBER = 6;
    private Duration fadeOutTime_;
    public static final int ADVENTURE_JSON_MESSAGE_FIELD_NUMBER = 7;
    volatile private Object adventureJsonMessage_ = "";
    public static final int INTERPOLATION_SCALE_FIELD_NUMBER = 8;
    private float interpolationScale_ = 0.0f;
    public static final int INTERPOLATION_RATE_FIELD_NUMBER = 9;
    private float interpolationRate_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    private static final DisplayTitleMessage DEFAULT_INSTANCE = new DisplayTitleMessage();
    private static final Parser<DisplayTitleMessage> PARSER = new AbstractParser<DisplayTitleMessage>(){

        @Override
        public DisplayTitleMessage com_lunarclient_apollo_title_v1_DisplayTitleMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayTitleMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_title_v1_DisplayTitleMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_title_v1_DisplayTitleMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_title_v1_DisplayTitleMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_title_v1_DisplayTitleMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayTitleMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayTitleMessage() {
        super();
        this.titleType_ = 0;
        this.adventureJsonMessage_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayTitleMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_title_v1_DisplayTitleMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_title_v1_DisplayTitleMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayTitleMessage.class, Builder.class);
    }

    @Override
    public int getTitleTypeValue() {
        return this.titleType_;
    }

    @Override
    public TitleType getTitleType() {
        TitleType titleType = TitleType.forNumber(this.titleType_);
        return titleType == null ? TitleType.UNRECOGNIZED : titleType;
    }

    @Override
    @Deprecated
    public boolean hasMessage() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    @Deprecated
    public Component getMessage() {
        return this.message_ == null ? Component.getDefaultInstance() : this.message_;
    }

    @Override
    @Deprecated
    public ComponentOrBuilder getMessageOrBuilder() {
        return this.message_ == null ? Component.getDefaultInstance() : this.message_;
    }

    @Override
    public float getScale() {
        return this.scale_;
    }

    @Override
    public boolean hasFadeInTime() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Duration getFadeInTime() {
        return this.fadeInTime_ == null ? Duration.getDefaultInstance() : this.fadeInTime_;
    }

    @Override
    public DurationOrBuilder getFadeInTimeOrBuilder() {
        return this.fadeInTime_ == null ? Duration.getDefaultInstance() : this.fadeInTime_;
    }

    @Override
    public boolean hasDisplayTime() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public Duration getDisplayTime() {
        return this.displayTime_ == null ? Duration.getDefaultInstance() : this.displayTime_;
    }

    @Override
    public DurationOrBuilder getDisplayTimeOrBuilder() {
        return this.displayTime_ == null ? Duration.getDefaultInstance() : this.displayTime_;
    }

    @Override
    public boolean hasFadeOutTime() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override
    public Duration getFadeOutTime() {
        return this.fadeOutTime_ == null ? Duration.getDefaultInstance() : this.fadeOutTime_;
    }

    @Override
    public DurationOrBuilder getFadeOutTimeOrBuilder() {
        return this.fadeOutTime_ == null ? Duration.getDefaultInstance() : this.fadeOutTime_;
    }

    @Override
    public String getAdventureJsonMessage() {
        Object object = this.adventureJsonMessage_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.adventureJsonMessage_ = string;
        return string;
    }

    @Override
    public ByteString getAdventureJsonMessageBytes() {
        Object object = this.adventureJsonMessage_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.adventureJsonMessage_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public float getInterpolationScale() {
        return this.interpolationScale_;
    }

    @Override
    public float getInterpolationRate() {
        return this.interpolationRate_;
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
        if (this.titleType_ != TitleType.TITLE_TYPE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.titleType_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getMessage());
        }
        if (Float.floatToRawIntBits(this.scale_) != 0) {
            codedOutputStream.writeFloat(3, this.scale_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(4, this.getFadeInTime());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(5, this.getDisplayTime());
        }
        if ((this.bitField0_ & 8) != 0) {
            codedOutputStream.writeMessage(6, this.getFadeOutTime());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.adventureJsonMessage_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 7, this.adventureJsonMessage_);
        }
        if (Float.floatToRawIntBits(this.interpolationScale_) != 0) {
            codedOutputStream.writeFloat(8, this.interpolationScale_);
        }
        if (Float.floatToRawIntBits(this.interpolationRate_) != 0) {
            codedOutputStream.writeFloat(9, this.interpolationRate_);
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
        if (this.titleType_ != TitleType.TITLE_TYPE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.titleType_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getMessage());
        }
        if (Float.floatToRawIntBits(this.scale_) != 0) {
            n += CodedOutputStream.computeFloatSize(3, this.scale_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getFadeInTime());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(5, this.getDisplayTime());
        }
        if ((this.bitField0_ & 8) != 0) {
            n += CodedOutputStream.computeMessageSize(6, this.getFadeOutTime());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.adventureJsonMessage_)) {
            n += GeneratedMessageV3.computeStringSize(7, this.adventureJsonMessage_);
        }
        if (Float.floatToRawIntBits(this.interpolationScale_) != 0) {
            n += CodedOutputStream.computeFloatSize(8, this.interpolationScale_);
        }
        if (Float.floatToRawIntBits(this.interpolationRate_) != 0) {
            n += CodedOutputStream.computeFloatSize(9, this.interpolationRate_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayTitleMessage)) {
            return super.equals(object);
        }
        DisplayTitleMessage displayTitleMessage = (DisplayTitleMessage)object;
        if (this.titleType_ != displayTitleMessage.titleType_) {
            return false;
        }
        if (this.hasMessage() != displayTitleMessage.hasMessage()) {
            return false;
        }
        if (this.hasMessage() && !this.getMessage().equals(displayTitleMessage.getMessage())) {
            return false;
        }
        if (Float.floatToIntBits(this.getScale()) != Float.floatToIntBits(displayTitleMessage.getScale())) {
            return false;
        }
        if (this.hasFadeInTime() != displayTitleMessage.hasFadeInTime()) {
            return false;
        }
        if (this.hasFadeInTime() && !this.getFadeInTime().equals(displayTitleMessage.getFadeInTime())) {
            return false;
        }
        if (this.hasDisplayTime() != displayTitleMessage.hasDisplayTime()) {
            return false;
        }
        if (this.hasDisplayTime() && !this.getDisplayTime().equals(displayTitleMessage.getDisplayTime())) {
            return false;
        }
        if (this.hasFadeOutTime() != displayTitleMessage.hasFadeOutTime()) {
            return false;
        }
        if (this.hasFadeOutTime() && !this.getFadeOutTime().equals(displayTitleMessage.getFadeOutTime())) {
            return false;
        }
        if (!this.getAdventureJsonMessage().equals(displayTitleMessage.getAdventureJsonMessage())) {
            return false;
        }
        if (Float.floatToIntBits(this.getInterpolationScale()) != Float.floatToIntBits(displayTitleMessage.getInterpolationScale())) {
            return false;
        }
        if (Float.floatToIntBits(this.getInterpolationRate()) != Float.floatToIntBits(displayTitleMessage.getInterpolationRate())) {
            return false;
        }
        return this.getUnknownFields().equals(displayTitleMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayTitleMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.titleType_;
        if (this.hasMessage()) {
            n = 37 * n + 2;
            n = 53 * n + this.getMessage().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + Float.floatToIntBits(this.getScale());
        if (this.hasFadeInTime()) {
            n = 37 * n + 4;
            n = 53 * n + this.getFadeInTime().hashCode();
        }
        if (this.hasDisplayTime()) {
            n = 37 * n + 5;
            n = 53 * n + this.getDisplayTime().hashCode();
        }
        if (this.hasFadeOutTime()) {
            n = 37 * n + 6;
            n = 53 * n + this.getFadeOutTime().hashCode();
        }
        n = 37 * n + 7;
        n = 53 * n + this.getAdventureJsonMessage().hashCode();
        n = 37 * n + 8;
        n = 53 * n + Float.floatToIntBits(this.getInterpolationScale());
        n = 37 * n + 9;
        n = 53 * n + Float.floatToIntBits(this.getInterpolationRate());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayTitleMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayTitleMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayTitleMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayTitleMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayTitleMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayTitleMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayTitleMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayTitleMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayTitleMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayTitleMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayTitleMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayTitleMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_newBuilderForType() {
        return DisplayTitleMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayTitleMessage displayTitleMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_toBuilder().mergeFrom(displayTitleMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayTitleMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayTitleMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayTitleMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayTitleMessage com_lunarclient_apollo_title_v1_DisplayTitleMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayTitleMessageOrBuilder {
        private int bitField0_;
        private int titleType_ = 0;
        private Component message_;
        private SingleFieldBuilderV3<Component, Component.Builder, ComponentOrBuilder> messageBuilder_;
        private float scale_;
        private Duration fadeInTime_;
        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> fadeInTimeBuilder_;
        private Duration displayTime_;
        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> displayTimeBuilder_;
        private Duration fadeOutTime_;
        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> fadeOutTimeBuilder_;
        private Object adventureJsonMessage_ = "";
        private float interpolationScale_;
        private float interpolationRate_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_title_v1_DisplayTitleMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_title_v1_DisplayTitleMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayTitleMessage.class, Builder.class);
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
                this.getMessageFieldBuilder();
                this.getFadeInTimeFieldBuilder();
                this.getDisplayTimeFieldBuilder();
                this.getFadeOutTimeFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.titleType_ = 0;
            this.message_ = null;
            if (this.messageBuilder_ != null) {
                this.messageBuilder_.dispose();
                this.messageBuilder_ = null;
            }
            this.scale_ = 0.0f;
            this.fadeInTime_ = null;
            if (this.fadeInTimeBuilder_ != null) {
                this.fadeInTimeBuilder_.dispose();
                this.fadeInTimeBuilder_ = null;
            }
            this.displayTime_ = null;
            if (this.displayTimeBuilder_ != null) {
                this.displayTimeBuilder_.dispose();
                this.displayTimeBuilder_ = null;
            }
            this.fadeOutTime_ = null;
            if (this.fadeOutTimeBuilder_ != null) {
                this.fadeOutTimeBuilder_.dispose();
                this.fadeOutTimeBuilder_ = null;
            }
            this.adventureJsonMessage_ = "";
            this.interpolationScale_ = 0.0f;
            this.interpolationRate_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_title_v1_DisplayTitleMessage_descriptor;
        }

        @Override
        public DisplayTitleMessage com_lunarclient_apollo_title_v1_DisplayTitleMessage_getDefaultInstanceForType() {
            return DisplayTitleMessage.getDefaultInstance();
        }

        @Override
        public DisplayTitleMessage com_lunarclient_apollo_title_v1_DisplayTitleMessage_build() {
            DisplayTitleMessage displayTitleMessage = this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_buildPartial();
            if (!displayTitleMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayTitleMessage);
            }
            return displayTitleMessage;
        }

        @Override
        public DisplayTitleMessage com_lunarclient_apollo_title_v1_DisplayTitleMessage_buildPartial() {
            DisplayTitleMessage displayTitleMessage = new DisplayTitleMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayTitleMessage);
            }
            this.onBuilt();
            return displayTitleMessage;
        }

        private void buildPartial0(DisplayTitleMessage displayTitleMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayTitleMessage.titleType_ = this.titleType_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                displayTitleMessage.message_ = this.messageBuilder_ == null ? this.message_ : this.messageBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                displayTitleMessage.scale_ = this.scale_;
            }
            if ((n & 8) != 0) {
                displayTitleMessage.fadeInTime_ = this.fadeInTimeBuilder_ == null ? this.fadeInTime_ : this.fadeInTimeBuilder_.build();
                n2 |= 2;
            }
            if ((n & 0x10) != 0) {
                displayTitleMessage.displayTime_ = this.displayTimeBuilder_ == null ? this.displayTime_ : this.displayTimeBuilder_.build();
                n2 |= 4;
            }
            if ((n & 0x20) != 0) {
                displayTitleMessage.fadeOutTime_ = this.fadeOutTimeBuilder_ == null ? this.fadeOutTime_ : this.fadeOutTimeBuilder_.build();
                n2 |= 8;
            }
            if ((n & 0x40) != 0) {
                displayTitleMessage.adventureJsonMessage_ = this.adventureJsonMessage_;
            }
            if ((n & 0x80) != 0) {
                displayTitleMessage.interpolationScale_ = this.interpolationScale_;
            }
            if ((n & 0x100) != 0) {
                displayTitleMessage.interpolationRate_ = this.interpolationRate_;
            }
            DisplayTitleMessage displayTitleMessage2 = displayTitleMessage;
            displayTitleMessage2.bitField0_ = displayTitleMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayTitleMessage) {
                return this.mergeFrom((DisplayTitleMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayTitleMessage displayTitleMessage) {
            if (displayTitleMessage == DisplayTitleMessage.getDefaultInstance()) {
                return this;
            }
            if (displayTitleMessage.titleType_ != 0) {
                this.setTitleTypeValue(displayTitleMessage.getTitleTypeValue());
            }
            if (displayTitleMessage.hasMessage()) {
                this.mergeMessage(displayTitleMessage.getMessage());
            }
            if (displayTitleMessage.getScale() != 0.0f) {
                this.setScale(displayTitleMessage.getScale());
            }
            if (displayTitleMessage.hasFadeInTime()) {
                this.mergeFadeInTime(displayTitleMessage.getFadeInTime());
            }
            if (displayTitleMessage.hasDisplayTime()) {
                this.mergeDisplayTime(displayTitleMessage.getDisplayTime());
            }
            if (displayTitleMessage.hasFadeOutTime()) {
                this.mergeFadeOutTime(displayTitleMessage.getFadeOutTime());
            }
            if (!displayTitleMessage.getAdventureJsonMessage().isEmpty()) {
                this.adventureJsonMessage_ = displayTitleMessage.adventureJsonMessage_;
                this.bitField0_ |= 0x40;
                this.onChanged();
            }
            if (displayTitleMessage.getInterpolationScale() != 0.0f) {
                this.setInterpolationScale(displayTitleMessage.getInterpolationScale());
            }
            if (displayTitleMessage.getInterpolationRate() != 0.0f) {
                this.setInterpolationRate(displayTitleMessage.getInterpolationRate());
            }
            this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeUnknownFields(displayTitleMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block17: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block17;
                        }
                        case 8: {
                            this.titleType_ = codedInputStream.readEnum();
                            this.bitField0_ |= 1;
                            continue block17;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getMessageFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block17;
                        }
                        case 29: {
                            this.scale_ = codedInputStream.readFloat();
                            this.bitField0_ |= 4;
                            continue block17;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getFadeInTimeFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block17;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getDisplayTimeFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x10;
                            continue block17;
                        }
                        case 50: {
                            codedInputStream.readMessage(this.getFadeOutTimeFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x20;
                            continue block17;
                        }
                        case 58: {
                            this.adventureJsonMessage_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x40;
                            continue block17;
                        }
                        case 69: {
                            this.interpolationScale_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x80;
                            continue block17;
                        }
                        case 77: {
                            this.interpolationRate_ = codedInputStream.readFloat();
                            this.bitField0_ |= 0x100;
                            continue block17;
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
        public int getTitleTypeValue() {
            return this.titleType_;
        }

        public Builder setTitleTypeValue(int n) {
            this.titleType_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public TitleType getTitleType() {
            TitleType titleType = TitleType.forNumber(this.titleType_);
            return titleType == null ? TitleType.UNRECOGNIZED : titleType;
        }

        public Builder setTitleType(TitleType titleType) {
            if (titleType == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.titleType_ = titleType.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearTitleType() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.titleType_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        @Deprecated
        public boolean hasMessage() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        @Deprecated
        public Component getMessage() {
            if (this.messageBuilder_ == null) {
                return this.message_ == null ? Component.getDefaultInstance() : this.message_;
            }
            return this.messageBuilder_.getMessage();
        }

        @Deprecated
        public Builder setMessage(Component component) {
            if (this.messageBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.message_ = component;
            } else {
                this.messageBuilder_.setMessage(component);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder setMessage(Component.Builder builder) {
            if (this.messageBuilder_ == null) {
                this.message_ = builder.com_lunarclient_apollo_common_v1_Component_build();
            } else {
                this.messageBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder mergeMessage(Component component) {
            if (this.messageBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.message_ != null && this.message_ != Component.getDefaultInstance()) {
                    this.getMessageBuilder().mergeFrom(component);
                } else {
                    this.message_ = component;
                }
            } else {
                this.messageBuilder_.mergeFrom(component);
            }
            if (this.message_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        @Deprecated
        public Builder clearMessage() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.message_ = null;
            if (this.messageBuilder_ != null) {
                this.messageBuilder_.dispose();
                this.messageBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        @Deprecated
        public Component.Builder getMessageBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getMessageFieldBuilder().getBuilder();
        }

        @Override
        @Deprecated
        public ComponentOrBuilder getMessageOrBuilder() {
            if (this.messageBuilder_ != null) {
                return this.messageBuilder_.getMessageOrBuilder();
            }
            return this.message_ == null ? Component.getDefaultInstance() : this.message_;
        }

        private SingleFieldBuilderV3<Component, Component.Builder, ComponentOrBuilder> getMessageFieldBuilder() {
            if (this.messageBuilder_ == null) {
                this.messageBuilder_ = new SingleFieldBuilderV3(this.getMessage(), this.getParentForChildren(), this.isClean());
                this.message_ = null;
            }
            return this.messageBuilder_;
        }

        @Override
        public float getScale() {
            return this.scale_;
        }

        public Builder setScale(float f) {
            this.scale_ = f;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearScale() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.scale_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasFadeInTime() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override
        public Duration getFadeInTime() {
            if (this.fadeInTimeBuilder_ == null) {
                return this.fadeInTime_ == null ? Duration.getDefaultInstance() : this.fadeInTime_;
            }
            return this.fadeInTimeBuilder_.getMessage();
        }

        public Builder setFadeInTime(Duration duration) {
            if (this.fadeInTimeBuilder_ == null) {
                if (duration == null) {
                    throw new NullPointerException();
                }
                this.fadeInTime_ = duration;
            } else {
                this.fadeInTimeBuilder_.setMessage(duration);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setFadeInTime(Duration.Builder builder) {
            if (this.fadeInTimeBuilder_ == null) {
                this.fadeInTime_ = builder.build();
            } else {
                this.fadeInTimeBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeFadeInTime(Duration duration) {
            if (this.fadeInTimeBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.fadeInTime_ != null && this.fadeInTime_ != Duration.getDefaultInstance()) {
                    this.getFadeInTimeBuilder().mergeFrom(duration);
                } else {
                    this.fadeInTime_ = duration;
                }
            } else {
                this.fadeInTimeBuilder_.mergeFrom(duration);
            }
            if (this.fadeInTime_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearFadeInTime() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.fadeInTime_ = null;
            if (this.fadeInTimeBuilder_ != null) {
                this.fadeInTimeBuilder_.dispose();
                this.fadeInTimeBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Duration.Builder getFadeInTimeBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return this.getFadeInTimeFieldBuilder().getBuilder();
        }

        @Override
        public DurationOrBuilder getFadeInTimeOrBuilder() {
            if (this.fadeInTimeBuilder_ != null) {
                return this.fadeInTimeBuilder_.getMessageOrBuilder();
            }
            return this.fadeInTime_ == null ? Duration.getDefaultInstance() : this.fadeInTime_;
        }

        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> getFadeInTimeFieldBuilder() {
            if (this.fadeInTimeBuilder_ == null) {
                this.fadeInTimeBuilder_ = new SingleFieldBuilderV3(this.getFadeInTime(), this.getParentForChildren(), this.isClean());
                this.fadeInTime_ = null;
            }
            return this.fadeInTimeBuilder_;
        }

        @Override
        public boolean hasDisplayTime() {
            return (this.bitField0_ & 0x10) != 0;
        }

        @Override
        public Duration getDisplayTime() {
            if (this.displayTimeBuilder_ == null) {
                return this.displayTime_ == null ? Duration.getDefaultInstance() : this.displayTime_;
            }
            return this.displayTimeBuilder_.getMessage();
        }

        public Builder setDisplayTime(Duration duration) {
            if (this.displayTimeBuilder_ == null) {
                if (duration == null) {
                    throw new NullPointerException();
                }
                this.displayTime_ = duration;
            } else {
                this.displayTimeBuilder_.setMessage(duration);
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder setDisplayTime(Duration.Builder builder) {
            if (this.displayTimeBuilder_ == null) {
                this.displayTime_ = builder.build();
            } else {
                this.displayTimeBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder mergeDisplayTime(Duration duration) {
            if (this.displayTimeBuilder_ == null) {
                if ((this.bitField0_ & 0x10) != 0 && this.displayTime_ != null && this.displayTime_ != Duration.getDefaultInstance()) {
                    this.getDisplayTimeBuilder().mergeFrom(duration);
                } else {
                    this.displayTime_ = duration;
                }
            } else {
                this.displayTimeBuilder_.mergeFrom(duration);
            }
            if (this.displayTime_ != null) {
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            return this;
        }

        public Builder clearDisplayTime() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.displayTime_ = null;
            if (this.displayTimeBuilder_ != null) {
                this.displayTimeBuilder_.dispose();
                this.displayTimeBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Duration.Builder getDisplayTimeBuilder() {
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this.getDisplayTimeFieldBuilder().getBuilder();
        }

        @Override
        public DurationOrBuilder getDisplayTimeOrBuilder() {
            if (this.displayTimeBuilder_ != null) {
                return this.displayTimeBuilder_.getMessageOrBuilder();
            }
            return this.displayTime_ == null ? Duration.getDefaultInstance() : this.displayTime_;
        }

        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> getDisplayTimeFieldBuilder() {
            if (this.displayTimeBuilder_ == null) {
                this.displayTimeBuilder_ = new SingleFieldBuilderV3(this.getDisplayTime(), this.getParentForChildren(), this.isClean());
                this.displayTime_ = null;
            }
            return this.displayTimeBuilder_;
        }

        @Override
        public boolean hasFadeOutTime() {
            return (this.bitField0_ & 0x20) != 0;
        }

        @Override
        public Duration getFadeOutTime() {
            if (this.fadeOutTimeBuilder_ == null) {
                return this.fadeOutTime_ == null ? Duration.getDefaultInstance() : this.fadeOutTime_;
            }
            return this.fadeOutTimeBuilder_.getMessage();
        }

        public Builder setFadeOutTime(Duration duration) {
            if (this.fadeOutTimeBuilder_ == null) {
                if (duration == null) {
                    throw new NullPointerException();
                }
                this.fadeOutTime_ = duration;
            } else {
                this.fadeOutTimeBuilder_.setMessage(duration);
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder setFadeOutTime(Duration.Builder builder) {
            if (this.fadeOutTimeBuilder_ == null) {
                this.fadeOutTime_ = builder.build();
            } else {
                this.fadeOutTimeBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder mergeFadeOutTime(Duration duration) {
            if (this.fadeOutTimeBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0 && this.fadeOutTime_ != null && this.fadeOutTime_ != Duration.getDefaultInstance()) {
                    this.getFadeOutTimeBuilder().mergeFrom(duration);
                } else {
                    this.fadeOutTime_ = duration;
                }
            } else {
                this.fadeOutTimeBuilder_.mergeFrom(duration);
            }
            if (this.fadeOutTime_ != null) {
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            return this;
        }

        public Builder clearFadeOutTime() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.fadeOutTime_ = null;
            if (this.fadeOutTimeBuilder_ != null) {
                this.fadeOutTimeBuilder_.dispose();
                this.fadeOutTimeBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Duration.Builder getFadeOutTimeBuilder() {
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this.getFadeOutTimeFieldBuilder().getBuilder();
        }

        @Override
        public DurationOrBuilder getFadeOutTimeOrBuilder() {
            if (this.fadeOutTimeBuilder_ != null) {
                return this.fadeOutTimeBuilder_.getMessageOrBuilder();
            }
            return this.fadeOutTime_ == null ? Duration.getDefaultInstance() : this.fadeOutTime_;
        }

        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> getFadeOutTimeFieldBuilder() {
            if (this.fadeOutTimeBuilder_ == null) {
                this.fadeOutTimeBuilder_ = new SingleFieldBuilderV3(this.getFadeOutTime(), this.getParentForChildren(), this.isClean());
                this.fadeOutTime_ = null;
            }
            return this.fadeOutTimeBuilder_;
        }

        @Override
        public String getAdventureJsonMessage() {
            Object object = this.adventureJsonMessage_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.adventureJsonMessage_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getAdventureJsonMessageBytes() {
            Object object = this.adventureJsonMessage_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.adventureJsonMessage_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setAdventureJsonMessage(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.adventureJsonMessage_ = string;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearAdventureJsonMessage() {
            this.adventureJsonMessage_ = DisplayTitleMessage.getDefaultInstance().getAdventureJsonMessage();
            this.bitField0_ &= 0xFFFFFFBF;
            this.onChanged();
            return this;
        }

        public Builder setAdventureJsonMessageBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayTitleMessage.checkByteStringIsUtf8(byteString);
            this.adventureJsonMessage_ = byteString;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        @Override
        public float getInterpolationScale() {
            return this.interpolationScale_;
        }

        public Builder setInterpolationScale(float f) {
            this.interpolationScale_ = f;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearInterpolationScale() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.interpolationScale_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getInterpolationRate() {
            return this.interpolationRate_;
        }

        public Builder setInterpolationRate(float f) {
            this.interpolationRate_ = f;
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        public Builder clearInterpolationRate() {
            this.bitField0_ &= 0xFFFFFEFF;
            this.interpolationRate_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_title_v1_DisplayTitleMessage$Builder_clone();
        }
    }
}

