/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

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
    final static private long serialVersionUID = 0L;
    public final static int NAME_FIELD_NUMBER = 1;
    private volatile Object name_ = "";
    public final static int DESCRIPTION_FIELD_NUMBER = 2;
    private volatile Object description_ = "";
    public final static int STATION_ID_FIELD_NUMBER = 3;
    private volatile Object stationId_ = "";
    public final static int IMAGE_URL_FIELD_NUMBER = 4;
    private volatile Object imageUrl_ = "";
    private byte memoizedIsInitialized = -1;
    final static private RadioStation DEFAULT_INSTANCE = new RadioStation();
    final static private Parser<RadioStation> PARSER = new AbstractParser<RadioStation>(){

        @Override
        public RadioStation com_lunarclient_common_v1_RadioStation_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RadioStation.newBuilder();
            try {
                builder.com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioStation_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioStation_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioStation_buildPartial());
            }
            return builder.com_lunarclient_common_v1_RadioStation_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioStation_parsePartialFrom(codedInputStream, extensionRegistryLite);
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
    public Builder com_lunarclient_common_v1_RadioStation$Builder_newBuilderForType() {
        return RadioStation.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_RadioStation$Builder_toBuilder();
    }

    public static Builder newBuilder(RadioStation radioStation) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_RadioStation$Builder_toBuilder().mergeFrom(radioStation);
    }

    @Override
    public Builder com_lunarclient_common_v1_RadioStation$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_RadioStation$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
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
    public RadioStation com_lunarclient_common_v1_RadioStation_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_RadioStation$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_RadioStation$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_RadioStation$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_RadioStation$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_RadioStation$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_RadioStation_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_RadioStation_getDefaultInstanceForType();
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
        public Builder com_lunarclient_common_v1_RadioStation$Builder_clear() {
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
        public RadioStation com_lunarclient_common_v1_RadioStation_getDefaultInstanceForType() {
            return RadioStation.getDefaultInstance();
        }

        @Override
        public RadioStation com_lunarclient_common_v1_RadioStation_build() {
            RadioStation radioStation = this.com_lunarclient_common_v1_RadioStation_buildPartial();
            if (!radioStation.isInitialized()) {
                throw Builder.newUninitializedMessageException(radioStation);
            }
            return radioStation;
        }

        @Override
        public RadioStation com_lunarclient_common_v1_RadioStation_buildPartial() {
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
        public Builder com_lunarclient_common_v1_RadioStation$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioStation$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioStation$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioStation$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioStation$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioStation$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(Message message) {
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
            this.com_lunarclient_common_v1_RadioStation$Builder_mergeUnknownFields(radioStation.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
        public final Builder com_lunarclient_common_v1_RadioStation$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_RadioStation$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_RadioStation_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_RadioStation_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_RadioStation_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_RadioStation_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_RadioStation_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_RadioStation_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioStation$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_RadioStation$Builder_clone();
        }
    }
}

