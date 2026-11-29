/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import javax.annotation.Nullable;
import lombok.Generated;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    @Nullable
    private final Set<String> IHCHRORRRIICOIICRIHOOCOOOCROHR;
    @Nullable
    private final Set<String> ROIIORCHHCOHHCHIIIHOIIRRRCIICI;
    @Nullable
    private final Set<String> RHORRCHCRHIHCROICROROCOOCHHCOC;
    @Nullable
    private final String ORHCOCICRRCOHHHICOIOHHRHRHOOOI;

    public String CCHOOIIRHOIOCRHCHCRCHHIOCRHIHR(String string) {
        if (this.ORHCOCICRRCOHHHICOIOHHRHRHOOOI == null || this.ORHCOCICRRCOHHHICOIOHHRHRHOOOI.isEmpty()) {
            return "features." + string;
        }
        return this.ORHCOCICRRCOHHHICOIOHHRHRHOOOI.contains("%s") ? String.format(this.ORHCOCICRRCOHHHICOIOHHRHRHOOOI, string) : this.ORHCOCICRRCOHHHICOIOHHRHRHOOOI;
    }

    public ImmutableSet<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> IHRRIHORRHOCOIOROOCIHROHHCOIRH(Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> set) {
        if (this.ROIIORCHHCOHHCHIIIHOIIRRRCIICI != null && !this.ROIIORCHHCOHHCHIIIHOIIRRRCIICI.isEmpty()) {
            for (String string : this.ROIIORCHHCOHHCHIIIHOIIRRRCIICI) {
                com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, false);
                if (set.contains(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)) {
                    set.remove(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
                    continue;
                }
                set.add(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
            }
        }
        return ImmutableSet.copyOf(set);
    }

    public ImmutableSet<String> OICHIRCRICRRCCOCCIRIIOCOOHOHCR(@Nullable Set<String> set) {
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(set, this.IHCHRORRRIICOIICRIHOOCOOOCROHR);
    }

    public ImmutableSet<String> OCOIRIOIHHHOOIRICRIOCRORIIOROI(@Nullable Set<String> set) {
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(set, this.RHORRCHCRHIHCROICROROCOOCHHCOC);
    }

    private static <T> ImmutableSet<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable Set<T> set, @Nullable Set<T> set2) {
        if (set2 != null && !set2.isEmpty()) {
            Set<Object> set3;
            Set<Object> set4 = set3 = set == null ? Set.of() : set;
            if (set3.isEmpty()) {
                return ImmutableSet.copyOf(set2);
            }
            for (T t2 : set2) {
                if (set3.contains(t2)) {
                    set3.remove(t2);
                    continue;
                }
                set3.add(t2);
            }
            return ImmutableSet.copyOf(set3);
        }
        return set == null ? ImmutableSet.of() : ImmutableSet.copyOf(set);
    }

    @Nullable
    @Generated
    public Set<String> IRRIHHIORIOIOHCIHORHHOOOHORICI() {
        return this.IHCHRORRRIICOIICRIHOOCOOOCROHR;
    }

    @Nullable
    @Generated
    public Set<String> HIIHCIRCRCCIIIOOCICIICRCRCRCCR() {
        return this.ROIIORCHHCOHHCHIIIHOIIRRRCIICI;
    }

    @Nullable
    @Generated
    public Set<String> OHCHOORCROIRCHCIHIRORHOROIRRCH() {
        return this.RHORRCHCRHIHCROICROROCOOCHHCOC;
    }

    @Nullable
    @Generated
    public String getLanguagePath() {
        return this.ORHCOCICRRCOHHHICOIOHHRHRHOOOI;
    }

    @Generated
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@Nullable Set<String> set, @Nullable Set<String> set2, @Nullable Set<String> set3, @Nullable String string) {
        super();
        this.IHCHRORRRIICOIICRIHOOCOOOCROHR = set;
        this.ROIIORCHHCOHHCHIIIHOIIRRRCIICI = set2;
        this.RHORRCHCRHIHCROICROROCOOCHHCOC = set3;
        this.ORHCOCICRRCOHHHICOIOHHRHRHOOOI = string;
    }
}

