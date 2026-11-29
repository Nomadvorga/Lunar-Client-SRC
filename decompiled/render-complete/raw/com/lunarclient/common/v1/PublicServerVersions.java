/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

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
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.lunarclient.common.v1.LocationProto;
import com.lunarclient.common.v1.MinecraftVersion;
import com.lunarclient.common.v1.MinecraftVersionOrBuilder;
import com.lunarclient.common.v1.PublicServerVersionsOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PublicServerVersions
extends GeneratedMessageV3
implements PublicServerVersionsOrBuilder {
    private static final long serialVersionUID = 0L;
    private int bitField0_;
    public static final int SUPPORTED_FIELD_NUMBER = 1;
    private List<MinecraftVersion> supported_;
    public static final int RECOMMENDED_FIELD_NUMBER = 2;
    private MinecraftVersion recommended_;
    private byte memoizedIsInitialized = (byte)-1;
    private static final PublicServerVersions DEFAULT_INSTANCE = new PublicServerVersions();
    private static final Parser<PublicServerVersions> PARSER = new AbstractParser<PublicServerVersions>(){

        @Override
        public PublicServerVersions parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Builder builder = PublicServerVersions.newBuilder();
            try {
                builder.mergeFrom(codedInputStream, extensionRegistryLite);
            }
            catch (InvalidProtocolBufferException invalidProtocolBufferException) {
                throw invalidProtocolBufferException.setUnfinishedMessage(builder.buildPartial());
            }
            catch (UninitializedMessageException uninitializedMessageException) {
                throw uninitializedMessageException.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            }
            catch (IOException iOException) {
                throw new InvalidProtocolBufferException(iOException).setUnfinishedMessage(builder.buildPartial());
            }
            return builder.buildPartial();
        }
    };

    private PublicServerVersions(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
    }

    private PublicServerVersions() {
        super();
        this.supported_ = Collections.emptyList();
    }

    @Override
    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new PublicServerVersions();
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return LocationProto.internal_static_lunarclient_common_v1_PublicServerVersions_descriptor;
    }

    @Override
    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return LocationProto.internal_static_lunarclient_common_v1_PublicServerVersions_fieldAccessorTable.ensureFieldAccessorsInitialized(PublicServerVersions.class, Builder.class);
    }

    @Override
    public List<MinecraftVersion> getSupportedList() {
        return this.supported_;
    }

    @Override
    public List<? extends MinecraftVersionOrBuilder> getSupportedOrBuilderList() {
        return this.supported_;
    }

    @Override
    public int getSupportedCount() {
        return this.supported_.size();
    }

    @Override
    public MinecraftVersion getSupported(int n) {
        return this.supported_.get(n);
    }

    @Override
    public MinecraftVersionOrBuilder getSupportedOrBuilder(int n) {
        return this.supported_.get(n);
    }

    @Override
    public boolean hasRecommended() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override
    public MinecraftVersion getRecommended() {
        return this.recommended_ == null ? MinecraftVersion.getDefaultInstance() : this.recommended_;
    }

    @Override
    public MinecraftVersionOrBuilder getRecommendedOrBuilder() {
        return this.recommended_ == null ? MinecraftVersion.getDefaultInstance() : this.recommended_;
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
        for (int i = 0; i < this.supported_.size(); ++i) {
            codedOutputStream.writeMessage(1, this.supported_.get(i));
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(2, this.getRecommended());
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
        for (int i = 0; i < this.supported_.size(); ++i) {
            n += CodedOutputStream.computeMessageSize(1, this.supported_.get(i));
        }
        if ((this.bitField0_ & 1) != 0) {
            n += CodedOutputStream.computeMessageSize(2, this.getRecommended());
        }
        this.memoizedSize = n += this.getUnknownFields().getSerializedSize();
        return n;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof PublicServerVersions)) {
            return super.equals(object);
        }
        PublicServerVersions publicServerVersions = (PublicServerVersions)object;
        if (!this.getSupportedList().equals(publicServerVersions.getSupportedList())) {
            return false;
        }
        if (this.hasRecommended() != publicServerVersions.hasRecommended()) {
            return false;
        }
        if (this.hasRecommended() && !this.getRecommended().equals(publicServerVersions.getRecommended())) {
            return false;
        }
        return this.getUnknownFields().equals(publicServerVersions.getUnknownFields());
    }

    @Override
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int n = 41;
        n = 19 * n + PublicServerVersions.getDescriptor().hashCode();
        if (this.getSupportedCount() > 0) {
            n = 37 * n + 1;
            n = 53 * n + this.getSupportedList().hashCode();
        }
        if (this.hasRecommended()) {
            n = 37 * n + 2;
            n = 53 * n + this.getRecommended().hashCode();
        }
        this.memoizedHashCode = n = 29 * n + this.getUnknownFields().hashCode();
        return n;
    }

    public static PublicServerVersions parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static PublicServerVersions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PublicServerVersions parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static PublicServerVersions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static PublicServerVersions parseFrom(byte[] byArray) {
        return PARSER.parseFrom(byArray);
    }

    public static PublicServerVersions parseFrom(byte[] byArray, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byArray, extensionRegistryLite);
    }

    public static PublicServerVersions parseFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PublicServerVersions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PublicServerVersions parseDelimitedFrom(InputStream inputStream) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PublicServerVersions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PublicServerVersions parseFrom(CodedInputStream codedInputStream) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PublicServerVersions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override
    public Builder newBuilderForType() {
        return PublicServerVersions.newBuilder();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(PublicServerVersions publicServerVersions) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(publicServerVersions);
    }

    @Override
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override
    protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        Builder builder = new Builder(builderParent);
        return builder;
    }

    public static PublicServerVersions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PublicServerVersions> parser() {
        return PARSER;
    }

    public Parser<PublicServerVersions> getParserForType() {
        return PARSER;
    }

    @Override
    public PublicServerVersions getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    static {
    }

    public static final class Builder
    extends GeneratedMessageV3.Builder<Builder>
    implements PublicServerVersionsOrBuilder {
        private int bitField0_;
        private List<MinecraftVersion> supported_ = Collections.emptyList();
        private RepeatedFieldBuilderV3<MinecraftVersion, MinecraftVersion.Builder, MinecraftVersionOrBuilder> supportedBuilder_;
        private MinecraftVersion recommended_;
        private SingleFieldBuilderV3<MinecraftVersion, MinecraftVersion.Builder, MinecraftVersionOrBuilder> recommendedBuilder_;

        public static final Descriptors.Descriptor getDescriptor() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServerVersions_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServerVersions_fieldAccessorTable.ensureFieldAccessorsInitialized(PublicServerVersions.class, Builder.class);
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
                this.getSupportedFieldBuilder();
                this.getRecommendedFieldBuilder();
            }
        }

        @Override
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            if (this.supportedBuilder_ == null) {
                this.supported_ = Collections.emptyList();
            } else {
                this.supported_ = null;
                this.supportedBuilder_.clear();
            }
            this.bitField0_ &= 0xFFFFFFFE;
            this.recommended_ = null;
            if (this.recommendedBuilder_ != null) {
                this.recommendedBuilder_.dispose();
                this.recommendedBuilder_ = null;
            }
            return this;
        }

        @Override
        public Descriptors.Descriptor getDescriptorForType() {
            return LocationProto.internal_static_lunarclient_common_v1_PublicServerVersions_descriptor;
        }

        @Override
        public PublicServerVersions getDefaultInstanceForType() {
            return PublicServerVersions.getDefaultInstance();
        }

        @Override
        public PublicServerVersions build() {
            PublicServerVersions publicServerVersions = this.buildPartial();
            if (!publicServerVersions.isInitialized()) {
                throw Builder.newUninitializedMessageException(publicServerVersions);
            }
            return publicServerVersions;
        }

        @Override
        public PublicServerVersions buildPartial() {
            PublicServerVersions publicServerVersions = new PublicServerVersions(this);
            this.buildPartialRepeatedFields(publicServerVersions);
            if (this.bitField0_ != 0) {
                this.buildPartial0(publicServerVersions);
            }
            this.onBuilt();
            return publicServerVersions;
        }

        private void buildPartialRepeatedFields(PublicServerVersions publicServerVersions) {
            if (this.supportedBuilder_ == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.supported_ = Collections.unmodifiableList(this.supported_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                publicServerVersions.supported_ = this.supported_;
            } else {
                publicServerVersions.supported_ = this.supportedBuilder_.build();
            }
        }

        private void buildPartial0(PublicServerVersions publicServerVersions) {
            int n = this.bitField0_;
            int n2 = 0;
            if ((n & 2) != 0) {
                publicServerVersions.recommended_ = this.recommendedBuilder_ == null ? this.recommended_ : this.recommendedBuilder_.build();
                n2 |= 1;
            }
            PublicServerVersions publicServerVersions2 = publicServerVersions;
            publicServerVersions2.bitField0_ = publicServerVersions2.bitField0_ | n2;
        }

        @Override
        public Builder clone() {
            return (Builder)super.clone();
        }

        @Override
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.setField(fieldDescriptor, object);
        }

        @Override
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder)super.clearField(fieldDescriptor);
        }

        @Override
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder)super.clearOneof(oneofDescriptor);
        }

        @Override
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int n, Object object) {
            return (Builder)super.setRepeatedField(fieldDescriptor, n, object);
        }

        @Override
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object object) {
            return (Builder)super.addRepeatedField(fieldDescriptor, object);
        }

        @Override
        public Builder mergeFrom(Message message) {
            if (message instanceof PublicServerVersions) {
                return this.mergeFrom((PublicServerVersions)message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(PublicServerVersions publicServerVersions) {
            if (publicServerVersions == PublicServerVersions.getDefaultInstance()) {
                return this;
            }
            if (this.supportedBuilder_ == null) {
                if (!publicServerVersions.supported_.isEmpty()) {
                    if (this.supported_.isEmpty()) {
                        this.supported_ = publicServerVersions.supported_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensureSupportedIsMutable();
                        this.supported_.addAll(publicServerVersions.supported_);
                    }
                    this.onChanged();
                }
            } else if (!publicServerVersions.supported_.isEmpty()) {
                if (this.supportedBuilder_.isEmpty()) {
                    this.supportedBuilder_.dispose();
                    this.supportedBuilder_ = null;
                    this.supported_ = publicServerVersions.supported_;
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.supportedBuilder_ = alwaysUseFieldBuilders ? this.getSupportedFieldBuilder() : null;
                } else {
                    this.supportedBuilder_.addAllMessages(publicServerVersions.supported_);
                }
            }
            if (publicServerVersions.hasRecommended()) {
                this.mergeRecommended(publicServerVersions.getRecommended());
            }
            this.mergeUnknownFields(publicServerVersions.getUnknownFields());
            this.onChanged();
            return this;
        }

        @Override
        public final boolean isInitialized() {
            return true;
        }

        @Override
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            MinecraftVersion minecraftVersion = codedInputStream.readMessage(MinecraftVersion.parser(), extensionRegistryLite);
                            if (this.supportedBuilder_ == null) {
                                this.ensureSupportedIsMutable();
                                this.supported_.add(minecraftVersion);
                                continue block10;
                            }
                            this.supportedBuilder_.addMessage(minecraftVersion);
                            continue block10;
                        }
                        case 18: {
                            codedInputStream.readMessage(this.getRecommendedFieldBuilder().getBuilder(), extensionRegistryLite);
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

        private void ensureSupportedIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.supported_ = new ArrayList<MinecraftVersion>(this.supported_);
                this.bitField0_ |= 1;
            }
        }

        @Override
        public List<MinecraftVersion> getSupportedList() {
            if (this.supportedBuilder_ == null) {
                return Collections.unmodifiableList(this.supported_);
            }
            return this.supportedBuilder_.getMessageList();
        }

        @Override
        public int getSupportedCount() {
            if (this.supportedBuilder_ == null) {
                return this.supported_.size();
            }
            return this.supportedBuilder_.getCount();
        }

        @Override
        public MinecraftVersion getSupported(int n) {
            if (this.supportedBuilder_ == null) {
                return this.supported_.get(n);
            }
            return this.supportedBuilder_.getMessage(n);
        }

        public Builder setSupported(int n, MinecraftVersion minecraftVersion) {
            if (this.supportedBuilder_ == null) {
                if (minecraftVersion == null) {
                    throw new NullPointerException();
                }
                this.ensureSupportedIsMutable();
                this.supported_.set(n, minecraftVersion);
                this.onChanged();
            } else {
                this.supportedBuilder_.setMessage(n, minecraftVersion);
            }
            return this;
        }

        public Builder setSupported(int n, MinecraftVersion.Builder builder) {
            if (this.supportedBuilder_ == null) {
                this.ensureSupportedIsMutable();
                this.supported_.set(n, builder.build());
                this.onChanged();
            } else {
                this.supportedBuilder_.setMessage(n, builder.build());
            }
            return this;
        }

        public Builder addSupported(MinecraftVersion minecraftVersion) {
            if (this.supportedBuilder_ == null) {
                if (minecraftVersion == null) {
                    throw new NullPointerException();
                }
                this.ensureSupportedIsMutable();
                this.supported_.add(minecraftVersion);
                this.onChanged();
            } else {
                this.supportedBuilder_.addMessage(minecraftVersion);
            }
            return this;
        }

        public Builder addSupported(int n, MinecraftVersion minecraftVersion) {
            if (this.supportedBuilder_ == null) {
                if (minecraftVersion == null) {
                    throw new NullPointerException();
                }
                this.ensureSupportedIsMutable();
                this.supported_.add(n, minecraftVersion);
                this.onChanged();
            } else {
                this.supportedBuilder_.addMessage(n, minecraftVersion);
            }
            return this;
        }

        public Builder addSupported(MinecraftVersion.Builder builder) {
            if (this.supportedBuilder_ == null) {
                this.ensureSupportedIsMutable();
                this.supported_.add(builder.build());
                this.onChanged();
            } else {
                this.supportedBuilder_.addMessage(builder.build());
            }
            return this;
        }

        public Builder addSupported(int n, MinecraftVersion.Builder builder) {
            if (this.supportedBuilder_ == null) {
                this.ensureSupportedIsMutable();
                this.supported_.add(n, builder.build());
                this.onChanged();
            } else {
                this.supportedBuilder_.addMessage(n, builder.build());
            }
            return this;
        }

        public Builder addAllSupported(Iterable<? extends MinecraftVersion> iterable) {
            if (this.supportedBuilder_ == null) {
                this.ensureSupportedIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.supported_);
                this.onChanged();
            } else {
                this.supportedBuilder_.addAllMessages(iterable);
            }
            return this;
        }

        public Builder clearSupported() {
            if (this.supportedBuilder_ == null) {
                this.supported_ = Collections.emptyList();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
            } else {
                this.supportedBuilder_.clear();
            }
            return this;
        }

        public Builder removeSupported(int n) {
            if (this.supportedBuilder_ == null) {
                this.ensureSupportedIsMutable();
                this.supported_.remove(n);
                this.onChanged();
            } else {
                this.supportedBuilder_.remove(n);
            }
            return this;
        }

        public MinecraftVersion.Builder getSupportedBuilder(int n) {
            return this.getSupportedFieldBuilder().getBuilder(n);
        }

        @Override
        public MinecraftVersionOrBuilder getSupportedOrBuilder(int n) {
            if (this.supportedBuilder_ == null) {
                return this.supported_.get(n);
            }
            return this.supportedBuilder_.getMessageOrBuilder(n);
        }

        @Override
        public List<? extends MinecraftVersionOrBuilder> getSupportedOrBuilderList() {
            if (this.supportedBuilder_ != null) {
                return this.supportedBuilder_.getMessageOrBuilderList();
            }
            return Collections.unmodifiableList(this.supported_);
        }

        public MinecraftVersion.Builder addSupportedBuilder() {
            return this.getSupportedFieldBuilder().addBuilder(MinecraftVersion.getDefaultInstance());
        }

        public MinecraftVersion.Builder addSupportedBuilder(int n) {
            return this.getSupportedFieldBuilder().addBuilder(n, MinecraftVersion.getDefaultInstance());
        }

        public List<MinecraftVersion.Builder> getSupportedBuilderList() {
            return this.getSupportedFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3<MinecraftVersion, MinecraftVersion.Builder, MinecraftVersionOrBuilder> getSupportedFieldBuilder() {
            if (this.supportedBuilder_ == null) {
                this.supportedBuilder_ = new RepeatedFieldBuilderV3(this.supported_, (this.bitField0_ & 1) != 0, this.getParentForChildren(), this.isClean());
                this.supported_ = null;
            }
            return this.supportedBuilder_;
        }

        @Override
        public boolean hasRecommended() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override
        public MinecraftVersion getRecommended() {
            if (this.recommendedBuilder_ == null) {
                return this.recommended_ == null ? MinecraftVersion.getDefaultInstance() : this.recommended_;
            }
            return this.recommendedBuilder_.getMessage();
        }

        public Builder setRecommended(MinecraftVersion minecraftVersion) {
            if (this.recommendedBuilder_ == null) {
                if (minecraftVersion == null) {
                    throw new NullPointerException();
                }
                this.recommended_ = minecraftVersion;
            } else {
                this.recommendedBuilder_.setMessage(minecraftVersion);
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder setRecommended(MinecraftVersion.Builder builder) {
            if (this.recommendedBuilder_ == null) {
                this.recommended_ = builder.build();
            } else {
                this.recommendedBuilder_.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            this.onChanged();
            return this;
        }

        public Builder mergeRecommended(MinecraftVersion minecraftVersion) {
            if (this.recommendedBuilder_ == null) {
                if ((this.bitField0_ & 2) != 0 && this.recommended_ != null && this.recommended_ != MinecraftVersion.getDefaultInstance()) {
                    this.getRecommendedBuilder().mergeFrom(minecraftVersion);
                } else {
                    this.recommended_ = minecraftVersion;
                }
            } else {
                this.recommendedBuilder_.mergeFrom(minecraftVersion);
            }
            if (this.recommended_ != null) {
                this.bitField0_ |= 2;
                this.onChanged();
            }
            return this;
        }

        public Builder clearRecommended() {
            this.bitField0_ &= 0xFFFFFFFD;
            this.recommended_ = null;
            if (this.recommendedBuilder_ != null) {
                this.recommendedBuilder_.dispose();
                this.recommendedBuilder_ = null;
            }
            this.onChanged();
            return this;
        }

        public MinecraftVersion.Builder getRecommendedBuilder() {
            this.bitField0_ |= 2;
            this.onChanged();
            return this.getRecommendedFieldBuilder().getBuilder();
        }

        @Override
        public MinecraftVersionOrBuilder getRecommendedOrBuilder() {
            if (this.recommendedBuilder_ != null) {
                return this.recommendedBuilder_.getMessageOrBuilder();
            }
            return this.recommended_ == null ? MinecraftVersion.getDefaultInstance() : this.recommended_;
        }

        private SingleFieldBuilderV3<MinecraftVersion, MinecraftVersion.Builder, MinecraftVersionOrBuilder> getRecommendedFieldBuilder() {
            if (this.recommendedBuilder_ == null) {
                this.recommendedBuilder_ = new SingleFieldBuilderV3(this.getRecommended(), this.getParentForChildren(), this.isClean());
                this.recommended_ = null;
            }
            return this.recommendedBuilder_;
        }

        @Override
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.setUnknownFields(unknownFieldSet);
        }

        @Override
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet);
        }
    }
}

