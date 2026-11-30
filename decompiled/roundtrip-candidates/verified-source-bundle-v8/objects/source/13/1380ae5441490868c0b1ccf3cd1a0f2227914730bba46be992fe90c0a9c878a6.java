/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.lunarclient.websocket.friend.v1.OnlineFriendStatus;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public enum RRHICHRIRRRCORIIIOICHIOIROCCRO {
    ONLINE("Online", true, OnlineFriendStatus.ONLINE_FRIEND_STATUS_ONLINE),
    AWAY("Away", false, OnlineFriendStatus.ONLINE_FRIEND_STATUS_AWAY),
    BUSY("Busy", false, OnlineFriendStatus.ONLINE_FRIEND_STATUS_BUSY),
    INVISIBLE("Invisible", true, OnlineFriendStatus.ONLINE_FRIEND_STATUS_INVISIBLE),
    OFFLINE("Offline", true, OnlineFriendStatus.ONLINE_FRIEND_STATUS_UNSPECIFIED);

    private static final Map<OnlineFriendStatus, RRHICHRIRRRCORIIIOICHIOIROCCRO> protobufToEnum;
    private final String name;
    private final boolean showNotifications;
    private final OnlineFriendStatus protobuf;

    public static RRHICHRIRRRCORIIIOICHIOIROCCRO fromProtobuf(OnlineFriendStatus onlineFriendStatus) {
        return protobufToEnum.getOrDefault(onlineFriendStatus, OFFLINE);
    }

    private RRHICHRIRRRCORIIIOICHIOIROCCRO(String string2, boolean bl, OnlineFriendStatus onlineFriendStatus) {
        this.name = string2;
        this.showNotifications = bl;
        this.protobuf = onlineFriendStatus;
    }

    public String toString() {
        return this.name;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public boolean isShowNotifications() {
        return this.showNotifications;
    }

    @Generated
    public OnlineFriendStatus getProtobuf() {
        return this.protobuf;
    }

    static {
        protobufToEnum = new HashMap<OnlineFriendStatus, RRHICHRIRRRCORIIIOICHIOIROCCRO>();
        for (RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO : RRHICHRIRRRCORIIIOICHIOIROCCRO.values()) {
            protobufToEnum.put(rRHICHRIRRRCORIIIOICHIOIROCCRO.getProtobuf(), rRHICHRIRRRCORIIIOICHIOIROCCRO);
        }
    }
}

