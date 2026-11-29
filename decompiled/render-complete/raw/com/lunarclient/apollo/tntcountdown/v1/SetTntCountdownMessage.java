/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.tntcountdown.v1;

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
import com.lunarclient.apollo.common.v1.EntityId;
import com.lunarclient.apollo.common.v1.EntityIdOrBuilder;
import com.lunarclient.apollo.tntcountdown.v1.SchemaProto;
import com.lunarclient.apollo.tntcountdown.v1.SetTntCountdownMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class SetTntCountdownMessage
extends GeneratedMessageV3
implements SetTntCountdownMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ENTITY_ID_FIELD_NUMBER = 1;
    private EntityId entityId_;
    public static final int DURATION_TICKS_FIELD_NUMBER = 2;
    private int durationTicks_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final SetTntCountdownMessage DEFAULT_INSTANCE = new SetTntCountdownMessage();
    private static final Parser<SetTntCountdownMessage> PARSER = new AbstractParser<SetTntCountdownMessage>(){

        @Override
        public SetTntCountdownMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = SetTntCountdownMessage.newBuilder();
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

    private SetTntCountdownMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private SetTntCountdownMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new SetTntCountdownMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(SetTntCountdownMessage.class, Builder.class);
    }

    @Override
    public boolean hasEntityId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public EntityId getEntityId() {
        return this.entityId_ == null ? EntityId.getDefaultInstance() : this.entityId_;
    }

    @Override
    public EntityIdOrBuilder getEntityIdOrBuilder() {
        return this.entityId_ == null ? EntityId.getDefaultInstance() : this.entityId_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getEntityId());
        }
        if (this.durationTicks_ != 0) {
            codedOutputStream.writeInt32(2, this.durationTicks_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getEntityId());
        }
        if (this.durationTicks_ != 0) {
            n += CodedOutputStream.computeInt32Size(2, this.durationTicks_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SetTntCountdownMessage)) {
            return super.equals(object);
        }
        SetTntCountdownMessage setTntCountdownMessage = (SetTntCountdownMessage)object;
        if (this.hasEntityId() != setTntCountdownMessage.hasEntityId()) {
            return false;
        }
        if (this.hasEntityId() && !this.getEntityId().equals(setTntCountdownMessage.getEntityId())) {
            return false;
        }
        if (this.getDurationTicks() != setTntCountdownMessage.getDurationTicks()) {
            return false;
        }
        return this.getUnknownFields().equals(setTntCountdownMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + SetTntCountdownMessage.getDescriptor().hashCode();
        if (this.hasEntityId()) {
            n = 37 * n + 1;
            n = 53 * n + this.getEntityId().hashCode();
        }
        n = 37 * n + 2;
        n = 53 * n + this.getDurationTicks();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static SetTntCountdownMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static SetTntCountdownMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static SetTntCountdownMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static SetTntCountdownMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static SetTntCountdownMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static SetTntCountdownMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static SetTntCountdownMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static SetTntCountdownMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SetTntCountdownMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetTntCountdownMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SetTntCountdownMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static SetTntCountdownMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return SetTntCountdownMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(SetTntCountdownMessage setTntCountdownMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setTntCountdownMessage);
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

    public static SetTntCountdownMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<SetTntCountdownMessage> parser() {
        return PARSER;
    }

    public Parser<SetTntCountdownMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public SetTntCountdownMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements SetTntCountdownMessageOrBuilder {
        private int bitField0_;
        private EntityId entityId_;
        private SingleFieldBuilderV3<EntityId, EntityId.Builder, EntityIdOrBuilder> entityIdBuilder_;
        private int durationTicks_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(SetTntCountdownMessage.class, Builder.class);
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
                this.getEntityIdFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.entityId_ = null;
            if (this.entityIdBuilder_ != null) {
                this.entityIdBuilder_.dispose();
                this.entityIdBuilder_ = null;
            }
            this.durationTicks_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_tntcountdown_v1_SetTntCountdownMessage_descriptor;
        }

        @Override
        public SetTntCountdownMessage getDefaultInstanceForType() {
            return SetTntCountdownMessage.getDefaultInstance();
        }

        @Override
        public SetTntCountdownMessage build() {
            SetTntCountdownMessage setTntCountdownMessage = this.buildPartial();
            if (!setTntCountdownMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(setTntCountdownMessage);
            }
            return setTntCountdownMessage;
        }

        @Override
        public SetTntCountdownMessage buildPartial() {
            SetTntCountdownMessage setTntCountdownMessage = new SetTntCountdownMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(setTntCountdownMessage);
            }
            this.onBuilt();
            return setTntCountdownMessage;
        }

        private void buildPartial0(SetTntCountdownMessage setTntCountdownMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                setTntCountdownMessage.entityId_ = this.entityIdBuilder_ == null ? this.entityId_ : this.entityIdBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                setTntCountdownMessage.durationTicks_ = this.durationTicks_;
            }
            SetTntCountdownMessage setTntCountdownMessage2 = setTntCountdownMessage;
            setTntCountdownMessage2.bitField0_ = setTntCountdownMessage2.bitField0_ | n2;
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
            if (message instanceof SetTntCountdownMessage) {
                return this.mergeFrom((SetTntCountdownMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(SetTntCountdownMessage setTntCountdownMessage) {
            if (setTntCountdownMessage == SetTntCountdownMessage.getDefaultInstance()) {
                return this;
            }
            if (setTntCountdownMessage.hasEntityId()) {
                this.mergeEntityId(setTntCountdownMessage.getEntityId());
            }
            if (setTntCountdownMessage.getDurationTicks() != 0) {
                this.setDurationTicks(setTntCountdownMessage.getDurationTicks());
            }
            this.mergeUnknownFields(setTntCountdownMessage.getUnknownFields());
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
                            codedInputStream.readMessage(this.getEntityIdFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 16: {
                            this.durationTicks_ = codedInputStream.readInt32();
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
        public boolean hasEntityId() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public EntityId getEntityId() {
            if (this.entityIdBuilder_ == null) {
                return this.entityId_ == null ? EntityId.getDefaultInstance() : this.entityId_;
            }
            return this.entityIdBuilder_.getMessage();
        }

        public Builder setEntityId(EntityId entityId) {
            if (this.entityIdBuilder_ == null) {
                if (entityId == null) {
                    throw new NullPointerException();
                }
                this.entityId_ = entityId;
            } else {
                this.entityIdBuilder_.setMessage(entityId);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setEntityId(EntityId.Builder builder) {
            if (this.entityIdBuilder_ == null) {
                this.entityId_ = builder.build();
            } else {
                this.entityIdBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeEntityId(EntityId entityId) {
            if (this.entityIdBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.entityId_ != null && this.entityId_ != EntityId.getDefaultInstance()) {
                    this.getEntityIdBuilder().mergeFrom(entityId);
                } else {
                    this.entityId_ = entityId;
                }
            } else {
                this.entityIdBuilder_.mergeFrom(entityId);
            }
            if (this.entityId_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearEntityId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.entityId_ = null;
            if (this.entityIdBuilder_ != null) {
                this.entityIdBuilder_.dispose();
                this.entityIdBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public EntityId.Builder getEntityIdBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getEntityIdFieldBuilder().getBuilder();
        }

        @Override
        public EntityIdOrBuilder getEntityIdOrBuilder() {
            if (this.entityIdBuilder_ != null) {
                return this.entityIdBuilder_.getMessageOrBuilder();
            }
            return this.entityId_ == null ? EntityId.getDefaultInstance() : this.entityId_;
        }

        private SingleFieldBuilderV3<EntityId, EntityId.Builder, EntityIdOrBuilder> getEntityIdFieldBuilder() {
            if (this.entityIdBuilder_ == null) {
                this.entityIdBuilder_ = new SingleFieldBuilderV3(this.getEntityId(), this.getParentForChildren(), this.isClean());
                this.entityId_ = null;
            }
            return this.entityIdBuilder_;
        }

        @Override
        public int getDurationTicks() {
            return this.durationTicks_;
        }

        public Builder setDurationTicks(int n) {
            this.durationTicks_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearDurationTicks() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.durationTicks_ = 0;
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

