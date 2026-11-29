/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.format.NamedTextColor;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    WHISPER("Forest Whispers", NamedTextColor.DARK_GREEN, OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 33 ? OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().RIORCHRIICCIIIRIRCHRCROOCORIIR() : null);

    private final String id;
    private final NamedTextColor color;
    private final Pattern pattern;
    private final OOOIOHCCCRHHIIRHHIORRIOIRORICO icon;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, NamedTextColor namedTextColor, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        this.id = string2;
        this.color = namedTextColor;
        this.pattern = Pattern.compile("^" + string2 + ": (.+)$");
        this.icon = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public NamedTextColor getColor() {
        return this.color;
    }

    @Generated
    public Pattern getPattern() {
        return this.pattern;
    }

    @Generated
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO getIcon() {
        return this.icon;
    }

    static {
    }
}

