/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.mumble;

import lombok.Generated;

public final class MumbleVec {
    public double xCoord;
    public double yCoord;
    public double zCoord;

    @Generated
    public MumbleVec(double d, double d2, double d3) {
        super();
        this.xCoord = d;
        this.yCoord = d2;
        this.zCoord = d3;
    }

    @Generated
    public String toString() {
        return "MumbleVec(xCoord=" + this.xCoord + ", yCoord=" + this.yCoord + ", zCoord=" + this.zCoord + ")";
    }
}

