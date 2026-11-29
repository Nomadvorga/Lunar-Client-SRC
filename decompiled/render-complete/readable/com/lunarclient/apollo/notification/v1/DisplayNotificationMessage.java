/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.notification.v1;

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
import com.lunarclient.apollo.notification.v1.DisplayNotificationMessageOrBuilder;
import com.lunarclient.apollo.notification.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayNotificationMessage
extends GeneratedMessageV3
implements DisplayNotificationMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int TITLE_FIELD_NUMBER = 1;
    volatile private Object title_ = "";
    public static final int DESCRIPTION_FIELD_NUMBER = 2;
    volatile private Object description_ = "";
    public static final int RESOURCE_LOCATION_FIELD_NUMBER = 3;
    volatile private Object resourceLocation_ = "";
    public static final int DISPLAY_TIME_FIELD_NUMBER = 4;
    private Duration displayTime_;
    public static final int TITLE_ADVENTURE_JSON_LINES_FIELD_NUMBER = 5;
    volatile private Object titleAdventureJsonLines_ = "";
    public static final int DESCRIPTION_ADVENTURE_JSON_LINES_FIELD_NUMBER = 6;
    volatile private Object descriptionAdventureJsonLines_ = "";
    public static final int ICON_FIELD_NUMBER = 7;
    private Icon icon_;
    private byte memoizedIsInitialized = -1;
    private static final DisplayNotificationMessage DEFAULT_INSTANCE = new DisplayNotificationMessage();
    private static final Parser<DisplayNotificationMessage> PARSER = new AbstractParser<DisplayNotificationMessage>(){

        @Override
        public DisplayNotificationMessage com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayNotificationMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayNotificationMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayNotificationMessage() {
        super();
        this.title_ = "";
        this.description_ = "";
        this.resourceLocation_ = "";
        this.titleAdventureJsonLines_ = "";
        this.descriptionAdventureJsonLines_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayNotificationMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_notification_v1_DisplayNotificationMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_notification_v1_DisplayNotificationMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayNotificationMessage.class, Builder.class);
    }

    @Override
    @Deprecated
    public String getTitle() {
        Object object = this.title_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.title_ = string;
        return string;
    }

    @Override
    @Deprecated
    public ByteString getTitleBytes() {
        Object object = this.title_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.title_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    @Deprecated
    public String getDescription() {
        Object object = this.description_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.description_ = string;
        return string;
    }

    @Override
    @Deprecated
    public ByteString getDescriptionBytes() {
        Object object = this.description_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.description_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    @Deprecated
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
    @Deprecated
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
    public boolean hasDisplayTime() {
        return (this.bitField0_ & 1) != 0;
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
    public String getTitleAdventureJsonLines() {
        Object object = this.titleAdventureJsonLines_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.titleAdventureJsonLines_ = string;
        return string;
    }

    @Override
    public ByteString getTitleAdventureJsonLinesBytes() {
        Object object = this.titleAdventureJsonLines_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.titleAdventureJsonLines_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getDescriptionAdventureJsonLines() {
        Object object = this.descriptionAdventureJsonLines_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.descriptionAdventureJsonLines_ = string;
        return string;
    }

    @Override
    public ByteString getDescriptionAdventureJsonLinesBytes() {
        Object object = this.descriptionAdventureJsonLines_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.descriptionAdventureJsonLines_ = byteString;
            return byteString;
        }
        return (ByteString)object;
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
        if (!GeneratedMessageV3.isStringEmpty(this.title_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.title_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.description_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.description_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.resourceLocation_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.resourceLocation_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(4, this.getDisplayTime());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.titleAdventureJsonLines_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.titleAdventureJsonLines_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.descriptionAdventureJsonLines_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 6, this.descriptionAdventureJsonLines_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(7, this.getIcon());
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
        if (!GeneratedMessageV3.isStringEmpty(this.title_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.title_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.description_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.description_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.resourceLocation_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.resourceLocation_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getDisplayTime());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.titleAdventureJsonLines_)) {
            n += GeneratedMessageV3.computeStringSize(5, this.titleAdventureJsonLines_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.descriptionAdventureJsonLines_)) {
            n += GeneratedMessageV3.computeStringSize(6, this.descriptionAdventureJsonLines_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(7, this.getIcon());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayNotificationMessage)) {
            return super.equals(object);
        }
        DisplayNotificationMessage displayNotificationMessage = (DisplayNotificationMessage)object;
        if (!this.getTitle().equals(displayNotificationMessage.getTitle())) {
            return false;
        }
        if (!this.getDescription().equals(displayNotificationMessage.getDescription())) {
            return false;
        }
        if (!this.getResourceLocation().equals(displayNotificationMessage.getResourceLocation())) {
            return false;
        }
        if (this.hasDisplayTime() != displayNotificationMessage.hasDisplayTime()) {
            return false;
        }
        if (this.hasDisplayTime() && !this.getDisplayTime().equals(displayNotificationMessage.getDisplayTime())) {
            return false;
        }
        if (!this.getTitleAdventureJsonLines().equals(displayNotificationMessage.getTitleAdventureJsonLines())) {
            return false;
        }
        if (!this.getDescriptionAdventureJsonLines().equals(displayNotificationMessage.getDescriptionAdventureJsonLines())) {
            return false;
        }
        if (this.hasIcon() != displayNotificationMessage.hasIcon()) {
            return false;
        }
        if (this.hasIcon() && !this.getIcon().equals(displayNotificationMessage.getIcon())) {
            return false;
        }
        return this.getUnknownFields().equals(displayNotificationMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayNotificationMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getTitle().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getDescription().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getResourceLocation().hashCode();
        if (this.hasDisplayTime()) {
            n = 37 * n + 4;
            n = 53 * n + this.getDisplayTime().hashCode();
        }
        n = 37 * n + 5;
        n = 53 * n + this.getTitleAdventureJsonLines().hashCode();
        n = 37 * n + 6;
        n = 53 * n + this.getDescriptionAdventureJsonLines().hashCode();
        if (this.hasIcon()) {
            n = 37 * n + 7;
            n = 53 * n + this.getIcon().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayNotificationMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayNotificationMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayNotificationMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayNotificationMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayNotificationMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayNotificationMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayNotificationMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayNotificationMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayNotificationMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayNotificationMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayNotificationMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayNotificationMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_newBuilderForType() {
        return DisplayNotificationMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayNotificationMessage displayNotificationMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_toBuilder().mergeFrom(displayNotificationMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayNotificationMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayNotificationMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayNotificationMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayNotificationMessage com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayNotificationMessageOrBuilder {
        private int bitField0_;
        private Object title_ = "";
        private Object description_ = "";
        private Object resourceLocation_ = "";
        private Duration displayTime_;
        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> displayTimeBuilder_;
        private Object titleAdventureJsonLines_ = "";
        private Object descriptionAdventureJsonLines_ = "";
        private Icon icon_;
        private SingleFieldBuilderV3<Icon, Icon.Builder, IconOrBuilder> iconBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_notification_v1_DisplayNotificationMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_notification_v1_DisplayNotificationMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayNotificationMessage.class, Builder.class);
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
                this.getDisplayTimeFieldBuilder();
                this.getIconFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.title_ = "";
            this.description_ = "";
            this.resourceLocation_ = "";
            this.displayTime_ = null;
            if (this.displayTimeBuilder_ != null) {
                this.displayTimeBuilder_.dispose();
                this.displayTimeBuilder_ = null;
            }
            this.titleAdventureJsonLines_ = "";
            this.descriptionAdventureJsonLines_ = "";
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_notification_v1_DisplayNotificationMessage_descriptor;
        }

        @Override
        public DisplayNotificationMessage com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_getDefaultInstanceForType() {
            return DisplayNotificationMessage.getDefaultInstance();
        }

        @Override
        public DisplayNotificationMessage com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_build() {
            DisplayNotificationMessage displayNotificationMessage = this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_buildPartial();
            if (!displayNotificationMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayNotificationMessage);
            }
            return displayNotificationMessage;
        }

        @Override
        public DisplayNotificationMessage com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_buildPartial() {
            DisplayNotificationMessage displayNotificationMessage = new DisplayNotificationMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayNotificationMessage);
            }
            this.onBuilt();
            return displayNotificationMessage;
        }

        private void buildPartial0(DisplayNotificationMessage displayNotificationMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayNotificationMessage.title_ = this.title_;
            }
            if ((n & 2) != 0) {
                displayNotificationMessage.description_ = this.description_;
            }
            if ((n & 4) != 0) {
                displayNotificationMessage.resourceLocation_ = this.resourceLocation_;
            }
            int n2 = 0;
            if ((n & 8) != 0) {
                displayNotificationMessage.displayTime_ = this.displayTimeBuilder_ == null ? this.displayTime_ : this.displayTimeBuilder_.build();
                n2 |= 1;
            }
            if ((n & 0x10) != 0) {
                displayNotificationMessage.titleAdventureJsonLines_ = this.titleAdventureJsonLines_;
            }
            if ((n & 0x20) != 0) {
                displayNotificationMessage.descriptionAdventureJsonLines_ = this.descriptionAdventureJsonLines_;
            }
            if ((n & 0x40) != 0) {
                displayNotificationMessage.icon_ = this.iconBuilder_ == null ? this.icon_ : this.iconBuilder_.build();
                n2 |= 2;
            }
            DisplayNotificationMessage displayNotificationMessage2 = displayNotificationMessage;
            displayNotificationMessage2.bitField0_ = displayNotificationMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayNotificationMessage) {
                return this.mergeFrom((DisplayNotificationMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayNotificationMessage displayNotificationMessage) {
            if (displayNotificationMessage == DisplayNotificationMessage.getDefaultInstance()) {
                return this;
            }
            if (!displayNotificationMessage.getTitle().isEmpty()) {
                this.title_ = displayNotificationMessage.title_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!displayNotificationMessage.getDescription().isEmpty()) {
                this.description_ = displayNotificationMessage.description_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (!displayNotificationMessage.getResourceLocation().isEmpty()) {
                this.resourceLocation_ = displayNotificationMessage.resourceLocation_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            if (displayNotificationMessage.hasDisplayTime()) {
                this.mergeDisplayTime(displayNotificationMessage.getDisplayTime());
            }
            if (!displayNotificationMessage.getTitleAdventureJsonLines().isEmpty()) {
                this.titleAdventureJsonLines_ = displayNotificationMessage.titleAdventureJsonLines_;
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            if (!displayNotificationMessage.getDescriptionAdventureJsonLines().isEmpty()) {
                this.descriptionAdventureJsonLines_ = displayNotificationMessage.descriptionAdventureJsonLines_;
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            if (displayNotificationMessage.hasIcon()) {
                this.mergeIcon(displayNotificationMessage.getIcon());
            }
            this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeUnknownFields(displayNotificationMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.title_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block15;
                        }
                        case 18: {
                            this.description_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block15;
                        }
                        case 26: {
                            this.resourceLocation_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
                            continue block15;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getDisplayTimeFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block15;
                        }
                        case 42: {
                            this.titleAdventureJsonLines_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x10;
                            continue block15;
                        }
                        case 50: {
                            this.descriptionAdventureJsonLines_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x20;
                            continue block15;
                        }
                        case 58: {
                            codedInputStream.readMessage(this.getIconFieldBuilder().getBuilder(), extensionRegistryLite);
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
        @Deprecated
        public String getTitle() {
            Object object = this.title_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.title_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        @Deprecated
        public ByteString getTitleBytes() {
            Object object = this.title_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.title_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        @Deprecated
        public Builder setTitle(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.title_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearTitle() {
            this.title_ = DisplayNotificationMessage.getDefaultInstance().getTitle();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder setTitleBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayNotificationMessage.checkByteStringIsUtf8(byteString);
            this.title_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        @Deprecated
        public String getDescription() {
            Object object = this.description_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.description_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        @Deprecated
        public ByteString getDescriptionBytes() {
            Object object = this.description_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.description_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        @Deprecated
        public Builder setDescription(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.description_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearDescription() {
            this.description_ = DisplayNotificationMessage.getDefaultInstance().getDescription();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder setDescriptionBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayNotificationMessage.checkByteStringIsUtf8(byteString);
            this.description_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        @Deprecated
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
        @Deprecated
        public ByteString getResourceLocationBytes() {
            Object object = this.resourceLocation_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.resourceLocation_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        @Deprecated
        public Builder setResourceLocation(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.resourceLocation_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearResourceLocation() {
            this.resourceLocation_ = DisplayNotificationMessage.getDefaultInstance().getResourceLocation();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder setResourceLocationBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayNotificationMessage.checkByteStringIsUtf8(byteString);
            this.resourceLocation_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasDisplayTime() {
            return (this.bitField0_ & 8) != 0;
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
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setDisplayTime(Duration.Builder builder) {
            if (this.displayTimeBuilder_ == null) {
                this.displayTime_ = builder.build();
            } else {
                this.displayTimeBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeDisplayTime(Duration duration) {
            if (this.displayTimeBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.displayTime_ != null && this.displayTime_ != Duration.getDefaultInstance()) {
                    this.getDisplayTimeBuilder().mergeFrom(duration);
                } else {
                    this.displayTime_ = duration;
                }
            } else {
                this.displayTimeBuilder_.mergeFrom(duration);
            }
            if (this.displayTime_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearDisplayTime() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.displayTime_ = null;
            if (this.displayTimeBuilder_ != null) {
                this.displayTimeBuilder_.dispose();
                this.displayTimeBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Duration.Builder getDisplayTimeBuilder() {
            this.bitField0_ |= 8;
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
        public String getTitleAdventureJsonLines() {
            Object object = this.titleAdventureJsonLines_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.titleAdventureJsonLines_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getTitleAdventureJsonLinesBytes() {
            Object object = this.titleAdventureJsonLines_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.titleAdventureJsonLines_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setTitleAdventureJsonLines(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.titleAdventureJsonLines_ = string;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearTitleAdventureJsonLines() {
            this.titleAdventureJsonLines_ = DisplayNotificationMessage.getDefaultInstance().getTitleAdventureJsonLines();
            this.bitField0_ &= 0xFFFFFFEF;
            this.onChanged();
            return this;
        }

        public Builder setTitleAdventureJsonLinesBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayNotificationMessage.checkByteStringIsUtf8(byteString);
            this.titleAdventureJsonLines_ = byteString;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        @Override
        public String getDescriptionAdventureJsonLines() {
            Object object = this.descriptionAdventureJsonLines_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.descriptionAdventureJsonLines_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getDescriptionAdventureJsonLinesBytes() {
            Object object = this.descriptionAdventureJsonLines_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.descriptionAdventureJsonLines_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setDescriptionAdventureJsonLines(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.descriptionAdventureJsonLines_ = string;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearDescriptionAdventureJsonLines() {
            this.descriptionAdventureJsonLines_ = DisplayNotificationMessage.getDefaultInstance().getDescriptionAdventureJsonLines();
            this.bitField0_ &= 0xFFFFFFDF;
            this.onChanged();
            return this;
        }

        public Builder setDescriptionAdventureJsonLinesBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayNotificationMessage.checkByteStringIsUtf8(byteString);
            this.descriptionAdventureJsonLines_ = byteString;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasIcon() {
            return (this.bitField0_ & 0x40) != 0;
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
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder setIcon(Icon.Builder builder) {
            if (this.iconBuilder_ == null) {
                this.icon_ = builder.com_lunarclient_apollo_common_v1_Icon_build();
            } else {
                this.iconBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Icon_build());
            }
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder mergeIcon(Icon icon) {
            if (this.iconBuilder_ == null) {
                if ((this.bitField0_ & 0x40) != 0 && this.icon_ != null && this.icon_ != Icon.getDefaultInstance()) {
                    this.getIconBuilder().mergeFrom(icon);
                } else {
                    this.icon_ = icon;
                }
            } else {
                this.iconBuilder_.mergeFrom(icon);
            }
            if (this.icon_ != null) {
                this.bitField0_ |= 0x40;
                this.onChanged();
            }
            return this;
        }

        public Builder clearIcon() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Icon.Builder getIconBuilder() {
            this.bitField0_ |= 0x40;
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
        public final Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_notification_v1_DisplayNotificationMessage$Builder_clone();
        }
    }
}

