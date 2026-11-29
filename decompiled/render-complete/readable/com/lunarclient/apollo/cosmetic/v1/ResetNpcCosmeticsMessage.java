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
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.ResetNpcCosmeticsMessageOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ResetNpcCosmeticsMessage
extends GeneratedMessageV3
implements ResetNpcCosmeticsMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int NPC_UUID_FIELD_NUMBER = 1;
    private Uuid npcUuid_;
    private byte memoizedIsInitialized = -1;
    private static final ResetNpcCosmeticsMessage DEFAULT_INSTANCE = new ResetNpcCosmeticsMessage();
    private static final Parser<ResetNpcCosmeticsMessage> PARSER = new AbstractParser<ResetNpcCosmeticsMessage>(){

        @Override
        public ResetNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ResetNpcCosmeticsMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private ResetNpcCosmeticsMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ResetNpcCosmeticsMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ResetNpcCosmeticsMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetNpcCosmeticsMessage.class, Builder.class);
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
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ResetNpcCosmeticsMessage)) {
            return super.equals(object);
        }
        ResetNpcCosmeticsMessage resetNpcCosmeticsMessage = (ResetNpcCosmeticsMessage)object;
        if (this.hasNpcUuid() != resetNpcCosmeticsMessage.hasNpcUuid()) {
            return false;
        }
        if (this.hasNpcUuid() && !this.getNpcUuid().equals(resetNpcCosmeticsMessage.getNpcUuid())) {
            return false;
        }
        return this.getUnknownFields().equals(resetNpcCosmeticsMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ResetNpcCosmeticsMessage.getDescriptor().hashCode();
        if (this.hasNpcUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getNpcUuid().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ResetNpcCosmeticsMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ResetNpcCosmeticsMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ResetNpcCosmeticsMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ResetNpcCosmeticsMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ResetNpcCosmeticsMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ResetNpcCosmeticsMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ResetNpcCosmeticsMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ResetNpcCosmeticsMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetNpcCosmeticsMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ResetNpcCosmeticsMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetNpcCosmeticsMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ResetNpcCosmeticsMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_newBuilderForType() {
        return ResetNpcCosmeticsMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(ResetNpcCosmeticsMessage resetNpcCosmeticsMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_toBuilder().mergeFrom(resetNpcCosmeticsMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static ResetNpcCosmeticsMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResetNpcCosmeticsMessage> parser() {
        return PARSER;
    }

    public Parser<ResetNpcCosmeticsMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public ResetNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ResetNpcCosmeticsMessageOrBuilder {
        private int bitField0_;
        private Uuid npcUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> npcUuidBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetNpcCosmeticsMessage.class, Builder.class);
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
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.npcUuid_ = null;
            if (this.npcUuidBuilder_ != null) {
                this.npcUuidBuilder_.dispose();
                this.npcUuidBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_descriptor;
        }

        @Override
        public ResetNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_getDefaultInstanceForType() {
            return ResetNpcCosmeticsMessage.getDefaultInstance();
        }

        @Override
        public ResetNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_build() {
            ResetNpcCosmeticsMessage resetNpcCosmeticsMessage = this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_buildPartial();
            if (!resetNpcCosmeticsMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(resetNpcCosmeticsMessage);
            }
            return resetNpcCosmeticsMessage;
        }

        @Override
        public ResetNpcCosmeticsMessage com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_buildPartial() {
            ResetNpcCosmeticsMessage resetNpcCosmeticsMessage = new ResetNpcCosmeticsMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(resetNpcCosmeticsMessage);
            }
            this.onBuilt();
            return resetNpcCosmeticsMessage;
        }

        private void buildPartial0(ResetNpcCosmeticsMessage resetNpcCosmeticsMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                resetNpcCosmeticsMessage.npcUuid_ = this.npcUuidBuilder_ == null ? this.npcUuid_ : this.npcUuidBuilder_.build();
                n2 |= 1;
            }
            ResetNpcCosmeticsMessage resetNpcCosmeticsMessage2 = resetNpcCosmeticsMessage;
            resetNpcCosmeticsMessage2.bitField0_ = resetNpcCosmeticsMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(Message message) {
            if (message instanceof ResetNpcCosmeticsMessage) {
                return this.mergeFrom((ResetNpcCosmeticsMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ResetNpcCosmeticsMessage resetNpcCosmeticsMessage) {
            if (resetNpcCosmeticsMessage == ResetNpcCosmeticsMessage.getDefaultInstance()) {
                return this;
            }
            if (resetNpcCosmeticsMessage.hasNpcUuid()) {
                this.mergeNpcUuid(resetNpcCosmeticsMessage.getNpcUuid());
            }
            this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeUnknownFields(resetNpcCosmeticsMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getNpcUuidFieldBuilder().getBuilder(), extensionRegistryLite);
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

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_ResetNpcCosmeticsMessage$Builder_clone();
        }
    }
}

