/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.configurable.v1;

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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.configurable.v1.ConfigurableSettings;
import com.lunarclient.apollo.configurable.v1.ConfigurableSettingsOrBuilder;
import com.lunarclient.apollo.configurable.v1.OverrideConfigurableSettingsMessageOrBuilder;
import com.lunarclient.apollo.configurable.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OverrideConfigurableSettingsMessage
extends GeneratedMessageV3
implements OverrideConfigurableSettingsMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int CONFIGURABLE_SETTINGS_FIELD_NUMBER = 1;
    private List<ConfigurableSettings> configurableSettings_;
    private byte memoizedIsInitialized = -1;
    private static final OverrideConfigurableSettingsMessage DEFAULT_INSTANCE = new OverrideConfigurableSettingsMessage();
    private static final Parser<OverrideConfigurableSettingsMessage> PARSER = new AbstractParser<OverrideConfigurableSettingsMessage>(){

        @Override
        public OverrideConfigurableSettingsMessage com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideConfigurableSettingsMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private OverrideConfigurableSettingsMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideConfigurableSettingsMessage() {
        super();
        this.configurableSettings_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideConfigurableSettingsMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideConfigurableSettingsMessage.class, Builder.class);
    }

    @Override
    public List<ConfigurableSettings> getConfigurableSettingsList() {
        return this.configurableSettings_;
    }

    @Override
    public List<? extends ConfigurableSettingsOrBuilder> getConfigurableSettingsOrBuilderList() {
        return this.configurableSettings_;
    }

    @Override
    public int getConfigurableSettingsCount() {
        return this.configurableSettings_.size();
    }

    @Override
    public ConfigurableSettings getConfigurableSettings(int n) {
        return this.configurableSettings_.get(n);
    }

    @Override
    public ConfigurableSettingsOrBuilder getConfigurableSettingsOrBuilder(int n) {
        return this.configurableSettings_.get(n);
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
        for (int i = 0; i < this.configurableSettings_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.configurableSettings_.get(i));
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
        for (int i = 0; i < this.configurableSettings_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.configurableSettings_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideConfigurableSettingsMessage)) {
            return super.equals(object);
        }
        OverrideConfigurableSettingsMessage overrideConfigurableSettingsMessage = (OverrideConfigurableSettingsMessage)object;
        if (!this.getConfigurableSettingsList().equals(overrideConfigurableSettingsMessage.getConfigurableSettingsList())) {
            return false;
        }
        return this.getUnknownFields().equals(overrideConfigurableSettingsMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideConfigurableSettingsMessage.getDescriptor().hashCode();
        if (this.getConfigurableSettingsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getConfigurableSettingsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideConfigurableSettingsMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideConfigurableSettingsMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideConfigurableSettingsMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideConfigurableSettingsMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_newBuilderForType() {
        return OverrideConfigurableSettingsMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(OverrideConfigurableSettingsMessage overrideConfigurableSettingsMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_toBuilder().mergeFrom(overrideConfigurableSettingsMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static OverrideConfigurableSettingsMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideConfigurableSettingsMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideConfigurableSettingsMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideConfigurableSettingsMessage com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideConfigurableSettingsMessageOrBuilder {
        private int bitField0_;
        private List<ConfigurableSettings> configurableSettings_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<ConfigurableSettings, ConfigurableSettings.Builder, ConfigurableSettingsOrBuilder> configurableSettingsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideConfigurableSettingsMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.configurableSettingsBuilder_ == null) {
                this.configurableSettings_ = Collections.emptyList();
            } else {
                this.configurableSettings_ = null;
                this.configurableSettingsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_descriptor;
        }

        @Override
        public OverrideConfigurableSettingsMessage com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_getDefaultInstanceForType() {
            return OverrideConfigurableSettingsMessage.getDefaultInstance();
        }

        @Override
        public OverrideConfigurableSettingsMessage com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_build() {
            OverrideConfigurableSettingsMessage overrideConfigurableSettingsMessage = this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_buildPartial();
            if (!overrideConfigurableSettingsMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideConfigurableSettingsMessage);
            }
            return overrideConfigurableSettingsMessage;
        }

        @Override
        public OverrideConfigurableSettingsMessage com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_buildPartial() {
            OverrideConfigurableSettingsMessage overrideConfigurableSettingsMessage = new OverrideConfigurableSettingsMessage(this);
            this.buildPartialRepeatedFields(overrideConfigurableSettingsMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideConfigurableSettingsMessage);
            }
            this.onBuilt();
            return overrideConfigurableSettingsMessage;
        }

        private void buildPartialRepeatedFields(OverrideConfigurableSettingsMessage overrideConfigurableSettingsMessage) {
            if (this.configurableSettingsBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.configurableSettings_ = Collections.unmodifiableList(this.configurableSettings_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                overrideConfigurableSettingsMessage.configurableSettings_ = this.configurableSettings_;
            } else {
                overrideConfigurableSettingsMessage.configurableSettings_ = this.configurableSettingsBuilder_.build();
            }
        }

        private void buildPartial0(OverrideConfigurableSettingsMessage overrideConfigurableSettingsMessage) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(Message message) {
            if (message instanceof OverrideConfigurableSettingsMessage) {
                return this.mergeFrom((OverrideConfigurableSettingsMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideConfigurableSettingsMessage overrideConfigurableSettingsMessage) {
            if (overrideConfigurableSettingsMessage == OverrideConfigurableSettingsMessage.getDefaultInstance()) {
                return this;
            }
            if (this.configurableSettingsBuilder_ == null) {
                if (!overrideConfigurableSettingsMessage.configurableSettings_.isEmpty()) {
                    if (this.configurableSettings_.isEmpty()) {
                        this.configurableSettings_ = overrideConfigurableSettingsMessage.configurableSettings_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureConfigurableSettingsIsMutable();
                        this.configurableSettings_.addAll(overrideConfigurableSettingsMessage.configurableSettings_);
                    }
                    this.onChanged();
                }
            } else if (!overrideConfigurableSettingsMessage.configurableSettings_.isEmpty()) {
                if (this.configurableSettingsBuilder_.isEmpty()) {
                    this.configurableSettingsBuilder_.dispose();
                    this.configurableSettingsBuilder_ = null;
                    this.configurableSettings_ = overrideConfigurableSettingsMessage.configurableSettings_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.configurableSettingsBuilder_ = alwaysUseFieldBuilders ? this.getConfigurableSettingsFieldBuilder() : null;
                } else {
                    this.configurableSettingsBuilder_.addAllMessages(overrideConfigurableSettingsMessage.configurableSettings_);
                }
            }
            this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeUnknownFields(overrideConfigurableSettingsMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            ConfigurableSettings configurableSettings = codedInputStream.readMessage(ConfigurableSettings.parser(), extensionRegistryLite);
                            if (this.configurableSettingsBuilder_ == null) {
                                this.ensureConfigurableSettingsIsMutable();
                                this.configurableSettings_.add(configurableSettings);
                                continue block9;
                            }
                            this.configurableSettingsBuilder_.addMessage(configurableSettings);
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

        private void ensureConfigurableSettingsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.configurableSettings_ = new ArrayList<ConfigurableSettings>(this.configurableSettings_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<ConfigurableSettings> getConfigurableSettingsList() {
            if (this.configurableSettingsBuilder_ == null) {
                return Collections.unmodifiableList(this.configurableSettings_);
            }
            return this.configurableSettingsBuilder_.getMessageList();
        }

        @Override
        public int getConfigurableSettingsCount() {
            if (this.configurableSettingsBuilder_ == null) {
                return this.configurableSettings_.size();
            }
            return this.configurableSettingsBuilder_.getCount();
        }

        @Override
        public ConfigurableSettings getConfigurableSettings(int n) {
            if (this.configurableSettingsBuilder_ == null) {
                return this.configurableSettings_.get(n);
            }
            return this.configurableSettingsBuilder_.getMessage(n);
        }

        public Builder setConfigurableSettings(int n, ConfigurableSettings configurableSettings) {
            if (this.configurableSettingsBuilder_ == null) {
                if (configurableSettings == null) {
                    throw new NullPointerException();
                }
                this.ensureConfigurableSettingsIsMutable();
                this.configurableSettings_.set(n, configurableSettings);
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.setMessage(n, configurableSettings);
            }
            return this;
        }

        public Builder setConfigurableSettings(int n, ConfigurableSettings.Builder builder) {
            if (this.configurableSettingsBuilder_ == null) {
                this.ensureConfigurableSettingsIsMutable();
                this.configurableSettings_.set(n, builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build());
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.setMessage(n, builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build());
            }
            return this;
        }

        public Builder addConfigurableSettings(ConfigurableSettings configurableSettings) {
            if (this.configurableSettingsBuilder_ == null) {
                if (configurableSettings == null) {
                    throw new NullPointerException();
                }
                this.ensureConfigurableSettingsIsMutable();
                this.configurableSettings_.add(configurableSettings);
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.addMessage(configurableSettings);
            }
            return this;
        }

        public Builder addConfigurableSettings(int n, ConfigurableSettings configurableSettings) {
            if (this.configurableSettingsBuilder_ == null) {
                if (configurableSettings == null) {
                    throw new NullPointerException();
                }
                this.ensureConfigurableSettingsIsMutable();
                this.configurableSettings_.add(n, configurableSettings);
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.addMessage(n, configurableSettings);
            }
            return this;
        }

        public Builder addConfigurableSettings(ConfigurableSettings.Builder builder) {
            if (this.configurableSettingsBuilder_ == null) {
                this.ensureConfigurableSettingsIsMutable();
                this.configurableSettings_.add(builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build());
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.addMessage(builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build());
            }
            return this;
        }

        public Builder addConfigurableSettings(int n, ConfigurableSettings.Builder builder) {
            if (this.configurableSettingsBuilder_ == null) {
                this.ensureConfigurableSettingsIsMutable();
                this.configurableSettings_.add(n, builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build());
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.addMessage(n, builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build());
            }
            return this;
        }

        public Builder addAllConfigurableSettings(Iterable<? extends ConfigurableSettings> iterable) {
            if (this.configurableSettingsBuilder_ == null) {
                this.ensureConfigurableSettingsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.configurableSettings_);
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearConfigurableSettings() {
            if (this.configurableSettingsBuilder_ == null) {
                this.configurableSettings_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.clear();
            }
            return this;
        }

        public Builder removeConfigurableSettings(int n) {
            if (this.configurableSettingsBuilder_ == null) {
                this.ensureConfigurableSettingsIsMutable();
                this.configurableSettings_.remove(n);
                this.onChanged();
            } else {
                this.configurableSettingsBuilder_.remove(n);
            }
            return this;
        }

        public ConfigurableSettings.Builder getConfigurableSettingsBuilder(int n) {
            return this.getConfigurableSettingsFieldBuilder().getBuilder(n);
        }

        @Override
        public ConfigurableSettingsOrBuilder getConfigurableSettingsOrBuilder(int n) {
            if (this.configurableSettingsBuilder_ == null) {
                return this.configurableSettings_.get(n);
            }
            return this.configurableSettingsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends ConfigurableSettingsOrBuilder> getConfigurableSettingsOrBuilderList() {
            if (this.configurableSettingsBuilder_ != null) {
                return this.configurableSettingsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.configurableSettings_);
        }

        public ConfigurableSettings.Builder addConfigurableSettingsBuilder() {
            return this.getConfigurableSettingsFieldBuilder().addBuilder(ConfigurableSettings.getDefaultInstance());
        }

        public ConfigurableSettings.Builder addConfigurableSettingsBuilder(int n) {
            return this.getConfigurableSettingsFieldBuilder().addBuilder(n, ConfigurableSettings.getDefaultInstance());
        }

        public List<ConfigurableSettings.Builder> getConfigurableSettingsBuilderList() {
            return this.getConfigurableSettingsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<ConfigurableSettings, ConfigurableSettings.Builder, ConfigurableSettingsOrBuilder> getConfigurableSettingsFieldBuilder() {
            if (this.configurableSettingsBuilder_ == null) {
                this.configurableSettingsBuilder_ = new RepeatedFieldBuilderV3(this.configurableSettings_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.configurableSettings_ = null;
            }
            return this.configurableSettingsBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage$Builder_clone();
        }
    }
}

