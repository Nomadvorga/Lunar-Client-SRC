/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.util.Optional;

public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public int getWidth();

    public int getHeight();

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, int var2, int var3, float var4);

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO var1, int var2, int var3);

    public void mouseClicked(int var1, int var2, int var3);

    public void mouseReleased(int var1, int var2, int var3);

    public void handleMouseInput();

    public void onGuiClosed();

    public void updateScreen();

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2);

    public void initGui();

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int var1, double var2, double var4);

    public boolean HOCHIIRIOIRORCHIRHCOORORCIOCHR();

    public boolean doesGuiPauseGame();

    default public boolean shouldCloseOnEsc() {
        return true;
    }

    default public Optional<String> IOCCCCHCCRCROCHROIRCHCHHHRIOHC() {
        return Optional.empty();
    }

    default public void OOCOICCCRHRHHORIIOOOHCHROROOCI() {
    }
}

