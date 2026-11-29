/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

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
import com.lunarclient.common.v1.RadioProto;
import com.lunarclient.common.v1.RadioStationOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RadioStation
extends GeneratedMessageV3
implements RadioStationOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int NAME_FIELD_NUMBER = 1;
    private volatile Object name_ = "";
    public static final int DESCRIPTION_FIELD_NUMBER = 2;
    private volatile Object description_ = "";
    public static final int STATION_ID_FIELD_NUMBER = 3;
    private volatile Object stationId_ = "";
    public static final int IMAGE_URL_FIELD_NUMBER = 4;
    private volatile Object imageUrl_ = "";
    private byte memoizedIsInitialized = (byte)-1;
    private static final RadioStation DEFAULT_INSTANCE = new RadioStation();
    private static final Parser<RadioStation> PARSER = new AbstractParser<RadioStation>(){

        @Override
        public RadioStation parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RadioStation.newBuilder();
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

    private RadioStation(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RadioStation() {
        super();
        this.name_ = "";
        this.description_ = "";
        this.stationId_ = "";
        this.imageUrl_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RadioStation();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return RadioProto.internal_static_lunarclient_common_v1_RadioStation_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return RadioProto.internal_static_lunarclient_common_v1_RadioStation_fieldAccessorTable.ensureFieldAccessorsInitialized(RadioStation.class, Builder.class);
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
    public String getDescription() {
        Object object = this.description_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.description_ = string;
        return string;
    }

    @Override
    public ByteString getDescriptionBytes() {
        Object object = this.description_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.description_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getStationId() {
        Object object = this.stationId_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.stationId_ = string;
        return string;
    }

    @Override
    public ByteString getStationIdBytes() {
        Object object = this.stationId_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.stationId_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getImageUrl() {
        Object object = this.imageUrl_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.imageUrl_ = string;
        return string;
    }

    @Override
    public ByteString getImageUrlBytes() {
        Object object = this.imageUrl_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.imageUrl_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.description_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.description_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.stationId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.stationId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.imageUrl_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.imageUrl_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.description_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.description_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.stationId_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.stationId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.imageUrl_)) {
            n += GeneratedMessageV3.computeStringSize(4, this.imageUrl_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RadioStation)) {
            return super.equals(object);
        }
        RadioStation radioStation = (RadioStation)object;
        if (!this.getName().equals(radioStation.getName())) {
            return false;
        }
        if (!this.getDescription().equals(radioStation.getDescription())) {
            return false;
        }
        if (!this.getStationId().equals(radioStation.getStationId())) {
            return false;
        }
        if (!this.getImageUrl().equals(radioStation.getImageUrl())) {
            return false;
        }
        return this.getUnknownFields().equals(radioStation.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RadioStation.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getName().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getDescription().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getStationId().hashCode();
        n = 37 * n + 4;
        n = 53 * n + this.getImageUrl().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RadioStation parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RadioStation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RadioStation parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RadioStation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RadioStation parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RadioStation parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RadioStation parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RadioStation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RadioStation parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RadioStation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RadioStation parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RadioStation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return RadioStation.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(RadioStation radioStation) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(radioStation);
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

    public static RadioStation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RadioStation> parser() {
        return PARSER;
    }

    public Parser<RadioStation> getParserForType() {
        return PARSER;
    }

    @Override
    public RadioStation getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RadioStationOrBuilder {
        private int bitField0_;
        private Object name_ = "";
        private Object description_ = "";
        private Object stationId_ = "";
        private Object imageUrl_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioStation_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioStation_fieldAccessorTable.ensureFieldAccessorsInitialized(RadioStation.class, Builder.class);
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
            this.description_ = "";
            this.stationId_ = "";
            this.imageUrl_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioStation_descriptor;
        }

        @Override
        public RadioStation getDefaultInstanceForType() {
            return RadioStation.getDefaultInstance();
        }

        @Override
        public RadioStation build() {
            RadioStation radioStation = this.buildPartial();
            if (!radioStation.isInitialized()) {
                throw Builder.newUninitializedMessageException(radioStation);
            }
            return radioStation;
        }

        @Override
        public RadioStation buildPartial() {
            RadioStation radioStation = new RadioStation(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(radioStation);
            }
            this.onBuilt();
            return radioStation;
        }

        private void buildPartial0(RadioStation radioStation) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                radioStation.name_ = this.name_;
            }
            if ((n & 2) != 0) {
                radioStation.description_ = this.description_;
            }
            if ((n & 4) != 0) {
                radioStation.stationId_ = this.stationId_;
            }
            if ((n & 8) != 0) {
                radioStation.imageUrl_ = this.imageUrl_;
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
            if (message instanceof RadioStation) {
                return this.mergeFrom((RadioStation)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RadioStation radioStation) {
            if (radioStation == RadioStation.getDefaultInstance()) {
                return this;
            }
            if (!radioStation.getName().isEmpty()) {
                this.name_ = radioStation.name_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!radioStation.getDescription().isEmpty()) {
                this.description_ = radioStation.description_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (!radioStation.getStationId().isEmpty()) {
                this.stationId_ = radioStation.stationId_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            if (!radioStation.getImageUrl().isEmpty()) {
                this.imageUrl_ = radioStation.imageUrl_;
                this.bitField0_ |= 8;
                this.onChanged();
            }
            this.mergeUnknownFields(radioStation.getUnknownFields());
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
                block12: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block12;
                        }
                        case 10: {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 18: {
                            this.description_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 26: {
                            this.stationId_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 34: {
                            this.imageUrl_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 8;
                            continue block12;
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
            this.name_ = RadioStation.getDefaultInstance().getName();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RadioStation.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public String getDescription() {
            Object object = this.description_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.description_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getDescriptionBytes() {
            Object object = this.description_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.description_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setDescription(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.description_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearDescription() {
            this.description_ = RadioStation.getDefaultInstance().getDescription();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setDescriptionBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RadioStation.checkByteStringIsUtf8(byteString);
            this.description_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public String getStationId() {
            Object object = this.stationId_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.stationId_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getStationIdBytes() {
            Object object = this.stationId_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.stationId_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setStationId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.stationId_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearStationId() {
            this.stationId_ = RadioStation.getDefaultInstance().getStationId();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setStationIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RadioStation.checkByteStringIsUtf8(byteString);
            this.stationId_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public String getImageUrl() {
            Object object = this.imageUrl_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.imageUrl_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getImageUrlBytes() {
            Object object = this.imageUrl_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.imageUrl_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setImageUrl(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.imageUrl_ = string;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearImageUrl() {
            this.imageUrl_ = RadioStation.getDefaultInstance().getImageUrl();
            this.bitField0_ &= 0xFFFFFFF7;
            this.onChanged();
            return this;
        }

        public Builder setImageUrlBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RadioStation.checkByteStringIsUtf8(byteString);
            this.imageUrl_ = byteString;
            this.bitField0_ |= 8;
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

