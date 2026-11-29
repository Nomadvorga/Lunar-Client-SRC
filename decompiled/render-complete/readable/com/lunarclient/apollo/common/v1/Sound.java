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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationSound;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationSoundOrBuilder;
import com.lunarclient.apollo.common.v1.SoundOrBuilder;
import com.lunarclient.apollo.common.v1.SoundProto;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Sound
extends GeneratedMessageV3
implements SoundOrBuilder {
    private static final long serialVersionUID = 0L;
    private int contentsCase_ = 0;
    private Object contents_;
    public static final int SIMPLE_RESOURCE_LOCATION_FIELD_NUMBER = 1;
    private byte memoizedIsInitialized = -1;
    private static final Sound DEFAULT_INSTANCE = new Sound();
    private static final Parser<Sound> PARSER = new AbstractParser<Sound>(){

        @Override
        public Sound com_lunarclient_apollo_common_v1_Sound_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = Sound.newBuilder();
            try {
                builder.com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Sound_buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Sound_buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.com_lunarclient_apollo_common_v1_Sound_buildPartial());
            }
            return builder.com_lunarclient_apollo_common_v1_Sound_buildPartial();
        }

        @Override
        public Object java_lang_Object_parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Sound_parsePartialFrom(codedInputStream, extensionRegistryLite);
        }
    };

    private Sound(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private Sound() {
        super();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new Sound();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SoundProto.internal_static_lunarclient_apollo_common_v1_Sound_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return SoundProto.internal_static_lunarclient_apollo_common_v1_Sound_fieldAccessorTable.ensureFieldAccessorsInitialized(Sound.class, Builder.class);
    }

    @Override
    public ContentsCase getContentsCase() {
        return ContentsCase.forNumber(this.contentsCase_);
    }

    @Override
    public boolean hasSimpleResourceLocation() {
        return this.contentsCase_ == 1;
    }

    @Override
    public SimpleResourceLocationSound getSimpleResourceLocation() {
        if (this.contentsCase_ == 1) {
            return (SimpleResourceLocationSound)this.contents_;
        }
        return SimpleResourceLocationSound.getDefaultInstance();
    }

    @Override
    public SimpleResourceLocationSoundOrBuilder getSimpleResourceLocationOrBuilder() {
        if (this.contentsCase_ == 1) {
            return (SimpleResourceLocationSound)this.contents_;
        }
        return SimpleResourceLocationSound.getDefaultInstance();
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
        if (this.contentsCase_ == 1) {
            codedOutputStream.writeMessage(1, (SimpleResourceLocationSound)this.contents_);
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
        if (this.contentsCase_ == 1) {
            n += CodedOutputStream.computeMessageSize(1, (SimpleResourceLocationSound)this.contents_);
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Sound)) {
            return super.equals(object);
        }
        Sound sound = (Sound)object;
        if (!this.getContentsCase().equals(sound.getContentsCase())) {
            return false;
        }
        switch (this.contentsCase_) {
            case 1: {
                if (this.getSimpleResourceLocation().equals(sound.getSimpleResourceLocation())) break;
                return false;
            }
        }
        return this.getUnknownFields().equals(sound.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + Sound.getDescriptor().hashCode();
        switch (this.contentsCase_) {
            case 1: {
                n = 37 * n + 1;
                n = 53 * n + this.getSimpleResourceLocation().hashCode();
                break;
            }
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static Sound parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Sound parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Sound parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Sound parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Sound parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static Sound parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static Sound parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Sound parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Sound parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Sound parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Sound parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Sound parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_Sound$Builder_newBuilderForType() {
        return Sound.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_Sound$Builder_toBuilder();
    }

    public static Builder newBuilder(Sound sound) {
        return DEFAULT_INSTANCE.com_lunarclient_apollo_common_v1_Sound$Builder_toBuilder().mergeFrom(sound);
    }

    @Override
    public Builder com_lunarclient_apollo_common_v1_Sound$Builder_toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder com_lunarclient_apollo_common_v1_Sound$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static Sound getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Sound> parser() {
        return PARSER;
    }

    public Parser<Sound> getParserForType() {
        return PARSER;
    }

    @Override
    public Sound com_lunarclient_apollo_common_v1_Sound_getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override
    protected Message.Builder com_google_protobuf_Message$Builder_newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return this.com_lunarclient_apollo_common_v1_Sound$Builder_newBuilderForType(builderParent);
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_Sound$Builder_toBuilder();
    }

    @Override
    public Message.Builder com_google_protobuf_Message$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_Sound$Builder_newBuilderForType();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_toBuilder() {
        return this.com_lunarclient_apollo_common_v1_Sound$Builder_toBuilder();
    }

    @Override
    public MessageLite.Builder com_google_protobuf_MessageLite$Builder_newBuilderForType() {
        return this.com_lunarclient_apollo_common_v1_Sound$Builder_newBuilderForType();
    }

    @Override
    public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_Sound_getDefaultInstanceForType();
    }

    @Override
    public Message com_google_protobuf_Message_getDefaultInstanceForType() {
        return this.com_lunarclient_apollo_common_v1_Sound_getDefaultInstanceForType();
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements SoundOrBuilder {
        private int contentsCase_ = 0;
        private Object contents_;
        private int bitField0_;
        private SingleFieldBuilderV3<SimpleResourceLocationSound, SimpleResourceLocationSound.Builder, SimpleResourceLocationSoundOrBuilder> simpleResourceLocationBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return SoundProto.internal_static_lunarclient_apollo_common_v1_Sound_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SoundProto.internal_static_lunarclient_apollo_common_v1_Sound_fieldAccessorTable.ensureFieldAccessorsInitialized(Sound.class, Builder.class);
        }

        private Builder() {
            super();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.simpleResourceLocationBuilder_ != null) {
                this.simpleResourceLocationBuilder_.clear();
            }
            this.contentsCase_ = 0;
            this.contents_ = null;
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return SoundProto.internal_static_lunarclient_apollo_common_v1_Sound_descriptor;
        }

        @Override
        public Sound com_lunarclient_apollo_common_v1_Sound_getDefaultInstanceForType() {
            return Sound.getDefaultInstance();
        }

        @Override
        public Sound com_lunarclient_apollo_common_v1_Sound_build() {
            Sound sound = this.com_lunarclient_apollo_common_v1_Sound_buildPartial();
            if (!sound.isInitialized()) {
                throw Builder.newUninitializedMessageException(sound);
            }
            return sound;
        }

        @Override
        public Sound com_lunarclient_apollo_common_v1_Sound_buildPartial() {
            Sound sound = new Sound(this);
            if (this.bitField0_ != 0) {
                this.buildPartial0(sound);
            }
            this.buildPartialOneofs(sound);
            this.onBuilt();
            return sound;
        }

        private void buildPartial0(Sound sound) {
            int n = this.bitField0_;
        }

        private void buildPartialOneofs(Sound sound) {
            sound.contentsCase_ = this.contentsCase_;
            sound.contents_ = this.contents_;
            if (this.contentsCase_ == 1 && this.simpleResourceLocationBuilder_ != null) {
                sound.contents_ = this.simpleResourceLocationBuilder_.build();
            }
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(Message message) {
            if (message instanceof Sound) {
                return this.mergeFrom((Sound)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(Sound sound) {
            if (sound == Sound.getDefaultInstance()) {
                return this;
            }
            switch (sound.getContentsCase()) {
                case SIMPLE_RESOURCE_LOCATION: {
                    this.mergeSimpleResourceLocation(sound.getSimpleResourceLocation());
                    break;
                }
            }
            this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeUnknownFields(sound.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            codedInputStream.readMessage(this.getSimpleResourceLocationFieldBuilder().getBuilder(), extensionRegistryLite);
                            this.contentsCase_ = 1;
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

        @Override
        public ContentsCase getContentsCase() {
            return ContentsCase.forNumber(this.contentsCase_);
        }

        public Builder clearContents() {
            this.contentsCase_ = 0;
            this.contents_ = null;
            this.onChanged();
            return this;
        }

        @Override
        public boolean hasSimpleResourceLocation() {
            return this.contentsCase_ == 1;
        }

        @Override
        public SimpleResourceLocationSound getSimpleResourceLocation() {
            if (this.simpleResourceLocationBuilder_ == null) {
                if (this.contentsCase_ == 1) {
                    return (SimpleResourceLocationSound)this.contents_;
                }
                return SimpleResourceLocationSound.getDefaultInstance();
            }
            if (this.contentsCase_ == 1) {
                return this.simpleResourceLocationBuilder_.getMessage();
            }
            return SimpleResourceLocationSound.getDefaultInstance();
        }

        public Builder setSimpleResourceLocation(SimpleResourceLocationSound simpleResourceLocationSound) {
            if (this.simpleResourceLocationBuilder_ == null) {
                if (simpleResourceLocationSound == null) {
                    throw new NullPointerException();
                }
                this.contents_ = simpleResourceLocationSound;
                this.onChanged();
            } else {
                this.simpleResourceLocationBuilder_.setMessage(simpleResourceLocationSound);
            }
            this.contentsCase_ = 1;
            return this;
        }

        public Builder setSimpleResourceLocation(SimpleResourceLocationSound.Builder builder) {
            if (this.simpleResourceLocationBuilder_ == null) {
                this.contents_ = builder.com_lunarclient_apollo_common_v1_SimpleResourceLocationSound_build();
                this.onChanged();
            } else {
                this.simpleResourceLocationBuilder_.setMessage(builder.com_lunarclient_apollo_common_v1_SimpleResourceLocationSound_build());
            }
            this.contentsCase_ = 1;
            return this;
        }

        public Builder mergeSimpleResourceLocation(SimpleResourceLocationSound simpleResourceLocationSound) {
            if (this.simpleResourceLocationBuilder_ == null) {
                this.contents_ = this.contentsCase_ == 1 && this.contents_ != SimpleResourceLocationSound.getDefaultInstance() ? SimpleResourceLocationSound.newBuilder((SimpleResourceLocationSound)this.contents_).mergeFrom(simpleResourceLocationSound).com_lunarclient_apollo_common_v1_SimpleResourceLocationSound_buildPartial() : simpleResourceLocationSound;
                this.onChanged();
            } else if (this.contentsCase_ == 1) {
                this.simpleResourceLocationBuilder_.mergeFrom(simpleResourceLocationSound);
            } else {
                this.simpleResourceLocationBuilder_.setMessage(simpleResourceLocationSound);
            }
            this.contentsCase_ = 1;
            return this;
        }

        public Builder clearSimpleResourceLocation() {
            if (this.simpleResourceLocationBuilder_ == null) {
                if (this.contentsCase_ == 1) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                    this.onChanged();
                }
            } else {
                if (this.contentsCase_ == 1) {
                    this.contentsCase_ = 0;
                    this.contents_ = null;
                }
                this.simpleResourceLocationBuilder_.clear();
            }
            return this;
        }

        public SimpleResourceLocationSound.Builder getSimpleResourceLocationBuilder() {
            return this.getSimpleResourceLocationFieldBuilder().getBuilder();
        }

        @Override
        public SimpleResourceLocationSoundOrBuilder getSimpleResourceLocationOrBuilder() {
            if (this.contentsCase_ == 1 && this.simpleResourceLocationBuilder_ != null) {
                return this.simpleResourceLocationBuilder_.getMessageOrBuilder();
            }
            if (this.contentsCase_ == 1) {
                return (SimpleResourceLocationSound)this.contents_;
            }
            return SimpleResourceLocationSound.getDefaultInstance();
        }

        private SingleFieldBuilderV3<SimpleResourceLocationSound, SimpleResourceLocationSound.Builder, SimpleResourceLocationSoundOrBuilder> getSimpleResourceLocationFieldBuilder() {
            if (this.simpleResourceLocationBuilder_ == null) {
                if (this.contentsCase_ != 1) {
                    this.contents_ = SimpleResourceLocationSound.getDefaultInstance();
                }
                this.simpleResourceLocationBuilder_ = new SingleFieldBuilderV3((SimpleResourceLocationSound)this.contents_, this.getParentForChildren(), this.isClean());
                this.contents_ = null;
            }
            this.contentsCase_ = 1;
            this.onChanged();
            return this.simpleResourceLocationBuilder_;
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_Sound$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder com_lunarclient_apollo_common_v1_Sound$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clearField(fieldDescriptor);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clear();
        }

        @Override
        public GeneratedMessageV3.Builder com_google_protobuf_GeneratedMessageV3$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clone();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(message);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clear();
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public AbstractMessage.Builder com_google_protobuf_AbstractMessage$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clone();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_setUnknownFields(unknownFieldSet);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clearOneof(oneofDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clearField(fieldDescriptor);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_setField(fieldDescriptor, object);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clone();
        }

        @Override
        public Message com_google_protobuf_Message_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_Sound_buildPartial();
        }

        @Override
        public Message com_google_protobuf_Message_build() {
            return this.com_lunarclient_apollo_common_v1_Sound_build();
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_mergeFrom(Message message) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(message);
        }

        @Override
        public Message.Builder com_google_protobuf_Message$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clear();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clone();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_buildPartial() {
            return this.com_lunarclient_apollo_common_v1_Sound_buildPartial();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_build() {
            return this.com_lunarclient_apollo_common_v1_Sound_build();
        }

        @Override
        public MessageLite.Builder com_google_protobuf_MessageLite$Builder_clear() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clear();
        }

        @Override
        public MessageLite com_google_protobuf_MessageLite_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_Sound_getDefaultInstanceForType();
        }

        @Override
        public Message com_google_protobuf_Message_getDefaultInstanceForType() {
            return this.com_lunarclient_apollo_common_v1_Sound_getDefaultInstanceForType();
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_mergeFrom(codedInputStream, extensionRegistryLite);
        }

        @Override
        public AbstractMessageLite.Builder com_google_protobuf_AbstractMessageLite$Builder_clone() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clone();
        }

        @Override
        public Object java_lang_Object_clone() {
            return this.com_lunarclient_apollo_common_v1_Sound$Builder_clone();
        }
    }

    public static enum ContentsCase implements AbstractMessageLite.InternalOneOfEnum,
    Internal.EnumLite
    {
        SIMPLE_RESOURCE_LOCATION(1),
        CONTENTS_NOT_SET(0);

        private final int value;

        private ContentsCase(int n2) {
            this.value = n2;
        }

        @Deprecated
        public static ContentsCase valueOf(int n) {
            return ContentsCase.forNumber(n);
        }

        public static ContentsCase forNumber(int n) {
            switch (n) {
                case 1: {
                    return SIMPLE_RESOURCE_LOCATION;
                }
                case 0: {
                    return CONTENTS_NOT_SET;
                }
            }
            return null;
        }

        @Override
        public int getNumber() {
            return this.value;
        }

        static {
        }
    }
}

