/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.border.v1;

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
import com.lunarclient.apollo.border.v1.DisplayBorderMessageOrBuilder;
import com.lunarclient.apollo.border.v1.SchemaProto;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Cuboid2D;
import com.lunarclient.apollo.common.v1.Cuboid2DOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayBorderMessage
extends GeneratedMessageV3
implements DisplayBorderMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    volatile private Object id_ = "";
    public static final int WORLD_FIELD_NUMBER = 2;
    volatile private Object world_ = "";
    public static final int CANCEL_ENTRY_FIELD_NUMBER = 3;
    private boolean cancelEntry_ = false;
    public static final int CANCEL_EXIT_FIELD_NUMBER = 4;
    private boolean cancelExit_ = false;
    public static final int CAN_SHRINK_OR_EXPAND_FIELD_NUMBER = 5;
    private boolean canShrinkOrExpand_ = false;
    public static final int COLOR_FIELD_NUMBER = 6;
    private Color color_;
    public static final int BOUNDS_FIELD_NUMBER = 7;
    private Cuboid2D bounds_;
    public static final int DURATION_TICKS_FIELD_NUMBER = 8;
    private int durationTicks_ = 0;
    private byte memoizedIsInitialized = -1;
    private static final DisplayBorderMessage DEFAULT_INSTANCE = new DisplayBorderMessage();
    private static final Parser<DisplayBorderMessage> PARSER = new AbstractParser<DisplayBorderMessage>(){

        @Override
        public DisplayBorderMessage com_lunarclient_apollo_border_v1_DisplayBorderMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayBorderMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_border_v1_DisplayBorderMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_border_v1_DisplayBorderMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_border_v1_DisplayBorderMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_border_v1_DisplayBorderMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayBorderMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayBorderMessage() {
        super();
        this.id_ = "";
        this.world_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayBorderMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_border_v1_DisplayBorderMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_border_v1_DisplayBorderMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayBorderMessage.class, Builder.class);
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
    public String getWorld() {
        Object object = this.world_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.world_ = string;
        return string;
    }

    @Override
    public ByteString getWorldBytes() {
        Object object = this.world_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.world_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean getCancelEntry() {
        return this.cancelEntry_;
    }

    @Override
    public boolean getCancelExit() {
        return this.cancelExit_;
    }

    @Override
    public boolean getCanShrinkOrExpand() {
        return this.canShrinkOrExpand_;
    }

    @Override
    public boolean hasColor() {
        return (this.bitField0_ & 1) != 0;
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
    public boolean hasBounds() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public Cuboid2D getBounds() {
        return this.bounds_ == null ? Cuboid2D.getDefaultInstance() : this.bounds_;
    }

    @Override
    public Cuboid2DOrBuilder getBoundsOrBuilder() {
        return this.bounds_ == null ? Cuboid2D.getDefaultInstance() : this.bounds_;
    }

    @Override
    public int getDurationTicks() {
        return this.durationTicks_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.world_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.world_);
        }
        if (this.cancelEntry_) {
            codedOutputStream.writeBool(3, this.cancelEntry_);
        }
        if (this.cancelExit_) {
            codedOutputStream.writeBool(4, this.cancelExit_);
        }
        if (this.canShrinkOrExpand_) {
            codedOutputStream.writeBool(5, this.canShrinkOrExpand_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(6, this.getColor());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(7, this.getBounds());
        }
        if (this.durationTicks_ != 0) {
            codedOutputStream.writeInt32(8, this.durationTicks_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.world_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.world_);
        }
        if (this.cancelEntry_) {
            n += CodedOutputStream.computeBoolSize(3, this.cancelEntry_);
        }
        if (this.cancelExit_) {
            n += CodedOutputStream.computeBoolSize(4, this.cancelExit_);
        }
        if (this.canShrinkOrExpand_) {
            n += CodedOutputStream.computeBoolSize(5, this.canShrinkOrExpand_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(6, this.getColor());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(7, this.getBounds());
        }
        if (this.durationTicks_ != 0) {
            n += CodedOutputStream.computeInt32Size(8, this.durationTicks_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayBorderMessage)) {
            return super.equals(object);
        }
        DisplayBorderMessage displayBorderMessage = (DisplayBorderMessage)object;
        if (!this.getId().equals(displayBorderMessage.getId())) {
            return false;
        }
        if (!this.getWorld().equals(displayBorderMessage.getWorld())) {
            return false;
        }
        if (this.getCancelEntry() != displayBorderMessage.getCancelEntry()) {
            return false;
        }
        if (this.getCancelExit() != displayBorderMessage.getCancelExit()) {
            return false;
        }
        if (this.getCanShrinkOrExpand() != displayBorderMessage.getCanShrinkOrExpand()) {
            return false;
        }
        if (this.hasColor() != displayBorderMessage.hasColor()) {
            return false;
        }
        if (this.hasColor() && !this.getColor().equals(displayBorderMessage.getColor())) {
            return false;
        }
        if (this.hasBounds() != displayBorderMessage.hasBounds()) {
            return false;
        }
        if (this.hasBounds() && !this.getBounds().equals(displayBorderMessage.getBounds())) {
            return false;
        }
        if (this.getDurationTicks() != displayBorderMessage.getDurationTicks()) {
            return false;
        }
        return this.getUnknownFields().equals(displayBorderMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayBorderMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getWorld().hashCode();
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getCancelEntry());
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getCancelExit());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getCanShrinkOrExpand());
        if (this.hasColor()) {
            n = 37 * n + 6;
            n = 53 * n + this.getColor().hashCode();
        }
        if (this.hasBounds()) {
            n = 37 * n + 7;
            n = 53 * n + this.getBounds().hashCode();
        }
        n = 37 * n + 8;
        n = 53 * n + this.getDurationTicks();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayBorderMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayBorderMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayBorderMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayBorderMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayBorderMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayBorderMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayBorderMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayBorderMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayBorderMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayBorderMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayBorderMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayBorderMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_newBuilderForType() {
        return DisplayBorderMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayBorderMessage displayBorderMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_toBuilder().mergeFrom(displayBorderMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayBorderMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayBorderMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayBorderMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayBorderMessage com_lunarclient_apollo_border_v1_DisplayBorderMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayBorderMessageOrBuilder {
        private int bitField0_;
        private Object id_ = "";
        private Object world_ = "";
        private boolean cancelEntry_;
        private boolean cancelExit_;
        private boolean canShrinkOrExpand_;
        private Color color_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> colorBuilder_;
        private Cuboid2D bounds_;
        private SingleFieldBuilderV3<Cuboid2D, Cuboid2D.Builder, Cuboid2DOrBuilder> boundsBuilder_;
        private int durationTicks_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_border_v1_DisplayBorderMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_border_v1_DisplayBorderMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayBorderMessage.class, Builder.class);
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
                this.getColorFieldBuilder();
                this.getBoundsFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = "";
            this.world_ = "";
            this.cancelEntry_ = false;
            this.cancelExit_ = false;
            this.canShrinkOrExpand_ = false;
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.bounds_ = null;
            if (this.boundsBuilder_ != null) {
                this.boundsBuilder_.dispose();
                this.boundsBuilder_ = null;
            }
            this.durationTicks_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_border_v1_DisplayBorderMessage_descriptor;
        }

        @Override
        public DisplayBorderMessage com_lunarclient_apollo_border_v1_DisplayBorderMessage_getDefaultInstanceForType() {
            return DisplayBorderMessage.getDefaultInstance();
        }

        @Override
        public DisplayBorderMessage com_lunarclient_apollo_border_v1_DisplayBorderMessage_build() {
            DisplayBorderMessage displayBorderMessage = this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_buildPartial();
            if (!displayBorderMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayBorderMessage);
            }
            return displayBorderMessage;
        }

        @Override
        public DisplayBorderMessage com_lunarclient_apollo_border_v1_DisplayBorderMessage_buildPartial() {
            DisplayBorderMessage displayBorderMessage = new DisplayBorderMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayBorderMessage);
            }
            this.onBuilt();
            return displayBorderMessage;
        }

        private void buildPartial0(DisplayBorderMessage displayBorderMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayBorderMessage.id_ = this.id_;
            }
            if ((n & 2) != 0) {
                displayBorderMessage.world_ = this.world_;
            }
            if ((n & 4) != 0) {
                displayBorderMessage.cancelEntry_ = this.cancelEntry_;
            }
            if ((n & 8) != 0) {
                displayBorderMessage.cancelExit_ = this.cancelExit_;
            }
            if ((n & 0x10) != 0) {
                displayBorderMessage.canShrinkOrExpand_ = this.canShrinkOrExpand_;
            }
            int n2 = 0;
            if ((n & 0x20) != 0) {
                displayBorderMessage.color_ = this.colorBuilder_ == null ? this.color_ : this.colorBuilder_.build();
                n2 |= 1;
            }
            if ((n & 0x40) != 0) {
                displayBorderMessage.bounds_ = this.boundsBuilder_ == null ? this.bounds_ : this.boundsBuilder_.build();
                n2 |= 2;
            }
            if ((n & 0x80) != 0) {
                displayBorderMessage.durationTicks_ = this.durationTicks_;
            }
            DisplayBorderMessage displayBorderMessage2 = displayBorderMessage;
            displayBorderMessage2.bitField0_ = displayBorderMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayBorderMessage) {
                return this.mergeFrom((DisplayBorderMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayBorderMessage displayBorderMessage) {
            if (displayBorderMessage == DisplayBorderMessage.getDefaultInstance()) {
                return this;
            }
            if (!displayBorderMessage.getId().isEmpty()) {
                this.id_ = displayBorderMessage.id_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!displayBorderMessage.getWorld().isEmpty()) {
                this.world_ = displayBorderMessage.world_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (displayBorderMessage.getCancelEntry()) {
                this.setCancelEntry(displayBorderMessage.getCancelEntry());
            }
            if (displayBorderMessage.getCancelExit()) {
                this.setCancelExit(displayBorderMessage.getCancelExit());
            }
            if (displayBorderMessage.getCanShrinkOrExpand()) {
                this.setCanShrinkOrExpand(displayBorderMessage.getCanShrinkOrExpand());
            }
            if (displayBorderMessage.hasColor()) {
                this.mergeColor(displayBorderMessage.getColor());
            }
            if (displayBorderMessage.hasBounds()) {
                this.mergeBounds(displayBorderMessage.getBounds());
            }
            if (displayBorderMessage.getDurationTicks() != 0) {
                this.setDurationTicks(displayBorderMessage.getDurationTicks());
            }
            this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeUnknownFields(displayBorderMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.world_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block16;
                        }
                        case 24: {
                            this.cancelEntry_ = codedInputStream.readBool();
                            this.bitField0_ |= 4;
                            continue block16;
                        }
                        case 32: {
                            this.cancelExit_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block16;
                        }
                        case 40: {
                            this.canShrinkOrExpand_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block16;
                        }
                        case 50: {
                            codedInputStream.readMessage(this.getColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x20;
                            continue block16;
                        }
                        case 58: {
                            codedInputStream.readMessage(this.getBoundsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x40;
                            continue block16;
                        }
                        case 64: {
                            this.durationTicks_ = codedInputStream.readInt32();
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
            this.id_ = DisplayBorderMessage.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayBorderMessage.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public String getWorld() {
            Object object = this.world_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.world_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getWorldBytes() {
            Object object = this.world_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.world_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setWorld(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.world_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearWorld() {
            this.world_ = DisplayBorderMessage.getDefaultInstance().getWorld();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setWorldBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayBorderMessage.checkByteStringIsUtf8(byteString);
            this.world_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getCancelEntry() {
            return this.cancelEntry_;
        }

        public Builder setCancelEntry(boolean bl) {
            this.cancelEntry_ = bl;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearCancelEntry() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.cancelEntry_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getCancelExit() {
            return this.cancelExit_;
        }

        public Builder setCancelExit(boolean bl) {
            this.cancelExit_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearCancelExit() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.cancelExit_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getCanShrinkOrExpand() {
            return this.canShrinkOrExpand_;
        }

        public Builder setCanShrinkOrExpand(boolean bl) {
            this.canShrinkOrExpand_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearCanShrinkOrExpand() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.canShrinkOrExpand_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasColor() {
            return (this.bitField0_ & 0x20) != 0;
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
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder setColor(Color.Builder builder) {
            if (this.colorBuilder_ == null) {
                this.color_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.colorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder mergeColor(Color color) {
            if (this.colorBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0 && this.color_ != null && this.color_ != Color.getDefaultInstance()) {
                    this.getColorBuilder().mergeFrom(color);
                } else {
                    this.color_ = color;
                }
            } else {
                this.colorBuilder_.mergeFrom(color);
            }
            if (this.color_ != null) {
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            return this;
        }

        public Builder clearColor() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getColorBuilder() {
            this.bitField0_ |= 0x20;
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
        public boolean hasBounds() {
            return (this.bitField0_ & 0x40) != 0;
        }

        @Override
        public Cuboid2D getBounds() {
            if (this.boundsBuilder_ == null) {
                return this.bounds_ == null ? Cuboid2D.getDefaultInstance() : this.bounds_;
            }
            return this.boundsBuilder_.getMessage();
        }

        public Builder setBounds(Cuboid2D cuboid2D) {
            if (this.boundsBuilder_ == null) {
                if (cuboid2D == null) {
                    throw new NullPointerException();
                }
                this.bounds_ = cuboid2D;
            } else {
                this.boundsBuilder_.setMessage(cuboid2D);
            }
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder setBounds(Cuboid2D.Builder builder) {
            if (this.boundsBuilder_ == null) {
                this.bounds_ = builder.com_lunarclient_apollo_common_v1_Cuboid2D_build();
            } else {
                this.boundsBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Cuboid2D_build());
            }
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder mergeBounds(Cuboid2D cuboid2D) {
            if (this.boundsBuilder_ == null) {
                if ((this.bitField0_ & 0x40) != 0 && this.bounds_ != null && this.bounds_ != Cuboid2D.getDefaultInstance()) {
                    this.getBoundsBuilder().mergeFrom(cuboid2D);
                } else {
                    this.bounds_ = cuboid2D;
                }
            } else {
                this.boundsBuilder_.mergeFrom(cuboid2D);
            }
            if (this.bounds_ != null) {
                this.bitField0_ |= 0x40;
                this.onChanged();
            }
            return this;
        }

        public Builder clearBounds() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.bounds_ = null;
            if (this.boundsBuilder_ != null) {
                this.boundsBuilder_.dispose();
                this.boundsBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Cuboid2D.Builder getBoundsBuilder() {
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this.getBoundsFieldBuilder().getBuilder();
        }

        @Override
        public Cuboid2DOrBuilder getBoundsOrBuilder() {
            if (this.boundsBuilder_ != null) {
                return this.boundsBuilder_.getMessageOrBuilder();
            }
            return this.bounds_ == null ? Cuboid2D.getDefaultInstance() : this.bounds_;
        }

        private SingleFieldBuilderV3<Cuboid2D, Cuboid2D.Builder, Cuboid2DOrBuilder> getBoundsFieldBuilder() {
            if (this.boundsBuilder_ == null) {
                this.boundsBuilder_ = new SingleFieldBuilderV3(this.getBounds(), this.getParentForChildren(), this.isClean());
                this.bounds_ = null;
            }
            return this.boundsBuilder_;
        }

        @Override
        public int getDurationTicks() {
            return this.durationTicks_;
        }

        public Builder setDurationTicks(int n) {
            this.durationTicks_ = n;
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder clearDurationTicks() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.durationTicks_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_border_v1_DisplayBorderMessage$Builder_clone();
        }
    }
}

