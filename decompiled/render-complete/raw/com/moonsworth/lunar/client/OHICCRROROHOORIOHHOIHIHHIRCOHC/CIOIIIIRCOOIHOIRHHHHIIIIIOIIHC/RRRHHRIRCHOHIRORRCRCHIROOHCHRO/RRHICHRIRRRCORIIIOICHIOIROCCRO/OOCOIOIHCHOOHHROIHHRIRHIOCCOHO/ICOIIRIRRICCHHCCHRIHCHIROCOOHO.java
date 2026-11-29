/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.util.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC;
import com.moonsworth.lunar.client.util.ORHCIRRHIIIOHOCOOIOIRORIOCCICR;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    private static final Pattern HROCCRHHHHICRHRIICIRHIHOHCRRHI = Pattern.compile("^Rabbit \\w+ - \\[(?<level>\\d{1,3})].*$");
    private final int OROIICHOCRCCCRRCRRIOCCRHOOCIRR;
    private final boolean ORORHHIIRHRCHHCCOIIIRIRICOOORR;

    public String RIOROCRIIOOOORHCRCIOHOHCOCIIOR() {
        if (this.ORORHHIIRHRCHHCCOIIIRIRICOOORR) {
            return this.OCCCHHIHRHICCOOHIIHCIORIIRIHCH(this.OROIICHOCRCCCRRCRRIOCCRHOOCIRR) + this.OROIICHOCRCCCRRCRRIOCCRHOOCIRR;
        }
        return "" + this.OROIICHOCRCCCRRCRRIOCCRHOOCIRR;
    }

    private String OCCCHHIHRHICCOOHIIHCIORIIRIHCH(int n) {
        if (n >= 220) {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA.toString();
        }
        if (n >= 200) {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.LIGHT_PURPLE.toString();
        }
        if (n >= 175) {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GOLD.toString();
        }
        if (n >= 125) {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.DARK_PURPLE.toString();
        }
        if (n >= 75) {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.BLUE.toString();
        }
        if (n >= 10) {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GREEN.toString();
        }
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.WHITE.toString();
    }

    public static Optional<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> RROCCHHCCCHHOOHOIIHHHRRICIROHO(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return Optional.empty();
        }
        String string = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getDisplayName());
        Matcher matcher = HROCCRHHHHICRHRIICIRHIHOHCRRHI.matcher(string);
        if (matcher.matches()) {
            int n = ORHCIRRHIIIOHOCOOIOIRORIOCCICR.COCHOCROIRHRRCOIHCHOHOHOOORCCH(matcher.group("level"));
            return Optional.of(new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n, true));
        }
        String string2 = string.substring(string.lastIndexOf(" ") + 1);
        if (CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.IHCHCRCHOIHHOHIRCOIIHHIICCCCCH(string2)) {
            int n = CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.RIHROIIRRRRROHOHRORCHCCROOHOHI(string2);
            return Optional.of(new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n, false));
        }
        return Optional.empty();
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int n, boolean bl) {
        super();
        this.OROIICHOCRCCCRRCRRIOCCRHOOCIRR = n;
        this.ORORHHIIRHRCHHCCOIIIRIRICOOORR = bl;
    }

    @Generated
    public int getLevel() {
        return this.OROIICHOCRCCCRRCRRIOCCRHOOCIRR;
    }

    @Generated
    public boolean OHOCHIRHCHHCRCOCHIRHOCCORORCRH() {
        return this.ORORHHIIRHRCHHCCOIIIRIRICOOORR;
    }

    static {
    }
}

