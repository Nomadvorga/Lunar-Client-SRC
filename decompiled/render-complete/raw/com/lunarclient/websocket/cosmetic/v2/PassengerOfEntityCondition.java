/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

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
import com.lunarclient.websocket.cosmetic.v2.CommonProto;
import com.lunarclient.websocket.cosmetic.v2.PassengerOfEntityConditionOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class PassengerOfEntityCondition
extends GeneratedMessageV3
implements PassengerOfEntityConditionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int ENTITY_ID_FIELD_NUMBER = 1;
    private volatile Object entityId_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final PassengerOfEntityCondition DEFAULT_INSTANCE = new PassengerOfEntityCondition();
    private static final Parser<PassengerOfEntityCondition> PARSER = new AbstractParser<PassengerOfEntityCondition>(){

        @Override
        public PassengerOfEntityCondition parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PassengerOfEntityCondition.newBuilder();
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

    private PassengerOfEntityCondition(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PassengerOfEntityCondition() {
        super();
        this.entityId_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PassengerOfEntityCondition();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_PassengerOfEntityCondition_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_PassengerOfEntityCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(PassengerOfEntityCondition.class, Builder.class);
    }

    @Override
    public String getEntityId() {
        Object object = this.entityId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.entityId_ = string;
        return string;
    }

    @Override
    public ByteString getEntityIdBytes() {
        Object object = this.entityId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.entityId_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.entityId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.entityId_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.entityId_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.entityId_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PassengerOfEntityCondition)) {
            return super.equals(object);
        }
        PassengerOfEntityCondition passengerOfEntityCondition = (PassengerOfEntityCondition)object;
        if (!this.getEntityId().equals(passengerOfEntityCondition.getEntityId())) {
            return false;
        }
        return this.getUnknownFields().equals(passengerOfEntityCondition.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PassengerOfEntityCondition.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getEntityId().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PassengerOfEntityCondition parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PassengerOfEntityCondition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PassengerOfEntityCondition parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PassengerOfEntityCondition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PassengerOfEntityCondition parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PassengerOfEntityCondition parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PassengerOfEntityCondition parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PassengerOfEntityCondition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PassengerOfEntityCondition parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PassengerOfEntityCondition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PassengerOfEntityCondition parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PassengerOfEntityCondition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return PassengerOfEntityCondition.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(PassengerOfEntityCondition passengerOfEntityCondition) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(passengerOfEntityCondition);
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

    public static PassengerOfEntityCondition getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PassengerOfEntityCondition> parser() {
        return PARSER;
    }

    public Parser<PassengerOfEntityCondition> getParserForType() {
        return PARSER;
    }

    @Override
    public PassengerOfEntityCondition getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PassengerOfEntityConditionOrBuilder {
        private int bitField0_;
        private Object entityId_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_PassengerOfEntityCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_PassengerOfEntityCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(PassengerOfEntityCondition.class, Builder.class);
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
            this.entityId_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CommonProto.internal_static_lunarclient_websocket_cosmetic_v2_PassengerOfEntityCondition_descriptor;
        }

        @Override
        public PassengerOfEntityCondition getDefaultInstanceForType() {
            return PassengerOfEntityCondition.getDefaultInstance();
        }

        @Override
        public PassengerOfEntityCondition build() {
            PassengerOfEntityCondition passengerOfEntityCondition = this.buildPartial();
            if (!passengerOfEntityCondition.isInitialized()) {
                throw Builder.newUninitializedMessageException(passengerOfEntityCondition);
            }
            return passengerOfEntityCondition;
        }

        @Override
        public PassengerOfEntityCondition buildPartial() {
            PassengerOfEntityCondition passengerOfEntityCondition = new PassengerOfEntityCondition(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(passengerOfEntityCondition);
            }
            this.onBuilt();
            return passengerOfEntityCondition;
        }

        private void buildPartial0(PassengerOfEntityCondition passengerOfEntityCondition) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                passengerOfEntityCondition.entityId_ = this.entityId_;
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
            if (message instanceof PassengerOfEntityCondition) {
                return this.mergeFrom((PassengerOfEntityCondition)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PassengerOfEntityCondition passengerOfEntityCondition) {
            if (passengerOfEntityCondition == PassengerOfEntityCondition.getDefaultInstance()) {
                return this;
            }
            if (!passengerOfEntityCondition.getEntityId().isEmpty()) {
                this.entityId_ = passengerOfEntityCondition.entityId_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            this.mergeUnknownFields(passengerOfEntityCondition.getUnknownFields());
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
                            this.entityId_ = codedInputStream.readStringRequireUtf8();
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
        public String getEntityId() {
            Object object = this.entityId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.entityId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getEntityIdBytes() {
            Object object = this.entityId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.entityId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setEntityId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.entityId_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearEntityId() {
            this.entityId_ = PassengerOfEntityCondition.getDefaultInstance().getEntityId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setEntityIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            PassengerOfEntityCondition.checkByteStringIsUtf8(byteString);
            this.entityId_ = byteString;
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

