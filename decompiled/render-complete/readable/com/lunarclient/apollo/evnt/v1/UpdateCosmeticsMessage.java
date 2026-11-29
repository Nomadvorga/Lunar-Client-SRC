/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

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
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.evnt.v1.CosmeticsProto;
import com.lunarclient.apollo.evnt.v1.UpdateCosmeticsMessageOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class UpdateCosmeticsMessage
extends GeneratedMessageV3
implements UpdateCosmeticsMessageOrBuilder {
    private static final long serialVersionUID = 0L;
    public static final int MODEL_LOCATIONS_FIELD_NUMBER = 1;
    private LazyStringArrayList modelLocations_ = LazyStringArrayList.emptyList();
    public static final int ANIMATION_LOCATIONS_FIELD_NUMBER = 2;
    private LazyStringArrayList animationLocations_ = LazyStringArrayList.emptyList();
    private byte memoizedIsInitialized = -1;
    private static final UpdateCosmeticsMessage DEFAULT_INSTANCE = new UpdateCosmeticsMessage();
    private static final Parser<UpdateCosmeticsMessage> PARSER = new AbstractParser<UpdateCosmeticsMessage>(){

        @Override
        public UpdateCosmeticsMessage com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = UpdateCosmeticsMessage.newBuilder();
            try {
                builder.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_buildPartial());
            }
            return builder.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private UpdateCosmeticsMessage(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private UpdateCosmeticsMessage() {
        super();
        this.modelLocations_ = LazyStringArrayList.emptyList();
        this.animationLocations_ = LazyStringArrayList.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new UpdateCosmeticsMessage();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateCosmeticsMessage.class, Builder.class);
    }

    public ProtocolStringList com_google_protobuf_ProtocolStringList_getModelLocationsList() {
        return this.modelLocations_;
    }

    @Override
    public int getModelLocationsCount() {
        return this.modelLocations_.size();
    }

    @Override
    public String getModelLocations(int n) {
        return this.modelLocations_.get(n);
    }

    @Override
    public ByteString getModelLocationsBytes(int n) {
        return this.modelLocations_.getByteString(n);
    }

    public ProtocolStringList com_google_protobuf_ProtocolStringList_getAnimationLocationsList() {
        return this.animationLocations_;
    }

    @Override
    public int getAnimationLocationsCount() {
        return this.animationLocations_.size();
    }

    @Override
    public String getAnimationLocations(int n) {
        return this.animationLocations_.get(n);
    }

    @Override
    public ByteString getAnimationLocationsBytes(int n) {
        return this.animationLocations_.getByteString(n);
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
        for (n = 0; n < this.modelLocations_.size(); ++n) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.modelLocations_.getRaw(n));
        }
        for (n = 0; n < this.animationLocations_.size(); ++n) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.animationLocations_.getRaw(n));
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
        int n3 = 0;
        for (n = 0; n < this.modelLocations_.size(); ++n) {
            n3 += UpdateCosmeticsMessage.computeStringSizeNoTag(this.modelLocations_.getRaw(n));
        }
        n2 += n3;
        n2 += 1 * this.com_google_protobuf_ProtocolStringList_getModelLocationsList().size();
        n3 = 0;
        for (n = 0; n < this.animationLocations_.size(); ++n) {
            n3 += UpdateCosmeticsMessage.computeStringSizeNoTag(this.animationLocations_.getRaw(n));
        }
        n2 += n3;
        n2 += 1 * this.com_google_protobuf_ProtocolStringList_getAnimationLocationsList().size();
        this.memoizedSize = n2 += this.getUnknownFields().getSerializedSize();
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof UpdateCosmeticsMessage)) {
            return super.equals(object);
        }
        UpdateCosmeticsMessage updateCosmeticsMessage = (UpdateCosmeticsMessage)object;
        if (!this.com_google_protobuf_ProtocolStringList_getModelLocationsList().equals(updateCosmeticsMessage.com_google_protobuf_ProtocolStringList_getModelLocationsList())) {
            return false;
        }
        if (!this.com_google_protobuf_ProtocolStringList_getAnimationLocationsList().equals(updateCosmeticsMessage.com_google_protobuf_ProtocolStringList_getAnimationLocationsList())) {
            return false;
        }
        return this.getUnknownFields().equals(updateCosmeticsMessage.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + UpdateCosmeticsMessage.getDescriptor().hashCode();
        if (this.getModelLocationsCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.com_google_protobuf_ProtocolStringList_getModelLocationsList().hashCode();
        }
        if (this.getAnimationLocationsCount() > 0) {
            n = 37 * n + 2;
            n = 53 * n + this.com_google_protobuf_ProtocolStringList_getAnimationLocationsList().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static UpdateCosmeticsMessage parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static UpdateCosmeticsMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static UpdateCosmeticsMessage parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static UpdateCosmeticsMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static UpdateCosmeticsMessage parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static UpdateCosmeticsMessage parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static UpdateCosmeticsMessage parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateCosmeticsMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateCosmeticsMessage parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateCosmeticsMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static UpdateCosmeticsMessage parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static UpdateCosmeticsMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_newBuilderForType() {
        return UpdateCosmeticsMessage.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_toBuilder();
    }

    public static Builder newBuilder(UpdateCosmeticsMessage updateCosmeticsMessage) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_toBuilder().mergeFrom(updateCosmeticsMessage);
    }

    @Override
    public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static UpdateCosmeticsMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<UpdateCosmeticsMessage> parser() {
        return PARSER;
    }

    public Parser<UpdateCosmeticsMessage> getParserForType() {
        return PARSER;
    }

    @Override
    public UpdateCosmeticsMessage com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_getDefaultInstanceForType();
    }

    public List java_util_List_getAnimationLocationsList() {
        return this.com_google_protobuf_ProtocolStringList_getAnimationLocationsList();
    }

    public List java_util_List_getModelLocationsList() {
        return this.com_google_protobuf_ProtocolStringList_getModelLocationsList();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements UpdateCosmeticsMessageOrBuilder {
        private int bitField0_;
        private LazyStringArrayList modelLocations_ = LazyStringArrayList.emptyList();
        private LazyStringArrayList animationLocations_ = LazyStringArrayList.emptyList();

        public static final Descriptors.Descriptor getDescriptor() {
            return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateCosmeticsMessage.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            this.modelLocations_ = LazyStringArrayList.emptyList();
            this.animationLocations_ = LazyStringArrayList.emptyList();
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return CosmeticsProto.internal_static_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_descriptor;
        }

        @Override
        public UpdateCosmeticsMessage com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_getDefaultInstanceForType() {
            return UpdateCosmeticsMessage.getDefaultInstance();
        }

        @Override
        public UpdateCosmeticsMessage com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_build() {
            UpdateCosmeticsMessage updateCosmeticsMessage = this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_buildPartial();
            if (!updateCosmeticsMessage.isInitialized()) {
                throw Builder.newUninitializedMessageException(updateCosmeticsMessage);
            }
            return updateCosmeticsMessage;
        }

        @Override
        public UpdateCosmeticsMessage com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_buildPartial() {
            UpdateCosmeticsMessage updateCosmeticsMessage = new UpdateCosmeticsMessage(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(updateCosmeticsMessage);
            }
            this.onBuilt();
            return updateCosmeticsMessage;
        }

        private void buildPartial0(UpdateCosmeticsMessage updateCosmeticsMessage) {
            int n = this.bitField0_;
            if ((n & 1) != 0) {
                this.modelLocations_.makeImmutable();
                updateCosmeticsMessage.modelLocations_ = this.modelLocations_;
            }
            if ((n & 2) != 0) {
                this.animationLocations_.makeImmutable();
                updateCosmeticsMessage.animationLocations_ = this.animationLocations_;
            }
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(Message message) {
            if (message instanceof UpdateCosmeticsMessage) {
                return this.mergeFrom((UpdateCosmeticsMessage)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(UpdateCosmeticsMessage updateCosmeticsMessage) {
            if (updateCosmeticsMessage == UpdateCosmeticsMessage.getDefaultInstance()) {
                return this;
            }
            if (!updateCosmeticsMessage.modelLocations_.isEmpty()) {
                if (this.modelLocations_.isEmpty()) {
                    this.modelLocations_ = updateCosmeticsMessage.modelLocations_;
                    this.bitField0_ |= 1;
                } else {
                    this.ensureModelLocationsIsMutable();
                    this.modelLocations_.addAll(updateCosmeticsMessage.modelLocations_);
                }
                this.onChanged();
            }
            if (!updateCosmeticsMessage.animationLocations_.isEmpty()) {
                if (this.animationLocations_.isEmpty()) {
                    this.animationLocations_ = updateCosmeticsMessage.animationLocations_;
                    this.bitField0_ |= 2;
                } else {
                    this.ensureAnimationLocationsIsMutable();
                    this.animationLocations_.addAll(updateCosmeticsMessage.animationLocations_);
                }
                this.onChanged();
            }
            this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeUnknownFields(updateCosmeticsMessage.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            String string = codedInputStream.readStringRequireUtf8();
                            this.ensureModelLocationsIsMutable();
                            this.modelLocations_.add(string);
                            continue block10;
                        }
                        case 18: {
                            String string = codedInputStream.readStringRequireUtf8();
                            this.ensureAnimationLocationsIsMutable();
                            this.animationLocations_.add(string);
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

        private void ensureModelLocationsIsMutable() {
            if (!this.modelLocations_.isModifiable()) {
                this.modelLocations_ = new LazyStringArrayList(this.modelLocations_);
            }
            this.bitField0_ |= 1;
        }

        public ProtocolStringList com_google_protobuf_ProtocolStringList_getModelLocationsList() {
            this.modelLocations_.makeImmutable();
            return this.modelLocations_;
        }

        @Override
        public int getModelLocationsCount() {
            return this.modelLocations_.size();
        }

        @Override
        public String getModelLocations(int n) {
            return this.modelLocations_.get(n);
        }

        @Override
        public ByteString getModelLocationsBytes(int n) {
            return this.modelLocations_.getByteString(n);
        }

        public Builder setModelLocations(int n, String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureModelLocationsIsMutable();
            this.modelLocations_.set(n, string);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder addModelLocations(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureModelLocationsIsMutable();
            this.modelLocations_.add(string);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder addAllModelLocations(Iterable<String> iterable) {
            this.ensureModelLocationsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.modelLocations_);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        public Builder clearModelLocations() {
            this.modelLocations_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= 0xFFFFFFFE;
            this.onChanged();
            return this;
        }

        public Builder addModelLocationsBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            UpdateCosmeticsMessage.checkByteStringIsUtf8(byteString);
            this.ensureModelLocationsIsMutable();
            this.modelLocations_.add(byteString);
            this.bitField0_ |= 1;
            this.onChanged();
            return this;
        }

        private void ensureAnimationLocationsIsMutable() {
            if (!this.animationLocations_.isModifiable()) {
                this.animationLocations_ = new LazyStringArrayList(this.animationLocations_);
            }
            this.bitField0_ |= 2;
        }

        public ProtocolStringList com_google_protobuf_ProtocolStringList_getAnimationLocationsList() {
            this.animationLocations_.makeImmutable();
            return this.animationLocations_;
        }

        @Override
        public int getAnimationLocationsCount() {
            return this.animationLocations_.size();
        }

        @Override
        public String getAnimationLocations(int n) {
            return this.animationLocations_.get(n);
        }

        @Override
        public ByteString getAnimationLocationsBytes(int n) {
            return this.animationLocations_.getByteString(n);
        }

        public Builder setAnimationLocations(int n, String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureAnimationLocationsIsMutable();
            this.animationLocations_.set(n, string);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addAnimationLocations(String string) {
            if (string == null) {
                throw new NullPointerException();
            }
            this.ensureAnimationLocationsIsMutable();
            this.animationLocations_.add(string);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder addAllAnimationLocations(Iterable<String> iterable) {
            this.ensureAnimationLocationsIsMutable();
            AbstractMessageLite.Builder.addAll(iterable, this.animationLocations_);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder clearAnimationLocations() {
            this.animationLocations_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= 0xFFFFFFFD;
            this.onChanged();
            return this;
        }

        public Builder addAnimationLocationsBytes(ByteString byteString) {
            if (byteString == null) {
                throw new NullPointerException();
            }
            UpdateCosmeticsMessage.checkByteStringIsUtf8(byteString);
            this.ensureAnimationLocationsIsMutable();
            this.animationLocations_.add(byteString);
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_evnt_v1_UpdateCosmeticsMessage$Builder_clone();
        }

        public List java_util_List_getAnimationLocationsList() {
            return this.com_google_protobuf_ProtocolStringList_getAnimationLocationsList();
        }

        public List java_util_List_getModelLocationsList() {
            return this.com_google_protobuf_ProtocolStringList_getModelLocationsList();
        }
    }
}

