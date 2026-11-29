/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.beam.v1;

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
import com.lunarclient.apollo.beam.v1.DisplayBeaconBeamMessageOrBuilder;
import com.lunarclient.apollo.beam.v1.SchemaProto;
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DisplayBeaconBeamMessage
extends GeneratedMessageV3
implements DisplayBeaconBeamMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    volatile private Object id_ = "";
    public static final int COLOR_FIELD_NUMBER = 2;
    private Color color_;
    public static final int LOCATION_FIELD_NUMBER = 3;
    private BlockLocation location_;
    private byte memoizedIsInitialized = -1;
    private static final DisplayBeaconBeamMessage DEFAULT_INSTANCE = new DisplayBeaconBeamMessage();
    private static final Parser<DisplayBeaconBeamMessage> PARSER = new AbstractParser<DisplayBeaconBeamMessage>(){

        @Override
        public DisplayBeaconBeamMessage com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayBeaconBeamMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayBeaconBeamMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayBeaconBeamMessage() {
        super();
        this.id_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayBeaconBeamMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayBeaconBeamMessage.class, Builder.class);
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
    public boolean hasLocation() {
        return (this.bitField0_ & 2) != 0;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getColor());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(3, this.getLocation());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getColor());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getLocation());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayBeaconBeamMessage)) {
            return super.equals(object);
        }
        DisplayBeaconBeamMessage displayBeaconBeamMessage = (DisplayBeaconBeamMessage)object;
        if (!this.getId().equals(displayBeaconBeamMessage.getId())) {
            return false;
        }
        if (this.hasColor() != displayBeaconBeamMessage.hasColor()) {
            return false;
        }
        if (this.hasColor() && !this.getColor().equals(displayBeaconBeamMessage.getColor())) {
            return false;
        }
        if (this.hasLocation() != displayBeaconBeamMessage.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(displayBeaconBeamMessage.getLocation())) {
            return false;
        }
        return this.getUnknownFields().equals(displayBeaconBeamMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayBeaconBeamMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId().hashCode();
        if (this.hasColor()) {
            n = 37 * n + 2;
            n = 53 * n + this.getColor().hashCode();
        }
        if (this.hasLocation()) {
            n = 37 * n + 3;
            n = 53 * n + this.getLocation().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayBeaconBeamMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayBeaconBeamMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayBeaconBeamMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayBeaconBeamMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayBeaconBeamMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayBeaconBeamMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayBeaconBeamMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayBeaconBeamMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayBeaconBeamMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayBeaconBeamMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayBeaconBeamMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayBeaconBeamMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_newBuilderForType() {
        return DisplayBeaconBeamMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayBeaconBeamMessage displayBeaconBeamMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_toBuilder().mergeFrom(displayBeaconBeamMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayBeaconBeamMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayBeaconBeamMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayBeaconBeamMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayBeaconBeamMessage com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayBeaconBeamMessageOrBuilder {
        private int bitField0_;
        private Object id_ = "";
        private Color color_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> colorBuilder_;
        private BlockLocation location_;
        private SingleFieldBuilderV3<BlockLocation, BlockLocation.Builder, BlockLocationOrBuilder> locationBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayBeaconBeamMessage.class, Builder.class);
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
                this.getLocationFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = "";
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_descriptor;
        }

        @Override
        public DisplayBeaconBeamMessage com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_getDefaultInstanceForType() {
            return DisplayBeaconBeamMessage.getDefaultInstance();
        }

        @Override
        public DisplayBeaconBeamMessage com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_build() {
            DisplayBeaconBeamMessage displayBeaconBeamMessage = this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_buildPartial();
            if (!displayBeaconBeamMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayBeaconBeamMessage);
            }
            return displayBeaconBeamMessage;
        }

        @Override
        public DisplayBeaconBeamMessage com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_buildPartial() {
            DisplayBeaconBeamMessage displayBeaconBeamMessage = new DisplayBeaconBeamMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayBeaconBeamMessage);
            }
            this.onBuilt();
            return displayBeaconBeamMessage;
        }

        private void buildPartial0(DisplayBeaconBeamMessage displayBeaconBeamMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayBeaconBeamMessage.id_ = this.id_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                displayBeaconBeamMessage.color_ = this.colorBuilder_ == null ? this.color_ : this.colorBuilder_.build();
                n2 |= 1;
            }
            if ((n & 4) != 0) {
                displayBeaconBeamMessage.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 2;
            }
            DisplayBeaconBeamMessage displayBeaconBeamMessage2 = displayBeaconBeamMessage;
            displayBeaconBeamMessage2.bitField0_ = displayBeaconBeamMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayBeaconBeamMessage) {
                return this.mergeFrom((DisplayBeaconBeamMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayBeaconBeamMessage displayBeaconBeamMessage) {
            if (displayBeaconBeamMessage == DisplayBeaconBeamMessage.getDefaultInstance()) {
                return this;
            }
            if (!displayBeaconBeamMessage.getId().isEmpty()) {
                this.id_ = displayBeaconBeamMessage.id_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (displayBeaconBeamMessage.hasColor()) {
                this.mergeColor(displayBeaconBeamMessage.getColor());
            }
            if (displayBeaconBeamMessage.hasLocation()) {
                this.mergeLocation(displayBeaconBeamMessage.getLocation());
            }
            this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeUnknownFields(displayBeaconBeamMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block11: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block11;
                        }
                        case 10: {
                            this.id_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block11;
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
            this.id_ = DisplayBeaconBeamMessage.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayBeaconBeamMessage.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasColor() {
            return (this.bitField0_ & 2) != 0;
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setColor(Color.Builder builder) {
            if (this.colorBuilder_ == null) {
                this.color_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.colorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeColor(Color color) {
            if (this.colorBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.color_ != null && this.color_ != Color.getDefaultInstance()) {
                    this.getColorBuilder().mergeFrom(color);
                } else {
                    this.color_ = color;
                }
            } else {
                this.colorBuilder_.mergeFrom(color);
            }
            if (this.color_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearColor() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getColorBuilder() {
            this.bitField0_ |= 2;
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
        public boolean hasLocation() {
            return (this.bitField0_ & 4) != 0;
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
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setLocation(BlockLocation.Builder builder) {
            if (this.locationBuilder_ == null) {
                this.location_ = builder.com_lunarclient_apollo_common_v1_BlockLocation_build();
            } else {
                this.locationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_BlockLocation_build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeLocation(BlockLocation blockLocation) {
            if (this.locationBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.location_ != null && this.location_ != BlockLocation.getDefaultInstance()) {
                    this.getLocationBuilder().mergeFrom(blockLocation);
                } else {
                    this.location_ = blockLocation;
                }
            } else {
                this.locationBuilder_.mergeFrom(blockLocation);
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

        public BlockLocation.Builder getLocationBuilder() {
            this.bitField0_ |= 4;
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
        public final Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_beam_v1_DisplayBeaconBeamMessage$Builder_clone();
        }
    }
}

