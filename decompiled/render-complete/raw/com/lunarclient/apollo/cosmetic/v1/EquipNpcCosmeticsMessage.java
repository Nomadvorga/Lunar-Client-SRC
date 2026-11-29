/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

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
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.Cosmetic;
import com.lunarclient.apollo.cosmetic.v1.CosmeticOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.EquipNpcCosmeticsMessageOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EquipNpcCosmeticsMessage
extends GeneratedMessageV3
implements EquipNpcCosmeticsMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int NPC_UUID_FIELD_NUMBER = 1;
    private Uuid npcUuid_;
    public static final int COSMETICS_FIELD_NUMBER = 2;
    private List<Cosmetic> cosmetics_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final EquipNpcCosmeticsMessage DEFAULT_INSTANCE = new EquipNpcCosmeticsMessage();
    private static final Parser<EquipNpcCosmeticsMessage> PARSER = new AbstractParser<EquipNpcCosmeticsMessage>(){

        @Override
        public EquipNpcCosmeticsMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EquipNpcCosmeticsMessage.newBuilder();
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

    private EquipNpcCosmeticsMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EquipNpcCosmeticsMessage() {
        super();
        this.cosmetics_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EquipNpcCosmeticsMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_EquipNpcCosmeticsMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_EquipNpcCosmeticsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EquipNpcCosmeticsMessage.class, Builder.class);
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
    public List<Cosmetic> getCosmeticsList() {
        return this.cosmetics_;
    }

    @Override
    public List<? extends CosmeticOrBuilder> getCosmeticsOrBuilderList() {
        return this.cosmetics_;
    }

    @Override
    public int getCosmeticsCount() {
        return this.cosmetics_.size();
    }

    @Override
    public Cosmetic getCosmetics(int n) {
        return this.cosmetics_.get(n);
    }

    @Override
    public CosmeticOrBuilder getCosmeticsOrBuilder(int n) {
        return this.cosmetics_.get(n);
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
            codedOutputStream.writeMessage(1, this.getNpcUuid());
        }
        for (int i = 0; i < this.cosmetics_.size(); ++i) {
            codedOutputStream.writeMessage(2, this.cosmetics_.get(i));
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
        for (int i = 0; i < this.cosmetics_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(2, this.cosmetics_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EquipNpcCosmeticsMessage)) {
            return super.equals(object);
        }
        EquipNpcCosmeticsMessage equipNpcCosmeticsMessage = (EquipNpcCosmeticsMessage)object;
        if (this.hasNpcUuid() != equipNpcCosmeticsMessage.hasNpcUuid()) {
            return false;
        }
        if (this.hasNpcUuid() && !this.getNpcUuid().equals(equipNpcCosmeticsMessage.getNpcUuid())) {
            return false;
        }
        if (!this.getCosmeticsList().equals(equipNpcCosmeticsMessage.getCosmeticsList())) {
            return false;
        }
        return this.getUnknownFields().equals(equipNpcCosmeticsMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EquipNpcCosmeticsMessage.getDescriptor().hashCode();
        if (this.hasNpcUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getNpcUuid().hashCode();
        }
        if (this.getCosmeticsCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.getCosmeticsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EquipNpcCosmeticsMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EquipNpcCosmeticsMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EquipNpcCosmeticsMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EquipNpcCosmeticsMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EquipNpcCosmeticsMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EquipNpcCosmeticsMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EquipNpcCosmeticsMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EquipNpcCosmeticsMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EquipNpcCosmeticsMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EquipNpcCosmeticsMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EquipNpcCosmeticsMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EquipNpcCosmeticsMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return EquipNpcCosmeticsMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(EquipNpcCosmeticsMessage equipNpcCosmeticsMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(equipNpcCosmeticsMessage);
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

    public static EquipNpcCosmeticsMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EquipNpcCosmeticsMessage> parser() {
        return PARSER;
    }

    public Parser<EquipNpcCosmeticsMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public EquipNpcCosmeticsMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EquipNpcCosmeticsMessageOrBuilder {
        private int bitField0_;
        private Uuid npcUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> npcUuidBuilder_;
        private List<Cosmetic> cosmetics_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Cosmetic, Cosmetic.Builder, CosmeticOrBuilder> cosmeticsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_EquipNpcCosmeticsMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_EquipNpcCosmeticsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EquipNpcCosmeticsMessage.class, Builder.class);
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
                this.getCosmeticsFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.npcUuid_ = null;
            if (this.npcUuidBuilder_ != null) {
                this.npcUuidBuilder_.dispose();
                this.npcUuidBuilder_ = null;
            }
            if (this.cosmeticsBuilder_ == null) {
                this.cosmetics_ = Collections.emptyList();
            } else {
                this.cosmetics_ = null;
                this.cosmeticsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFD;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_EquipNpcCosmeticsMessage_descriptor;
        }

        @Override
        public EquipNpcCosmeticsMessage getDefaultInstanceForType() {
            return EquipNpcCosmeticsMessage.getDefaultInstance();
        }

        @Override
        public EquipNpcCosmeticsMessage build() {
            EquipNpcCosmeticsMessage equipNpcCosmeticsMessage = this.buildPartial();
            if (!equipNpcCosmeticsMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(equipNpcCosmeticsMessage);
            }
            return equipNpcCosmeticsMessage;
        }

        @Override
        public EquipNpcCosmeticsMessage buildPartial() {
            EquipNpcCosmeticsMessage equipNpcCosmeticsMessage = new EquipNpcCosmeticsMessage(this);
            this.buildPartialRepeatedFields(equipNpcCosmeticsMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(equipNpcCosmeticsMessage);
            }
            this.onBuilt();
            return equipNpcCosmeticsMessage;
        }

        private void buildPartialRepeatedFields(EquipNpcCosmeticsMessage equipNpcCosmeticsMessage) {
            if (this.cosmeticsBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.cosmetics_ = Collections.unmodifiableList(this.cosmetics_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                equipNpcCosmeticsMessage.cosmetics_ = this.cosmetics_;
            } else {
                equipNpcCosmeticsMessage.cosmetics_ = this.cosmeticsBuilder_.build();
            }
        }

        private void buildPartial0(EquipNpcCosmeticsMessage equipNpcCosmeticsMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                equipNpcCosmeticsMessage.npcUuid_ = this.npcUuidBuilder_ == null ? this.npcUuid_ : this.npcUuidBuilder_.build();
                n2 |= 1;
            }
            EquipNpcCosmeticsMessage equipNpcCosmeticsMessage2 = equipNpcCosmeticsMessage;
            equipNpcCosmeticsMessage2.bitField0_ = equipNpcCosmeticsMessage2.bitField0_ | n2;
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
            if (message instanceof EquipNpcCosmeticsMessage) {
                return this.mergeFrom((EquipNpcCosmeticsMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EquipNpcCosmeticsMessage equipNpcCosmeticsMessage) {
            if (equipNpcCosmeticsMessage == EquipNpcCosmeticsMessage.getDefaultInstance()) {
                return this;
            }
            if (equipNpcCosmeticsMessage.hasNpcUuid()) {
                this.mergeNpcUuid(equipNpcCosmeticsMessage.getNpcUuid());
            }
            if (this.cosmeticsBuilder_ == null) {
                if (!equipNpcCosmeticsMessage.cosmetics_.isEmpty()) {
                    if (this.cosmetics_.isEmpty()) {
                        this.cosmetics_ = equipNpcCosmeticsMessage.cosmetics_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    } else {
                        this.ensureCosmeticsIsMutable();
                        this.cosmetics_.addAll(equipNpcCosmeticsMessage.cosmetics_);
                    }
                    this.onChanged();
                }
            } else if (!equipNpcCosmeticsMessage.cosmetics_.isEmpty()) {
                if (this.cosmeticsBuilder_.isEmpty()) {
                    this.cosmeticsBuilder_.dispose();
                    this.cosmeticsBuilder_ = null;
                    this.cosmetics_ = equipNpcCosmeticsMessage.cosmetics_;
                    this.bitField0_ &= 0xFFFFFFFD;
                    this.cosmeticsBuilder_ = alwaysUseFieldBuilders ? this.getCosmeticsFieldBuilder() : null;
                } else {
                    this.cosmeticsBuilder_.addAllMessages(equipNpcCosmeticsMessage.cosmetics_);
                }
            }
            this.mergeUnknownFields(equipNpcCosmeticsMessage.getUnknownFields());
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
                            codedInputStream.readMessage(this.getNpcUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            Cosmetic cosmetic = codedInputStream.readMessage(Cosmetic.parser(), extensionRegistryLite);
                            if (this.cosmeticsBuilder_ == null) {
                                this.ensureCosmeticsIsMutable();
                                this.cosmetics_.add(cosmetic);
                                continue block10;
                            }
                            this.cosmeticsBuilder_.addMessage(cosmetic);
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
                this.npcUuid_ = builder.build();
            } else {
                this.npcUuidBuilder_.setMessage(builder.build());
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

        private void ensureCosmeticsIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.cosmetics_ = new ArrayList<Cosmetic>(this.cosmetics_);
                this.bitField0_ |= 2;
            }
        }

        @Override
        public List<Cosmetic> getCosmeticsList() {
            if (this.cosmeticsBuilder_ == null) {
                return Collections.unmodifiableList(this.cosmetics_);
            }
            return this.cosmeticsBuilder_.getMessageList();
        }

        @Override
        public int getCosmeticsCount() {
            if (this.cosmeticsBuilder_ == null) {
                return this.cosmetics_.size();
            }
            return this.cosmeticsBuilder_.getCount();
        }

        @Override
        public Cosmetic getCosmetics(int n) {
            if (this.cosmeticsBuilder_ == null) {
                return this.cosmetics_.get(n);
            }
            return this.cosmeticsBuilder_.getMessage(n);
        }

        public Builder setCosmetics(int n, Cosmetic cosmetic) {
            if (this.cosmeticsBuilder_ == null) {
                if (cosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.set(n, cosmetic);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.setMessage(n, cosmetic);
            }
            return this;
        }

        public Builder setCosmetics(int n, Cosmetic.Builder builder) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.set(n, builder.build());
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.setMessage(n, builder.build());
            }
            return this;
        }

        public Builder addCosmetics(Cosmetic cosmetic) {
            if (this.cosmeticsBuilder_ == null) {
                if (cosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.add(cosmetic);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addMessage(cosmetic);
            }
            return this;
        }

        public Builder addCosmetics(int n, Cosmetic cosmetic) {
            if (this.cosmeticsBuilder_ == null) {
                if (cosmetic == null) {
                    throw new NullPointerException();
                }
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.add(n, cosmetic);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addMessage(n, cosmetic);
            }
            return this;
        }

        public Builder addCosmetics(Cosmetic.Builder builder) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.add(builder.build());
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addMessage(builder.build());
            }
            return this;
        }

        public Builder addCosmetics(int n, Cosmetic.Builder builder) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.add(n, builder.build());
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addMessage(n, builder.build());
            }
            return this;
        }

        public Builder addAllCosmetics(Iterable<? extends Cosmetic> iterable) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.cosmetics_);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearCosmetics() {
            if (this.cosmeticsBuilder_ == null) {
                this.cosmetics_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFD;
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.clear();
            }
            return this;
        }

        public Builder removeCosmetics(int n) {
            if (this.cosmeticsBuilder_ == null) {
                this.ensureCosmeticsIsMutable();
                this.cosmetics_.remove(n);
                this.onChanged();
            } else {
                this.cosmeticsBuilder_.remove(n);
            }
            return this;
        }

        public Cosmetic.Builder getCosmeticsBuilder(int n) {
            return this.getCosmeticsFieldBuilder().getBuilder(n);
        }

        @Override
        public CosmeticOrBuilder getCosmeticsOrBuilder(int n) {
            if (this.cosmeticsBuilder_ == null) {
                return this.cosmetics_.get(n);
            }
            return this.cosmeticsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends CosmeticOrBuilder> getCosmeticsOrBuilderList() {
            if (this.cosmeticsBuilder_ != null) {
                return this.cosmeticsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.cosmetics_);
        }

        public Cosmetic.Builder addCosmeticsBuilder() {
            return this.getCosmeticsFieldBuilder().addBuilder(Cosmetic.getDefaultInstance());
        }

        public Cosmetic.Builder addCosmeticsBuilder(int n) {
            return this.getCosmeticsFieldBuilder().addBuilder(n, Cosmetic.getDefaultInstance());
        }

        public List<Cosmetic.Builder> getCosmeticsBuilderList() {
            return this.getCosmeticsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<Cosmetic, Cosmetic.Builder, CosmeticOrBuilder> getCosmeticsFieldBuilder() {
            if (this.cosmeticsBuilder_ == null) {
                this.cosmeticsBuilder_ = new RepeatedFieldBuilderV3(this.cosmetics_, (this.bitField0_ & 2) != 0, this.getParentForChildren(), this.isClean());
                this.cosmetics_ = null;
            }
            return this.cosmeticsBuilder_;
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

