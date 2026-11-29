/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.SchemaProto;
import com.lunarclient.apollo.cosmetic.v1.UnequipNpcCosmeticsMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class UnequipNpcCosmeticsMessage
extends GeneratedMessageV3
implements UnequipNpcCosmeticsMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int NPC_UUID_FIELD_NUMBER = 1;
    private Uuid npcUuid_;
    public static final int COSMETIC_IDS_FIELD_NUMBER = 2;
    private Internal.IntList cosmeticIds_ = UnequipNpcCosmeticsMessage.emptyIntList();
    private int cosmeticIdsMemoizedSerializedSize = -1;
    private byte memoizedIsInitialized = -1;
    private static final UnequipNpcCosmeticsMessage DEFAULT_INSTANCE = new UnequipNpcCosmeticsMessage();
    private static final Parser<UnequipNpcCosmeticsMessage> PARSER = new AbstractParser<UnequipNpcCosmeticsMessage>(){

        @Override
        public UnequipNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UnequipNpcCosmeticsMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UnequipNpcCosmeticsMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UnequipNpcCosmeticsMessage() {
        super();
        this.cosmeticIds_ = UnequipNpcCosmeticsMessage.emptyIntList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UnequipNpcCosmeticsMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UnequipNpcCosmeticsMessage.class, Builder.class);
    }

    @Override
    public boolean hasNpcUuid() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getNpcUuid() {
        return this.npcUuid_ == null ? Uuid.getDefaultInstance() : this.npcUuid_;
    }

    @Override
    public UuidOrBuilder getNpcUuidOrBuilder() {
        return this.npcUuid_ == null ? Uuid.getDefaultInstance() : this.npcUuid_;
    }

    @Override
    public List<Integer> getCosmeticIdsList() {
        return this.cosmeticIds_;
    }

    @Override
    public int getCosmeticIdsCount() {
        return this.cosmeticIds_.size();
    }

    @Override
    public int getCosmeticIds(int n) {
        return this.cosmeticIds_.getInt(n);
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
        this.getSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getNpcUuid());
        }
        if (this.getCosmeticIdsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(18);
            codedOutputStream.writeUInt32NoTag(this.cosmeticIdsMemoizedSerializedSize);
        }
        for (int i = 0; i < this.cosmeticIds_.size(); ++i) {
            codedOutputStream.writeInt32NoTag(this.cosmeticIds_.getInt(i));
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
            n += CodedOutputStream.computeMessageSize(1, this.getNpcUuid());
        }
        int n2 = 0;
        for (int i = 0; i < this.cosmeticIds_.size(); ++i) {
            n2 += CodedOutputStream.computeInt32SizeNoTag(this.cosmeticIds_.getInt(i));
        }
        n += n2;
        if (!this.getCosmeticIdsList().isEmpty()) {
            ++n;
            n += CodedOutputStream.computeInt32SizeNoTag(n2);
        }
        this.cosmeticIdsMemoizedSerializedSize = n2;
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UnequipNpcCosmeticsMessage)) {
            return super.equals(object);
        }
        UnequipNpcCosmeticsMessage unequipNpcCosmeticsMessage = (UnequipNpcCosmeticsMessage)object;
        if (this.hasNpcUuid() != unequipNpcCosmeticsMessage.hasNpcUuid()) {
            return false;
        }
        if (this.hasNpcUuid() && !this.getNpcUuid().equals(unequipNpcCosmeticsMessage.getNpcUuid())) {
            return false;
        }
        if (!this.getCosmeticIdsList().equals(unequipNpcCosmeticsMessage.getCosmeticIdsList())) {
            return false;
        }
        return this.getUnknownFields().equals(unequipNpcCosmeticsMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UnequipNpcCosmeticsMessage.getDescriptor().hashCode();
        if (this.hasNpcUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getNpcUuid().hashCode();
        }
        if (this.getCosmeticIdsCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getCosmeticIdsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UnequipNpcCosmeticsMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UnequipNpcCosmeticsMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UnequipNpcCosmeticsMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UnequipNpcCosmeticsMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_newBuilderForType() {
        return UnequipNpcCosmeticsMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(UnequipNpcCosmeticsMessage unequipNpcCosmeticsMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_toBuilder().mergeFrom(unequipNpcCosmeticsMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UnequipNpcCosmeticsMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UnequipNpcCosmeticsMessage> parser() {
        return PARSER;
    }

    public Parser<UnequipNpcCosmeticsMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public UnequipNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_getDefaultInstanceForType();
    }

    static Internal.IntList access$800() {
        return UnequipNpcCosmeticsMessage.emptyIntList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UnequipNpcCosmeticsMessageOrBuilder {
        private int bitField0_;
        private Uuid npcUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> npcUuidBuilder_;
        private Internal.IntList cosmeticIds_ = UnequipNpcCosmeticsMessage.access$800();

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UnequipNpcCosmeticsMessage.class, Builder.class);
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
                this.getNpcUuidFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.npcUuid_ = null;
            if (this.npcUuidBuilder_ != null) {
                this.npcUuidBuilder_.dispose();
                this.npcUuidBuilder_ = null;
            }
            this.cosmeticIds_ = UnequipNpcCosmeticsMessage.emptyIntList();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_descriptor;
        }

        @Override
        public UnequipNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_getDefaultInstanceForType() {
            return UnequipNpcCosmeticsMessage.getDefaultInstance();
        }

        @Override
        public UnequipNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_build() {
            UnequipNpcCosmeticsMessage unequipNpcCosmeticsMessage = this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_buildPartial();
            if (!unequipNpcCosmeticsMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(unequipNpcCosmeticsMessage);
            }
            return unequipNpcCosmeticsMessage;
        }

        @Override
        public UnequipNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_buildPartial() {
            UnequipNpcCosmeticsMessage unequipNpcCosmeticsMessage = new UnequipNpcCosmeticsMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(unequipNpcCosmeticsMessage);
            }
            this.onBuilt();
            return unequipNpcCosmeticsMessage;
        }

        private void buildPartial0(UnequipNpcCosmeticsMessage unequipNpcCosmeticsMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                unequipNpcCosmeticsMessage.npcUuid_ = this.npcUuidBuilder_ == null ? this.npcUuid_ : this.npcUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                this.cosmeticIds_.makeImmutable();
                unequipNpcCosmeticsMessage.cosmeticIds_ = this.cosmeticIds_;
            }
            UnequipNpcCosmeticsMessage unequipNpcCosmeticsMessage2 = unequipNpcCosmeticsMessage;
            unequipNpcCosmeticsMessage2.bitField0_ = unequipNpcCosmeticsMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(Message message) {
            if (message instanceof UnequipNpcCosmeticsMessage) {
                return this.mergeFrom((UnequipNpcCosmeticsMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UnequipNpcCosmeticsMessage unequipNpcCosmeticsMessage) {
            if (unequipNpcCosmeticsMessage == UnequipNpcCosmeticsMessage.getDefaultInstance()) {
                return this;
            }
            if (unequipNpcCosmeticsMessage.hasNpcUuid()) {
                this.mergeNpcUuid(unequipNpcCosmeticsMessage.getNpcUuid());
            }
            if (!unequipNpcCosmeticsMessage.cosmeticIds_.isEmpty()) {
                if (this.cosmeticIds_.isEmpty()) {
                    this.cosmeticIds_ = unequipNpcCosmeticsMessage.cosmeticIds_;
                    this.cosmeticIds_.makeImmutable();
                    this.bitField0_ |= 2;
                } else {
                    this.ensureCosmeticIdsIsMutable();
                    this.cosmeticIds_.addAll(unequipNpcCosmeticsMessage.cosmeticIds_);
                }
                this.onChanged();
            }
            this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeUnknownFields(unequipNpcCosmeticsMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getNpcUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            int n2 = codedInputStream.readInt32();
                            this.ensureCosmeticIdsIsMutable();
                            this.cosmeticIds_.addInt(n2);
                            continue block11;
                        }
                        case 18: {
                            int n2 = codedInputStream.readRawVarint32();
                            int n3 = codedInputStream.pushLimit(n2);
                            this.ensureCosmeticIdsIsMutable();
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                this.cosmeticIds_.addInt(codedInputStream.readInt32());
                            }
                            codedInputStream.popLimit(n3);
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
        public boolean hasNpcUuid() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getNpcUuid() {
            if (this.npcUuidBuilder_ == null) {
                return this.npcUuid_ == null ? Uuid.getDefaultInstance() : this.npcUuid_;
            }
            return this.npcUuidBuilder_.getMessage();
        }

        public Builder setNpcUuid(Uuid uuid) {
            if (this.npcUuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.npcUuid_ = uuid;
            } else {
                this.npcUuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setNpcUuid(Uuid.Builder builder) {
            if (this.npcUuidBuilder_ == null) {
                this.npcUuid_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.npcUuidBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeNpcUuid(Uuid uuid) {
            if (this.npcUuidBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.npcUuid_ != null && this.npcUuid_ != Uuid.getDefaultInstance()) {
                    this.getNpcUuidBuilder().mergeFrom(uuid);
                } else {
                    this.npcUuid_ = uuid;
                }
            } else {
                this.npcUuidBuilder_.mergeFrom(uuid);
            }
            if (this.npcUuid_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearNpcUuid() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.npcUuid_ = null;
            if (this.npcUuidBuilder_ != null) {
                this.npcUuidBuilder_.dispose();
                this.npcUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getNpcUuidBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getNpcUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getNpcUuidOrBuilder() {
            if (this.npcUuidBuilder_ != null) {
                return this.npcUuidBuilder_.getMessageOrBuilder();
            }
            return this.npcUuid_ == null ? Uuid.getDefaultInstance() : this.npcUuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getNpcUuidFieldBuilder() {
            if (this.npcUuidBuilder_ == null) {
                this.npcUuidBuilder_ = new SingleFieldBuilderV3(this.getNpcUuid(), this.getParentForChildren(), this.isClean());
                this.npcUuid_ = null;
            }
            return this.npcUuidBuilder_;
        }

        private void ensureCosmeticIdsIsMutable() {
            if (!this.cosmeticIds_.isModifiable()) {
                this.cosmeticIds_ = (Internal.IntList)UnequipNpcCosmeticsMessage.makeMutableCopy(this.cosmeticIds_);
            }
            this.bitField0_ |= 2;
        }

        @Override
        public List<Integer> getCosmeticIdsList() {
            this.cosmeticIds_.makeImmutable();
            return this.cosmeticIds_;
        }

        @Override
        public int getCosmeticIdsCount() {
            return this.cosmeticIds_.size();
        }

        @Override
        public int getCosmeticIds(int n) {
            return this.cosmeticIds_.getInt(n);
        }

        public Builder setCosmeticIds(int n, int n2) {
            this.ensureCosmeticIdsIsMutable();
            this.cosmeticIds_.setInt(n, n2);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addCosmeticIds(int n) {
            this.ensureCosmeticIdsIsMutable();
            this.cosmeticIds_.addInt(n);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addAllCosmeticIds(Iterable<? extends Integer> iterable) {
            this.ensureCosmeticIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.cosmeticIds_);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearCosmeticIds() {
            this.cosmeticIds_ = UnequipNpcCosmeticsMessage.emptyIntList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_UnequipNpcCosmeticsMessage$Builder_clone();
        }
    }
}

