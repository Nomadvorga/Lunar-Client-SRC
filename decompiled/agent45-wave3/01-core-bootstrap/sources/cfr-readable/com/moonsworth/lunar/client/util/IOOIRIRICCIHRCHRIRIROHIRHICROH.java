/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import lombok.Generated;

public final class IOOIRIRICCIHRCHRIRIROHIRHICROH {
    private final static ScheduledExecutorService CCCHROHROCCHRCROIOCIROCOCOOIIC = IOOIRIRICCIHRCHRIRIROHIRHICROH.IOIOICICIOHIHOIHRIHICCORHOIOCC();
    private final static ThreadPoolExecutor HIIIHOIORCRHCIHCROCRIHHIHRIOIH = IOOIRIRICCIHRCHRIRIROHIRHICROH.COCIRCOHCRCOIOHOOHRICOIIOICRRO();
    private final static Executor OROHORRRRHHCHCCCHICOOORHRRRRRR = runnable -> {};
    private final static Executor ROROCCCHRROOIIHHROOIRIICHCOICI = Runnable::run;
    private final static Queue<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OCHCOHOICROOCIRCCHOHIHOIHHOORO = new ConcurrentLinkedDeque<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();

    private static ScheduledExecutorService IOIOICICIOHIHOIHRIHICCORHOIOCC() {
        ThreadFactory threadFactory = new ThreadFactoryBuilder().setNameFormat("lunar-background-scheduler-task-%d").build();
        return new ScheduledThreadPoolExecutor(4, threadFactory);
    }

    private static ThreadPoolExecutor COCIRCOHCRCOIOHOOHRICOIIOICRRO() {
        ThreadFactory threadFactory = new ThreadFactoryBuilder().setNameFormat("lunar-background-task-%d").build();
        return new ThreadPoolExecutor(4, IOOIRIRICCIHRCHRIRIROHIRHICROH.HICOHOOHHOCICHIRROIROIROOICRRC(4), 5L, TimeUnit.MINUTES, new LinkedBlockingQueue<Runnable>(), threadFactory);
    }

    private static int HICOHOOHHOCICHIRROIROIROOICRRC(int n) {
        int n2 = Runtime.getRuntime().availableProcessors();
        return Math.max(n, n2 / 2);
    }

    public static void tick() {
        Iterator iterator = OCHCOHOICROOCIRCCHOHIHOIHHOORO.iterator();
        while (iterator.hasNext()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)iterator.next();
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCRORRCIRIOHIORIIIHHCCOORROR.isCancelled()) {
                iterator.remove();
                continue;
            }
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.counter <= 0) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROOHHHRCHOHCORCROCCRCRHOIRCHRH.run();
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.counter = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICRCOICIOIRHHRCICOIHCIOHHICRCI;
            }
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.counter <= 0) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCRORRCIRIOHIORIIIHHCCOORROR.complete(null);
                iterator.remove();
                continue;
            }
            --cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.counter;
        }
    }

    public static void shutdown() {
        CCCHROHROCCHRCROIOCIROCOCOOIIC.shutdown();
        if (!CCCHROHROCCHRCROIOCIROCOCOOIIC.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Took longer than 100ms to shut down background scheduler!", new Object[0]);
        }
        HIIIHOIORCRHCIHCROCRIHHIHRIOIH.shutdown();
        if (!HIIIHOIORCRHCIHCROCRIHHIHRIOIH.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Took longer than 100ms to shut down background executor!", new Object[0]);
        }
    }

    public static void ORHHHIOORROROCCHCIRHHCIHHHIHRC(Runnable runnable) {
        HIIIHOIORCRHCIHCROCRIHHIHRIOIH.execute(runnable);
    }

    public static ScheduledExecutorService HRCICHRCOCCRCOIHIHHCRHRRIOCRHH() {
        return CCCHROHROCCHRCROIOCIROCOCOOIIC;
    }

    public static ThreadPoolExecutor COIRRRROHOIIRRIRCCRHIOIOCOHIHR() {
        return HIIIHOIORCRHCIHCROCRIHHIHRIOIH;
    }

    public static void COCRHOOHOCCIIRORRHHCRCHOHHCHCI(Runnable runnable) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(runnable);
    }

    public static Executor OHIHHHHHHCHIOHCRHIIICORHHICOOI() {
        return IOOIRIRICCIHRCHRIRIROHIRHICROH::COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
    }

    public static Executor OIHRCRHROHCOHOHHRIOIHOCIOOCRIC(int n) {
        return runnable -> IOOIRIRICCIHRCHRIRIROHIRHICROH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(runnable, n);
    }

    public static Executor HRIIOROOCHRHROOIRCRCIICCHROHHH() {
        return OROHORRRRHHCHCCCHICOOORHRRRRRR;
    }

    public static Executor directExecutor() {
        return ROROCCCHRROOIIHHROOIRIICHCOICI;
    }

    public static Future<Void> HRIOHIIRHHRHHCRORHHIIIICCRRICC(Runnable runnable) {
        return IOOIRIRICCIHRCHRIRIROHIRHICROH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(runnable, 0);
    }

    public static Future<Void> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Runnable runnable, int n) {
        return IOOIRIRICCIHRCHRIRIROHIRHICROH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(runnable, n, 0);
    }

    public static Future<Void> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Runnable runnable, int n, int n2) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(runnable, n, n2);
        OCHCOHOICROOCIRCCHOHIHOIHHOORO.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHCRORRCIRIOHIORIIIHHCCOORROR;
    }

    public static boolean HHOROIOROHOCRHCRCCCHORRCIORIRI(Runnable runnable) {
        if (!OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().OIHRCRHROHCOHOHHRIOIHOCIOOCRIC()) {
            IOOIRIRICCIHRCHRIRIROHIRHICROH.OHIHHHHHHCHIOHCRHIIICORHHICOOI().execute(runnable);
            return false;
        }
        return true;
    }

    @Generated
    private IOOIRIRICCIHRCHRIRIROHIRHICROH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final CompletableFuture<Void> OCHCRORRCIRIOHIORIIIHHCCOORROR = new CompletableFuture();
        private final Runnable ROOHHHRCHOHCORCROCCRCRHOIRCHRH;
        private final int ICRCOICIOIRHHRCICOIHCIOHHICRCI;
        private int counter;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Runnable runnable, int n, int n2) {
            super();
            this.ROOHHHRCHOHCORCROCCRCRHOIRCHRH = runnable;
            this.ICRCOICIOIRHHRCICOIHCIOHHICRCI = n2;
            this.counter = n;
        }
    }
}

