/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.player.v1;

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
    private volatile Object world_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final UpdatePlayerWorldMessage DEFAULT_INSTANCE = new UpdatePlayerWorldMessage();
    private static final Parser<UpdatePlayerWorldMessage> PARSER = new AbstractParser<UpdatePlayerWorldMessage>(){

        @Override
        public UpdatePlayerWorldMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdatePlayerWorldMessage.newBuilder();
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
    public Builder newBuilderForType() {
        return UpdatePlayerWorldMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(UpdatePlayerWorldMessage updatePlayerWorldMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(updatePlayerWorldMessage);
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
    public UpdatePlayerWorldMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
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
        public Builder clear() {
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
        public UpdatePlayerWorldMessage getDefaultInstanceForType() {
            return UpdatePlayerWorldMessage.getDefaultInstance();
        }

        @Override
        public UpdatePlayerWorldMessage build() {
            UpdatePlayerWorldMessage updatePlayerWorldMessage = this.buildPartial();
            if (!updatePlayerWorldMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(updatePlayerWorldMessage);
            }
            return updatePlayerWorldMessage;
        }

        @Override
        public UpdatePlayerWorldMessage buildPartial() {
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
            this.mergeUnknownFields(updatePlayerWorldMessage.getUnknownFields());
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

