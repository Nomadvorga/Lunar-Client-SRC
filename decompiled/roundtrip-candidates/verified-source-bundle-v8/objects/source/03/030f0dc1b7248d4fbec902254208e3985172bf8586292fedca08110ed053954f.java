/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.util.function.Function;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    ZLIB("zlib", false),
    ZSTD("zstd", true),
    LZ4("lz4", true),
    DYNAMIC("dynamic", true, n -> n >= OHICCRROROHOORIOHHOIHIHHIRCOHC.CHHHORORIRICHOOCIICHOROIHCHHIR ? ZSTD : LZ4);

    private final String name;
    private final boolean storesUncompressedSize;
    private final Function<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> dynamicCompressor;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, boolean bl) {
        this.name = string2;
        this.storesUncompressedSize = bl;
        this.dynamicCompressor = n -> this;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public boolean isStoresUncompressedSize() {
        return this.storesUncompressedSize;
    }

    @Generated
    public Function<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> getDynamicCompressor() {
        return this.dynamicCompressor;
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, boolean bl, Function<Integer, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> function) {
        this.name = string2;
        this.storesUncompressedSize = bl;
        this.dynamicCompressor = function;
    }

    static {
    }
}

