/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.stopwatch.v1;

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
import com.lunarclient.apollo.stopwatch.v1.ResetStopwatchMessageOrBuilder;
import com.lunarclient.apollo.stopwatch.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ResetStopwatchMessage
extends GeneratedMessageV3
implements ResetStopwatchMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int ID_FIELD_NUMBER = 1;
    private volatile Object id_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final ResetStopwatchMessage DEFAULT_INSTANCE = new ResetStopwatchMessage();
    private static final Parser<ResetStopwatchMessage> PARSER = new AbstractParser<ResetStopwatchMessage>(){

        @Override
        public ResetStopwatchMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ResetStopwatchMessage.newBuilder();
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

    private ResetStopwatchMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ResetStopwatchMessage() {
        super();
        this.id_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ResetStopwatchMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_ResetStopwatchMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_ResetStopwatchMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetStopwatchMessage.class, Builder.class);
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
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.id_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.id_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ResetStopwatchMessage)) {
            return super.equals(object);
        }
        ResetStopwatchMessage resetStopwatchMessage = (ResetStopwatchMessage)object;
        if (!this.getId().equals(resetStopwatchMessage.getId())) {
            return false;
        }
        return this.getUnknownFields().equals(resetStopwatchMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ResetStopwatchMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ResetStopwatchMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ResetStopwatchMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ResetStopwatchMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ResetStopwatchMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ResetStopwatchMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ResetStopwatchMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ResetStopwatchMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ResetStopwatchMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetStopwatchMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ResetStopwatchMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetStopwatchMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ResetStopwatchMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return ResetStopwatchMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(ResetStopwatchMessage resetStopwatchMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(resetStopwatchMessage);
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

    public static ResetStopwatchMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResetStopwatchMessage> parser() {
        return PARSER;
    }

    public Parser<ResetStopwatchMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public ResetStopwatchMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ResetStopwatchMessageOrBuilder {
        private int bitField0_;
        private Object id_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_ResetStopwatchMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_ResetStopwatchMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetStopwatchMessage.class, Builder.class);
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
            this.id_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_stopwatch_v1_ResetStopwatchMessage_descriptor;
        }

        @Override
        public ResetStopwatchMessage getDefaultInstanceForType() {
            return ResetStopwatchMessage.getDefaultInstance();
        }

        @Override
        public ResetStopwatchMessage build() {
            ResetStopwatchMessage resetStopwatchMessage = this.buildPartial();
            if (!resetStopwatchMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(resetStopwatchMessage);
            }
            return resetStopwatchMessage;
        }

        @Override
        public ResetStopwatchMessage buildPartial() {
            ResetStopwatchMessage resetStopwatchMessage = new ResetStopwatchMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(resetStopwatchMessage);
            }
            this.onBuilt();
            return resetStopwatchMessage;
        }

        private void buildPartial0(ResetStopwatchMessage resetStopwatchMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                resetStopwatchMessage.id_ = this.id_;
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
            if (message instanceof ResetStopwatchMessage) {
                return this.mergeFrom((ResetStopwatchMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ResetStopwatchMessage resetStopwatchMessage) {
            if (resetStopwatchMessage == ResetStopwatchMessage.getDefaultInstance()) {
                return this;
            }
            if (!resetStopwatchMessage.getId().isEmpty()) {
                this.id_ = resetStopwatchMessage.id_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            this.mergeUnknownFields(resetStopwatchMessage.getUnknownFields());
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
                            this.id_ = codedInputStream.readStringRequireUtf8();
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
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearId() {
            this.id_ = ResetStopwatchMessage.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            ResetStopwatchMessage.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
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

