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
import com.lunarclient.apollo.common.v1.Icon;
import com.lunarclient.apollo.common.v1.IconOrBuilder;
import com.lunarclient.apollo.cooldown.v1.CooldownStyle;
import com.lunarclient.apollo.cooldown.v1.CooldownStyleOrBuilder;
import com.lunarclient.apollo.cooldown.v1.DisplayCooldownMessageOrBuilder;
import com.lunarclient.apollo.cooldown.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayCooldownMessage
extends GeneratedMessageV3
implements DisplayCooldownMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int NAME_FIELD_NUMBER = 1;
    volatile private Object name_ = "";
    public static final int DURATION_FIELD_NUMBER = 2;
    private Duration duration_;
    public static final int ICON_FIELD_NUMBER = 3;
    private Icon icon_;
    public static final int STYLE_FIELD_NUMBER = 4;
    private CooldownStyle style_;
    private byte memoizedIsInitialized = -1;
    private static final DisplayCooldownMessage DEFAULT_INSTANCE = new DisplayCooldownMessage();
    private static final Parser<DisplayCooldownMessage> PARSER = new AbstractParser<DisplayCooldownMessage>(){

        @Override
        public DisplayCooldownMessage com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayCooldownMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayCooldownMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayCooldownMessage() {
        super();
        this.name_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayCooldownMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayCooldownMessage.class, Builder.class);
    }

    @Override
    public String getName() {
        Object object = this.name_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.name_ = string;
        return string;
    }

    @Override
    public ByteString getNameBytes() {
        Object object = this.name_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.name_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasDuration() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Duration getDuration() {
        return this.duration_ == null ? Duration.getDefaultInstance() : this.duration_;
    }

    @Override
    public DurationOrBuilder getDurationOrBuilder() {
        return this.duration_ == null ? Duration.getDefaultInstance() : this.duration_;
    }

    @Override
    public boolean hasIcon() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Icon getIcon() {
        return this.icon_ == null ? Icon.getDefaultInstance() : this.icon_;
    }

    @Override
    public IconOrBuilder getIconOrBuilder() {
        return this.icon_ == null ? Icon.getDefaultInstance() : this.icon_;
    }

    @Override
    public boolean hasStyle() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public CooldownStyle getStyle() {
        return this.style_ == null ? CooldownStyle.getDefaultInstance() : this.style_;
    }

    @Override
    public CooldownStyleOrBuilder getStyleOrBuilder() {
        return this.style_ == null ? CooldownStyle.getDefaultInstance() : this.style_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getDuration());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getIcon());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(4, this.getStyle());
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
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.name_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getDuration());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getIcon());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getStyle());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayCooldownMessage)) {
            return super.equals(object);
        }
        DisplayCooldownMessage displayCooldownMessage = (DisplayCooldownMessage)object;
        if (!this.getName().equals(displayCooldownMessage.getName())) {
            return false;
        }
        if (this.hasDuration() != displayCooldownMessage.hasDuration()) {
            return false;
        }
        if (this.hasDuration() && !this.getDuration().equals(displayCooldownMessage.getDuration())) {
            return false;
        }
        if (this.hasIcon() != displayCooldownMessage.hasIcon()) {
            return false;
        }
        if (this.hasIcon() && !this.getIcon().equals(displayCooldownMessage.getIcon())) {
            return false;
        }
        if (this.hasStyle() != displayCooldownMessage.hasStyle()) {
            return false;
        }
        if (this.hasStyle() && !this.getStyle().equals(displayCooldownMessage.getStyle())) {
            return false;
        }
        return this.getUnknownFields().equals(displayCooldownMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayCooldownMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getName().hashCode();
        if (this.hasDuration()) {
            n = 37 * n + 2;
            n = 53 * n + this.getDuration().hashCode();
        }
        if (this.hasIcon()) {
            n = 37 * n + 3;
            n = 53 * n + this.getIcon().hashCode();
        }
        if (this.hasStyle()) {
            n = 37 * n + 4;
            n = 53 * n + this.getStyle().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayCooldownMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayCooldownMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayCooldownMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayCooldownMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayCooldownMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayCooldownMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayCooldownMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayCooldownMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayCooldownMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayCooldownMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayCooldownMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayCooldownMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_newBuilderForType() {
        return DisplayCooldownMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayCooldownMessage displayCooldownMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_toBuilder().mergeFrom(displayCooldownMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayCooldownMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayCooldownMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayCooldownMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayCooldownMessage com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayCooldownMessageOrBuilder {
        private int bitField0_;
        private Object name_ = "";
        private Duration duration_;
        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> durationBuilder_;
        private Icon icon_;
        private SingleFieldBuilderV3<Icon, Icon.Builder, IconOrBuilder> iconBuilder_;
        private CooldownStyle style_;
        private SingleFieldBuilderV3<CooldownStyle, CooldownStyle.Builder, CooldownStyleOrBuilder> styleBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayCooldownMessage.class, Builder.class);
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
                this.getDurationFieldBuilder();
                this.getIconFieldBuilder();
                this.getStyleFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.name_ = "";
            this.duration_ = null;
            if (this.durationBuilder_ != null) {
                this.durationBuilder_.dispose();
                this.durationBuilder_ = null;
            }
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            this.style_ = null;
            if (this.styleBuilder_ != null) {
                this.styleBuilder_.dispose();
                this.styleBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_descriptor;
        }

        @Override
        public DisplayCooldownMessage com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_getDefaultInstanceForType() {
            return DisplayCooldownMessage.getDefaultInstance();
        }

        @Override
        public DisplayCooldownMessage com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_build() {
            DisplayCooldownMessage displayCooldownMessage = this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_buildPartial();
            if (!displayCooldownMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayCooldownMessage);
            }
            return displayCooldownMessage;
        }

        @Override
        public DisplayCooldownMessage com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_buildPartial() {
            DisplayCooldownMessage displayCooldownMessage = new DisplayCooldownMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayCooldownMessage);
            }
            this.onBuilt();
            return displayCooldownMessage;
        }

        private void buildPartial0(DisplayCooldownMessage displayCooldownMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayCooldownMessage.name_ = this.name_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                displayCooldownMessage.duration_ = this.durationBuilder_ == null ? this.duration_ : this.durationBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                displayCooldownMessage.icon_ = this.iconBuilder_ == null ? this.icon_ : this.iconBuilder_.build();
                n2 |= 2;
            }
            if ((n & 8) != 0) {
                displayCooldownMessage.style_ = this.styleBuilder_ == null ? this.style_ : this.styleBuilder_.build();
                n2 |= 4;
            }
            DisplayCooldownMessage displayCooldownMessage2 = displayCooldownMessage;
            displayCooldownMessage2.bitField0_ = displayCooldownMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayCooldownMessage) {
                return this.mergeFrom((DisplayCooldownMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayCooldownMessage displayCooldownMessage) {
            if (displayCooldownMessage == DisplayCooldownMessage.getDefaultInstance()) {
                return this;
            }
            if (!displayCooldownMessage.getName().isEmpty()) {
                this.name_ = displayCooldownMessage.name_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (displayCooldownMessage.hasDuration()) {
                this.mergeDuration(displayCooldownMessage.getDuration());
            }
            if (displayCooldownMessage.hasIcon()) {
                this.mergeIcon(displayCooldownMessage.getIcon());
            }
            if (displayCooldownMessage.hasStyle()) {
                this.mergeStyle(displayCooldownMessage.getStyle());
            }
            this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeUnknownFields(displayCooldownMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getDurationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getIconFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getStyleFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public String getName() {
            Object object = this.name_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.name_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getNameBytes() {
            Object object = this.name_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.name_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.name_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearName() {
            this.name_ = DisplayCooldownMessage.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayCooldownMessage.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasDuration() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Duration getDuration() {
            if (this.durationBuilder_ == null) {
                return this.duration_ == null ? Duration.getDefaultInstance() : this.duration_;
            }
            return this.durationBuilder_.getMessage();
        }

        public Builder setDuration(Duration duration) {
            if (this.durationBuilder_ == null) {
                if (duration == null) {
                    throw new NullPointerException();
                }
                this.duration_ = duration;
            } else {
                this.durationBuilder_.setMessage(duration);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setDuration(Duration.Builder builder) {
            if (this.durationBuilder_ == null) {
                this.duration_ = builder.build();
            } else {
                this.durationBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeDuration(Duration duration) {
            if (this.durationBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.duration_ != null && this.duration_ != Duration.getDefaultInstance()) {
                    this.getDurationBuilder().mergeFrom(duration);
                } else {
                    this.duration_ = duration;
                }
            } else {
                this.durationBuilder_.mergeFrom(duration);
            }
            if (this.duration_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearDuration() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.duration_ = null;
            if (this.durationBuilder_ != null) {
                this.durationBuilder_.dispose();
                this.durationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Duration.Builder getDurationBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getDurationFieldBuilder().getBuilder();
        }

        @Override
        public DurationOrBuilder getDurationOrBuilder() {
            if (this.durationBuilder_ != null) {
                return this.durationBuilder_.getMessageOrBuilder();
            }
            return this.duration_ == null ? Duration.getDefaultInstance() : this.duration_;
        }

        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> getDurationFieldBuilder() {
            if (this.durationBuilder_ == null) {
                this.durationBuilder_ = new SingleFieldBuilderV3(this.getDuration(), this.getParentForChildren(), this.isClean());
                this.duration_ = null;
            }
            return this.durationBuilder_;
        }

        @Override
        public boolean hasIcon() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Icon getIcon() {
            if (this.iconBuilder_ == null) {
                return this.icon_ == null ? Icon.getDefaultInstance() : this.icon_;
            }
            return this.iconBuilder_.getMessage();
        }

        public Builder setIcon(Icon icon) {
            if (this.iconBuilder_ == null) {
                if (icon == null) {
                    throw new NullPointerException();
                }
                this.icon_ = icon;
            } else {
                this.iconBuilder_.setMessage(icon);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setIcon(Icon.Builder builder) {
            if (this.iconBuilder_ == null) {
                this.icon_ = builder.com_lunarclient_apollo_common_v1_Icon_build();
            } else {
                this.iconBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Icon_build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeIcon(Icon icon) {
            if (this.iconBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.icon_ != null && this.icon_ != Icon.getDefaultInstance()) {
                    this.getIconBuilder().mergeFrom(icon);
                } else {
                    this.icon_ = icon;
                }
            } else {
                this.iconBuilder_.mergeFrom(icon);
            }
            if (this.icon_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearIcon() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Icon.Builder getIconBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getIconFieldBuilder().getBuilder();
        }

        @Override
        public IconOrBuilder getIconOrBuilder() {
            if (this.iconBuilder_ != null) {
                return this.iconBuilder_.getMessageOrBuilder();
            }
            return this.icon_ == null ? Icon.getDefaultInstance() : this.icon_;
        }

        private SingleFieldBuilderV3<Icon, Icon.Builder, IconOrBuilder> getIconFieldBuilder() {
            if (this.iconBuilder_ == null) {
                this.iconBuilder_ = new SingleFieldBuilderV3(this.getIcon(), this.getParentForChildren(), this.isClean());
                this.icon_ = null;
            }
            return this.iconBuilder_;
        }

        @Override
        public boolean hasStyle() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override
        public CooldownStyle getStyle() {
            if (this.styleBuilder_ == null) {
                return this.style_ == null ? CooldownStyle.getDefaultInstance() : this.style_;
            }
            return this.styleBuilder_.getMessage();
        }

        public Builder setStyle(CooldownStyle cooldownStyle) {
            if (this.styleBuilder_ == null) {
                if (cooldownStyle == null) {
                    throw new NullPointerException();
                }
                this.style_ = cooldownStyle;
            } else {
                this.styleBuilder_.setMessage(cooldownStyle);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setStyle(CooldownStyle.Builder builder) {
            if (this.styleBuilder_ == null) {
                this.style_ = builder.com_lunarclient_apollo_cooldown_v1_CooldownStyle_build();
            } else {
                this.styleBuilder_.setMessage(builder.com_lunarclient_apollo_cooldown_v1_CooldownStyle_build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeStyle(CooldownStyle cooldownStyle) {
            if (this.styleBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.style_ != null && this.style_ != CooldownStyle.getDefaultInstance()) {
                    this.getStyleBuilder().mergeFrom(cooldownStyle);
                } else {
                    this.style_ = cooldownStyle;
                }
            } else {
                this.styleBuilder_.mergeFrom(cooldownStyle);
            }
            if (this.style_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearStyle() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.style_ = null;
            if (this.styleBuilder_ != null) {
                this.styleBuilder_.dispose();
                this.styleBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public CooldownStyle.Builder getStyleBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return this.getStyleFieldBuilder().getBuilder();
        }

        @Override
        public CooldownStyleOrBuilder getStyleOrBuilder() {
            if (this.styleBuilder_ != null) {
                return this.styleBuilder_.getMessageOrBuilder();
            }
            return this.style_ == null ? CooldownStyle.getDefaultInstance() : this.style_;
        }

        private SingleFieldBuilderV3<CooldownStyle, CooldownStyle.Builder, CooldownStyleOrBuilder> getStyleFieldBuilder() {
            if (this.styleBuilder_ == null) {
                this.styleBuilder_ = new SingleFieldBuilderV3(this.getStyle(), this.getParentForChildren(), this.isClean());
                this.style_ = null;
            }
            return this.styleBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_cooldown_v1_DisplayCooldownMessage$Builder_clone();
        }
    }
}

