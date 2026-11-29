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
import com.lunarclient.apollo.common.v1.EntityId;
import com.lunarclient.apollo.common.v1.EntityIdOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.EntityHitOrBuilder;
import com.lunarclient.apollo.packetenrichment.v1.RaytraceProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class EntityHit
extends GeneratedMessageV3
implements EntityHitOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int HIT_LOCATION_FIELD_NUMBER = 1;
    private Location hitLocation_;
    public static final int ENTITY_ID_FIELD_NUMBER = 2;
    private EntityId entityId_;
    private byte memoizedIsInitialized = -1;
    private static final EntityHit DEFAULT_INSTANCE = new EntityHit();
    private static final Parser<EntityHit> PARSER = new AbstractParser<EntityHit>(){

        @Override
        public EntityHit com_lunarclient_apollo_packetenrichment_v1_EntityHit_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EntityHit.newBuilder();
            try {
                builder.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial());
            }
            return builder.com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EntityHit(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EntityHit() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EntityHit();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_EntityHit_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_EntityHit_fieldAccessorTable.ensureFieldAccessorsInitialized(EntityHit.class, Builder.class);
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
    public boolean hasEntityId() {
        return (this.bitField0_ & 2) != 0;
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
            codedOutputStream.writeMessage(2, this.getEntityId());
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
            n += CodedOutputStream.computeMessageSize(2, this.getEntityId());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EntityHit)) {
            return super.equals(object);
        }
        EntityHit entityHit = (EntityHit)object;
        if (this.hasHitLocation() != entityHit.hasHitLocation()) {
            return false;
        }
        if (this.hasHitLocation() && !this.getHitLocation().equals(entityHit.getHitLocation())) {
            return false;
        }
        if (this.hasEntityId() != entityHit.hasEntityId()) {
            return false;
        }
        if (this.hasEntityId() && !this.getEntityId().equals(entityHit.getEntityId())) {
            return false;
        }
        return this.getUnknownFields().equals(entityHit.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EntityHit.getDescriptor().hashCode();
        if (this.hasHitLocation()) {
            n = 37 * n + 1;
            n = 53 * n + this.getHitLocation().hashCode();
        }
        if (this.hasEntityId()) {
            n = 37 * n + 2;
            n = 53 * n + this.getEntityId().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EntityHit parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EntityHit parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EntityHit parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EntityHit parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EntityHit parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EntityHit parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EntityHit parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EntityHit parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EntityHit parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EntityHit parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EntityHit parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EntityHit parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_newBuilderForType() {
        return EntityHit.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_toBuilder();
    }

    public static Builder newBuilder(EntityHit entityHit) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_toBuilder().mergeFrom(entityHit);
    }

    @Override
    public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EntityHit getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EntityHit> parser() {
        return PARSER;
    }

    public Parser<EntityHit> getParserForType() {
        return PARSER;
    }

    @Override
    public EntityHit com_lunarclient_apollo_packetenrichment_v1_EntityHit_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EntityHitOrBuilder {
        private int bitField0_;
        private Location hitLocation_;
        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> hitLocationBuilder_;
        private EntityId entityId_;
        private SingleFieldBuilderV3<EntityId, EntityId.Builder, EntityIdOrBuilder> entityIdBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_EntityHit_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_EntityHit_fieldAccessorTable.ensureFieldAccessorsInitialized(EntityHit.class, Builder.class);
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
                this.getEntityIdFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.hitLocation_ = null;
            if (this.hitLocationBuilder_ != null) {
                this.hitLocationBuilder_.dispose();
                this.hitLocationBuilder_ = null;
            }
            this.entityId_ = null;
            if (this.entityIdBuilder_ != null) {
                this.entityIdBuilder_.dispose();
                this.entityIdBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return RaytraceProto.internal_static_lunarclient_apollo_packetenrichment_v1_EntityHit_descriptor;
        }

        @Override
        public EntityHit com_lunarclient_apollo_packetenrichment_v1_EntityHit_getDefaultInstanceForType() {
            return EntityHit.getDefaultInstance();
        }

        @Override
        public EntityHit com_lunarclient_apollo_packetenrichment_v1_EntityHit_build() {
            EntityHit entityHit = this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial();
            if (!entityHit.isInitialized()) {
                throw Builder.newUninitializedMessageException(entityHit);
            }
            return entityHit;
        }

        @Override
        public EntityHit com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial() {
            EntityHit entityHit = new EntityHit(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(entityHit);
            }
            this.onBuilt();
            return entityHit;
        }

        private void buildPartial0(EntityHit entityHit) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                entityHit.hitLocation_ = this.hitLocationBuilder_ == null ? this.hitLocation_ : this.hitLocationBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                entityHit.entityId_ = this.entityIdBuilder_ == null ? this.entityId_ : this.entityIdBuilder_.build();
                n2 |= 2;
            }
            EntityHit entityHit2 = entityHit;
            entityHit2.bitField0_ = entityHit2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(Message message) {
            if (message instanceof EntityHit) {
                return this.mergeFrom((EntityHit)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EntityHit entityHit) {
            if (entityHit == EntityHit.getDefaultInstance()) {
                return this;
            }
            if (entityHit.hasHitLocation()) {
                this.mergeHitLocation(entityHit.getHitLocation());
            }
            if (entityHit.hasEntityId()) {
                this.mergeEntityId(entityHit.getEntityId());
            }
            this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeUnknownFields(entityHit.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getHitLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getEntityIdFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasEntityId() {
            return (this.bitField0_ & 2) != 0;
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setEntityId(EntityId.Builder builder) {
            if (this.entityIdBuilder_ == null) {
                this.entityId_ = builder.com_lunarclient_apollo_common_v1_EntityId_build();
            } else {
                this.entityIdBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_EntityId_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeEntityId(EntityId entityId) {
            if (this.entityIdBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.entityId_ != null && this.entityId_ != EntityId.getDefaultInstance()) {
                    this.getEntityIdBuilder().mergeFrom(entityId);
                } else {
                    this.entityId_ = entityId;
                }
            } else {
                this.entityIdBuilder_.mergeFrom(entityId);
            }
            if (this.entityId_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearEntityId() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.entityId_ = null;
            if (this.entityIdBuilder_ != null) {
                this.entityIdBuilder_.dispose();
                this.entityIdBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public EntityId.Builder getEntityIdBuilder() {
            this.bitField0_ |= 2;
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
        public final Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_packetenrichment_v1_EntityHit$Builder_clone();
        }
    }
}

