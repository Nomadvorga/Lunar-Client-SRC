/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.HHCRICOHICCHRIORHROHRICHRCRRCH;
import java.util.Set;
import lombok.Generated;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC,
OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    final private String HIIRHIHIOCRRHRCHRICOHCRCHHORRI;
    final private Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> HIOICCOHORORHHRCHHCCHCRHCCHHOI;
    final private Set<String> RCRCOCCORIIIIIOCHCRIIOOOIHCHCO;
    final private Set<String> OHHRHRRHOROIIHHRRRIRHOOIOORHOH;
    final private boolean CIHRCCIICIOIRRIOIIRIHIRORCCIOO;

    @Override
    public String getLanguagePath() {
        return this.HIIRHIHIOCRRHRCHRICOHCRCHHORRI + ".details";
    }

    @Override
    public String getName() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("name", new Object[0]);
    }

    @Override
    public String getDescription() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("description", new Object[0]);
    }

    @Override
    public String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, Object ... objectArray) {
        return com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HIIRHIHIOCRRHRCHRICOHCRCHHORRI + ".info", string, objectArray);
    }

    @Override
    public com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICCRRORCICHHCRHROIOHOIOROHHROH(String string) {
        return HHCRICOHICCHRIORHROHRICHRCRRCH.IRICRRHHHROOHICHROHORRCOHCIRCI(com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HIIRHIHIOCRRHRCHRICOHCRCHHORRI + ".info", string, new Object[0]));
    }

    @Generated
    public String toString() {
        return "FeatureDetailsImpl(languagePath=" + this.getLanguagePath() + ", categories=" + String.valueOf(this.HIIHCIRCRCCIIIOOCICIICRCRCRCCR()) + ", aliases=" + String.valueOf(this.IRRIHHIORIOIOHCIHORHHOOOHORICI()) + ", originalAuthors=" + String.valueOf(this.OHCHOORCROIRCHCIHIRORHOROIRRCH()) + ", isVanilla=" + this.IHCHOOIORRCRCHRIORHCIRIICOOORI() + ")";
    }

    @Generated
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> set, Set<String> set2, Set<String> set3, boolean bl) {
        super();
        this.HIIRHIHIOCRRHRCHRICOHCRCHHORRI = string;
        this.HIOICCOHORORHHRCHHCCHCRHCCHHOI = set;
        this.RCRCOCCORIIIIIOCHCRIIOOOIHCHCO = set2;
        this.OHHRHRRHOROIIHHRRRIRHOOIOORHOH = set3;
        this.CIHRCCIICIOIRRIOIIRIHIRORCCIOO = bl;
    }

    @Override
    @Generated
    public Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> HIIHCIRCRCCIIIOOCICIICRCRCRCCR() {
        return this.HIOICCOHORORHHRCHHCCHCRHCCHHOI;
    }

    @Override
    @Generated
    public Set<String> IRRIHHIORIOIOHCIHORHHOOOHORICI() {
        return this.RCRCOCCORIIIIIOCHCRIIOOOIHCHCO;
    }

    @Override
    @Generated
    public Set<String> OHCHOORCROIRCHCIHIRORHOROIRRCH() {
        return this.OHHRHRRHOROIIHHRRRIRHOOIOORHOH;
    }

    @Override
    @Generated
    public boolean IHCHOOIORRCRCHRIORHCIRIICOOORI() {
        return this.CIHRCCIICIOIRRIOIIRIHIRORCCIOO;
    }
}

