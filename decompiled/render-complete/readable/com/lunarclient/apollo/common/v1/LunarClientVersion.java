/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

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
import com.lunarclient.apollo.common.v1.LunarClientVersionOrBuilder;
import com.lunarclient.apollo.common.v1.VersionProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class LunarClientVersion
extends GeneratedMessageV3
implements LunarClientVersionOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int GIT_BRANCH_FIELD_NUMBER = 1;
    volatile private Object gitBranch_ = "";
    public static final int GIT_COMMIT_FIELD_NUMBER = 2;
    volatile private Object gitCommit_ = "";
    public static final int SEMVER_FIELD_NUMBER = 3;
    volatile private Object semver_ = "";
    private byte memoizedIsInitialized = -1;
    private static final LunarClientVersion DEFAULT_INSTANCE = new LunarClientVersion();
    private static final Parser<LunarClientVersion> PARSER = new AbstractParser<LunarClientVersion>(){

        @Override
        public LunarClientVersion com_lunarclient_apollo_common_v1_LunarClientVersion_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = LunarClientVersion.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_LunarClientVersion_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_LunarClientVersion_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_LunarClientVersion_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_LunarClientVersion_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private LunarClientVersion(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private LunarClientVersion() {
        super();
        this.gitBranch_ = "";
        this.gitCommit_ = "";
        this.semver_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new LunarClientVersion();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return VersionProto.internal_static_lunarclient_apollo_common_v1_LunarClientVersion_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return VersionProto.internal_static_lunarclient_apollo_common_v1_LunarClientVersion_fieldAccessorTable.ensureFieldAccessorsInitialized(LunarClientVersion.class, Builder.class);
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
    public String getSemver() {
        Object object = this.semver_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.semver_ = string;
        return string;
    }

    @Override
    public ByteString getSemverBytes() {
        Object object = this.semver_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.semver_ = byteString;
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
        if (!GeneratedMessageV3.isStringEmpty(this.semver_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.semver_);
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
        if (!GeneratedMessageV3.isStringEmpty(this.semver_)) {
            n += GeneratedMessageV3.computeStringSize(3, this.semver_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof LunarClientVersion)) {
            return super.equals(object);
        }
        LunarClientVersion lunarClientVersion = (LunarClientVersion)object;
        if (!this.getGitBranch().equals(lunarClientVersion.getGitBranch())) {
            return false;
        }
        if (!this.getGitCommit().equals(lunarClientVersion.getGitCommit())) {
            return false;
        }
        if (!this.getSemver().equals(lunarClientVersion.getSemver())) {
            return false;
        }
        return this.getUnknownFields().equals(lunarClientVersion.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + LunarClientVersion.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getGitBranch().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getGitCommit().hashCode();
        n = 37 * n + 3;
        n = 53 * n + this.getSemver().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static LunarClientVersion parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static LunarClientVersion parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LunarClientVersion parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static LunarClientVersion parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static LunarClientVersion parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static LunarClientVersion parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static LunarClientVersion parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LunarClientVersion parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LunarClientVersion parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LunarClientVersion parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LunarClientVersion parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LunarClientVersion parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_newBuilderForType() {
        return LunarClientVersion.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_toBuilder();
    }

    public static Builder newBuilder(LunarClientVersion lunarClientVersion) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_toBuilder().mergeFrom(lunarClientVersion);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static LunarClientVersion getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<LunarClientVersion> parser() {
        return PARSER;
    }

    public Parser<LunarClientVersion> getParserForType() {
        return PARSER;
    }

    @Override
    public LunarClientVersion com_lunarclient_apollo_common_v1_LunarClientVersion_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_LunarClientVersion_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_LunarClientVersion_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements LunarClientVersionOrBuilder {
        private int bitField0_;
        private Object gitBranch_ = "";
        private Object gitCommit_ = "";
        private Object semver_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return VersionProto.internal_static_lunarclient_apollo_common_v1_LunarClientVersion_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VersionProto.internal_static_lunarclient_apollo_common_v1_LunarClientVersion_fieldAccessorTable.ensureFieldAccessorsInitialized(LunarClientVersion.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.gitBranch_ = "";
            this.gitCommit_ = "";
            this.semver_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return VersionProto.internal_static_lunarclient_apollo_common_v1_LunarClientVersion_descriptor;
        }

        @Override
        public LunarClientVersion com_lunarclient_apollo_common_v1_LunarClientVersion_getDefaultInstanceForType() {
            return LunarClientVersion.getDefaultInstance();
        }

        @Override
        public LunarClientVersion com_lunarclient_apollo_common_v1_LunarClientVersion_build() {
            LunarClientVersion lunarClientVersion = this.com_lunarclient_apollo_common_v1_LunarClientVersion_buildPartial();
            if (!lunarClientVersion.isInitialized()) {
                throw Builder.newUninitializedMessageException(lunarClientVersion);
            }
            return lunarClientVersion;
        }

        @Override
        public LunarClientVersion com_lunarclient_apollo_common_v1_LunarClientVersion_buildPartial() {
            LunarClientVersion lunarClientVersion = new LunarClientVersion(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(lunarClientVersion);
            }
            this.onBuilt();
            return lunarClientVersion;
        }

        private void buildPartial0(LunarClientVersion lunarClientVersion) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                lunarClientVersion.gitBranch_ = this.gitBranch_;
            }
            if ((n & 2) != 0) {
                lunarClientVersion.gitCommit_ = this.gitCommit_;
            }
            if ((n & 4) != 0) {
                lunarClientVersion.semver_ = this.semver_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(Message message) {
            if (message instanceof LunarClientVersion) {
                return this.mergeFrom((LunarClientVersion)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(LunarClientVersion lunarClientVersion) {
            if (lunarClientVersion == LunarClientVersion.getDefaultInstance()) {
                return this;
            }
            if (!lunarClientVersion.getGitBranch().isEmpty()) {
                this.gitBranch_ = lunarClientVersion.gitBranch_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (!lunarClientVersion.getGitCommit().isEmpty()) {
                this.gitCommit_ = lunarClientVersion.gitCommit_;
                this.bitField0_ |= 2;
                this.onChanged();
            }
            if (!lunarClientVersion.getSemver().isEmpty()) {
                this.semver_ = lunarClientVersion.semver_;
                this.bitField0_ |= 4;
                this.onChanged();
            }
            this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeUnknownFields(lunarClientVersion.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        case 10: {
                            this.gitBranch_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block11;
                        }
                        case 18: {
                            this.gitCommit_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 2;
                            continue block11;
                        }
                        case 26: {
                            this.semver_ = codedInputStream.readStringRequireUtf8();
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
            this.gitBranch_ = LunarClientVersion.getDefaultInstance().getGitBranch();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setGitBranchBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            LunarClientVersion.checkByteStringIsUtf8(byteString);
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
            this.gitCommit_ = LunarClientVersion.getDefaultInstance().getGitCommit();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder setGitCommitBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            LunarClientVersion.checkByteStringIsUtf8(byteString);
            this.gitCommit_ = byteString;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public String getSemver() {
            Object object = this.semver_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.semver_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getSemverBytes() {
            Object object = this.semver_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.semver_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setSemver(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.semver_ = string;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearSemver() {
            this.semver_ = LunarClientVersion.getDefaultInstance().getSemver();
            this.bitField0_ &= 0xFFFFFFFB;
            this.onChanged();
            return this;
        }

        public Builder setSemverBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            LunarClientVersion.checkByteStringIsUtf8(byteString);
            this.semver_ = byteString;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_LunarClientVersion$Builder_clone();
        }
    }
}

