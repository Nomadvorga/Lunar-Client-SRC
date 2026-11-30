/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import java.awt.Color;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    DEFAULT_LIGHT(-3750202),
    DEFAULT_DARK(-12566464),
    DARK_BLUE(-13617840);

    public final int mainColor;
    public final int searchNoMatchOverlay;
    public final int panelBackground;
    public final int panelBorderRight;
    public final int panelBorderLeft;
    public final int panelBorderOut;
    public final int insetBackground;
    public final int insetBorderRight;
    public final int insetBorderLeft;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2) {
        Color color = new Color(n2);
        this.mainColor = n2;
        this.searchNoMatchOverlay = -1728053248;
        this.panelBorderOut = -16777216;
        this.panelBackground = color.getRGB();
        this.panelBorderLeft = color.brighter().getRGB();
        this.panelBorderRight = color.darker().darker().darker().getRGB();
        this.insetBackground = color.darker().getRGB();
        this.insetBorderLeft = color.darker().darker().darker().getRGB();
        this.insetBorderRight = color.brighter().getRGB();
    }

    static {
    }
}

