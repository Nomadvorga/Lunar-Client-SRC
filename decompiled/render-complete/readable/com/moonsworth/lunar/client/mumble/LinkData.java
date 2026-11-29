/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.mumble;

import com.moonsworth.lunar.client.mumble.MumbleVec;
import lombok.Generated;

public final class LinkData {
    private String playerName;
    private String context;
    private MumbleVec avatarFront;
    private MumbleVec avatarTop;
    private MumbleVec avatarPosition;
    private MumbleVec cameraPosition;
    private MumbleVec cameraFront;
    private MumbleVec cameraTop;

    @Generated
    public String getPlayerName() {
        return this.playerName;
    }

    @Generated
    public String getContext() {
        return this.context;
    }

    @Generated
    public MumbleVec getAvatarFront() {
        return this.avatarFront;
    }

    @Generated
    public MumbleVec getAvatarTop() {
        return this.avatarTop;
    }

    @Generated
    public MumbleVec getAvatarPosition() {
        return this.avatarPosition;
    }

    @Generated
    public MumbleVec getCameraPosition() {
        return this.cameraPosition;
    }

    @Generated
    public MumbleVec getCameraFront() {
        return this.cameraFront;
    }

    @Generated
    public MumbleVec getCameraTop() {
        return this.cameraTop;
    }

    @Generated
    public void setPlayerName(String string) {
        this.playerName = string;
    }

    @Generated
    public void setContext(String string) {
        this.context = string;
    }

    @Generated
    public void setAvatarFront(MumbleVec mumbleVec) {
        this.avatarFront = mumbleVec;
    }

    @Generated
    public void setAvatarTop(MumbleVec mumbleVec) {
        this.avatarTop = mumbleVec;
    }

    @Generated
    public void setAvatarPosition(MumbleVec mumbleVec) {
        this.avatarPosition = mumbleVec;
    }

    @Generated
    public void setCameraPosition(MumbleVec mumbleVec) {
        this.cameraPosition = mumbleVec;
    }

    @Generated
    public void setCameraFront(MumbleVec mumbleVec) {
        this.cameraFront = mumbleVec;
    }

    @Generated
    public void setCameraTop(MumbleVec mumbleVec) {
        this.cameraTop = mumbleVec;
    }

    @Generated
    public LinkData(String string, String string2, MumbleVec mumbleVec, MumbleVec mumbleVec2, MumbleVec mumbleVec3, MumbleVec mumbleVec4, MumbleVec mumbleVec5, MumbleVec mumbleVec6) {
        super();
        this.playerName = string;
        this.context = string2;
        this.avatarFront = mumbleVec;
        this.avatarTop = mumbleVec2;
        this.avatarPosition = mumbleVec3;
        this.cameraPosition = mumbleVec4;
        this.cameraFront = mumbleVec5;
        this.cameraTop = mumbleVec6;
    }
}

