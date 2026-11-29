/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Record {
    @SerializedName(value="teams")
    @NotNull
    final private Set<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CHRRRRHHOOOOIHOOHOOOHRHCORRCII;
    @SerializedName(value="game_version")
    final private int RIIHORHIRHRHOHOHHIIIICICCHRRRH;
    @SerializedName(value="dimension")
    final private int dimension;
    @SerializedName(value="server")
    @Nullable
    final private String CHIHOCIIOROHCIHCRIHHROCHHCHHHO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull Set<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> set, int n, int n2, @Nullable String string) {
        super();
        this.CHRRRRHHOOOOIHOOHOOOHRHCORRCII = set;
        this.RIIHORHIRHRHOHOHHIIIICICCHRRRH = n;
        this.dimension = n2;
        this.CHIHOCIIOROHCIHCRIHHROCHHCHHHO = string;
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOIHHHIOIRCROIRIRHICHOCRHHHIH.toJson(this);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COHROOIHIIIRROOHRCOCCCCCOCCICH(String string) {
        return com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOIHHHIOIRCROIRIRHICHOCRHHHIH.fromJson(string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "teams;gameVersion;dimension;currentInternalServer", "CHRRRRHHOOOOIHOOHOOOHRHCORRCII", "RIIHORHIRHRHOHOHHIIIICICCHRRRH", "dimension", "CHIHOCIIOROHCIHCRIHHROCHHCHHHO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "teams;gameVersion;dimension;currentInternalServer", "CHRRRRHHOOOOIHOOHOOOHRHCORRCII", "RIIHORHIRHRHOHOHHIIIICICCHRRRH", "dimension", "CHIHOCIIOROHCIHCRIHHROCHHCHHHO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "teams;gameVersion;dimension;currentInternalServer", "CHRRRRHHOOOOIHOOHOOOHRHCORRCII", "RIIHORHIRHRHOHOHHIIIICICCHRRRH", "dimension", "CHIHOCIIOROHCIHCRIHHROCHHCHHHO"}, this, object);
    }

    @SerializedName(value="teams")
    @NotNull
    public Set<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OIRHHIOCIOROOOCHHRHHHROHOORIOI() {
        return this.CHRRRRHHOOOOIHOOHOOOHRHCORRCII;
    }

    @SerializedName(value="game_version")
    public int HHCRIHCRHIRIIOCOOOOCIHRIRHOORC() {
        return this.RIIHORHIRHRHOHOHHIIIICICCHRRRH;
    }

    @SerializedName(value="dimension")
    public int dimension() {
        return this.dimension;
    }

    @SerializedName(value="server")
    @Nullable
    public String CIRCHRCCIIRROHOIHCOOCOICICIOCC() {
        return this.CHIHOCIIOROHCIHCRIHHROCHHCHHHO;
    }
}

