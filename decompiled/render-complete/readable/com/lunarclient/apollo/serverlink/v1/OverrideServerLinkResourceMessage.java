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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.ResourceLocationIcon;
import com.lunarclient.apollo.common.v1.ResourceLocationIconOrBuilder;
import com.lunarclient.apollo.serverlink.v1.OverrideServerLinkResourceMessageOrBuilder;
import com.lunarclient.apollo.serverlink.v1.ServerlinkProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OverrideServerLinkResourceMessage
extends GeneratedMessageV3
implements OverrideServerLinkResourceMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ICON_FIELD_NUMBER = 1;
    private ResourceLocationIcon icon_;
    private byte memoizedIsInitialized = -1;
    private static final OverrideServerLinkResourceMessage DEFAULT_INSTANCE = new OverrideServerLinkResourceMessage();
    private static final Parser<OverrideServerLinkResourceMessage> PARSER = new AbstractParser<OverrideServerLinkResourceMessage>(){

        @Override
        public OverrideServerLinkResourceMessage com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideServerLinkResourceMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OverrideServerLinkResourceMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideServerLinkResourceMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideServerLinkResourceMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideServerLinkResourceMessage.class, Builder.class);
    }

    @Override
    public boolean hasIcon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public ResourceLocationIcon getIcon() {
        return this.icon_ == null ? ResourceLocationIcon.getDefaultInstance() : this.icon_;
    }

    @Override
    public ResourceLocationIconOrBuilder getIconOrBuilder() {
        return this.icon_ == null ? ResourceLocationIcon.getDefaultInstance() : this.icon_;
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
            codedOutputStream.writeMessage(1, this.getIcon());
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
            n += CodedOutputStream.computeMessageSize(1, this.getIcon());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideServerLinkResourceMessage)) {
            return super.equals(object);
        }
        OverrideServerLinkResourceMessage overrideServerLinkResourceMessage = (OverrideServerLinkResourceMessage)object;
        if (this.hasIcon() != overrideServerLinkResourceMessage.hasIcon()) {
            return false;
        }
        if (this.hasIcon() && !this.getIcon().equals(overrideServerLinkResourceMessage.getIcon())) {
            return false;
        }
        return this.getUnknownFields().equals(overrideServerLinkResourceMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideServerLinkResourceMessage.getDescriptor().hashCode();
        if (this.hasIcon()) {
            n = 37 * n + 1;
            n = 53 * n + this.getIcon().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideServerLinkResourceMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideServerLinkResourceMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideServerLinkResourceMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideServerLinkResourceMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideServerLinkResourceMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideServerLinkResourceMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideServerLinkResourceMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideServerLinkResourceMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideServerLinkResourceMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideServerLinkResourceMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideServerLinkResourceMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideServerLinkResourceMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_newBuilderForType() {
        return OverrideServerLinkResourceMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OverrideServerLinkResourceMessage overrideServerLinkResourceMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_toBuilder().mergeFrom(overrideServerLinkResourceMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OverrideServerLinkResourceMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideServerLinkResourceMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideServerLinkResourceMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideServerLinkResourceMessage com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideServerLinkResourceMessageOrBuilder {
        private int bitField0_;
        private ResourceLocationIcon icon_;
        private SingleFieldBuilderV3<ResourceLocationIcon, ResourceLocationIcon.Builder, ResourceLocationIconOrBuilder> iconBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideServerLinkResourceMessage.class, Builder.class);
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
                this.getIconFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return ServerlinkProto.internal_static_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_descriptor;
        }

        @Override
        public OverrideServerLinkResourceMessage com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_getDefaultInstanceForType() {
            return OverrideServerLinkResourceMessage.getDefaultInstance();
        }

        @Override
        public OverrideServerLinkResourceMessage com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_build() {
            OverrideServerLinkResourceMessage overrideServerLinkResourceMessage = this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_buildPartial();
            if (!overrideServerLinkResourceMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideServerLinkResourceMessage);
            }
            return overrideServerLinkResourceMessage;
        }

        @Override
        public OverrideServerLinkResourceMessage com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_buildPartial() {
            OverrideServerLinkResourceMessage overrideServerLinkResourceMessage = new OverrideServerLinkResourceMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideServerLinkResourceMessage);
            }
            this.onBuilt();
            return overrideServerLinkResourceMessage;
        }

        private void buildPartial0(OverrideServerLinkResourceMessage overrideServerLinkResourceMessage) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                overrideServerLinkResourceMessage.icon_ = this.iconBuilder_ == null ? this.icon_ : this.iconBuilder_.build();
                n2 |= 1;
            }
            OverrideServerLinkResourceMessage overrideServerLinkResourceMessage2 = overrideServerLinkResourceMessage;
            overrideServerLinkResourceMessage2.bitField0_ = overrideServerLinkResourceMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OverrideServerLinkResourceMessage) {
                return this.mergeFrom((OverrideServerLinkResourceMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideServerLinkResourceMessage overrideServerLinkResourceMessage) {
            if (overrideServerLinkResourceMessage == OverrideServerLinkResourceMessage.getDefaultInstance()) {
                return this;
            }
            if (overrideServerLinkResourceMessage.hasIcon()) {
                this.mergeIcon(overrideServerLinkResourceMessage.getIcon());
            }
            this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeUnknownFields(overrideServerLinkResourceMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getIconFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasIcon() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public ResourceLocationIcon getIcon() {
            if (this.iconBuilder_ == null) {
                return this.icon_ == null ? ResourceLocationIcon.getDefaultInstance() : this.icon_;
            }
            return this.iconBuilder_.getMessage();
        }

        public Builder setIcon(ResourceLocationIcon resourceLocationIcon) {
            if (this.iconBuilder_ == null) {
                if (resourceLocationIcon == null) {
                    throw new NullPointerException();
                }
                this.icon_ = resourceLocationIcon;
            } else {
                this.iconBuilder_.setMessage(resourceLocationIcon);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setIcon(ResourceLocationIcon.Builder builder) {
            if (this.iconBuilder_ == null) {
                this.icon_ = builder.com_lunarclient_apollo_common_v1_ResourceLocationIcon_build();
            } else {
                this.iconBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_ResourceLocationIcon_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeIcon(ResourceLocationIcon resourceLocationIcon) {
            if (this.iconBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.icon_ != null && this.icon_ != ResourceLocationIcon.getDefaultInstance()) {
                    this.getIconBuilder().mergeFrom(resourceLocationIcon);
                } else {
                    this.icon_ = resourceLocationIcon;
                }
            } else {
                this.iconBuilder_.mergeFrom(resourceLocationIcon);
            }
            if (this.icon_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearIcon() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public ResourceLocationIcon.Builder getIconBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getIconFieldBuilder().getBuilder();
        }

        @Override
        public ResourceLocationIconOrBuilder getIconOrBuilder() {
            if (this.iconBuilder_ != null) {
                return this.iconBuilder_.getMessageOrBuilder();
            }
            return this.icon_ == null ? ResourceLocationIcon.getDefaultInstance() : this.icon_;
        }

        private SingleFieldBuilderV3<ResourceLocationIcon, ResourceLocationIcon.Builder, ResourceLocationIconOrBuilder> getIconFieldBuilder() {
            if (this.iconBuilder_ == null) {
                this.iconBuilder_ = new SingleFieldBuilderV3(this.getIcon(), this.getParentForChildren(), this.isClean());
                this.icon_ = null;
            }
            return this.iconBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_serverlink_v1_OverrideServerLinkResourceMessage$Builder_clone();
        }
    }
}

