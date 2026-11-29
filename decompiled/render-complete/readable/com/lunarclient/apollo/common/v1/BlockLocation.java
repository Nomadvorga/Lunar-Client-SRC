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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.common.v1.LocationProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BlockLocation
extends GeneratedMessageV3
implements BlockLocationOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int WORLD_FIELD_NUMBER = 1;
    volatile private Object world_ = "";
    public static final int X_FIELD_NUMBER = 2;
    private int x_ = 0;
    public static final int Y_FIELD_NUMBER = 3;
    private int y_ = 0;
    public static final int Z_FIELD_NUMBER = 4;
    private int z_ = 0;
    private byte memoizedIsInitialized = -1;
    private static final BlockLocation DEFAULT_INSTANCE = new BlockLocation();
    private static final Parser<BlockLocation> PARSER = new AbstractParser<BlockLocation>(){

        @Override
        public BlockLocation com_lunarclient_apollo_common_v1_BlockLocation_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = BlockLocation.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_BlockLocation_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_BlockLocation_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_BlockLocation_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_BlockLocation_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private BlockLocation(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private BlockLocation() {
        super();
        this.world_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new BlockLocation();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return LocationProto.internal_static_lunarclient_apollo_common_v1_BlockLocation_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return LocationProto.internal_static_lunarclient_apollo_common_v1_BlockLocation_fieldAccessorTable.ensureFieldAccessorsInitialized(BlockLocation.class, Builder.class);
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
    public int getX() {
        return this.x_;
    }

    @Override
    public int getY() {
        return this.y_;
    }

    @Override
    public int getZ() {
        return this.z_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.world_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.world_);
        }
        if (this.x_ != 0) {
            codedOutputStream.writeSInt32(2, this.x_);
        }
        if (this.y_ != 0) {
            codedOutputStream.writeSInt32(3, this.y_);
        }
        if (this.z_ != 0) {
            codedOutputStream.writeSInt32(4, this.z_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.world_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.world_);
        }
        if (this.x_ != 0) {
            n += CodedOutputStream.computeSInt32Size(2, this.x_);
        }
        if (this.y_ != 0) {
            n += CodedOutputStream.computeSInt32Size(3, this.y_);
        }
        if (this.z_ != 0) {
            n += CodedOutputStream.computeSInt32Size(4, this.z_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof BlockLocation)) {
            return super.equals(object);
        }
        BlockLocation blockLocation = (BlockLocation)object;
        if (!this.getWorld().equals(blockLocation.getWorld())) {
            return false;
        }
        if (this.getX() != blockLocation.getX()) {
            return false;
        }
        if (this.getY() != blockLocation.getY()) {
            return false;
        }
        if (this.getZ() != blockLocation.getZ()) {
            return false;
        }
        return this.getUnknownFields().equals(blockLocation.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + BlockLocation.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getWorld().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getX();
        n = 37 * n + 3;
        n = 53 * n + this.getY();
        n = 37 * n + 4;
        n = 53 * n + this.getZ();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static BlockLocation parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static BlockLocation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static BlockLocation parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static BlockLocation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static BlockLocation parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static BlockLocation parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static BlockLocation parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static BlockLocation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BlockLocation parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static BlockLocation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BlockLocation parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static BlockLocation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_newBuilderForType() {
        return BlockLocation.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_BlockLocation$Builder_toBuilder();
    }

    public static Builder newBuilder(BlockLocation blockLocation) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_BlockLocation$Builder_toBuilder().mergeFrom(blockLocation);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static BlockLocation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<BlockLocation> parser() {
        return PARSER;
    }

    public Parser<BlockLocation> getParserForType() {
        return PARSER;
    }

    @Override
    public BlockLocation com_lunarclient_apollo_common_v1_BlockLocation_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_BlockLocation_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_BlockLocation_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements BlockLocationOrBuilder {
        private int bitField0_;
        private Object world_ = "";
        private int x_;
        private int y_;
        private int z_;

        public static final Descriptors.Descriptor getDescriptor() {
            return LocationProto.internal_static_lunarclient_apollo_common_v1_BlockLocation_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LocationProto.internal_static_lunarclient_apollo_common_v1_BlockLocation_fieldAccessorTable.ensureFieldAccessorsInitialized(BlockLocation.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.world_ = "";
            this.x_ = 0;
            this.y_ = 0;
            this.z_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return LocationProto.internal_static_lunarclient_apollo_common_v1_BlockLocation_descriptor;
        }

        @Override
        public BlockLocation com_lunarclient_apollo_common_v1_BlockLocation_getDefaultInstanceForType() {
            return BlockLocation.getDefaultInstance();
        }

        @Override
        public BlockLocation com_lunarclient_apollo_common_v1_BlockLocation_build() {
            BlockLocation blockLocation = this.com_lunarclient_apollo_common_v1_BlockLocation_buildPartial();
            if (!blockLocation.isInitialized()) {
                throw Builder.newUninitializedMessageException(blockLocation);
            }
            return blockLocation;
        }

        @Override
        public BlockLocation com_lunarclient_apollo_common_v1_BlockLocation_buildPartial() {
            BlockLocation blockLocation = new BlockLocation(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(blockLocation);
            }
            this.onBuilt();
            return blockLocation;
        }

        private void buildPartial0(BlockLocation blockLocation) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                blockLocation.world_ = this.world_;
            }
            if ((n & 2) != 0) {
                blockLocation.x_ = this.x_;
            }
            if ((n & 4) != 0) {
                blockLocation.y_ = this.y_;
            }
            if ((n & 8) != 0) {
                blockLocation.z_ = this.z_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(Message message) {
            if (message instanceof BlockLocation) {
                return this.mergeFrom((BlockLocation)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(BlockLocation blockLocation) {
            if (blockLocation == BlockLocation.getDefaultInstance()) {
                return this;
            }
            if (!blockLocation.getWorld().isEmpty()) {
                this.world_ = blockLocation.world_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (blockLocation.getX() != 0) {
                this.setX(blockLocation.getX());
            }
            if (blockLocation.getY() != 0) {
                this.setY(blockLocation.getY());
            }
            if (blockLocation.getZ() != 0) {
                this.setZ(blockLocation.getZ());
            }
            this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeUnknownFields(blockLocation.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 10: {
                            this.world_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 16: {
                            this.x_ = codedInputStream.readSInt32();
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 24: {
                            this.y_ = codedInputStream.readSInt32();
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 32: {
                            this.z_ = codedInputStream.readSInt32();
                            this.bitField0_ |= 8;
                            continue block12;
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
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearWorld() {
            this.world_ = BlockLocation.getDefaultInstance().getWorld();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setWorldBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            BlockLocation.checkByteStringIsUtf8(byteString);
            this.world_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public int getX() {
            return this.x_;
        }

        public Builder setX(int n) {
            this.x_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearX() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.x_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getY() {
            return this.y_;
        }

        public Builder setY(int n) {
            this.y_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearY() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.y_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getZ() {
            return this.z_;
        }

        public Builder setZ(int n) {
            this.z_ = n;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearZ() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.z_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_BlockLocation$Builder_clone();
        }
    }
}

