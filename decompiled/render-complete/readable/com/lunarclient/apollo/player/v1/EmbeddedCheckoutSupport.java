/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.player.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;
import com.lunarclient.apollo.player.v1.HandshakeProto;

public enum EmbeddedCheckoutSupport implements ProtocolMessageEnum
{
    EMBEDDED_CHECKOUT_SUPPORT_UNSPECIFIED(0),
    EMBEDDED_CHECKOUT_SUPPORT_OVERLAY(1),
    EMBEDDED_CHECKOUT_SUPPORT_WINDOW(2),
    UNRECOGNIZED(-1);

    public static final int EMBEDDED_CHECKOUT_SUPPORT_UNSPECIFIED_VALUE = 0;
    public static final int EMBEDDED_CHECKOUT_SUPPORT_OVERLAY_VALUE = 1;
    public static final int EMBEDDED_CHECKOUT_SUPPORT_WINDOW_VALUE = 2;
    private static final Internal.EnumLiteMap<EmbeddedCheckoutSupport> internalValueMap;
    private static final EmbeddedCheckoutSupport[] VALUES;
    private final int value;

    @Override
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @Deprecated
    public static EmbeddedCheckoutSupport valueOf(int n) {
        return EmbeddedCheckoutSupport.forNumber(n);
    }

    public static EmbeddedCheckoutSupport forNumber(int n) {
        switch (n) {
            case 0: {
                return EMBEDDED_CHECKOUT_SUPPORT_UNSPECIFIED;
            }
            case 1: {
                return EMBEDDED_CHECKOUT_SUPPORT_OVERLAY;
            }
            case 2: {
                return EMBEDDED_CHECKOUT_SUPPORT_WINDOW;
            }
        }
        return null;
    }

    public static Internal.EnumLiteMap<EmbeddedCheckoutSupport> internalGetValueMap() {
        return internalValueMap;
    }

    @Override
    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return EmbeddedCheckoutSupport.getDescriptor().getValues().get(this.ordinal());
    }

    @Override
    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return EmbeddedCheckoutSupport.getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return HandshakeProto.getDescriptor().getEnumTypes().get(0);
    }

    public static EmbeddedCheckoutSupport valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() != EmbeddedCheckoutSupport.getDescriptor()) {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (enumValueDescriptor.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[enumValueDescriptor.getIndex()];
    }

    private EmbeddedCheckoutSupport(int n2) {
        this.value = n2;
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<EmbeddedCheckoutSupport>(){

            @Override
            public EmbeddedCheckoutSupport com_lunarclient_apollo_player_v1_EmbeddedCheckoutSupport_findValueByNumber(int n) {
                return EmbeddedCheckoutSupport.forNumber(n);
            }

            @Override
            public Internal.EnumLite com_google_protobuf_Internal$EnumLite_findValueByNumber(int n) {
                return this.com_lunarclient_apollo_player_v1_EmbeddedCheckoutSupport_findValueByNumber(n);
            }
        };
        VALUES = EmbeddedCheckoutSupport.values();
    }
}

