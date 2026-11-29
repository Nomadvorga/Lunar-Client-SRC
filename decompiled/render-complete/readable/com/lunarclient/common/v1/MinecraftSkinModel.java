/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.common.v1.SkinProto;

public enum MinecraftSkinModel implements ProtocolMessageEnum
{
    MINECRAFT_SKIN_MODEL_UNSPECIFIED(0),
    MINECRAFT_SKIN_MODEL_CLASSIC(1),
    MINECRAFT_SKIN_MODEL_SLIM(2),
    UNRECOGNIZED(-1);

    public final static int MINECRAFT_SKIN_MODEL_UNSPECIFIED_VALUE = 0;
    public final static int MINECRAFT_SKIN_MODEL_CLASSIC_VALUE = 1;
    public final static int MINECRAFT_SKIN_MODEL_SLIM_VALUE = 2;
    final static private Internal.EnumLiteMap<MinecraftSkinModel> internalValueMap;
    final static private MinecraftSkinModel[] VALUES;
    final private int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static MinecraftSkinModel valueOf(int n) {
        return MinecraftSkinModel.forNumber(n);
    }

    public static MinecraftSkinModel forNumber(int n) {
        switch (n) {
            case 0: {
                return MINECRAFT_SKIN_MODEL_UNSPECIFIED;
            }
            case 1: {
                return MINECRAFT_SKIN_MODEL_CLASSIC;
            }
            case 2: {
                return MINECRAFT_SKIN_MODEL_SLIM;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<MinecraftSkinModel> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return MinecraftSkinModel.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return MinecraftSkinModel.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return SkinProto.getDescriptor().getEnumTypes().get(0);
    }

    public static MinecraftSkinModel valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != MinecraftSkinModel.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private MinecraftSkinModel(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<MinecraftSkinModel>(){

            @Override
            public MinecraftSkinModel com_lunarclient_common_v1_MinecraftSkinModel_findValueByNumber(int n) {
                return MinecraftSkinModel.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_common_v1_MinecraftSkinModel_findValueByNumber(n);
            }
        };
        VALUES = MinecraftSkinModel.values();
    }
}

