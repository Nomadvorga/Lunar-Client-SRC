/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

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
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.DisplaySprayMessageOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.SchemaProto;
import com.lunarclient.apollo.packetenrichment.v1.Direction;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplaySprayMessage
extends GeneratedMessageV3
implements DisplaySprayMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int SPRAY_ID_FIELD_NUMBER = 1;
    private int sprayId_ = 0;
    public static final int LOCATION_FIELD_NUMBER = 2;
    private BlockLocation location_;
    public static final int FACING_FIELD_NUMBER = 3;
    private int facing_ = 0;
    public static final int ROTATION_FIELD_NUMBER = 4;
    private float rotation_ = 0.0f;
    public static final int DURATION_FIELD_NUMBER = 5;
    private Duration duration_;
    private byte memoizedIsInitialized = -1;
    private static final DisplaySprayMessage DEFAULT_INSTANCE = new DisplaySprayMessage();
    private static final Parser<DisplaySprayMessage> PARSER = new AbstractParser<DisplaySprayMessage>(){

        @Override
        public DisplaySprayMessage com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplaySprayMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplaySprayMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplaySprayMessage() {
        super();
        this.facing_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplaySprayMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplaySprayMessage.class, Builder.class);
    }

    @Override
    public int getSprayId() {
        return this.sprayId_;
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
    public int getFacingValue() {
        return this.facing_;
    }

    @Override
    public Direction getFacing() {
        Direction direction = Direction.forNumber(this.facing_);
        return direction == null ? Direction.UNRECOGNIZED : direction;
    }

    @Override
    public float getRotation() {
        return this.rotation_;
    }

    @Override
    public boolean hasDuration() {
        return (this.bitField0_ & 2) != 0;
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
        if (this.sprayId_ != 0) {
            codedOutputStream.writeInt32(1, this.sprayId_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getLocation());
        }
        if (this.facing_ != Direction.DIRECTION_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(3, this.facing_);
        }
        if (Float.floatToRawIntBits(this.rotation_) != 0) {
            codedOutputStream.writeFloat(4, this.rotation_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(5, this.getDuration());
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
        if (this.sprayId_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.sprayId_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getLocation());
        }
        if (this.facing_ != Direction.DIRECTION_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(3, this.facing_);
        }
        if (Float.floatToRawIntBits(this.rotation_) != 0) {
            n += CodedOutputStream.computeFloatSize(4, this.rotation_);
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(5, this.getDuration());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplaySprayMessage)) {
            return super.equals(object);
        }
        DisplaySprayMessage displaySprayMessage = (DisplaySprayMessage)object;
        if (this.getSprayId() != displaySprayMessage.getSprayId()) {
            return false;
        }
        if (this.hasLocation() != displaySprayMessage.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(displaySprayMessage.getLocation())) {
            return false;
        }
        if (this.facing_ != displaySprayMessage.facing_) {
            return false;
        }
        if (Float.floatToIntBits(this.getRotation()) != Float.floatToIntBits(displaySprayMessage.getRotation())) {
            return false;
        }
        if (this.hasDuration() != displaySprayMessage.hasDuration()) {
            return false;
        }
        if (this.hasDuration() && !this.getDuration().equals(displaySprayMessage.getDuration())) {
            return false;
        }
        return this.getUnknownFields().equals(displaySprayMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplaySprayMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getSprayId();
        if (this.hasLocation()) {
            n = 37 * n + 2;
            n = 53 * n + this.getLocation().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + this.facing_;
        n = 37 * n + 4;
        n = 53 * n + Float.floatToIntBits(this.getRotation());
        if (this.hasDuration()) {
            n = 37 * n + 5;
            n = 53 * n + this.getDuration().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplaySprayMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplaySprayMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplaySprayMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplaySprayMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplaySprayMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplaySprayMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplaySprayMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplaySprayMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplaySprayMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplaySprayMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplaySprayMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplaySprayMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_newBuilderForType() {
        return DisplaySprayMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplaySprayMessage displaySprayMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_toBuilder().mergeFrom(displaySprayMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplaySprayMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplaySprayMessage> parser() {
        return PARSER;
    }

    public Parser<DisplaySprayMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplaySprayMessage com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplaySprayMessageOrBuilder {
        private int bitField0_;
        private int sprayId_;
        private BlockLocation location_;
        private SingleFieldBuilderV3<BlockLocation, BlockLocation.Builder, BlockLocationOrBuilder> locationBuilder_;
        private int facing_ = 0;
        private float rotation_;
        private Duration duration_;
        private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> durationBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplaySprayMessage.class, Builder.class);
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
                this.getDurationFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.sprayId_ = 0;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.facing_ = 0;
            this.rotation_ = 0.0f;
            this.duration_ = null;
            if (this.durationBuilder_ != null) {
                this.durationBuilder_.dispose();
                this.durationBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_descriptor;
        }

        @Override
        public DisplaySprayMessage com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_getDefaultInstanceForType() {
            return DisplaySprayMessage.getDefaultInstance();
        }

        @Override
        public DisplaySprayMessage com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_build() {
            DisplaySprayMessage displaySprayMessage = this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_buildPartial();
            if (!displaySprayMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displaySprayMessage);
            }
            return displaySprayMessage;
        }

        @Override
        public DisplaySprayMessage com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_buildPartial() {
            DisplaySprayMessage displaySprayMessage = new DisplaySprayMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displaySprayMessage);
            }
            this.onBuilt();
            return displaySprayMessage;
        }

        private void buildPartial0(DisplaySprayMessage displaySprayMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displaySprayMessage.sprayId_ = this.sprayId_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                displaySprayMessage.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                displaySprayMessage.facing_ = this.facing_;
            }
            if ((n & 8) != 0) {
                displaySprayMessage.rotation_ = this.rotation_;
            }
            if ((n & 0x10) != 0) {
                displaySprayMessage.duration_ = this.durationBuilder_ == null ? this.duration_ : this.durationBuilder_.build();
                n2 |= 2;
            }
            DisplaySprayMessage displaySprayMessage2 = displaySprayMessage;
            displaySprayMessage2.bitField0_ = displaySprayMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplaySprayMessage) {
                return this.mergeFrom((DisplaySprayMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplaySprayMessage displaySprayMessage) {
            if (displaySprayMessage == DisplaySprayMessage.getDefaultInstance()) {
                return this;
            }
            if (displaySprayMessage.getSprayId() != 0) {
                this.setSprayId(displaySprayMessage.getSprayId());
            }
            if (displaySprayMessage.hasLocation()) {
                this.mergeLocation(displaySprayMessage.getLocation());
            }
            if (displaySprayMessage.facing_ != 0) {
                this.setFacingValue(displaySprayMessage.getFacingValue());
            }
            if (displaySprayMessage.getRotation() != 0.0f) {
                this.setRotation(displaySprayMessage.getRotation());
            }
            if (displaySprayMessage.hasDuration()) {
                this.mergeDuration(displaySprayMessage.getDuration());
            }
            this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeUnknownFields(displaySprayMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 8: {
                            this.sprayId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 24: {
                            this.facing_ = codedInputStream.readEnum();
                            this.bitField0_ |= 4;
                            continue block13;
                        }
                        case 37: {
                            this.rotation_ = codedInputStream.readFloat();
                            this.bitField0_ |= 8;
                            continue block13;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getDurationFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public int getSprayId() {
            return this.sprayId_;
        }

        public Builder setSprayId(int n) {
            this.sprayId_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearSprayId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.sprayId_ = 0;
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
                this.location_ = builder.com_lunarclient_apollo_common_v1_BlockLocation_build();
            } else {
                this.locationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_BlockLocation_build());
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
        public int getFacingValue() {
            return this.facing_;
        }

        public Builder setFacingValue(int n) {
            this.facing_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public Direction getFacing() {
            Direction direction = Direction.forNumber(this.facing_);
            return direction == null ? Direction.UNRECOGNIZED : direction;
        }

        public Builder setFacing(Direction direction) {
            if (direction == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 4;
            this.facing_ = direction.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearFacing() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.facing_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public float getRotation() {
            return this.rotation_;
        }

        public Builder setRotation(float f) {
            this.rotation_ = f;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearRotation() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.rotation_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasDuration() {
            return (this.bitField0_ & 0x10) != 0;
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
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder setDuration(Duration.Builder builder) {
            if (this.durationBuilder_ == null) {
                this.duration_ = builder.build();
            } else {
                this.durationBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder mergeDuration(Duration duration) {
            if (this.durationBuilder_ == null) {
                if ((this.bitField0_ & 0x10) != 0 && this.duration_ != null && this.duration_ != Duration.getDefaultInstance()) {
                    this.getDurationBuilder().mergeFrom(duration);
                } else {
                    this.duration_ = duration;
                }
            } else {
                this.durationBuilder_.mergeFrom(duration);
            }
            if (this.duration_ != null) {
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            return this;
        }

        public Builder clearDuration() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.duration_ = null;
            if (this.durationBuilder_ != null) {
                this.durationBuilder_.dispose();
                this.durationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Duration.Builder getDurationBuilder() {
            this.bitField0_ |= 0x10;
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
        public final Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_DisplaySprayMessage$Builder_clone();
        }
    }
}

