/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.serverlink.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.serverlink.v1.RemoveServerLinkMessageOrBuilder;
import com.lunarclient.apollo.serverlink.v1.ServerlinkProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RemoveServerLinkMessage
extends GeneratedMessageV3
implements RemoveServerLinkMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int SERVER_LINK_IDS_FIELD_NUMBER = 1;
    private LazyStringArrayList serverLinkIds_ = LazyStringArrayList.emptyList();
    private byte memoizedIsInitialized = (byte)-1;
    private static final RemoveServerLinkMessage DEFAULT_INSTANCE = new RemoveServerLinkMessage();
    private static final Parser<RemoveServerLinkMessage> PARSER = new AbstractParser<RemoveServerLinkMessage>(){

        @Override
        public RemoveServerLinkMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RemoveServerLinkMessage.newBuilder();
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

    private RemoveServerLinkMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RemoveServerLinkMessage() {
        super();
        this.serverLinkIds_ = LazyStringArrayList.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RemoveServerLinkMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoveServerLinkMessage.class, Builder.class);
    }

    public ProtocolStringList getServerLinkIdsList() {
        return this.serverLinkIds_;
    }

    @Override
    public int getServerLinkIdsCount() {
        return this.serverLinkIds_.size();
    }

    @Override
    public String getServerLinkIds(int n) {
        return this.serverLinkIds_.get(n);
    }

    @Override
    public ByteString getServerLinkIdsBytes(int n) {
        return this.serverLinkIds_.getByteString(n);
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
        for (int i = 0; i < this.serverLinkIds_.size(); ++i) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.serverLinkIds_.getRaw(i));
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
        int n2 = 0;
        for (int i = 0; i < this.serverLinkIds_.size(); ++i) {
            n2 += RemoveServerLinkMessage.computeStringSizeNoTag(this.serverLinkIds_.getRaw(i));
        }
        n += n2;
        n += 1 * this.getServerLinkIdsList().size();
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RemoveServerLinkMessage)) {
            return super.equals(object);
        }
        RemoveServerLinkMessage removeServerLinkMessage = (RemoveServerLinkMessage)object;
        if (!this.getServerLinkIdsList().equals(removeServerLinkMessage.getServerLinkIdsList())) {
            return false;
        }
        return this.getUnknownFields().equals(removeServerLinkMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RemoveServerLinkMessage.getDescriptor().hashCode();
        if (this.getServerLinkIdsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getServerLinkIdsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RemoveServerLinkMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RemoveServerLinkMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RemoveServerLinkMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RemoveServerLinkMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RemoveServerLinkMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RemoveServerLinkMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RemoveServerLinkMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RemoveServerLinkMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemoveServerLinkMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RemoveServerLinkMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemoveServerLinkMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RemoveServerLinkMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return RemoveServerLinkMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(RemoveServerLinkMessage removeServerLinkMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(removeServerLinkMessage);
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

    public static RemoveServerLinkMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RemoveServerLinkMessage> parser() {
        return PARSER;
    }

    public Parser<RemoveServerLinkMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public RemoveServerLinkMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RemoveServerLinkMessageOrBuilder {
        private int bitField0_;
        private LazyStringArrayList serverLinkIds_ = LazyStringArrayList.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoveServerLinkMessage.class, Builder.class);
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
            this.serverLinkIds_ = LazyStringArrayList.emptyList();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_RemoveServerLinkMessage_descriptor;
        }

        @Override
        public RemoveServerLinkMessage getDefaultInstanceForType() {
            return RemoveServerLinkMessage.getDefaultInstance();
        }

        @Override
        public RemoveServerLinkMessage build() {
            RemoveServerLinkMessage removeServerLinkMessage = this.buildPartial();
            if (!removeServerLinkMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(removeServerLinkMessage);
            }
            return removeServerLinkMessage;
        }

        @Override
        public RemoveServerLinkMessage buildPartial() {
            RemoveServerLinkMessage removeServerLinkMessage = new RemoveServerLinkMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(removeServerLinkMessage);
            }
            this.onBuilt();
            return removeServerLinkMessage;
        }

        private void buildPartial0(RemoveServerLinkMessage removeServerLinkMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                this.serverLinkIds_.makeImmutable();
                removeServerLinkMessage.serverLinkIds_ = this.serverLinkIds_;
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
            if (message instanceof RemoveServerLinkMessage) {
                return this.mergeFrom((RemoveServerLinkMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RemoveServerLinkMessage removeServerLinkMessage) {
            if (removeServerLinkMessage == RemoveServerLinkMessage.getDefaultInstance()) {
                return this;
            }
            if (!removeServerLinkMessage.serverLinkIds_.isEmpty()) {
                if (this.serverLinkIds_.isEmpty()) {
                    this.serverLinkIds_ = removeServerLinkMessage.serverLinkIds_;
                    this.bitField0_ |= 1;
                } else {
                    this.ensureServerLinkIdsIsMutable();
                    this.serverLinkIds_.addAll(removeServerLinkMessage.serverLinkIds_);
                }
                this.onChanged();
            }
            this.mergeUnknownFields(removeServerLinkMessage.getUnknownFields());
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
                            String string = codedInputStream.readStringRequireUtf8();
                            this.ensureServerLinkIdsIsMutable();
                            this.serverLinkIds_.add(string);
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

        private void ensureServerLinkIdsIsMutable() {
            if (!this.serverLinkIds_.isModifiable()) {
                this.serverLinkIds_ = new LazyStringArrayList(this.serverLinkIds_);
            }
            this.bitField0_ |= 1;
        }

        public ProtocolStringList getServerLinkIdsList() {
            this.serverLinkIds_.makeImmutable();
            return this.serverLinkIds_;
        }

        @Override
        public int getServerLinkIdsCount() {
            return this.serverLinkIds_.size();
        }

        @Override
        public String getServerLinkIds(int n) {
            return this.serverLinkIds_.get(n);
        }

        @Override
        public ByteString getServerLinkIdsBytes(int n) {
            return this.serverLinkIds_.getByteString(n);
        }

        public Builder setServerLinkIds(int n, String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureServerLinkIdsIsMutable();
            this.serverLinkIds_.set(n, string);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder addServerLinkIds(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureServerLinkIdsIsMutable();
            this.serverLinkIds_.add(string);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder addAllServerLinkIds(Iterable<String> iterable) {
            this.ensureServerLinkIdsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.serverLinkIds_);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearServerLinkIds() {
            this.serverLinkIds_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder addServerLinkIdsBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RemoveServerLinkMessage.checkByteStringIsUtf8(byteString);
            this.ensureServerLinkIdsIsMutable();
            this.serverLinkIds_.add(byteString);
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

