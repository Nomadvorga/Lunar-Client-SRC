/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    @SerializedName(value="collection")
    final private HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CIOORIICICIIIHHCOHIORHCOIHHCIO = new HashMap();
    transient private boolean dirty;
    transient private List<TextComponent> CROHHHCRCOROROIHORIHHRIRIRIIOR;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, boolean bl) {
        this.CIOORIICICIIIHHCOHIORHCOIHHCIO.put(string, new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO, bl));
        this.CROHHHCRCOROROIHORIHHRIRIRIIOR = null;
        this.dirty = true;
    }

    public List<TextComponent> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Style style, Style style2, int n, int n2) {
        if (this.CROHHHCRCOROROIHORIHHRIRIRIIOR == null) {
            this.CROHHHCRCOROROIHORIHHRIRIRIIOR = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(style, style2);
            if (this.HRIOHIIRHHRHHCRORHHIIIICCRRICC(n, n2)) {
                this.CROHHHCRCOROROIHORIHHRIRIRIIOR.add(Component.text("Please scroll through all pages.", (TextColor)NamedTextColor.RED));
            }
        }
        return this.CROHHHCRCOROROIHORIHHRIRIRIIOR;
    }

    public List<TextComponent> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Style style, Style style2) {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        int n12 = 0;
        int n13 = 0;
        int n14 = 0;
        int n15 = 0;
        int n16 = 0;
        block9: for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO object2 : this.CIOORIICICIIIHHCOHIORHCOIHHCIO.values()) {
            int n17 = object2.HRHRCHCROOICCOIHCRRIIIROIROIIC() ? 1 : 0;
            OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = object2.ORHRICCOHCRICHHIRROCRHRHIIIOHO();
            if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) continue;
            switch (oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
                case COMMON: {
                    n3 += n17;
                    ++n4;
                    break;
                }
                case UNCOMMON: {
                    n5 += n17;
                    ++n6;
                    break;
                }
                case RARE: {
                    n7 += n17;
                    ++n8;
                    break;
                }
                case EPIC: {
                    n9 += n17;
                    ++n10;
                    break;
                }
                case LEGENDARY: {
                    n11 += n17;
                    ++n12;
                    break;
                }
                case MYTHIC: {
                    n13 += n17;
                    ++n14;
                    break;
                }
                case DIVINE: {
                    n15 += n17;
                    ++n16;
                    break;
                }
                default: {
                    continue block9;
                }
            }
            n += n17;
            ++n2;
        }
        ArrayList arrayList = new ArrayList();
        TextComponent textComponent = Component.text("/", (TextColor)NamedTextColor.GRAY);
        arrayList.add((TextComponent)((TextComponent)((TextComponent)((TextComponent)Component.empty().append(Component.text("Rabbit Collection: ", style))).append(Component.text(n, style2))).append(textComponent)).append(Component.text(n2, style2)));
        arrayList.add((TextComponent)((TextComponent)((TextComponent)Component.text("Common Rabbits: ", (TextColor)NamedTextColor.WHITE).append(Component.text(n3, style2))).append(textComponent)).append(Component.text(n4, style2)));
        arrayList.add((TextComponent)((TextComponent)((TextComponent)Component.text("Uncommon Rabbits: ", (TextColor)NamedTextColor.GREEN).append(Component.text(n5, style2))).append(textComponent)).append(Component.text(n6, style2)));
        arrayList.add((TextComponent)((TextComponent)((TextComponent)Component.text("Rare Rabbits: ", (TextColor)NamedTextColor.BLUE).append(Component.text(n7, style2))).append(textComponent)).append(Component.text(n8, style2)));
        arrayList.add((TextComponent)((TextComponent)((TextComponent)Component.text("Epic Rabbits: ", (TextColor)NamedTextColor.DARK_PURPLE).append(Component.text(n9, style2))).append(textComponent)).append(Component.text(n10, style2)));
        arrayList.add((TextComponent)((TextComponent)((TextComponent)Component.text("Legendary Rabbits: ", (TextColor)NamedTextColor.GOLD).append(Component.text(n11, style2))).append(textComponent)).append(Component.text(n12, style2)));
        arrayList.add((TextComponent)((TextComponent)((TextComponent)Component.text("Mythic Rabbits: ", (TextColor)NamedTextColor.LIGHT_PURPLE).append(Component.text(n13, style2))).append(textComponent)).append(Component.text(n14, style2)));
        arrayList.add((TextComponent)((TextComponent)((TextComponent)Component.text("Divine Rabbits: ", (TextColor)NamedTextColor.AQUA).append(Component.text(n15, style2))).append(textComponent)).append(Component.text(n16, style2)));
        return arrayList;
    }

    private boolean HRIOHIIRHHRHHCRORHHIIIICCRRICC(int n, int n2) {
        long l = this.CIOORIICICIIIHHCOHIORHCOIHHCIO.values().stream().filter(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO -> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORHRICCOHCRICHHIRROCRHRHIIIOHO() != OOOIOHCCCRHHIIRHHIORRIOIRORICO.NONE).count();
        if ((long)n2 > l) {
            return true;
        }
        int n3 = 0;
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 : this.CIOORIICICIIIHHCOHIORHCOIHHCIO.values()) {
            if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.HRHRCHCROOICCOIHCRRIIIROIROIIC()) continue;
            ++n3;
        }
        return n > n3;
    }

    @Generated
    public HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OOCCCHORRRHRCCHRHIHCCCIOHHOIOH() {
        return this.CIOORIICICIIIHHCOHIORHCOIHHCIO;
    }

    @Generated
    public boolean IHHRRIOCCCORHCIRROCIHHHIOORCOC() {
        return this.dirty;
    }

    @Generated
    public List<TextComponent> HCOCIHRHCORRRIHOHRCRCICCHOCHRH() {
        return this.CROHHHCRCOROROIHORIHHRIRIRIIOR;
    }

    @Generated
    public void RORCHHORCIHICIIHOIIROIHROICHRI(boolean bl) {
        this.dirty = bl;
    }
}

