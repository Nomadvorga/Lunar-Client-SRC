/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    BLACK('0', 0, NamedTextColor.BLACK),
    DARK_BLUE('1', 1, NamedTextColor.DARK_BLUE),
    DARK_GREEN('2', 2, NamedTextColor.DARK_GREEN),
    DARK_AQUA('3', 3, NamedTextColor.DARK_AQUA),
    DARK_RED('4', 4, NamedTextColor.DARK_RED),
    DARK_PURPLE('5', 5, NamedTextColor.DARK_PURPLE),
    GOLD('6', 6, NamedTextColor.GOLD),
    GRAY('7', 7, NamedTextColor.GRAY),
    DARK_GRAY('8', 8, NamedTextColor.DARK_GRAY),
    BLUE('9', 9, NamedTextColor.BLUE),
    GREEN('a', 10, NamedTextColor.GREEN),
    AQUA('b', 11, NamedTextColor.AQUA),
    RED('c', 12, NamedTextColor.RED),
    LIGHT_PURPLE('d', 13, NamedTextColor.LIGHT_PURPLE),
    YELLOW('e', 14, NamedTextColor.YELLOW),
    WHITE('f', 15, NamedTextColor.WHITE),
    OBFUSCATED('k'),
    BOLD('l'),
    STRIKETHROUGH('m'),
    UNDERLINE('n'),
    ITALIC('o'),
    RESET('r');

    final static private Char2ObjectOpenHashMap<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> codes;
    final static private Map<NamedTextColor, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> fromAdventure;
    final static private Pattern formattingCodePattern;
    final static private Pattern formattingCodeAmpersandToSection;
    final private char formattingCode;
    final private int colorIndex;
    @Nullable
    final private NamedTextColor adventureColor;

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(char c) {
        this(c, null);
    }

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(char c, NamedTextColor namedTextColor) {
        this(c, -1, namedTextColor);
    }

    public String toString() {
        return "\u00a7" + this.formattingCode;
    }

    public static String getTextWithoutFormattingCodes(String string) {
        return string == null ? null : formattingCodePattern.matcher(string).replaceAll("");
    }

    public static String getTextWithFormattingCodesFromAmpersand(String string) {
        return string == null ? null : formattingCodeAmpersandToSection.matcher(string).replaceAll("\u00a7$1");
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO getByCode(char c) {
        return (ICOIIRIRRICCHHCCHRIHCHIROCOOHO)((Object)codes.get(Character.toLowerCase(c)));
    }

    @Nullable
    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO getFromAdventure(NamedTextColor namedTextColor) {
        return fromAdventure.get(namedTextColor);
    }

    @NotNull
    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO nearestTo(int n) {
        NamedTextColor namedTextColor = NamedTextColor.namedColor(n &= 0xFFFFFF);
        if (namedTextColor == null) {
            namedTextColor = NamedTextColor.nearestTo(TextColor.color(n));
        }
        return Objects.requireNonNull(fromAdventure.get(namedTextColor));
    }

    @Generated
    public char getFormattingCode() {
        return this.formattingCode;
    }

    @Generated
    public int getColorIndex() {
        return this.colorIndex;
    }

    @Nullable
    @Generated
    public NamedTextColor getAdventureColor() {
        return this.adventureColor;
    }

    @Generated
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable char c, int n2, NamedTextColor namedTextColor) {
        this.formattingCode = c;
        this.colorIndex = n2;
        this.adventureColor = namedTextColor;
    }

    static {
        codes = new Char2ObjectOpenHashMap();
        fromAdventure = new HashMap<NamedTextColor, ICOIIRIRRICCHHCCHRIHCHIROCOOHO>();
        formattingCodePattern = Pattern.compile("(?i)\u00a7[0-9A-FK-OR]");
        formattingCodeAmpersandToSection = Pattern.compile("(?i)&([0-9A-FK-OR])");
        for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO : ICOIIRIRRICCHHCCHRIHCHIROCOOHO.values()) {
            codes.put(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getFormattingCode(), (Object)iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.colorIndex < 0) continue;
            fromAdventure.put(Objects.requireNonNull(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.getAdventureColor()), iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
        }
    }
}

