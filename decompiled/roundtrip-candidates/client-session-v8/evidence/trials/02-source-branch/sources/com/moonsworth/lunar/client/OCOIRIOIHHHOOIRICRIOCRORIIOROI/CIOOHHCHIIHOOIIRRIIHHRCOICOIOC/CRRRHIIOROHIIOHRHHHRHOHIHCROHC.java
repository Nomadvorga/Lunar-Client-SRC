/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.lunarclient.websocket.handshake.v1.MinecraftIdentity;
import lombok.Generated;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    @Deprecated
    MOJANG("Mojang", MinecraftIdentity.Type.TYPE_MOJANG),
    XBOX("Xbox", MinecraftIdentity.Type.TYPE_MICROSOFT);

    private final String formatted;
    private final MinecraftIdentity.Type protobufType;

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2, MinecraftIdentity.Type type) {
        this.formatted = string2;
        this.protobufType = type;
    }

    @Generated
    public String getFormatted() {
        return this.formatted;
    }

    @Generated
    public MinecraftIdentity.Type getProtobufType() {
        return this.protobufType;
    }

    static {
    }
}
