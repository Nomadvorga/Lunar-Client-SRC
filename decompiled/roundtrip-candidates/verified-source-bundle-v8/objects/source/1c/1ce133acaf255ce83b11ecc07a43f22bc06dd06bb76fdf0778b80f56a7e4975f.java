/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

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
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.evnt.v1.HearttextureProto;
import com.lunarclient.apollo.evnt.v1.OverrideHeartTextureMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class OverrideHeartTextureMessage
extends GeneratedMessageV3
implements OverrideHeartTextureMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int LOCATION_X_FIELD_NUMBER = 1;
    private int locationX_ = 0;
    public static final int HARDCORE_FIELD_NUMBER = 2;
    private boolean hardcore_ = false;
    private byte memoizedIsInitialized = (byte)-1;
    private static final OverrideHeartTextureMessage DEFAULT_INSTANCE = new OverrideHeartTextureMessage();
    private static final Parser<OverrideHeartTextureMessage> PARSER = new AbstractParser<OverrideHeartTextureMessage>(){

        @Override
        public OverrideHeartTextureMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = OverrideHeartTextureMessage.newBuilder();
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

    private OverrideHeartTextureMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private OverrideHeartTextureMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new OverrideHeartTextureMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return HearttextureProto.internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return HearttextureProto.internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideHeartTextureMessage.class, Builder.class);
    }

    @Override
    public int getLocationX() {
        return this.locationX_;
    }

    @Override
    public boolean getHardcore() {
        return this.hardcore_;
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
        if (this.locationX_ != 0) {
            codedOutputStream.writeInt32(1, this.locationX_);
        }
        if (this.hardcore_) {
            codedOutputStream.writeBool(2, this.hardcore_);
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
        if (this.locationX_ != 0) {
            n += CodedOutputStream.computeInt32Size(1, this.locationX_);
        }
        if (this.hardcore_) {
            n += CodedOutputStream.computeBoolSize(2, this.hardcore_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OverrideHeartTextureMessage)) {
            return super.equals(object);
        }
        OverrideHeartTextureMessage overrideHeartTextureMessage = (OverrideHeartTextureMessage)object;
        if (this.getLocationX() != overrideHeartTextureMessage.getLocationX()) {
            return false;
        }
        if (this.getHardcore() != overrideHeartTextureMessage.getHardcore()) {
            return false;
        }
        return this.getUnknownFields().equals(overrideHeartTextureMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + OverrideHeartTextureMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getLocationX();
        n = 37 * n + 2;
        n = 53 * n + Internal.hashBoolean(this.getHardcore());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static OverrideHeartTextureMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static OverrideHeartTextureMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static OverrideHeartTextureMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static OverrideHeartTextureMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static OverrideHeartTextureMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static OverrideHeartTextureMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static OverrideHeartTextureMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static OverrideHeartTextureMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideHeartTextureMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OverrideHeartTextureMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static OverrideHeartTextureMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static OverrideHeartTextureMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return OverrideHeartTextureMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(OverrideHeartTextureMessage overrideHeartTextureMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(overrideHeartTextureMessage);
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

    public static OverrideHeartTextureMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverrideHeartTextureMessage> parser() {
        return PARSER;
    }

    public Parser<OverrideHeartTextureMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public OverrideHeartTextureMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements OverrideHeartTextureMessageOrBuilder {
        private int bitField0_;
        private int locationX_;
        private boolean hardcore_;

        public static final Descriptors.Descriptor getDescriptor() {
            return HearttextureProto.internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return HearttextureProto.internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideHeartTextureMessage.class, Builder.class);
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
            this.locationX_ = 0;
            this.hardcore_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return HearttextureProto.internal_static_lunarclient_apollo_evnt_v1_OverrideHeartTextureMessage_descriptor;
        }

        @Override
        public OverrideHeartTextureMessage getDefaultInstanceForType() {
            return OverrideHeartTextureMessage.getDefaultInstance();
        }

        @Override
        public OverrideHeartTextureMessage build() {
            OverrideHeartTextureMessage overrideHeartTextureMessage = this.buildPartial();
            if (!overrideHeartTextureMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(overrideHeartTextureMessage);
            }
            return overrideHeartTextureMessage;
        }

        @Override
        public OverrideHeartTextureMessage buildPartial() {
            OverrideHeartTextureMessage overrideHeartTextureMessage = new OverrideHeartTextureMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(overrideHeartTextureMessage);
            }
            this.onBuilt();
            return overrideHeartTextureMessage;
        }

        private void buildPartial0(OverrideHeartTextureMessage overrideHeartTextureMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                overrideHeartTextureMessage.locationX_ = this.locationX_;
            }
            if ((n & 2) != 0) {
                overrideHeartTextureMessage.hardcore_ = this.hardcore_;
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
            if (message instanceof OverrideHeartTextureMessage) {
                return this.mergeFrom((OverrideHeartTextureMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(OverrideHeartTextureMessage overrideHeartTextureMessage) {
            if (overrideHeartTextureMessage == OverrideHeartTextureMessage.getDefaultInstance()) {
                return this;
            }
            if (overrideHeartTextureMessage.getLocationX() != 0) {
                this.setLocationX(overrideHeartTextureMessage.getLocationX());
            }
            if (overrideHeartTextureMessage.getHardcore()) {
                this.setHardcore(overrideHeartTextureMessage.getHardcore());
            }
            this.mergeUnknownFields(overrideHeartTextureMessage.getUnknownFields());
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
                block10: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block10;
                        }
                        case 8: {
                            this.locationX_ = codedInputStream.readInt32();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 16: {
                            this.hardcore_ = codedInputStream.readBool();
                            this.bitField0_ |= 2;
                            continue block10;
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
        public int getLocationX() {
            return this.locationX_;
        }

        public Builder setLocationX(int n) {
            this.locationX_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearLocationX() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.locationX_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getHardcore() {
            return this.hardcore_;
        }

        public Builder setHardcore(boolean bl) {
            this.hardcore_ = bl;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearHardcore() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.hardcore_ = false;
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

