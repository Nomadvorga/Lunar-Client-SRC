/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import java.util.concurrent.ConcurrentHashMap;

public final class OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends ConcurrentHashMap<String, String> {
    private static final long ROICROROORROHIROCHHOIIICOROROR = 1L;
    private static final int IOOROHHRHIHRCCOICHCICIOOHHRIHI = 180;
    public static final OOOIOHCCCRHHIIRHHIORRIOIRORICO RIROICHOOOIRHROOIHOHHROOHHHOCR = new OOOIOHCCCRHHIIRHHIORRIOIRORICO();
    private final Object IRHCORIICOOIOOHOIHCIIORIHORCCR = new Object();

    private OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super(180, 0.8f, 4);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String CCOHRCIOHCCRHCHHCCICCICHIIIOOI(String string) {
        String string2 = (String)this.get(string);
        if (string2 != null) {
            return string2;
        }
        if (this.size() >= 180) {
            Object object = this.IRHCORIICOOIOOHOIHCIIORIHORCCR;
            synchronized (object) {
                if (this.size() >= 180) {
                    this.clear();
                }
            }
        }
        string2 = string.intern();
        this.put(string2, string2);
        return string2;
    }

    static {
    }
}

