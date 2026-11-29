/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.Nullable;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    WOOD(NamedTextColor.WHITE),
    FREE(NamedTextColor.WHITE),
    PAID(NamedTextColor.GOLD),
    GOLD(NamedTextColor.YELLOW),
    DIAMOND(NamedTextColor.AQUA),
    EMERALD(NamedTextColor.DARK_GREEN),
    OBSIDIAN(NamedTextColor.DARK_PURPLE),
    BEDROCK(NamedTextColor.DARK_GRAY);

    static final private Pattern CHEST_PATTERN;
    final private NamedTextColor color;

    @Nullable
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC fromString(String string) {
        Matcher matcher = CHEST_PATTERN.matcher(string);
        if (!matcher.matches()) {
            return null;
        }
        String string2 = matcher.group("tier");
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
            if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.name().equalsIgnoreCase(string2)) continue;
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }
        return null;
    }

    @Generated
    public NamedTextColor getColor() {
        return this.color;
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(NamedTextColor namedTextColor) {
        this.color = namedTextColor;
    }

    static {
        CHEST_PATTERN = Pattern.compile("^(?<tier>[A-Za-z]+)( Chest)?( Chest)?$");
    }
}

