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
import com.lunarclient.common.v1.LunarClientUiVersionOrBuilder;
import com.lunarclient.common.v1.VersionProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class LunarClientUiVersion
extends GeneratedMessageV3
implements LunarClientUiVersionOrBuilder {
    final static private long serialVersionUID = 0L;
    public final static int GIT_BRANCH_FIELD_NUMBER = 1;
    private volatile Object gitBranch_ = "";
    public final static int GIT_COMMIT_FIELD_NUMBER = 2;
    private volatile Object gitCommit_ = "";
    private byte memoizedIsInitialized = -1;
    final static private LunarClientUiVersion DEFAULT_INSTANCE = new LunarClientUiVersion();
    final static private Parser<LunarClientUiVersion> PARSER = new AbstractParser<LunarClientUiVersion>(){

        @Override
        public LunarClientUiVersion com_lunarclient_common_v1_LunarClientUiVersion_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = LunarClientUiVersion.newBuilder();
            try {
                builder.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_common_v1_LunarClientUiVersion_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_common_v1_LunarClientUiVersion_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_common_v1_LunarClientUiVersion_buildPartial());
            }
            return builder.com_lunarclient_common_v1_LunarClientUiVersion_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private LunarClientUiVersion(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private LunarClientUiVersion() {
        super();
        this.gitBranch_ = "";
        this.gitCommit_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new LunarClientUiVersion();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return VersionProto.internal_static_lunarclient_common_v1_LunarClientUiVersion_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return VersionProto.internal_static_lunarclient_common_v1_LunarClientUiVersion_fieldAccessorTable.ensureFieldAccessorsInitialized(LunarClientUiVersion.class, Builder.class);
    }

    @Override
    public String getGitBranch() {
        Object object = this.gitBranch_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.gitBranch_ = string;
        return string;
    }

    @Override
    public ByteString getGitBranchBytes() {
        Object object = this.gitBranch_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.gitBranch_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public String getGitCommit() {
        Object object = this.gitCommit_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.gitCommit_ = string;
        return string;
    }

    @Override
    public ByteString getGitCommitBytes() {
        Object object = this.gitCommit_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.gitCommit_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.gitBranch_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.gitBranch_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.gitCommit_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.gitCommit_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.gitBranch_)) {
            n += GeneratedMessageV3.computeStringSize(1, this.gitBranch_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.gitCommit_)) {
            n += GeneratedMessageV3.computeStringSize(2, this.gitCommit_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LunarClientUiVersion)) {
            return super.equals(object);
        }
        LunarClientUiVersion lunarClientUiVersion = (LunarClientUiVersion)object;
        if (!this.getGitBranch().equals(lunarClientUiVersion.getGitBranch())) {
            return false;
        }
        if (!this.getGitCommit().equals(lunarClientUiVersion.getGitCommit())) {
            return false;
        }
        return this.getUnknownFields().equals(lunarClientUiVersion.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + LunarClientUiVersion.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getGitBranch().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getGitCommit().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static LunarClientUiVersion parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static LunarClientUiVersion parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LunarClientUiVersion parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static LunarClientUiVersion parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static LunarClientUiVersion parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static LunarClientUiVersion parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static LunarClientUiVersion parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LunarClientUiVersion parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LunarClientUiVersion parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LunarClientUiVersion parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LunarClientUiVersion parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LunarClientUiVersion parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_newBuilderForType() {
        return LunarClientUiVersion.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_LunarClientUiVersion$Builder_toBuilder();
    }

    public static Builder newBuilder(LunarClientUiVersion lunarClientUiVersion) {
        return DEFAULT_INSTANCE.com_lunarclient_common_v1_LunarClientUiVersion$Builder_toBuilder().mergeFrom(lunarClientUiVersion);
    }

    @Override
    public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static LunarClientUiVersion getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<LunarClientUiVersion> parser() {
        return PARSER;
    }

    public Parser<LunarClientUiVersion> getParserForType() {
        return PARSER;
    }

    @Override
    public LunarClientUiVersion com_lunarclient_common_v1_LunarClientUiVersion_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_LunarClientUiVersion_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_common_v1_LunarClientUiVersion_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LunarClientUiVersionOrBuilder {
        private int bitField0_;
        private Object gitBranch_ = "";
        private Object gitCommit_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return VersionProto.internal_static_lunarclient_common_v1_LunarClientUiVersion_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VersionProto.internal_static_lunarclient_common_v1_LunarClientUiVersion_fieldAccessorTable.ensureFieldAccessorsInitialized(LunarClientUiVersion.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.gitBranch_ = "";
            this.gitCommit_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return VersionProto.internal_static_lunarclient_common_v1_LunarClientUiVersion_descriptor;
        }

        @Override
        public LunarClientUiVersion com_lunarclient_common_v1_LunarClientUiVersion_getDefaultInstanceForType() {
            return LunarClientUiVersion.getDefaultInstance();
        }

        @Override
        public LunarClientUiVersion com_lunarclient_common_v1_LunarClientUiVersion_build() {
            LunarClientUiVersion lunarClientUiVersion = this.com_lunarclient_common_v1_LunarClientUiVersion_buildPartial();
            if (!lunarClientUiVersion.isInitialized()) {
                throw Builder.newUninitializedMessageException(lunarClientUiVersion);
            }
            return lunarClientUiVersion;
        }

        @Override
        public LunarClientUiVersion com_lunarclient_common_v1_LunarClientUiVersion_buildPartial() {
            LunarClientUiVersion lunarClientUiVersion = new LunarClientUiVersion(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(lunarClientUiVersion);
            }
            this.onBuilt();
            return lunarClientUiVersion;
        }

        private void buildPartial0(LunarClientUiVersion lunarClientUiVersion) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                lunarClientUiVersion.gitBranch_ = this.gitBranch_;
            }
            if ((n & 2) != 0) {
                lunarClientUiVersion.gitCommit_ = this.gitCommit_;
            }
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(Message message) {
            if (message instanceof LunarClientUiVersion) {
                return this.mergeFrom((LunarClientUiVersion)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(LunarClientUiVersion lunarClientUiVersion) {
            if (lunarClientUiVersion == LunarClientUiVersion.getDefaultInstance()) {
                return this;
            }
            if (!lunarClientUiVersion.getGitBranch().isEmpty()) {
                this.gitBranch_ = lunarClientUiVersion.gitBranch_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!lunarClientUiVersion.getGitCommit().isEmpty()) {
                this.gitCommit_ = lunarClientUiVersion.gitCommit_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeUnknownFields(lunarClientUiVersion.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.gitBranch_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block10;
                        }
                        case 18: {
                            this.gitCommit_ = codedInputStream.readStringRequireUtf8();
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
        public String getGitBranch() {
            Object object = this.gitBranch_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.gitBranch_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getGitBranchBytes() {
            Object object = this.gitBranch_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.gitBranch_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setGitBranch(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.gitBranch_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearGitBranch() {
            this.gitBranch_ = LunarClientUiVersion.getDefaultInstance().getGitBranch();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setGitBranchBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            LunarClientUiVersion.checkByteStringIsUtf8(byteString);
            this.gitBranch_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public String getGitCommit() {
            Object object = this.gitCommit_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.gitCommit_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getGitCommitBytes() {
            Object object = this.gitCommit_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.gitCommit_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setGitCommit(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.gitCommit_ = string;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearGitCommit() {
            this.gitCommit_ = LunarClientUiVersion.getDefaultInstance().getGitCommit();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setGitCommitBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            LunarClientUiVersion.checkByteStringIsUtf8(byteString);
            this.gitCommit_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_common_v1_LunarClientUiVersion$Builder_clone();
        }
    }
}

