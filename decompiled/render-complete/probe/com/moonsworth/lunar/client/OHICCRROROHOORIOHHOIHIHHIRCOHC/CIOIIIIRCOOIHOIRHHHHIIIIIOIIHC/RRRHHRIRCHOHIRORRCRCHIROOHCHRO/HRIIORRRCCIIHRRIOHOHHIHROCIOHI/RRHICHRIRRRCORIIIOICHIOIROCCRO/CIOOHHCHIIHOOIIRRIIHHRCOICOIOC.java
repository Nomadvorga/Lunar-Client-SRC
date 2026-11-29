/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ORHCIRRHIIIOHOCOOIOIRORIOCCICR;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static final Pattern IIOICRIIIRIOHORRIICICIROIOCRHH = Pattern.compile("(?<current>[0-9,]+)/(?<total>[0-9,]+)\u2764");
    private static final Pattern ORHRORHRCRHHIRRRIOROHCCIORRIHI = Pattern.compile("(?<def>[0-9,]+)\u2748 Defense");
    private static final Pattern CROCRCIOHOHHHRRCCCCORRHIOICIHH = Pattern.compile("(?<stacks>[0-9]+)(?<type>[\u046b\u2051\u1750\u26b6\u0489])");
    private static final Pattern COROIIIHIHOIHCIHRIIOOIHHHCOCCO = Pattern.compile("(?<current>[0-9,]+)/(?<total>[0-9,]+)\u270e (\u00a73(?<overflow>[0-9,]+)\u02ac|Mana)");
    private int IIOIHRCRHHCOOCHRCRIHCRRHCCOIIO;
    private int HHCHCRCHRRHHICIOHIHOHRIICIRIRO;
    private int HRHCOHOIOORIRIIRCROIORIRRIHHOI;
    private int CIRIOHHOCCOROCHIORHHOIRROOHHHH;
    private int RHRCRCHIRIIOHHIOOHIHHORCHHOCIC;
    private char ICOCOOHORRRHCIRIHIRCRHOORCCHHC;
    private int CHHCOOHIRIOCCIHRRIHCHOROOIHHHI;
    private int COROIHHHROOOOIRCOCHHORIHORORCH;
    private int HHIIRCOOORROCROHCIIICRIOORHRRC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, this::CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, 200);
    }

    @Override
    protected boolean isEnabled() {
        return OHICCRROROHOORIOHHOIHIHHIRCOHC.IICIHCHRHHOICHCHOHHRCOOOHCHRCO();
    }

    public NamedTextColor OROCIHHIRRIIICRRHOCRRIRRCORIII() {
        float f = (float)this.IIOIHRCRHHCOOCHRCRIHCRRHCCOIIO / (float)this.HHCHCRCHRRHHICIOHIHOHRIICIRIRO;
        if ((double)f > 0.5) {
            return NamedTextColor.GREEN;
        }
        if ((double)f > 0.2) {
            return NamedTextColor.YELLOW;
        }
        return NamedTextColor.RED;
    }

    private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        String string;
        String string2;
        boolean bl;
        if (!OHICCRROROHOORIOHHOIHIHHIRCOHC.IICIHCHRHHOICHCHOHHRCOOOHCHRCO()) {
            return;
        }
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.isCancelled()) {
            return;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC();
        String string3 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asLegacyString(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICRCRHCRIICORHHIRICCRCOOCOOOH());
        Matcher matcher = IIOICRIIIRIOHORRIICICIROIOCRHH.matcher(string3);
        if (matcher.find()) {
            bl = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(matcher, string3);
            string2 = bl ? matcher.group("current").substring(1) : matcher.group("current");
            string = matcher.group("total");
            ORHCIRRHIIIOHOCOOIOIRORIOCCICR.OHRHRORHIORRHHCRORCORIHIOIHCOH(string2.replace(",", "")).ifPresent(n -> {
                this.IIOIHRCRHHCOOCHRCRIHCRRHCCOIIO = n;
            });
            ORHCIRRHIIIOHOCOOIOIRORIOCCICR.OHRHRORHIORRHHCRORCORIHIOIHCOH(string.replace(",", "")).ifPresent(n -> {
                this.HHCHCRCHRRHHICIOHIHOHRIICIRIRO = n;
            });
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHORCHHROIIRHRRIROHOOCCIOOCCCI().isEnabled()) {
                string3 = string3.replace(matcher.group(0), "");
            }
        } else if (OHICCRROROHOORIOHHOIHIHHIRCOHC.IRCRRROCOHCHCHCOHCOIORCCCRIHHH() == com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RIFT) {
            this.IIOIHRCRHHCOOCHRCRIHCRRHCCOIIO = 0;
            this.HHCHCRCHRRHHICIOHIHOHRIICIRIRO = 0;
        }
        matcher = ORHRORHRCRHHIRRRIOROHCCIORRIHI.matcher(string3);
        if (matcher.find() && cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHIIRIOOOOICOIOCRHRRRIRICROHOH().isEnabled()) {
            bl = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(matcher, string3);
            string2 = bl ? matcher.group("def").substring(1) : matcher.group("def");
            ORHCIRRHIIIOHOCOOIOIRORIOCCICR.OHRHRORHIORRHHCRORCORIHIOIHCOH(string2.replace(",", "")).ifPresent(n -> {
                this.HRHCOHOIOORIRIIRCROIORIRRIHHOI = n;
            });
            this.CIRIOHHOCCOROCHIORHHOIRROOHHHH = (int)((float)this.IIOIHRCRHHCOOCHRCRIHCRRHCCOIIO * (1.0f + (float)this.HRHCOHOIOORIRIIRCROIORIRRIHHOI / 100.0f));
            string3 = string3.replace(matcher.group(0), "");
        } else if (OHICCRROROHOORIOHHOIHIHHIRCOHC.IRCRRROCOHCHCHCOHCOIORCCCRIHHH() == com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RIFT) {
            this.HRHCOHOIOORIRIIRCROIORIRRIHHOI = 0;
            this.CIRIOHHOCCOROCHIORHHOIRROOHHHH = 0;
        }
        matcher = CROCRCIOHOHHHRRCCCCORRHIOICIHH.matcher(string3);
        if (matcher.find() && cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHRCROIHIOIIHOHHHCIIOCHIOCHIRC().isEnabled()) {
            bl = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(matcher, string3);
            string2 = bl ? matcher.group("stacks").substring(1) : matcher.group("stacks");
            ORHCIRRHIIIOHOCOOIOIRORIOCCICR.OHRHRORHIORRHHCRORCORIHIOIHCOH(string2.replaceAll(",", "")).ifPresent(n -> {
                this.RHRCRCHIRIIOHHIOOHIHHORCHHOCIC = n;
            });
            this.ICOCOOHORRRHCIRIHIRCRHOORCCHHC = matcher.group("type").charAt(0);
            string3 = string3.replace(matcher.group(0), "");
        } else {
            this.RHRCRCHIRIIOHHIOOHIHHORCHHOCIC = 0;
            this.ICOCOOHORRRHCIRIHIRCRHOORCCHHC = (char)32;
        }
        matcher = COROIIIHIHOIHCIHRIIOOIHHHCOCCO.matcher(string3);
        if (matcher.find() && cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHRHIHIIIHRIHRCOCICOROIRRRCIHO().isEnabled()) {
            bl = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(matcher, string3);
            string2 = bl ? matcher.group("current").substring(1) : matcher.group("current");
            ORHCIRRHIIIOHOCOOIOIRORIOCCICR.OHRHRORHIORRHHCRORCORIHIOIHCOH(string2.replaceAll(",", "")).ifPresent(n -> {
                this.CHHCOOHIRIOCCIHRRIHCHOROOIHHHI = n;
            });
            ORHCIRRHIIIOHOCOOIOIRORIOCCICR.OHRHRORHIORRHHCRORCORIHIOIHCOH(matcher.group("total").replaceAll(",", "")).ifPresent(n -> {
                this.COROIHHHROOOOIRCOCHHORIHORORCH = n;
            });
            string = matcher.group("overflow");
            this.HHIIRCOOORROCROHCIIICRIOORHRRC = string != null ? ORHCIRRHIIIOHOCOOIOIRORIOCCICR.COCHOCROIRHRRCOIHCHOHOHOOORCCH(string.replaceAll(",", "")) : 0;
            string3 = string3.replace(matcher.group(0), "");
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Component.text(string3));
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IROOICRHIOHHCHCHOCCRCROCRRCOHR(true);
    }

    private static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Matcher matcher, String string) {
        int n = matcher.start() - 1;
        boolean bl = false;
        if (n >= 0 && n < string.length()) {
            bl = string.charAt(n) == '\u00a7';
        }
        return bl;
    }

    @Generated
    public int IRRRHIIOIRRCOICIIHCIIOHRRCOORC() {
        return this.IIOIHRCRHHCOOCHRCRIHCRRHCCOIIO;
    }

    @Generated
    public int COIHOOOCRCOHCHOHIRORCHIHOHOHCR() {
        return this.HHCHCRCHRRHHICIOHIHOHRIICIRIRO;
    }

    @Generated
    public int HRICHIHRICCIRIHICCHHOHIICOCIHI() {
        return this.HRHCOHOIOORIRIIRCROIORIRRIHHOI;
    }

    @Generated
    public int HOORCIOOHCCRCRHCHHHCOHOIOCOORC() {
        return this.CIRIOHHOCCOROCHIORHHOIRROOHHHH;
    }

    @Generated
    public int IRORCRHRRCRRCHICHIIIOICIHRCHHR() {
        return this.RHRCRCHIRIIOHHIOOHIHHORCHHOCIC;
    }

    @Generated
    public char IRRRHOHORHCCIOROOOIOCRROIORICC() {
        return this.ICOCOOHORRRHCIRIHIRCRHOORCCHHC;
    }

    @Generated
    public int ICOOIOCHROIRRHIHOCCCHIHICCHCHO() {
        return this.CHHCOOHIRIOCCIHRRIHCHOROOIHHHI;
    }

    @Generated
    public int CIROCIHOROHRRCHCRROOHOORHRHIRC() {
        return this.COROIHHHROOOOIRCOCHHORIHORORCH;
    }

    @Generated
    public int HICROOOCOOOICROIROOCCOIHRCIRRH() {
        return this.HHIIRCOOORROCROHCIIICRIOORHRRC;
    }

    static {
    }
}

