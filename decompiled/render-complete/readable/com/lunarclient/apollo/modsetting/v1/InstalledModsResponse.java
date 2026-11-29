/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.modsetting.v1;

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
import com.lunarclient.apollo.modsetting.v1.InstalledModsResponseOrBuilder;
import com.lunarclient.apollo.modsetting.v1.ModGroup;
import com.lunarclient.apollo.modsetting.v1.ModGroupOrBuilder;
import com.lunarclient.apollo.modsetting.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class InstalledModsResponse
extends GeneratedMessageV3
implements InstalledModsResponseOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private ByteString requestId_ = ByteString.EMPTY;
    public static final int PAGE_FIELD_NUMBER = 2;
    private int page_ = 0;
    public static final int TOTAL_PAGES_FIELD_NUMBER = 3;
    private int totalPages_ = 0;
    public static final int MOD_GROUPS_FIELD_NUMBER = 4;
    private List<ModGroup> modGroups_;
    private byte memoizedIsInitialized = -1;
    private static final InstalledModsResponse DEFAULT_INSTANCE = new InstalledModsResponse();
    private static final Parser<InstalledModsResponse> PARSER = new AbstractParser<InstalledModsResponse>(){

        @Override
        public InstalledModsResponse com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = InstalledModsResponse.newBuilder();
            try {
                builder.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_buildPartial());
            }
            return builder.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private InstalledModsResponse(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private InstalledModsResponse() {
        super();
        this.requestId_ = ByteString.EMPTY;
        this.modGroups_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new InstalledModsResponse();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsResponse_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(InstalledModsResponse.class, Builder.class);
    }

    @Override
    public ByteString getRequestId() {
        return this.requestId_;
    }

    @Override
    public int getPage() {
        return this.page_;
    }

    @Override
    public int getTotalPages() {
        return this.totalPages_;
    }

    @Override
    public List<ModGroup> getModGroupsList() {
        return this.modGroups_;
    }

    @Override
    public List<? extends ModGroupOrBuilder> getModGroupsOrBuilderList() {
        return this.modGroups_;
    }

    @Override
    public int getModGroupsCount() {
        return this.modGroups_.size();
    }

    @Override
    public ModGroup getModGroups(int n) {
        return this.modGroups_.get(n);
    }

    @Override
    public ModGroupOrBuilder getModGroupsOrBuilder(int n) {
        return this.modGroups_.get(n);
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
        if (!this.requestId_.isEmpty()) {
            codedOutputStream.writeBytes(1, this.requestId_);
        }
        if (this.page_ != 0) {
            codedOutputStream.writeInt32(2, this.page_);
        }
        if (this.totalPages_ != 0) {
            codedOutputStream.writeInt32(3, this.totalPages_);
        }
        for (int i = 0; i < this.modGroups_.size(); ++i) {
            codedOutputStream.writeMessage(4, this.modGroups_.get(i));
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
        if (!this.requestId_.isEmpty()) {
            n += CodedOutputStream.computeBytesSize(1, this.requestId_);
        }
        if (this.page_ != 0) {
            n += CodedOutputStream.computeInt32Size(2, this.page_);
        }
        if (this.totalPages_ != 0) {
            n += CodedOutputStream.computeInt32Size(3, this.totalPages_);
        }
        for (int i = 0; i < this.modGroups_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(4, this.modGroups_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof InstalledModsResponse)) {
            return super.equals(object);
        }
        InstalledModsResponse installedModsResponse = (InstalledModsResponse)object;
        if (!this.getRequestId().equals(installedModsResponse.getRequestId())) {
            return false;
        }
        if (this.getPage() != installedModsResponse.getPage()) {
            return false;
        }
        if (this.getTotalPages() != installedModsResponse.getTotalPages()) {
            return false;
        }
        if (!this.getModGroupsList().equals(installedModsResponse.getModGroupsList())) {
            return false;
        }
        return this.getUnknownFields().equals(installedModsResponse.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + InstalledModsResponse.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getRequestId().hashCode();
        n = 37 * n + 2;
        n = 53 * n + this.getPage();
        n = 37 * n + 3;
        n = 53 * n + this.getTotalPages();
        if (this.getModGroupsCount() > 0) {
            n = 37 * n + 4;
            n = 53 * n + this.getModGroupsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static InstalledModsResponse parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InstalledModsResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InstalledModsResponse parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static InstalledModsResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static InstalledModsResponse parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static InstalledModsResponse parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static InstalledModsResponse parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InstalledModsResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InstalledModsResponse parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InstalledModsResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InstalledModsResponse parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InstalledModsResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_newBuilderForType() {
        return InstalledModsResponse.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_toBuilder();
    }

    public static Builder newBuilder(InstalledModsResponse installedModsResponse) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_toBuilder().mergeFrom(installedModsResponse);
    }

    @Override
    public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static InstalledModsResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<InstalledModsResponse> parser() {
        return PARSER;
    }

    public Parser<InstalledModsResponse> getParserForType() {
        return PARSER;
    }

    @Override
    public InstalledModsResponse com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements InstalledModsResponseOrBuilder {
        private int bitField0_;
        private ByteString requestId_ = ByteString.EMPTY;
        private int page_;
        private int totalPages_;
        private List<ModGroup> modGroups_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<ModGroup, ModGroup.Builder, ModGroupOrBuilder> modGroupsBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(InstalledModsResponse.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.requestId_ = ByteString.EMPTY;
            this.page_ = 0;
            this.totalPages_ = 0;
            if (this.modGroupsBuilder_ == null) {
                this.modGroups_ = Collections.emptyList();
            } else {
                this.modGroups_ = null;
                this.modGroupsBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFF7;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_modsetting_v1_InstalledModsResponse_descriptor;
        }

        @Override
        public InstalledModsResponse com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_getDefaultInstanceForType() {
            return InstalledModsResponse.getDefaultInstance();
        }

        @Override
        public InstalledModsResponse com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_build() {
            InstalledModsResponse installedModsResponse = this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_buildPartial();
            if (!installedModsResponse.isInitialized()) {
                throw Builder.newUninitializedMessageException(installedModsResponse);
            }
            return installedModsResponse;
        }

        @Override
        public InstalledModsResponse com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_buildPartial() {
            InstalledModsResponse installedModsResponse = new InstalledModsResponse(this);
            this.buildPartialRepeatedFields(installedModsResponse);
            if (this.bitField0_ != 0) {
                this.buildPartial0(installedModsResponse);
            }
            this.onBuilt();
            return installedModsResponse;
        }

        private void buildPartialRepeatedFields(InstalledModsResponse installedModsResponse) {
            if (this.modGroupsBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0) {
                    this.modGroups_ = Collections.unmodifiableList(this.modGroups_);
                    this.bitField0_ &= 0xFFFFFFF7;
                }
                installedModsResponse.modGroups_ = this.modGroups_;
            } else {
                installedModsResponse.modGroups_ = this.modGroupsBuilder_.build();
            }
        }

        private void buildPartial0(InstalledModsResponse installedModsResponse) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                installedModsResponse.requestId_ = this.requestId_;
            }
            if ((n & 2) != 0) {
                installedModsResponse.page_ = this.page_;
            }
            if ((n & 4) != 0) {
                installedModsResponse.totalPages_ = this.totalPages_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(Message message) {
            if (message instanceof InstalledModsResponse) {
                return this.mergeFrom((InstalledModsResponse)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InstalledModsResponse installedModsResponse) {
            if (installedModsResponse == InstalledModsResponse.getDefaultInstance()) {
                return this;
            }
            if (installedModsResponse.getRequestId() != ByteString.EMPTY) {
                this.setRequestId(installedModsResponse.getRequestId());
            }
            if (installedModsResponse.getPage() != 0) {
                this.setPage(installedModsResponse.getPage());
            }
            if (installedModsResponse.getTotalPages() != 0) {
                this.setTotalPages(installedModsResponse.getTotalPages());
            }
            if (this.modGroupsBuilder_ == null) {
                if (!installedModsResponse.modGroups_.isEmpty()) {
                    if (this.modGroups_.isEmpty()) {
                        this.modGroups_ = installedModsResponse.modGroups_;
                        this.bitField0_ &= 0xFFFFFFF7;
                    } else {
                        this.ensureModGroupsIsMutable();
                        this.modGroups_.addAll(installedModsResponse.modGroups_);
                    }
                    this.onChanged();
                }
            } else if (!installedModsResponse.modGroups_.isEmpty()) {
                if (this.modGroupsBuilder_.isEmpty()) {
                    this.modGroupsBuilder_.dispose();
                    this.modGroupsBuilder_ = null;
                    this.modGroups_ = installedModsResponse.modGroups_;
                    this.bitField0_ &= 0xFFFFFFF7;
                    this.modGroupsBuilder_ = alwaysUseFieldBuilders ? this.getModGroupsFieldBuilder() : null;
                } else {
                    this.modGroupsBuilder_.addAllMessages(installedModsResponse.modGroups_);
                }
            }
            this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeUnknownFields(installedModsResponse.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            this.requestId_ = codedInputStream.readBytes();
                            this.bitField0_ |= 1;
                            continue block12;
                        }
                        case 16: {
                            this.page_ = codedInputStream.readInt32();
                            this.bitField0_ |= 2;
                            continue block12;
                        }
                        case 24: {
                            this.totalPages_ = codedInputStream.readInt32();
                            this.bitField0_ |= 4;
                            continue block12;
                        }
                        case 34: {
                            ModGroup modGroup = codedInputStream.readMessage(ModGroup.parser(), extensionRegistryLite);
                            if (this.modGroupsBuilder_ == null) {
                                this.ensureModGroupsIsMutable();
                                this.modGroups_.add(modGroup);
                                continue block12;
                            }
                            this.modGroupsBuilder_.addMessage(modGroup);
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
        public ByteString getRequestId() {
            return this.requestId_;
        }

        public Builder setRequestId(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            this.requestId_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearRequestId() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.requestId_ = InstalledModsResponse.getDefaultInstance().getRequestId();
            this.onChanged();
            return this;
        }

        @Override
        public int getPage() {
            return this.page_;
        }

        public Builder setPage(int n) {
            this.page_ = n;
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearPage() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.page_ = 0;
            this.onChanged();
            return this;
        }

        @Override
        public int getTotalPages() {
            return this.totalPages_;
        }

        public Builder setTotalPages(int n) {
            this.totalPages_ = n;
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder clearTotalPages() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.totalPages_ = 0;
            this.onChanged();
            return this;
        }

        private void ensureModGroupsIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.modGroups_ = new ArrayList<ModGroup>(this.modGroups_);
                this.bitField0_ |= 8;
            }
        }

        @Override
        public List<ModGroup> getModGroupsList() {
            if (this.modGroupsBuilder_ == null) {
                return Collections.unmodifiableList(this.modGroups_);
            }
            return this.modGroupsBuilder_.getMessageList();
        }

        @Override
        public int getModGroupsCount() {
            if (this.modGroupsBuilder_ == null) {
                return this.modGroups_.size();
            }
            return this.modGroupsBuilder_.getCount();
        }

        @Override
        public ModGroup getModGroups(int n) {
            if (this.modGroupsBuilder_ == null) {
                return this.modGroups_.get(n);
            }
            return this.modGroupsBuilder_.getMessage(n);
        }

        public Builder setModGroups(int n, ModGroup modGroup) {
            if (this.modGroupsBuilder_ == null) {
                if (modGroup == null) {
                    throw new NullPointerException();
                }
                this.ensureModGroupsIsMutable();
                this.modGroups_.set(n, modGroup);
                this.onChanged();
            } else {
                this.modGroupsBuilder_.setMessage(n, modGroup);
            }
            return this;
        }

        public Builder setModGroups(int n, ModGroup.Builder builder) {
            if (this.modGroupsBuilder_ == null) {
                this.ensureModGroupsIsMutable();
                this.modGroups_.set(n, builder.com_lunarclient_apollo_modsetting_v1_ModGroup_build());
                this.onChanged();
            } else {
                this.modGroupsBuilder_.setMessage(n, builder.com_lunarclient_apollo_modsetting_v1_ModGroup_build());
            }
            return this;
        }

        public Builder addModGroups(ModGroup modGroup) {
            if (this.modGroupsBuilder_ == null) {
                if (modGroup == null) {
                    throw new NullPointerException();
                }
                this.ensureModGroupsIsMutable();
                this.modGroups_.add(modGroup);
                this.onChanged();
            } else {
                this.modGroupsBuilder_.addMessage(modGroup);
            }
            return this;
        }

        public Builder addModGroups(int n, ModGroup modGroup) {
            if (this.modGroupsBuilder_ == null) {
                if (modGroup == null) {
                    throw new NullPointerException();
                }
                this.ensureModGroupsIsMutable();
                this.modGroups_.add(n, modGroup);
                this.onChanged();
            } else {
                this.modGroupsBuilder_.addMessage(n, modGroup);
            }
            return this;
        }

        public Builder addModGroups(ModGroup.Builder builder) {
            if (this.modGroupsBuilder_ == null) {
                this.ensureModGroupsIsMutable();
                this.modGroups_.add(builder.com_lunarclient_apollo_modsetting_v1_ModGroup_build());
                this.onChanged();
            } else {
                this.modGroupsBuilder_.addMessage(builder.com_lunarclient_apollo_modsetting_v1_ModGroup_build());
            }
            return this;
        }

        public Builder addModGroups(int n, ModGroup.Builder builder) {
            if (this.modGroupsBuilder_ == null) {
                this.ensureModGroupsIsMutable();
                this.modGroups_.add(n, builder.com_lunarclient_apollo_modsetting_v1_ModGroup_build());
                this.onChanged();
            } else {
                this.modGroupsBuilder_.addMessage(n, builder.com_lunarclient_apollo_modsetting_v1_ModGroup_build());
            }
            return this;
        }

        public Builder addAllModGroups(Iterable<? extends ModGroup> iterable) {
            if (this.modGroupsBuilder_ == null) {
                this.ensureModGroupsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.modGroups_);
                this.onChanged();
            } else {
                this.modGroupsBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearModGroups() {
            if (this.modGroupsBuilder_ == null) {
                this.modGroups_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFF7;
                this.onChanged();
            } else {
                this.modGroupsBuilder_.clear();
            }
            return this;
        }

        public Builder removeModGroups(int n) {
            if (this.modGroupsBuilder_ == null) {
                this.ensureModGroupsIsMutable();
                this.modGroups_.remove(n);
                this.onChanged();
            } else {
                this.modGroupsBuilder_.remove(n);
            }
            return this;
        }

        public ModGroup.Builder getModGroupsBuilder(int n) {
            return this.getModGroupsFieldBuilder().getBuilder(n);
        }

        @Override
        public ModGroupOrBuilder getModGroupsOrBuilder(int n) {
            if (this.modGroupsBuilder_ == null) {
                return this.modGroups_.get(n);
            }
            return this.modGroupsBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends ModGroupOrBuilder> getModGroupsOrBuilderList() {
            if (this.modGroupsBuilder_ != null) {
                return this.modGroupsBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.modGroups_);
        }

        public ModGroup.Builder addModGroupsBuilder() {
            return this.getModGroupsFieldBuilder().addBuilder(ModGroup.getDefaultInstance());
        }

        public ModGroup.Builder addModGroupsBuilder(int n) {
            return this.getModGroupsFieldBuilder().addBuilder(n, ModGroup.getDefaultInstance());
        }

        public List<ModGroup.Builder> getModGroupsBuilderList() {
            return this.getModGroupsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<ModGroup, ModGroup.Builder, ModGroupOrBuilder> getModGroupsFieldBuilder() {
            if (this.modGroupsBuilder_ == null) {
                this.modGroupsBuilder_ = new RepeatedFieldBuilderV3(this.modGroups_, (this.bitField0_ & 8) != 0, this.getParentForChildren(), this.isClean());
                this.modGroups_ = null;
            }
            return this.modGroupsBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_modsetting_v1_InstalledModsResponse$Builder_clone();
        }
    }
}

