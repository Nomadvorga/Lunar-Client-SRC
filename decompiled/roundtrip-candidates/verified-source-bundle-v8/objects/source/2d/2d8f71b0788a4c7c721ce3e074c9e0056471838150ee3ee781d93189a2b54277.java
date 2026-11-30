/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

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
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.BlockLocationOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.RemoveSprayMessageOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RemoveSprayMessage
extends GeneratedMessageV3
implements RemoveSprayMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int SPRAY_ID_FIELD_NUMBER = 1;
    private int sprayId_ = 0;
    public static final int LOCATION_FIELD_NUMBER = 2;
    private BlockLocation location_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final RemoveSprayMessage DEFAULT_INSTANCE = new RemoveSprayMessage();
    private static final Parser<RemoveSprayMessage> PARSER = new AbstractParser<RemoveSprayMessage>(){

        @Override
        public RemoveSprayMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RemoveSprayMessage.newBuilder();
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

    private RemoveSprayMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RemoveSprayMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RemoveSprayMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_RemoveSprayMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_RemoveSprayMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoveSprayMessage.class, Builder.class);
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
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RemoveSprayMessage)) {
            return super.equals(object);
        }
        RemoveSprayMessage removeSprayMessage = (RemoveSprayMessage)object;
        if (this.getSprayId() != removeSprayMessage.getSprayId()) {
            return false;
        }
        if (this.hasLocation() != removeSprayMessage.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(removeSprayMessage.getLocation())) {
            return false;
        }
        return this.getUnknownFields().equals(removeSprayMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RemoveSprayMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getSprayId();
        if (this.hasLocation()) {
            n = 37 * n + 2;
            n = 53 * n + this.getLocation().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RemoveSprayMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RemoveSprayMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RemoveSprayMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RemoveSprayMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RemoveSprayMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RemoveSprayMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RemoveSprayMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RemoveSprayMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemoveSprayMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RemoveSprayMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemoveSprayMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RemoveSprayMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return RemoveSprayMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(RemoveSprayMessage removeSprayMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(removeSprayMessage);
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

    public static RemoveSprayMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RemoveSprayMessage> parser() {
        return PARSER;
    }

    public Parser<RemoveSprayMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public RemoveSprayMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RemoveSprayMessageOrBuilder {
        private int bitField0_;
        private int sprayId_;
        private BlockLocation location_;
        private SingleFieldBuilderV3<BlockLocation, BlockLocation.Builder, BlockLocationOrBuilder> locationBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_RemoveSprayMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_RemoveSprayMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoveSprayMessage.class, Builder.class);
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
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.sprayId_ = 0;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_RemoveSprayMessage_descriptor;
        }

        @Override
        public RemoveSprayMessage getDefaultInstanceForType() {
            return RemoveSprayMessage.getDefaultInstance();
        }

        @Override
        public RemoveSprayMessage build() {
            RemoveSprayMessage removeSprayMessage = this.buildPartial();
            if (!removeSprayMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(removeSprayMessage);
            }
            return removeSprayMessage;
        }

        @Override
        public RemoveSprayMessage buildPartial() {
            RemoveSprayMessage removeSprayMessage = new RemoveSprayMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(removeSprayMessage);
            }
            this.onBuilt();
            return removeSprayMessage;
        }

        private void buildPartial0(RemoveSprayMessage removeSprayMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                removeSprayMessage.sprayId_ = this.sprayId_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                removeSprayMessage.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 1;
            }
            RemoveSprayMessage removeSprayMessage2 = removeSprayMessage;
            removeSprayMessage2.bitField0_ = removeSprayMessage2.bitField0_ | n2;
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
            if (message instanceof RemoveSprayMessage) {
                return this.mergeFrom((RemoveSprayMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RemoveSprayMessage removeSprayMessage) {
            if (removeSprayMessage == RemoveSprayMessage.getDefaultInstance()) {
                return this;
            }
            if (removeSprayMessage.getSprayId() != 0) {
                this.setSprayId(removeSprayMessage.getSprayId());
            }
            if (removeSprayMessage.hasLocation()) {
                this.mergeLocation(removeSprayMessage.getLocation());
            }
            this.mergeUnknownFields(removeSprayMessage.getUnknownFields());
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
                        case 8: {
                            this.sprayId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

