/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.apollo.packetenrichment.v1.RaytraceProto;

public enum Direction implements ProtocolMessageEnum
{
    DIRECTION_UNSPECIFIED(0),
    DIRECTION_DOWN(1),
    DIRECTION_UP(2),
    DIRECTION_NORTH(3),
    DIRECTION_SOUTH(4),
    DIRECTION_WEST(5),
    DIRECTION_EAST(6),
    UNRECOGNIZED(-1);

    public static final int DIRECTION_UNSPECIFIED_VALUE = 0;
    public static final int DIRECTION_DOWN_VALUE = 1;
    public static final int DIRECTION_UP_VALUE = 2;
    public static final int DIRECTION_NORTH_VALUE = 3;
    public static final int DIRECTION_SOUTH_VALUE = 4;
    public static final int DIRECTION_WEST_VALUE = 5;
    public static final int DIRECTION_EAST_VALUE = 6;
    private static final Internal.EnumLiteMap<Direction> internalValueMap;
    private static final Direction[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static Direction valueOf(int n) {
        return Direction.forNumber(n);
    }

    public static Direction forNumber(int n) {
        switch (n) {
            case 0: {
                return DIRECTION_UNSPECIFIED;
            }
            case 1: {
                return DIRECTION_DOWN;
            }
            case 2: {
                return DIRECTION_UP;
            }
            case 3: {
                return DIRECTION_NORTH;
            }
            case 4: {
                return DIRECTION_SOUTH;
            }
            case 5: {
                return DIRECTION_WEST;
            }
            case 6: {
                return DIRECTION_EAST;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<Direction> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return Direction.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return Direction.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return RaytraceProto.getDescriptor().getEnumTypes().get(0);
    }

    public static Direction valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != Direction.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private Direction(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<Direction>(){

            @Override
            public Direction com_lunarclient_apollo_packetenrichment_v1_Direction_findValueByNumber(int n) {
                return Direction.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_apollo_packetenrichment_v1_Direction_findValueByNumber(n);
            }
        };
        VALUES = Direction.values();
    }
}

