/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.hologram.v1;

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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.Component;
import com.lunarclient.apollo.common.v1.ComponentOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;
import com.lunarclient.apollo.hologram.v1.DisplayHologramMessageOrBuilder;
import com.lunarclient.apollo.hologram.v1.SchemaProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DisplayHologramMessage
extends GeneratedMessageV3
implements DisplayHologramMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int ID_FIELD_NUMBER = 1;
    volatile private Object id_ = "";
    public static final int LOCATION_FIELD_NUMBER = 2;
    private Location location_;
    public static final int LINES_FIELD_NUMBER = 3;
    private List<Component> lines_;
    public static final int SHOW_THROUGH_WALLS_FIELD_NUMBER = 4;
    private boolean showThroughWalls_ = false;
    public static final int SHOW_SHADOW_FIELD_NUMBER = 5;
    private boolean showShadow_ = false;
    public static final int SHOW_BACKGROUND_FIELD_NUMBER = 6;
    private boolean showBackground_ = false;
    public static final int ADVENTURE_JSON_LINES_FIELD_NUMBER = 7;
    private LazyStringArrayList adventureJsonLines_ = LazyStringArrayList.emptyList();
    private byte memoizedIsInitialized = -1;
    private static final DisplayHologramMessage DEFAULT_INSTANCE = new DisplayHologramMessage();
    private static final Parser<DisplayHologramMessage> PARSER = new AbstractParser<DisplayHologramMessage>(){

        @Override
        public DisplayHologramMessage com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = DisplayHologramMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private DisplayHologramMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private DisplayHologramMessage() {
        super();
        this.id_ = "";
        this.lines_ = Collections.emptyList();
        this.adventureJsonLines_ = LazyStringArrayList.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DisplayHologramMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SchemaProto.internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SchemaProto.internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayHologramMessage.class, Builder.class);
    }

    @Override
    public String getId() {
        Object object = this.id_;
        if (object instanceof String) {
            return (String)object;
        }
        ByteString byteString = (ByteString)object;
        String string = byteString.toStringUtf8();
        this.id_ = string;
        return string;
    }

    @Override
    public ByteString getIdBytes() {
        Object object = this.id_;
        if (object instanceof String) {
            ByteString byteString = ByteString.copyFromUtf8((String)object);
            this.id_ = byteString;
            return byteString;
        }
        return (ByteString)object;
    }

    @Override
    public boolean hasLocation() {
        return (this.bitField0_ & 1) != 0;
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
    @Deprecated
    public List<Component> getLinesList() {
        return this.lines_;
    }

    @Override
    @Deprecated
    public List<? extends ComponentOrBuilder> getLinesOrBuilderList() {
        return this.lines_;
    }

    @Override
    @Deprecated
    public int getLinesCount() {
        return this.lines_.size();
    }

    @Override
    @Deprecated
    public Component getLines(int n) {
        return this.lines_.get(n);
    }

    @Override
    @Deprecated
    public ComponentOrBuilder getLinesOrBuilder(int n) {
        return this.lines_.get(n);
    }

    @Override
    public boolean getShowThroughWalls() {
        return this.showThroughWalls_;
    }

    @Override
    public boolean getShowShadow() {
        return this.showShadow_;
    }

    @Override
    public boolean getShowBackground() {
        return this.showBackground_;
    }

    public ProtocolStringList com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList() {
        return this.adventureJsonLines_;
    }

    @Override
    public int getAdventureJsonLinesCount() {
        return this.adventureJsonLines_.size();
    }

    @Override
    public String getAdventureJsonLines(int n) {
        return this.adventureJsonLines_.get(n);
    }

    @Override
    public ByteString getAdventureJsonLinesBytes(int n) {
        return this.adventureJsonLines_.getByteString(n);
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
        int n;
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.id_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getLocation());
        }
        for (n = 0; n < this.lines_.size(); ++n) {
            codedOutputStream.writeMessage(3, this.lines_.get(n));
        }
        if (this.showThroughWalls_) {
            codedOutputStream.writeBool(4, this.showThroughWalls_);
        }
        if (this.showShadow_) {
            codedOutputStream.writeBool(5, this.showShadow_);
        }
        if (this.showBackground_) {
            codedOutputStream.writeBool(6, this.showBackground_);
        }
        for (n = 0; n < this.adventureJsonLines_.size(); ++n) {
            GeneratedMessageV3.writeString(codedOutputStream, 7, this.adventureJsonLines_.getRaw(n));
        }
        this.getUnknownFields().writeTo(codedOutputStream);
    }

    @Override
    public int getSerializedSize() {
        int n;
        int n2 = this.memoizedSize;
        if (n2 != -1) {
            return n2;
        }
        n2 = 0;
        if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
            n2 += GeneratedMessageV3.computeStringSize(1, this.id_);
        }
        if ((this.bitField0_ & 1) != 0) {
            n2 += CodedOutputStream.computeMessageSize(2, this.getLocation());
        }
        for (n = 0; n < this.lines_.size(); ++n) {
            n2 += CodedOutputStream.computeMessageSize(3, this.lines_.get(n));
        }
        if (this.showThroughWalls_) {
            n2 += CodedOutputStream.computeBoolSize(4, this.showThroughWalls_);
        }
        if (this.showShadow_) {
            n2 += CodedOutputStream.computeBoolSize(5, this.showShadow_);
        }
        if (this.showBackground_) {
            n2 += CodedOutputStream.computeBoolSize(6, this.showBackground_);
        }
        n = 0;
        for (int i = 0; i < this.adventureJsonLines_.size(); ++i) {
            n += DisplayHologramMessage.computeStringSizeNoTag(this.adventureJsonLines_.getRaw(i));
        }
        n2 += n;
        n2 += 1 * this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList().size();
        this.memoizedSize = n2 += this.getUnknownFields().getSerializedSize();
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DisplayHologramMessage)) {
            return super.equals(object);
        }
        DisplayHologramMessage displayHologramMessage = (DisplayHologramMessage)object;
        if (!this.getId().equals(displayHologramMessage.getId())) {
            return false;
        }
        if (this.hasLocation() != displayHologramMessage.hasLocation()) {
            return false;
        }
        if (this.hasLocation() && !this.getLocation().equals(displayHologramMessage.getLocation())) {
            return false;
        }
        if (!this.getLinesList().equals(displayHologramMessage.getLinesList())) {
            return false;
        }
        if (this.getShowThroughWalls() != displayHologramMessage.getShowThroughWalls()) {
            return false;
        }
        if (this.getShowShadow() != displayHologramMessage.getShowShadow()) {
            return false;
        }
        if (this.getShowBackground() != displayHologramMessage.getShowBackground()) {
            return false;
        }
        if (!this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList().equals(displayHologramMessage.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList())) {
            return false;
        }
        return this.getUnknownFields().equals(displayHologramMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + DisplayHologramMessage.getDescriptor().hashCode();
        n = 37 * n + 1;
        n = 53 * n + this.getId().hashCode();
        if (this.hasLocation()) {
            n = 37 * n + 2;
            n = 53 * n + this.getLocation().hashCode();
        }
        if (this.getLinesCount() > 0) {
            n = 37 * n + 3;
            n = 53 * n + this.getLinesList().hashCode();
        }
        n = 37 * n + 4;
        n = 53 * n + Internal.hashBoolean(this.getShowThroughWalls());
        n = 37 * n + 5;
        n = 53 * n + Internal.hashBoolean(this.getShowShadow());
        n = 37 * n + 6;
        n = 53 * n + Internal.hashBoolean(this.getShowBackground());
        if (this.getAdventureJsonLinesCount() > 0) {
            n = 37 * n + 7;
            n = 53 * n + this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static DisplayHologramMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static DisplayHologramMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DisplayHologramMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static DisplayHologramMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static DisplayHologramMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static DisplayHologramMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static DisplayHologramMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DisplayHologramMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayHologramMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DisplayHologramMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DisplayHologramMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DisplayHologramMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_newBuilderForType() {
        return DisplayHologramMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(DisplayHologramMessage displayHologramMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_toBuilder().mergeFrom(displayHologramMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static DisplayHologramMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DisplayHologramMessage> parser() {
        return PARSER;
    }

    public Parser<DisplayHologramMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public DisplayHologramMessage com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_getDefaultInstanceForType();
    }

    public List java_util_List_getAdventureJsonLinesList() {
        return this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements DisplayHologramMessageOrBuilder {
        private int bitField0_;
        private Object id_ = "";
        private Location location_;
        private SingleFieldBuilderV3<Location, Location.Builder, LocationOrBuilder> locationBuilder_;
        private List<Component> lines_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<Component, Component.Builder, ComponentOrBuilder> linesBuilder_;
        private boolean showThroughWalls_;
        private boolean showShadow_;
        private boolean showBackground_;
        private LazyStringArrayList adventureJsonLines_ = LazyStringArrayList.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return SchemaProto.internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SchemaProto.internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayHologramMessage.class, Builder.class);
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
                this.getLocationFieldBuilder();
                this.getLinesFieldBuilder();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.id_ = "";
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            if (this.linesBuilder_ == null) {
                this.lines_ = Collections.emptyList();
            } else {
                this.lines_ = null;
                this.linesBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFB;
            this.showThroughWalls_ = false;
            this.showShadow_ = false;
            this.showBackground_ = false;
            this.adventureJsonLines_ = LazyStringArrayList.emptyList();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SchemaProto.internal_static_lunarclient_apollo_hologram_v1_DisplayHologramMessage_descriptor;
        }

        @Override
        public DisplayHologramMessage com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_getDefaultInstanceForType() {
            return DisplayHologramMessage.getDefaultInstance();
        }

        @Override
        public DisplayHologramMessage com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_build() {
            DisplayHologramMessage displayHologramMessage = this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_buildPartial();
            if (!displayHologramMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(displayHologramMessage);
            }
            return displayHologramMessage;
        }

        @Override
        public DisplayHologramMessage com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_buildPartial() {
            DisplayHologramMessage displayHologramMessage = new DisplayHologramMessage(this);
            this.buildPartialRepeatedFields(displayHologramMessage);
            if (this.bitField0_ != 0) {
                this.buildPartial0(displayHologramMessage);
            }
            this.onBuilt();
            return displayHologramMessage;
        }

        private void buildPartialRepeatedFields(DisplayHologramMessage displayHologramMessage) {
            if (this.linesBuilder_ == null) {
                if ((this.bitField0_ & 4) != 0) {
                    this.lines_ = Collections.unmodifiableList(this.lines_);
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                displayHologramMessage.lines_ = this.lines_;
            } else {
                displayHologramMessage.lines_ = this.linesBuilder_.build();
            }
        }

        private void buildPartial0(DisplayHologramMessage displayHologramMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                displayHologramMessage.id_ = this.id_;
            }
            int n2 = 0;
            if ((n & 2) != 0) {
                displayHologramMessage.location_ = this.locationBuilder_ == null ? this.location_ : this.locationBuilder_.build();
                n2 |= 1;
            }
            if ((n & 8) != 0) {
                displayHologramMessage.showThroughWalls_ = this.showThroughWalls_;
            }
            if ((n & 0x10) != 0) {
                displayHologramMessage.showShadow_ = this.showShadow_;
            }
            if ((n & 0x20) != 0) {
                displayHologramMessage.showBackground_ = this.showBackground_;
            }
            if ((n & 0x40) != 0) {
                this.adventureJsonLines_.makeImmutable();
                displayHologramMessage.adventureJsonLines_ = this.adventureJsonLines_;
            }
            DisplayHologramMessage displayHologramMessage2 = displayHologramMessage;
            displayHologramMessage2.bitField0_ = displayHologramMessage2.bitField0_ | n2;
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(Message message) {
            if (message instanceof DisplayHologramMessage) {
                return this.mergeFrom((DisplayHologramMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DisplayHologramMessage displayHologramMessage) {
            if (displayHologramMessage == DisplayHologramMessage.getDefaultInstance()) {
                return this;
            }
            if (!displayHologramMessage.getId().isEmpty()) {
                this.id_ = displayHologramMessage.id_;
                this.bitField0_ |= 1;
                this.onChanged();
            }
            if (displayHologramMessage.hasLocation()) {
                this.mergeLocation(displayHologramMessage.getLocation());
            }
            if (this.linesBuilder_ == null) {
                if (!displayHologramMessage.lines_.isEmpty()) {
                    if (this.lines_.isEmpty()) {
                        this.lines_ = displayHologramMessage.lines_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    } else {
                        this.ensureLinesIsMutable();
                        this.lines_.addAll(displayHologramMessage.lines_);
                    }
                    this.onChanged();
                }
            } else if (!displayHologramMessage.lines_.isEmpty()) {
                if (this.linesBuilder_.isEmpty()) {
                    this.linesBuilder_.dispose();
                    this.linesBuilder_ = null;
                    this.lines_ = displayHologramMessage.lines_;
                    this.bitField0_ &= 0xFFFFFFFB;
                    this.linesBuilder_ = alwaysUseFieldBuilders ? this.getLinesFieldBuilder() : null;
                } else {
                    this.linesBuilder_.addAllMessages(displayHologramMessage.lines_);
                }
            }
            if (displayHologramMessage.getShowThroughWalls()) {
                this.setShowThroughWalls(displayHologramMessage.getShowThroughWalls());
            }
            if (displayHologramMessage.getShowShadow()) {
                this.setShowShadow(displayHologramMessage.getShowShadow());
            }
            if (displayHologramMessage.getShowBackground()) {
                this.setShowBackground(displayHologramMessage.getShowBackground());
            }
            if (!displayHologramMessage.adventureJsonLines_.isEmpty()) {
                if (this.adventureJsonLines_.isEmpty()) {
                    this.adventureJsonLines_ = displayHologramMessage.adventureJsonLines_;
                    this.bitField0_ |= 0x40;
                } else {
                    this.ensureAdventureJsonLinesIsMutable();
                    this.adventureJsonLines_.addAll(displayHologramMessage.adventureJsonLines_);
                }
                this.onChanged();
            }
            this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeUnknownFields(displayHologramMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            if (extensionRegistryLite == null) {
                throw new NullPointerException();
            }
            try {
                boolean bl = false;
                block15: while (!bl) {
                    int n = codedInputStream.readTag();
                    switch (n) {
                        case 0: {
                            bl = true;
                            continue block15;
                        }
                        case 10: {
                            this.id_ = codedInputStream.readStringRequireUtf8();
                            this.bitField0_ |= 1;
                            continue block15;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.bitField0_ |= 2;
                            continue block15;
                        }
                        case 26: {
                            Object object = codedInputStream.readMessage(Component.parser(), extensionRegistryLite);
                            if (this.linesBuilder_ == null) {
                                this.ensureLinesIsMutable();
                                this.lines_.add((Component)object);
                                continue block15;
                            }
                            this.linesBuilder_.addMessage((Component)object);
                            continue block15;
                        }
                        case 32: {
                            this.showThroughWalls_ = codedInputStream.readBool();
                            this.bitField0_ |= 8;
                            continue block15;
                        }
                        case 40: {
                            this.showShadow_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x10;
                            continue block15;
                        }
                        case 48: {
                            this.showBackground_ = codedInputStream.readBool();
                            this.bitField0_ |= 0x20;
                            continue block15;
                        }
                        case 58: {
                            Object object = codedInputStream.readStringRequireUtf8();
                            this.ensureAdventureJsonLinesIsMutable();
                            this.adventureJsonLines_.add(object);
                            continue block15;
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
        public String getId() {
            Object object = this.id_;
            if (!(object instanceof String)) {
                ByteString byteString = (ByteString)object;
                String string = byteString.toStringUtf8();
                this.id_ = string;
                return string;
            }
            return (String)object;
        }

        @Override
        public ByteString getIdBytes() {
            Object object = this.id_;
            if (object instanceof String) {
                ByteString byteString = ByteString.copyFromUtf8((String)object);
                this.id_ = byteString;
                return byteString;
            }
            return (ByteString)object;
        }

        public Builder setId(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.id_ = string;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearId() {
            this.id_ = DisplayHologramMessage.getDefaultInstance().getId();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayHologramMessage.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasLocation() {
            return (this.bitField0_ & 2) != 0;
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
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setLocation(Location.Builder builder) {
            if (this.locationBuilder_ == null) {
                this.location_ = builder.com_lunarclient_apollo_common_v1_Location_build();
            } else {
                this.locationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_Location_build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeLocation(Location location) {
            if (this.locationBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.location_ != null && this.location_ != Location.getDefaultInstance()) {
                    this.getLocationBuilder().mergeFrom(location);
                } else {
                    this.location_ = location;
                }
            } else {
                this.locationBuilder_.mergeFrom(location);
            }
            if (this.location_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearLocation() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.location_ = null;
            if (this.locationBuilder_ != null) {
                this.locationBuilder_.dispose();
                this.locationBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public Location.Builder getLocationBuilder() {
            this.bitField0_ |= 2;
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

        private void ensureLinesIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.lines_ = new ArrayList<Component>(this.lines_);
                this.bitField0_ |= 4;
            }
        }

        @Override
        @Deprecated
        public List<Component> getLinesList() {
            if (this.linesBuilder_ == null) {
                return Collections.unmodifiableList(this.lines_);
            }
            return this.linesBuilder_.getMessageList();
        }

        @Override
        @Deprecated
        public int getLinesCount() {
            if (this.linesBuilder_ == null) {
                return this.lines_.size();
            }
            return this.linesBuilder_.getCount();
        }

        @Override
        @Deprecated
        public Component getLines(int n) {
            if (this.linesBuilder_ == null) {
                return this.lines_.get(n);
            }
            return this.linesBuilder_.getMessage(n);
        }

        @Deprecated
        public Builder setLines(int n, Component component) {
            if (this.linesBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureLinesIsMutable();
                this.lines_.set(n, component);
                this.onChanged();
            } else {
                this.linesBuilder_.setMessage(n, component);
            }
            return this;
        }

        @Deprecated
        public Builder setLines(int n, Component.Builder builder) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                this.lines_.set(n, builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.linesBuilder_.setMessage(n, builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        @Deprecated
        public Builder addLines(Component component) {
            if (this.linesBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureLinesIsMutable();
                this.lines_.add(component);
                this.onChanged();
            } else {
                this.linesBuilder_.addMessage(component);
            }
            return this;
        }

        @Deprecated
        public Builder addLines(int n, Component component) {
            if (this.linesBuilder_ == null) {
                if (component == null) {
                    throw new NullPointerException();
                }
                this.ensureLinesIsMutable();
                this.lines_.add(n, component);
                this.onChanged();
            } else {
                this.linesBuilder_.addMessage(n, component);
            }
            return this;
        }

        @Deprecated
        public Builder addLines(Component.Builder builder) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                this.lines_.add(builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.linesBuilder_.addMessage(builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        @Deprecated
        public Builder addLines(int n, Component.Builder builder) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                this.lines_.add(n, builder.com_lunarclient_apollo_common_v1_Component_build());
                this.onChanged();
            } else {
                this.linesBuilder_.addMessage(n, builder.com_lunarclient_apollo_common_v1_Component_build());
            }
            return this;
        }

        @Deprecated
        public Builder addAllLines(Iterable<? extends Component> iterable) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.lines_);
                this.onChanged();
            } else {
                this.linesBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        @Deprecated
        public Builder clearLines() {
            if (this.linesBuilder_ == null) {
                this.lines_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFB;
                this.onChanged();
            } else {
                this.linesBuilder_.clear();
            }
            return this;
        }

        @Deprecated
        public Builder removeLines(int n) {
            if (this.linesBuilder_ == null) {
                this.ensureLinesIsMutable();
                this.lines_.remove(n);
                this.onChanged();
            } else {
                this.linesBuilder_.remove(n);
            }
            return this;
        }

        @Deprecated
        public Component.Builder getLinesBuilder(int n) {
            return this.getLinesFieldBuilder().getBuilder(n);
        }

        @Override
        @Deprecated
        public ComponentOrBuilder getLinesOrBuilder(int n) {
            if (this.linesBuilder_ == null) {
                return this.lines_.get(n);
            }
            return this.linesBuilder_.getMessageOrBuilder(n);
        }

        @Override
        @Deprecated
        public List<? extends ComponentOrBuilder> getLinesOrBuilderList() {
            if (this.linesBuilder_ != null) {
                return this.linesBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.lines_);
        }

        @Deprecated
        public Component.Builder addLinesBuilder() {
            return this.getLinesFieldBuilder().addBuilder(Component.getDefaultInstance());
        }

        @Deprecated
        public Component.Builder addLinesBuilder(int n) {
            return this.getLinesFieldBuilder().addBuilder(n, Component.getDefaultInstance());
        }

        @Deprecated
        public List<Component.Builder> getLinesBuilderList() {
            return this.getLinesFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<Component, Component.Builder, ComponentOrBuilder> getLinesFieldBuilder() {
            if (this.linesBuilder_ == null) {
                this.linesBuilder_ = new RepeatedFieldBuilderV3(this.lines_, (this.bitField0_ & 4) != 0, this.getParentForChildren(), this.isClean());
                this.lines_ = null;
            }
            return this.linesBuilder_;
        }

        @Override
        public boolean getShowThroughWalls() {
            return this.showThroughWalls_;
        }

        public Builder setShowThroughWalls(boolean bl) {
            this.showThroughWalls_ = bl;
            this.bitField0_ |= 8;
            this.onChanged();
            return this;
        }

        public Builder clearShowThroughWalls() {
            this.bitField0_ &= 0xFFFFFFF7;
            this.showThroughWalls_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowShadow() {
            return this.showShadow_;
        }

        public Builder setShowShadow(boolean bl) {
            this.showShadow_ = bl;
            this.bitField0_ |= 0x10;
            this.onChanged();
            return this;
        }

        public Builder clearShowShadow() {
            this.bitField0_ &= 0xFFFFFFEF;
            this.showShadow_ = false;
            this.onChanged();
            return this;
        }

        @Override
        public boolean getShowBackground() {
            return this.showBackground_;
        }

        public Builder setShowBackground(boolean bl) {
            this.showBackground_ = bl;
            this.bitField0_ |= 0x20;
            this.onChanged();
            return this;
        }

        public Builder clearShowBackground() {
            this.bitField0_ &= 0xFFFFFFDF;
            this.showBackground_ = false;
            this.onChanged();
            return this;
        }

        private void ensureAdventureJsonLinesIsMutable() {
            if (!this.adventureJsonLines_.isModifiable()) {
                this.adventureJsonLines_ = new LazyStringArrayList(this.adventureJsonLines_);
            }
            this.bitField0_ |= 0x40;
        }

        public ProtocolStringList com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList() {
            this.adventureJsonLines_.makeImmutable();
            return this.adventureJsonLines_;
        }

        @Override
        public int getAdventureJsonLinesCount() {
            return this.adventureJsonLines_.size();
        }

        @Override
        public String getAdventureJsonLines(int n) {
            return this.adventureJsonLines_.get(n);
        }

        @Override
        public ByteString getAdventureJsonLinesBytes(int n) {
            return this.adventureJsonLines_.getByteString(n);
        }

        public Builder setAdventureJsonLines(int n, String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureAdventureJsonLinesIsMutable();
            this.adventureJsonLines_.set(n, string);
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder addAdventureJsonLines(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureAdventureJsonLinesIsMutable();
            this.adventureJsonLines_.add(string);
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder addAllAdventureJsonLines(Iterable<String> iterable) {
            this.ensureAdventureJsonLinesIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.adventureJsonLines_);
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        public Builder clearAdventureJsonLines() {
            this.adventureJsonLines_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= 0xFFFFFFBF;
            this.onChanged();
            return this;
        }

        public Builder addAdventureJsonLinesBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            DisplayHologramMessage.checkByteStringIsUtf8(byteString);
            this.ensureAdventureJsonLinesIsMutable();
            this.adventureJsonLines_.add(byteString);
            this.bitField0_ |= 0x40;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_hologram_v1_DisplayHologramMessage$Builder_clone();
        }

        public List java_util_List_getAdventureJsonLinesList() {
            return this.com_google_protobuf_ProtocolStringList_getAdventureJsonLinesList();
        }
    }
}

