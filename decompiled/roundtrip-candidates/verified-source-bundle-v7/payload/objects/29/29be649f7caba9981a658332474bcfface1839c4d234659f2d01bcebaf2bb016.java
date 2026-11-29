/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.Set;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    @Nullable
    final private Supplier<String> HRIHROHRRHHORCICRIICORRHOHOCCH;
    @Nullable
    final private Supplier<String> OCIOIROOORHOORRIIRCOCOHIICOIOI;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> set, Set<String> set2, Set<String> set3, boolean bl, @Nullable Supplier<String> supplier, @Nullable Supplier<String> supplier2) {
        super(string, set, set2, set3, bl);
        this.HRIHROHRRHHORCICRIICORRHOHOCCH = supplier;
        this.OCIOIROOORHOORRIIRCOCOHIICOIOI = supplier2;
    }

    @Override
    public String getName() {
        return this.HRIHROHRRHHORCICRIICORRHOHOCCH != null ? this.HRIHROHRRHHORCICRIICORRHOHOCCH.get() : super.getName();
    }

    @Override
    public String getDescription() {
        return this.OCIOIROOORHOORRIIRCOCOHIICOIOI != null ? this.OCIOIROOORHOORRIIRCOCOHIICOIOI.get() : super.getDescription();
    }
}

