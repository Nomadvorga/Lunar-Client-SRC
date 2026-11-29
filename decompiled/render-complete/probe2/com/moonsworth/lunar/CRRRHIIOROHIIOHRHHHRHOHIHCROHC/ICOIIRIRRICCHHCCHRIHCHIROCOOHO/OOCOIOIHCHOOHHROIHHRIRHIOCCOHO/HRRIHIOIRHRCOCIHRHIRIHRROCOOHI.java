/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public interface HRRIHIOIRHRCOCIHRHIRIHRROCOOHI
extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
    default public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz) {
        boolean bl = clazz.isInstance(this);
        if (this instanceof CORCRIRHROCICICHRHCIRCIHRHCIIO) {
            bl |= clazz.isInstance(((CORCRIRHROCICICHRHCIRCIHRHCIIO)this).HOCOICHCHHHCIOHCIIIOOCCRHOHCCO());
        }
        return bl;
    }

    public void bridge$drawScreen(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, int var2, int var3, float var4);

    public void bridge$setWorldAndResolution(int var1, int var2);

    public void bridge$updateScreen();

    public int bridge$getWidth();

    public int bridge$getHeight();

    public void bridge$mouseClicked(int var1, int var2, int var3);

    public void bridge$mouseReleased(int var1, int var2, int var3);

    public void bridge$mouseClickMove(int var1, int var2, int var3, long var4, double var6, double var8);

    public boolean bridge$isShiftKeyDown();

    public boolean bridge$isCtrlKeyDown();

    public void bridge$mouseScrolled(int var1, int var2, double var3, double var5);

    public void bridge$keyTyped(char var1, int var2, int var3);

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    default public void bridge$keyReleased(int n, int n2) {
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    default public void bridge$charTyped(char c, int n) {
    }

    public boolean bridge$hasTextFieldFocused();

    public boolean bridge$allowUserInput();

    public void bridge$setAllowUserInput(boolean var1);

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=22)
    default public void bridge$setPanorama(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
    }
}

