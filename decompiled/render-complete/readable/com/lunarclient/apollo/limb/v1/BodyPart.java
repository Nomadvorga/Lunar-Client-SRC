/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.limb.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.apollo.limb.v1.SchemaProto;

public enum BodyPart implements ProtocolMessageEnum
{
    BODY_PART_UNSPECIFIED(0),
    BODY_PART_HEAD(1),
    BODY_PART_TORSO(2),
    BODY_PART_LEFT_ARM(3),
    BODY_PART_RIGHT_ARM(4),
    BODY_PART_LEFT_LEG(5),
    BODY_PART_RIGHT_LEG(6),
    UNRECOGNIZED(-1);

    public static final int BODY_PART_UNSPECIFIED_VALUE = 0;
    public static final int BODY_PART_HEAD_VALUE = 1;
    public static final int BODY_PART_TORSO_VALUE = 2;
    public static final int BODY_PART_LEFT_ARM_VALUE = 3;
    public static final int BODY_PART_RIGHT_ARM_VALUE = 4;
    public static final int BODY_PART_LEFT_LEG_VALUE = 5;
    public static final int BODY_PART_RIGHT_LEG_VALUE = 6;
    private static final Internal.EnumLiteMap<BodyPart> internalValueMap;
    private static final BodyPart[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static BodyPart valueOf(int n) {
        return BodyPart.forNumber(n);
    }

    public static BodyPart forNumber(int n) {
        switch (n) {
            case 0: {
                return BODY_PART_UNSPECIFIED;
            }
            case 1: {
                return BODY_PART_HEAD;
            }
            case 2: {
                return BODY_PART_TORSO;
            }
            case 3: {
                return BODY_PART_LEFT_ARM;
            }
            case 4: {
                return BODY_PART_RIGHT_ARM;
            }
            case 5: {
                return BODY_PART_LEFT_LEG;
            }
            case 6: {
                return BODY_PART_RIGHT_LEG;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<BodyPart> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return BodyPart.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return BodyPart.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return SchemaProto.getDescriptor().getEnumTypes().get(1);
    }

    public static BodyPart valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != BodyPart.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private BodyPart(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<BodyPart>(){

            @Override
            public BodyPart com_lunarclient_apollo_limb_v1_BodyPart_findValueByNumber(int n) {
                return BodyPart.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_apollo_limb_v1_BodyPart_findValueByNumber(n);
            }
        };
        VALUES = BodyPart.values();
    }
}

