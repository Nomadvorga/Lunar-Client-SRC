/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Icon;
import com.lunarclient.apollo.common.v1.IconOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.SchemaProto;
import com.lunarclient.apollo.pingmarker.v1.SetPingMarkerTypeMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class SetPingMarkerTypeMessage
extends GeneratedMessageV3
implements SetPingMarkerTypeMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    private volatile Object id_ = "";
    public static final int ICON_FIELD_NUMBER = 2;
    private Icon icon_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final SetPingMarkerTypeMessage DEFAULT_INSTANCE = new SetPingMarkerTypeMessage();
    private static final Parser<SetPingMarkerTypeMessage> PARSER = new AbstractParser<SetPingMarkerTypeMessage>(){

        @Override
        public SetPingMarkerTypeMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = SetPingMarkerTypeMessage.newBuilder();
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

    private SetPingMarkerTypeMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private SetPingMarkerTypeMessage() {
        super();
        this.id_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new SetPingMarkerTypeMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(SetPingMarkerTypeMessage.class, Builder.class);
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
    public boolean hasIcon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Icon getIcon() {
        return this.icon_ == null ? Icon.getDefaultInstance() : this.icon_;
    }

    @Override
    public IconOrBuilder getIconOrBuilder() {
        return this.icon_ == null ? Icon.getDefaultInstance() : this.icon_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getIcon());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getIcon());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SetPingMarkerTypeMessage)) {
            return super.equals(object);
        }
        SetPingMarkerTypeMessage setPingMarkerTypeMessage = (SetPingMarkerTypeMessage)object;
        if (!this.getId().equals(setPingMarkerTypeMessage.getId())) {
            return false;
        }
        if (this.hasIcon() != setPingMarkerTypeMessage.hasIcon()) {
            return false;
        }
        if (this.hasIcon() && !this.getIcon().equals(setPingMarkerTypeMessage.getIcon())) {
            return false;
        }
        return this.getUnknownFields().equals(setPingMarkerTypeMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + SetPingMarkerTypeMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId().hashCode();
        if (this.hasIcon()) {
            n = 37 * n + 2;
            n = 53 * n + this.getIcon().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static SetPingMarkerTypeMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static SetPingMarkerTypeMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static SetPingMarkerTypeMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static SetPingMarkerTypeMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static SetPingMarkerTypeMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static SetPingMarkerTypeMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static SetPingMarkerTypeMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static SetPingMarkerTypeMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SetPingMarkerTypeMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetPingMarkerTypeMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SetPingMarkerTypeMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static SetPingMarkerTypeMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return SetPingMarkerTypeMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(SetPingMarkerTypeMessage setPingMarkerTypeMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setPingMarkerTypeMessage);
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

    public static SetPingMarkerTypeMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<SetPingMarkerTypeMessage> parser() {
        return PARSER;
    }

    public Parser<SetPingMarkerTypeMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public SetPingMarkerTypeMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements SetPingMarkerTypeMessageOrBuilder {
        private int bitField0_;
        private Object id_ = "";
        private Icon icon_;
        private SingleFieldBuilderV3<Icon, Icon.Builder, IconOrBuilder> iconBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(SetPingMarkerTypeMessage.class, Builder.class);
        }

        private Builder() {
            super();
            this.maybeForceBuilderInitialization();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (alwaysUseFieldBuilders) {
                this.getIconFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = "";
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_descriptor;
        }

        @Override
        public SetPingMarkerTypeMessage getDefaultInstanceForType() {
            return SetPingMarkerTypeMessage.getDefaultInstance();
        }

        @Override
        public SetPingMarkerTypeMessage build() {
            SetPingMarkerTypeMessage setPingMarkerTypeMessage = this.buildPartial();
            if (!setPingMarkerTypeMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(setPingMarkerTypeMessage);
            }
            return setPingMarkerTypeMessage;
        }

        @Override
        public SetPingMarkerTypeMessage buildPartial() {
            SetPingMarkerTypeMessage setPingMarkerTypeMessage = new SetPingMarkerTypeMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(setPingMarkerTypeMessage);
            }
            this.onBuilt();
            return setPingMarkerTypeMessage;
        }

        private void buildPartial0(SetPingMarkerTypeMessage setPingMarkerTypeMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                setPingMarkerTypeMessage.id_ = this.id_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                setPingMarkerTypeMessage.icon_ = this.iconBuilder_ == null ? this.icon_ : this.iconBuilder_.build();
                n2 |= 1;
            }
            SetPingMarkerTypeMessage setPingMarkerTypeMessage2 = setPingMarkerTypeMessage;
            setPingMarkerTypeMessage2.bitField0_ = setPingMarkerTypeMessage2.bitField0_ | n2;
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
            if (message instanceof SetPingMarkerTypeMessage) {
                return this.mergeFrom((SetPingMarkerTypeMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(SetPingMarkerTypeMessage setPingMarkerTypeMessage) {
            if (setPingMarkerTypeMessage == SetPingMarkerTypeMessage.getDefaultInstance()) {
                return this;
            }
            if (!setPingMarkerTypeMessage.getId().isEmpty()) {
                this.id_ = setPingMarkerTypeMessage.id_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (setPingMarkerTypeMessage.hasIcon()) {
                this.mergeIcon(setPingMarkerTypeMessage.getIcon());
            }
            this.mergeUnknownFields(setPingMarkerTypeMessage.getUnknownFields());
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
                        case 10: {
                            this.id_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getIconFieldBuilder().getBuilder(), extensionRegistryLite);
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
            this.id_ = SetPingMarkerTypeMessage.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            SetPingMarkerTypeMessage.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasIcon() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public Icon getIcon() {
            if (this.iconBuilder_ == null) {
                return this.icon_ == null ? Icon.getDefaultInstance() : this.icon_;
            }
            return this.iconBuilder_.getMessage();
        }

        public Builder setIcon(Icon icon) {
            if (this.iconBuilder_ == null) {
                if (icon == null) {
                    throw new NullPointerException();
                }
                this.icon_ = icon;
            } else {
                this.iconBuilder_.setMessage(icon);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setIcon(Icon.Builder builder) {
            if (this.iconBuilder_ == null) {
                this.icon_ = builder.build();
            } else {
                this.iconBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeIcon(Icon icon) {
            if (this.iconBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.icon_ != null && this.icon_ != Icon.getDefaultInstance()) {
                    this.getIconBuilder().mergeFrom(icon);
                } else {
                    this.icon_ = icon;
                }
            } else {
                this.iconBuilder_.mergeFrom(icon);
            }
            if (this.icon_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearIcon() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.icon_ = null;
            if (this.iconBuilder_ != null) {
                this.iconBuilder_.dispose();
                this.iconBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Icon.Builder getIconBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getIconFieldBuilder().getBuilder();
        }

        @Override
        public IconOrBuilder getIconOrBuilder() {
            if (this.iconBuilder_ != null) {
                return this.iconBuilder_.getMessageOrBuilder();
            }
            return this.icon_ == null ? Icon.getDefaultInstance() : this.icon_;
        }

        private SingleFieldBuilderV3<Icon, Icon.Builder, IconOrBuilder> getIconFieldBuilder() {
            if (this.iconBuilder_ == null) {
                this.iconBuilder_ = new SingleFieldBuilderV3(this.getIcon(), this.getParentForChildren(), this.isClean());
                this.icon_ = null;
            }
            return this.iconBuilder_;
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

