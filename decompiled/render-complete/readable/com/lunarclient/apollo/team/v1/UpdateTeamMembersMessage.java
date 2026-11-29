/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.team.v1;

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
import com.lunarclient.apollo.team.v1.SchemaProto;
import com.lunarclient.apollo.team.v1.TeamMember;
import com.lunarclient.apollo.team.v1.TeamMemberOrBuilder;
import com.lunarclient.apollo.team.v1.UpdateTeamMembersMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class UpdateTeamMembersMessage
extends GeneratedMessageV3
implements UpdateTeamMembersMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int MEMBERS_FIELD_NUMBER = 1;
    private List<TeamMember> members_;
    private byte memoizedIsInitialized = -1;
    private static final UpdateTeamMembersMessage DEFAULT_INSTANCE = new UpdateTeamMembersMessage();
    private static final Parser<UpdateTeamMembersMessage> PARSER = new AbstractParser<UpdateTeamMembersMessage>(){

        @Override
        public UpdateTeamMembersMessage com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdateTeamMembersMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UpdateTeamMembersMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UpdateTeamMembersMessage() {
        super();
        this.members_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UpdateTeamMembersMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateTeamMembersMessage.class, Builder.class);
    }

    @Override
    public List<TeamMember> getMembersList() {
        return this.members_;
    }

    @Override
    public List<? extends TeamMemberOrBuilder> getMembersOrBuilderList() {
        return this.members_;
    }

    @Override
    public int getMembersCount() {
        return this.members_.size();
    }

    @Override
    public TeamMember getMembers(int n) {
        return this.members_.get(n);
    }

    @Override
    public TeamMemberOrBuilder getMembersOrBuilder(int n) {
        return this.members_.get(n);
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
        for (int i = 0; i < this.members_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.members_.get(i));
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
        for (int i = 0; i < this.members_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.members_.get(i));
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UpdateTeamMembersMessage)) {
            return super.equals(object);
        }
        UpdateTeamMembersMessage updateTeamMembersMessage = (UpdateTeamMembersMessage)object;
        if (!this.getMembersList().equals(updateTeamMembersMessage.getMembersList())) {
            return false;
        }
        return this.getUnknownFields().equals(updateTeamMembersMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UpdateTeamMembersMessage.getDescriptor().hashCode();
        if (this.getMembersCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getMembersList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UpdateTeamMembersMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UpdateTeamMembersMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UpdateTeamMembersMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UpdateTeamMembersMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UpdateTeamMembersMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UpdateTeamMembersMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UpdateTeamMembersMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateTeamMembersMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateTeamMembersMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateTeamMembersMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateTeamMembersMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UpdateTeamMembersMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_newBuilderForType() {
        return UpdateTeamMembersMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(UpdateTeamMembersMessage updateTeamMembersMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_toBuilder().mergeFrom(updateTeamMembersMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UpdateTeamMembersMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UpdateTeamMembersMessage> parser() {
        return PARSER;
    }

    public Parser<UpdateTeamMembersMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public UpdateTeamMembersMessage com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UpdateTeamMembersMessageOrBuilder {
        private int bitField0_;
        private List<TeamMember> members_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<TeamMember, TeamMember.Builder, TeamMemberOrBuilder> membersBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateTeamMembersMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.membersBuilder_ == null) {
                this.members_ = Collections.emptyList();
            } else {
                this.members_ = null;
                this.membersBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_descriptor;
        }

        @Override
        public UpdateTeamMembersMessage com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_getDefaultInstanceForType() {
            return UpdateTeamMembersMessage.getDefaultInstance();
        }

        @Override
        public UpdateTeamMembersMessage com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_build() {
            UpdateTeamMembersMessage updateTeamMembersMessage = this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_buildPartial();
            if (!updateTeamMembersMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(updateTeamMembersMessage);
            }
            return updateTeamMembersMessage;
        }

        @Override
        public UpdateTeamMembersMessage com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_buildPartial() {
            UpdateTeamMembersMessage updateTeamMembersMessage = new UpdateTeamMembersMessage(this);
            this.buildPartialRepeatedFields(updateTeamMembersMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(updateTeamMembersMessage);
            }
            this.onBuilt();
            return updateTeamMembersMessage;
        }

        private void buildPartialRepeatedFields(UpdateTeamMembersMessage updateTeamMembersMessage) {
            if (this.membersBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.members_ = Collections.unmodifiableList(this.members_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                updateTeamMembersMessage.members_ = this.members_;
            } else {
                updateTeamMembersMessage.members_ = this.membersBuilder_.build();
            }
        }

        private void buildPartial0(UpdateTeamMembersMessage updateTeamMembersMessage) {
            int n = this.bitField0_;
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(Message message) {
            if (message instanceof UpdateTeamMembersMessage) {
                return this.mergeFrom((UpdateTeamMembersMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UpdateTeamMembersMessage updateTeamMembersMessage) {
            if (updateTeamMembersMessage == UpdateTeamMembersMessage.getDefaultInstance()) {
                return this;
            }
            if (this.membersBuilder_ == null) {
                if (!updateTeamMembersMessage.members_.isEmpty()) {
                    if (this.members_.isEmpty()) {
                        this.members_ = updateTeamMembersMessage.members_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureMembersIsMutable();
                        this.members_.addAll(updateTeamMembersMessage.members_);
                    }
                    this.onChanged();
                }
            } else if (!updateTeamMembersMessage.members_.isEmpty()) {
                if (this.membersBuilder_.isEmpty()) {
                    this.membersBuilder_.dispose();
                    this.membersBuilder_ = null;
                    this.members_ = updateTeamMembersMessage.members_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.membersBuilder_ = alwaysUseFieldBuilders ? this.getMembersFieldBuilder() : null;
                } else {
                    this.membersBuilder_.addAllMessages(updateTeamMembersMessage.members_);
                }
            }
            this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeUnknownFields(updateTeamMembersMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block9: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block9;
                        }
                        case 10: {
                            TeamMember teamMember = codedInputStream.readMessage(TeamMember.parser(), extensionRegistryLite);
                            if (this.membersBuilder_ == null) {
                                this.ensureMembersIsMutable();
                                this.members_.add(teamMember);
                                continue block9;
                            }
                            this.membersBuilder_.addMessage(teamMember);
                            continue block9;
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

        private void ensureMembersIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.members_ = new ArrayList<TeamMember>(this.members_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<TeamMember> getMembersList() {
            if (this.membersBuilder_ == null) {
                return Collections.unmodifiableList(this.members_);
            }
            return this.membersBuilder_.getMessageList();
        }

        @Override
        public int getMembersCount() {
            if (this.membersBuilder_ == null) {
                return this.members_.size();
            }
            return this.membersBuilder_.getCount();
        }

        @Override
        public TeamMember getMembers(int n) {
            if (this.membersBuilder_ == null) {
                return this.members_.get(n);
            }
            return this.membersBuilder_.getMessage(n);
        }

        public Builder setMembers(int n, TeamMember teamMember) {
            if (this.membersBuilder_ == null) {
                if (teamMember == null) {
                    throw new NullPointerException();
                }
                this.ensureMembersIsMutable();
                this.members_.set(n, teamMember);
                this.onChanged();
            } else {
                this.membersBuilder_.setMessage(n, teamMember);
            }
            return this;
        }

        public Builder setMembers(int n, TeamMember.Builder builder) {
            if (this.membersBuilder_ == null) {
                this.ensureMembersIsMutable();
                this.members_.set(n, builder.com_lunarclient_apollo_team_v1_TeamMember_build());
                this.onChanged();
            } else {
                this.membersBuilder_.setMessage(n, builder.com_lunarclient_apollo_team_v1_TeamMember_build());
            }
            return this;
        }

        public Builder addMembers(TeamMember teamMember) {
            if (this.membersBuilder_ == null) {
                if (teamMember == null) {
                    throw new NullPointerException();
                }
                this.ensureMembersIsMutable();
                this.members_.add(teamMember);
                this.onChanged();
            } else {
                this.membersBuilder_.addMessage(teamMember);
            }
            return this;
        }

        public Builder addMembers(int n, TeamMember teamMember) {
            if (this.membersBuilder_ == null) {
                if (teamMember == null) {
                    throw new NullPointerException();
                }
                this.ensureMembersIsMutable();
                this.members_.add(n, teamMember);
                this.onChanged();
            } else {
                this.membersBuilder_.addMessage(n, teamMember);
            }
            return this;
        }

        public Builder addMembers(TeamMember.Builder builder) {
            if (this.membersBuilder_ == null) {
                this.ensureMembersIsMutable();
                this.members_.add(builder.com_lunarclient_apollo_team_v1_TeamMember_build());
                this.onChanged();
            } else {
                this.membersBuilder_.addMessage(builder.com_lunarclient_apollo_team_v1_TeamMember_build());
            }
            return this;
        }

        public Builder addMembers(int n, TeamMember.Builder builder) {
            if (this.membersBuilder_ == null) {
                this.ensureMembersIsMutable();
                this.members_.add(n, builder.com_lunarclient_apollo_team_v1_TeamMember_build());
                this.onChanged();
            } else {
                this.membersBuilder_.addMessage(n, builder.com_lunarclient_apollo_team_v1_TeamMember_build());
            }
            return this;
        }

        public Builder addAllMembers(Iterable<? extends TeamMember> iterable) {
            if (this.membersBuilder_ == null) {
                this.ensureMembersIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.members_);
                this.onChanged();
            } else {
                this.membersBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearMembers() {
            if (this.membersBuilder_ == null) {
                this.members_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.membersBuilder_.clear();
            }
            return this;
        }

        public Builder removeMembers(int n) {
            if (this.membersBuilder_ == null) {
                this.ensureMembersIsMutable();
                this.members_.remove(n);
                this.onChanged();
            } else {
                this.membersBuilder_.remove(n);
            }
            return this;
        }

        public TeamMember.Builder getMembersBuilder(int n) {
            return this.getMembersFieldBuilder().getBuilder(n);
        }

        @Override
        public TeamMemberOrBuilder getMembersOrBuilder(int n) {
            if (this.membersBuilder_ == null) {
                return this.members_.get(n);
            }
            return this.membersBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends TeamMemberOrBuilder> getMembersOrBuilderList() {
            if (this.membersBuilder_ != null) {
                return this.membersBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.members_);
        }

        public TeamMember.Builder addMembersBuilder() {
            return this.getMembersFieldBuilder().addBuilder(TeamMember.getDefaultInstance());
        }

        public TeamMember.Builder addMembersBuilder(int n) {
            return this.getMembersFieldBuilder().addBuilder(n, TeamMember.getDefaultInstance());
        }

        public List<TeamMember.Builder> getMembersBuilderList() {
            return this.getMembersFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<TeamMember, TeamMember.Builder, TeamMemberOrBuilder> getMembersFieldBuilder() {
            if (this.membersBuilder_ == null) {
                this.membersBuilder_ = new RepeatedFieldBuilderV3(this.members_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.members_ = null;
            }
            return this.membersBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_team_v1_UpdateTeamMembersMessage$Builder_clone();
        }
    }
}

