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
import com.lunarclient.apollo.common.v1.EntityIdOrBuilder;
import com.lunarclient.apollo.common.v1.EntityidProto;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class EntityId
extends GeneratedMessageV3
implements EntityIdOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ENTITY_ID_FIELD_NUMBER = 1;
    private int entityId_ = 0;
    public static final int ENTITY_UUID_FIELD_NUMBER = 2;
    private Uuid entityUuid_;
    private byte memoizedIsInitialized = -1;
    private static final EntityId DEFAULT_INSTANCE = new EntityId();
    private static final Parser<EntityId> PARSER = new AbstractParser<EntityId>(){

        @Override
        public EntityId com_lunarclient_apollo_common_v1_EntityId_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EntityId.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_EntityId_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_EntityId_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_EntityId_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_EntityId_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_EntityId_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EntityId(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EntityId() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EntityId();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return EntityidProto.internal_static_lunarclient_apollo_common_v1_EntityId_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return EntityidProto.internal_static_lunarclient_apollo_common_v1_EntityId_fieldAccessorTable.ensureFieldAccessorsInitialized(EntityId.class, Builder.class);
    }

    @Override
    public int getEntityId() {
        return this.entityId_;
    }

    @Override
    public boolean hasEntityUuid() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getEntityUuid() {
        return this.entityUuid_ == null ? Uuid.getDefaultInstance() : this.entityUuid_;
    }

    @Override
    public UuidOrBuilder getEntityUuidOrBuilder() {
        return this.entityUuid_ == null ? Uuid.getDefaultInstance() : this.entityUuid_;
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
        if (this.entityId_ != 0) {
            codedOutputStream.writeInt32(1, this.entityId_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getEntityUuid());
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
        if (this.entityId_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.entityId_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getEntityUuid());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EntityId)) {
            return super.equals(object);
        }
        EntityId entityId = (EntityId)object;
        if (this.getEntityId() != entityId.getEntityId()) {
            return false;
        }
        if (this.hasEntityUuid() != entityId.hasEntityUuid()) {
            return false;
        }
        if (this.hasEntityUuid() && !this.getEntityUuid().equals(entityId.getEntityUuid())) {
            return false;
        }
        return this.getUnknownFields().equals(entityId.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EntityId.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getEntityId();
        if (this.hasEntityUuid()) {
            n = 37 * n + 2;
            n = 53 * n + this.getEntityUuid().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EntityId parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EntityId parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EntityId parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EntityId parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EntityId parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EntityId parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EntityId parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EntityId parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EntityId parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EntityId parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EntityId parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EntityId parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_newBuilderForType() {
        return EntityId.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_EntityId$Builder_toBuilder();
    }

    public static Builder newBuilder(EntityId entityId) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_EntityId$Builder_toBuilder().mergeFrom(entityId);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_EntityId$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EntityId getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EntityId> parser() {
        return PARSER;
    }

    public Parser<EntityId> getParserForType() {
        return PARSER;
    }

    @Override
    public EntityId com_lunarclient_apollo_common_v1_EntityId_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_EntityId$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_EntityId$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_EntityId$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_EntityId$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_EntityId$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_EntityId_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_EntityId_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EntityIdOrBuilder {
        private int bitField0_;
        private int entityId_;
        private Uuid entityUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> entityUuidBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return EntityidProto.internal_static_lunarclient_apollo_common_v1_EntityId_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return EntityidProto.internal_static_lunarclient_apollo_common_v1_EntityId_fieldAccessorTable.ensureFieldAccessorsInitialized(EntityId.class, Builder.class);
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
                this.getEntityUuidFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.entityId_ = 0;
            this.entityUuid_ = null;
            if (this.entityUuidBuilder_ != null) {
                this.entityUuidBuilder_.dispose();
                this.entityUuidBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return EntityidProto.internal_static_lunarclient_apollo_common_v1_EntityId_descriptor;
        }

        @Override
        public EntityId com_lunarclient_apollo_common_v1_EntityId_getDefaultInstanceForType() {
            return EntityId.getDefaultInstance();
        }

        @Override
        public EntityId com_lunarclient_apollo_common_v1_EntityId_build() {
            EntityId entityId = this.com_lunarclient_apollo_common_v1_EntityId_buildPartial();
            if (!entityId.isInitialized()) {
                throw Builder.newUninitializedMessageException(entityId);
            }
            return entityId;
        }

        @Override
        public EntityId com_lunarclient_apollo_common_v1_EntityId_buildPartial() {
            EntityId entityId = new EntityId(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(entityId);
            }
            this.onBuilt();
            return entityId;
        }

        private void buildPartial0(EntityId entityId) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                entityId.entityId_ = this.entityId_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                entityId.entityUuid_ = this.entityUuidBuilder_ == null ? this.entityUuid_ : this.entityUuidBuilder_.build();
                n2 |= 1;
            }
            EntityId entityId2 = entityId;
            entityId2.bitField0_ = entityId2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(Message message) {
            if (message instanceof EntityId) {
                return this.mergeFrom((EntityId)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EntityId entityId) {
            if (entityId == EntityId.getDefaultInstance()) {
                return this;
            }
            if (entityId.getEntityId() != 0) {
                this.setEntityId(entityId.getEntityId());
            }
            if (entityId.hasEntityUuid()) {
                this.mergeEntityUuid(entityId.getEntityUuid());
            }
            this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeUnknownFields(entityId.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.entityId_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getEntityUuidFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public int getEntityId() {
            return this.entityId_;
        }

        public Builder setEntityId(int n) {
            this.entityId_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearEntityId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.entityId_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasEntityUuid() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Uuid getEntityUuid() {
            if (this.entityUuidBuilder_ == null) {
                return this.entityUuid_ == null ? Uuid.getDefaultInstance() : this.entityUuid_;
            }
            return this.entityUuidBuilder_.getMessage();
        }

        public Builder setEntityUuid(Uuid uuid) {
            if (this.entityUuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.entityUuid_ = uuid;
            } else {
                this.entityUuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setEntityUuid(Uuid.Builder builder) {
            if (this.entityUuidBuilder_ == null) {
                this.entityUuid_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.entityUuidBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeEntityUuid(Uuid uuid) {
            if (this.entityUuidBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.entityUuid_ != null && this.entityUuid_ != Uuid.getDefaultInstance()) {
                    this.getEntityUuidBuilder().mergeFrom(uuid);
                } else {
                    this.entityUuid_ = uuid;
                }
            } else {
                this.entityUuidBuilder_.mergeFrom(uuid);
            }
            if (this.entityUuid_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearEntityUuid() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.entityUuid_ = null;
            if (this.entityUuidBuilder_ != null) {
                this.entityUuidBuilder_.dispose();
                this.entityUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getEntityUuidBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getEntityUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getEntityUuidOrBuilder() {
            if (this.entityUuidBuilder_ != null) {
                return this.entityUuidBuilder_.getMessageOrBuilder();
            }
            return this.entityUuid_ == null ? Uuid.getDefaultInstance() : this.entityUuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getEntityUuidFieldBuilder() {
            if (this.entityUuidBuilder_ == null) {
                this.entityUuidBuilder_ = new SingleFieldBuilderV3(this.getEntityUuid(), this.getParentForChildren(), this.isClean());
                this.entityUuid_ = null;
            }
            return this.entityUuidBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_EntityId$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_EntityId$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_EntityId_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_EntityId_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_EntityId_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_EntityId_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_EntityId_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_EntityId_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_EntityId$Builder_clone();
        }
    }
}

