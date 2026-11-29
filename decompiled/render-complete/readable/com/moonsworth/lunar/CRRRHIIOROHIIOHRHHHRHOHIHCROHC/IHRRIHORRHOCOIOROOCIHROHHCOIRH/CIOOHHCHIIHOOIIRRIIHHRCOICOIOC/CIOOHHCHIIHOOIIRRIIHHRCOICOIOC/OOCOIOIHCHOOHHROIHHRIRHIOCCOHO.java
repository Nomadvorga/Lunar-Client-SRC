/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.util.function.Consumer;
import lombok.Generated;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextDecoration;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Consumer<String> {
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCHIRICOHHIIOROCCORHIHCCHCRRRI;
    private boolean CHRCIIICIHCROIHIRHCIOIOCRCCIOC = false;
    private Style style = Style.empty();
    private int position = 0;

    @Override
    public void accept(String string) {
        string.codePoints().forEach(this::accept);
    }

    @Override
    public void accept(int n) {
        if (this.CHRCIIICIHCROIHIRHCIOIOCRCCIOC) {
            this.CHRCIIICIHCROIHIRHCIOIOCRCCIOC = false;
            if (!Character.isBmpCodePoint(n)) {
                return;
            }
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getByCode((char)n);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
                return;
            }
            this.style = switch (iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
                case ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OBFUSCATED -> this.style.decorate(TextDecoration.OBFUSCATED);
                case ICOIIRIRRICCHHCCHRIHCHIROCOOHO.BOLD -> this.style.decorate(TextDecoration.BOLD);
                case ICOIIRIRRICCHHCCHRIHCHIROCOOHO.STRIKETHROUGH -> this.style.decorate(TextDecoration.STRIKETHROUGH);
                case ICOIIRIRRICCHHCCHRIHCHIROCOOHO.UNDERLINE -> this.style.decorate(TextDecoration.UNDERLINED);
                case ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ITALIC -> this.style.decorate(TextDecoration.ITALIC);
                case ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RESET -> Style.empty();
                default -> Style.empty().color(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getAdventureColor());
            };
            return;
        }
        if (n == 167) {
            this.CHRCIIICIHCROIHIRHCIOIOCRCCIOC = true;
            return;
        }
        this.CCHIRICOHHIIOROCCORHIHCCHCRRRI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.position, this.style, n);
        ++this.position;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.CCHIRICOHHIIOROCCORHIHCCHCRRRI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Override
    public void accept(Object object) {
        this.accept((String)object);
    }
}

