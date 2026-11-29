/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.annotations.SerializedName;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.jetbrains.annotations.Nullable;

public final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends Record {
    @SerializedName(value="value")
    @Nullable
    private final String ORHCHROIORHRRCICRIHROCCOIIOIIC;
    public static final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC ORRHHHIICRCCHIIRCCROIROIOCRCIH = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(null);

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@Nullable String string) {
        super();
        this.ORHCHROIORHRRCICRIHROCCOIIOIIC = string;
    }

    public String OOIRCCIIOCCHHRIICOOIIIOHIHCRIH(String string) {
        return this.isEmpty() ? string : this.ORHCHROIORHRRCICRIHROCCOIIOIIC;
    }

    public boolean isEmpty() {
        return this == ORRHHHIICRCCHIIRCCROIROIOCRCIH || this.value() == null;
    }

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OOCIHOHHCOOOOHCHIIIIRCCOIIRCOR() {
        return ORRHHHIICRCCHIIRCCROIROIOCRCIH;
    }

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IHRHRICROCIOROHHHOHIIOIIRIRCRI(@Nullable String string) {
        return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "value", "ORHCHROIORHRRCICRIHROCCOIIOIIC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "value", "ORHCHROIORHRRCICRIHROCCOIIOIIC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "value", "ORHCHROIORHRRCICRIHROCCOIIOIIC"}, this, object);
    }

    @SerializedName(value="value")
    @Nullable
    public String value() {
        return this.ORHCHROIORHRRCICRIHROCCOIIOIIC;
    }

    static {
    }
}

