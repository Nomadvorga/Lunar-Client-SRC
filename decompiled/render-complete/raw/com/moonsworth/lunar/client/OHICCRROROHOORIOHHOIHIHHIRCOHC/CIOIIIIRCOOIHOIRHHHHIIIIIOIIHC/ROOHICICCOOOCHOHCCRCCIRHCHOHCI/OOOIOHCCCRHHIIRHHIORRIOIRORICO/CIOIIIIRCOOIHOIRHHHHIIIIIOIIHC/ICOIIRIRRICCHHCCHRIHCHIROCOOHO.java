/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import java.util.ArrayDeque;
import java.util.Deque;
import lombok.Generated;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    private final int RRHHRHHCOOOICRRRHIIIOIHRRRORHH = 1000;
    private final Deque<Object[]> queue = new ArrayDeque<Object[]>(1000);
    private boolean RHICORCIOCOROCCICHRIRIIHHIROHO;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object ... objectArray) {
        if (this.RHICORCIOCOROCCICHRIRIIHHIROHO) {
            return;
        }
        while (this.queue.size() >= 1000) {
            this.queue.removeLast();
        }
        this.queue.push(objectArray);
    }

    public Object[] ORHCOCORHOCCHHICRHCOCCRIOHHCHC() {
        return this.queue.pop();
    }

    public void clear() {
        this.queue.clear();
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Generated
    public void ICRHHCCCCORROROOCRCIROCCRHHCCR(boolean bl) {
        this.RHICORCIOCOROCCICHRIRIIHHIROHO = bl;
    }
}

