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
import com.lunarclient.apollo.common.v1.SimpleResourceLocationSoundOrBuilder;
import com.lunarclient.apollo.common.v1.SoundProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class SimpleResourceLocationSound
extends GeneratedMessageV3
implements SimpleResourceLocationSoundOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int RESOURCE_LOCATION_FIELD_NUMBER = 1;
    private volatile Object resourceLocation_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final SimpleResourceLocationSound DEFAULT_INSTANCE = new SimpleResourceLocationSound();
    private static final Parser<SimpleResourceLocationSound> PARSER = new AbstractParser<SimpleResourceLocationSound>(){

        @Override
        public SimpleResourceLocationSound parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = SimpleResourceLocationSound.newBuilder();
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

    private SimpleResourceLocationSound(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private SimpleResourceLocationSound() {
        super();
        this.resourceLocation_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new SimpleResourceLocationSound();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SoundProto.internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SoundProto.internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_fieldAccessorTable.ensureFieldAccessorsInitialized(SimpleResourceLocationSound.class, Builder.class);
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
        if (!(object instanceof SimpleResourceLocationSound)) {
            return super.equals(object);
        }
        SimpleResourceLocationSound simpleResourceLocationSound = (SimpleResourceLocationSound)object;
        if (!this.getResourceLocation().equals(simpleResourceLocationSound.getResourceLocation())) {
            return false;
        }
        return this.getUnknownFields().equals(simpleResourceLocationSound.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + SimpleResourceLocationSound.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getResourceLocation().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static SimpleResourceLocationSound parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static SimpleResourceLocationSound parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static SimpleResourceLocationSound parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static SimpleResourceLocationSound parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static SimpleResourceLocationSound parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static SimpleResourceLocationSound parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static SimpleResourceLocationSound parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static SimpleResourceLocationSound parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SimpleResourceLocationSound parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SimpleResourceLocationSound parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SimpleResourceLocationSound parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static SimpleResourceLocationSound parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return SimpleResourceLocationSound.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(SimpleResourceLocationSound simpleResourceLocationSound) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(simpleResourceLocationSound);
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

    public static SimpleResourceLocationSound getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<SimpleResourceLocationSound> parser() {
        return PARSER;
    }

    public Parser<SimpleResourceLocationSound> getParserForType() {
        return PARSER;
    }

    @Override
    public SimpleResourceLocationSound getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements SimpleResourceLocationSoundOrBuilder {
        private int bitField0_;
        private Object resourceLocation_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SoundProto.internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SoundProto.internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_fieldAccessorTable.ensureFieldAccessorsInitialized(SimpleResourceLocationSound.class, Builder.class);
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
            return SoundProto.internal_static_lunarclient_apollo_common_v1_SimpleResourceLocationSound_descriptor;
        }

        @Override
        public SimpleResourceLocationSound getDefaultInstanceForType() {
            return SimpleResourceLocationSound.getDefaultInstance();
        }

        @Override
        public SimpleResourceLocationSound build() {
            SimpleResourceLocationSound simpleResourceLocationSound = this.buildPartial();
            if (!simpleResourceLocationSound.isInitialized()) {
                throw Builder.newUninitializedMessageException(simpleResourceLocationSound);
            }
            return simpleResourceLocationSound;
        }

        @Override
        public SimpleResourceLocationSound buildPartial() {
            SimpleResourceLocationSound simpleResourceLocationSound = new SimpleResourceLocationSound(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(simpleResourceLocationSound);
            }
            this.onBuilt();
            return simpleResourceLocationSound;
        }

        private void buildPartial0(SimpleResourceLocationSound simpleResourceLocationSound) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                simpleResourceLocationSound.resourceLocation_ = this.resourceLocation_;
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
            if (message instanceof SimpleResourceLocationSound) {
                return this.mergeFrom((SimpleResourceLocationSound)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(SimpleResourceLocationSound simpleResourceLocationSound) {
            if (simpleResourceLocationSound == SimpleResourceLocationSound.getDefaultInstance()) {
                return this;
            }
            if (!simpleResourceLocationSound.getResourceLocation().isEmpty()) {
                this.resourceLocation_ = simpleResourceLocationSound.resourceLocation_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            this.mergeUnknownFields(simpleResourceLocationSound.getUnknownFields());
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
            this.resourceLocation_ = SimpleResourceLocationSound.getDefaultInstance().getResourceLocation();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setResourceLocationBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            SimpleResourceLocationSound.checkByteStringIsUtf8(byteString);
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

