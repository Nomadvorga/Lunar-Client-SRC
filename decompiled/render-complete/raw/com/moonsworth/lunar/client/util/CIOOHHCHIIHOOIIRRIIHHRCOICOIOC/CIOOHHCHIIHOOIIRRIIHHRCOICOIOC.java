/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> {
    public static final ExecutorService ICCOOORCCOIRRHHOROHOCIRRHOHOHR = Executors.newFixedThreadPool(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CROCOHRHHCRIROHRIOORRCOIHICRRO());

    private static int CROCOHRHHCRIROHRIOORRCOIHICRRO() {
        int n = Runtime.getRuntime().availableProcessors();
        if (n >= 16) {
            return 6;
        }
        if (n >= 8) {
            return 4;
        }
        return n <= 4 ? 2 : 3;
    }

    public void IRCHIHOOCHHRCORCIHIOIOROOHOOIC(boolean var1);

    public boolean CICROCHOCHICCHRHHCHOHHHROHIRIR();

    public T get();

    public Optional<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ROHRORIOICHORHHHCRCIIRRHCCCOIR var1);

    public void HCHOIHIRCROIOHHRHIOIOIOORRRIRC(Consumer<T> var1);

    public void HHRORCOIORCORROCIRORIIOROOCOHC(Consumer<T> var1);

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1, ROHRORIOICHORHHHCRCIIRRHCCCOIR var2);

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR RIRHHRIOCOCROIORRCRHCOCHHICHRH();

    static {
    }
}

