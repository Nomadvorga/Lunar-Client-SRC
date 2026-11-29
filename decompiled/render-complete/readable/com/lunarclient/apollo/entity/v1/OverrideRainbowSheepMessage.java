/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.entity.v1;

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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.EntityId;
import com.lunarclient.apollo.common.v1.EntityIdOrBuilder;
import com.lunarclient.apollo.entity.v1.OverrideRainbowSheepMessageOrBuilder;
import com.lunarclient.apollo.entity.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OverrideRainbowSheepMessage
extends GeneratedMessageV3
implements OverrideRainbowSheepMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int ENTITY_IDS_FIELD_NUMBER = 1;
    private List<EntityId> entityIds_;
    private byte memoizedIsInitialized = -1;
    private static final OverrideRainbowSheepMessage DEFAULT_INSTANCE = new OverrideRainbowSheepMessage();
    private static final Parser<OverrideRainbowSheepMessage> PARSER = new AbstractParser<OverrideRainbowSheepMessage>(){

        @Override
        public OverrideRainbowSheepMessage com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideRainbowSheepMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OverrideRainbowSheepMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideRainbowSheepMessage() {
        super();
        this.entityIds_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideRainbowSheepMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideRainbowSheepMessage.class, Builder.class);
    }

    @Override
    public List<EntityId> getEntityIdsList() {
        return this.entityIds_;
    }

    @Override
    public List<? extends EntityIdOrBuilder> getEntityIdsOrBuilderList() {
        return this.entityIds_;
    }

    @Override
    public int getEntityIdsCount() {
        return this.entityIds_.size();
    }

    @Override
    public EntityId getEntityIds(int n) {
        return this.entityIds_.get(n);
    }

    @Override
    public EntityIdOrBuilder getEntityIdsOrBuilder(int n) {
        return this.entityIds_.get(n);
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
        for (int i = 0; i < this.entityIds_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.entityIds_.get(i));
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
        for (int i = 0; i < this.entityIds_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.entityIds_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideRainbowSheepMessage)) {
            return super.equals(object);
        }
        OverrideRainbowSheepMessage overrideRainbowSheepMessage = (OverrideRainbowSheepMessage)object;
        if (!this.getEntityIdsList().equals(overrideRainbowSheepMessage.getEntityIdsList())) {
            return false;
        }
        return this.getUnknownFields().equals(overrideRainbowSheepMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideRainbowSheepMessage.getDescriptor().hashCode();
        if (this.getEntityIdsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getEntityIdsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideRainbowSheepMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideRainbowSheepMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideRainbowSheepMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideRainbowSheepMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideRainbowSheepMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideRainbowSheepMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideRainbowSheepMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideRainbowSheepMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideRainbowSheepMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideRainbowSheepMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideRainbowSheepMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideRainbowSheepMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_newBuilderForType() {
        return OverrideRainbowSheepMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OverrideRainbowSheepMessage overrideRainbowSheepMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_toBuilder().mergeFrom(overrideRainbowSheepMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OverrideRainbowSheepMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideRainbowSheepMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideRainbowSheepMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideRainbowSheepMessage com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideRainbowSheepMessageOrBuilder {
        private int bitField0_;
        private List<EntityId> entityIds_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<EntityId, EntityId.Builder, EntityIdOrBuilder> entityIdsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideRainbowSheepMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.entityIdsBuilder_ == null) {
                this.entityIds_ = Collections.emptyList();
            } else {
                this.entityIds_ = null;
                this.entityIdsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_descriptor;
        }

        @Override
        public OverrideRainbowSheepMessage com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_getDefaultInstanceForType() {
            return OverrideRainbowSheepMessage.getDefaultInstance();
        }

        @Override
        public OverrideRainbowSheepMessage com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_build() {
            OverrideRainbowSheepMessage overrideRainbowSheepMessage = this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_buildPartial();
            if (!overrideRainbowSheepMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideRainbowSheepMessage);
            }
            return overrideRainbowSheepMessage;
        }

        @Override
        public OverrideRainbowSheepMessage com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_buildPartial() {
            OverrideRainbowSheepMessage overrideRainbowSheepMessage = new OverrideRainbowSheepMessage(this);
            this.buildPartialRepeatedFields(overrideRainbowSheepMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideRainbowSheepMessage);
            }
            this.onBuilt();
            return overrideRainbowSheepMessage;
        }

        private void buildPartialRepeatedFields(OverrideRainbowSheepMessage overrideRainbowSheepMessage) {
            if (this.entityIdsBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.entityIds_ = Collections.unmodifiableList(this.entityIds_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                overrideRainbowSheepMessage.entityIds_ = this.entityIds_;
            } else {
                overrideRainbowSheepMessage.entityIds_ = this.entityIdsBuilder_.build();
            }
        }

        private void buildPartial0(OverrideRainbowSheepMessage overrideRainbowSheepMessage) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OverrideRainbowSheepMessage) {
                return this.mergeFrom((OverrideRainbowSheepMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideRainbowSheepMessage overrideRainbowSheepMessage) {
            if (overrideRainbowSheepMessage == OverrideRainbowSheepMessage.getDefaultInstance()) {
                return this;
            }
            if (this.entityIdsBuilder_ == null) {
                if (!overrideRainbowSheepMessage.entityIds_.isEmpty()) {
                    if (this.entityIds_.isEmpty()) {
                        this.entityIds_ = overrideRainbowSheepMessage.entityIds_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureEntityIdsIsMutable();
                        this.entityIds_.addAll(overrideRainbowSheepMessage.entityIds_);
                    }
                    this.onChanged();
                }
            } else if (!overrideRainbowSheepMessage.entityIds_.isEmpty()) {
                if (this.entityIdsBuilder_.isEmpty()) {
                    this.entityIdsBuilder_.dispose();
                    this.entityIdsBuilder_ = null;
                    this.entityIds_ = overrideRainbowSheepMessage.entityIds_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.entityIdsBuilder_ = alwaysUseFieldBuilders ? this.getEntityIdsFieldBuilder() : null;
                } else {
                    this.entityIdsBuilder_.addAllMessages(overrideRainbowSheepMessage.entityIds_);
                }
            }
            this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeUnknownFields(overrideRainbowSheepMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            EntityId entityId = codedInputStream.readMessage(EntityId.parser(), extensionRegistryLite);
                            if (this.entityIdsBuilder_ == null) {
                                this.ensureEntityIdsIsMutable();
                                this.entityIds_.add(entityId);
                                continue block9;
                            }
                            this.entityIdsBuilder_.addMessage(entityId);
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

        private void ensureEntityIdsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.entityIds_ = new ArrayList<EntityId>(this.entityIds_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<EntityId> getEntityIdsList() {
            if (this.entityIdsBuilder_ == null) {
                return Collections.unmodifiableList(this.entityIds_);
            }
            return this.entityIdsBuilder_.getMessageList();
        }

        @Override
        public int getEntityIdsCount() {
            if (this.entityIdsBuilder_ == null) {
                return this.entityIds_.size();
            }
            return this.entityIdsBuilder_.getCount();
        }

        @Override
        public EntityId getEntityIds(int n) {
            if (this.entityIdsBuilder_ == null) {
                return this.entityIds_.get(n);
            }
            return this.entityIdsBuilder_.getMessage(n);
        }

        public Builder setEntityIds(int n, EntityId entityId) {
            if (this.entityIdsBuilder_ == null) {
                if (entityId == null) {
                    throw new NullPointerException();
                }
                this.ensureEntityIdsIsMutable();
                this.entityIds_.set(n, entityId);
                this.onChanged();
            } else {
                this.entityIdsBuilder_.setMessage(n, entityId);
            }
            return this;
        }

        public Builder setEntityIds(int n, EntityId.Builder builder) {
            if (this.entityIdsBuilder_ == null) {
                this.ensureEntityIdsIsMutable();
                this.entityIds_.set(n, builder.com_lunarclient_apollo_common_v1_EntityId_build());
                this.onChanged();
            } else {
                this.entityIdsBuilder_.setMessage(n, builder.com_lunarclient_apollo_common_v1_EntityId_build());
            }
            return this;
        }

        public Builder addEntityIds(EntityId entityId) {
            if (this.entityIdsBuilder_ == null) {
                if (entityId == null) {
                    throw new NullPointerException();
                }
                this.ensureEntityIdsIsMutable();
                this.entityIds_.add(entityId);
                this.onChanged();
            } else {
                this.entityIdsBuilder_.addMessage(entityId);
            }
            return this;
        }

        public Builder addEntityIds(int n, EntityId entityId) {
            if (this.entityIdsBuilder_ == null) {
                if (entityId == null) {
                    throw new NullPointerException();
                }
                this.ensureEntityIdsIsMutable();
                this.entityIds_.add(n, entityId);
                this.onChanged();
            } else {
                this.entityIdsBuilder_.addMessage(n, entityId);
            }
            return this;
        }

        public Builder addEntityIds(EntityId.Builder builder) {
            if (this.entityIdsBuilder_ == null) {
                this.ensureEntityIdsIsMutable();
                this.entityIds_.add(builder.com_lunarclient_apollo_common_v1_EntityId_build());
                this.onChanged();
            } else {
                this.entityIdsBuilder_.addMessage(builder.com_lunarclient_apollo_common_v1_EntityId_build());
            }
            return this;
        }

        public Builder addEntityIds(int n, EntityId.Builder builder) {
            if (this.entityIdsBuilder_ == null) {
                this.ensureEntityIdsIsMutable();
                this.entityIds_.add(n, builder.com_lunarclient_apollo_common_v1_EntityId_build());
                this.onChanged();
            } else {
                this.entityIdsBuilder_.addMessage(n, builder.com_lunarclient_apollo_common_v1_EntityId_build());
            }
            return this;
        }

        public Builder addAllEntityIds(Iterable<? extends EntityId> iterable) {
            if (this.entityIdsBuilder_ == null) {
                this.ensureEntityIdsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.entityIds_);
                this.onChanged();
            } else {
                this.entityIdsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearEntityIds() {
            if (this.entityIdsBuilder_ == null) {
                this.entityIds_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.entityIdsBuilder_.clear();
            }
            return this;
        }

        public Builder removeEntityIds(int n) {
            if (this.entityIdsBuilder_ == null) {
                this.ensureEntityIdsIsMutable();
                this.entityIds_.remove(n);
                this.onChanged();
            } else {
                this.entityIdsBuilder_.remove(n);
            }
            return this;
        }

        public EntityId.Builder getEntityIdsBuilder(int n) {
            return this.getEntityIdsFieldBuilder().getBuilder(n);
        }

        @Override
        public EntityIdOrBuilder getEntityIdsOrBuilder(int n) {
            if (this.entityIdsBuilder_ == null) {
                return this.entityIds_.get(n);
            }
            return this.entityIdsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends EntityIdOrBuilder> getEntityIdsOrBuilderList() {
            if (this.entityIdsBuilder_ != null) {
                return this.entityIdsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.entityIds_);
        }

        public EntityId.Builder addEntityIdsBuilder() {
            return this.getEntityIdsFieldBuilder().addBuilder(EntityId.getDefaultInstance());
        }

        public EntityId.Builder addEntityIdsBuilder(int n) {
            return this.getEntityIdsFieldBuilder().addBuilder(n, EntityId.getDefaultInstance());
        }

        public List<EntityId.Builder> getEntityIdsBuilderList() {
            return this.getEntityIdsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<EntityId, EntityId.Builder, EntityIdOrBuilder> getEntityIdsFieldBuilder() {
            if (this.entityIdsBuilder_ == null) {
                this.entityIdsBuilder_ = new RepeatedFieldBuilderV3(this.entityIds_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.entityIds_ = null;
            }
            return this.entityIdsBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_entity_v1_OverrideRainbowSheepMessage$Builder_clone();
        }
    }
}

