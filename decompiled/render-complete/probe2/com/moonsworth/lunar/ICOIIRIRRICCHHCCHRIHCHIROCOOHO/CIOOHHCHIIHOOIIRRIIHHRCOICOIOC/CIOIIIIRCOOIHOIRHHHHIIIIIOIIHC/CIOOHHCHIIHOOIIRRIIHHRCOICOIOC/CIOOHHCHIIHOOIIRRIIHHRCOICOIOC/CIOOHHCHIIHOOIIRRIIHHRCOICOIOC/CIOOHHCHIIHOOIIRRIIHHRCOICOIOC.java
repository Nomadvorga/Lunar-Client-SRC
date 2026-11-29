/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import org.yaml.snakeyaml.error.Mark;

@Deprecated
public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    protected final Mark RIIHCORCOIIROHOCHOOCIHCHOOHRIH;

    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Mark mark) {
        super();
        this.RIIHCORCOIIROHOCHOOCIHCHOOHRIH = mark;
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Mark mark) {
        return mark == null ? null : new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(mark);
    }

    public String getName() {
        return this.RIIHCORCOIIROHOCHOOCIHCHOOHRIH.getName();
    }

    public String get_snippet() {
        return this.RIIHCORCOIIROHOCHOOCIHCHOOHRIH.get_snippet();
    }

    public String get_snippet(int n, int n2) {
        return this.RIIHCORCOIIROHOCHOOCIHCHOOHRIH.get_snippet(n, n2);
    }

    public int getColumn() {
        return this.RIIHCORCOIIROHOCHOOCIHCHOOHRIH.getColumn();
    }

    public int getLine() {
        return this.RIIHCORCOIIROHOCHOOCIHCHOOHRIH.getLine();
    }

    public int getIndex() {
        return this.RIIHCORCOIIROHOCHOOCIHCHOOHRIH.getIndex();
    }
}

