/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.coloredfire.v1;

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
import com.lunarclient.apollo.coloredfire.v1.ResetColoredFireMessageOrBuilder;
import com.lunarclient.apollo.coloredfire.v1.SchemaProto;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ResetColoredFireMessage
extends GeneratedMessageV3
implements ResetColoredFireMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    private byte memoizedIsInitialized = -1;
    private static final ResetColoredFireMessage DEFAULT_INSTANCE = new ResetColoredFireMessage();
    private static final Parser<ResetColoredFireMessage> PARSER = new AbstractParser<ResetColoredFireMessage>(){

        @Override
        public ResetColoredFireMessage com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ResetColoredFireMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private ResetColoredFireMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ResetColoredFireMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ResetColoredFireMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetColoredFireMessage.class, Builder.class);
    }

    @Override
    public boolean hasPlayerUuid() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getPlayerUuid() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
    }

    @Override
    public UuidOrBuilder getPlayerUuidOrBuilder() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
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
            codedOutputStream.writeMessage(1, this.getPlayerUuid());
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
            n += CodedOutputStream.computeMessageSize(1, this.getPlayerUuid());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ResetColoredFireMessage)) {
            return super.equals(object);
        }
        ResetColoredFireMessage resetColoredFireMessage = (ResetColoredFireMessage)object;
        if (this.hasPlayerUuid() != resetColoredFireMessage.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(resetColoredFireMessage.getPlayerUuid())) {
            return false;
        }
        return this.getUnknownFields().equals(resetColoredFireMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ResetColoredFireMessage.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ResetColoredFireMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ResetColoredFireMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ResetColoredFireMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ResetColoredFireMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ResetColoredFireMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ResetColoredFireMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ResetColoredFireMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ResetColoredFireMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetColoredFireMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ResetColoredFireMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetColoredFireMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ResetColoredFireMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_newBuilderForType() {
        return ResetColoredFireMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(ResetColoredFireMessage resetColoredFireMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_toBuilder().mergeFrom(resetColoredFireMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static ResetColoredFireMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResetColoredFireMessage> parser() {
        return PARSER;
    }

    public Parser<ResetColoredFireMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public ResetColoredFireMessage com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ResetColoredFireMessageOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetColoredFireMessage.class, Builder.class);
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
                this.getPlayerUuidFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_descriptor;
        }

        @Override
        public ResetColoredFireMessage com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_getDefaultInstanceForType() {
            return ResetColoredFireMessage.getDefaultInstance();
        }

        @Override
        public ResetColoredFireMessage com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_build() {
            ResetColoredFireMessage resetColoredFireMessage = this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_buildPartial();
            if (!resetColoredFireMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(resetColoredFireMessage);
            }
            return resetColoredFireMessage;
        }

        @Override
        public ResetColoredFireMessage com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_buildPartial() {
            ResetColoredFireMessage resetColoredFireMessage = new ResetColoredFireMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(resetColoredFireMessage);
            }
            this.onBuilt();
            return resetColoredFireMessage;
        }

        private void buildPartial0(ResetColoredFireMessage resetColoredFireMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                resetColoredFireMessage.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            ResetColoredFireMessage resetColoredFireMessage2 = resetColoredFireMessage;
            resetColoredFireMessage2.bitField0_ = resetColoredFireMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(Message message) {
            if (message instanceof ResetColoredFireMessage) {
                return this.mergeFrom((ResetColoredFireMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ResetColoredFireMessage resetColoredFireMessage) {
            if (resetColoredFireMessage == ResetColoredFireMessage.getDefaultInstance()) {
                return this;
            }
            if (resetColoredFireMessage.hasPlayerUuid()) {
                this.mergePlayerUuid(resetColoredFireMessage.getPlayerUuid());
            }
            this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeUnknownFields(resetColoredFireMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasPlayerUuid() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getPlayerUuid() {
            if (this.playerUuidBuilder_ == null) {
                return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
            }
            return this.playerUuidBuilder_.getMessage();
        }

        public Builder setPlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.playerUuid_ = uuid;
            } else {
                this.playerUuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPlayerUuid(Uuid.Builder builder) {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuid_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.playerUuid_ != null && this.playerUuid_ != Uuid.getDefaultInstance()) {
                    this.getPlayerUuidBuilder().mergeFrom(uuid);
                } else {
                    this.playerUuid_ = uuid;
                }
            } else {
                this.playerUuidBuilder_.mergeFrom(uuid);
            }
            if (this.playerUuid_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlayerUuid() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getPlayerUuidBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getPlayerUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getPlayerUuidOrBuilder() {
            if (this.playerUuidBuilder_ != null) {
                return this.playerUuidBuilder_.getMessageOrBuilder();
            }
            return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getPlayerUuidFieldBuilder() {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuidBuilder_ = new SingleFieldBuilderV3(this.getPlayerUuid(), this.getParentForChildren(), this.isClean());
                this.playerUuid_ = null;
            }
            return this.playerUuidBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_coloredfire_v1_ResetColoredFireMessage$Builder_clone();
        }
    }
}

