/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.player.v1;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.player.v1.UpdatePlayerWorldMessageOrBuilder;
import com.lunarclient.apollo.player.v1.WorldProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UpdatePlayerWorldMessage
extends GeneratedMessageV3
implements UpdatePlayerWorldMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int WORLD_FIELD_NUMBER = 1;
    volatile private Object world_ = "";
    private byte memoizedIsInitialized = -1;
    private static final UpdatePlayerWorldMessage DEFAULT_INSTANCE = new UpdatePlayerWorldMessage();
    private static final Parser<UpdatePlayerWorldMessage> PARSER = new AbstractParser<UpdatePlayerWorldMessage>(){

        @Override
        public UpdatePlayerWorldMessage com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdatePlayerWorldMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UpdatePlayerWorldMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UpdatePlayerWorldMessage() {
        super();
        this.world_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UpdatePlayerWorldMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return WorldProto.internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return WorldProto.internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdatePlayerWorldMessage.class, Builder.class);
    }

    @Override
    public String getWorld() {
        Object object = this.world_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.world_ = string;
        return string;
    }

    @Override
    public ByteString getWorldBytes() {
        Object object = this.world_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.world_ = byteString;
            return byteString;
        }
        return (ByteString)object;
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
        if (!GeneratedMessageV3.isStringEmpty(this.world_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.world_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.world_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.world_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UpdatePlayerWorldMessage)) {
            return super.equals(object);
        }
        UpdatePlayerWorldMessage updatePlayerWorldMessage = (UpdatePlayerWorldMessage)object;
        if (!this.getWorld().equals(updatePlayerWorldMessage.getWorld())) {
            return false;
        }
        return this.getUnknownFields().equals(updatePlayerWorldMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UpdatePlayerWorldMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getWorld().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UpdatePlayerWorldMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UpdatePlayerWorldMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UpdatePlayerWorldMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UpdatePlayerWorldMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UpdatePlayerWorldMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UpdatePlayerWorldMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UpdatePlayerWorldMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UpdatePlayerWorldMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdatePlayerWorldMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdatePlayerWorldMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdatePlayerWorldMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UpdatePlayerWorldMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_newBuilderForType() {
        return UpdatePlayerWorldMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(UpdatePlayerWorldMessage updatePlayerWorldMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_toBuilder().mergeFrom(updatePlayerWorldMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UpdatePlayerWorldMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UpdatePlayerWorldMessage> parser() {
        return PARSER;
    }

    public Parser<UpdatePlayerWorldMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public UpdatePlayerWorldMessage com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UpdatePlayerWorldMessageOrBuilder {
        private int bitField0_;
        private Object world_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return WorldProto.internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return WorldProto.internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdatePlayerWorldMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.world_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return WorldProto.internal_static_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_descriptor;
        }

        @Override
        public UpdatePlayerWorldMessage com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_getDefaultInstanceForType() {
            return UpdatePlayerWorldMessage.getDefaultInstance();
        }

        @Override
        public UpdatePlayerWorldMessage com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_build() {
            UpdatePlayerWorldMessage updatePlayerWorldMessage = this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_buildPartial();
            if (!updatePlayerWorldMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(updatePlayerWorldMessage);
            }
            return updatePlayerWorldMessage;
        }

        @Override
        public UpdatePlayerWorldMessage com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_buildPartial() {
            UpdatePlayerWorldMessage updatePlayerWorldMessage = new UpdatePlayerWorldMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(updatePlayerWorldMessage);
            }
            this.onBuilt();
            return updatePlayerWorldMessage;
        }

        private void buildPartial0(UpdatePlayerWorldMessage updatePlayerWorldMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                updatePlayerWorldMessage.world_ = this.world_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(Message message) {
            if (message instanceof UpdatePlayerWorldMessage) {
                return this.mergeFrom((UpdatePlayerWorldMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UpdatePlayerWorldMessage updatePlayerWorldMessage) {
            if (updatePlayerWorldMessage == UpdatePlayerWorldMessage.getDefaultInstance()) {
                return this;
            }
            if (!updatePlayerWorldMessage.getWorld().isEmpty()) {
                this.world_ = updatePlayerWorldMessage.world_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeUnknownFields(updatePlayerWorldMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.world_ = codedInputStream.readStringRequireUtf8();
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
        public String getWorld() {
            Object object = this.world_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.world_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getWorldBytes() {
            Object object = this.world_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.world_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setWorld(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.world_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearWorld() {
            this.world_ = UpdatePlayerWorldMessage.getDefaultInstance().getWorld();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setWorldBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            UpdatePlayerWorldMessage.checkByteStringIsUtf8(byteString);
            this.world_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_player_v1_UpdatePlayerWorldMessage$Builder_clone();
        }
    }
}

