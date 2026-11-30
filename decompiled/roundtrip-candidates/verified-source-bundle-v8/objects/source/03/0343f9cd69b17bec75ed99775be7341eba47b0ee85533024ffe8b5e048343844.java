/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.waypoint.v1;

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
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.waypoint.v1.DisplayWaypointMessageOrBuilder;
import com.lunarclient.apollo.waypoint.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayWaypointMessage
extends GeneratedMessageV3
implements DisplayWaypointMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int NAME_FIELD_NUMBER = 1;
    private volatile Object name_ = "";
    public static final int LOCATION_FIELD_NUMBER = 2;
    private BlockLocation location_;
    public static final int COLOR_FIELD_NUMBER = 3;
    private Color color_;
    public static final int PREVENT_REMOVAL_FIELD_NUMBER = 4;
    private boolean preventRemoval_ = false;
    public static final int HIDDEN_FIELD_NUMBER = 5;
    private boolean hidden_ = false;
    private byte memoizedIsInitialized = (byte)-1;
    private static final DisplayWaypointMessage DEFAULT_INSTANCE = new DisplayWaypointMessage();
    private static final Parser<DisplayWaypointMessage> PARSER = new AbstractParser<DisplayWaypointMessage>(){

        @Override
        public DisplayWaypointMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayWaypointMessage.newBuilder();
            try {
                builder.mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.buildPartial());
            }
            return builder.buildPartial();
        }
    };

    private DisplayWaypointMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayWaypointMessage() {
        super();
        this.name_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayWaypointMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayWaypointMessage.class, Builder.class);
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
    public boolean hasLocation() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public BlockLocation getLocation() {
        return this.location_ == null ? BlockLocation.getDefaultInstance() : this.location_;
    }

    @Override
    public BlockLocationOrBuilder getLocationOrBuilder() {
        return this.location_ == null ? BlockLocation.getDefaultInstance() : this.location_;
    }

    @Override
    public boolean hasColor() {
        return (this.bitField0_ & 2) != 0;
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
    public boolean getPreventRemoval() {
        return this.preventRemoval_;
    }

    @Override
    public boolean getHidden() {
        return this.hidden_;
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
            codedOutputStream.writeMessage(2, this.getLocation());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getColor());
        }
        if (this.preventRemoval_) {
            codedOutputStream.writeBool(4, this.preventRemoval_);
        }
        if (this.hidden_) {
            codedOutputStream.writeBool(5, this.hidden_);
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
            n += CodedOutputStream.computeMessageSize(2, this.getLocation());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getColor());
        }
        if (this.preventRemoval_) {
            n += CodedOutputStream.computeBoolSize(4, this.preventRemoval_);
        }
        if (this.hidden_) {
            n += CodedOutputStream.computeBoolSize(5, this.hidden_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayWaypointMessage)) {
            return super.equals(object);
        }
        DisplayWaypointMessage displayWaypointMessage = (DisplayWaypointMessage)object;
        if (!this.getName().equals(displayWaypointMessage.getName())) {
            return false;
        }
        if (this.hasLocation() != displayWaypointMessage.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(displayWaypointMessage.getLocation())) {
            return false;
        }
        if (this.hasColor() != displayWaypointMessage.hasColor()) {
            return false;
        }
        if (this.hasColor() && !this.getColor().equals(displayWaypointMessage.getColor())) {
            return false;
        }
        if (this.getPreventRemoval() != displayWaypointMessage.getPreventRemoval()) {
            return false;
        }
        if (this.getHidden() != displayWaypointMessage.getHidden()) {
            return false;
        }
        return this.getUnknownFields().equals(displayWaypointMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayWaypointMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getName().hashCode();
        if (this.hasLocation()) {
            n = 37 * n + 2;
            n = 53 * n + this.getLocation().hashCode();
        }
        if (this.hasColor()) {
            n = 37 * n + 3;
            n = 53 * n + this.getColor().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getPreventRemoval());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getHidden());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayWaypointMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayWaypointMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayWaypointMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayWaypointMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayWaypointMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayWaypointMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayWaypointMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayWaypointMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayWaypointMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayWaypointMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayWaypointMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayWaypointMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return DisplayWaypointMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(DisplayWaypointMessage displayWaypointMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(displayWaypointMessage);
    }

    @Override
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayWaypointMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayWaypointMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayWaypointMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayWaypointMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayWaypointMessageOrBuilder {
        private int bitField0_;
        private Object name_ = "";
        private BlockLocation location_;
        private SingleFieldBuilderV3<BlockLocation, BlockLocation.Builder, BlockLocationOrBuilder> locationBuilder_;
        private Color color_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> colorBuilder_;
        private boolean preventRemoval_;
        private boolean hidden_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayWaypointMessage.class, Builder.class);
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
                this.getLocationFieldBuilder();
                this.getColorFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.name_ = "";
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
            this.preventRemoval_ = false;
            this.hidden_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_descriptor;
        }

        @Override
        public DisplayWaypointMessage getDefaultInstanceForType() {
            return DisplayWaypointMessage.getDefaultInstance();
        }

        @Override
        public DisplayWaypointMessage build() {
            DisplayWaypointMessage displayWaypointMessage = this.buildPartial();
            if (!displayWaypointMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayWaypointMessage);
            }
            return displayWaypointMessage;
        }

        @Override
        public DisplayWaypointMessage buildPartial() {
            DisplayWaypointMessage displayWaypointMessage = new DisplayWaypointMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayWaypointMessage);
            }
            this.onBuilt();
            return displayWaypointMessage;
        }

        private void buildPartial0(DisplayWaypointMessage displayWaypointMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayWaypointMessage.name_ = this.name_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                displayWaypointMessage.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                displayWaypointMessage.color_ = this.colorBuilder_ == null ? this.color_ : this.colorBuilder_.build();
                n2 |= 2;
            }
            if ((n & 8) != 0) {
                displayWaypointMessage.preventRemoval_ = this.preventRemoval_;
            }
            if ((n & 0x10) != 0) {
                displayWaypointMessage.hidden_ = this.hidden_;
            }
            DisplayWaypointMessage displayWaypointMessage2 = displayWaypointMessage;
            displayWaypointMessage2.bitField0_ = displayWaypointMessage2.bitField0_ | n2;
        }

        @Override
        public Builder clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder mergeFrom(Message message) {
            if (message instanceof DisplayWaypointMessage) {
                return this.mergeFrom((DisplayWaypointMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayWaypointMessage displayWaypointMessage) {
            if (displayWaypointMessage == DisplayWaypointMessage.getDefaultInstance()) {
                return this;
            }
            if (!displayWaypointMessage.getName().isEmpty()) {
                this.name_ = displayWaypointMessage.name_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (displayWaypointMessage.hasLocation()) {
                this.mergeLocation(displayWaypointMessage.getLocation());
            }
            if (displayWaypointMessage.hasColor()) {
                this.mergeColor(displayWaypointMessage.getColor());
            }
            if (displayWaypointMessage.getPreventRemoval()) {
                this.setPreventRemoval(displayWaypointMessage.getPreventRemoval());
            }
            if (displayWaypointMessage.getHidden()) {
                this.setHidden(displayWaypointMessage.getHidden());
            }
            this.mergeUnknownFields(displayWaypointMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block13: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block13;
                        }
                        case 10: {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block13;
                        }
                        case 32: {
                            this.preventRemoval_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block13;
                        }
                        case 40: {
                            this.hidden_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block13;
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
            this.name_ = DisplayWaypointMessage.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayWaypointMessage.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasLocation() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public BlockLocation getLocation() {
            if (this.locationBuilder_ == null) {
                return this.location_ == null ? BlockLocation.getDefaultInstance() : this.location_;
            }
            return this.locationBuilder_.getMessage();
        }

        public Builder setLocation(BlockLocation blockLocation) {
            if (this.locationBuilder_ == null) {
                if (blockLocation == null) {
                    throw new NullPointerException();
                }
                this.location_ = blockLocation;
            } else {
                this.locationBuilder_.setMessage(blockLocation);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setLocation(BlockLocation.Builder builder) {
            if (this.locationBuilder_ == null) {
                this.location_ = builder.build();
            } else {
                this.locationBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeLocation(BlockLocation blockLocation) {
            if (this.locationBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.location_ != null && this.location_ != BlockLocation.getDefaultInstance()) {
                    this.getLocationBuilder().mergeFrom(blockLocation);
                } else {
                    this.location_ = blockLocation;
                }
            } else {
                this.locationBuilder_.mergeFrom(blockLocation);
            }
            if (this.location_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLocation() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public BlockLocation.Builder getLocationBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getLocationFieldBuilder().getBuilder();
        }

        @Override
        public BlockLocationOrBuilder getLocationOrBuilder() {
            if (this.locationBuilder_ != null) {
                return this.locationBuilder_.getMessageOrBuilder();
            }
            return this.location_ == null ? BlockLocation.getDefaultInstance() : this.location_;
        }

        private SingleFieldBuilderV3<BlockLocation, BlockLocation.Builder, BlockLocationOrBuilder> getLocationFieldBuilder() {
            if (this.locationBuilder_ == null) {
                this.locationBuilder_ = new SingleFieldBuilderV3(this.getLocation(), this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            return this.locationBuilder_;
        }

        @Override
        public boolean hasColor() {
            return (this.bitField0_ & 4) != 0;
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
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setColor(Color.Builder builder) {
            if (this.colorBuilder_ == null) {
                this.color_ = builder.build();
            } else {
                this.colorBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeColor(Color color) {
            if (this.colorBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.color_ != null && this.color_ != Color.getDefaultInstance()) {
                    this.getColorBuilder().mergeFrom(color);
                } else {
                    this.color_ = color;
                }
            } else {
                this.colorBuilder_.mergeFrom(color);
            }
            if (this.color_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearColor() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getColorBuilder() {
            this.bitField0_ |= 4;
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
        public boolean getPreventRemoval() {
            return this.preventRemoval_;
        }

        public Builder setPreventRemoval(boolean bl) {
            this.preventRemoval_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearPreventRemoval() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.preventRemoval_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getHidden() {
            return this.hidden_;
        }

        public Builder setHidden(boolean bl) {
            this.hidden_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearHidden() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.hidden_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

