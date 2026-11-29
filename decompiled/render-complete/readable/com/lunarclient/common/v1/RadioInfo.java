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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.RadioInfoOrBuilder;
import com.lunarclient.common.v1.RadioProto;
import com.lunarclient.common.v1.RadioStation;
import com.lunarclient.common.v1.RadioStationOrBuilder;
import com.lunarclient.common.v1.RadioTrack;
import com.lunarclient.common.v1.RadioTrackOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RadioInfo
extends GeneratedMessageV3
implements RadioInfoOrBuilder {
    final static private long serialVersionUID = 0L;
    private int bitField0_;
    public final static int TRACK_FIELD_NUMBER = 1;
    private RadioTrack track_;
    public final static int STATION_FIELD_NUMBER = 2;
    private RadioStation station_;
    private byte memoizedIsInitialized = -1;
    final static private RadioInfo DEFAULT_INSTANCE = new RadioInfo();
    final static private Parser<RadioInfo> PARSER = new AbstractParser<RadioInfo>(){

        @Override
        public RadioInfo com_lunarclient_common_v1_RadioInfo_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RadioInfo.newBuilder();
            try {
                builder.com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioInfo_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioInfo_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioInfo_buildPartial());
            }
            return builder.com_lunarclient_common_v1_RadioInfo_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioInfo_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private RadioInfo(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RadioInfo() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RadioInfo();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return RadioProto.internal_static_lunarclient_common_v1_RadioInfo_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return RadioProto.internal_static_lunarclient_common_v1_RadioInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(RadioInfo.class, Builder.class);
    }

    @Override
    public boolean hasTrack() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public RadioTrack getTrack() {
        return this.track_ == null ? RadioTrack.getDefaultInstance() : this.track_;
    }

    @Override
    public RadioTrackOrBuilder getTrackOrBuilder() {
        return this.track_ == null ? RadioTrack.getDefaultInstance() : this.track_;
    }

    @Override
    public boolean hasStation() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    public RadioStation getStation() {
        return this.station_ == null ? RadioStation.getDefaultInstance() : this.station_;
    }

    @Override
    public RadioStationOrBuilder getStationOrBuilder() {
        return this.station_ == null ? RadioStation.getDefaultInstance() : this.station_;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getTrack());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getStation());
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
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(1, this.getTrack());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getStation());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RadioInfo)) {
            return super.equals(object);
        }
        RadioInfo radioInfo = (RadioInfo)object;
        if (this.hasTrack() != radioInfo.hasTrack()) {
            return false;
        }
        if (this.hasTrack() && !this.getTrack().equals(radioInfo.getTrack())) {
            return false;
        }
        if (this.hasStation() != radioInfo.hasStation()) {
            return false;
        }
        if (this.hasStation() && !this.getStation().equals(radioInfo.getStation())) {
            return false;
        }
        return this.getUnknownFields().equals(radioInfo.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RadioInfo.getDescriptor().hashCode();
        if (this.hasTrack()) {
            n = 37 * n + 1;
            n = 53 * n + this.getTrack().hashCode();
        }
        if (this.hasStation()) {
            n = 37 * n + 2;
            n = 53 * n + this.getStation().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RadioInfo parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RadioInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RadioInfo parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RadioInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RadioInfo parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RadioInfo parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RadioInfo parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RadioInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RadioInfo parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RadioInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RadioInfo parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RadioInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_RadioInfo$Builder_newBuilderForType() {
        return RadioInfo.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_RadioInfo$Builder_toBuilder();
    }

    public static Builder newBuilder(RadioInfo radioInfo) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_RadioInfo$Builder_toBuilder().mergeFrom(radioInfo);
    }

    @Override
    public Builder com_lunarclient_common_v1_RadioInfo$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_RadioInfo$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static RadioInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RadioInfo> parser() {
        return PARSER;
    }

    public Parser<RadioInfo> getParserForType() {
        return PARSER;
    }

    @Override
    public RadioInfo com_lunarclient_common_v1_RadioInfo_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_RadioInfo$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_RadioInfo$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_RadioInfo$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_RadioInfo$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_RadioInfo$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_RadioInfo_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_RadioInfo_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RadioInfoOrBuilder {
        private int bitField0_;
        private RadioTrack track_;
        private SingleFieldBuilderV3<RadioTrack, RadioTrack.Builder, RadioTrackOrBuilder> trackBuilder_;
        private RadioStation station_;
        private SingleFieldBuilderV3<RadioStation, RadioStation.Builder, RadioStationOrBuilder> stationBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioInfo_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(RadioInfo.class, Builder.class);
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
                this.getTrackFieldBuilder();
                this.getStationFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.track_ = null;
            if (this.trackBuilder_ != null) {
                this.trackBuilder_.dispose();
                this.trackBuilder_ = null;
            }
            this.station_ = null;
            if (this.stationBuilder_ != null) {
                this.stationBuilder_.dispose();
                this.stationBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioInfo_descriptor;
        }

        @Override
        public RadioInfo com_lunarclient_common_v1_RadioInfo_getDefaultInstanceForType() {
            return RadioInfo.getDefaultInstance();
        }

        @Override
        public RadioInfo com_lunarclient_common_v1_RadioInfo_build() {
            RadioInfo radioInfo = this.com_lunarclient_common_v1_RadioInfo_buildPartial();
            if (!radioInfo.isInitialized()) {
                throw Builder.newUninitializedMessageException(radioInfo);
            }
            return radioInfo;
        }

        @Override
        public RadioInfo com_lunarclient_common_v1_RadioInfo_buildPartial() {
            RadioInfo radioInfo = new RadioInfo(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(radioInfo);
            }
            this.onBuilt();
            return radioInfo;
        }

        private void buildPartial0(RadioInfo radioInfo) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                radioInfo.track_ = this.trackBuilder_ == null ? this.track_ : this.trackBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                radioInfo.station_ = this.stationBuilder_ == null ? this.station_ : this.stationBuilder_.build();
                n2 |= 2;
            }
            RadioInfo radioInfo2 = radioInfo;
            radioInfo2.bitField0_ = radioInfo2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(Message message) {
            if (message instanceof RadioInfo) {
                return this.mergeFrom((RadioInfo)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RadioInfo radioInfo) {
            if (radioInfo == RadioInfo.getDefaultInstance()) {
                return this;
            }
            if (radioInfo.hasTrack()) {
                this.mergeTrack(radioInfo.getTrack());
            }
            if (radioInfo.hasStation()) {
                this.mergeStation(radioInfo.getStation());
            }
            this.com_lunarclient_common_v1_RadioInfo$Builder_mergeUnknownFields(radioInfo.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getTrackFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getStationFieldBuilder().getBuilder(), extensionRegistryLite);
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
        public boolean hasTrack() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public RadioTrack getTrack() {
            if (this.trackBuilder_ == null) {
                return this.track_ == null ? RadioTrack.getDefaultInstance() : this.track_;
            }
            return this.trackBuilder_.getMessage();
        }

        public Builder setTrack(RadioTrack radioTrack) {
            if (this.trackBuilder_ == null) {
                if (radioTrack == null) {
                    throw new NullPointerException();
                }
                this.track_ = radioTrack;
            } else {
                this.trackBuilder_.setMessage(radioTrack);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setTrack(RadioTrack.Builder builder) {
            if (this.trackBuilder_ == null) {
                this.track_ = builder.com_lunarclient_common_v1_RadioTrack_build();
            } else {
                this.trackBuilder_.setMessage(builder.com_lunarclient_common_v1_RadioTrack_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergeTrack(RadioTrack radioTrack) {
            if (this.trackBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.track_ != null && this.track_ != RadioTrack.getDefaultInstance()) {
                    this.getTrackBuilder().mergeFrom(radioTrack);
                } else {
                    this.track_ = radioTrack;
                }
            } else {
                this.trackBuilder_.mergeFrom(radioTrack);
            }
            if (this.track_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearTrack() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.track_ = null;
            if (this.trackBuilder_ != null) {
                this.trackBuilder_.dispose();
                this.trackBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public RadioTrack.Builder getTrackBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getTrackFieldBuilder().getBuilder();
        }

        @Override
        public RadioTrackOrBuilder getTrackOrBuilder() {
            if (this.trackBuilder_ != null) {
                return this.trackBuilder_.getMessageOrBuilder();
            }
            return this.track_ == null ? RadioTrack.getDefaultInstance() : this.track_;
        }

        private SingleFieldBuilderV3<RadioTrack, RadioTrack.Builder, RadioTrackOrBuilder> getTrackFieldBuilder() {
            if (this.trackBuilder_ == null) {
                this.trackBuilder_ = new SingleFieldBuilderV3(this.getTrack(), this.getParentForChildren(), this.isClean());
                this.track_ = null;
            }
            return this.trackBuilder_;
        }

        @Override
        public boolean hasStation() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public RadioStation getStation() {
            if (this.stationBuilder_ == null) {
                return this.station_ == null ? RadioStation.getDefaultInstance() : this.station_;
            }
            return this.stationBuilder_.getMessage();
        }

        public Builder setStation(RadioStation radioStation) {
            if (this.stationBuilder_ == null) {
                if (radioStation == null) {
                    throw new NullPointerException();
                }
                this.station_ = radioStation;
            } else {
                this.stationBuilder_.setMessage(radioStation);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setStation(RadioStation.Builder builder) {
            if (this.stationBuilder_ == null) {
                this.station_ = builder.com_lunarclient_common_v1_RadioStation_build();
            } else {
                this.stationBuilder_.setMessage(builder.com_lunarclient_common_v1_RadioStation_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeStation(RadioStation radioStation) {
            if (this.stationBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.station_ != null && this.station_ != RadioStation.getDefaultInstance()) {
                    this.getStationBuilder().mergeFrom(radioStation);
                } else {
                    this.station_ = radioStation;
                }
            } else {
                this.stationBuilder_.mergeFrom(radioStation);
            }
            if (this.station_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearStation() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.station_ = null;
            if (this.stationBuilder_ != null) {
                this.stationBuilder_.dispose();
                this.stationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public RadioStation.Builder getStationBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getStationFieldBuilder().getBuilder();
        }

        @Override
        public RadioStationOrBuilder getStationOrBuilder() {
            if (this.stationBuilder_ != null) {
                return this.stationBuilder_.getMessageOrBuilder();
            }
            return this.station_ == null ? RadioStation.getDefaultInstance() : this.station_;
        }

        private SingleFieldBuilderV3<RadioStation, RadioStation.Builder, RadioStationOrBuilder> getStationFieldBuilder() {
            if (this.stationBuilder_ == null) {
                this.stationBuilder_ = new SingleFieldBuilderV3(this.getStation(), this.getParentForChildren(), this.isClean());
                this.station_ = null;
            }
            return this.stationBuilder_;
        }

        @Override
        public final Builder com_lunarclient_common_v1_RadioInfo$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_RadioInfo$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_RadioInfo_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_RadioInfo_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_RadioInfo_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_RadioInfo_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_RadioInfo_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_RadioInfo_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_RadioInfo$Builder_clone();
        }
    }
}

