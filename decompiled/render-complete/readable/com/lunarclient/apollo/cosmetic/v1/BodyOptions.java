/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.cosmetic.v1;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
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
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.cosmetic.v1.BodyOptionsOrBuilder;
import com.lunarclient.apollo.cosmetic.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BodyOptions
extends GeneratedMessageV3
implements BodyOptionsOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int SHOW_OVER_CHESTPLATE_FIELD_NUMBER = 1;
    private boolean showOverChestplate_ = false;
    public static final int SHOW_OVER_LEGGINGS_FIELD_NUMBER = 2;
    private boolean showOverLeggings_ = false;
    public static final int SHOW_OVER_BOOTS_FIELD_NUMBER = 3;
    private boolean showOverBoots_ = false;
    private byte memoizedIsInitialized = -1;
    private static final BodyOptions DEFAULT_INSTANCE = new BodyOptions();
    private static final Parser<BodyOptions> PARSER = new AbstractParser<BodyOptions>(){

        @Override
        public BodyOptions com_lunarclient_apollo_cosmetic_v1_BodyOptions_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = BodyOptions.newBuilder();
            try {
                builder.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial());
            }
            return builder.com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private BodyOptions(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private BodyOptions() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new BodyOptions();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_BodyOptions_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_BodyOptions_fieldAccessorTable.ensureFieldAccessorsInitialized(BodyOptions.class, Builder.class);
    }

    @Override
    public boolean getShowOverChestplate() {
        return this.showOverChestplate_;
    }

    @Override
    public boolean getShowOverLeggings() {
        return this.showOverLeggings_;
    }

    @Override
    public boolean getShowOverBoots() {
        return this.showOverBoots_;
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
        if (this.showOverChestplate_) {
            codedOutputStream.writeBool(1, this.showOverChestplate_);
        }
        if (this.showOverLeggings_) {
            codedOutputStream.writeBool(2, this.showOverLeggings_);
        }
        if (this.showOverBoots_) {
            codedOutputStream.writeBool(3, this.showOverBoots_);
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
        if (this.showOverChestplate_) {
            n += CodedOutputStream.computeBoolSize(1, this.showOverChestplate_);
        }
        if (this.showOverLeggings_) {
            n += CodedOutputStream.computeBoolSize(2, this.showOverLeggings_);
        }
        if (this.showOverBoots_) {
            n += CodedOutputStream.computeBoolSize(3, this.showOverBoots_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof BodyOptions)) {
            return super.equals(object);
        }
        BodyOptions bodyOptions = (BodyOptions)object;
        if (this.getShowOverChestplate() != bodyOptions.getShowOverChestplate()) {
            return false;
        }
        if (this.getShowOverLeggings() != bodyOptions.getShowOverLeggings()) {
            return false;
        }
        if (this.getShowOverBoots() != bodyOptions.getShowOverBoots()) {
            return false;
        }
        return this.getUnknownFields().equals(bodyOptions.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + BodyOptions.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + Internal.hashBoolean(this.getShowOverChestplate());
        n = 37 * n + 2;
        n = 53 * n + Internal.hashBoolean(this.getShowOverLeggings());
        n = 37 * n + 3;
        n = 53 * n + Internal.hashBoolean(this.getShowOverBoots());
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static BodyOptions parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static BodyOptions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static BodyOptions parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static BodyOptions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static BodyOptions parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static BodyOptions parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static BodyOptions parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static BodyOptions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BodyOptions parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static BodyOptions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BodyOptions parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static BodyOptions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_newBuilderForType() {
        return BodyOptions.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_toBuilder();
    }

    public static Builder newBuilder(BodyOptions bodyOptions) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_toBuilder().mergeFrom(bodyOptions);
    }

    @Override
    public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static BodyOptions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<BodyOptions> parser() {
        return PARSER;
    }

    public Parser<BodyOptions> getParserForType() {
        return PARSER;
    }

    @Override
    public BodyOptions com_lunarclient_apollo_cosmetic_v1_BodyOptions_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements BodyOptionsOrBuilder {
        private int bitField0_;
        private boolean showOverChestplate_;
        private boolean showOverLeggings_;
        private boolean showOverBoots_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_BodyOptions_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_BodyOptions_fieldAccessorTable.ensureFieldAccessorsInitialized(BodyOptions.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.showOverChestplate_ = false;
            this.showOverLeggings_ = false;
            this.showOverBoots_ = false;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_cosmetic_v1_BodyOptions_descriptor;
        }

        @Override
        public BodyOptions com_lunarclient_apollo_cosmetic_v1_BodyOptions_getDefaultInstanceForType() {
            return BodyOptions.getDefaultInstance();
        }

        @Override
        public BodyOptions com_lunarclient_apollo_cosmetic_v1_BodyOptions_build() {
            BodyOptions bodyOptions = this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial();
            if (!bodyOptions.isInitialized()) {
                throw Builder.newUninitializedMessageException(bodyOptions);
            }
            return bodyOptions;
        }

        @Override
        public BodyOptions com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial() {
            BodyOptions bodyOptions = new BodyOptions(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(bodyOptions);
            }
            this.onBuilt();
            return bodyOptions;
        }

        private void buildPartial0(BodyOptions bodyOptions) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                bodyOptions.showOverChestplate_ = this.showOverChestplate_;
            }
            if ((n & 2) != 0) {
                bodyOptions.showOverLeggings_ = this.showOverLeggings_;
            }
            if ((n & 4) != 0) {
                bodyOptions.showOverBoots_ = this.showOverBoots_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(Message message) {
            if (message instanceof BodyOptions) {
                return this.mergeFrom((BodyOptions)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(BodyOptions bodyOptions) {
            if (bodyOptions == BodyOptions.getDefaultInstance()) {
                return this;
            }
            if (bodyOptions.getShowOverChestplate()) {
                this.setShowOverChestplate(bodyOptions.getShowOverChestplate());
            }
            if (bodyOptions.getShowOverLeggings()) {
                this.setShowOverLeggings(bodyOptions.getShowOverLeggings());
            }
            if (bodyOptions.getShowOverBoots()) {
                this.setShowOverBoots(bodyOptions.getShowOverBoots());
            }
            this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeUnknownFields(bodyOptions.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block11: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block11;
                        }
                        case 8: {
                            this.showOverChestplate_ = codedInputStream.readBool();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 16: {
                            this.showOverLeggings_ = codedInputStream.readBool();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 24: {
                            this.showOverBoots_ = codedInputStream.readBool();
                            this.bitField0_ |= 4;
                            continue block11;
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
        public boolean getShowOverChestplate() {
            return this.showOverChestplate_;
        }

        public Builder setShowOverChestplate(boolean bl) {
            this.showOverChestplate_ = bl;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverChestplate() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.showOverChestplate_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverLeggings() {
            return this.showOverLeggings_;
        }

        public Builder setShowOverLeggings(boolean bl) {
            this.showOverLeggings_ = bl;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverLeggings() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.showOverLeggings_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowOverBoots() {
            return this.showOverBoots_;
        }

        public Builder setShowOverBoots(boolean bl) {
            this.showOverBoots_ = bl;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearShowOverBoots() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.showOverBoots_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_cosmetic_v1_BodyOptions$Builder_clone();
        }
    }
}

