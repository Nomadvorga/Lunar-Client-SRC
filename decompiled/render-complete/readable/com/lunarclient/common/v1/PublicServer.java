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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.LocationProto;
import com.lunarclient.common.v1.PublicServerColors;
import com.lunarclient.common.v1.PublicServerColorsOrBuilder;
import com.lunarclient.common.v1.PublicServerOrBuilder;
import com.lunarclient.common.v1.PublicServerVersions;
import com.lunarclient.common.v1.PublicServerVersionsOrBuilder;
import com.lunarclient.common.v1.ServerRichStatus;
import com.lunarclient.common.v1.ServerRichStatusOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PublicServer
extends GeneratedMessageV3
implements PublicServerOrBuilder {
    final static private long serialVersionUID = 0L;
    private int bitField0_;
    public final static int SERVER_MAPPINGS_ID_FIELD_NUMBER = 1;
    private volatile Object serverMappingsId_ = "";
    public final static int NAME_FIELD_NUMBER = 2;
    private volatile Object name_ = "";
    public final static int LOGO_URL_FIELD_NUMBER = 8;
    private volatile Object logoUrl_ = "";
    public final static int PRIMARY_ADDRESS_FIELD_NUMBER = 3;
    private volatile Object primaryAddress_ = "";
    public final static int COLORS_FIELD_NUMBER = 4;
    private PublicServerColors colors_;
    public final static int VERSIONS_FIELD_NUMBER = 5;
    private PublicServerVersions versions_;
    public final static int SUPPORTS_DISCORD_RICH_PRESENCE_FIELD_NUMBER = 6;
    private boolean supportsDiscordRichPresence_ = false;
    public final static int RICH_STATUS_FIELD_NUMBER = 7;
    private ServerRichStatus richStatus_;
    private byte memoizedIsInitialized = -1;
    final static private PublicServer DEFAULT_INSTANCE = new PublicServer();
    final static private Parser<PublicServer> PARSER = new AbstractParser<PublicServer>(){

        @Override
        public PublicServer com_lunarclient_common_v1_PublicServer_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PublicServer.newBuilder();
            try {
                builder.com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_PublicServer_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_PublicServer_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_PublicServer_buildPartial());
            }
            return builder.com_lunarclient_common_v1_PublicServer_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServer_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private PublicServer(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PublicServer() {
        super();
        this.serverMappingsId_ = "";
        this.name_ = "";
        this.logoUrl_ = "";
        this.primaryAddress_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PublicServer();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return LocationProto.internal_static_lunarclient_common_v1_PublicServer_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return LocationProto.internal_static_lunarclient_common_v1_PublicServer_fieldAccessorTable.ensureFieldAccessorsInitialized(PublicServer.class, Builder.class);
    }

    @Override
    public String getServerMappingsId() {
        Object object = this.serverMappingsId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.serverMappingsId_ = string;
        return string;
    }

    @Override
    public ByteString getServerMappingsIdBytes() {
        Object object = this.serverMappingsId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.serverMappingsId_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getName() {
        Object object = this.name_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.name_ = string;
        return string;
    }

    @Override
    public ByteString getNameBytes() {
        Object object = this.name_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.name_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getLogoUrl() {
        Object object = this.logoUrl_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.logoUrl_ = string;
        return string;
    }

    @Override
    public ByteString getLogoUrlBytes() {
        Object object = this.logoUrl_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.logoUrl_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getPrimaryAddress() {
        Object object = this.primaryAddress_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.primaryAddress_ = string;
        return string;
    }

    @Override
    public ByteString getPrimaryAddressBytes() {
        Object object = this.primaryAddress_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.primaryAddress_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasColors() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public PublicServerColors getColors() {
        return this.colors_ == null ? PublicServerColors.getDefaultInstance() : this.colors_;
    }

    @Override
    public PublicServerColorsOrBuilder getColorsOrBuilder() {
        return this.colors_ == null ? PublicServerColors.getDefaultInstance() : this.colors_;
    }

    @Override
    public boolean hasVersions() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public PublicServerVersions getVersions() {
        return this.versions_ == null ? PublicServerVersions.getDefaultInstance() : this.versions_;
    }

    @Override
    public PublicServerVersionsOrBuilder getVersionsOrBuilder() {
        return this.versions_ == null ? PublicServerVersions.getDefaultInstance() : this.versions_;
    }

    @Override
    @Deprecated
    public boolean getSupportsDiscordRichPresence() {
        return this.supportsDiscordRichPresence_;
    }

    @Override
    public boolean hasRichStatus() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public ServerRichStatus getRichStatus() {
        return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
    }

    @Override
    public ServerRichStatusOrBuilder getRichStatusOrBuilder() {
        return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.serverMappingsId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.serverMappingsId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.primaryAddress_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.primaryAddress_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(4, this.getColors());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(5, this.getVersions());
        }
        if (this.supportsDiscordRichPresence_) {
            codedOutputStream.writeBool(6, this.supportsDiscordRichPresence_);
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(7, this.getRichStatus());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.logoUrl_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 8, this.logoUrl_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.serverMappingsId_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.serverMappingsId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.name_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.primaryAddress_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.primaryAddress_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getColors());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(5, this.getVersions());
        }
        if (this.supportsDiscordRichPresence_) {
            n += CodedOutputStream.computeBoolSize(6, this.supportsDiscordRichPresence_);
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(7, this.getRichStatus());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.logoUrl_)) {
            n += GeneratedMessageV3.computeStringSize(8, this.logoUrl_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PublicServer)) {
            return super.equals(object);
        }
        PublicServer publicServer = (PublicServer)object;
        if (!this.getServerMappingsId().equals(publicServer.getServerMappingsId())) {
            return false;
        }
        if (!this.getName().equals(publicServer.getName())) {
            return false;
        }
        if (!this.getLogoUrl().equals(publicServer.getLogoUrl())) {
            return false;
        }
        if (!this.getPrimaryAddress().equals(publicServer.getPrimaryAddress())) {
            return false;
        }
        if (this.hasColors() != publicServer.hasColors()) {
            return false;
        }
        if (this.hasColors() && !this.getColors().equals(publicServer.getColors())) {
            return false;
        }
        if (this.hasVersions() != publicServer.hasVersions()) {
            return false;
        }
        if (this.hasVersions() && !this.getVersions().equals(publicServer.getVersions())) {
            return false;
        }
        if (this.getSupportsDiscordRichPresence() != publicServer.getSupportsDiscordRichPresence()) {
            return false;
        }
        if (this.hasRichStatus() != publicServer.hasRichStatus()) {
            return false;
        }
        if (this.hasRichStatus() && !this.getRichStatus().equals(publicServer.getRichStatus())) {
            return false;
        }
        return this.getUnknownFields().equals(publicServer.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PublicServer.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getServerMappingsId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getName().hashCode();
        n = 37 * n + 8;
        n = 53 * n + this.getLogoUrl().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getPrimaryAddress().hashCode();
        if (this.hasColors()) {
            n = 37 * n + 4;
            n = 53 * n + this.getColors().hashCode();
        }
        if (this.hasVersions()) {
            n = 37 * n + 5;
            n = 53 * n + this.getVersions().hashCode();
        }
        n = 37 * n + 6;
        n = 53 * n + Internal.hashBoolean(this.getSupportsDiscordRichPresence());
        if (this.hasRichStatus()) {
            n = 37 * n + 7;
            n = 53 * n + this.getRichStatus().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PublicServer parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PublicServer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PublicServer parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PublicServer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PublicServer parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PublicServer parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PublicServer parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PublicServer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PublicServer parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PublicServer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PublicServer parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PublicServer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_PublicServer$Builder_newBuilderForType() {
        return PublicServer.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_PublicServer$Builder_toBuilder();
    }

    public static Builder newBuilder(PublicServer publicServer) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_PublicServer$Builder_toBuilder().mergeFrom(publicServer);
    }

    @Override
    public Builder com_lunarclient_common_v1_PublicServer$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_PublicServer$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PublicServer getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PublicServer> parser() {
        return PARSER;
    }

    public Parser<PublicServer> getParserForType() {
        return PARSER;
    }

    @Override
    public PublicServer com_lunarclient_common_v1_PublicServer_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_PublicServer$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_PublicServer$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_PublicServer$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_PublicServer$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_PublicServer$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_PublicServer_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_PublicServer_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PublicServerOrBuilder {
        private int bitField0_;
        private Object serverMappingsId_ = "";
        private Object name_ = "";
        private Object logoUrl_ = "";
        private Object primaryAddress_ = "";
        private PublicServerColors colors_;
        private SingleFieldBuilderV3<PublicServerColors, PublicServerColors.Builder, PublicServerColorsOrBuilder> colorsBuilder_;
        private PublicServerVersions versions_;
        private SingleFieldBuilderV3<PublicServerVersions, PublicServerVersions.Builder, PublicServerVersionsOrBuilder> versionsBuilder_;
        private boolean supportsDiscordRichPresence_;
        private ServerRichStatus richStatus_;
        private SingleFieldBuilderV3<ServerRichStatus, ServerRichStatus.Builder, ServerRichStatusOrBuilder> richStatusBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServer_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServer_fieldAccessorTable.ensureFieldAccessorsInitialized(PublicServer.class, Builder.class);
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
                this.getColorsFieldBuilder();
                this.getVersionsFieldBuilder();
                this.getRichStatusFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.serverMappingsId_ = "";
            this.name_ = "";
            this.logoUrl_ = "";
            this.primaryAddress_ = "";
            this.colors_ = null;
            if (this.colorsBuilder_ != null) {
                this.colorsBuilder_.dispose();
                this.colorsBuilder_ = null;
            }
            this.versions_ = null;
            if (this.versionsBuilder_ != null) {
                this.versionsBuilder_.dispose();
                this.versionsBuilder_ = null;
            }
            this.supportsDiscordRichPresence_ = false;
            this.richStatus_ = null;
            if (this.richStatusBuilder_ != null) {
                this.richStatusBuilder_.dispose();
                this.richStatusBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServer_descriptor;
        }

        @Override
        public PublicServer com_lunarclient_common_v1_PublicServer_getDefaultInstanceForType() {
            return PublicServer.getDefaultInstance();
        }

        @Override
        public PublicServer com_lunarclient_common_v1_PublicServer_build() {
            PublicServer publicServer = this.com_lunarclient_common_v1_PublicServer_buildPartial();
            if (!publicServer.isInitialized()) {
                throw Builder.newUninitializedMessageException(publicServer);
            }
            return publicServer;
        }

        @Override
        public PublicServer com_lunarclient_common_v1_PublicServer_buildPartial() {
            PublicServer publicServer = new PublicServer(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(publicServer);
            }
            this.onBuilt();
            return publicServer;
        }

        private void buildPartial0(PublicServer publicServer) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                publicServer.serverMappingsId_ = this.serverMappingsId_;
            }
            if ((n & 2) != 0) {
                publicServer.name_ = this.name_;
            }
            if ((n & 4) != 0) {
                publicServer.logoUrl_ = this.logoUrl_;
            }
            if ((n & 8) != 0) {
                publicServer.primaryAddress_ = this.primaryAddress_;
            }
            int n2 = 0;
            if ((n & 0x10) != 0) {
                publicServer.colors_ = this.colorsBuilder_ == null ? this.colors_ : this.colorsBuilder_.build();
                n2 |= 1;
            }
            if ((n & 0x20) != 0) {
                publicServer.versions_ = this.versionsBuilder_ == null ? this.versions_ : this.versionsBuilder_.build();
                n2 |= 2;
            }
            if ((n & 0x40) != 0) {
                publicServer.supportsDiscordRichPresence_ = this.supportsDiscordRichPresence_;
            }
            if ((n & 0x80) != 0) {
                publicServer.richStatus_ = this.richStatusBuilder_ == null ? this.richStatus_ : this.richStatusBuilder_.build();
                n2 |= 4;
            }
            PublicServer publicServer2 = publicServer;
            publicServer2.bitField0_ = publicServer2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(Message message) {
            if (message instanceof PublicServer) {
                return this.mergeFrom((PublicServer)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PublicServer publicServer) {
            if (publicServer == PublicServer.getDefaultInstance()) {
                return this;
            }
            if (!publicServer.getServerMappingsId().isEmpty()) {
                this.serverMappingsId_ = publicServer.serverMappingsId_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!publicServer.getName().isEmpty()) {
                this.name_ = publicServer.name_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (!publicServer.getLogoUrl().isEmpty()) {
                this.logoUrl_ = publicServer.logoUrl_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            if (!publicServer.getPrimaryAddress().isEmpty()) {
                this.primaryAddress_ = publicServer.primaryAddress_;
                this.bitField0_ |= 8;
                this.onChanged();
            }
            if (publicServer.hasColors()) {
                this.mergeColors(publicServer.getColors());
            }
            if (publicServer.hasVersions()) {
                this.mergeVersions(publicServer.getVersions());
            }
            if (publicServer.getSupportsDiscordRichPresence()) {
                this.setSupportsDiscordRichPresence(publicServer.getSupportsDiscordRichPresence());
            }
            if (publicServer.hasRichStatus()) {
                this.mergeRichStatus(publicServer.getRichStatus());
            }
            this.com_lunarclient_common_v1_PublicServer$Builder_mergeUnknownFields(publicServer.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block16: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block16;
                        }
                        case 10: {
                            this.serverMappingsId_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block16;
                        }
                        case 18: {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block16;
                        }
                        case 26: {
                            this.primaryAddress_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 8;
                            continue block16;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getColorsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x10;
                            continue block16;
                        }
                        case 42: {
                            codedInputStream.readMessage(this.getVersionsFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x20;
                            continue block16;
                        }
                        case 48: {
                            this.supportsDiscordRichPresence_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x40;
                            continue block16;
                        }
                        case 58: {
                            codedInputStream.readMessage(this.getRichStatusFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 0x80;
                            continue block16;
                        }
                        case 66: {
                            this.logoUrl_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
                            continue block16;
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
        public String getServerMappingsId() {
            Object object = this.serverMappingsId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.serverMappingsId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getServerMappingsIdBytes() {
            Object object = this.serverMappingsId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.serverMappingsId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setServerMappingsId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.serverMappingsId_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearServerMappingsId() {
            this.serverMappingsId_ = PublicServer.getDefaultInstance().getServerMappingsId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setServerMappingsIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PublicServer.checkByteStringIsUtf8(byteString);
            this.serverMappingsId_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public String getName() {
            Object object = this.name_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.name_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getNameBytes() {
            Object object = this.name_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.name_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.name_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearName() {
            this.name_ = PublicServer.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PublicServer.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public String getLogoUrl() {
            Object object = this.logoUrl_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.logoUrl_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getLogoUrlBytes() {
            Object object = this.logoUrl_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.logoUrl_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setLogoUrl(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.logoUrl_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearLogoUrl() {
            this.logoUrl_ = PublicServer.getDefaultInstance().getLogoUrl();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setLogoUrlBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PublicServer.checkByteStringIsUtf8(byteString);
            this.logoUrl_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public String getPrimaryAddress() {
            Object object = this.primaryAddress_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.primaryAddress_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getPrimaryAddressBytes() {
            Object object = this.primaryAddress_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.primaryAddress_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setPrimaryAddress(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.primaryAddress_ = string;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearPrimaryAddress() {
            this.primaryAddress_ = PublicServer.getDefaultInstance().getPrimaryAddress();
            this.bitField0_ &= 0xFFFFFFF7;
            this.onChanged();
            return this;
        }

        public Builder setPrimaryAddressBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PublicServer.checkByteStringIsUtf8(byteString);
            this.primaryAddress_ = byteString;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasColors() {
            return (this.bitField0_ & 0x10) != 0;
        }

        @Override
        public PublicServerColors getColors() {
            if (this.colorsBuilder_ == null) {
                return this.colors_ == null ? PublicServerColors.getDefaultInstance() : this.colors_;
            }
            return this.colorsBuilder_.getMessage();
        }

        public Builder setColors(PublicServerColors publicServerColors) {
            if (this.colorsBuilder_ == null) {
                if (publicServerColors == null) {
                    throw new NullPointerException();
                }
                this.colors_ = publicServerColors;
            } else {
                this.colorsBuilder_.setMessage(publicServerColors);
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder setColors(PublicServerColors.Builder builder) {
            if (this.colorsBuilder_ == null) {
                this.colors_ = builder.com_lunarclient_common_v1_PublicServerColors_build();
            } else {
                this.colorsBuilder_.setMessage(builder.com_lunarclient_common_v1_PublicServerColors_build());
            }
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder mergeColors(PublicServerColors publicServerColors) {
            if (this.colorsBuilder_ == null) {
                if ((this.bitField0_ & 0x10) != 0 && this.colors_ != null && this.colors_ != PublicServerColors.getDefaultInstance()) {
                    this.getColorsBuilder().mergeFrom(publicServerColors);
                } else {
                    this.colors_ = publicServerColors;
                }
            } else {
                this.colorsBuilder_.mergeFrom(publicServerColors);
            }
            if (this.colors_ != null) {
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            return this;
        }

        public Builder clearColors() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.colors_ = null;
            if (this.colorsBuilder_ != null) {
                this.colorsBuilder_.dispose();
                this.colorsBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PublicServerColors.Builder getColorsBuilder() {
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this.getColorsFieldBuilder().getBuilder();
        }

        @Override
        public PublicServerColorsOrBuilder getColorsOrBuilder() {
            if (this.colorsBuilder_ != null) {
                return this.colorsBuilder_.getMessageOrBuilder();
            }
            return this.colors_ == null ? PublicServerColors.getDefaultInstance() : this.colors_;
        }

        private SingleFieldBuilderV3<PublicServerColors, PublicServerColors.Builder, PublicServerColorsOrBuilder> getColorsFieldBuilder() {
            if (this.colorsBuilder_ == null) {
                this.colorsBuilder_ = new SingleFieldBuilderV3(this.getColors(), this.getParentForChildren(), this.isClean());
                this.colors_ = null;
            }
            return this.colorsBuilder_;
        }

        @Override
        public boolean hasVersions() {
            return (this.bitField0_ & 0x20) != 0;
        }

        @Override
        public PublicServerVersions getVersions() {
            if (this.versionsBuilder_ == null) {
                return this.versions_ == null ? PublicServerVersions.getDefaultInstance() : this.versions_;
            }
            return this.versionsBuilder_.getMessage();
        }

        public Builder setVersions(PublicServerVersions publicServerVersions) {
            if (this.versionsBuilder_ == null) {
                if (publicServerVersions == null) {
                    throw new NullPointerException();
                }
                this.versions_ = publicServerVersions;
            } else {
                this.versionsBuilder_.setMessage(publicServerVersions);
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder setVersions(PublicServerVersions.Builder builder) {
            if (this.versionsBuilder_ == null) {
                this.versions_ = builder.com_lunarclient_common_v1_PublicServerVersions_build();
            } else {
                this.versionsBuilder_.setMessage(builder.com_lunarclient_common_v1_PublicServerVersions_build());
            }
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder mergeVersions(PublicServerVersions publicServerVersions) {
            if (this.versionsBuilder_ == null) {
                if ((this.bitField0_ & 0x20) != 0 && this.versions_ != null && this.versions_ != PublicServerVersions.getDefaultInstance()) {
                    this.getVersionsBuilder().mergeFrom(publicServerVersions);
                } else {
                    this.versions_ = publicServerVersions;
                }
            } else {
                this.versionsBuilder_.mergeFrom(publicServerVersions);
            }
            if (this.versions_ != null) {
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            return this;
        }

        public Builder clearVersions() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.versions_ = null;
            if (this.versionsBuilder_ != null) {
                this.versionsBuilder_.dispose();
                this.versionsBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public PublicServerVersions.Builder getVersionsBuilder() {
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this.getVersionsFieldBuilder().getBuilder();
        }

        @Override
        public PublicServerVersionsOrBuilder getVersionsOrBuilder() {
            if (this.versionsBuilder_ != null) {
                return this.versionsBuilder_.getMessageOrBuilder();
            }
            return this.versions_ == null ? PublicServerVersions.getDefaultInstance() : this.versions_;
        }

        private SingleFieldBuilderV3<PublicServerVersions, PublicServerVersions.Builder, PublicServerVersionsOrBuilder> getVersionsFieldBuilder() {
            if (this.versionsBuilder_ == null) {
                this.versionsBuilder_ = new SingleFieldBuilderV3(this.getVersions(), this.getParentForChildren(), this.isClean());
                this.versions_ = null;
            }
            return this.versionsBuilder_;
        }

        @Override
        @Deprecated
        public boolean getSupportsDiscordRichPresence() {
            return this.supportsDiscordRichPresence_;
        }

        @Deprecated
        public Builder setSupportsDiscordRichPresence(boolean bl) {
            this.supportsDiscordRichPresence_ = bl;
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder clearSupportsDiscordRichPresence() {
            this.bitField0_ &= 0xFFFFFFBF;
            this.supportsDiscordRichPresence_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasRichStatus() {
            return (this.bitField0_ & 0x80) != 0;
        }

        @Override
        public ServerRichStatus getRichStatus() {
            if (this.richStatusBuilder_ == null) {
                return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
            }
            return this.richStatusBuilder_.getMessage();
        }

        public Builder setRichStatus(ServerRichStatus serverRichStatus) {
            if (this.richStatusBuilder_ == null) {
                if (serverRichStatus == null) {
                    throw new NullPointerException();
                }
                this.richStatus_ = serverRichStatus;
            } else {
                this.richStatusBuilder_.setMessage(serverRichStatus);
            }
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder setRichStatus(ServerRichStatus.Builder builder) {
            if (this.richStatusBuilder_ == null) {
                this.richStatus_ = builder.com_lunarclient_common_v1_ServerRichStatus_build();
            } else {
                this.richStatusBuilder_.setMessage(builder.com_lunarclient_common_v1_ServerRichStatus_build());
            }
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this;
        }

        public Builder mergeRichStatus(ServerRichStatus serverRichStatus) {
            if (this.richStatusBuilder_ == null) {
                if ((this.bitField0_ & 0x80) != 0 && this.richStatus_ != null && this.richStatus_ != ServerRichStatus.getDefaultInstance()) {
                    this.getRichStatusBuilder().mergeFrom(serverRichStatus);
                } else {
                    this.richStatus_ = serverRichStatus;
                }
            } else {
                this.richStatusBuilder_.mergeFrom(serverRichStatus);
            }
            if (this.richStatus_ != null) {
                this.bitField0_ |= 0x80;
                this.onChanged();
            }
            return this;
        }

        public Builder clearRichStatus() {
            this.bitField0_ &= 0xFFFFFF7F;
            this.richStatus_ = null;
            if (this.richStatusBuilder_ != null) {
                this.richStatusBuilder_.dispose();
                this.richStatusBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public ServerRichStatus.Builder getRichStatusBuilder() {
            this.bitField0_ |= 0x80;
            this.onChanged();
            return this.getRichStatusFieldBuilder().getBuilder();
        }

        @Override
        public ServerRichStatusOrBuilder getRichStatusOrBuilder() {
            if (this.richStatusBuilder_ != null) {
                return this.richStatusBuilder_.getMessageOrBuilder();
            }
            return this.richStatus_ == null ? ServerRichStatus.getDefaultInstance() : this.richStatus_;
        }

        private SingleFieldBuilderV3<ServerRichStatus, ServerRichStatus.Builder, ServerRichStatusOrBuilder> getRichStatusFieldBuilder() {
            if (this.richStatusBuilder_ == null) {
                this.richStatusBuilder_ = new SingleFieldBuilderV3(this.getRichStatus(), this.getParentForChildren(), this.isClean());
                this.richStatus_ = null;
            }
            return this.richStatusBuilder_;
        }

        @Override
        public final Builder com_lunarclient_common_v1_PublicServer$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_PublicServer$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_PublicServer_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_PublicServer_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_PublicServer_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_PublicServer_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_PublicServer_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_PublicServer_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_PublicServer$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_PublicServer$Builder_clone();
        }
    }
}

