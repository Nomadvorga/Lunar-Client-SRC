/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.staffmod.v1;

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
import com.lunarclient.apollo.staffmod.v1.DisableStaffModsMessageOrBuilder;
import com.lunarclient.apollo.staffmod.v1.SchemaProto;
import com.lunarclient.apollo.staffmod.v1.StaffMod;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DisableStaffModsMessage
extends GeneratedMessageV3
implements DisableStaffModsMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int STAFF_MODS_FIELD_NUMBER = 1;
    private List<Integer> staffMods_;
    private static final Internal.ListAdapter.Converter<Integer, StaffMod> staffMods_converter_ = new Internal.ListAdapter.Converter<Integer, StaffMod>(){

        @Override
        public StaffMod convert(Integer n) {
            StaffMod staffMod = StaffMod.forNumber(n);
            return staffMod == null ? StaffMod.UNRECOGNIZED : staffMod;
        }
    };
    private int staffModsMemoizedSerializedSize;
    private byte memoizedIsInitialized = (byte)-1;
    private static final DisableStaffModsMessage DEFAULT_INSTANCE = new DisableStaffModsMessage();
    private static final Parser<DisableStaffModsMessage> PARSER = new AbstractParser<DisableStaffModsMessage>(){

        @Override
        public DisableStaffModsMessage parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisableStaffModsMessage.newBuilder();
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

    private DisableStaffModsMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisableStaffModsMessage() {
        super();
        this.staffMods_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisableStaffModsMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisableStaffModsMessage.class, Builder.class);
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
        if (!(object instanceof DisableStaffModsMessage)) {
            return super.equals(object);
        }
        DisableStaffModsMessage disableStaffModsMessage = (DisableStaffModsMessage)object;
        if (!this.staffMods_.equals(disableStaffModsMessage.staffMods_)) {
            return false;
        }
        return this.getUnknownFields().equals(disableStaffModsMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisableStaffModsMessage.getDescriptor().hashCode();
        if (this.getStaffModsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.staffMods_.hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisableStaffModsMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisableStaffModsMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisableStaffModsMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisableStaffModsMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisableStaffModsMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisableStaffModsMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisableStaffModsMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisableStaffModsMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisableStaffModsMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisableStaffModsMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisableStaffModsMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisableStaffModsMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return DisableStaffModsMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(DisableStaffModsMessage disableStaffModsMessage) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(disableStaffModsMessage);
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

    public static DisableStaffModsMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisableStaffModsMessage> parser() {
        return PARSER;
    }

    public Parser<DisableStaffModsMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisableStaffModsMessage getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisableStaffModsMessageOrBuilder {
        private int bitField0_;
        private List<Integer> staffMods_ = Collections.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisableStaffModsMessage.class, Builder.class);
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
            this.staffMods_ = Collections.emptyList();
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_staffmod_v1_DisableStaffModsMessage_descriptor;
        }

        @Override
        public DisableStaffModsMessage getDefaultInstanceForType() {
            return DisableStaffModsMessage.getDefaultInstance();
        }

        @Override
        public DisableStaffModsMessage build() {
            DisableStaffModsMessage disableStaffModsMessage = this.buildPartial();
            if (!disableStaffModsMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(disableStaffModsMessage);
            }
            return disableStaffModsMessage;
        }

        @Override
        public DisableStaffModsMessage buildPartial() {
            DisableStaffModsMessage disableStaffModsMessage = new DisableStaffModsMessage(this);
            this.buildPartialRepeatedFields(disableStaffModsMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(disableStaffModsMessage);
            }
            this.onBuilt();
            return disableStaffModsMessage;
        }

        private void buildPartialRepeatedFields(DisableStaffModsMessage disableStaffModsMessage) {
            if ((this.bitField0_ & 1) != 0) {
                this.staffMods_ = Collections.unmodifiableList(this.staffMods_);
                this.bitField0_ &= 0xFFFFFFFE;
            }
            disableStaffModsMessage.staffMods_ = this.staffMods_;
        }

        private void buildPartial0(DisableStaffModsMessage disableStaffModsMessage) {
            int n = this.bitField0_;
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
            if (message instanceof DisableStaffModsMessage) {
                return this.mergeFrom((DisableStaffModsMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisableStaffModsMessage disableStaffModsMessage) {
            if (disableStaffModsMessage == DisableStaffModsMessage.getDefaultInstance()) {
                return this;
            }
            if (!disableStaffModsMessage.staffMods_.isEmpty()) {
                if (this.staffMods_.isEmpty()) {
                    this.staffMods_ = disableStaffModsMessage.staffMods_;
                    this.bitField0_ &= 0xFFFFFFFE;
                } else {
                    this.ensureStaffModsIsMutable();
                    this.staffMods_.addAll(disableStaffModsMessage.staffMods_);
                }
                this.onChanged();
            }
            this.mergeUnknownFields(disableStaffModsMessage.getUnknownFields());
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
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

