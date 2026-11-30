/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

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
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.RemovePlayerPingMessageOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RemovePlayerPingMessage
extends GeneratedMessageV3
implements RemovePlayerPingMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    private Uuid id_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final RemovePlayerPingMessage DEFAULT_INSTANCE = new RemovePlayerPingMessage();
    private static final Parser<RemovePlayerPingMessage> PARSER = new AbstractParser<RemovePlayerPingMessage>(){

        @Override
        public RemovePlayerPingMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RemovePlayerPingMessage.newBuilder();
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

    private RemovePlayerPingMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RemovePlayerPingMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RemovePlayerPingMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RemovePlayerPingMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RemovePlayerPingMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemovePlayerPingMessage.class, Builder.class);
    }

    @Override
    public boolean hasId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getId() {
        return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
    }

    @Override
    public UuidOrBuilder getIdOrBuilder() {
        return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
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
            codedOutputStream.writeMessage(1, this.getId());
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
            n += CodedOutputStream.computeMessageSize(1, this.getId());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RemovePlayerPingMessage)) {
            return super.equals(object);
        }
        RemovePlayerPingMessage removePlayerPingMessage = (RemovePlayerPingMessage)object;
        if (this.hasId() != removePlayerPingMessage.hasId()) {
            return false;
        }
        if (this.hasId() && !this.getId().equals(removePlayerPingMessage.getId())) {
            return false;
        }
        return this.getUnknownFields().equals(removePlayerPingMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RemovePlayerPingMessage.getDescriptor().hashCode();
        if (this.hasId()) {
            n = 37 * n + 1;
            n = 53 * n + this.getId().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RemovePlayerPingMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RemovePlayerPingMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RemovePlayerPingMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RemovePlayerPingMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RemovePlayerPingMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RemovePlayerPingMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RemovePlayerPingMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RemovePlayerPingMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemovePlayerPingMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RemovePlayerPingMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemovePlayerPingMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RemovePlayerPingMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return RemovePlayerPingMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(RemovePlayerPingMessage removePlayerPingMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(removePlayerPingMessage);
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

    public static RemovePlayerPingMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RemovePlayerPingMessage> parser() {
        return PARSER;
    }

    public Parser<RemovePlayerPingMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public RemovePlayerPingMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RemovePlayerPingMessageOrBuilder {
        private int bitField0_;
        private Uuid id_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> idBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RemovePlayerPingMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RemovePlayerPingMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemovePlayerPingMessage.class, Builder.class);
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
                this.getIdFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = null;
            if (this.idBuilder_ != null) {
                this.idBuilder_.dispose();
                this.idBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_RemovePlayerPingMessage_descriptor;
        }

        @Override
        public RemovePlayerPingMessage getDefaultInstanceForType() {
            return RemovePlayerPingMessage.getDefaultInstance();
        }

        @Override
        public RemovePlayerPingMessage build() {
            RemovePlayerPingMessage removePlayerPingMessage = this.buildPartial();
            if (!removePlayerPingMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(removePlayerPingMessage);
            }
            return removePlayerPingMessage;
        }

        @Override
        public RemovePlayerPingMessage buildPartial() {
            RemovePlayerPingMessage removePlayerPingMessage = new RemovePlayerPingMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(removePlayerPingMessage);
            }
            this.onBuilt();
            return removePlayerPingMessage;
        }

        private void buildPartial0(RemovePlayerPingMessage removePlayerPingMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                removePlayerPingMessage.id_ = this.idBuilder_ == null ? this.id_ : this.idBuilder_.build();
                n2 |= 1;
            }
            RemovePlayerPingMessage removePlayerPingMessage2 = removePlayerPingMessage;
            removePlayerPingMessage2.bitField0_ = removePlayerPingMessage2.bitField0_ | n2;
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
            if (message instanceof RemovePlayerPingMessage) {
                return this.mergeFrom((RemovePlayerPingMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RemovePlayerPingMessage removePlayerPingMessage) {
            if (removePlayerPingMessage == RemovePlayerPingMessage.getDefaultInstance()) {
                return this;
            }
            if (removePlayerPingMessage.hasId()) {
                this.mergeId(removePlayerPingMessage.getId());
            }
            this.mergeUnknownFields(removePlayerPingMessage.getUnknownFields());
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
                block9: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block9;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getIdFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block9;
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
        public boolean hasId() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getId() {
            if (this.idBuilder_ == null) {
                return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
            }
            return this.idBuilder_.getMessage();
        }

        public Builder setId(Uuid uuid) {
            if (this.idBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.id_ = uuid;
            } else {
                this.idBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setId(Uuid.Builder builder) {
            if (this.idBuilder_ == null) {
                this.id_ = builder.build();
            } else {
                this.idBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeId(Uuid uuid) {
            if (this.idBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.id_ != null && this.id_ != Uuid.getDefaultInstance()) {
                    this.getIdBuilder().mergeFrom(uuid);
                } else {
                    this.id_ = uuid;
                }
            } else {
                this.idBuilder_.mergeFrom(uuid);
            }
            if (this.id_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.id_ = null;
            if (this.idBuilder_ != null) {
                this.idBuilder_.dispose();
                this.idBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getIdBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getIdFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getIdOrBuilder() {
            if (this.idBuilder_ != null) {
                return this.idBuilder_.getMessageOrBuilder();
            }
            return this.id_ == null ? Uuid.getDefaultInstance() : this.id_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getIdFieldBuilder() {
            if (this.idBuilder_ == null) {
                this.idBuilder_ = new SingleFieldBuilderV3(this.getId(), this.getParentForChildren(), this.isClean());
                this.id_ = null;
            }
            return this.idBuilder_;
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

