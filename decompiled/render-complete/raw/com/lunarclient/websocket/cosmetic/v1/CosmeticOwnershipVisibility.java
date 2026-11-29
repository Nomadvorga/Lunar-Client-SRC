/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.websocket.cosmetic.v1.CommonProto;

public enum CosmeticOwnershipVisibility implements ProtocolMessageEnum
{
    COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED(0),
    COSMETIC_OWNERSHIP_VISIBILITY_FRIENDS(1),
    COSMETIC_OWNERSHIP_VISIBILITY_NOONE(2),
    COSMETIC_OWNERSHIP_VISIBILITY_EVERYONE(3),
    UNRECOGNIZED(-1);

    public static final int COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED_VALUE = 0;
    public static final int COSMETIC_OWNERSHIP_VISIBILITY_FRIENDS_VALUE = 1;
    public static final int COSMETIC_OWNERSHIP_VISIBILITY_NOONE_VALUE = 2;
    public static final int COSMETIC_OWNERSHIP_VISIBILITY_EVERYONE_VALUE = 3;
    private static final Internal.EnumLiteMap<CosmeticOwnershipVisibility> internalValueMap;
    private static final CosmeticOwnershipVisibility[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static CosmeticOwnershipVisibility valueOf(int n) {
        return CosmeticOwnershipVisibility.forNumber(n);
    }

    public static CosmeticOwnershipVisibility forNumber(int n) {
        switch (n) {
            case 0: {
                return COSMETIC_OWNERSHIP_VISIBILITY_UNSPECIFIED;
            }
            case 1: {
                return COSMETIC_OWNERSHIP_VISIBILITY_FRIENDS;
            }
            case 2: {
                return COSMETIC_OWNERSHIP_VISIBILITY_NOONE;
            }
            case 3: {
                return COSMETIC_OWNERSHIP_VISIBILITY_EVERYONE;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<CosmeticOwnershipVisibility> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return CosmeticOwnershipVisibility.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return CosmeticOwnershipVisibility.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return CommonProto.getDescriptor().getEnumTypes().get(0);
    }

    public static CosmeticOwnershipVisibility valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != CosmeticOwnershipVisibility.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private CosmeticOwnershipVisibility(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<CosmeticOwnershipVisibility>(){

            @Override
            public CosmeticOwnershipVisibility findValueByNumber(int n) {
                return CosmeticOwnershipVisibility.forNumber(n);
            }
        };
        VALUES = CosmeticOwnershipVisibility.values();
    }
}

