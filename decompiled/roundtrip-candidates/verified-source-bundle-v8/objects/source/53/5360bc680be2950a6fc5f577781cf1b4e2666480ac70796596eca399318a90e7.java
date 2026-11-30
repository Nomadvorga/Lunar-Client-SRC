/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  lombok.Generated
 *  org.joml.Vector4f
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.collect.ImmutableList;
import java.util.List;
import lombok.Generated;
import org.joml.Vector4f;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    FRONT("FRONT", 3.8333333f, (List<Vector4f>)ImmutableList.of(), 0.5f, 0.0f, 1.0f),
    BACK("BACK", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(180.0f, 0.0f, 1.0f, 0.0f), (Object)new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), 0.5f, 0.0f, 1.0f),
    DEFAULT("DEFAULT", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(-90.0f, 0.0f, 1.0f, 0.0f), (Object)new Vector4f(135.0f, 0.0f, 1.0f, 0.0f)), 0.5f, 0.0f, 0.9f),
    SUITS("SUITS", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(-90.0f, 0.0f, 1.0f, 0.0f), (Object)new Vector4f(135.0f, 0.0f, 1.0f, 0.0f)), 0.5f, 0.0f, 0.75f),
    HAT("HAT", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(-90.0f, 0.0f, 1.0f, 0.0f), (Object)new Vector4f(135.0f, 0.0f, 1.0f, 0.0f)), 0.5f, 0.4f, 1.35f),
    CLOAK("CLOAK", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(135.0f, 0.0f, 1.0f, 0.0f)), 0.55f, -0.15f, 1.35f),
    WING("WING", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(135.0f, 0.0f, 1.0f, 0.0f)), 0.6f, 0.0f, 0.8f),
    SHOES("SHOES", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(-90.0f, 0.0f, 1.0f, 0.0f), (Object)new Vector4f(115.0f, 0.0f, 1.0f, 0.0f)), 0.5f, -0.75f, 1.6f),
    BELT("BELT", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(-90.0f, 0.0f, 1.0f, 0.0f), (Object)new Vector4f(115.0f, 0.0f, 1.0f, 0.0f)), 0.5f, -0.275f, 1.75f),
    NECK("NECK", 3.8333333f, (List<Vector4f>)ImmutableList.of(), 0.5f, 0.0f, 1.0f),
    BUST("BUST", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(-90.0f, 0.0f, 1.0f, 0.0f), (Object)new Vector4f(115.0f, 0.0f, 1.0f, 0.0f)), 0.5f, 0.2f, 1.65f),
    DUMMY("DUMMY", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(20.0f, 1.0f, 0.0f, 0.0f), (Object)new Vector4f(-180.0f, 0.0f, 1.0f, 0.0f), (Object)new Vector4f(145.0f, 0.0f, 1.0f, 0.0f)), 0.5f, 0.0f, 0.9f),
    WRIST("WRIST", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(70.5f, 0.0f, 1.0f, 0.0f)), 0.65f, -0.25f, 2.0f),
    ITEM("ITEM", 3.8333333f, (List<Vector4f>)ImmutableList.of((Object)new Vector4f(70.5f, 0.0f, 1.0f, 0.0f)), 0.35f, 0.0f, 0.9f);

    final String id;
    final float scaleFactor;
    final List<Vector4f> rotation;
    final float xOffset;
    final float yOffset;
    final float zoom;

    public String toString() {
        return this.id;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public float getScaleFactor() {
        return this.scaleFactor;
    }

    @Generated
    public List<Vector4f> getRotation() {
        return this.rotation;
    }

    @Generated
    public float getXOffset() {
        return this.xOffset;
    }

    @Generated
    public float getYOffset() {
        return this.yOffset;
    }

    @Generated
    public float getZoom() {
        return this.zoom;
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2, float f, List<Vector4f> list, float f2, float f3, float f4) {
        this.id = string2;
        this.scaleFactor = f;
        this.rotation = list;
        this.xOffset = f2;
        this.yOffset = f3;
        this.zoom = f4;
    }

    static {
    }
}

