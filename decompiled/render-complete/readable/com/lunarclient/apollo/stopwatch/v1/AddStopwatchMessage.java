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
import com.lunarclient.apollo.stopwatch.v1.AddStopwatchMessageOrBuilder;
import com.lunarclient.apollo.stopwatch.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AddStopwatchMessage
extends GeneratedMessageV3
implements AddStopwatchMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    volatile private Object id_ = "";
    public static final int NAME_FIELD_NUMBER = 2;
    volatile private Object name_ = "";
    public static final int RESET_ON_START_FIELD_NUMBER = 3;
    private boolean resetOnStart_ = false;
    public static final int PREVENT_MODIFICATION_FIELD_NUMBER = 4;
    private boolean preventModification_ = false;
    public static final int HIDE_WHEN_STOPPED_FIELD_NUMBER = 5;
    private boolean hideWhenStopped_ = false;
    public static final int DISPLAY_FORMAT_FIELD_NUMBER = 6;
    volatile private Object displayFormat_ = "";
    public static final int TEXT_COLOR_FIELD_NUMBER = 7;
    private Color textColor_;
    public static final int HUD_POSITION_FIELD_NUMBER = 8;
    private HudPosition hudPosition_;
    private byte memoizedIsInitialized = -1;
    private static final AddStopwatchMessage DEFAULT_INSTANCE = new AddStopwatchMessage();
    private static final Parser<AddStopwatchMessage> PARSER = new AbstractParser<AddStopwatchMessage>(){

        @Override
        public AddStopwatchMessage com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = AddStopwatchMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private AddStopwatchMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private AddStopwatchMessage() {
        super();
        this.id_ = "";
        this.name_ = "";
        this.displayFormat_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new AddStopwatchMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(AddStopwatchMessage.class, Builder.class);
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
    public boolean getResetOnStart() {
        return this.resetOnStart_;
    }

    @Override
    public boolean getPreventModification() {
        return this.preventModification_;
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
    public boolean hasTextColor() {
        return (this.bitField0_ & 1) != 0;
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
        return (this.bitField0_ & 2) != 0;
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
        if (this.resetOnStart_) {
            codedOutputStream.writeBool(3, this.resetOnStart_);
        }
        if (this.preventModification_) {
            codedOutputStream.writeBool(4, this.preventModification_);
        }
        if (this.hideWhenStopped_) {
            codedOutputStream.writeBool(5, this.hideWhenStopped_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayFormat_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 6, this.displayFormat_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(7, this.getTextColor());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(8, this.getHudPosition());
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
        if (this.resetOnStart_) {
            n += CodedOutputStream.computeBoolSize(3, this.resetOnStart_);
        }
        if (this.preventModification_) {
            n += CodedOutputStream.computeBoolSize(4, this.preventModification_);
        }
        if (this.hideWhenStopped_) {
            n += CodedOutputStream.computeBoolSize(5, this.hideWhenStopped_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayFormat_)) {
            n += GeneratedMessageV3.computeStringSize(6, this.displayFormat_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(7, this.getTextColor());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(8, this.getHudPosition());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AddStopwatchMessage)) {
            return super.equals(object);
        }
        AddStopwatchMessage addStopwatchMessage = (AddStopwatchMessage)object;
        if (!this.getId().equals(addStopwatchMessage.getId())) {
            return false;
        }
        if (!this.getName().equals(addStopwatchMessage.getName())) {
            return false;
        }
        if (this.getResetOnStart() != addStopwatchMessage.getResetOnStart()) {
            return false;
        }
        if (this.getPreventModification() != addStopwatchMessage.getPreventModification()) {
            return false;
        }
        if (this.getHideWhenStopped() != addStopwatchMessage.getHideWhenStopped()) {
            return false;
        }
        if (!this.getDisplayFormat().equals(addStopwatchMessage.getDisplayFormat())) {
            return false;
        }
        if (this.hasTextColor() != addStopwatchMessage.hasTextColor()) {
            return false;
        }
        if (this.hasTextColor() && !this.getTextColor().equals(addStopwatchMessage.getTextColor())) {
            return false;
        }
        if (this.hasHudPosition() != addStopwatchMessage.hasHudPosition()) {
            return false;
        }
        if (this.hasHudPosition() && !this.getHudPosition().equals(addStopwatchMessage.getHudPosition())) {
            return false;
        }
        return this.getUnknownFields().equals(addStopwatchMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + AddStopwatchMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getName().hashCode();
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getResetOnStart());
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getPreventModification());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getHideWhenStopped());
        n = 37 * n + 6;
        n = 53 * n + this.getDisplayFormat().hashCode();
        if (this.hasTextColor()) {
            n = 37 * n + 7;
            n = 53 * n + this.getTextColor().hashCode();
        }
        if (this.hasHudPosition()) {
            n = 37 * n + 8;
            n = 53 * n + this.getHudPosition().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static AddStopwatchMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static AddStopwatchMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static AddStopwatchMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static AddStopwatchMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static AddStopwatchMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static AddStopwatchMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static AddStopwatchMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static AddStopwatchMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AddStopwatchMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AddStopwatchMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AddStopwatchMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static AddStopwatchMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_newBuilderForType() {
        return AddStopwatchMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(AddStopwatchMessage addStopwatchMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_toBuilder().mergeFrom(addStopwatchMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static AddStopwatchMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<AddStopwatchMessage> parser() {
        return PARSER;
    }

    public Parser<AddStopwatchMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public AddStopwatchMessage com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements AddStopwatchMessageOrBuilder {
        private int bitField0_;
        private Object id_ = "";
        private Object name_ = "";
        private boolean resetOnStart_;
        private boolean preventModification_;
        private boolean hideWhenStopped_;
        private Object displayFormat_ = "";
        private Color textColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> textColorBuilder_;
        private HudPosition hudPosition_;
        private SingleFieldBuilderV3<HudPosition, HudPosition.Builder, HudPositionOrBuilder> hudPositionBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(AddStopwatchMessage.class, Builder.class);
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
                this.getTextColorFieldBuilder();
                this.getHudPositionFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = "";
            this.name_ = "";
            this.resetOnStart_ = false;
            this.preventModification_ = false;
            this.hideWhenStopped_ = false;
            this.displayFormat_ = "";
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
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_descriptor;
        }

        @Override
        public AddStopwatchMessage com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_getDefaultInstanceForType() {
            return AddStopwatchMessage.getDefaultInstance();
        }

        @Override
        public AddStopwatchMessage com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_build() {
            AddStopwatchMessage addStopwatchMessage = this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_buildPartial();
            if (!addStopwatchMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(addStopwatchMessage);
            }
            return addStopwatchMessage;
        }

        @Override
        public AddStopwatchMessage com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_buildPartial() {
            AddStopwatchMessage addStopwatchMessage = new AddStopwatchMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(addStopwatchMessage);
            }
            this.onBuilt();
            return addStopwatchMessage;
        }

        private void buildPartial0(AddStopwatchMessage addStopwatchMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                addStopwatchMessage.id_ = this.id_;
            }
            if ((n & 2) != 0) {
                addStopwatchMessage.name_ = this.name_;
            }
            if ((n & 4) != 0) {
                addStopwatchMessage.resetOnStart_ = this.resetOnStart_;
            }
            if ((n & 8) != 0) {
                addStopwatchMessage.preventModification_ = this.preventModification_;
            }
            if ((n & 0x10) != 0) {
                addStopwatchMessage.hideWhenStopped_ = this.hideWhenStopped_;
            }
            if ((n & 0x20) != 0) {
                addStopwatchMessage.displayFormat_ = this.displayFormat_;
            }
            int n2 = 0;
            if ((n & 0x40) != 0) {
                addStopwatchMessage.textColor_ = this.textColorBuilder_ == null ? this.textColor_ : this.textColorBuilder_.build();
                n2 |= 1;
            }
            if ((n & 0x80) != 0) {
                addStopwatchMessage.hudPosition_ = this.hudPositionBuilder_ == null ? this.hudPosition_ : this.hudPositionBuilder_.build();
                n2 |= 2;
            }
            AddStopwatchMessage addStopwatchMessage2 = addStopwatchMessage;
            addStopwatchMessage2.bitField0_ = addStopwatchMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(Message message) {
            if (message instanceof AddStopwatchMessage) {
                return this.mergeFrom((AddStopwatchMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(AddStopwatchMessage addStopwatchMessage) {
            if (addStopwatchMessage == AddStopwatchMessage.getDefaultInstance()) {
                return this;
            }
            if (!addStopwatchMessage.getId().isEmpty()) {
                this.id_ = addStopwatchMessage.id_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!addStopwatchMessage.getName().isEmpty()) {
                this.name_ = addStopwatchMessage.name_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (addStopwatchMessage.getResetOnStart()) {
                this.setResetOnStart(addStopwatchMessage.getResetOnStart());
            }
            if (addStopwatchMessage.getPreventModification()) {
                this.setPreventModification(addStopwatchMessage.getPreventModification());
            }
            if (addStopwatchMessage.getHideWhenStopped()) {
                this.setHideWhenStopped(addStopwatchMessage.getHideWhenStopped());
            }
            if (!addStopwatchMessage.getDisplayFormat().isEmpty()) {
                this.displayFormat_ = addStopwatchMessage.displayFormat_;
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            if (addStopwatchMessage.hasTextColor()) {
                this.mergeTextColor(addStopwatchMessage.getTextColor());
            }
            if (addStopwatchMessage.hasHudPosition()) {
                this.mergeHudPosition(addStopwatchMessage.getHudPosition());
            }
            this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeUnknownFields(addStopwatchMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.id_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block16;
                        }
                        case 18: {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block16;
                        }
                        case 24: {
                            this.resetOnStart_ = codedInputStream.readBool();
                            this.bitField0_ |= 4;
                            continue block16;
                        }
                        case 32: {
                            this.preventModification_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block16;
                        }
                        case 40: {
                            this.hideWhenStopped_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block16;
                        }
                        case 50: {
                            this.displayFormat_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x20;
                            continue block16;
                        }
                        case 58: {
                            codedInputStream.readMessage(this.getTextColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x40;
                            continue block16;
                        }
                        case 66: {
                            codedInputStream.readMessage(this.getHudPositionFieldBuilder().getBuilder(), extensionRegistryLite);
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
            this.id_ = AddStopwatchMessage.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            AddStopwatchMessage.checkByteStringIsUtf8(byteString);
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
            this.name_ = AddStopwatchMessage.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            AddStopwatchMessage.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getResetOnStart() {
            return this.resetOnStart_;
        }

        public Builder setResetOnStart(boolean bl) {
            this.resetOnStart_ = bl;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearResetOnStart() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.resetOnStart_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getPreventModification() {
            return this.preventModification_;
        }

        public Builder setPreventModification(boolean bl) {
            this.preventModification_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearPreventModification() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.preventModification_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getHideWhenStopped() {
            return this.hideWhenStopped_;
        }

        public Builder setHideWhenStopped(boolean bl) {
            this.hideWhenStopped_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearHideWhenStopped() {
            this.bitField0_ &= 0xFFFFFFEF;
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
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearDisplayFormat() {
            this.displayFormat_ = AddStopwatchMessage.getDefaultInstance().getDisplayFormat();
            this.bitField0_ &= 0xFFFFFFDF;
            this.onChanged();
            return this;
        }

        public Builder setDisplayFormatBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            AddStopwatchMessage.checkByteStringIsUtf8(byteString);
            this.displayFormat_ = byteString;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasTextColor() {
            return (this.bitField0_ & 0x40) != 0;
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
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder setTextColor(Color.Builder builder) {
            if (this.textColorBuilder_ == null) {
                this.textColor_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.textColorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder mergeTextColor(Color color) {
            if (this.textColorBuilder_ == null) {
                if ((this.bitField0_ & 0x40) != 0 && this.textColor_ != null && this.textColor_ != Color.getDefaultInstance()) {
                    this.getTextColorBuilder().mergeFrom(color);
                } else {
                    this.textColor_ = color;
                }
            } else {
                this.textColorBuilder_.mergeFrom(color);
            }
            if (this.textColor_ != null) {
                this.bitField0_ |= 0x40;
                this.onChanged();
            }
            return this;
        }

        public Builder clearTextColor() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.textColor_ = null;
            if (this.textColorBuilder_ != null) {
                this.textColorBuilder_.dispose();
                this.textColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getTextColorBuilder() {
            this.bitField0_ |= 0x40;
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
            return (this.bitField0_ & 0x80) != 0;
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
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder setHudPosition(HudPosition.Builder builder) {
            if (this.hudPositionBuilder_ == null) {
                this.hudPosition_ = builder.com_lunarclient_apollo_hud_v1_HudPosition_build();
            } else {
                this.hudPositionBuilder_.setMessage(builder.com_lunarclient_apollo_hud_v1_HudPosition_build());
            }
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder mergeHudPosition(HudPosition hudPosition) {
            if (this.hudPositionBuilder_ == null) {
                if ((this.bitField0_ & 0x80) != 0 && this.hudPosition_ != null && this.hudPosition_ != HudPosition.getDefaultInstance()) {
                    this.getHudPositionBuilder().mergeFrom(hudPosition);
                } else {
                    this.hudPosition_ = hudPosition;
                }
            } else {
                this.hudPositionBuilder_.mergeFrom(hudPosition);
            }
            if (this.hudPosition_ != null) {
                this.bitField0_ |= 0x80;
                this.onChanged();
            }
            return this;
        }

        public Builder clearHudPosition() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.hudPosition_ = null;
            if (this.hudPositionBuilder_ != null) {
                this.hudPositionBuilder_.dispose();
                this.hudPositionBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public HudPosition.Builder getHudPositionBuilder() {
            this.bitField0_ |= 0x80;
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
        public final Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage$Builder_clone();
        }
    }
}

