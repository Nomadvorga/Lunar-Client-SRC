/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private StringBuilder OOCIRRIHOICHIIIRHIOOIIHHICHCIC = new StringBuilder();
    private Style RHCHOCIIIRCOCCHRIRRRCIOROHRICC = Style.empty();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        this.OOCIRRIHOICHIIIRHIOOIIHHICHCIC.append('\u00a7');
        this.OOCIRRIHOICHIIIRHIOOIIHHICHCIC.append(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getFormattingCode());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Style style) {
        TextColor textColor = style.color();
        if (textColor != null) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
            if (textColor instanceof NamedTextColor) {
                NamedTextColor namedTextColor = (NamedTextColor)textColor;
                iCOIIRIRRICCHHCCHRIHCHIROCOOHO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getFromAdventure(namedTextColor);
            } else {
                iCOIIRIRRICCHHCCHRIHCHIROCOOHO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.nearestTo(textColor.value());
            }
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
            }
        } else {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RESET);
        }
        if (style.hasDecoration(TextDecoration.BOLD)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.BOLD);
        }
        if (style.hasDecoration(TextDecoration.ITALIC)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ITALIC);
        }
        if (style.hasDecoration(TextDecoration.OBFUSCATED)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OBFUSCATED);
        }
        if (style.hasDecoration(TextDecoration.STRIKETHROUGH)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.STRIKETHROUGH);
        }
        if (style.hasDecoration(TextDecoration.UNDERLINED)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.UNDERLINE);
        }
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, Style style, int n2) {
        if (!style.equals(this.RHCHOCIIIRCOCCHRIRRRCIOROHRICC)) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(style);
            this.RHCHOCIIIRCOCCHRIRRRCIOROHRICC = style;
        }
        this.OOCIRRIHOICHIIIRHIOOIIHHICHCIC.appendCodePoint(n2);
        return true;
    }

    public String getResult() {
        return this.OOCIRRIHOICHIIIRHIOOIIHHICHCIC.toString();
    }
}

