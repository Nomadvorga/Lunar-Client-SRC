/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR<T> {
    final private Deque<Collection<T>> ICIRCIRHHIRHHHHCRCRIOORRCOOIRH = new ArrayDeque<Collection<T>>();
    private Collection<T> ICCCORRHICIOCOOOHCCHRIIROICRRO = new ArrayList<T>();

    public COCIOCRRHIIRIROIHICIROOIIHCHIR(int n) {
        super();
        for (int i = 0; i < n + 1; ++i) {
            this.ICIRCIRHHIRHHHHCRCRIOORRCOOIRH.add(new ArrayList());
        }
    }

    public void add(T t2) {
        this.ICIRCIRHHIRHHHHCRCRIOORRCOOIRH.getLast().add(t2);
    }

    public Collection<T> ROIICROHRRIRCHCOROOICCRIIOIIIO() {
        this.ICCCORRHICIOCOOOHCCHRIIROICRRO.clear();
        this.ICIRCIRHHIRHHHHCRCRIOORRCOOIRH.addLast(this.ICCCORRHICIOCOOOHCCHRIIROICRRO);
        this.ICCCORRHICIOCOOOHCCHRIIROICRRO = this.ICIRCIRHHIRHHHHCRCRIOORRCOOIRH.pollFirst();
        return this.ICCCORRHICIOCOOOHCCHRIIROICRRO;
    }

    public void clear() {
        this.ICIRCIRHHIRHHHHCRCRIOORRCOOIRH.forEach(Collection::clear);
        this.ICCCORRHICIOCOOOHCCHRIIROICRRO.clear();
    }
}

