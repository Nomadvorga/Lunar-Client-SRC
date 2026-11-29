/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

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
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.common.v1.LocationProto;
import com.lunarclient.apollo.common.v1.PlayerLocationOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PlayerLocation
extends GeneratedMessageV3
implements PlayerLocationOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int LOCATION_FIELD_NUMBER = 1;
    private Location location_;
    public static final int YAW_FIELD_NUMBER = 2;
    private float yaw_ = 0.0f;
    public static final int PITCH_FIELD_NUMBER = 3;
    private float pitch_ = 0.0f;
    private byte memoizedIsInitialized = -1;
    private static final PlayerLocation DEFAULT_INSTANCE = new PlayerLocation();
    private static final Parser<PlayerLocation> PARSER = new AbstractParser<PlayerLocation>(){

        @Override
        public PlayerLocation com_lunarclient_apollo_common_v1_PlayerLocation_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PlayerLocation.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_PlayerLocation_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_PlayerLocation_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_PlayerLocation_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_PlayerLocation_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PlayerLocation(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PlayerLocation() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PlayerLocation();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return LocationProto.internal_static_lunarclient_apollo_common_v1_PlayerLocation_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return LocationProto.internal_static_lunarclient_apollo_common_v1_PlayerLocation_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerLocation.class, Builder.class);
    }

    @Override
    public boolean hasLocation() {
        return (this.bitField0_ & 1) != 0;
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
    public float getYaw() {
        return this.yaw_;
    }

    @Override
    public float getPitch() {
        return this.pitch_;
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
            codedOutputStream.writeMessage(1, this.getLocation());
        }
        if (Float.floatToRawIntBits(this.yaw_) != 0) {
            codedOutputStream.writeFloat(2, this.yaw_);
        }
        if (Float.floatToRawIntBits(this.pitch_) != 0) {
            codedOutputStream.writeFloat(3, this.pitch_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getLocation());
        }
        if (Float.floatToRawIntBits(this.yaw_) != 0) {
            n += CodedOutputStream.computeFloatSize(2, this.yaw_);
        }
        if (Float.floatToRawIntBits(this.pitch_) != 0) {
            n += CodedOutputStream.computeFloatSize(3, this.pitch_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PlayerLocation)) {
            return super.equals(object);
        }
        PlayerLocation playerLocation = (PlayerLocation)object;
        if (this.hasLocation() != playerLocation.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(playerLocation.getLocation())) {
            return false;
        }
        if (Float.floatToIntBits(this.getYaw()) != Float.floatToIntBits(playerLocation.getYaw())) {
            return false;
        }
        if (Float.floatToIntBits(this.getPitch()) != Float.floatToIntBits(playerLocation.getPitch())) {
            return false;
        }
        return this.getUnknownFields().equals(playerLocation.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PlayerLocation.getDescriptor().hashCode();
        if (this.hasLocation()) {
            n = 37 * n + 1;
            n = 53 * n + this.getLocation().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + Float.floatToIntBits(this.getYaw());
        n = 37 * n + 3;
        n = 53 * n + Float.floatToIntBits(this.getPitch());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PlayerLocation parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PlayerLocation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PlayerLocation parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PlayerLocation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PlayerLocation parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PlayerLocation parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PlayerLocation parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerLocation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerLocation parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerLocation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PlayerLocation parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PlayerLocation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_newBuilderForType() {
        return PlayerLocation.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_toBuilder();
    }

    public static Builder newBuilder(PlayerLocation playerLocation) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_toBuilder().mergeFrom(playerLocation);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PlayerLocation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PlayerLocation> parser() {
        return PARSER;
    }

    public Parser<PlayerLocation> getParserForType() {
        return PARSER;
    }

    @Override
    public PlayerLocation com_lunarclient_apollo_common_v1_PlayerLocation_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_PlayerLocation_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_PlayerLocation_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PlayerLocationOrBuilder {
        private int bitField0_;
        private Location location_;
        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> locationBuilder_;
        private float yaw_;
        private float pitch_;

        public static final Descriptors.Descriptor getDescriptor() {
            return LocationProto.internal_static_lunarclient_apollo_common_v1_PlayerLocation_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LocationProto.internal_static_lunarclient_apollo_common_v1_PlayerLocation_fieldAccessorTable.ensureFieldAccessorsInitialized(PlayerLocation.class, Builder.class);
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
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.yaw_ = 0.0f;
            this.pitch_ = 0.0f;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return LocationProto.internal_static_lunarclient_apollo_common_v1_PlayerLocation_descriptor;
        }

        @Override
        public PlayerLocation com_lunarclient_apollo_common_v1_PlayerLocation_getDefaultInstanceForType() {
            return PlayerLocation.getDefaultInstance();
        }

        @Override
        public PlayerLocation com_lunarclient_apollo_common_v1_PlayerLocation_build() {
            PlayerLocation playerLocation = this.com_lunarclient_apollo_common_v1_PlayerLocation_buildPartial();
            if (!playerLocation.isInitialized()) {
                throw Builder.newUninitializedMessageException(playerLocation);
            }
            return playerLocation;
        }

        @Override
        public PlayerLocation com_lunarclient_apollo_common_v1_PlayerLocation_buildPartial() {
            PlayerLocation playerLocation = new PlayerLocation(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(playerLocation);
            }
            this.onBuilt();
            return playerLocation;
        }

        private void buildPartial0(PlayerLocation playerLocation) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                playerLocation.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                playerLocation.yaw_ = this.yaw_;
            }
            if ((n & 4) != 0) {
                playerLocation.pitch_ = this.pitch_;
            }
            PlayerLocation playerLocation2 = playerLocation;
            playerLocation2.bitField0_ = playerLocation2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(Message message) {
            if (message instanceof PlayerLocation) {
                return this.mergeFrom((PlayerLocation)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PlayerLocation playerLocation) {
            if (playerLocation == PlayerLocation.getDefaultInstance()) {
                return this;
            }
            if (playerLocation.hasLocation()) {
                this.mergeLocation(playerLocation.getLocation());
            }
            if (playerLocation.getYaw() != 0.0f) {
                this.setYaw(playerLocation.getYaw());
            }
            if (playerLocation.getPitch() != 0.0f) {
                this.setPitch(playerLocation.getPitch());
            }
            this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeUnknownFields(playerLocation.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 21: {
                            this.yaw_ = codedInputStream.readFloat();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 29: {
                            this.pitch_ = codedInputStream.readFloat();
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
        public boolean hasLocation() {
            return (this.bitField0_ & 1) != 0;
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
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setLocation(Location.Builder builder) {
            if (this.locationBuilder_ == null) {
                this.location_ = builder.com_lunarclient_apollo_common_v1_Location_build();
            } else {
                this.locationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Location_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeLocation(Location location) {
            if (this.locationBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.location_ != null && this.location_ != Location.getDefaultInstance()) {
                    this.getLocationBuilder().mergeFrom(location);
                } else {
                    this.location_ = location;
                }
            } else {
                this.locationBuilder_.mergeFrom(location);
            }
            if (this.location_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLocation() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Location.Builder getLocationBuilder() {
            this.bitField0_ |= 1;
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
        public float getYaw() {
            return this.yaw_;
        }

        public Builder setYaw(float f) {
            this.yaw_ = f;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearYaw() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.yaw_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public float getPitch() {
            return this.pitch_;
        }

        public Builder setPitch(float f) {
            this.pitch_ = f;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearPitch() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.pitch_ = 0.0f;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_PlayerLocation$Builder_clone();
        }
    }
}

