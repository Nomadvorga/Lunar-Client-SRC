/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    S_PLUS(NamedTextColor.GOLD, true, "S+"),
    S(NamedTextColor.YELLOW, false, "S"),
    A(NamedTextColor.DARK_PURPLE, false, "A"),
    B(NamedTextColor.GREEN, false, "B"),
    C(NamedTextColor.BLUE, false, "C"),
    D(NamedTextColor.RED, false, "D");

    final private NamedTextColor color;
    final private boolean bold;
    final private String name;

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO valueOf(int n) {
        if (n >= 300) {
            return S_PLUS;
        }
        if (n >= 270) {
            return S;
        }
        if (n >= 230) {
            return A;
        }
        if (n >= 160) {
            return B;
        }
        if (n >= 100) {
            return C;
        }
        return D;
    }

    public static TextComponent toComponent(int n) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.valueOf(n);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bold) {
            return (TextComponent)((TextComponent)Component.text("Score: ").append(((TextComponent)Component.text(n + " ").color(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.color)).decorate(TextDecoration.BOLD))).append(((TextComponent)((TextComponent)((TextComponent)Component.text("(").color(NamedTextColor.GRAY)).decorate(TextDecoration.BOLD)).append(((TextComponent)Component.text(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getName()).color(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.color)).decorate(TextDecoration.BOLD))).append(((TextComponent)Component.text(")").color(NamedTextColor.GRAY)).decorate(TextDecoration.BOLD)));
        }
        return (TextComponent)((TextComponent)Component.text("Score: ").append(Component.text(n + " ").color(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.color))).append(((TextComponent)((TextComponent)Component.text("(").color(NamedTextColor.GRAY)).append(Component.text(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getName()).color(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.color))).append(Component.text(")").color(NamedTextColor.GRAY)));
    }

    @Generated
    public NamedTextColor getColor() {
        return this.color;
    }

    @Generated
    public boolean isBold() {
        return this.bold;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(NamedTextColor namedTextColor, boolean bl, String string2) {
        this.color = namedTextColor;
        this.bold = bl;
        this.name = string2;
    }

    static {
    }
}

