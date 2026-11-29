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
import com.lunarclient.websocket.cosmetic.v2.PushProto;
import com.lunarclient.websocket.cosmetic.v2.RefreshCosmeticsPushOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RefreshCosmeticsPush
extends GeneratedMessageV3
implements RefreshCosmeticsPushOrBuilder {
    private static final long serialVersionUID = 0L;
    private byte memoizedIsInitialized = (byte)-1;
    private static final RefreshCosmeticsPush DEFAULT_INSTANCE = new RefreshCosmeticsPush();
    private static final Parser<RefreshCosmeticsPush> PARSER = new AbstractParser<RefreshCosmeticsPush>(){

        @Override
        public RefreshCosmeticsPush parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RefreshCosmeticsPush.newBuilder();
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

    private RefreshCosmeticsPush(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RefreshCosmeticsPush() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RefreshCosmeticsPush();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_RefreshCosmeticsPush_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_RefreshCosmeticsPush_fieldAccessorTable.ensureFieldAccessorsInitialized(RefreshCosmeticsPush.class, Builder.class);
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
        if (!(object instanceof RefreshCosmeticsPush)) {
            return super.equals(object);
        }
        RefreshCosmeticsPush refreshCosmeticsPush = (RefreshCosmeticsPush)object;
        return this.getUnknownFields().equals(refreshCosmeticsPush.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RefreshCosmeticsPush.getDescriptor().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RefreshCosmeticsPush parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RefreshCosmeticsPush parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RefreshCosmeticsPush parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RefreshCosmeticsPush parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RefreshCosmeticsPush parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RefreshCosmeticsPush parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RefreshCosmeticsPush parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RefreshCosmeticsPush parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RefreshCosmeticsPush parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RefreshCosmeticsPush parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RefreshCosmeticsPush parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RefreshCosmeticsPush parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return RefreshCosmeticsPush.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(RefreshCosmeticsPush refreshCosmeticsPush) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(refreshCosmeticsPush);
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

    public static RefreshCosmeticsPush getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RefreshCosmeticsPush> parser() {
        return PARSER;
    }

    public Parser<RefreshCosmeticsPush> getParserForType() {
        return PARSER;
    }

    @Override
    public RefreshCosmeticsPush getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RefreshCosmeticsPushOrBuilder {
        public static final Descriptors.Descriptor getDescriptor() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_RefreshCosmeticsPush_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_RefreshCosmeticsPush_fieldAccessorTable.ensureFieldAccessorsInitialized(RefreshCosmeticsPush.class, Builder.class);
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
            return PushProto.internal_static_lunarclient_websocket_cosmetic_v2_RefreshCosmeticsPush_descriptor;
        }

        @Override
        public RefreshCosmeticsPush getDefaultInstanceForType() {
            return RefreshCosmeticsPush.getDefaultInstance();
        }

        @Override
        public RefreshCosmeticsPush build() {
            RefreshCosmeticsPush refreshCosmeticsPush = this.buildPartial();
            if (!refreshCosmeticsPush.isInitialized()) {
                throw Builder.newUninitializedMessageException(refreshCosmeticsPush);
            }
            return refreshCosmeticsPush;
        }

        @Override
        public RefreshCosmeticsPush buildPartial() {
            RefreshCosmeticsPush refreshCosmeticsPush = new RefreshCosmeticsPush(this);
            this.onBuilt();
            return refreshCosmeticsPush;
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
            if (message instanceof RefreshCosmeticsPush) {
                return this.mergeFrom((RefreshCosmeticsPush)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RefreshCosmeticsPush refreshCosmeticsPush) {
            if (refreshCosmeticsPush == RefreshCosmeticsPush.getDefaultInstance()) {
                return this;
            }
            this.mergeUnknownFields(refreshCosmeticsPush.getUnknownFields());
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

