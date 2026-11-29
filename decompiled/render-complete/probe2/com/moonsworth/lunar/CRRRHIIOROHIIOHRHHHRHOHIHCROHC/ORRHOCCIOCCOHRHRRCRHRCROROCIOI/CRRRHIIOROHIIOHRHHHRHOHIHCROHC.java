/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import org.jetbrains.annotations.Contract;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends HRIOHIIRHHRHHCRORHHIIIICCRRICC {
    @Override
    @Contract(value="_,_,_ -> new")
    default public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$offset(int n, int n2, int n3) {
        return this.bridge$add((Vector3ic)new Vector3i(n, n2, n3));
    }

    @Override
    @Contract(value="_ -> new")
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$add(Vector3ic var1);

    @Override
    @Contract(value="-> new")
    default public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$above() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY() + 1, this.bridge$getZ());
    }

    @Override
    @Contract(value="-> new")
    default public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$below() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bridge$getX(), this.bridge$getY() - 1, this.bridge$getZ());
    }

    public long bridge$asLong();
}

