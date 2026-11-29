/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.staffmod.v1;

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
import com.lunarclient.apollo.staffmod.v1.EnableStaffModsMessageOrBuilder;
import com.lunarclient.apollo.staffmod.v1.SchemaProto;
import com.lunarclient.apollo.staffmod.v1.StaffMod;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EnableStaffModsMessage
extends GeneratedMessageV3
implements EnableStaffModsMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int STAFF_MODS_FIELD_NUMBER = 1;
    private List<Integer> staffMods_;
    private static final Internal.ListAdapter.Converter<Integer, StaffMod> staffMods_converter_ = new Internal.ListAdapter.Converter<Integer, StaffMod>(){

        @Override
        public StaffMod convert(Integer n) {
            StaffMod staffMod = StaffMod.forNumber(n);
            return staffMod == null ? StaffMod.UNRECOGNIZED : staffMod;
        }

        @Override
        public Object convert(Object object) {
            return this.convert((Integer)object);
        }
    };
    private int staffModsMemoizedSerializedSize;
    private byte memoizedIsInitialized = -1;
    private static final EnableStaffModsMessage DEFAULT_INSTANCE = new EnableStaffModsMessage();
    private static final Parser<EnableStaffModsMessage> PARSER = new AbstractParser<EnableStaffModsMessage>(){

        @Override
        public EnableStaffModsMessage com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = EnableStaffModsMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private EnableStaffModsMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private EnableStaffModsMessage() {
        super();
        this.staffMods_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new EnableStaffModsMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EnableStaffModsMessage.class, Builder.class);
    }

    @Override
    public List<StaffMod> getStaffModsList() {
        return new Internal.ListAdapter<Integer, StaffMod>(this.staffMods_, staffMods_converter_);
    }

    @Override
    public int getStaffModsCount() {
        return this.staffMods_.size();
    }

    @Override
    public StaffMod getStaffMods(int n) {
        return staffMods_converter_.convert(this.staffMods_.get(n));
    }

    @Override
    public List<Integer> getStaffModsValueList() {
        return this.staffMods_;
    }

    @Override
    public int getStaffModsValue(int n) {
        return this.staffMods_.get(n);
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
        this.getSerializedSize();
        if (this.getStaffModsList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(10);
            codedOutputStream.writeUInt32NoTag(this.staffModsMemoizedSerializedSize);
        }
        for (int i = 0; i < this.staffMods_.size(); ++i) {
            codedOutputStream.writeEnumNoTag(this.staffMods_.get(i));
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
        int n2 = 0;
        for (int i = 0; i < this.staffMods_.size(); ++i) {
            n2 += CodedOutputStream.computeEnumSizeNoTag(this.staffMods_.get(i));
        }
        n += n2;
        if (!this.getStaffModsList().isEmpty()) {
            ++n;
            n += CodedOutputStream.computeUInt32SizeNoTag(n2);
        }
        this.staffModsMemoizedSerializedSize = n2;
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof EnableStaffModsMessage)) {
            return super.equals(object);
        }
        EnableStaffModsMessage enableStaffModsMessage = (EnableStaffModsMessage)object;
        if (!this.staffMods_.equals(enableStaffModsMessage.staffMods_)) {
            return false;
        }
        return this.getUnknownFields().equals(enableStaffModsMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + EnableStaffModsMessage.getDescriptor().hashCode();
        if (this.getStaffModsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.staffMods_.hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static EnableStaffModsMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static EnableStaffModsMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static EnableStaffModsMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static EnableStaffModsMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static EnableStaffModsMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static EnableStaffModsMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static EnableStaffModsMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static EnableStaffModsMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EnableStaffModsMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static EnableStaffModsMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static EnableStaffModsMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static EnableStaffModsMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_newBuilderForType() {
        return EnableStaffModsMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(EnableStaffModsMessage enableStaffModsMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_toBuilder().mergeFrom(enableStaffModsMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static EnableStaffModsMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EnableStaffModsMessage> parser() {
        return PARSER;
    }

    public Parser<EnableStaffModsMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public EnableStaffModsMessage com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements EnableStaffModsMessageOrBuilder {
        private int bitField0_;
        private List<Integer> staffMods_ = Collections.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(EnableStaffModsMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.staffMods_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_descriptor;
        }

        @Override
        public EnableStaffModsMessage com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_getDefaultInstanceForType() {
            return EnableStaffModsMessage.getDefaultInstance();
        }

        @Override
        public EnableStaffModsMessage com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_build() {
            EnableStaffModsMessage enableStaffModsMessage = this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_buildPartial();
            if (!enableStaffModsMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(enableStaffModsMessage);
            }
            return enableStaffModsMessage;
        }

        @Override
        public EnableStaffModsMessage com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_buildPartial() {
            EnableStaffModsMessage enableStaffModsMessage = new EnableStaffModsMessage(this);
            this.buildPartialRepeatedFields(enableStaffModsMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(enableStaffModsMessage);
            }
            this.onBuilt();
            return enableStaffModsMessage;
        }

        private void buildPartialRepeatedFields(EnableStaffModsMessage enableStaffModsMessage) {
            if ((this.bitField0_ & 1) != 0) {
                this.staffMods_ = Collections.unmodifiableList(this.staffMods_);
                this.bitField0_ &= 0xFFFFFFFE;
            }
            enableStaffModsMessage.staffMods_ = this.staffMods_;
        }

        private void buildPartial0(EnableStaffModsMessage enableStaffModsMessage) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(Message message) {
            if (message instanceof EnableStaffModsMessage) {
                return this.mergeFrom((EnableStaffModsMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(EnableStaffModsMessage enableStaffModsMessage) {
            if (enableStaffModsMessage == EnableStaffModsMessage.getDefaultInstance()) {
                return this;
            }
            if (!enableStaffModsMessage.staffMods_.isEmpty()) {
                if (this.staffMods_.isEmpty()) {
                    this.staffMods_ = enableStaffModsMessage.staffMods_;
                    this.bitField0_ &= 0xFFFFFFFE;
                } else {
                    this.ensureStaffModsIsMutable();
                    this.staffMods_.addAll(enableStaffModsMessage.staffMods_);
                }
                this.onChanged();
            }
            this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeUnknownFields(enableStaffModsMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            int n2 = codedInputStream.readEnum();
                            this.ensureStaffModsIsMutable();
                            this.staffMods_.add(n2);
                            continue block10;
                        }
                        case 10: {
                            int n2 = codedInputStream.readRawVarint32();
                            int n3 = codedInputStream.pushLimit(n2);
                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                int n4 = codedInputStream.readEnum();
                                this.ensureStaffModsIsMutable();
                                this.staffMods_.add(n4);
                            }
                            codedInputStream.popLimit(n3);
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

        private void ensureStaffModsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.staffMods_ = new ArrayList<Integer>(this.staffMods_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<StaffMod> getStaffModsList() {
            return new Internal.ListAdapter(this.staffMods_, staffMods_converter_);
        }

        @Override
        public int getStaffModsCount() {
            return this.staffMods_.size();
        }

        @Override
        public StaffMod getStaffMods(int n) {
            return (StaffMod)staffMods_converter_.convert(this.staffMods_.get(n));
        }

        public Builder setStaffMods(int n, StaffMod staffMod) {
            if (staffMod == null) {
                throw new NullPointerException();
            }
            this.ensureStaffModsIsMutable();
            this.staffMods_.set(n, staffMod.getNumber());
            this.onChanged();
            return this;
        }

        public Builder addStaffMods(StaffMod staffMod) {
            if (staffMod == null) {
                throw new NullPointerException();
            }
            this.ensureStaffModsIsMutable();
            this.staffMods_.add(staffMod.getNumber());
            this.onChanged();
            return this;
        }

        public Builder addAllStaffMods(Iterable<? extends StaffMod> iterable) {
            this.ensureStaffModsIsMutable();
            for (StaffMod staffMod : iterable) {
                this.staffMods_.add(staffMod.getNumber());
            }
            this.onChanged();
            return this;
        }

        public Builder clearStaffMods() {
            this.staffMods_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        @Override
        public List<Integer> getStaffModsValueList() {
            return Collections.unmodifiableList(this.staffMods_);
        }

        @Override
        public int getStaffModsValue(int n) {
            return this.staffMods_.get(n);
        }

        public Builder setStaffModsValue(int n, int n2) {
            this.ensureStaffModsIsMutable();
            this.staffMods_.set(n, n2);
            this.onChanged();
            return this;
        }

        public Builder addStaffModsValue(int n) {
            this.ensureStaffModsIsMutable();
            this.staffMods_.add(n);
            this.onChanged();
            return this;
        }

        public Builder addAllStaffModsValue(Iterable<Integer> iterable) {
            this.ensureStaffModsIsMutable();
            for (int n : iterable) {
                this.staffMods_.add(n);
            }
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_staffmod_v1_EnableStaffModsMessage$Builder_clone();
        }
    }
}

