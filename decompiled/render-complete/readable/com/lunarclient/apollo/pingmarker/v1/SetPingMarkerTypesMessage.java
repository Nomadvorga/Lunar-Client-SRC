/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.pingmarker.v1.SchemaProto;
import com.lunarclient.apollo.pingmarker.v1.SetPingMarkerTypeMessage;
import com.lunarclient.apollo.pingmarker.v1.SetPingMarkerTypeMessageOrBuilder;
import com.lunarclient.apollo.pingmarker.v1.SetPingMarkerTypesMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SetPingMarkerTypesMessage
extends GeneratedMessageV3
implements SetPingMarkerTypesMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int TYPES_FIELD_NUMBER = 1;
    private List<SetPingMarkerTypeMessage> types_;
    private byte memoizedIsInitialized = -1;
    private static final SetPingMarkerTypesMessage DEFAULT_INSTANCE = new SetPingMarkerTypesMessage();
    private static final Parser<SetPingMarkerTypesMessage> PARSER = new AbstractParser<SetPingMarkerTypesMessage>(){

        @Override
        public SetPingMarkerTypesMessage com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = SetPingMarkerTypesMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private SetPingMarkerTypesMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private SetPingMarkerTypesMessage() {
        super();
        this.types_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new SetPingMarkerTypesMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(SetPingMarkerTypesMessage.class, Builder.class);
    }

    @Override
    public List<SetPingMarkerTypeMessage> getTypesList() {
        return this.types_;
    }

    @Override
    public List<? extends SetPingMarkerTypeMessageOrBuilder> getTypesOrBuilderList() {
        return this.types_;
    }

    @Override
    public int getTypesCount() {
        return this.types_.size();
    }

    @Override
    public SetPingMarkerTypeMessage getTypes(int n) {
        return this.types_.get(n);
    }

    @Override
    public SetPingMarkerTypeMessageOrBuilder getTypesOrBuilder(int n) {
        return this.types_.get(n);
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
        for (int i = 0; i < this.types_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.types_.get(i));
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
        for (int i = 0; i < this.types_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.types_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof SetPingMarkerTypesMessage)) {
            return super.equals(object);
        }
        SetPingMarkerTypesMessage setPingMarkerTypesMessage = (SetPingMarkerTypesMessage)object;
        if (!this.getTypesList().equals(setPingMarkerTypesMessage.getTypesList())) {
            return false;
        }
        return this.getUnknownFields().equals(setPingMarkerTypesMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + SetPingMarkerTypesMessage.getDescriptor().hashCode();
        if (this.getTypesCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getTypesList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static SetPingMarkerTypesMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static SetPingMarkerTypesMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static SetPingMarkerTypesMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static SetPingMarkerTypesMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static SetPingMarkerTypesMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static SetPingMarkerTypesMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static SetPingMarkerTypesMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static SetPingMarkerTypesMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SetPingMarkerTypesMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetPingMarkerTypesMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SetPingMarkerTypesMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static SetPingMarkerTypesMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_newBuilderForType() {
        return SetPingMarkerTypesMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(SetPingMarkerTypesMessage setPingMarkerTypesMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_toBuilder().mergeFrom(setPingMarkerTypesMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static SetPingMarkerTypesMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<SetPingMarkerTypesMessage> parser() {
        return PARSER;
    }

    public Parser<SetPingMarkerTypesMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public SetPingMarkerTypesMessage com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements SetPingMarkerTypesMessageOrBuilder {
        private int bitField0_;
        private List<SetPingMarkerTypeMessage> types_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<SetPingMarkerTypeMessage, SetPingMarkerTypeMessage.Builder, SetPingMarkerTypeMessageOrBuilder> typesBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(SetPingMarkerTypesMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.typesBuilder_ == null) {
                this.types_ = Collections.emptyList();
            } else {
                this.types_ = null;
                this.typesBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_descriptor;
        }

        @Override
        public SetPingMarkerTypesMessage com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_getDefaultInstanceForType() {
            return SetPingMarkerTypesMessage.getDefaultInstance();
        }

        @Override
        public SetPingMarkerTypesMessage com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_build() {
            SetPingMarkerTypesMessage setPingMarkerTypesMessage = this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_buildPartial();
            if (!setPingMarkerTypesMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(setPingMarkerTypesMessage);
            }
            return setPingMarkerTypesMessage;
        }

        @Override
        public SetPingMarkerTypesMessage com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_buildPartial() {
            SetPingMarkerTypesMessage setPingMarkerTypesMessage = new SetPingMarkerTypesMessage(this);
            this.buildPartialRepeatedFields(setPingMarkerTypesMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(setPingMarkerTypesMessage);
            }
            this.onBuilt();
            return setPingMarkerTypesMessage;
        }

        private void buildPartialRepeatedFields(SetPingMarkerTypesMessage setPingMarkerTypesMessage) {
            if (this.typesBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.types_ = Collections.unmodifiableList(this.types_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                setPingMarkerTypesMessage.types_ = this.types_;
            } else {
                setPingMarkerTypesMessage.types_ = this.typesBuilder_.build();
            }
        }

        private void buildPartial0(SetPingMarkerTypesMessage setPingMarkerTypesMessage) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(Message message) {
            if (message instanceof SetPingMarkerTypesMessage) {
                return this.mergeFrom((SetPingMarkerTypesMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(SetPingMarkerTypesMessage setPingMarkerTypesMessage) {
            if (setPingMarkerTypesMessage == SetPingMarkerTypesMessage.getDefaultInstance()) {
                return this;
            }
            if (this.typesBuilder_ == null) {
                if (!setPingMarkerTypesMessage.types_.isEmpty()) {
                    if (this.types_.isEmpty()) {
                        this.types_ = setPingMarkerTypesMessage.types_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureTypesIsMutable();
                        this.types_.addAll(setPingMarkerTypesMessage.types_);
                    }
                    this.onChanged();
                }
            } else if (!setPingMarkerTypesMessage.types_.isEmpty()) {
                if (this.typesBuilder_.isEmpty()) {
                    this.typesBuilder_.dispose();
                    this.typesBuilder_ = null;
                    this.types_ = setPingMarkerTypesMessage.types_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.typesBuilder_ = alwaysUseFieldBuilders ? this.getTypesFieldBuilder() : null;
                } else {
                    this.typesBuilder_.addAllMessages(setPingMarkerTypesMessage.types_);
                }
            }
            this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeUnknownFields(setPingMarkerTypesMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            SetPingMarkerTypeMessage setPingMarkerTypeMessage = codedInputStream.readMessage(SetPingMarkerTypeMessage.parser(), extensionRegistryLite);
                            if (this.typesBuilder_ == null) {
                                this.ensureTypesIsMutable();
                                this.types_.add(setPingMarkerTypeMessage);
                                continue block9;
                            }
                            this.typesBuilder_.addMessage(setPingMarkerTypeMessage);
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

        private void ensureTypesIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.types_ = new ArrayList<SetPingMarkerTypeMessage>(this.types_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<SetPingMarkerTypeMessage> getTypesList() {
            if (this.typesBuilder_ == null) {
                return Collections.unmodifiableList(this.types_);
            }
            return this.typesBuilder_.getMessageList();
        }

        @Override
        public int getTypesCount() {
            if (this.typesBuilder_ == null) {
                return this.types_.size();
            }
            return this.typesBuilder_.getCount();
        }

        @Override
        public SetPingMarkerTypeMessage getTypes(int n) {
            if (this.typesBuilder_ == null) {
                return this.types_.get(n);
            }
            return this.typesBuilder_.getMessage(n);
        }

        public Builder setTypes(int n, SetPingMarkerTypeMessage setPingMarkerTypeMessage) {
            if (this.typesBuilder_ == null) {
                if (setPingMarkerTypeMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTypesIsMutable();
                this.types_.set(n, setPingMarkerTypeMessage);
                this.onChanged();
            } else {
                this.typesBuilder_.setMessage(n, setPingMarkerTypeMessage);
            }
            return this;
        }

        public Builder setTypes(int n, SetPingMarkerTypeMessage.Builder builder) {
            if (this.typesBuilder_ == null) {
                this.ensureTypesIsMutable();
                this.types_.set(n, builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_build());
                this.onChanged();
            } else {
                this.typesBuilder_.setMessage(n, builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_build());
            }
            return this;
        }

        public Builder addTypes(SetPingMarkerTypeMessage setPingMarkerTypeMessage) {
            if (this.typesBuilder_ == null) {
                if (setPingMarkerTypeMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTypesIsMutable();
                this.types_.add(setPingMarkerTypeMessage);
                this.onChanged();
            } else {
                this.typesBuilder_.addMessage(setPingMarkerTypeMessage);
            }
            return this;
        }

        public Builder addTypes(int n, SetPingMarkerTypeMessage setPingMarkerTypeMessage) {
            if (this.typesBuilder_ == null) {
                if (setPingMarkerTypeMessage == null) {
                    throw new NullPointerException();
                }
                this.ensureTypesIsMutable();
                this.types_.add(n, setPingMarkerTypeMessage);
                this.onChanged();
            } else {
                this.typesBuilder_.addMessage(n, setPingMarkerTypeMessage);
            }
            return this;
        }

        public Builder addTypes(SetPingMarkerTypeMessage.Builder builder) {
            if (this.typesBuilder_ == null) {
                this.ensureTypesIsMutable();
                this.types_.add(builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_build());
                this.onChanged();
            } else {
                this.typesBuilder_.addMessage(builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_build());
            }
            return this;
        }

        public Builder addTypes(int n, SetPingMarkerTypeMessage.Builder builder) {
            if (this.typesBuilder_ == null) {
                this.ensureTypesIsMutable();
                this.types_.add(n, builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_build());
                this.onChanged();
            } else {
                this.typesBuilder_.addMessage(n, builder.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypeMessage_build());
            }
            return this;
        }

        public Builder addAllTypes(Iterable<? extends SetPingMarkerTypeMessage> iterable) {
            if (this.typesBuilder_ == null) {
                this.ensureTypesIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.types_);
                this.onChanged();
            } else {
                this.typesBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearTypes() {
            if (this.typesBuilder_ == null) {
                this.types_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.typesBuilder_.clear();
            }
            return this;
        }

        public Builder removeTypes(int n) {
            if (this.typesBuilder_ == null) {
                this.ensureTypesIsMutable();
                this.types_.remove(n);
                this.onChanged();
            } else {
                this.typesBuilder_.remove(n);
            }
            return this;
        }

        public SetPingMarkerTypeMessage.Builder getTypesBuilder(int n) {
            return this.getTypesFieldBuilder().getBuilder(n);
        }

        @Override
        public SetPingMarkerTypeMessageOrBuilder getTypesOrBuilder(int n) {
            if (this.typesBuilder_ == null) {
                return this.types_.get(n);
            }
            return this.typesBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends SetPingMarkerTypeMessageOrBuilder> getTypesOrBuilderList() {
            if (this.typesBuilder_ != null) {
                return this.typesBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.types_);
        }

        public SetPingMarkerTypeMessage.Builder addTypesBuilder() {
            return this.getTypesFieldBuilder().addBuilder(SetPingMarkerTypeMessage.getDefaultInstance());
        }

        public SetPingMarkerTypeMessage.Builder addTypesBuilder(int n) {
            return this.getTypesFieldBuilder().addBuilder(n, SetPingMarkerTypeMessage.getDefaultInstance());
        }

        public List<SetPingMarkerTypeMessage.Builder> getTypesBuilderList() {
            return this.getTypesFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<SetPingMarkerTypeMessage, SetPingMarkerTypeMessage.Builder, SetPingMarkerTypeMessageOrBuilder> getTypesFieldBuilder() {
            if (this.typesBuilder_ == null) {
                this.typesBuilder_ = new RepeatedFieldBuilderV3(this.types_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.types_ = null;
            }
            return this.typesBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_pingmarker_v1_SetPingMarkerTypesMessage$Builder_clone();
        }
    }
}

