/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.annotations.SerializedName;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Record {
    @SerializedName(value="x")
    final private float HOCRCHHORRHHIIHIIORORIHRIIOCCC;
    @SerializedName(value="y")
    final private float CHORHHCCIORHHOCRRCOHROIORCOOHO;
    @SerializedName(value="width")
    final private float IRIORCHIRHRCRRHCOOOHIORIOOOICC;
    @SerializedName(value="height")
    final private float IORHHCOOICCCRHOHOOHORIIRCOIIIH;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float f, float f2, float f3, float f4) {
        super();
        this.HOCRCHHORRHHIIHIIORORIHRIIOCCC = f;
        this.CHORHHCCIORHHOCRRCOHROIORCOOHO = f2;
        this.IRIORCHIRHRCRRHCOOOHIORIOOOICC = f3;
        this.IORHHCOOICCCRHOHOOHORIIRCOIIIH = f4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "x;y;width;height", "HOCRCHHORRHHIIHIIORORIHRIIOCCC", "CHORHHCCIORHHOCRRCOHROIORCOOHO", "IRIORCHIRHRCRRHCOOOHIORIOOOICC", "IORHHCOOICCCRHOHOOHORIIRCOIIIH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "x;y;width;height", "HOCRCHHORRHHIIHIIORORIHRIIOCCC", "CHORHHCCIORHHOCRRCOHROIORCOOHO", "IRIORCHIRHRCRRHCOOOHIORIOOOICC", "IORHHCOOICCCRHOHOOHORIIRCOIIIH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "x;y;width;height", "HOCRCHHORRHHIIHIIORORIHRIIOCCC", "CHORHHCCIORHHOCRRCOHROIORCOOHO", "IRIORCHIRHRCRRHCOOOHIORIOOOICC", "IORHHCOOICCCRHOHOOHORIIRCOIIIH"}, this, object);
    }

    @SerializedName(value="x")
    public float x() {
        return this.HOCRCHHORRHHIIHIIORORIHRIIOCCC;
    }

    @SerializedName(value="y")
    public float y() {
        return this.CHORHHCCIORHHOCRRCOHROIORCOOHO;
    }

    @SerializedName(value="width")
    public float IOHHROROHRRIROCHHIOCRIHCHRIOHC() {
        return this.IRIORCHIRHRCRRHCOOOHIORIOOOICC;
    }

    @SerializedName(value="height")
    public float RIOICRRCIHCOORIOHIRHCIHOHOIHOI() {
        return this.IORHHCOOICCCRHOHOOHORIIRCOIIIH;
    }
}

