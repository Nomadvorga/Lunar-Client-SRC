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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.RadioProto;
import com.lunarclient.common.v1.RadioTrackOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class RadioTrack
extends GeneratedMessageV3
implements RadioTrackOrBuilder {
    final static private long serialVersionUID = 0L;
    public final static int TITLE_FIELD_NUMBER = 1;
    private volatile Object title_ = "";
    public final static int ARTIST_NAMES_FIELD_NUMBER = 2;
    private LazyStringArrayList artistNames_ = LazyStringArrayList.emptyList();
    public final static int DURATION_FIELD_NUMBER = 3;
    private int duration_ = 0;
    public final static int PROGRESS_FIELD_NUMBER = 4;
    private int progress_ = 0;
    public final static int PAUSED_FIELD_NUMBER = 5;
    private boolean paused_ = false;
    public final static int IMAGE_URL_FIELD_NUMBER = 6;
    private volatile Object imageUrl_ = "";
    private byte memoizedIsInitialized = -1;
    final static private RadioTrack DEFAULT_INSTANCE = new RadioTrack();
    final static private Parser<RadioTrack> PARSER = new AbstractParser<RadioTrack>(){

        @Override
        public RadioTrack com_lunarclient_common_v1_RadioTrack_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = RadioTrack.newBuilder();
            try {
                builder.com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioTrack_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioTrack_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_RadioTrack_buildPartial());
            }
            return builder.com_lunarclient_common_v1_RadioTrack_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioTrack_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private RadioTrack(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private RadioTrack() {
        super();
        this.title_ = "";
        this.artistNames_ = LazyStringArrayList.emptyList();
        this.imageUrl_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new RadioTrack();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return RadioProto.internal_static_lunarclient_common_v1_RadioTrack_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return RadioProto.internal_static_lunarclient_common_v1_RadioTrack_fieldAccessorTable.ensureFieldAccessorsInitialized(RadioTrack.class, Builder.class);
    }

    @Override
    public String getTitle() {
        Object object = this.title_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.title_ = string;
        return string;
    }

    @Override
    public ByteString getTitleBytes() {
        Object object = this.title_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.title_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    public ProtocolStringList com_google_protobuf_ProtocolStringList_getArtistNamesList() {
        return this.artistNames_;
    }

    @Override
    public int getArtistNamesCount() {
        return this.artistNames_.size();
    }

    @Override
    public String getArtistNames(int n) {
        return this.artistNames_.get(n);
    }

    @Override
    public ByteString getArtistNamesBytes(int n) {
        return this.artistNames_.getByteString(n);
    }

    @Override
    public int getDuration() {
        return this.duration_;
    }

    @Override
    public int getProgress() {
        return this.progress_;
    }

    @Override
    public boolean getPaused() {
        return this.paused_;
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
        if (!GeneratedMessageV3.isStringEmpty(this.title_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.title_);
        }
        for (int i = 0; i < this.artistNames_.size(); ++i) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.artistNames_.getRaw(i));
        }
        if (this.duration_ != 0) {
            codedOutputStream.writeInt32(3, this.duration_);
        }
        if (this.progress_ != 0) {
            codedOutputStream.writeInt32(4, this.progress_);
        }
        if (this.paused_) {
            codedOutputStream.writeBool(5, this.paused_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.imageUrl_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 6, this.imageUrl_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.title_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.title_);
        }
        int n2 = 0;
        for (int i = 0; i < this.artistNames_.size(); ++i) {
            n2 += RadioTrack.computeStringSizeNoTag(this.artistNames_.getRaw(i));
        }
        n += n2;
        n += 1 * this.com_google_protobuf_ProtocolStringList_getArtistNamesList().size();
        if (this.duration_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.duration_);
        }
        if (this.progress_ != 0) {
            n += CodedOutputStream.computeInt32Size(4, this.progress_);
        }
        if (this.paused_) {
            n += CodedOutputStream.computeBoolSize(5, this.paused_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.imageUrl_)) {
            n += GeneratedMessageV3.computeStringSize(6, this.imageUrl_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RadioTrack)) {
            return super.equals(object);
        }
        RadioTrack radioTrack = (RadioTrack)object;
        if (!this.getTitle().equals(radioTrack.getTitle())) {
            return false;
        }
        if (!this.com_google_protobuf_ProtocolStringList_getArtistNamesList().equals(radioTrack.com_google_protobuf_ProtocolStringList_getArtistNamesList())) {
            return false;
        }
        if (this.getDuration() != radioTrack.getDuration()) {
            return false;
        }
        if (this.getProgress() != radioTrack.getProgress()) {
            return false;
        }
        if (this.getPaused() != radioTrack.getPaused()) {
            return false;
        }
        if (!this.getImageUrl().equals(radioTrack.getImageUrl())) {
            return false;
        }
        return this.getUnknownFields().equals(radioTrack.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + RadioTrack.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getTitle().hashCode();
        if (this.getArtistNamesCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.com_google_protobuf_ProtocolStringList_getArtistNamesList().hashCode();
        }
        n = 37 * n + 3;
        n = 53 * n + this.getDuration();
        n = 37 * n + 4;
        n = 53 * n + this.getProgress();
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getPaused());
        n = 37 * n + 6;
        n = 53 * n + this.getImageUrl().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static RadioTrack parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static RadioTrack parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RadioTrack parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static RadioTrack parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static RadioTrack parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static RadioTrack parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static RadioTrack parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RadioTrack parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RadioTrack parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RadioTrack parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RadioTrack parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RadioTrack parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_RadioTrack$Builder_newBuilderForType() {
        return RadioTrack.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_RadioTrack$Builder_toBuilder();
    }

    public static Builder newBuilder(RadioTrack radioTrack) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_RadioTrack$Builder_toBuilder().mergeFrom(radioTrack);
    }

    @Override
    public Builder com_lunarclient_common_v1_RadioTrack$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_RadioTrack$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static RadioTrack getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RadioTrack> parser() {
        return PARSER;
    }

    public Parser<RadioTrack> getParserForType() {
        return PARSER;
    }

    @Override
    public RadioTrack com_lunarclient_common_v1_RadioTrack_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_RadioTrack$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_RadioTrack$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_RadioTrack$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_RadioTrack$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_RadioTrack$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_RadioTrack_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_RadioTrack_getDefaultInstanceForType();
    }

    public List java_util_List_getArtistNamesList() {
        return this.com_google_protobuf_ProtocolStringList_getArtistNamesList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements RadioTrackOrBuilder {
        private int bitField0_;
        private Object title_ = "";
        private LazyStringArrayList artistNames_ = LazyStringArrayList.emptyList();
        private int duration_;
        private int progress_;
        private boolean paused_;
        private Object imageUrl_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioTrack_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioTrack_fieldAccessorTable.ensureFieldAccessorsInitialized(RadioTrack.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.title_ = "";
            this.artistNames_ = LazyStringArrayList.emptyList();
            this.duration_ = 0;
            this.progress_ = 0;
            this.paused_ = false;
            this.imageUrl_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return RadioProto.internal_static_lunarclient_common_v1_RadioTrack_descriptor;
        }

        @Override
        public RadioTrack com_lunarclient_common_v1_RadioTrack_getDefaultInstanceForType() {
            return RadioTrack.getDefaultInstance();
        }

        @Override
        public RadioTrack com_lunarclient_common_v1_RadioTrack_build() {
            RadioTrack radioTrack = this.com_lunarclient_common_v1_RadioTrack_buildPartial();
            if (!radioTrack.isInitialized()) {
                throw Builder.newUninitializedMessageException(radioTrack);
            }
            return radioTrack;
        }

        @Override
        public RadioTrack com_lunarclient_common_v1_RadioTrack_buildPartial() {
            RadioTrack radioTrack = new RadioTrack(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(radioTrack);
            }
            this.onBuilt();
            return radioTrack;
        }

        private void buildPartial0(RadioTrack radioTrack) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                radioTrack.title_ = this.title_;
            }
            if ((n & 2) != 0) {
                this.artistNames_.makeImmutable();
                radioTrack.artistNames_ = this.artistNames_;
            }
            if ((n & 4) != 0) {
                radioTrack.duration_ = this.duration_;
            }
            if ((n & 8) != 0) {
                radioTrack.progress_ = this.progress_;
            }
            if ((n & 0x10) != 0) {
                radioTrack.paused_ = this.paused_;
            }
            if ((n & 0x20) != 0) {
                radioTrack.imageUrl_ = this.imageUrl_;
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(Message message) {
            if (message instanceof RadioTrack) {
                return this.mergeFrom((RadioTrack)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RadioTrack radioTrack) {
            if (radioTrack == RadioTrack.getDefaultInstance()) {
                return this;
            }
            if (!radioTrack.getTitle().isEmpty()) {
                this.title_ = radioTrack.title_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!radioTrack.artistNames_.isEmpty()) {
                if (this.artistNames_.isEmpty()) {
                    this.artistNames_ = radioTrack.artistNames_;
                    this.bitField0_ |= 2;
                } else {
                    this.ensureArtistNamesIsMutable();
                    this.artistNames_.addAll(radioTrack.artistNames_);
                }
                this.onChanged();
            }
            if (radioTrack.getDuration() != 0) {
                this.setDuration(radioTrack.getDuration());
            }
            if (radioTrack.getProgress() != 0) {
                this.setProgress(radioTrack.getProgress());
            }
            if (radioTrack.getPaused()) {
                this.setPaused(radioTrack.getPaused());
            }
            if (!radioTrack.getImageUrl().isEmpty()) {
                this.imageUrl_ = radioTrack.imageUrl_;
                this.bitField0_ |= 0x20;
                this.onChanged();
            }
            this.com_lunarclient_common_v1_RadioTrack$Builder_mergeUnknownFields(radioTrack.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block14: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block14;
                        }
                        case 10: {
                            this.title_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block14;
                        }
                        case 18: {
                            String string = codedInputStream.readStringRequireUtf8();
                            this.ensureArtistNamesIsMutable();
                            this.artistNames_.add(string);
                            continue block14;
                        }
                        case 24: {
                            this.duration_ = codedInputStream.readInt32();
                            this.bitField0_ |= 4;
                            continue block14;
                        }
                        case 32: {
                            this.progress_ = codedInputStream.readInt32();
                            this.bitField0_ |= 8;
                            continue block14;
                        }
                        case 40: {
                            this.paused_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block14;
                        }
                        case 50: {
                            this.imageUrl_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x20;
                            continue block14;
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
        public String getTitle() {
            Object object = this.title_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.title_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getTitleBytes() {
            Object object = this.title_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.title_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setTitle(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.title_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearTitle() {
            this.title_ = RadioTrack.getDefaultInstance().getTitle();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setTitleBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RadioTrack.checkByteStringIsUtf8(byteString);
            this.title_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        private void ensureArtistNamesIsMutable() {
            if (!this.artistNames_.isModifiable()) {
                this.artistNames_ = new LazyStringArrayList(this.artistNames_);
            }
            this.bitField0_ |= 2;
        }

        public ProtocolStringList com_google_protobuf_ProtocolStringList_getArtistNamesList() {
            this.artistNames_.makeImmutable();
            return this.artistNames_;
        }

        @Override
        public int getArtistNamesCount() {
            return this.artistNames_.size();
        }

        @Override
        public String getArtistNames(int n) {
            return this.artistNames_.get(n);
        }

        @Override
        public ByteString getArtistNamesBytes(int n) {
            return this.artistNames_.getByteString(n);
        }

        public Builder setArtistNames(int n, String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureArtistNamesIsMutable();
            this.artistNames_.set(n, string);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addArtistNames(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureArtistNamesIsMutable();
            this.artistNames_.add(string);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addAllArtistNames(Iterable<String> iterable) {
            this.ensureArtistNamesIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.artistNames_);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearArtistNames() {
            this.artistNames_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder addArtistNamesBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RadioTrack.checkByteStringIsUtf8(byteString);
            this.ensureArtistNamesIsMutable();
            this.artistNames_.add(byteString);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public int getDuration() {
            return this.duration_;
        }

        public Builder setDuration(int n) {
            this.duration_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearDuration() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.duration_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getProgress() {
            return this.progress_;
        }

        public Builder setProgress(int n) {
            this.progress_ = n;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearProgress() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.progress_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getPaused() {
            return this.paused_;
        }

        public Builder setPaused(boolean bl) {
            this.paused_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearPaused() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.paused_ = false;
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
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearImageUrl() {
            this.imageUrl_ = RadioTrack.getDefaultInstance().getImageUrl();
            this.bitField0_ &= 0xFFFFFFDF;
            this.onChanged();
            return this;
        }

        public Builder setImageUrlBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            RadioTrack.checkByteStringIsUtf8(byteString);
            this.imageUrl_ = byteString;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_common_v1_RadioTrack$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_RadioTrack$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_RadioTrack_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_RadioTrack_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_RadioTrack_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_RadioTrack_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_RadioTrack_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_RadioTrack_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_RadioTrack$Builder_clone();
        }

        public List java_util_List_getArtistNamesList() {
            return this.com_google_protobuf_ProtocolStringList_getArtistNamesList();
        }
    }
}

