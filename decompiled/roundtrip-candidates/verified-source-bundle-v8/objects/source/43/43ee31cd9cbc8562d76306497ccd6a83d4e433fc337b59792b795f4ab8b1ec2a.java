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
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.evnt.v1.CloseGuiMessageOrBuilder;
import com.lunarclient.apollo.evnt.v1.GuiProto;
import com.lunarclient.apollo.evnt.v1.GuiType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class CloseGuiMessage
extends GeneratedMessageV3
implements CloseGuiMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int GUI_TYPE_FIELD_NUMBER = 1;
    private int guiType_ = 0;
    private byte memoizedIsInitialized = (byte)-1;
    private static final CloseGuiMessage DEFAULT_INSTANCE = new CloseGuiMessage();
    private static final Parser<CloseGuiMessage> PARSER = new AbstractParser<CloseGuiMessage>(){

        @Override
        public CloseGuiMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = CloseGuiMessage.newBuilder();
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

    private CloseGuiMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private CloseGuiMessage() {
        super();
        this.guiType_ = 0;
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new CloseGuiMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return GuiProto.internal_static_lunarclient_apollo_evnt_v1_CloseGuiMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return GuiProto.internal_static_lunarclient_apollo_evnt_v1_CloseGuiMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(CloseGuiMessage.class, Builder.class);
    }

    @Override
    public int getGuiTypeValue() {
        return this.guiType_;
    }

    @Override
    public GuiType getGuiType() {
        GuiType guiType = GuiType.forNumber(this.guiType_);
        return guiType == null ? GuiType.UNRECOGNIZED : guiType;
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
        if (this.guiType_ != GuiType.GUI_TYPE_UNSPECIFIED.getNumber()) {
            codedOutputStream.writeEnum(1, this.guiType_);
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
        if (this.guiType_ != GuiType.GUI_TYPE_UNSPECIFIED.getNumber()) {
            n += CodedOutputStream.computeEnumSize(1, this.guiType_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CloseGuiMessage)) {
            return super.equals(object);
        }
        CloseGuiMessage closeGuiMessage = (CloseGuiMessage)object;
        if (this.guiType_ != closeGuiMessage.guiType_) {
            return false;
        }
        return this.getUnknownFields().equals(closeGuiMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + CloseGuiMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.guiType_;
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static CloseGuiMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static CloseGuiMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CloseGuiMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static CloseGuiMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static CloseGuiMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static CloseGuiMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static CloseGuiMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static CloseGuiMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CloseGuiMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CloseGuiMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CloseGuiMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CloseGuiMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return CloseGuiMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(CloseGuiMessage closeGuiMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(closeGuiMessage);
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

    public static CloseGuiMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<CloseGuiMessage> parser() {
        return PARSER;
    }

    public Parser<CloseGuiMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public CloseGuiMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements CloseGuiMessageOrBuilder {
        private int bitField0_;
        private int guiType_ = 0;

        public static final Descriptors.Descriptor getDescriptor() {
            return GuiProto.internal_static_lunarclient_apollo_evnt_v1_CloseGuiMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return GuiProto.internal_static_lunarclient_apollo_evnt_v1_CloseGuiMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(CloseGuiMessage.class, Builder.class);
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
            this.guiType_ = 0;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return GuiProto.internal_static_lunarclient_apollo_evnt_v1_CloseGuiMessage_descriptor;
        }

        @Override
        public CloseGuiMessage getDefaultInstanceForType() {
            return CloseGuiMessage.getDefaultInstance();
        }

        @Override
        public CloseGuiMessage build() {
            CloseGuiMessage closeGuiMessage = this.buildPartial();
            if (!closeGuiMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(closeGuiMessage);
            }
            return closeGuiMessage;
        }

        @Override
        public CloseGuiMessage buildPartial() {
            CloseGuiMessage closeGuiMessage = new CloseGuiMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(closeGuiMessage);
            }
            this.onBuilt();
            return closeGuiMessage;
        }

        private void buildPartial0(CloseGuiMessage closeGuiMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                closeGuiMessage.guiType_ = this.guiType_;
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
            if (message instanceof CloseGuiMessage) {
                return this.mergeFrom((CloseGuiMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CloseGuiMessage closeGuiMessage) {
            if (closeGuiMessage == CloseGuiMessage.getDefaultInstance()) {
                return this;
            }
            if (closeGuiMessage.guiType_ != 0) {
                this.setGuiTypeValue(closeGuiMessage.getGuiTypeValue());
            }
            this.mergeUnknownFields(closeGuiMessage.getUnknownFields());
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
                        case 8: {
                            this.guiType_ = codedInputStream.readEnum();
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
        public int getGuiTypeValue() {
            return this.guiType_;
        }

        public Builder setGuiTypeValue(int n) {
            this.guiType_ = n;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public GuiType getGuiType() {
            GuiType guiType = GuiType.forNumber(this.guiType_);
            return guiType == null ? GuiType.UNRECOGNIZED : guiType;
        }

        public Builder setGuiType(GuiType guiType) {
            if (guiType == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.guiType_ = guiType.getNumber();
            this.onChanged();
            return this;
        }

        public Builder clearGuiType() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.guiType_ = 0;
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

