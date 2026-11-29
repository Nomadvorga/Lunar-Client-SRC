/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.stopwatch.v1;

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
import com.lunarclient.apollo.hud.v1.HudPosition;
import com.lunarclient.apollo.hud.v1.HudPositionOrBuilder;
import com.lunarclient.apollo.stopwatch.v1.AddTimerMessageOrBuilder;
import com.lunarclient.apollo.stopwatch.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AddTimerMessage
extends GeneratedMessageV3
implements AddTimerMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    volatile private Object id_ = "";
    public static final int NAME_FIELD_NUMBER = 2;
    volatile private Object name_ = "";
    public static final int DURATION_FIELD_NUMBER = 3;
    private Duration duration_;
    public static final int LOOP_FIELD_NUMBER = 4;
    private boolean loop_ = false;
    public static final int PREVENT_MODIFICATION_FIELD_NUMBER = 5;
    private boolean preventModification_ = false;
    public static final int IN_GAME_NOTIFICATION_FIELD_NUMBER = 6;
    private boolean inGameNotification_ = false;
    public static final int HIDE_WHEN_STOPPED_FIELD_NUMBER = 7;
    private boolean hideWhenStopped_ = false;
    public static final int DISPLAY_FORMAT_FIELD_NUMBER = 8;
    volatile private Object displayFormat_ = "";
    public static final int TITLE_TEXT_ADVENTURE_JSON_LINES_FIELD_NUMBER = 9;
    volatile private Object titleTextAdventureJsonLines_ = "";
    public static final int TEXT_COLOR_FIELD_NUMBER = 10;
    private Color textColor_;
    public static final int HUD_POSITION_FIELD_NUMBER = 11;
    private HudPosition hudPosition_;
    private byte memoizedIsInitialized = -1;
    private static final AddTimerMessage DEFAULT_INSTANCE = new AddTimerMessage();
    private static final Parser<AddTimerMessage> PARSER = new AbstractParser<AddTimerMessage>(){

        @Override
        public AddTimerMessage com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = AddTimerMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private AddTimerMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private AddTimerMessage() {
        super();
        this.id_ = "";
        this.name_ = "";
        this.displayFormat_ = "";
        this.titleTextAdventureJsonLines_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new AddTimerMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddTimerMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddTimerMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(AddTimerMessage.class, Builder.class);
    }

    @Override
    public String getId() {
        Object object = this.id_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.id_ = string;
        return string;
    }

    @Override
    public ByteString getIdBytes() {
        Object object = this.id_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.id_ = byteString;
            return byteString;
        }
        return (ByteString)object;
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
    public boolean getLoop() {
        return this.loop_;
    }

    @Override
    public boolean getPreventModification() {
        return this.preventModification_;
    }

    @Override
    public boolean getInGameNotification() {
        return this.inGameNotification_;
    }

    @Override
    public boolean getHideWhenStopped() {
        return this.hideWhenStopped_;
    }

    @Override
    public String getDisplayFormat() {
        Object object = this.displayFormat_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.displayFormat_ = string;
        return string;
    }

    @Override
    public ByteString getDisplayFormatBytes() {
        Object object = this.displayFormat_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.displayFormat_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getTitleTextAdventureJsonLines() {
        Object object = this.titleTextAdventureJsonLines_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.titleTextAdventureJsonLines_ = string;
        return string;
    }

    @Override
    public ByteString getTitleTextAdventureJsonLinesBytes() {
        Object object = this.titleTextAdventureJsonLines_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.titleTextAdventureJsonLines_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasTextColor() {
        return (this.bitField0_ & 2) != 0;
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
    public boolean hasHudPosition() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public HudPosition getHudPosition() {
        return this.hudPosition_ == null ? HudPosition.getDefaultInstance() : this.hudPosition_;
    }

    @Override
    public HudPositionOrBuilder getHudPositionOrBuilder() {
        return this.hudPosition_ == null ? HudPosition.getDefaultInstance() : this.hudPosition_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.id_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(3, this.getDuration());
        }
        if (this.loop_) {
            codedOutputStream.writeBool(4, this.loop_);
        }
        if (this.preventModification_) {
            codedOutputStream.writeBool(5, this.preventModification_);
        }
        if (this.inGameNotification_) {
            codedOutputStream.writeBool(6, this.inGameNotification_);
        }
        if (this.hideWhenStopped_) {
            codedOutputStream.writeBool(7, this.hideWhenStopped_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayFormat_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 8, this.displayFormat_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.titleTextAdventureJsonLines_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 9, this.titleTextAdventureJsonLines_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(10, this.getTextColor());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(11, this.getHudPosition());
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
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.id_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.name_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getDuration());
        }
        if (this.loop_) {
            n += CodedOutputStream.computeBoolSize(4, this.loop_);
        }
        if (this.preventModification_) {
            n += CodedOutputStream.computeBoolSize(5, this.preventModification_);
        }
        if (this.inGameNotification_) {
            n += CodedOutputStream.computeBoolSize(6, this.inGameNotification_);
        }
        if (this.hideWhenStopped_) {
            n += CodedOutputStream.computeBoolSize(7, this.hideWhenStopped_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayFormat_)) {
            n += GeneratedMessageV3.computeStringSize(8, this.displayFormat_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.titleTextAdventureJsonLines_)) {
            n += GeneratedMessageV3.computeStringSize(9, this.titleTextAdventureJsonLines_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(10, this.getTextColor());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(11, this.getHudPosition());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AddTimerMessage)) {
            return super.equals(object);
        }
        AddTimerMessage addTimerMessage = (AddTimerMessage)object;
        if (!this.getId().equals(addTimerMessage.getId())) {
            return false;
        }
        if (!this.getName().equals(addTimerMessage.getName())) {
            return false;
        }
        if (this.hasDuration() != addTimerMessage.hasDuration()) {
            return false;
        }
        if (this.hasDuration() && !this.getDuration().equals(addTimerMessage.getDuration())) {
            return false;
        }
        if (this.getLoop() != addTimerMessage.getLoop()) {
            return false;
        }
        if (this.getPreventModification() != addTimerMessage.getPreventModification()) {
            return false;
        }
        if (this.getInGameNotification() != addTimerMessage.getInGameNotification()) {
            return false;
        }
        if (this.getHideWhenStopped() != addTimerMessage.getHideWhenStopped()) {
            return false;
        }
        if (!this.getDisplayFormat().equals(addTimerMessage.getDisplayFormat())) {
            return false;
        }
        if (!this.getTitleTextAdventureJsonLines().equals(addTimerMessage.getTitleTextAdventureJsonLines())) {
            return false;
        }
        if (this.hasTextColor() != addTimerMessage.hasTextColor()) {
            return false;
        }
        if (this.hasTextColor() && !this.getTextColor().equals(addTimerMessage.getTextColor())) {
            return false;
        }
        if (this.hasHudPosition() != addTimerMessage.hasHudPosition()) {
            return false;
        }
        if (this.hasHudPosition() && !this.getHudPosition().equals(addTimerMessage.getHudPosition())) {
            return false;
        }
        return this.getUnknownFields().equals(addTimerMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + AddTimerMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getName().hashCode();
        if (this.hasDuration()) {
            n = 37 * n + 3;
            n = 53 * n + this.getDuration().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getLoop());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getPreventModification());
        n = 37 * n + 6;
        n = 53 * n + Internal.hashBoolean(this.getInGameNotification());
        n = 37 * n + 7;
        n = 53 * n + Internal.hashBoolean(this.getHideWhenStopped());
        n = 37 * n + 8;
        n = 53 * n + this.getDisplayFormat().hashCode();
        n = 37 * n + 9;
        n = 53 * n + this.getTitleTextAdventureJsonLines().hashCode();
        if (this.hasTextColor()) {
            n = 37 * n + 10;
            n = 53 * n + this.getTextColor().hashCode();
        }
        if (this.hasHudPosition()) {
            n = 37 * n + 11;
            n = 53 * n + this.getHudPosition().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static AddTimerMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static AddTimerMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static AddTimerMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static AddTimerMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static AddTimerMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static AddTimerMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static AddTimerMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static AddTimerMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AddTimerMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AddTimerMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AddTimerMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static AddTimerMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_newBuilderForType() {
        return AddTimerMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(AddTimerMessage addTimerMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_toBuilder().mergeFrom(addTimerMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static AddTimerMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<AddTimerMessage> parser() {
        return PARSER;
    }

    public Parser<AddTimerMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public AddTimerMessage com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements AddTimerMessageOrBuilder {
        private int bitField0_;
        private Object id_ = "";
        private Object name_ = "";
        private Duration duration_;
        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> durationBuilder_;
        private boolean loop_;
        private boolean preventModification_;
        private boolean inGameNotification_;
        private boolean hideWhenStopped_;
        private Object displayFormat_ = "";
        private Object titleTextAdventureJsonLines_ = "";
        private Color textColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> textColorBuilder_;
        private HudPosition hudPosition_;
        private SingleFieldBuilderV3<HudPosition, HudPosition.Builder, HudPositionOrBuilder> hudPositionBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddTimerMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddTimerMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(AddTimerMessage.class, Builder.class);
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
                this.getTextColorFieldBuilder();
                this.getHudPositionFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = "";
            this.name_ = "";
            this.duration_ = null;
            if (this.durationBuilder_ != null) {
                this.durationBuilder_.dispose();
                this.durationBuilder_ = null;
            }
            this.loop_ = false;
            this.preventModification_ = false;
            this.inGameNotification_ = false;
            this.hideWhenStopped_ = false;
            this.displayFormat_ = "";
            this.titleTextAdventureJsonLines_ = "";
            this.textColor_ = null;
            if (this.textColorBuilder_ != null) {
                this.textColorBuilder_.dispose();
                this.textColorBuilder_ = null;
            }
            this.hudPosition_ = null;
            if (this.hudPositionBuilder_ != null) {
                this.hudPositionBuilder_.dispose();
                this.hudPositionBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddTimerMessage_descriptor;
        }

        @Override
        public AddTimerMessage com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_getDefaultInstanceForType() {
            return AddTimerMessage.getDefaultInstance();
        }

        @Override
        public AddTimerMessage com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_build() {
            AddTimerMessage addTimerMessage = this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_buildPartial();
            if (!addTimerMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(addTimerMessage);
            }
            return addTimerMessage;
        }

        @Override
        public AddTimerMessage com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_buildPartial() {
            AddTimerMessage addTimerMessage = new AddTimerMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(addTimerMessage);
            }
            this.onBuilt();
            return addTimerMessage;
        }

        private void buildPartial0(AddTimerMessage addTimerMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                addTimerMessage.id_ = this.id_;
            }
            if ((n & 2) != 0) {
                addTimerMessage.name_ = this.name_;
            }
            int n2 = 0;
            if ((n & 4) != 0) {
                addTimerMessage.duration_ = this.durationBuilder_ == null ? this.duration_ : this.durationBuilder_.build();
                n2 |= 1;
            }
            if ((n & 8) != 0) {
                addTimerMessage.loop_ = this.loop_;
            }
            if ((n & 0x10) != 0) {
                addTimerMessage.preventModification_ = this.preventModification_;
            }
            if ((n & 0x20) != 0) {
                addTimerMessage.inGameNotification_ = this.inGameNotification_;
            }
            if ((n & 0x40) != 0) {
                addTimerMessage.hideWhenStopped_ = this.hideWhenStopped_;
            }
            if ((n & 0x80) != 0) {
                addTimerMessage.displayFormat_ = this.displayFormat_;
            }
            if ((n & 0x100) != 0) {
                addTimerMessage.titleTextAdventureJsonLines_ = this.titleTextAdventureJsonLines_;
            }
            if ((n & 0x200) != 0) {
                addTimerMessage.textColor_ = this.textColorBuilder_ == null ? this.textColor_ : this.textColorBuilder_.build();
                n2 |= 2;
            }
            if ((n & 0x400) != 0) {
                addTimerMessage.hudPosition_ = this.hudPositionBuilder_ == null ? this.hudPosition_ : this.hudPositionBuilder_.build();
                n2 |= 4;
            }
            AddTimerMessage addTimerMessage2 = addTimerMessage;
            addTimerMessage2.bitField0_ = addTimerMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(Message message) {
            if (message instanceof AddTimerMessage) {
                return this.mergeFrom((AddTimerMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(AddTimerMessage addTimerMessage) {
            if (addTimerMessage == AddTimerMessage.getDefaultInstance()) {
                return this;
            }
            if (!addTimerMessage.getId().isEmpty()) {
                this.id_ = addTimerMessage.id_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!addTimerMessage.getName().isEmpty()) {
                this.name_ = addTimerMessage.name_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (addTimerMessage.hasDuration()) {
                this.mergeDuration(addTimerMessage.getDuration());
            }
            if (addTimerMessage.getLoop()) {
                this.setLoop(addTimerMessage.getLoop());
            }
            if (addTimerMessage.getPreventModification()) {
                this.setPreventModification(addTimerMessage.getPreventModification());
            }
            if (addTimerMessage.getInGameNotification()) {
                this.setInGameNotification(addTimerMessage.getInGameNotification());
            }
            if (addTimerMessage.getHideWhenStopped()) {
                this.setHideWhenStopped(addTimerMessage.getHideWhenStopped());
            }
            if (!addTimerMessage.getDisplayFormat().isEmpty()) {
                this.displayFormat_ = addTimerMessage.displayFormat_;
                this.bitField0_ |= 0x80;
                this.onChanged();
            }
            if (!addTimerMessage.getTitleTextAdventureJsonLines().isEmpty()) {
                this.titleTextAdventureJsonLines_ = addTimerMessage.titleTextAdventureJsonLines_;
                this.bitField0_ |= 0x100;
                this.onChanged();
            }
            if (addTimerMessage.hasTextColor()) {
                this.mergeTextColor(addTimerMessage.getTextColor());
            }
            if (addTimerMessage.hasHudPosition()) {
                this.mergeHudPosition(addTimerMessage.getHudPosition());
            }
            this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeUnknownFields(addTimerMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block19: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block19;
                        }
                        case 10: {
                            this.id_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block19;
                        }
                        case 18: {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block19;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getDurationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block19;
                        }
                        case 32: {
                            this.loop_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block19;
                        }
                        case 40: {
                            this.preventModification_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block19;
                        }
                        case 48: {
                            this.inGameNotification_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x20;
                            continue block19;
                        }
                        case 56: {
                            this.hideWhenStopped_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x40;
                            continue block19;
                        }
                        case 66: {
                            this.displayFormat_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x80;
                            continue block19;
                        }
                        case 74: {
                            this.titleTextAdventureJsonLines_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x100;
                            continue block19;
                        }
                        case 82: {
                            codedInputStream.readMessage(this.getTextColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x200;
                            continue block19;
                        }
                        case 90: {
                            codedInputStream.readMessage(this.getHudPositionFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x400;
                            continue block19;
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
        public String getId() {
            Object object = this.id_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.id_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getIdBytes() {
            Object object = this.id_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.id_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.id_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearId() {
            this.id_ = AddTimerMessage.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            AddTimerMessage.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearName() {
            this.name_ = AddTimerMessage.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            AddTimerMessage.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasDuration() {
            return (this.bitField0_ & 4) != 0;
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
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setDuration(Duration.Builder builder) {
            if (this.durationBuilder_ == null) {
                this.duration_ = builder.build();
            } else {
                this.durationBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeDuration(Duration duration) {
            if (this.durationBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.duration_ != null && this.duration_ != Duration.getDefaultInstance()) {
                    this.getDurationBuilder().mergeFrom(duration);
                } else {
                    this.duration_ = duration;
                }
            } else {
                this.durationBuilder_.mergeFrom(duration);
            }
            if (this.duration_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearDuration() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.duration_ = null;
            if (this.durationBuilder_ != null) {
                this.durationBuilder_.dispose();
                this.durationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Duration.Builder getDurationBuilder() {
            this.bitField0_ |= 4;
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
        public boolean getLoop() {
            return this.loop_;
        }

        public Builder setLoop(boolean bl) {
            this.loop_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearLoop() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.loop_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getPreventModification() {
            return this.preventModification_;
        }

        public Builder setPreventModification(boolean bl) {
            this.preventModification_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearPreventModification() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.preventModification_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getInGameNotification() {
            return this.inGameNotification_;
        }

        public Builder setInGameNotification(boolean bl) {
            this.inGameNotification_ = bl;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearInGameNotification() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.inGameNotification_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getHideWhenStopped() {
            return this.hideWhenStopped_;
        }

        public Builder setHideWhenStopped(boolean bl) {
            this.hideWhenStopped_ = bl;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearHideWhenStopped() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.hideWhenStopped_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public String getDisplayFormat() {
            Object object = this.displayFormat_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.displayFormat_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getDisplayFormatBytes() {
            Object object = this.displayFormat_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.displayFormat_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setDisplayFormat(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.displayFormat_ = string;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearDisplayFormat() {
            this.displayFormat_ = AddTimerMessage.getDefaultInstance().getDisplayFormat();
            this.bitField0_ &= 0xFFFFFF7F;
            this.onChanged();
            return this;
        }

        public Builder setDisplayFormatBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            AddTimerMessage.checkByteStringIsUtf8(byteString);
            this.displayFormat_ = byteString;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        @Override
        public String getTitleTextAdventureJsonLines() {
            Object object = this.titleTextAdventureJsonLines_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.titleTextAdventureJsonLines_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getTitleTextAdventureJsonLinesBytes() {
            Object object = this.titleTextAdventureJsonLines_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.titleTextAdventureJsonLines_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setTitleTextAdventureJsonLines(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.titleTextAdventureJsonLines_ = string;
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        public Builder clearTitleTextAdventureJsonLines() {
            this.titleTextAdventureJsonLines_ = AddTimerMessage.getDefaultInstance().getTitleTextAdventureJsonLines();
            this.bitField0_ &= 0xFFFFFEFF;
            this.onChanged();
            return this;
        }

        public Builder setTitleTextAdventureJsonLinesBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            AddTimerMessage.checkByteStringIsUtf8(byteString);
            this.titleTextAdventureJsonLines_ = byteString;
            this.bitField0_ |= 0x100;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasTextColor() {
            return (this.bitField0_ & 0x200) != 0;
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
            this.bitField0_ |= 0x200;
            this.onChanged();
            return this;
        }

        public Builder setTextColor(Color.Builder builder) {
            if (this.textColorBuilder_ == null) {
                this.textColor_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.textColorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 0x200;
            this.onChanged();
            return this;
        }

        public Builder mergeTextColor(Color color) {
            if (this.textColorBuilder_ == null) {
                if ((this.bitField0_ & 0x200) != 0 && this.textColor_ != null && this.textColor_ != Color.getDefaultInstance()) {
                    this.getTextColorBuilder().mergeFrom(color);
                } else {
                    this.textColor_ = color;
                }
            } else {
                this.textColorBuilder_.mergeFrom(color);
            }
            if (this.textColor_ != null) {
                this.bitField0_ |= 0x200;
                this.onChanged();
            }
            return this;
        }

        public Builder clearTextColor() {
            this.bitField0_ &= 0xFFFFFDFF;
            this.textColor_ = null;
            if (this.textColorBuilder_ != null) {
                this.textColorBuilder_.dispose();
                this.textColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getTextColorBuilder() {
            this.bitField0_ |= 0x200;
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
        public boolean hasHudPosition() {
            return (this.bitField0_ & 0x400) != 0;
        }

        @Override
        public HudPosition getHudPosition() {
            if (this.hudPositionBuilder_ == null) {
                return this.hudPosition_ == null ? HudPosition.getDefaultInstance() : this.hudPosition_;
            }
            return this.hudPositionBuilder_.getMessage();
        }

        public Builder setHudPosition(HudPosition hudPosition) {
            if (this.hudPositionBuilder_ == null) {
                if (hudPosition == null) {
                    throw new NullPointerException();
                }
                this.hudPosition_ = hudPosition;
            } else {
                this.hudPositionBuilder_.setMessage(hudPosition);
            }
            this.bitField0_ |= 0x400;
            this.onChanged();
            return this;
        }

        public Builder setHudPosition(HudPosition.Builder builder) {
            if (this.hudPositionBuilder_ == null) {
                this.hudPosition_ = builder.com_lunarclient_apollo_hud_v1_HudPosition_build();
            } else {
                this.hudPositionBuilder_.setMessage(builder.com_lunarclient_apollo_hud_v1_HudPosition_build());
            }
            this.bitField0_ |= 0x400;
            this.onChanged();
            return this;
        }

        public Builder mergeHudPosition(HudPosition hudPosition) {
            if (this.hudPositionBuilder_ == null) {
                if ((this.bitField0_ & 0x400) != 0 && this.hudPosition_ != null && this.hudPosition_ != HudPosition.getDefaultInstance()) {
                    this.getHudPositionBuilder().mergeFrom(hudPosition);
                } else {
                    this.hudPosition_ = hudPosition;
                }
            } else {
                this.hudPositionBuilder_.mergeFrom(hudPosition);
            }
            if (this.hudPosition_ != null) {
                this.bitField0_ |= 0x400;
                this.onChanged();
            }
            return this;
        }

        public Builder clearHudPosition() {
            this.bitField0_ &= 0xFFFFFBFF;
            this.hudPosition_ = null;
            if (this.hudPositionBuilder_ != null) {
                this.hudPositionBuilder_.dispose();
                this.hudPositionBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public HudPosition.Builder getHudPositionBuilder() {
            this.bitField0_ |= 0x400;
            this.onChanged();
            return this.getHudPositionFieldBuilder().getBuilder();
        }

        @Override
        public HudPositionOrBuilder getHudPositionOrBuilder() {
            if (this.hudPositionBuilder_ != null) {
                return this.hudPositionBuilder_.getMessageOrBuilder();
            }
            return this.hudPosition_ == null ? HudPosition.getDefaultInstance() : this.hudPosition_;
        }

        private SingleFieldBuilderV3<HudPosition, HudPosition.Builder, HudPositionOrBuilder> getHudPositionFieldBuilder() {
            if (this.hudPositionBuilder_ == null) {
                this.hudPositionBuilder_ = new SingleFieldBuilderV3(this.getHudPosition(), this.getParentForChildren(), this.isClean());
                this.hudPosition_ = null;
            }
            return this.hudPositionBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage$Builder_clone();
        }
    }
}

