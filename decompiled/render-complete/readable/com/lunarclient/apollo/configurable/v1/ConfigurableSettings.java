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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.MapFieldBuilder;
import com.google.protobuf.MapFieldReflectionAccessor;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.Value;
import com.google.protobuf.ValueOrBuilder;
import com.google.protobuf.WireFormat;
import com.lunarclient.apollo.configurable.v1.ConfigurableSettingsOrBuilder;
import com.lunarclient.apollo.configurable.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Map;

public final class ConfigurableSettings
extends GeneratedMessageV3
implements ConfigurableSettingsOrBuilder {
    private static final long serialVersionUID = 0L;
    private int targetCase_ = 0;
    private Object target_;
    public static final int LUNAR_CLIENT_MOD_FIELD_NUMBER = 1;
    public static final int APOLLO_MODULE_FIELD_NUMBER = 2;
    public static final int ENABLE_FIELD_NUMBER = 3;
    private boolean enable_ = false;
    public static final int PROPERTIES_FIELD_NUMBER = 4;
    private MapField<String, Value> properties_;
    private byte memoizedIsInitialized = -1;
    private static final ConfigurableSettings DEFAULT_INSTANCE = new ConfigurableSettings();
    private static final Parser<ConfigurableSettings> PARSER = new AbstractParser<ConfigurableSettings>(){

        @Override
        public ConfigurableSettings com_lunarclient_apollo_configurable_v1_ConfigurableSettings_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ConfigurableSettings.newBuilder();
            try {
                builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_buildPartial());
            }
            return builder.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private ConfigurableSettings(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ConfigurableSettings() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ConfigurableSettings();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_ConfigurableSettings_descriptor;
    }

    @Override
    protected MapFieldReflectionAccessor internalGetMapFieldReflection(int n) {
        switch (n) {
            case 4: {
                return this.internalGetProperties();
            }
        }
        throw new RuntimeException("Invalid map field number: " + n);
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_ConfigurableSettings_fieldAccessorTable.ensureFieldAccessorsInitialized(ConfigurableSettings.class, Builder.class);
    }

    @Override
    public TargetCase getTargetCase() {
        return TargetCase.forNumber(this.targetCase_);
    }

    @Override
    public boolean hasLunarClientMod() {
        return this.targetCase_ == 1;
    }

    @Override
    public String getLunarClientMod() {
        Object object = "";
        if (this.targetCase_ == 1) {
            object = this.target_;
        }
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        if (this.targetCase_ == 1) {
            this.target_ = string;
        }
        return string;
    }

    @Override
    public ByteString getLunarClientModBytes() {
        Object object = "";
        if (this.targetCase_ == 1) {
            object = this.target_;
        }
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            if (this.targetCase_ == 1) {
                this.target_ = byteString;
            }
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasApolloModule() {
        return this.targetCase_ == 2;
    }

    @Override
    public String getApolloModule() {
        Object object = "";
        if (this.targetCase_ == 2) {
            object = this.target_;
        }
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        if (this.targetCase_ == 2) {
            this.target_ = string;
        }
        return string;
    }

    @Override
    public ByteString getApolloModuleBytes() {
        Object object = "";
        if (this.targetCase_ == 2) {
            object = this.target_;
        }
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            if (this.targetCase_ == 2) {
                this.target_ = byteString;
            }
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean getEnable() {
        return this.enable_;
    }

    private MapField<String, Value> internalGetProperties() {
        if (this.properties_ == null) {
            return MapField.emptyMapField(PropertiesDefaultEntryHolder.defaultEntry);
        }
        return this.properties_;
    }

    @Override
    public int getPropertiesCount() {
        return this.internalGetProperties().getMap().size();
    }

    @Override
    public boolean containsProperties(String string) {
        if (string == null) {
            throw new NullPointerException("map key");
        }
        return this.internalGetProperties().getMap().containsKey(string);
    }

    @Override
    @Deprecated
    public Map<String, Value> getProperties() {
        return this.getPropertiesMap();
    }

    @Override
    public Map<String, Value> getPropertiesMap() {
        return this.internalGetProperties().getMap();
    }

    @Override
    public Value getPropertiesOrDefault(String string, Value value) {
        if (string == null) {
            throw new NullPointerException("map key");
        }
        Map<String, Value> map = this.internalGetProperties().getMap();
        return map.containsKey(string) ? map.get(string) : value;
    }

    @Override
    public Value getPropertiesOrThrow(String string) {
        if (string == null) {
            throw new NullPointerException("map key");
        }
        Map<String, Value> map = this.internalGetProperties().getMap();
        if (!map.containsKey(string)) {
            throw new IllegalArgumentException();
        }
        return map.get(string);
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
        if (this.targetCase_ == 1) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.target_);
        }
        if (this.targetCase_ == 2) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.target_);
        }
        if (this.enable_) {
            codedOutputStream.writeBool(3, this.enable_);
        }
        GeneratedMessageV3.serializeStringMapTo(codedOutputStream, this.internalGetProperties(), PropertiesDefaultEntryHolder.defaultEntry, 4);
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n = this.memoizedSize;
        if (n != -1) {
            return n;
        }
        n = 0;
        if (this.targetCase_ == 1) {
            n += GeneratedMessageV3.computeStringSize(1, this.target_);
        }
        if (this.targetCase_ == 2) {
            n += GeneratedMessageV3.computeStringSize(2, this.target_);
        }
        if (this.enable_) {
            n += CodedOutputStream.computeBoolSize(3, this.enable_);
        }
        for (Map.Entry<String, Value> entry : this.internalGetProperties().getMap().entrySet()) {
            Message message = ((MapEntry.Builder)PropertiesDefaultEntryHolder.defaultEntry.newBuilderForType()).setKey(entry.getKey()).setValue(entry.getValue()).build();
            n += CodedOutputStream.computeMessageSize(4, message);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ConfigurableSettings)) {
            return super.equals(object);
        }
        ConfigurableSettings configurableSettings = (ConfigurableSettings)object;
        if (this.getEnable() != configurableSettings.getEnable()) {
            return false;
        }
        if (!this.internalGetProperties().equals(configurableSettings.internalGetProperties())) {
            return false;
        }
        if (!this.getTargetCase().equals(configurableSettings.getTargetCase())) {
            return false;
        }
        switch (this.targetCase_) {
            case 1: {
                if (this.getLunarClientMod().equals(configurableSettings.getLunarClientMod())) break;
                return false;
            }
            case 2: {
                if (this.getApolloModule().equals(configurableSettings.getApolloModule())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(configurableSettings.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ConfigurableSettings.getDescriptor().hashCode();
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getEnable());
        if (!this.internalGetProperties().getMap().isEmpty()) {
            n = 37 * n + 4;
            n = 53 * n + this.internalGetProperties().hashCode();
        }
        switch (this.targetCase_) {
            case 1: {
                n = 37 * n + 1;
                n = 53 * n + this.getLunarClientMod().hashCode();
                break;
            }
            case 2: {
                n = 37 * n + 2;
                n = 53 * n + this.getApolloModule().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ConfigurableSettings parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ConfigurableSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ConfigurableSettings parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ConfigurableSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ConfigurableSettings parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ConfigurableSettings parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ConfigurableSettings parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ConfigurableSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ConfigurableSettings parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ConfigurableSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ConfigurableSettings parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ConfigurableSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_newBuilderForType() {
        return ConfigurableSettings.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_toBuilder();
    }

    public static Builder newBuilder(ConfigurableSettings configurableSettings) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_toBuilder().mergeFrom(configurableSettings);
    }

    @Override
    public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static ConfigurableSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ConfigurableSettings> parser() {
        return PARSER;
    }

    public Parser<ConfigurableSettings> getParserForType() {
        return PARSER;
    }

    @Override
    public ConfigurableSettings com_lunarclient_apollo_configurable_v1_ConfigurableSettings_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ConfigurableSettingsOrBuilder {
        private int targetCase_ = 0;
        private Object target_;
        private int bitField0_;
        private boolean enable_;
        private static final PropertiesConverter propertiesConverter = new PropertiesConverter();
        private MapFieldBuilder<String, ValueOrBuilder, Value, Value.Builder> properties_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_ConfigurableSettings_descriptor;
        }

        @Override
        protected MapFieldReflectionAccessor internalGetMapFieldReflection(int n) {
            switch (n) {
                case 4: {
                    return this.internalGetProperties();
                }
            }
            throw new RuntimeException("Invalid map field number: " + n);
        }

        @Override
        protected MapFieldReflectionAccessor internalGetMutableMapFieldReflection(int n) {
            switch (n) {
                case 4: {
                    return this.internalGetMutableProperties();
                }
            }
            throw new RuntimeException("Invalid map field number: " + n);
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_ConfigurableSettings_fieldAccessorTable.ensureFieldAccessorsInitialized(ConfigurableSettings.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.enable_ = false;
            this.internalGetMutableProperties().clear();
            this.targetCase_ = 0;
            this.target_ = null;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_configurable_v1_ConfigurableSettings_descriptor;
        }

        @Override
        public ConfigurableSettings com_lunarclient_apollo_configurable_v1_ConfigurableSettings_getDefaultInstanceForType() {
            return ConfigurableSettings.getDefaultInstance();
        }

        @Override
        public ConfigurableSettings com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build() {
            ConfigurableSettings configurableSettings = this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_buildPartial();
            if (!configurableSettings.isInitialized()) {
                throw Builder.newUninitializedMessageException(configurableSettings);
            }
            return configurableSettings;
        }

        @Override
        public ConfigurableSettings com_lunarclient_apollo_configurable_v1_ConfigurableSettings_buildPartial() {
            ConfigurableSettings configurableSettings = new ConfigurableSettings(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(configurableSettings);
            }
            this.buildPartialOneofs(configurableSettings);
            this.onBuilt();
            return configurableSettings;
        }

        private void buildPartial0(ConfigurableSettings configurableSettings) {
            int n = this.bitField0_;
            if ((n & 4) != 0) {
                configurableSettings.enable_ = this.enable_;
            }
            if ((n & 8) != 0) {
                configurableSettings.properties_ = this.internalGetProperties().build(PropertiesDefaultEntryHolder.defaultEntry);
            }
        }

        private void buildPartialOneofs(ConfigurableSettings configurableSettings) {
            configurableSettings.targetCase_ = this.targetCase_;
            configurableSettings.target_ = this.target_;
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(Message message) {
            if (message instanceof ConfigurableSettings) {
                return this.mergeFrom((ConfigurableSettings)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ConfigurableSettings configurableSettings) {
            if (configurableSettings == ConfigurableSettings.getDefaultInstance()) {
                return this;
            }
            if (configurableSettings.getEnable()) {
                this.setEnable(configurableSettings.getEnable());
            }
            this.internalGetMutableProperties().mergeFrom(configurableSettings.internalGetProperties());
            this.bitField0_ |= 8;
            switch (configurableSettings.getTargetCase()) {
                case LUNAR_CLIENT_MOD: {
                    this.targetCase_ = 1;
                    this.target_ = configurableSettings.target_;
                    this.onChanged();
                    break;
                }
                case APOLLO_MODULE: {
                    this.targetCase_ = 2;
                    this.target_ = configurableSettings.target_;
                    this.onChanged();
                    break;
                }
            }
            this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeUnknownFields(configurableSettings.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 10: {
                            Object object = codedInputStream.readStringRequireUtf8();
                            this.targetCase_ = 1;
                            this.target_ = object;
                            continue block12;
                        }
                        case 18: {
                            Object object = codedInputStream.readStringRequireUtf8();
                            this.targetCase_ = 2;
                            this.target_ = object;
                            continue block12;
                        }
                        case 24: {
                            this.enable_ = codedInputStream.readBool();
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 34: {
                            Object object = codedInputStream.readMessage(PropertiesDefaultEntryHolder.defaultEntry.getParserForType(), extensionRegistryLite);
                            this.internalGetMutableProperties().ensureBuilderMap().put((String)((MapEntry)object).getKey(), (ValueOrBuilder)((MapEntry)object).getValue());
                            this.bitField0_ |= 8;
                            continue block12;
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
        public TargetCase getTargetCase() {
            return TargetCase.forNumber(this.targetCase_);
        }

        public Builder clearTarget() {
            this.targetCase_ = 0;
            this.target_ = null;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasLunarClientMod() {
            return this.targetCase_ == 1;
        }

        @Override
        public String getLunarClientMod() {
            Object object = "";
            if (this.targetCase_ == 1) {
                object = this.target_;
            }
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                if (this.targetCase_ == 1) {
                    this.target_ = string;
                }
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getLunarClientModBytes() {
            Object object = "";
            if (this.targetCase_ == 1) {
                object = this.target_;
            }
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                if (this.targetCase_ == 1) {
                    this.target_ = byteString;
                }
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setLunarClientMod(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.targetCase_ = 1;
            this.target_ = string;
            this.onChanged();
            return this;
        }

        public Builder clearLunarClientMod() {
            if (this.targetCase_ == 1) {
                this.targetCase_ = 0;
                this.target_ = null;
                this.onChanged();
            }
            return this;
        }

        public Builder setLunarClientModBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ConfigurableSettings.checkByteStringIsUtf8(byteString);
            this.targetCase_ = 1;
            this.target_ = byteString;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasApolloModule() {
            return this.targetCase_ == 2;
        }

        @Override
        public String getApolloModule() {
            Object object = "";
            if (this.targetCase_ == 2) {
                object = this.target_;
            }
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                if (this.targetCase_ == 2) {
                    this.target_ = string;
                }
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getApolloModuleBytes() {
            Object object = "";
            if (this.targetCase_ == 2) {
                object = this.target_;
            }
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                if (this.targetCase_ == 2) {
                    this.target_ = byteString;
                }
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setApolloModule(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.targetCase_ = 2;
            this.target_ = string;
            this.onChanged();
            return this;
        }

        public Builder clearApolloModule() {
            if (this.targetCase_ == 2) {
                this.targetCase_ = 0;
                this.target_ = null;
                this.onChanged();
            }
            return this;
        }

        public Builder setApolloModuleBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ConfigurableSettings.checkByteStringIsUtf8(byteString);
            this.targetCase_ = 2;
            this.target_ = byteString;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getEnable() {
            return this.enable_;
        }

        public Builder setEnable(boolean bl) {
            this.enable_ = bl;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearEnable() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.enable_ = false;
            this.onChanged();
            return this;
        }

        private MapFieldBuilder<String, ValueOrBuilder, Value, Value.Builder> internalGetProperties() {
            if (this.properties_ == null) {
                return new MapFieldBuilder<String, ValueOrBuilder, Value, Value.Builder>(propertiesConverter);
            }
            return this.properties_;
        }

        private MapFieldBuilder<String, ValueOrBuilder, Value, Value.Builder> internalGetMutableProperties() {
            if (this.properties_ == null) {
                this.properties_ = new MapFieldBuilder(propertiesConverter);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this.properties_;
        }

        @Override
        public int getPropertiesCount() {
            return this.internalGetProperties().ensureBuilderMap().size();
        }

        @Override
        public boolean containsProperties(String string) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            return this.internalGetProperties().ensureBuilderMap().containsKey(string);
        }

        @Override
        @Deprecated
        public Map<String, Value> getProperties() {
            return this.getPropertiesMap();
        }

        @Override
        public Map<String, Value> getPropertiesMap() {
            return this.internalGetProperties().getImmutableMap();
        }

        @Override
        public Value getPropertiesOrDefault(String string, Value value) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            Map<String, ValueOrBuilder> map = this.internalGetMutableProperties().ensureBuilderMap();
            return map.containsKey(string) ? propertiesConverter.build(map.get(string)) : value;
        }

        @Override
        public Value getPropertiesOrThrow(String string) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            Map<String, ValueOrBuilder> map = this.internalGetMutableProperties().ensureBuilderMap();
            if (!map.containsKey(string)) {
                throw new IllegalArgumentException();
            }
            return propertiesConverter.build(map.get(string));
        }

        public Builder clearProperties() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.internalGetMutableProperties().clear();
            return this;
        }

        public Builder removeProperties(String string) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            this.internalGetMutableProperties().ensureBuilderMap().remove(string);
            return this;
        }

        @Deprecated
        public Map<String, Value> getMutableProperties() {
            this.bitField0_ |= 8;
            return this.internalGetMutableProperties().ensureMessageMap();
        }

        public Builder putProperties(String string, Value value) {
            if (string == null) {
                throw new NullPointerException("map key");
            }
            if (value == null) {
                throw new NullPointerException("map value");
            }
            this.internalGetMutableProperties().ensureBuilderMap().put(string, value);
            this.bitField0_ |= 8;
            return this;
        }

        public Builder putAllProperties(Map<String, Value> map) {
            for (Map.Entry<String, Value> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) continue;
                throw new NullPointerException();
            }
            this.internalGetMutableProperties().ensureBuilderMap().putAll(map);
            this.bitField0_ |= 8;
            return this;
        }

        public Value.Builder putPropertiesBuilderIfAbsent(String string) {
            Map<String, ValueOrBuilder> map = this.internalGetMutableProperties().ensureBuilderMap();
            ValueOrBuilder valueOrBuilder = map.get(string);
            if (valueOrBuilder == null) {
                valueOrBuilder = Value.newBuilder();
                map.put(string, valueOrBuilder);
            }
            if (valueOrBuilder instanceof Value) {
                valueOrBuilder = ((Value)valueOrBuilder).toBuilder();
                map.put(string, valueOrBuilder);
            }
            return (Value.Builder)valueOrBuilder;
        }

        @Override
        public final Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_configurable_v1_ConfigurableSettings$Builder_clone();
        }

        static {
        }

        private static final class PropertiesConverter
        implements MapFieldBuilder.Converter<String, ValueOrBuilder, Value> {
            private PropertiesConverter() {
                super();
            }

            @Override
            public Value build(ValueOrBuilder valueOrBuilder) {
                if (valueOrBuilder instanceof Value) {
                    return (Value)valueOrBuilder;
                }
                return ((Value.Builder)valueOrBuilder).build();
            }

            @Override
            public MapEntry<String, Value> defaultEntry() {
                return PropertiesDefaultEntryHolder.defaultEntry;
            }

            @Override
            public MessageOrBuilder build(MessageOrBuilder messageOrBuilder) {
                return this.build((ValueOrBuilder)messageOrBuilder);
            }
        }
    }

    private static final class PropertiesDefaultEntryHolder {
        static final MapEntry<String, Value> defaultEntry = MapEntry.newDefaultInstance(SchemaProto.internal_static_lunarclient_apollo_configurable_v1_ConfigurableSettings_PropertiesEntry_descriptor, WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.getDefaultInstance());

        private PropertiesDefaultEntryHolder() {
            super();
        }

        static {
        }
    }

    public static enum TargetCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        LUNAR_CLIENT_MOD(1),
        APOLLO_MODULE(2),
        TARGET_NOT_SET(0);

        private final int value;

        private TargetCase(int n2) {
            this.value = n2;
        }

        @Deprecated
        public static TargetCase valueOf(int n) {
            return TargetCase.forNumber(n);
        }

        public static TargetCase forNumber(int n) {
            switch (n) {
                case 1: {
                    return LUNAR_CLIENT_MOD;
                }
                case 2: {
                    return APOLLO_MODULE;
                }
                case 0: {
                    return TARGET_NOT_SET;
                }
            }
            return null;
        }

        @Override
        public int getNumber() {
            return this.value;
        }

        static {
        }
    }
}

