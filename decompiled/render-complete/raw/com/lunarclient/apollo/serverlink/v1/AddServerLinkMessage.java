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
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.serverlink.v1.AddServerLinkMessageOrBuilder;
import com.lunarclient.apollo.serverlink.v1.ServerLink;
import com.lunarclient.apollo.serverlink.v1.ServerLinkOrBuilder;
import com.lunarclient.apollo.serverlink.v1.ServerlinkProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AddServerLinkMessage
extends GeneratedMessageV3
implements AddServerLinkMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int SERVER_LINKS_FIELD_NUMBER = 1;
    private List<ServerLink> serverLinks_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final AddServerLinkMessage DEFAULT_INSTANCE = new AddServerLinkMessage();
    private static final Parser<AddServerLinkMessage> PARSER = new AbstractParser<AddServerLinkMessage>(){

        @Override
        public AddServerLinkMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = AddServerLinkMessage.newBuilder();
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

    private AddServerLinkMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private AddServerLinkMessage() {
        super();
        this.serverLinks_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new AddServerLinkMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(AddServerLinkMessage.class, Builder.class);
    }

    @Override
    public List<ServerLink> getServerLinksList() {
        return this.serverLinks_;
    }

    @Override
    public List<? extends ServerLinkOrBuilder> getServerLinksOrBuilderList() {
        return this.serverLinks_;
    }

    @Override
    public int getServerLinksCount() {
        return this.serverLinks_.size();
    }

    @Override
    public ServerLink getServerLinks(int n) {
        return this.serverLinks_.get(n);
    }

    @Override
    public ServerLinkOrBuilder getServerLinksOrBuilder(int n) {
        return this.serverLinks_.get(n);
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
        for (int i = 0; i < this.serverLinks_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.serverLinks_.get(i));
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
        for (int i = 0; i < this.serverLinks_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.serverLinks_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AddServerLinkMessage)) {
            return super.equals(object);
        }
        AddServerLinkMessage addServerLinkMessage = (AddServerLinkMessage)object;
        if (!this.getServerLinksList().equals(addServerLinkMessage.getServerLinksList())) {
            return false;
        }
        return this.getUnknownFields().equals(addServerLinkMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + AddServerLinkMessage.getDescriptor().hashCode();
        if (this.getServerLinksCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getServerLinksList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static AddServerLinkMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static AddServerLinkMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static AddServerLinkMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static AddServerLinkMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static AddServerLinkMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static AddServerLinkMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static AddServerLinkMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static AddServerLinkMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AddServerLinkMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AddServerLinkMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AddServerLinkMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static AddServerLinkMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return AddServerLinkMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(AddServerLinkMessage addServerLinkMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(addServerLinkMessage);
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

    public static AddServerLinkMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<AddServerLinkMessage> parser() {
        return PARSER;
    }

    public Parser<AddServerLinkMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public AddServerLinkMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements AddServerLinkMessageOrBuilder {
        private int bitField0_;
        private List<ServerLink> serverLinks_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<ServerLink, ServerLink.Builder, ServerLinkOrBuilder> serverLinksBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(AddServerLinkMessage.class, Builder.class);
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
            if (this.serverLinksBuilder_ == null) {
                this.serverLinks_ = Collections.emptyList();
            } else {
                this.serverLinks_ = null;
                this.serverLinksBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_AddServerLinkMessage_descriptor;
        }

        @Override
        public AddServerLinkMessage getDefaultInstanceForType() {
            return AddServerLinkMessage.getDefaultInstance();
        }

        @Override
        public AddServerLinkMessage build() {
            AddServerLinkMessage addServerLinkMessage = this.buildPartial();
            if (!addServerLinkMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(addServerLinkMessage);
            }
            return addServerLinkMessage;
        }

        @Override
        public AddServerLinkMessage buildPartial() {
            AddServerLinkMessage addServerLinkMessage = new AddServerLinkMessage(this);
            this.buildPartialRepeatedFields(addServerLinkMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(addServerLinkMessage);
            }
            this.onBuilt();
            return addServerLinkMessage;
        }

        private void buildPartialRepeatedFields(AddServerLinkMessage addServerLinkMessage) {
            if (this.serverLinksBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.serverLinks_ = Collections.unmodifiableList(this.serverLinks_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                addServerLinkMessage.serverLinks_ = this.serverLinks_;
            } else {
                addServerLinkMessage.serverLinks_ = this.serverLinksBuilder_.build();
            }
        }

        private void buildPartial0(AddServerLinkMessage addServerLinkMessage) {
            int n = this.bitField0_;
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
            if (message instanceof AddServerLinkMessage) {
                return this.mergeFrom((AddServerLinkMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(AddServerLinkMessage addServerLinkMessage) {
            if (addServerLinkMessage == AddServerLinkMessage.getDefaultInstance()) {
                return this;
            }
            if (this.serverLinksBuilder_ == null) {
                if (!addServerLinkMessage.serverLinks_.isEmpty()) {
                    if (this.serverLinks_.isEmpty()) {
                        this.serverLinks_ = addServerLinkMessage.serverLinks_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureServerLinksIsMutable();
                        this.serverLinks_.addAll(addServerLinkMessage.serverLinks_);
                    }
                    this.onChanged();
                }
            } else if (!addServerLinkMessage.serverLinks_.isEmpty()) {
                if (this.serverLinksBuilder_.isEmpty()) {
                    this.serverLinksBuilder_.dispose();
                    this.serverLinksBuilder_ = null;
                    this.serverLinks_ = addServerLinkMessage.serverLinks_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.serverLinksBuilder_ = alwaysUseFieldBuilders ? this.getServerLinksFieldBuilder() : null;
                } else {
                    this.serverLinksBuilder_.addAllMessages(addServerLinkMessage.serverLinks_);
                }
            }
            this.mergeUnknownFields(addServerLinkMessage.getUnknownFields());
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
                            ServerLink serverLink = codedInputStream.readMessage(ServerLink.parser(), extensionRegistryLite);
                            if (this.serverLinksBuilder_ == null) {
                                this.ensureServerLinksIsMutable();
                                this.serverLinks_.add(serverLink);
                                continue block9;
                            }
                            this.serverLinksBuilder_.addMessage(serverLink);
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

        private void ensureServerLinksIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.serverLinks_ = new ArrayList<ServerLink>(this.serverLinks_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<ServerLink> getServerLinksList() {
            if (this.serverLinksBuilder_ == null) {
                return Collections.unmodifiableList(this.serverLinks_);
            }
            return this.serverLinksBuilder_.getMessageList();
        }

        @Override
        public int getServerLinksCount() {
            if (this.serverLinksBuilder_ == null) {
                return this.serverLinks_.size();
            }
            return this.serverLinksBuilder_.getCount();
        }

        @Override
        public ServerLink getServerLinks(int n) {
            if (this.serverLinksBuilder_ == null) {
                return this.serverLinks_.get(n);
            }
            return this.serverLinksBuilder_.getMessage(n);
        }

        public Builder setServerLinks(int n, ServerLink serverLink) {
            if (this.serverLinksBuilder_ == null) {
                if (serverLink == null) {
                    throw new NullPointerException();
                }
                this.ensureServerLinksIsMutable();
                this.serverLinks_.set(n, serverLink);
                this.onChanged();
            } else {
                this.serverLinksBuilder_.setMessage(n, serverLink);
            }
            return this;
        }

        public Builder setServerLinks(int n, ServerLink.Builder builder) {
            if (this.serverLinksBuilder_ == null) {
                this.ensureServerLinksIsMutable();
                this.serverLinks_.set(n, builder.build());
                this.onChanged();
            } else {
                this.serverLinksBuilder_.setMessage(n, builder.build());
            }
            return this;
        }

        public Builder addServerLinks(ServerLink serverLink) {
            if (this.serverLinksBuilder_ == null) {
                if (serverLink == null) {
                    throw new NullPointerException();
                }
                this.ensureServerLinksIsMutable();
                this.serverLinks_.add(serverLink);
                this.onChanged();
            } else {
                this.serverLinksBuilder_.addMessage(serverLink);
            }
            return this;
        }

        public Builder addServerLinks(int n, ServerLink serverLink) {
            if (this.serverLinksBuilder_ == null) {
                if (serverLink == null) {
                    throw new NullPointerException();
                }
                this.ensureServerLinksIsMutable();
                this.serverLinks_.add(n, serverLink);
                this.onChanged();
            } else {
                this.serverLinksBuilder_.addMessage(n, serverLink);
            }
            return this;
        }

        public Builder addServerLinks(ServerLink.Builder builder) {
            if (this.serverLinksBuilder_ == null) {
                this.ensureServerLinksIsMutable();
                this.serverLinks_.add(builder.build());
                this.onChanged();
            } else {
                this.serverLinksBuilder_.addMessage(builder.build());
            }
            return this;
        }

        public Builder addServerLinks(int n, ServerLink.Builder builder) {
            if (this.serverLinksBuilder_ == null) {
                this.ensureServerLinksIsMutable();
                this.serverLinks_.add(n, builder.build());
                this.onChanged();
            } else {
                this.serverLinksBuilder_.addMessage(n, builder.build());
            }
            return this;
        }

        public Builder addAllServerLinks(Iterable<? extends ServerLink> iterable) {
            if (this.serverLinksBuilder_ == null) {
                this.ensureServerLinksIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.serverLinks_);
                this.onChanged();
            } else {
                this.serverLinksBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearServerLinks() {
            if (this.serverLinksBuilder_ == null) {
                this.serverLinks_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.serverLinksBuilder_.clear();
            }
            return this;
        }

        public Builder removeServerLinks(int n) {
            if (this.serverLinksBuilder_ == null) {
                this.ensureServerLinksIsMutable();
                this.serverLinks_.remove(n);
                this.onChanged();
            } else {
                this.serverLinksBuilder_.remove(n);
            }
            return this;
        }

        public ServerLink.Builder getServerLinksBuilder(int n) {
            return this.getServerLinksFieldBuilder().getBuilder(n);
        }

        @Override
        public ServerLinkOrBuilder getServerLinksOrBuilder(int n) {
            if (this.serverLinksBuilder_ == null) {
                return this.serverLinks_.get(n);
            }
            return this.serverLinksBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends ServerLinkOrBuilder> getServerLinksOrBuilderList() {
            if (this.serverLinksBuilder_ != null) {
                return this.serverLinksBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.serverLinks_);
        }

        public ServerLink.Builder addServerLinksBuilder() {
            return this.getServerLinksFieldBuilder().addBuilder(ServerLink.getDefaultInstance());
        }

        public ServerLink.Builder addServerLinksBuilder(int n) {
            return this.getServerLinksFieldBuilder().addBuilder(n, ServerLink.getDefaultInstance());
        }

        public List<ServerLink.Builder> getServerLinksBuilderList() {
            return this.getServerLinksFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<ServerLink, ServerLink.Builder, ServerLinkOrBuilder> getServerLinksFieldBuilder() {
            if (this.serverLinksBuilder_ == null) {
                this.serverLinksBuilder_ = new RepeatedFieldBuilderV3(this.serverLinks_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.serverLinks_ = null;
            }
            return this.serverLinksBuilder_;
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

