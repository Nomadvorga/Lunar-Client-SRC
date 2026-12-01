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
import com.lunarclient.apollo.common.v1.IconProto;
import com.lunarclient.apollo.common.v1.ResourceLocationIconOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ResourceLocationIcon
extends GeneratedMessageV3
implements ResourceLocationIconOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int RESOURCE_LOCATION_FIELD_NUMBER = 1;
    private volatile Object resourceLocation_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final ResourceLocationIcon DEFAULT_INSTANCE = new ResourceLocationIcon();
    private static final Parser<ResourceLocationIcon> PARSER = new AbstractParser<ResourceLocationIcon>(){

        @Override
        public ResourceLocationIcon parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ResourceLocationIcon.newBuilder();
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

    private ResourceLocationIcon(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ResourceLocationIcon() {
        super();
        this.resourceLocation_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ResourceLocationIcon();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return IconProto.internal_static_lunarclient_apollo_common_v1_ResourceLocationIcon_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return IconProto.internal_static_lunarclient_apollo_common_v1_ResourceLocationIcon_fieldAccessorTable.ensureFieldAccessorsInitialized(ResourceLocationIcon.class, Builder.class);
    }

    @Override
    public String getResourceLocation() {
        Object object = this.resourceLocation_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.resourceLocation_ = string;
        return string;
    }

    @Override
    public ByteString getResourceLocationBytes() {
        Object object = this.resourceLocation_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.resourceLocation_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.resourceLocation_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.resourceLocation_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.resourceLocation_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.resourceLocation_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ResourceLocationIcon)) {
            return super.equals(object);
        }
        ResourceLocationIcon resourceLocationIcon = (ResourceLocationIcon)object;
        if (!this.getResourceLocation().equals(resourceLocationIcon.getResourceLocation())) {
            return false;
        }
        return this.getUnknownFields().equals(resourceLocationIcon.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ResourceLocationIcon.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getResourceLocation().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ResourceLocationIcon parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ResourceLocationIcon parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ResourceLocationIcon parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ResourceLocationIcon parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ResourceLocationIcon parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ResourceLocationIcon parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ResourceLocationIcon parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ResourceLocationIcon parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResourceLocationIcon parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ResourceLocationIcon parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResourceLocationIcon parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ResourceLocationIcon parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return ResourceLocationIcon.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(ResourceLocationIcon resourceLocationIcon) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(resourceLocationIcon);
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

    public static ResourceLocationIcon getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResourceLocationIcon> parser() {
        return PARSER;
    }

    public Parser<ResourceLocationIcon> getParserForType() {
        return PARSER;
    }

    @Override
    public ResourceLocationIcon getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ResourceLocationIconOrBuilder {
        private int bitField0_;
        private Object resourceLocation_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_ResourceLocationIcon_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_ResourceLocationIcon_fieldAccessorTable.ensureFieldAccessorsInitialized(ResourceLocationIcon.class, Builder.class);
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
            this.resourceLocation_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return IconProto.internal_static_lunarclient_apollo_common_v1_ResourceLocationIcon_descriptor;
        }

        @Override
        public ResourceLocationIcon getDefaultInstanceForType() {
            return ResourceLocationIcon.getDefaultInstance();
        }

        @Override
        public ResourceLocationIcon build() {
            ResourceLocationIcon resourceLocationIcon = this.buildPartial();
            if (!resourceLocationIcon.isInitialized()) {
                throw Builder.newUninitializedMessageException(resourceLocationIcon);
            }
            return resourceLocationIcon;
        }

        @Override
        public ResourceLocationIcon buildPartial() {
            ResourceLocationIcon resourceLocationIcon = new ResourceLocationIcon(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(resourceLocationIcon);
            }
            this.onBuilt();
            return resourceLocationIcon;
        }

        private void buildPartial0(ResourceLocationIcon resourceLocationIcon) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                resourceLocationIcon.resourceLocation_ = this.resourceLocation_;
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
            if (message instanceof ResourceLocationIcon) {
                return this.mergeFrom((ResourceLocationIcon)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ResourceLocationIcon resourceLocationIcon) {
            if (resourceLocationIcon == ResourceLocationIcon.getDefaultInstance()) {
                return this;
            }
            if (!resourceLocationIcon.getResourceLocation().isEmpty()) {
                this.resourceLocation_ = resourceLocationIcon.resourceLocation_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            this.mergeUnknownFields(resourceLocationIcon.getUnknownFields());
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
                            this.resourceLocation_ = codedInputStream.readStringRequireUtf8();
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
        public String getResourceLocation() {
            Object object = this.resourceLocation_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.resourceLocation_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getResourceLocationBytes() {
            Object object = this.resourceLocation_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.resourceLocation_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setResourceLocation(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.resourceLocation_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearResourceLocation() {
            this.resourceLocation_ = ResourceLocationIcon.getDefaultInstance().getResourceLocation();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setResourceLocationBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ResourceLocationIcon.checkByteStringIsUtf8(byteString);
            this.resourceLocation_ = byteString;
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

