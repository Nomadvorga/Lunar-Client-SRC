/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.richpresence.v1;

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
import com.lunarclient.apollo.richpresence.v1.ResetServerRichPresenceMessageOrBuilder;
import com.lunarclient.apollo.richpresence.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ResetServerRichPresenceMessage
extends GeneratedMessageV3
implements ResetServerRichPresenceMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private byte memoizedIsInitialized = (byte)-1;
    private static final ResetServerRichPresenceMessage DEFAULT_INSTANCE = new ResetServerRichPresenceMessage();
    private static final Parser<ResetServerRichPresenceMessage> PARSER = new AbstractParser<ResetServerRichPresenceMessage>(){

        @Override
        public ResetServerRichPresenceMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = ResetServerRichPresenceMessage.newBuilder();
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

    private ResetServerRichPresenceMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private ResetServerRichPresenceMessage() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ResetServerRichPresenceMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_richpresence_v1_ResetServerRichPresenceMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_richpresence_v1_ResetServerRichPresenceMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetServerRichPresenceMessage.class, Builder.class);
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
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n = this.memoizedSize;
        if (n != -1) {
            return n;
        }
        n = 0;
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ResetServerRichPresenceMessage)) {
            return super.equals(object);
        }
        ResetServerRichPresenceMessage resetServerRichPresenceMessage = (ResetServerRichPresenceMessage)object;
        return this.getUnknownFields().equals(resetServerRichPresenceMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + ResetServerRichPresenceMessage.getDescriptor().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static ResetServerRichPresenceMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static ResetServerRichPresenceMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ResetServerRichPresenceMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static ResetServerRichPresenceMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static ResetServerRichPresenceMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static ResetServerRichPresenceMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static ResetServerRichPresenceMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ResetServerRichPresenceMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetServerRichPresenceMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ResetServerRichPresenceMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ResetServerRichPresenceMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ResetServerRichPresenceMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return ResetServerRichPresenceMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(ResetServerRichPresenceMessage resetServerRichPresenceMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(resetServerRichPresenceMessage);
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

    public static ResetServerRichPresenceMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResetServerRichPresenceMessage> parser() {
        return PARSER;
    }

    public Parser<ResetServerRichPresenceMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public ResetServerRichPresenceMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements ResetServerRichPresenceMessageOrBuilder {
        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_richpresence_v1_ResetServerRichPresenceMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_richpresence_v1_ResetServerRichPresenceMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetServerRichPresenceMessage.class, Builder.class);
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
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_richpresence_v1_ResetServerRichPresenceMessage_descriptor;
        }

        @Override
        public ResetServerRichPresenceMessage getDefaultInstanceForType() {
            return ResetServerRichPresenceMessage.getDefaultInstance();
        }

        @Override
        public ResetServerRichPresenceMessage build() {
            ResetServerRichPresenceMessage resetServerRichPresenceMessage = this.buildPartial();
            if (!resetServerRichPresenceMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(resetServerRichPresenceMessage);
            }
            return resetServerRichPresenceMessage;
        }

        @Override
        public ResetServerRichPresenceMessage buildPartial() {
            ResetServerRichPresenceMessage resetServerRichPresenceMessage = new ResetServerRichPresenceMessage(this);
            this.onBuilt();
            return resetServerRichPresenceMessage;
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
            if (message instanceof ResetServerRichPresenceMessage) {
                return this.mergeFrom((ResetServerRichPresenceMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ResetServerRichPresenceMessage resetServerRichPresenceMessage) {
            if (resetServerRichPresenceMessage == ResetServerRichPresenceMessage.getDefaultInstance()) {
                return this;
            }
            this.mergeUnknownFields(resetServerRichPresenceMessage.getUnknownFields());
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
                block8: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block8;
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

