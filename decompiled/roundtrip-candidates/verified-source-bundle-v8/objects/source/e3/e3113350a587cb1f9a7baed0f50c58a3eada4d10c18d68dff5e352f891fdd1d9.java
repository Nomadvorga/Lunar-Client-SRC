/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.waypoint.v1;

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
import com.lunarclient.apollo.waypoint.v1.RemoveWaypointMessageOrBuilder;
import com.lunarclient.apollo.waypoint.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RemoveWaypointMessage
extends GeneratedMessageV3
implements RemoveWaypointMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int NAME_FIELD_NUMBER = 1;
    private volatile Object name_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final RemoveWaypointMessage DEFAULT_INSTANCE = new RemoveWaypointMessage();
    private static final Parser<RemoveWaypointMessage> PARSER = new AbstractParser<RemoveWaypointMessage>(){

        @Override
        public RemoveWaypointMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RemoveWaypointMessage.newBuilder();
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

    private RemoveWaypointMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RemoveWaypointMessage() {
        super();
        this.name_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RemoveWaypointMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoveWaypointMessage.class, Builder.class);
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
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.name_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RemoveWaypointMessage)) {
            return super.equals(object);
        }
        RemoveWaypointMessage removeWaypointMessage = (RemoveWaypointMessage)object;
        if (!this.getName().equals(removeWaypointMessage.getName())) {
            return false;
        }
        return this.getUnknownFields().equals(removeWaypointMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RemoveWaypointMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getName().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RemoveWaypointMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RemoveWaypointMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RemoveWaypointMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RemoveWaypointMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RemoveWaypointMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RemoveWaypointMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RemoveWaypointMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RemoveWaypointMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemoveWaypointMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RemoveWaypointMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RemoveWaypointMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RemoveWaypointMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return RemoveWaypointMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(RemoveWaypointMessage removeWaypointMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(removeWaypointMessage);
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

    public static RemoveWaypointMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RemoveWaypointMessage> parser() {
        return PARSER;
    }

    public Parser<RemoveWaypointMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public RemoveWaypointMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RemoveWaypointMessageOrBuilder {
        private int bitField0_;
        private Object name_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoveWaypointMessage.class, Builder.class);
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
            this.name_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_descriptor;
        }

        @Override
        public RemoveWaypointMessage getDefaultInstanceForType() {
            return RemoveWaypointMessage.getDefaultInstance();
        }

        @Override
        public RemoveWaypointMessage build() {
            RemoveWaypointMessage removeWaypointMessage = this.buildPartial();
            if (!removeWaypointMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(removeWaypointMessage);
            }
            return removeWaypointMessage;
        }

        @Override
        public RemoveWaypointMessage buildPartial() {
            RemoveWaypointMessage removeWaypointMessage = new RemoveWaypointMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(removeWaypointMessage);
            }
            this.onBuilt();
            return removeWaypointMessage;
        }

        private void buildPartial0(RemoveWaypointMessage removeWaypointMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                removeWaypointMessage.name_ = this.name_;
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
            if (message instanceof RemoveWaypointMessage) {
                return this.mergeFrom((RemoveWaypointMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RemoveWaypointMessage removeWaypointMessage) {
            if (removeWaypointMessage == RemoveWaypointMessage.getDefaultInstance()) {
                return this;
            }
            if (!removeWaypointMessage.getName().isEmpty()) {
                this.name_ = removeWaypointMessage.name_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            this.mergeUnknownFields(removeWaypointMessage.getUnknownFields());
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
                            this.name_ = codedInputStream.readStringRequireUtf8();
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
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearName() {
            this.name_ = RemoveWaypointMessage.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RemoveWaypointMessage.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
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

