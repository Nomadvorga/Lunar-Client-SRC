/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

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
import com.lunarclient.common.v1.InboundHostedWorldOrBuilder;
import com.lunarclient.common.v1.InboundLocationProto;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class InboundHostedWorld
extends GeneratedMessageV3
implements InboundHostedWorldOrBuilder {
    final static private long serialVersionUID = 0L;
    private int bitField0_;
    public final static int WORLD_HOST_FIELD_NUMBER = 1;
    private Uuid worldHost_;
    private byte memoizedIsInitialized = -1;
    final static private InboundHostedWorld DEFAULT_INSTANCE = new InboundHostedWorld();
    final static private Parser<InboundHostedWorld> PARSER = new AbstractParser<InboundHostedWorld>(){

        @Override
        public InboundHostedWorld com_lunarclient_common_v1_InboundHostedWorld_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = InboundHostedWorld.newBuilder();
            try {
                builder.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundHostedWorld_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundHostedWorld_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_InboundHostedWorld_buildPartial());
            }
            return builder.com_lunarclient_common_v1_InboundHostedWorld_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundHostedWorld_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private InboundHostedWorld(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private InboundHostedWorld() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new InboundHostedWorld();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return InboundLocationProto.internal_static_lunarclient_common_v1_InboundHostedWorld_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return InboundLocationProto.internal_static_lunarclient_common_v1_InboundHostedWorld_fieldAccessorTable.ensureFieldAccessorsInitialized(InboundHostedWorld.class, Builder.class);
    }

    @Override
    public boolean hasWorldHost() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getWorldHost() {
        return this.worldHost_ == null ? Uuid.getDefaultInstance() : this.worldHost_;
    }

    @Override
    public UuidOrBuilder getWorldHostOrBuilder() {
        return this.worldHost_ == null ? Uuid.getDefaultInstance() : this.worldHost_;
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
            codedOutputStream.writeMessage(1, this.getWorldHost());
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
            n += CodedOutputStream.computeMessageSize(1, this.getWorldHost());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof InboundHostedWorld)) {
            return super.equals(object);
        }
        InboundHostedWorld inboundHostedWorld = (InboundHostedWorld)object;
        if (this.hasWorldHost() != inboundHostedWorld.hasWorldHost()) {
            return false;
        }
        if (this.hasWorldHost() && !this.getWorldHost().equals(inboundHostedWorld.getWorldHost())) {
            return false;
        }
        return this.getUnknownFields().equals(inboundHostedWorld.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + InboundHostedWorld.getDescriptor().hashCode();
        if (this.hasWorldHost()) {
            n = 37 * n + 1;
            n = 53 * n + this.getWorldHost().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static InboundHostedWorld parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InboundHostedWorld parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InboundHostedWorld parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static InboundHostedWorld parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static InboundHostedWorld parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static InboundHostedWorld parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static InboundHostedWorld parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InboundHostedWorld parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InboundHostedWorld parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InboundHostedWorld parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InboundHostedWorld parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InboundHostedWorld parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_newBuilderForType() {
        return InboundHostedWorld.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_InboundHostedWorld$Builder_toBuilder();
    }

    public static Builder newBuilder(InboundHostedWorld inboundHostedWorld) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_InboundHostedWorld$Builder_toBuilder().mergeFrom(inboundHostedWorld);
    }

    @Override
    public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static InboundHostedWorld getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<InboundHostedWorld> parser() {
        return PARSER;
    }

    public Parser<InboundHostedWorld> getParserForType() {
        return PARSER;
    }

    @Override
    public InboundHostedWorld com_lunarclient_common_v1_InboundHostedWorld_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_InboundHostedWorld_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_InboundHostedWorld_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements InboundHostedWorldOrBuilder {
        private int bitField0_;
        private Uuid worldHost_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> worldHostBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundHostedWorld_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundHostedWorld_fieldAccessorTable.ensureFieldAccessorsInitialized(InboundHostedWorld.class, Builder.class);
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
                this.getWorldHostFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.worldHost_ = null;
            if (this.worldHostBuilder_ != null) {
                this.worldHostBuilder_.dispose();
                this.worldHostBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return InboundLocationProto.internal_static_lunarclient_common_v1_InboundHostedWorld_descriptor;
        }

        @Override
        public InboundHostedWorld com_lunarclient_common_v1_InboundHostedWorld_getDefaultInstanceForType() {
            return InboundHostedWorld.getDefaultInstance();
        }

        @Override
        public InboundHostedWorld com_lunarclient_common_v1_InboundHostedWorld_build() {
            InboundHostedWorld inboundHostedWorld = this.com_lunarclient_common_v1_InboundHostedWorld_buildPartial();
            if (!inboundHostedWorld.isInitialized()) {
                throw Builder.newUninitializedMessageException(inboundHostedWorld);
            }
            return inboundHostedWorld;
        }

        @Override
        public InboundHostedWorld com_lunarclient_common_v1_InboundHostedWorld_buildPartial() {
            InboundHostedWorld inboundHostedWorld = new InboundHostedWorld(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(inboundHostedWorld);
            }
            this.onBuilt();
            return inboundHostedWorld;
        }

        private void buildPartial0(InboundHostedWorld inboundHostedWorld) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                inboundHostedWorld.worldHost_ = this.worldHostBuilder_ == null ? this.worldHost_ : this.worldHostBuilder_.build();
                n2 |= 1;
            }
            InboundHostedWorld inboundHostedWorld2 = inboundHostedWorld;
            inboundHostedWorld2.bitField0_ = inboundHostedWorld2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(Message message) {
            if (message instanceof InboundHostedWorld) {
                return this.mergeFrom((InboundHostedWorld)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InboundHostedWorld inboundHostedWorld) {
            if (inboundHostedWorld == InboundHostedWorld.getDefaultInstance()) {
                return this;
            }
            if (inboundHostedWorld.hasWorldHost()) {
                this.mergeWorldHost(inboundHostedWorld.getWorldHost());
            }
            this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeUnknownFields(inboundHostedWorld.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getWorldHostFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasWorldHost() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getWorldHost() {
            if (this.worldHostBuilder_ == null) {
                return this.worldHost_ == null ? Uuid.getDefaultInstance() : this.worldHost_;
            }
            return this.worldHostBuilder_.getMessage();
        }

        public Builder setWorldHost(Uuid uuid) {
            if (this.worldHostBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.worldHost_ = uuid;
            } else {
                this.worldHostBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setWorldHost(Uuid.Builder builder) {
            if (this.worldHostBuilder_ == null) {
                this.worldHost_ = builder.com_lunarclient_common_v1_Uuid_build();
            } else {
                this.worldHostBuilder_.setMessage(builder.com_lunarclient_common_v1_Uuid_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeWorldHost(Uuid uuid) {
            if (this.worldHostBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.worldHost_ != null && this.worldHost_ != Uuid.getDefaultInstance()) {
                    this.getWorldHostBuilder().mergeFrom(uuid);
                } else {
                    this.worldHost_ = uuid;
                }
            } else {
                this.worldHostBuilder_.mergeFrom(uuid);
            }
            if (this.worldHost_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearWorldHost() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.worldHost_ = null;
            if (this.worldHostBuilder_ != null) {
                this.worldHostBuilder_.dispose();
                this.worldHostBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getWorldHostBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getWorldHostFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getWorldHostOrBuilder() {
            if (this.worldHostBuilder_ != null) {
                return this.worldHostBuilder_.getMessageOrBuilder();
            }
            return this.worldHost_ == null ? Uuid.getDefaultInstance() : this.worldHost_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getWorldHostFieldBuilder() {
            if (this.worldHostBuilder_ == null) {
                this.worldHostBuilder_ = new SingleFieldBuilderV3(this.getWorldHost(), this.getParentForChildren(), this.isClean());
                this.worldHost_ = null;
            }
            return this.worldHostBuilder_;
        }

        @Override
        public final Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_InboundHostedWorld_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_InboundHostedWorld_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_InboundHostedWorld_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_InboundHostedWorld_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_InboundHostedWorld_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_InboundHostedWorld_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_InboundHostedWorld$Builder_clone();
        }
    }
}

