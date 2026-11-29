/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.serverlink.v1;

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
import com.lunarclient.apollo.serverlink.v1.ServerLinkOrBuilder;
import com.lunarclient.apollo.serverlink.v1.ServerlinkProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ServerLink
extends GeneratedMessageV3
implements ServerLinkOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int ID_FIELD_NUMBER = 1;
    volatile private Object id_ = "";
    public static final int DISPLAY_NAME_ADVENTURE_JSON_LINES_FIELD_NUMBER = 2;
    volatile private Object displayNameAdventureJsonLines_ = "";
    public static final int URL_FIELD_NUMBER = 3;
    volatile private Object url_ = "";
    private byte memoizedIsInitialized = -1;
    private static final ServerLink DEFAULT_INSTANCE = new ServerLink();
    private static final Parser<ServerLink> PARSER = new AbstractParser<ServerLink>(){

        @Override
        public ServerLink com_lunarclient_apollo_serverlink_v1_ServerLink_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ServerLink.newBuilder();
            try {
                builder.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_serverlink_v1_ServerLink_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_serverlink_v1_ServerLink_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_serverlink_v1_ServerLink_buildPartial());
            }
            return builder.com_lunarclient_apollo_serverlink_v1_ServerLink_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private ServerLink(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ServerLink() {
        super();
        this.id_ = "";
        this.displayNameAdventureJsonLines_ = "";
        this.url_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ServerLink();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_ServerLink_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_ServerLink_fieldAccessorTable.ensureFieldAccessorsInitialized(ServerLink.class, Builder.class);
    }

    @Override
    public String getId() {
        Object object = this.id_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.id_ = string;
        return string;
    }

    @Override
    public ByteString getIdBytes() {
        Object object = this.id_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.id_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getDisplayNameAdventureJsonLines() {
        Object object = this.displayNameAdventureJsonLines_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.displayNameAdventureJsonLines_ = string;
        return string;
    }

    @Override
    public ByteString getDisplayNameAdventureJsonLinesBytes() {
        Object object = this.displayNameAdventureJsonLines_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.displayNameAdventureJsonLines_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getUrl() {
        Object object = this.url_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.url_ = string;
        return string;
    }

    @Override
    public ByteString getUrlBytes() {
        Object object = this.url_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.url_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.id_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayNameAdventureJsonLines_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.displayNameAdventureJsonLines_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.url_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.url_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.id_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.displayNameAdventureJsonLines_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.displayNameAdventureJsonLines_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.url_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.url_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ServerLink)) {
            return super.equals(object);
        }
        ServerLink serverLink = (ServerLink)object;
        if (!this.getId().equals(serverLink.getId())) {
            return false;
        }
        if (!this.getDisplayNameAdventureJsonLines().equals(serverLink.getDisplayNameAdventureJsonLines())) {
            return false;
        }
        if (!this.getUrl().equals(serverLink.getUrl())) {
            return false;
        }
        return this.getUnknownFields().equals(serverLink.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ServerLink.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getDisplayNameAdventureJsonLines().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getUrl().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ServerLink parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ServerLink parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ServerLink parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ServerLink parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ServerLink parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ServerLink parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ServerLink parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ServerLink parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServerLink parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ServerLink parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServerLink parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ServerLink parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_newBuilderForType() {
        return ServerLink.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_toBuilder();
    }

    public static Builder newBuilder(ServerLink serverLink) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_toBuilder().mergeFrom(serverLink);
    }

    @Override
    public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static ServerLink getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ServerLink> parser() {
        return PARSER;
    }

    public Parser<ServerLink> getParserForType() {
        return PARSER;
    }

    @Override
    public ServerLink com_lunarclient_apollo_serverlink_v1_ServerLink_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_serverlink_v1_ServerLink_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_serverlink_v1_ServerLink_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ServerLinkOrBuilder {
        private int bitField0_;
        private Object id_ = "";
        private Object displayNameAdventureJsonLines_ = "";
        private Object url_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_ServerLink_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_ServerLink_fieldAccessorTable.ensureFieldAccessorsInitialized(ServerLink.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = "";
            this.displayNameAdventureJsonLines_ = "";
            this.url_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_ServerLink_descriptor;
        }

        @Override
        public ServerLink com_lunarclient_apollo_serverlink_v1_ServerLink_getDefaultInstanceForType() {
            return ServerLink.getDefaultInstance();
        }

        @Override
        public ServerLink com_lunarclient_apollo_serverlink_v1_ServerLink_build() {
            ServerLink serverLink = this.com_lunarclient_apollo_serverlink_v1_ServerLink_buildPartial();
            if (!serverLink.isInitialized()) {
                throw Builder.newUninitializedMessageException(serverLink);
            }
            return serverLink;
        }

        @Override
        public ServerLink com_lunarclient_apollo_serverlink_v1_ServerLink_buildPartial() {
            ServerLink serverLink = new ServerLink(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(serverLink);
            }
            this.onBuilt();
            return serverLink;
        }

        private void buildPartial0(ServerLink serverLink) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                serverLink.id_ = this.id_;
            }
            if ((n & 2) != 0) {
                serverLink.displayNameAdventureJsonLines_ = this.displayNameAdventureJsonLines_;
            }
            if ((n & 4) != 0) {
                serverLink.url_ = this.url_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(Message message) {
            if (message instanceof ServerLink) {
                return this.mergeFrom((ServerLink)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ServerLink serverLink) {
            if (serverLink == ServerLink.getDefaultInstance()) {
                return this;
            }
            if (!serverLink.getId().isEmpty()) {
                this.id_ = serverLink.id_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!serverLink.getDisplayNameAdventureJsonLines().isEmpty()) {
                this.displayNameAdventureJsonLines_ = serverLink.displayNameAdventureJsonLines_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (!serverLink.getUrl().isEmpty()) {
                this.url_ = serverLink.url_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeUnknownFields(serverLink.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.id_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 18: {
                            this.displayNameAdventureJsonLines_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 26: {
                            this.url_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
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
        public String getId() {
            Object object = this.id_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.id_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getIdBytes() {
            Object object = this.id_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.id_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.id_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearId() {
            this.id_ = ServerLink.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerLink.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public String getDisplayNameAdventureJsonLines() {
            Object object = this.displayNameAdventureJsonLines_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.displayNameAdventureJsonLines_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getDisplayNameAdventureJsonLinesBytes() {
            Object object = this.displayNameAdventureJsonLines_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.displayNameAdventureJsonLines_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setDisplayNameAdventureJsonLines(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.displayNameAdventureJsonLines_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearDisplayNameAdventureJsonLines() {
            this.displayNameAdventureJsonLines_ = ServerLink.getDefaultInstance().getDisplayNameAdventureJsonLines();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setDisplayNameAdventureJsonLinesBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerLink.checkByteStringIsUtf8(byteString);
            this.displayNameAdventureJsonLines_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public String getUrl() {
            Object object = this.url_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.url_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getUrlBytes() {
            Object object = this.url_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.url_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setUrl(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.url_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearUrl() {
            this.url_ = ServerLink.getDefaultInstance().getUrl();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setUrlBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ServerLink.checkByteStringIsUtf8(byteString);
            this.url_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_ServerLink$Builder_clone();
        }
    }
}

