/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    @Nullable
    public HHHIHHHCCHIORIOORIHOICHOORCOOR bridge$getCapeLocation();

    public void bridge$setCapeLocation(HHHIHHHCCHIORIOORIHOICHOORCOOR var1);

    public void bridge$setSkinLocation(HHHIHHHCCHIORIOORIHOICHOORCOOR var1, String var2);

    public void bridge$setCapeLocationOverride(HHHIHHHCCHIORIOORIHOICHOORCOOR var1);

    default public boolean bridge$isOptifineCape() {
        return false;
    }

    public Optional<String> bridge$loadAndGetRealSkinType();

    public float bridge$getSwingProgress(float var1);

    public void bridge$setSkinLocationOverride(@Nullable HHHIHHHCCHIORIOORIHOICHOORCOOR var1, String var2);

    public HHHIHHHCCHIORIOORIHOICHOORCOOR bridge$getLocationSkinDefault();

    @Override
    public Optional<String> bridge$getTeamName();

    default public COCRHOOHOCCIIRORRHHCRCHOHHCHCI bridge$getLastReportedLookAngle() {
        return this.OCIOHIRCHIIROHCHCRCCHCOIHHIRRC();
    }

    default public Vector3d bridge$getLastReportedPos() {
        return this.bridge$getPosition();
    }
}

