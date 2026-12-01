/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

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
import com.lunarclient.apollo.common.v1.MinecraftVersionOrBuilder;
import com.lunarclient.apollo.common.v1.VersionProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class MinecraftVersion
extends GeneratedMessageV3
implements MinecraftVersionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int ENUM_FIELD_NUMBER = 1;
    private volatile Object enum_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final MinecraftVersion DEFAULT_INSTANCE = new MinecraftVersion();
    private static final Parser<MinecraftVersion> PARSER = new AbstractParser<MinecraftVersion>(){

        @Override
        public MinecraftVersion parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = MinecraftVersion.newBuilder();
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

    private MinecraftVersion(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private MinecraftVersion() {
        super();
        this.enum_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new MinecraftVersion();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return VersionProto.internal_static_lunarclient_apollo_common_v1_MinecraftVersion_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return VersionProto.internal_static_lunarclient_apollo_common_v1_MinecraftVersion_fieldAccessorTable.ensureFieldAccessorsInitialized(MinecraftVersion.class, Builder.class);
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
    public Builder newBuilderForType() {
        return MinecraftVersion.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(MinecraftVersion minecraftVersion) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(minecraftVersion);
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
    public MinecraftVersion getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements MinecraftVersionOrBuilder {
        private int bitField0_;
        private Object enum_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return VersionProto.internal_static_lunarclient_apollo_common_v1_MinecraftVersion_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VersionProto.internal_static_lunarclient_apollo_common_v1_MinecraftVersion_fieldAccessorTable.ensureFieldAccessorsInitialized(MinecraftVersion.class, Builder.class);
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
            this.enum_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return VersionProto.internal_static_lunarclient_apollo_common_v1_MinecraftVersion_descriptor;
        }

        @Override
        public MinecraftVersion getDefaultInstanceForType() {
            return MinecraftVersion.getDefaultInstance();
        }

        @Override
        public MinecraftVersion build() {
            MinecraftVersion minecraftVersion = this.buildPartial();
            if (!minecraftVersion.isInitialized()) {
                throw Builder.newUninitializedMessageException(minecraftVersion);
            }
            return minecraftVersion;
        }

        @Override
        public MinecraftVersion buildPartial() {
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
            this.mergeUnknownFields(minecraftVersion.getUnknownFields());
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
                            this.enum_ = codedInputStream.readStringRequireUtf8();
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

