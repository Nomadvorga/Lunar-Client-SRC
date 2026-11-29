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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.MinecraftVersionOrBuilder;
import com.lunarclient.common.v1.VersionProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MinecraftVersion
extends GeneratedMessageV3
implements MinecraftVersionOrBuilder {
    final static private long serialVersionUID = 0L;
    public final static int ENUM_FIELD_NUMBER = 1;
    private volatile Object enum_ = "";
    public final static int TYPE_FIELD_NUMBER = 2;
    private int type_ = 0;
    public final static int ID_FIELD_NUMBER = 3;
    private volatile Object id_ = "";
    private byte memoizedIsInitialized = -1;
    final static private MinecraftVersion DEFAULT_INSTANCE = new MinecraftVersion();
    final static private Parser<MinecraftVersion> PARSER = new AbstractParser<MinecraftVersion>(){

        @Override
        public MinecraftVersion com_lunarclient_common_v1_MinecraftVersion_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = MinecraftVersion.newBuilder();
            try {
                builder.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_MinecraftVersion_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_MinecraftVersion_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_MinecraftVersion_buildPartial());
            }
            return builder.com_lunarclient_common_v1_MinecraftVersion_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_MinecraftVersion_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private MinecraftVersion(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private MinecraftVersion() {
        super();
        this.enum_ = "";
        this.type_ = 0;
        this.id_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new MinecraftVersion();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return VersionProto.internal_static_lunarclient_common_v1_MinecraftVersion_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return VersionProto.internal_static_lunarclient_common_v1_MinecraftVersion_fieldAccessorTable.ensureFieldAccessorsInitialized(MinecraftVersion.class, Builder.class);
    }

    @Override
    public String getEnum() {
        Object object = this.enum_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.enum_ = string;
        return string;
    }

    @Override
    public ByteString getEnumBytes() {
        Object object = this.enum_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.enum_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public int getTypeValue() {
        return this.type_;
    }

    @Override
    public MinecraftVersionType getType() {
        MinecraftVersionType minecraftVersionType = MinecraftVersionType.forNumber(this.type_);
        return minecraftVersionType == null ? MinecraftVersionType.UNRECOGNIZED : minecraftVersionType;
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
        if (!GeneratedMessageV3.isStringEmpty(this.enum_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.enum_);
        }
        if (this.type_ != MinecraftVersionType.MINECRAFT_VERSION_TYPE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(2, this.type_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.id_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.enum_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.enum_);
        }
        if (this.type_ != MinecraftVersionType.MINECRAFT_VERSION_TYPE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(2, this.type_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.id_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof MinecraftVersion)) {
            return super.equals(object);
        }
        MinecraftVersion minecraftVersion = (MinecraftVersion)object;
        if (!this.getEnum().equals(minecraftVersion.getEnum())) {
            return false;
        }
        if (this.type_ != minecraftVersion.type_) {
            return false;
        }
        if (!this.getId().equals(minecraftVersion.getId())) {
            return false;
        }
        return this.getUnknownFields().equals(minecraftVersion.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + MinecraftVersion.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getEnum().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.type_;
        n = 37 * n + 3;
        n = 53 * n + this.getId().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static MinecraftVersion parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static MinecraftVersion parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static MinecraftVersion parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static MinecraftVersion parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static MinecraftVersion parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static MinecraftVersion parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static MinecraftVersion parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static MinecraftVersion parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static MinecraftVersion parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static MinecraftVersion parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static MinecraftVersion parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static MinecraftVersion parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_newBuilderForType() {
        return MinecraftVersion.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_MinecraftVersion$Builder_toBuilder();
    }

    public static Builder newBuilder(MinecraftVersion minecraftVersion) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_MinecraftVersion$Builder_toBuilder().mergeFrom(minecraftVersion);
    }

    @Override
    public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_MinecraftVersion$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static MinecraftVersion getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<MinecraftVersion> parser() {
        return PARSER;
    }

    public Parser<MinecraftVersion> getParserForType() {
        return PARSER;
    }

    @Override
    public MinecraftVersion com_lunarclient_common_v1_MinecraftVersion_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_MinecraftVersion$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_MinecraftVersion$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_MinecraftVersion$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_MinecraftVersion$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_MinecraftVersion$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_MinecraftVersion_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_MinecraftVersion_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements MinecraftVersionOrBuilder {
        private int bitField0_;
        private Object enum_ = "";
        private int type_ = 0;
        private Object id_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return VersionProto.internal_static_lunarclient_common_v1_MinecraftVersion_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VersionProto.internal_static_lunarclient_common_v1_MinecraftVersion_fieldAccessorTable.ensureFieldAccessorsInitialized(MinecraftVersion.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.enum_ = "";
            this.type_ = 0;
            this.id_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return VersionProto.internal_static_lunarclient_common_v1_MinecraftVersion_descriptor;
        }

        @Override
        public MinecraftVersion com_lunarclient_common_v1_MinecraftVersion_getDefaultInstanceForType() {
            return MinecraftVersion.getDefaultInstance();
        }

        @Override
        public MinecraftVersion com_lunarclient_common_v1_MinecraftVersion_build() {
            MinecraftVersion minecraftVersion = this.com_lunarclient_common_v1_MinecraftVersion_buildPartial();
            if (!minecraftVersion.isInitialized()) {
                throw Builder.newUninitializedMessageException(minecraftVersion);
            }
            return minecraftVersion;
        }

        @Override
        public MinecraftVersion com_lunarclient_common_v1_MinecraftVersion_buildPartial() {
            MinecraftVersion minecraftVersion = new MinecraftVersion(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(minecraftVersion);
            }
            this.onBuilt();
            return minecraftVersion;
        }

        private void buildPartial0(MinecraftVersion minecraftVersion) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                minecraftVersion.enum_ = this.enum_;
            }
            if ((n & 2) != 0) {
                minecraftVersion.type_ = this.type_;
            }
            if ((n & 4) != 0) {
                minecraftVersion.id_ = this.id_;
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(Message message) {
            if (message instanceof MinecraftVersion) {
                return this.mergeFrom((MinecraftVersion)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(MinecraftVersion minecraftVersion) {
            if (minecraftVersion == MinecraftVersion.getDefaultInstance()) {
                return this;
            }
            if (!minecraftVersion.getEnum().isEmpty()) {
                this.enum_ = minecraftVersion.enum_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (minecraftVersion.type_ != 0) {
                this.setTypeValue(minecraftVersion.getTypeValue());
            }
            if (!minecraftVersion.getId().isEmpty()) {
                this.id_ = minecraftVersion.id_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeUnknownFields(minecraftVersion.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.enum_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            this.type_ = codedInputStream.readEnum();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 26: {
                            this.id_ = codedInputStream.readStringRequireUtf8();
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
        public String getEnum() {
            Object object = this.enum_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.enum_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getEnumBytes() {
            Object object = this.enum_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.enum_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setEnum(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.enum_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearEnum() {
            this.enum_ = MinecraftVersion.getDefaultInstance().getEnum();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setEnumBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            MinecraftVersion.checkByteStringIsUtf8(byteString);
            this.enum_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public int getTypeValue() {
            return this.type_;
        }

        public Builder setTypeValue(int n) {
            this.type_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public MinecraftVersionType getType() {
            MinecraftVersionType minecraftVersionType = MinecraftVersionType.forNumber(this.type_);
            return minecraftVersionType == null ? MinecraftVersionType.UNRECOGNIZED : minecraftVersionType;
        }

        public Builder setType(MinecraftVersionType minecraftVersionType) {
            if (minecraftVersionType == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 2;
            this.type_ = minecraftVersionType.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.type_ = 0;
            this.onChanged();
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
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearId() {
            this.id_ = MinecraftVersion.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            MinecraftVersion.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_common_v1_MinecraftVersion$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_MinecraftVersion$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_MinecraftVersion_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_MinecraftVersion_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_MinecraftVersion_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_MinecraftVersion_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_MinecraftVersion_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_MinecraftVersion_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_MinecraftVersion$Builder_clone();
        }
    }

    public static enum MinecraftVersionType implements ProtocolMessageEnum
    {
        MINECRAFT_VERSION_TYPE_UNSPECIFIED(0),
        MINECRAFT_VERSION_TYPE_RELEASE(1),
        MINECRAFT_VERSION_TYPE_SNAPSHOT(2),
        MINECRAFT_VERSION_TYPE_OLD_BETA(3),
        MINECRAFT_VERSION_TYPE_OLD_ALPHA(4),
        UNRECOGNIZED(-1);

        public final static int MINECRAFT_VERSION_TYPE_UNSPECIFIED_VALUE = 0;
        public final static int MINECRAFT_VERSION_TYPE_RELEASE_VALUE = 1;
        public final static int MINECRAFT_VERSION_TYPE_SNAPSHOT_VALUE = 2;
        public final static int MINECRAFT_VERSION_TYPE_OLD_BETA_VALUE = 3;
        public final static int MINECRAFT_VERSION_TYPE_OLD_ALPHA_VALUE = 4;
        final static private Internal.EnumLiteMap<MinecraftVersionType> internalValueMap;
        final static private MinecraftVersionType[] VALUES;
        final private int value;

        @Override
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static MinecraftVersionType valueOf(int n) {
            return MinecraftVersionType.forNumber(n);
        }

        public static MinecraftVersionType forNumber(int n) {
            switch (n) {
                case 0: {
                    return MINECRAFT_VERSION_TYPE_UNSPECIFIED;
                }
                case 1: {
                    return MINECRAFT_VERSION_TYPE_RELEASE;
                }
                case 2: {
                    return MINECRAFT_VERSION_TYPE_SNAPSHOT;
                }
                case 3: {
                    return MINECRAFT_VERSION_TYPE_OLD_BETA;
                }
                case 4: {
                    return MINECRAFT_VERSION_TYPE_OLD_ALPHA;
                }
            }
            return null;
        }

        public static Internal.EnumLiteMap<MinecraftVersionType> internalGetValueMap() {
            return internalValueMap;
        }

        @Override
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return MinecraftVersionType.getDescriptor().getValues().get(this.ordinal());
        }

        @Override
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return MinecraftVersionType.getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return MinecraftVersion.getDescriptor().getEnumTypes().get(0);
        }

        public static MinecraftVersionType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != MinecraftVersionType.getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        private MinecraftVersionType(int n2) {
            this.value = n2;
        }

        static {
            internalValueMap = new Internal.EnumLiteMap<MinecraftVersionType>(){

                @Override
                public MinecraftVersionType com_lunarclient_common_v1_MinecraftVersion$MinecraftVersionType_findValueByNumber(int n) {
                    return MinecraftVersionType.forNumber(n);
                }

                @Override
                public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                    return this.com_lunarclient_common_v1_MinecraftVersion$MinecraftVersionType_findValueByNumber(n);
                }
            };
            VALUES = MinecraftVersionType.values();
        }
    }
}

