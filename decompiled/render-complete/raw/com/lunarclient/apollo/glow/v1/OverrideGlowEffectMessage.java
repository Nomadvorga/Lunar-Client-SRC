/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.glow.v1;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.glow.v1.OverrideGlowEffectMessageOrBuilder;
import com.lunarclient.apollo.glow.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OverrideGlowEffectMessage
extends GeneratedMessageV3
implements OverrideGlowEffectMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public static final int COLOR_FIELD_NUMBER = 2;
    private Color color_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final OverrideGlowEffectMessage DEFAULT_INSTANCE = new OverrideGlowEffectMessage();
    private static final Parser<OverrideGlowEffectMessage> PARSER = new AbstractParser<OverrideGlowEffectMessage>(){

        @Override
        public OverrideGlowEffectMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideGlowEffectMessage.newBuilder();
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

    private OverrideGlowEffectMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideGlowEffectMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideGlowEffectMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideGlowEffectMessage.class, Builder.class);
    }

    @Override
    public boolean hasPlayerUuid() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getPlayerUuid() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
    }

    @Override
    public UuidOrBuilder getPlayerUuidOrBuilder() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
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
            codedOutputStream.writeMessage(1, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getColor());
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
            n += CodedOutputStream.computeMessageSize(1, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getColor());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideGlowEffectMessage)) {
            return super.equals(object);
        }
        OverrideGlowEffectMessage overrideGlowEffectMessage = (OverrideGlowEffectMessage)object;
        if (this.hasPlayerUuid() != overrideGlowEffectMessage.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(overrideGlowEffectMessage.getPlayerUuid())) {
            return false;
        }
        if (this.hasColor() != overrideGlowEffectMessage.hasColor()) {
            return false;
        }
        if (this.hasColor() && !this.getColor().equals(overrideGlowEffectMessage.getColor())) {
            return false;
        }
        return this.getUnknownFields().equals(overrideGlowEffectMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideGlowEffectMessage.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.hasColor()) {
            n = 37 * n + 2;
            n = 53 * n + this.getColor().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideGlowEffectMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideGlowEffectMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideGlowEffectMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideGlowEffectMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideGlowEffectMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideGlowEffectMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideGlowEffectMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideGlowEffectMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideGlowEffectMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideGlowEffectMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideGlowEffectMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideGlowEffectMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return OverrideGlowEffectMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(OverrideGlowEffectMessage overrideGlowEffectMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(overrideGlowEffectMessage);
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

    public static OverrideGlowEffectMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideGlowEffectMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideGlowEffectMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideGlowEffectMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideGlowEffectMessageOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private Color color_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> colorBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideGlowEffectMessage.class, Builder.class);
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
                this.getPlayerUuidFieldBuilder();
                this.getColorFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.color_ = null;
            if (this.colorBuilder_ != null) {
                this.colorBuilder_.dispose();
                this.colorBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_glow_v1_OverrideGlowEffectMessage_descriptor;
        }

        @Override
        public OverrideGlowEffectMessage getDefaultInstanceForType() {
            return OverrideGlowEffectMessage.getDefaultInstance();
        }

        @Override
        public OverrideGlowEffectMessage build() {
            OverrideGlowEffectMessage overrideGlowEffectMessage = this.buildPartial();
            if (!overrideGlowEffectMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideGlowEffectMessage);
            }
            return overrideGlowEffectMessage;
        }

        @Override
        public OverrideGlowEffectMessage buildPartial() {
            OverrideGlowEffectMessage overrideGlowEffectMessage = new OverrideGlowEffectMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideGlowEffectMessage);
            }
            this.onBuilt();
            return overrideGlowEffectMessage;
        }

        private void buildPartial0(OverrideGlowEffectMessage overrideGlowEffectMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                overrideGlowEffectMessage.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                overrideGlowEffectMessage.color_ = this.colorBuilder_ == null ? this.color_ : this.colorBuilder_.build();
                n2 |= 2;
            }
            OverrideGlowEffectMessage overrideGlowEffectMessage2 = overrideGlowEffectMessage;
            overrideGlowEffectMessage2.bitField0_ = overrideGlowEffectMessage2.bitField0_ | n2;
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
            if (message instanceof OverrideGlowEffectMessage) {
                return this.mergeFrom((OverrideGlowEffectMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideGlowEffectMessage overrideGlowEffectMessage) {
            if (overrideGlowEffectMessage == OverrideGlowEffectMessage.getDefaultInstance()) {
                return this;
            }
            if (overrideGlowEffectMessage.hasPlayerUuid()) {
                this.mergePlayerUuid(overrideGlowEffectMessage.getPlayerUuid());
            }
            if (overrideGlowEffectMessage.hasColor()) {
                this.mergeColor(overrideGlowEffectMessage.getColor());
            }
            this.mergeUnknownFields(overrideGlowEffectMessage.getUnknownFields());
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
                block10: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block10;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block10;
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
        public boolean hasPlayerUuid() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getPlayerUuid() {
            if (this.playerUuidBuilder_ == null) {
                return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
            }
            return this.playerUuidBuilder_.getMessage();
        }

        public Builder setPlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.playerUuid_ = uuid;
            } else {
                this.playerUuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPlayerUuid(Uuid.Builder builder) {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuid_ = builder.build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.playerUuid_ != null && this.playerUuid_ != Uuid.getDefaultInstance()) {
                    this.getPlayerUuidBuilder().mergeFrom(uuid);
                } else {
                    this.playerUuid_ = uuid;
                }
            } else {
                this.playerUuidBuilder_.mergeFrom(uuid);
            }
            if (this.playerUuid_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlayerUuid() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getPlayerUuidBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getPlayerUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getPlayerUuidOrBuilder() {
            if (this.playerUuidBuilder_ != null) {
                return this.playerUuidBuilder_.getMessageOrBuilder();
            }
            return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getPlayerUuidFieldBuilder() {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuidBuilder_ = new SingleFieldBuilderV3(this.getPlayerUuid(), this.getParentForChildren(), this.isClean());
                this.playerUuid_ = null;
            }
            return this.playerUuidBuilder_;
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
                this.color_ = builder.build();
            } else {
                this.colorBuilder_.setMessage(builder.build());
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

