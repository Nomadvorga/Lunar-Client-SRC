/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Icon;
import com.lunarclient.apollo.common.v1.IconOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.common.v1.Sound;
import com.lunarclient.apollo.common.v1.SoundOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.DisplayPlayerPingMessageOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayPlayerPingMessage
extends GeneratedMessageV3
implements DisplayPlayerPingMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    private Uuid id_;
    public static final int TYPE_FIELD_NUMBER = 2;
    volatile private Object type_ = "";
    public static final int LOCATION_FIELD_NUMBER = 3;
    private Location location_;
    public static final int COLOR_FIELD_NUMBER = 4;
    private Color color_;
    public static final int ICON_FIELD_NUMBER = 5;
    private Icon icon_;
    public static final int SOUND_FIELD_NUMBER = 6;
    private Sound sound_;
    public static final int DURATION_FIELD_NUMBER = 7;
    private Duration duration_;
    public static final int FOCUS_FIELD_NUMBER = 8;
    private boolean focus_ = false;
    private byte memoizedIsInitialized = -1;
    private static final DisplayPlayerPingMessage DEFAULT_INSTANCE = new DisplayPlayerPingMessage();
    private static final Parser<DisplayPlayerPingMessage> PARSER = new AbstractParser<DisplayPlayerPingMessage>(){

        @Override
        public DisplayPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayPlayerPingMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayPlayerPingMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayPlayerPingMessage() {
        super();
        this.type_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayPlayerPingMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayPlayerPingMessage.class, Builder.class);
    }

    @Override
    public boolean hasId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getId() {
        return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
    }

    @Override
    public UuidOrBuilder getIdOrBuilder() {
        return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
    }

    @Override
    public String getType() {
        Object object = this.type_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.type_ = string;
        return string;
    }

    @Override
    public ByteString getTypeBytes() {
        Object object = this.type_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.type_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasLocation() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Location getLocation() {
        return this.location_ == null ? Location.getDefaultInstance() : this.location_;
    }

    @Override
    public LocationOrBuilder getLocationOrBuilder() {
        return this.location_ == null ? Location.getDefaultInstance() : this.location_;
    }

    @Override
    public boolean hasColor() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public Color getColor() {
        return this.color_ == null ? Color.getDefaultInstance() : this.color_;
    }

    @Override
    public ColorOrBuilder getColorOrBuilder() {
        return this.color_ == null ? Color.getDefaultInstance() : this.color_;
    }

    @Override
    public boolean hasIcon() {
        return (this.bitField0_ & 8) != 0;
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
    public boolean hasSound() {
        return (this.bitField0_ & 0x10) != 0;
    }

    @Override
    public Sound getSound() {
        return this.sound_ == null ? Sound.getDefaultInstance() : this.sound_;
    }

    @Override
    public SoundOrBuilder getSoundOrBuilder() {
        return this.sound_ == null ? Sound.getDefaultInstance() : this.sound_;
    }

    @Override
    public boolean hasDuration() {
        return (this.bitField0_ & 0x20) != 0;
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
    public boolean getFocus() {
        return this.focus_;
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
            codedOutputStream.writeMessage(1, this.getId());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.type_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getLocation());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(4, this.getColor());
        }
        if ((this.bitField0_ & 8) != 0) {
            codedOutputStream.writeMessage(5, this.getIcon());
        }
        if ((this.bitField0_ & 0x10) != 0) {
            codedOutputStream.writeMessage(6, this.getSound());
        }
        if ((this.bitField0_ & 0x20) != 0) {
            codedOutputStream.writeMessage(7, this.getDuration());
        }
        if (this.focus_) {
            codedOutputStream.writeBool(8, this.focus_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getId());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.type_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getLocation());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getColor());
        }
        if ((this.bitField0_ & 8) != 0) {
            n += CodedOutputStream.computeMessageSize(5, this.getIcon());
        }
        if ((this.bitField0_ & 0x10) != 0) {
            n += CodedOutputStream.computeMessageSize(6, this.getSound());
        }
        if ((this.bitField0_ & 0x20) != 0) {
            n += CodedOutputStream.computeMessageSize(7, this.getDuration());
        }
        if (this.focus_) {
            n += CodedOutputStream.computeBoolSize(8, this.focus_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayPlayerPingMessage)) {
            return super.equals(object);
        }
        DisplayPlayerPingMessage displayPlayerPingMessage = (DisplayPlayerPingMessage)object;
        if (this.hasId() != displayPlayerPingMessage.hasId()) {
            return false;
        }
        if (this.hasId() && !this.getId().equals(displayPlayerPingMessage.getId())) {
            return false;
        }
        if (!this.getType().equals(displayPlayerPingMessage.getType())) {
            return false;
        }
        if (this.hasLocation() != displayPlayerPingMessage.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(displayPlayerPingMessage.getLocation())) {
            return false;
        }
        if (this.hasColor() != displayPlayerPingMessage.hasColor()) {
            return false;
        }
        if (this.hasColor() && !this.getColor().equals(displayPlayerPingMessage.getColor())) {
            return false;
        }
        if (this.hasIcon() != displayPlayerPingMessage.hasIcon()) {
            return false;
        }
        if (this.hasIcon() && !this.getIcon().equals(displayPlayerPingMessage.getIcon())) {
            return false;
        }
        if (this.hasSound() != displayPlayerPingMessage.hasSound()) {
            return false;
        }
        if (this.hasSound() && !this.getSound().equals(displayPlayerPingMessage.getSound())) {
            return false;
        }
        if (this.hasDuration() != displayPlayerPingMessage.hasDuration()) {
            return false;
        }
        if (this.hasDuration() && !this.getDuration().equals(displayPlayerPingMessage.getDuration())) {
            return false;
        }
        if (this.getFocus() != displayPlayerPingMessage.getFocus()) {
            return false;
        }
        return this.getUnknownFields().equals(displayPlayerPingMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayPlayerPingMessage.getDescriptor().hashCode();
        if (this.hasId()) {
            n = 37 * n + 1;
            n = 53 * n + this.getId().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + this.getType().hashCode();
        if (this.hasLocation()) {
            n = 37 * n + 3;
            n = 53 * n + this.getLocation().hashCode();
        }
        if (this.hasColor()) {
            n = 37 * n + 4;
            n = 53 * n + this.getColor().hashCode();
        }
        if (this.hasIcon()) {
            n = 37 * n + 5;
            n = 53 * n + this.getIcon().hashCode();
        }
        if (this.hasSound()) {
            n = 37 * n + 6;
            n = 53 * n + this.getSound().hashCode();
        }
        if (this.hasDuration()) {
            n = 37 * n + 7;
            n = 53 * n + this.getDuration().hashCode();
        }
        n = 37 * n + 8;
        n = 53 * n + Internal.hashBoolean(this.getFocus());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayPlayerPingMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayPlayerPingMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayPlayerPingMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayPlayerPingMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayPlayerPingMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayPlayerPingMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayPlayerPingMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayPlayerPingMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayPlayerPingMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayPlayerPingMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayPlayerPingMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayPlayerPingMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_newBuilderForType() {
        return DisplayPlayerPingMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayPlayerPingMessage displayPlayerPingMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_toBuilder().mergeFrom(displayPlayerPingMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayPlayerPingMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayPlayerPingMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayPlayerPingMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayPlayerPingMessageOrBuilder {
        private int bitField0_;
        private Uuid id_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> idBuilder_;
        private Object type_ = "";
        private Location location_;
        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> locationBuilder_;
        private Color color_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> colorBuilder_;
        private Icon icon_;
        private SingleFieldBuilderV3<Icon, Icon.Builder, IconOrBuilder> iconBuilder_;
        private Sound sound_;
        private SingleFieldBuilderV3<Sound, Sound.Builder, SoundOrBuilder> soundBuilder_;
        private Duration duration_;
        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> durationBuilder_;
        private boolean focus_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayPlayerPingMessage.class, Builder.class);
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
                this.getIdFieldBuilder();
                this.getLocationFieldBuilder();
                this.getColorFieldBuilder();
                this.getIconFieldBuilder();
                this.getSoundFieldBuilder();
                this.getDurationFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = null;
            if (this.idBuilder_ != null) {
                this.idBuilder_.dispose();
                this.idBuilder_ = null;
            }
            this.type_ = "";
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            this.sound_ = null;
            if (this.soundBuilder_ != null) {
                this.soundBuilder_.dispose();
                this.soundBuilder_ = null;
            }
            this.duration_ = null;
            if (this.durationBuilder_ != null) {
                this.durationBuilder_.dispose();
                this.durationBuilder_ = null;
            }
            this.focus_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_descriptor;
        }

        @Override
        public DisplayPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_getDefaultInstanceForType() {
            return DisplayPlayerPingMessage.getDefaultInstance();
        }

        @Override
        public DisplayPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_build() {
            DisplayPlayerPingMessage displayPlayerPingMessage = this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_buildPartial();
            if (!displayPlayerPingMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayPlayerPingMessage);
            }
            return displayPlayerPingMessage;
        }

        @Override
        public DisplayPlayerPingMessage com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_buildPartial() {
            DisplayPlayerPingMessage displayPlayerPingMessage = new DisplayPlayerPingMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayPlayerPingMessage);
            }
            this.onBuilt();
            return displayPlayerPingMessage;
        }

        private void buildPartial0(DisplayPlayerPingMessage displayPlayerPingMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                displayPlayerPingMessage.id_ = this.idBuilder_ == null ? this.id_ : this.idBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                displayPlayerPingMessage.type_ = this.type_;
            }
            if ((n & 4) != 0) {
                displayPlayerPingMessage.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 2;
            }
            if ((n & 8) != 0) {
                displayPlayerPingMessage.color_ = this.colorBuilder_ == null ? this.color_ : this.colorBuilder_.build();
                n2 |= 4;
            }
            if ((n & 0x10) != 0) {
                displayPlayerPingMessage.icon_ = this.iconBuilder_ == null ? this.icon_ : this.iconBuilder_.build();
                n2 |= 8;
            }
            if ((n & 0x20) != 0) {
                displayPlayerPingMessage.sound_ = this.soundBuilder_ == null ? this.sound_ : this.soundBuilder_.build();
                n2 |= 0x10;
            }
            if ((n & 0x40) != 0) {
                displayPlayerPingMessage.duration_ = this.durationBuilder_ == null ? this.duration_ : this.durationBuilder_.build();
                n2 |= 0x20;
            }
            if ((n & 0x80) != 0) {
                displayPlayerPingMessage.focus_ = this.focus_;
            }
            DisplayPlayerPingMessage displayPlayerPingMessage2 = displayPlayerPingMessage;
            displayPlayerPingMessage2.bitField0_ = displayPlayerPingMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayPlayerPingMessage) {
                return this.mergeFrom((DisplayPlayerPingMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayPlayerPingMessage displayPlayerPingMessage) {
            if (displayPlayerPingMessage == DisplayPlayerPingMessage.getDefaultInstance()) {
                return this;
            }
            if (displayPlayerPingMessage.hasId()) {
                this.mergeId(displayPlayerPingMessage.getId());
            }
            if (!displayPlayerPingMessage.getType().isEmpty()) {
                this.type_ = displayPlayerPingMessage.type_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (displayPlayerPingMessage.hasLocation()) {
                this.mergeLocation(displayPlayerPingMessage.getLocation());
            }
            if (displayPlayerPingMessage.hasColor()) {
                this.mergeColor(displayPlayerPingMessage.getColor());
            }
            if (displayPlayerPingMessage.hasIcon()) {
                this.mergeIcon(displayPlayerPingMessage.getIcon());
            }
            if (displayPlayerPingMessage.hasSound()) {
                this.mergeSound(displayPlayerPingMessage.getSound());
            }
            if (displayPlayerPingMessage.hasDuration()) {
                this.mergeDuration(displayPlayerPingMessage.getDuration());
            }
            if (displayPlayerPingMessage.getFocus()) {
                this.setFocus(displayPlayerPingMessage.getFocus());
            }
            this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeUnknownFields(displayPlayerPingMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block16: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block16;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getIdFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block16;
                        }
                        case 18: {
                            this.type_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block16;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block16;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block16;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getIconFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x10;
                            continue block16;
                        }
                        case 50: {
                            codedInputStream.readMessage(this.getSoundFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x20;
                            continue block16;
                        }
                        case 58: {
                            codedInputStream.readMessage(this.getDurationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x40;
                            continue block16;
                        }
                        case 64: {
                            this.focus_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x80;
                            continue block16;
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
        public boolean hasId() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getId() {
            if (this.idBuilder_ == null) {
                return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
            }
            return this.idBuilder_.getMessage();
        }

        public Builder setId(Uuid uuid) {
            if (this.idBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.id_ = uuid;
            } else {
                this.idBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setId(Uuid.Builder builder) {
            if (this.idBuilder_ == null) {
                this.id_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.idBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeId(Uuid uuid) {
            if (this.idBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.id_ != null && this.id_ != Uuid.getDefaultInstance()) {
                    this.getIdBuilder().mergeFrom(uuid);
                } else {
                    this.id_ = uuid;
                }
            } else {
                this.idBuilder_.mergeFrom(uuid);
            }
            if (this.id_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.id_ = null;
            if (this.idBuilder_ != null) {
                this.idBuilder_.dispose();
                this.idBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getIdBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getIdFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getIdOrBuilder() {
            if (this.idBuilder_ != null) {
                return this.idBuilder_.getMessageOrBuilder();
            }
            return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getIdFieldBuilder() {
            if (this.idBuilder_ == null) {
                this.idBuilder_ = new SingleFieldBuilderV3(this.getId(), this.getParentForChildren(), this.isClean());
                this.id_ = null;
            }
            return this.idBuilder_;
        }

        @Override
        public String getType() {
            Object object = this.type_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.type_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getTypeBytes() {
            Object object = this.type_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.type_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setType(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.type_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearType() {
            this.type_ = DisplayPlayerPingMessage.getDefaultInstance().getType();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setTypeBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayPlayerPingMessage.checkByteStringIsUtf8(byteString);
            this.type_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasLocation() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Location getLocation() {
            if (this.locationBuilder_ == null) {
                return this.location_ == null ? Location.getDefaultInstance() : this.location_;
            }
            return this.locationBuilder_.getMessage();
        }

        public Builder setLocation(Location location) {
            if (this.locationBuilder_ == null) {
                if (location == null) {
                    throw new NullPointerException();
                }
                this.location_ = location;
            } else {
                this.locationBuilder_.setMessage(location);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setLocation(Location.Builder builder) {
            if (this.locationBuilder_ == null) {
                this.location_ = builder.com_lunarclient_apollo_common_v1_Location_build();
            } else {
                this.locationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Location_build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeLocation(Location location) {
            if (this.locationBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.location_ != null && this.location_ != Location.getDefaultInstance()) {
                    this.getLocationBuilder().mergeFrom(location);
                } else {
                    this.location_ = location;
                }
            } else {
                this.locationBuilder_.mergeFrom(location);
            }
            if (this.location_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLocation() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Location.Builder getLocationBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getLocationFieldBuilder().getBuilder();
        }

        @Override
        public LocationOrBuilder getLocationOrBuilder() {
            if (this.locationBuilder_ != null) {
                return this.locationBuilder_.getMessageOrBuilder();
            }
            return this.location_ == null ? Location.getDefaultInstance() : this.location_;
        }

        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> getLocationFieldBuilder() {
            if (this.locationBuilder_ == null) {
                this.locationBuilder_ = new SingleFieldBuilderV3(this.getLocation(), this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            return this.locationBuilder_;
        }

        @Override
        public boolean hasColor() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override
        public Color getColor() {
            if (this.colorBuilder_ == null) {
                return this.color_ == null ? Color.getDefaultInstance() : this.color_;
            }
            return this.colorBuilder_.getMessage();
        }

        public Builder setColor(Color color) {
            if (this.colorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.color_ = color;
            } else {
                this.colorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setColor(Color.Builder builder) {
            if (this.colorBuilder_ == null) {
                this.color_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.colorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeColor(Color color) {
            if (this.colorBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.color_ != null && this.color_ != Color.getDefaultInstance()) {
                    this.getColorBuilder().mergeFrom(color);
                } else {
                    this.color_ = color;
                }
            } else {
                this.colorBuilder_.mergeFrom(color);
            }
            if (this.color_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearColor() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getColorBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return this.getColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getColorOrBuilder() {
            if (this.colorBuilder_ != null) {
                return this.colorBuilder_.getMessageOrBuilder();
            }
            return this.color_ == null ? Color.getDefaultInstance() : this.color_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getColorFieldBuilder() {
            if (this.colorBuilder_ == null) {
                this.colorBuilder_ = new SingleFieldBuilderV3(this.getColor(), this.getParentForChildren(), this.isClean());
                this.color_ = null;
            }
            return this.colorBuilder_;
        }

        @Override
        public boolean hasIcon() {
            return (this.bitField0_ & 0x10) != 0;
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
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder setIcon(Icon.Builder builder) {
            if (this.iconBuilder_ == null) {
                this.icon_ = builder.com_lunarclient_apollo_common_v1_Icon_build();
            } else {
                this.iconBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Icon_build());
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder mergeIcon(Icon icon) {
            if (this.iconBuilder_ == null) {
                if ((this.bitField0_ & 0x10) != 0 && this.icon_ != null && this.icon_ != Icon.getDefaultInstance()) {
                    this.getIconBuilder().mergeFrom(icon);
                } else {
                    this.icon_ = icon;
                }
            } else {
                this.iconBuilder_.mergeFrom(icon);
            }
            if (this.icon_ != null) {
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            return this;
        }

        public Builder clearIcon() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Icon.Builder getIconBuilder() {
            this.bitField0_ |= 0x10;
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
        public boolean hasSound() {
            return (this.bitField0_ & 0x20) != 0;
        }

        @Override
        public Sound getSound() {
            if (this.soundBuilder_ == null) {
                return this.sound_ == null ? Sound.getDefaultInstance() : this.sound_;
            }
            return this.soundBuilder_.getMessage();
        }

        public Builder setSound(Sound sound) {
            if (this.soundBuilder_ == null) {
                if (sound == null) {
                    throw new NullPointerException();
                }
                this.sound_ = sound;
            } else {
                this.soundBuilder_.setMessage(sound);
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder setSound(Sound.Builder builder) {
            if (this.soundBuilder_ == null) {
                this.sound_ = builder.com_lunarclient_apollo_common_v1_Sound_build();
            } else {
                this.soundBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Sound_build());
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder mergeSound(Sound sound) {
            if (this.soundBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0 && this.sound_ != null && this.sound_ != Sound.getDefaultInstance()) {
                    this.getSoundBuilder().mergeFrom(sound);
                } else {
                    this.sound_ = sound;
                }
            } else {
                this.soundBuilder_.mergeFrom(sound);
            }
            if (this.sound_ != null) {
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            return this;
        }

        public Builder clearSound() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.sound_ = null;
            if (this.soundBuilder_ != null) {
                this.soundBuilder_.dispose();
                this.soundBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Sound.Builder getSoundBuilder() {
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this.getSoundFieldBuilder().getBuilder();
        }

        @Override
        public SoundOrBuilder getSoundOrBuilder() {
            if (this.soundBuilder_ != null) {
                return this.soundBuilder_.getMessageOrBuilder();
            }
            return this.sound_ == null ? Sound.getDefaultInstance() : this.sound_;
        }

        private SingleFieldBuilderV3<Sound, Sound.Builder, SoundOrBuilder> getSoundFieldBuilder() {
            if (this.soundBuilder_ == null) {
                this.soundBuilder_ = new SingleFieldBuilderV3(this.getSound(), this.getParentForChildren(), this.isClean());
                this.sound_ = null;
            }
            return this.soundBuilder_;
        }

        @Override
        public boolean hasDuration() {
            return (this.bitField0_ & 0x40) != 0;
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
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder setDuration(Duration.Builder builder) {
            if (this.durationBuilder_ == null) {
                this.duration_ = builder.build();
            } else {
                this.durationBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder mergeDuration(Duration duration) {
            if (this.durationBuilder_ == null) {
                if ((this.bitField0_ & 0x40) != 0 && this.duration_ != null && this.duration_ != Duration.getDefaultInstance()) {
                    this.getDurationBuilder().mergeFrom(duration);
                } else {
                    this.duration_ = duration;
                }
            } else {
                this.durationBuilder_.mergeFrom(duration);
            }
            if (this.duration_ != null) {
                this.bitField0_ |= 0x40;
                this.onChanged();
            }
            return this;
        }

        public Builder clearDuration() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.duration_ = null;
            if (this.durationBuilder_ != null) {
                this.durationBuilder_.dispose();
                this.durationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Duration.Builder getDurationBuilder() {
            this.bitField0_ |= 0x40;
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
        public boolean getFocus() {
            return this.focus_;
        }

        public Builder setFocus(boolean bl) {
            this.focus_ = bl;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearFocus() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.focus_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_DisplayPlayerPingMessage$Builder_clone();
        }
    }
}

