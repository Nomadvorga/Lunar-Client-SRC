/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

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
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.BlockHitOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.Direction;
import com.lunarclient.apollo.packetenrichment.v1.RaytraceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BlockHit
extends GeneratedMessageV3
implements BlockHitOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int HIT_LOCATION_FIELD_NUMBER = 1;
    private Location hitLocation_;
    public static final int BLOCK_LOCATION_FIELD_NUMBER = 2;
    private BlockLocation blockLocation_;
    public static final int DIRECTION_FIELD_NUMBER = 3;
    private int direction_ = 0;
    private byte memoizedIsInitialized = -1;
    private static final BlockHit DEFAULT_INSTANCE = new BlockHit();
    private static final Parser<BlockHit> PARSER = new AbstractParser<BlockHit>(){

        @Override
        public BlockHit com_lunarclient_apollo_packetenrichment_v1_BlockHit_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = BlockHit.newBuilder();
            try {
                builder.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial());
            }
            return builder.com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private BlockHit(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private BlockHit() {
        super();
        this.direction_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new BlockHit();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_BlockHit_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_BlockHit_fieldAccessorTable.ensureFieldAccessorsInitialized(BlockHit.class, Builder.class);
    }

    @Override
    public boolean hasHitLocation() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Location getHitLocation() {
        return this.hitLocation_ == null ? Location.getDefaultInstance() : this.hitLocation_;
    }

    @Override
    public LocationOrBuilder getHitLocationOrBuilder() {
        return this.hitLocation_ == null ? Location.getDefaultInstance() : this.hitLocation_;
    }

    @Override
    public boolean hasBlockLocation() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public BlockLocation getBlockLocation() {
        return this.blockLocation_ == null ? BlockLocation.getDefaultInstance() : this.blockLocation_;
    }

    @Override
    public BlockLocationOrBuilder getBlockLocationOrBuilder() {
        return this.blockLocation_ == null ? BlockLocation.getDefaultInstance() : this.blockLocation_;
    }

    @Override
    public int getDirectionValue() {
        return this.direction_;
    }

    @Override
    public Direction getDirection() {
        Direction direction = Direction.forNumber(this.direction_);
        return direction == null ? Direction.UNRECOGNIZED : direction;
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
            codedOutputStream.writeMessage(1, this.getHitLocation());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getBlockLocation());
        }
        if (this.direction_ != Direction.DIRECTION_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(3, this.direction_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getHitLocation());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getBlockLocation());
        }
        if (this.direction_ != Direction.DIRECTION_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(3, this.direction_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof BlockHit)) {
            return super.equals(object);
        }
        BlockHit blockHit = (BlockHit)object;
        if (this.hasHitLocation() != blockHit.hasHitLocation()) {
            return false;
        }
        if (this.hasHitLocation() && !this.getHitLocation().equals(blockHit.getHitLocation())) {
            return false;
        }
        if (this.hasBlockLocation() != blockHit.hasBlockLocation()) {
            return false;
        }
        if (this.hasBlockLocation() && !this.getBlockLocation().equals(blockHit.getBlockLocation())) {
            return false;
        }
        if (this.direction_ != blockHit.direction_) {
            return false;
        }
        return this.getUnknownFields().equals(blockHit.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + BlockHit.getDescriptor().hashCode();
        if (this.hasHitLocation()) {
            n = 37 * n + 1;
            n = 53 * n + this.getHitLocation().hashCode();
        }
        if (this.hasBlockLocation()) {
            n = 37 * n + 2;
            n = 53 * n + this.getBlockLocation().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + this.direction_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static BlockHit parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static BlockHit parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static BlockHit parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static BlockHit parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static BlockHit parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static BlockHit parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static BlockHit parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static BlockHit parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BlockHit parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static BlockHit parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BlockHit parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static BlockHit parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_newBuilderForType() {
        return BlockHit.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_toBuilder();
    }

    public static Builder newBuilder(BlockHit blockHit) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_toBuilder().mergeFrom(blockHit);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static BlockHit getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<BlockHit> parser() {
        return PARSER;
    }

    public Parser<BlockHit> getParserForType() {
        return PARSER;
    }

    @Override
    public BlockHit com_lunarclient_apollo_packetenrichment_v1_BlockHit_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements BlockHitOrBuilder {
        private int bitField0_;
        private Location hitLocation_;
        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> hitLocationBuilder_;
        private BlockLocation blockLocation_;
        private SingleFieldBuilderV3<BlockLocation, BlockLocation.Builder, BlockLocationOrBuilder> blockLocationBuilder_;
        private int direction_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_BlockHit_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_BlockHit_fieldAccessorTable.ensureFieldAccessorsInitialized(BlockHit.class, Builder.class);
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
                this.getHitLocationFieldBuilder();
                this.getBlockLocationFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.hitLocation_ = null;
            if (this.hitLocationBuilder_ != null) {
                this.hitLocationBuilder_.dispose();
                this.hitLocationBuilder_ = null;
            }
            this.blockLocation_ = null;
            if (this.blockLocationBuilder_ != null) {
                this.blockLocationBuilder_.dispose();
                this.blockLocationBuilder_ = null;
            }
            this.direction_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_BlockHit_descriptor;
        }

        @Override
        public BlockHit com_lunarclient_apollo_packetenrichment_v1_BlockHit_getDefaultInstanceForType() {
            return BlockHit.getDefaultInstance();
        }

        @Override
        public BlockHit com_lunarclient_apollo_packetenrichment_v1_BlockHit_build() {
            BlockHit blockHit = this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial();
            if (!blockHit.isInitialized()) {
                throw Builder.newUninitializedMessageException(blockHit);
            }
            return blockHit;
        }

        @Override
        public BlockHit com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial() {
            BlockHit blockHit = new BlockHit(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(blockHit);
            }
            this.onBuilt();
            return blockHit;
        }

        private void buildPartial0(BlockHit blockHit) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                blockHit.hitLocation_ = this.hitLocationBuilder_ == null ? this.hitLocation_ : this.hitLocationBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                blockHit.blockLocation_ = this.blockLocationBuilder_ == null ? this.blockLocation_ : this.blockLocationBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                blockHit.direction_ = this.direction_;
            }
            BlockHit blockHit2 = blockHit;
            blockHit2.bitField0_ = blockHit2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(Message message) {
            if (message instanceof BlockHit) {
                return this.mergeFrom((BlockHit)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(BlockHit blockHit) {
            if (blockHit == BlockHit.getDefaultInstance()) {
                return this;
            }
            if (blockHit.hasHitLocation()) {
                this.mergeHitLocation(blockHit.getHitLocation());
            }
            if (blockHit.hasBlockLocation()) {
                this.mergeBlockLocation(blockHit.getBlockLocation());
            }
            if (blockHit.direction_ != 0) {
                this.setDirectionValue(blockHit.getDirectionValue());
            }
            this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeUnknownFields(blockHit.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getHitLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getBlockLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 24: {
                            this.direction_ = codedInputStream.readEnum();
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
        public boolean hasHitLocation() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Location getHitLocation() {
            if (this.hitLocationBuilder_ == null) {
                return this.hitLocation_ == null ? Location.getDefaultInstance() : this.hitLocation_;
            }
            return this.hitLocationBuilder_.getMessage();
        }

        public Builder setHitLocation(Location location) {
            if (this.hitLocationBuilder_ == null) {
                if (location == null) {
                    throw new NullPointerException();
                }
                this.hitLocation_ = location;
            } else {
                this.hitLocationBuilder_.setMessage(location);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setHitLocation(Location.Builder builder) {
            if (this.hitLocationBuilder_ == null) {
                this.hitLocation_ = builder.com_lunarclient_apollo_common_v1_Location_build();
            } else {
                this.hitLocationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Location_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeHitLocation(Location location) {
            if (this.hitLocationBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.hitLocation_ != null && this.hitLocation_ != Location.getDefaultInstance()) {
                    this.getHitLocationBuilder().mergeFrom(location);
                } else {
                    this.hitLocation_ = location;
                }
            } else {
                this.hitLocationBuilder_.mergeFrom(location);
            }
            if (this.hitLocation_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearHitLocation() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.hitLocation_ = null;
            if (this.hitLocationBuilder_ != null) {
                this.hitLocationBuilder_.dispose();
                this.hitLocationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Location.Builder getHitLocationBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getHitLocationFieldBuilder().getBuilder();
        }

        @Override
        public LocationOrBuilder getHitLocationOrBuilder() {
            if (this.hitLocationBuilder_ != null) {
                return this.hitLocationBuilder_.getMessageOrBuilder();
            }
            return this.hitLocation_ == null ? Location.getDefaultInstance() : this.hitLocation_;
        }

        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> getHitLocationFieldBuilder() {
            if (this.hitLocationBuilder_ == null) {
                this.hitLocationBuilder_ = new SingleFieldBuilderV3(this.getHitLocation(), this.getParentForChildren(), this.isClean());
                this.hitLocation_ = null;
            }
            return this.hitLocationBuilder_;
        }

        @Override
        public boolean hasBlockLocation() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public BlockLocation getBlockLocation() {
            if (this.blockLocationBuilder_ == null) {
                return this.blockLocation_ == null ? BlockLocation.getDefaultInstance() : this.blockLocation_;
            }
            return this.blockLocationBuilder_.getMessage();
        }

        public Builder setBlockLocation(BlockLocation blockLocation) {
            if (this.blockLocationBuilder_ == null) {
                if (blockLocation == null) {
                    throw new NullPointerException();
                }
                this.blockLocation_ = blockLocation;
            } else {
                this.blockLocationBuilder_.setMessage(blockLocation);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setBlockLocation(BlockLocation.Builder builder) {
            if (this.blockLocationBuilder_ == null) {
                this.blockLocation_ = builder.com_lunarclient_apollo_common_v1_BlockLocation_build();
            } else {
                this.blockLocationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_BlockLocation_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeBlockLocation(BlockLocation blockLocation) {
            if (this.blockLocationBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.blockLocation_ != null && this.blockLocation_ != BlockLocation.getDefaultInstance()) {
                    this.getBlockLocationBuilder().mergeFrom(blockLocation);
                } else {
                    this.blockLocation_ = blockLocation;
                }
            } else {
                this.blockLocationBuilder_.mergeFrom(blockLocation);
            }
            if (this.blockLocation_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearBlockLocation() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.blockLocation_ = null;
            if (this.blockLocationBuilder_ != null) {
                this.blockLocationBuilder_.dispose();
                this.blockLocationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public BlockLocation.Builder getBlockLocationBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getBlockLocationFieldBuilder().getBuilder();
        }

        @Override
        public BlockLocationOrBuilder getBlockLocationOrBuilder() {
            if (this.blockLocationBuilder_ != null) {
                return this.blockLocationBuilder_.getMessageOrBuilder();
            }
            return this.blockLocation_ == null ? BlockLocation.getDefaultInstance() : this.blockLocation_;
        }

        private SingleFieldBuilderV3<BlockLocation, BlockLocation.Builder, BlockLocationOrBuilder> getBlockLocationFieldBuilder() {
            if (this.blockLocationBuilder_ == null) {
                this.blockLocationBuilder_ = new SingleFieldBuilderV3(this.getBlockLocation(), this.getParentForChildren(), this.isClean());
                this.blockLocation_ = null;
            }
            return this.blockLocationBuilder_;
        }

        @Override
        public int getDirectionValue() {
            return this.direction_;
        }

        public Builder setDirectionValue(int n) {
            this.direction_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public Direction getDirection() {
            Direction direction = Direction.forNumber(this.direction_);
            return direction == null ? Direction.UNRECOGNIZED : direction;
        }

        public Builder setDirection(Direction direction) {
            if (direction == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 4;
            this.direction_ = direction.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearDirection() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.direction_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_BlockHit$Builder_clone();
        }
    }
}

