/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final String scheme;
    private Supplier<String> RCROOCHOCIRIRHCOHOCORRHCRCHIOI;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string) {
        super();
        this.scheme = string;
    }

    public String HCCROCCCIOOCIORICICOICCCCIIIOI() {
        return this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI.get();
    }

    public void IHRRIHORRHOCOIOROOCIHROHHCOIRH(String string) {
        this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI = () -> string;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Supplier<String> supplier) {
        this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI = supplier;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list, Map<String, String> map, Map<String, String> map2, String string, String string2, URI uRI) {
        String string3 = Optional.ofNullable(this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI).map(Supplier::get).orElse(null);
        if (string3 == null) {
            return;
        }
        map.put("Authorization", (String)(this.scheme != null ? CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(this.scheme) + " " : "") + string3);
    }

    private static String OICHIRCRICRRCCOCCIRIIOCOOHOHCR(String string) {
        return "bearer".equalsIgnoreCase(string) ? "Bearer" : string;
    }
}

