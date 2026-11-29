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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Component;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.team.v1.SchemaProto;
import com.lunarclient.apollo.team.v1.TeamMemberOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class TeamMember
extends GeneratedMessageV3
implements TeamMemberOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int PLAYER_UUID_FIELD_NUMBER = 1;
    private Uuid playerUuid_;
    public static final int PLAYER_DISPLAY_NAME_FIELD_NUMBER = 2;
    private Component playerDisplayName_;
    public static final int LOCATION_FIELD_NUMBER = 3;
    private Location location_;
    public static final int MARKER_COLOR_FIELD_NUMBER = 4;
    private Color markerColor_;
    public static final int ADVENTURE_JSON_PLAYER_NAME_FIELD_NUMBER = 5;
    volatile private Object adventureJsonPlayerName_ = "";
    private byte memoizedIsInitialized = -1;
    private static final TeamMember DEFAULT_INSTANCE = new TeamMember();
    private static final Parser<TeamMember> PARSER = new AbstractParser<TeamMember>(){

        @Override
        public TeamMember com_lunarclient_apollo_team_v1_TeamMember_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = TeamMember.newBuilder();
            try {
                builder.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_team_v1_TeamMember_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_team_v1_TeamMember_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_team_v1_TeamMember_buildPartial());
            }
            return builder.com_lunarclient_apollo_team_v1_TeamMember_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_TeamMember_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private TeamMember(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private TeamMember() {
        super();
        this.adventureJsonPlayerName_ = "";
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new TeamMember();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_team_v1_TeamMember_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_team_v1_TeamMember_fieldAccessorTable.ensureFieldAccessorsInitialized(TeamMember.class, Builder.class);
    }

    @Override
    public boolean hasPlayerUuid() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public Uuid getPlayerUuid() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
    }

    @Override
    public UuidOrBuilder getPlayerUuidOrBuilder() {
        return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
    }

    @Override
    @Deprecated
    public boolean hasPlayerDisplayName() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override
    @Deprecated
    public Component getPlayerDisplayName() {
        return this.playerDisplayName_ == null ? Component.getDefaultInstance() : this.playerDisplayName_;
    }

    @Override
    @Deprecated
    public ComponentOrBuilder getPlayerDisplayNameOrBuilder() {
        return this.playerDisplayName_ == null ? Component.getDefaultInstance() : this.playerDisplayName_;
    }

    @Override
    public boolean hasLocation() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override
    public Location getLocation() {
        return this.location_ == null ? Location.getDefaultInstance() : this.location_;
    }

    @Override
    public LocationOrBuilder getLocationOrBuilder() {
        return this.location_ == null ? Location.getDefaultInstance() : this.location_;
    }

    @Override
    public boolean hasMarkerColor() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override
    public Color getMarkerColor() {
        return this.markerColor_ == null ? Color.getDefaultInstance() : this.markerColor_;
    }

    @Override
    public ColorOrBuilder getMarkerColorOrBuilder() {
        return this.markerColor_ == null ? Color.getDefaultInstance() : this.markerColor_;
    }

    @Override
    public String getAdventureJsonPlayerName() {
        Object object = this.adventureJsonPlayerName_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.adventureJsonPlayerName_ = string;
        return string;
    }

    @Override
    public ByteString getAdventureJsonPlayerNameBytes() {
        Object object = this.adventureJsonPlayerName_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.adventureJsonPlayerName_ = byteString;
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
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(1, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeMessage(2, this.getPlayerDisplayName());
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(3, this.getLocation());
        }
        if ((this.bitField0_ & 8) != 0) {
            codedOutputStream.writeMessage(4, this.getMarkerColor());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.adventureJsonPlayerName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.adventureJsonPlayerName_);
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
            n += CodedOutputStream.computeMessageSize(1, this.getPlayerUuid());
        }
        if ((this.bitField0_ & 2) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getPlayerDisplayName());
        }
        if ((this.bitField0_ & 4) != 0) {
            n += CodedOutputStream.computeMessageSize(3, this.getLocation());
        }
        if ((this.bitField0_ & 8) != 0) {
            n += CodedOutputStream.computeMessageSize(4, this.getMarkerColor());
        }
        if (!GeneratedMessageV3.isStringEmpty(this.adventureJsonPlayerName_)) {
            n += GeneratedMessageV3.computeStringSize(5, this.adventureJsonPlayerName_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TeamMember)) {
            return super.equals(object);
        }
        TeamMember teamMember = (TeamMember)object;
        if (this.hasPlayerUuid() != teamMember.hasPlayerUuid()) {
            return false;
        }
        if (this.hasPlayerUuid() && !this.getPlayerUuid().equals(teamMember.getPlayerUuid())) {
            return false;
        }
        if (this.hasPlayerDisplayName() != teamMember.hasPlayerDisplayName()) {
            return false;
        }
        if (this.hasPlayerDisplayName() && !this.getPlayerDisplayName().equals(teamMember.getPlayerDisplayName())) {
            return false;
        }
        if (this.hasLocation() != teamMember.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(teamMember.getLocation())) {
            return false;
        }
        if (this.hasMarkerColor() != teamMember.hasMarkerColor()) {
            return false;
        }
        if (this.hasMarkerColor() && !this.getMarkerColor().equals(teamMember.getMarkerColor())) {
            return false;
        }
        if (!this.getAdventureJsonPlayerName().equals(teamMember.getAdventureJsonPlayerName())) {
            return false;
        }
        return this.getUnknownFields().equals(teamMember.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + TeamMember.getDescriptor().hashCode();
        if (this.hasPlayerUuid()) {
            n = 37 * n + 1;
            n = 53 * n + this.getPlayerUuid().hashCode();
        }
        if (this.hasPlayerDisplayName()) {
            n = 37 * n + 2;
            n = 53 * n + this.getPlayerDisplayName().hashCode();
        }
        if (this.hasLocation()) {
            n = 37 * n + 3;
            n = 53 * n + this.getLocation().hashCode();
        }
        if (this.hasMarkerColor()) {
            n = 37 * n + 4;
            n = 53 * n + this.getMarkerColor().hashCode();
        }
        n = 37 * n + 5;
        n = 53 * n + this.getAdventureJsonPlayerName().hashCode();
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static TeamMember parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static TeamMember parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static TeamMember parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static TeamMember parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static TeamMember parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static TeamMember parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static TeamMember parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static TeamMember parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static TeamMember parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static TeamMember parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static TeamMember parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static TeamMember parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_newBuilderForType() {
        return TeamMember.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_team_v1_TeamMember$Builder_toBuilder();
    }

    public static Builder newBuilder(TeamMember teamMember) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_team_v1_TeamMember$Builder_toBuilder().mergeFrom(teamMember);
    }

    @Override
    public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static TeamMember getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<TeamMember> parser() {
        return PARSER;
    }

    public Parser<TeamMember> getParserForType() {
        return PARSER;
    }

    @Override
    public TeamMember com_lunarclient_apollo_team_v1_TeamMember_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_team_v1_TeamMember_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_team_v1_TeamMember_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements TeamMemberOrBuilder {
        private int bitField0_;
        private Uuid playerUuid_;
        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> playerUuidBuilder_;
        private Component playerDisplayName_;
        private SingleFieldBuilderV3<Component, Component.Builder, ComponentOrBuilder> playerDisplayNameBuilder_;
        private Location location_;
        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> locationBuilder_;
        private Color markerColor_;
        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> markerColorBuilder_;
        private Object adventureJsonPlayerName_ = "";

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_team_v1_TeamMember_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_team_v1_TeamMember_fieldAccessorTable.ensureFieldAccessorsInitialized(TeamMember.class, Builder.class);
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
                this.getPlayerUuidFieldBuilder();
                this.getPlayerDisplayNameFieldBuilder();
                this.getLocationFieldBuilder();
                this.getMarkerColorFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.playerDisplayName_ = null;
            if (this.playerDisplayNameBuilder_ != null) {
                this.playerDisplayNameBuilder_.dispose();
                this.playerDisplayNameBuilder_ = null;
            }
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.markerColor_ = null;
            if (this.markerColorBuilder_ != null) {
                this.markerColorBuilder_.dispose();
                this.markerColorBuilder_ = null;
            }
            this.adventureJsonPlayerName_ = "";
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_team_v1_TeamMember_descriptor;
        }

        @Override
        public TeamMember com_lunarclient_apollo_team_v1_TeamMember_getDefaultInstanceForType() {
            return TeamMember.getDefaultInstance();
        }

        @Override
        public TeamMember com_lunarclient_apollo_team_v1_TeamMember_build() {
            TeamMember teamMember = this.com_lunarclient_apollo_team_v1_TeamMember_buildPartial();
            if (!teamMember.isInitialized()) {
                throw Builder.newUninitializedMessageException(teamMember);
            }
            return teamMember;
        }

        @Override
        public TeamMember com_lunarclient_apollo_team_v1_TeamMember_buildPartial() {
            TeamMember teamMember = new TeamMember(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(teamMember);
            }
            this.onBuilt();
            return teamMember;
        }

        private void buildPartial0(TeamMember teamMember) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 1) != 0) {
                teamMember.playerUuid_ = this.playerUuidBuilder_ == null ? this.playerUuid_ : this.playerUuidBuilder_.build();
                n2 |= 1;
            }
            if ((n & 2) != 0) {
                teamMember.playerDisplayName_ = this.playerDisplayNameBuilder_ == null ? this.playerDisplayName_ : this.playerDisplayNameBuilder_.build();
                n2 |= 2;
            }
            if ((n & 4) != 0) {
                teamMember.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 4;
            }
            if ((n & 8) != 0) {
                teamMember.markerColor_ = this.markerColorBuilder_ == null ? this.markerColor_ : this.markerColorBuilder_.build();
                n2 |= 8;
            }
            if ((n & 0x10) != 0) {
                teamMember.adventureJsonPlayerName_ = this.adventureJsonPlayerName_;
            }
            TeamMember teamMember2 = teamMember;
            teamMember2.bitField0_ = teamMember2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(Message message) {
            if (message instanceof TeamMember) {
                return this.mergeFrom((TeamMember)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(TeamMember teamMember) {
            if (teamMember == TeamMember.getDefaultInstance()) {
                return this;
            }
            if (teamMember.hasPlayerUuid()) {
                this.mergePlayerUuid(teamMember.getPlayerUuid());
            }
            if (teamMember.hasPlayerDisplayName()) {
                this.mergePlayerDisplayName(teamMember.getPlayerDisplayName());
            }
            if (teamMember.hasLocation()) {
                this.mergeLocation(teamMember.getLocation());
            }
            if (teamMember.hasMarkerColor()) {
                this.mergeMarkerColor(teamMember.getMarkerColor());
            }
            if (!teamMember.getAdventureJsonPlayerName().isEmpty()) {
                this.adventureJsonPlayerName_ = teamMember.adventureJsonPlayerName_;
                this.bitField0_ |= 0x10;
                this.onChanged();
            }
            this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeUnknownFields(teamMember.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block13: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block13;
                        }
                        case 10: {
                            codedInputStream.readMessage(this.getPlayerUuidFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 1;
                            continue block13;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getPlayerDisplayNameFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block13;
                        }
                        case 26: {
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 4;
                            continue block13;
                        }
                        case 34: {
                            codedInputStream.readMessage(this.getMarkerColorFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 8;
                            continue block13;
                        }
                        case 42: {
                            this.adventureJsonPlayerName_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 0x10;
                            continue block13;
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
        public boolean hasPlayerUuid() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override
        public Uuid getPlayerUuid() {
            if (this.playerUuidBuilder_ == null) {
                return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
            }
            return this.playerUuidBuilder_.getMessage();
        }

        public Builder setPlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if (uuid == null) {
                    throw new NullPointerException();
                }
                this.playerUuid_ = uuid;
            } else {
                this.playerUuidBuilder_.setMessage(uuid);
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder setPlayerUuid(Uuid.Builder builder) {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuid_ = builder.com_lunarclient_apollo_common_v1_Uuid_build();
            } else {
                this.playerUuidBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Uuid_build());
            }
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder mergePlayerUuid(Uuid uuid) {
            if (this.playerUuidBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0 && this.playerUuid_ != null && this.playerUuid_ != Uuid.getDefaultInstance()) {
                    this.getPlayerUuidBuilder().mergeFrom(uuid);
                } else {
                    this.playerUuid_ = uuid;
                }
            } else {
                this.playerUuidBuilder_.mergeFrom(uuid);
            }
            if (this.playerUuid_ != null) {
                this.bitField0_ |= 1;
                this.onChanged();
            }
            return this;
        }

        public Builder clearPlayerUuid() {
            this.bitField0_ &= 0xFFFFFFFE;
            this.playerUuid_ = null;
            if (this.playerUuidBuilder_ != null) {
                this.playerUuidBuilder_.dispose();
                this.playerUuidBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Uuid.Builder getPlayerUuidBuilder() {
            this.bitField0_ |= 1;
            this.onChanged();
            return this.getPlayerUuidFieldBuilder().getBuilder();
        }

        @Override
        public UuidOrBuilder getPlayerUuidOrBuilder() {
            if (this.playerUuidBuilder_ != null) {
                return this.playerUuidBuilder_.getMessageOrBuilder();
            }
            return this.playerUuid_ == null ? Uuid.getDefaultInstance() : this.playerUuid_;
        }

        private SingleFieldBuilderV3<Uuid, Uuid.Builder, UuidOrBuilder> getPlayerUuidFieldBuilder() {
            if (this.playerUuidBuilder_ == null) {
                this.playerUuidBuilder_ = new SingleFieldBuilderV3(this.getPlayerUuid(), this.getParentForChildren(), this.isClean());
                this.playerUuid_ = null;
            }
            return this.playerUuidBuilder_;
        }

        @Override
        @Deprecated
        public boolean hasPlayerDisplayName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        @Deprecated
        public Component getPlayerDisplayName() {
            if (this.playerDisplayNameBuilder_ == null) {
                return this.playerDisplayName_ == null ? Component.getDefaultInstance() : this.playerDisplayName_;
            }
            return this.playerDisplayNameBuilder_.getMessage();
        }

        @Deprecated
        public Builder setPlayerDisplayName(Component component) {
            if (this.playerDisplayNameBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.playerDisplayName_ = component;
            } else {
                this.playerDisplayNameBuilder_.setMessage(component);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder setPlayerDisplayName(Component.Builder builder) {
            if (this.playerDisplayNameBuilder_ == null) {
                this.playerDisplayName_ = builder.com_lunarclient_apollo_common_v1_Component_build();
            } else {
                this.playerDisplayNameBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Deprecated
        public Builder mergePlayerDisplayName(Component component) {
            if (this.playerDisplayNameBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.playerDisplayName_ != null && this.playerDisplayName_ != Component.getDefaultInstance()) {
                    this.getPlayerDisplayNameBuilder().mergeFrom(component);
                } else {
                    this.playerDisplayName_ = component;
                }
            } else {
                this.playerDisplayNameBuilder_.mergeFrom(component);
            }
            if (this.playerDisplayName_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        @Deprecated
        public Builder clearPlayerDisplayName() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.playerDisplayName_ = null;
            if (this.playerDisplayNameBuilder_ != null) {
                this.playerDisplayNameBuilder_.dispose();
                this.playerDisplayNameBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        @Deprecated
        public Component.Builder getPlayerDisplayNameBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getPlayerDisplayNameFieldBuilder().getBuilder();
        }

        @Override
        @Deprecated
        public ComponentOrBuilder getPlayerDisplayNameOrBuilder() {
            if (this.playerDisplayNameBuilder_ != null) {
                return this.playerDisplayNameBuilder_.getMessageOrBuilder();
            }
            return this.playerDisplayName_ == null ? Component.getDefaultInstance() : this.playerDisplayName_;
        }

        private SingleFieldBuilderV3<Component, Component.Builder, ComponentOrBuilder> getPlayerDisplayNameFieldBuilder() {
            if (this.playerDisplayNameBuilder_ == null) {
                this.playerDisplayNameBuilder_ = new SingleFieldBuilderV3(this.getPlayerDisplayName(), this.getParentForChildren(), this.isClean());
                this.playerDisplayName_ = null;
            }
            return this.playerDisplayNameBuilder_;
        }

        @Override
        public boolean hasLocation() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override
        public Location getLocation() {
            if (this.locationBuilder_ == null) {
                return this.location_ == null ? Location.getDefaultInstance() : this.location_;
            }
            return this.locationBuilder_.getMessage();
        }

        public Builder setLocation(Location location) {
            if (this.locationBuilder_ == null) {
                if (location == null) {
                    throw new NullPointerException();
                }
                this.location_ = location;
            } else {
                this.locationBuilder_.setMessage(location);
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder setLocation(Location.Builder builder) {
            if (this.locationBuilder_ == null) {
                this.location_ = builder.com_lunarclient_apollo_common_v1_Location_build();
            } else {
                this.locationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Location_build());
            }
            this.bitField0_ |= 4;
            this.onChanged();
            return this;
        }

        public Builder mergeLocation(Location location) {
            if (this.locationBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0 && this.location_ != null && this.location_ != Location.getDefaultInstance()) {
                    this.getLocationBuilder().mergeFrom(location);
                } else {
                    this.location_ = location;
                }
            } else {
                this.locationBuilder_.mergeFrom(location);
            }
            if (this.location_ != null) {
                this.bitField0_ |= 4;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLocation() {
            this.bitField0_ &= 0xFFFFFFFB;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Location.Builder getLocationBuilder() {
            this.bitField0_ |= 4;
            this.onChanged();
            return this.getLocationFieldBuilder().getBuilder();
        }

        @Override
        public LocationOrBuilder getLocationOrBuilder() {
            if (this.locationBuilder_ != null) {
                return this.locationBuilder_.getMessageOrBuilder();
            }
            return this.location_ == null ? Location.getDefaultInstance() : this.location_;
        }

        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> getLocationFieldBuilder() {
            if (this.locationBuilder_ == null) {
                this.locationBuilder_ = new SingleFieldBuilderV3(this.getLocation(), this.getParentForChildren(), this.isClean());
                this.location_ = null;
            }
            return this.locationBuilder_;
        }

        @Override
        public boolean hasMarkerColor() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override
        public Color getMarkerColor() {
            if (this.markerColorBuilder_ == null) {
                return this.markerColor_ == null ? Color.getDefaultInstance() : this.markerColor_;
            }
            return this.markerColorBuilder_.getMessage();
        }

        public Builder setMarkerColor(Color color) {
            if (this.markerColorBuilder_ == null) {
                if (color == null) {
                    throw new NullPointerException();
                }
                this.markerColor_ = color;
            } else {
                this.markerColorBuilder_.setMessage(color);
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder setMarkerColor(Color.Builder builder) {
            if (this.markerColorBuilder_ == null) {
                this.markerColor_ = builder.com_lunarclient_apollo_common_v1_Color_build();
            } else {
                this.markerColorBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Color_build());
            }
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder mergeMarkerColor(Color color) {
            if (this.markerColorBuilder_ == null) {
                if ((this.bitField0_ & 8) != 0 && this.markerColor_ != null && this.markerColor_ != Color.getDefaultInstance()) {
                    this.getMarkerColorBuilder().mergeFrom(color);
                } else {
                    this.markerColor_ = color;
                }
            } else {
                this.markerColorBuilder_.mergeFrom(color);
            }
            if (this.markerColor_ != null) {
                this.bitField0_ |= 8;
                this.onChanged();
            }
            return this;
        }

        public Builder clearMarkerColor() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.markerColor_ = null;
            if (this.markerColorBuilder_ != null) {
                this.markerColorBuilder_.dispose();
                this.markerColorBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Color.Builder getMarkerColorBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return this.getMarkerColorFieldBuilder().getBuilder();
        }

        @Override
        public ColorOrBuilder getMarkerColorOrBuilder() {
            if (this.markerColorBuilder_ != null) {
                return this.markerColorBuilder_.getMessageOrBuilder();
            }
            return this.markerColor_ == null ? Color.getDefaultInstance() : this.markerColor_;
        }

        private SingleFieldBuilderV3<Color, Color.Builder, ColorOrBuilder> getMarkerColorFieldBuilder() {
            if (this.markerColorBuilder_ == null) {
                this.markerColorBuilder_ = new SingleFieldBuilderV3(this.getMarkerColor(), this.getParentForChildren(), this.isClean());
                this.markerColor_ = null;
            }
            return this.markerColorBuilder_;
        }

        @Override
        public String getAdventureJsonPlayerName() {
            Object object = this.adventureJsonPlayerName_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.adventureJsonPlayerName_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getAdventureJsonPlayerNameBytes() {
            Object object = this.adventureJsonPlayerName_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.adventureJsonPlayerName_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setAdventureJsonPlayerName(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.adventureJsonPlayerName_ = string;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearAdventureJsonPlayerName() {
            this.adventureJsonPlayerName_ = TeamMember.getDefaultInstance().getAdventureJsonPlayerName();
            this.bitField0_ &= 0xFFFFFFEF;
            this.onChanged();
            return this;
        }

        public Builder setAdventureJsonPlayerNameBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            TeamMember.checkByteStringIsUtf8(byteString);
            this.adventureJsonPlayerName_ = byteString;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_team_v1_TeamMember_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_team_v1_TeamMember_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_team_v1_TeamMember_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_team_v1_TeamMember_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_team_v1_TeamMember_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_team_v1_TeamMember_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_team_v1_TeamMember$Builder_clone();
        }
    }
}

