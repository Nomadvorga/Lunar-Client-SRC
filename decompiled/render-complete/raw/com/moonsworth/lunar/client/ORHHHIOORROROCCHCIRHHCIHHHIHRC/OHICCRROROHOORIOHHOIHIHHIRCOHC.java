/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface OHICCRROROHOORIOHHOIHIHHIRCOHC<T> {
    public void onChange(@NotNull CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, @Nullable T var2, @Nullable T var3);

    default public void invoke(@NotNull CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, @Nullable Object object, @Nullable Object object2) {
        this.onChange(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, object, object2);
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        TRAIT_REMOVED,
        TRAIT_REMOVED_CONDITIONALLY,
        TRAIT_SET;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

