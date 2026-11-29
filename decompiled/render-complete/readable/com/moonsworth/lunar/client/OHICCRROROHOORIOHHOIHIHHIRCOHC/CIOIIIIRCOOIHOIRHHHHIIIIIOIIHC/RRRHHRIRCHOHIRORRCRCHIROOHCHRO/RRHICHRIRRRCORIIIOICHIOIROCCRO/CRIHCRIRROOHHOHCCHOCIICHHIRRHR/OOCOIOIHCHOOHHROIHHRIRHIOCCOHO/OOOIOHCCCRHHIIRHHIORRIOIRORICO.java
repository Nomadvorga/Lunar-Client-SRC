/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.lunarclient.adventure.matcher.ComponentMatcher;
import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.pattern.StylePattern;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import lombok.Generated;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

public enum OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    ADMIN("ADMIN", NamedTextColor.DARK_RED, Character.valueOf('4')),
    ULTIMATE("ULTIMATE", NamedTextColor.DARK_RED, Character.valueOf('4')),
    VERY_SPECIAL("VERY SPECIAL", NamedTextColor.RED, Character.valueOf('c')),
    SPECIAL("SPECIAL", NamedTextColor.RED, Character.valueOf('c')),
    DIVINE("DIVINE", NamedTextColor.AQUA, Character.valueOf('b')),
    MYTHIC("MYTHIC", NamedTextColor.LIGHT_PURPLE, Character.valueOf('d')),
    LEGENDARY("LEGENDARY", NamedTextColor.GOLD, Character.valueOf('6')),
    EPIC("EPIC", NamedTextColor.DARK_PURPLE, Character.valueOf('5')),
    RARE("RARE", NamedTextColor.BLUE, Character.valueOf('9')),
    UNCOMMON("UNCOMMON", NamedTextColor.GREEN, Character.valueOf('a')),
    COMMON("COMMON", NamedTextColor.WHITE, Character.valueOf('f')),
    NONE(null, null, null);

    final private String tag;
    final private String reverseTag;
    final private Character code;
    final private ComponentMatcher matcher;
    final private int color;
    final private NamedTextColor namedTextColor;
    final private Pattern startsWithAnalyzer;

    private OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string2, NamedTextColor namedTextColor, Character c) {
        this.tag = string2;
        this.reverseTag = string2 != null ? new StringBuilder(string2).reverse().toString() : null;
        this.code = c;
        String string3 = this.reverseTag != null ? "(" + string2 + "|" + this.reverseTag + ")" : string2;
        this.matcher = string2 == null ? null : ComponentMatcher.pattern(ComponentPattern.regex(string3, StylePattern.builder().color(namedTextColor).decoration(TextDecoration.BOLD)));
        this.startsWithAnalyzer = Pattern.compile("^(a )?(SHINY )?" + string3);
        this.color = namedTextColor == null ? -1 : namedTextColor.value();
        this.namedTextColor = namedTextColor;
    }

    @Nullable
    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO fromRarity(String string) {
        String string2 = string.toUpperCase(Locale.ROOT);
        for (OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO : OOOIOHCCCRHHIIRHHIORRIOIRORICO.values()) {
            if (!oOOIOHCCCRHHIIRHHIORRIOIRORICO.getTag().equals(string2) && !oOOIOHCCCRHHIIRHHIORRIOIRORICO.getReverseTag().equals(string2)) continue;
            return oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        }
        return null;
    }

    @Nullable
    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO fromCode(char c) {
        for (OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO : OOOIOHCCCRHHIIRHHIORRIOIRORICO.values()) {
            if (oOOIOHCCCRHHIIRHHIORRIOIRORICO.getCode().charValue() != c) continue;
            return oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        }
        return null;
    }

    @Generated
    public String getTag() {
        return this.tag;
    }

    @Generated
    public String getReverseTag() {
        return this.reverseTag;
    }

    @Generated
    public Character getCode() {
        return this.code;
    }

    @Generated
    public ComponentMatcher getMatcher() {
        return this.matcher;
    }

    @Generated
    public int getColor() {
        return this.color;
    }

    @Generated
    public NamedTextColor getNamedTextColor() {
        return this.namedTextColor;
    }

    @Generated
    public Pattern getStartsWithAnalyzer() {
        return this.startsWithAnalyzer;
    }

    static {
    }
}

