/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.collect.Sets
 */
package com.moonsworth.lunar.client.util;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.collect.Sets;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class RRHICHRIRRRCORIIIOICHIOIROCCRO<K, V>
extends Thread {
    private final static Object HHHCICOCORCORIORIRHOCCIHOCCCRR = new Object();
    private final static Object OIOHIHRIHRRRCHCOCIICCIIOCIOOIO = new Object();
    private final static Object RRCICRRIOIRCIHIOOCIHORIRCRHIHC = new Object();
    private final Set<K> IIOCRHCCIROIIOICRICRRICCCRRORO = Sets.newConcurrentHashSet();
    private final Deque<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K>> IHRIOHRCRIHCCIHROHOROOCRRCRRCC = new ArrayDeque<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K>>();
    private final Map<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K>> CCRHROCOHCICHHROCIIOCIHCHROORO = new HashMap<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K>>();
    @Nullable
    private final ExecutorService executorService;
    private final long IRHCIHICRIRRORIOHHHRRRRHOIOROI;
    private final int CRCOHHHCROCRCRHCRHHRHRRROIRIOH;
    private final Cache<K, Object> RCCIOIRHOORCCCOORIOICCCOHCIIIC;
    @Nullable
    private Cache<K, Object> OICCCIHOCOOHCROCOIRIHHRORIRIOI;

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(@Nullable ExecutorService executorService, long l, int n, @NotNull CacheBuilder cacheBuilder) {
        super();
        this.executorService = executorService;
        this.IRHCIHICRIRRORIOHHHRRRRHOIOROI = l;
        this.CRCOHHHCROCRCRHCRHHRHRRROIRIOH = n;
        this.RCCIOIRHOORCCCOORIOICCCOHCIIIC = cacheBuilder.build();
    }

    public abstract V IRIRRICCOHORHCCCIIOHOOCOIIROHI(K var1);

    @Override
    public synchronized void start() {
        super.start();
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"Starting fetch thread %s", this.getName());
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO<K, V> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, TimeUnit timeUnit) {
        this.OICCCIHOCOOHCROCOIRIHHRORIRIOI = CacheBuilder.newBuilder().expireAfterWrite((long)n, timeUnit).build();
        return this;
    }

    public V get(K k) {
        if (k == null) {
            return null;
        }
        Object object = this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.getIfPresent(k);
        if (object == OIOHIHRIHRRRCHCOCIICCIIOCIOOIO) {
            return null;
        }
        if (object == null || object == HHHCICOCORCORIORIRHOCCIHOCCCRR) {
            if (this.OICCCIHOCOOHCROCOIRIHHRORIRIOI != null) {
                this.OICCCIHOCOOHCROCOIRIHHRORIRIOI.put(k, RRCICRRIOIRCIHIOOCIHORIRCRHIHC);
            }
            this.IIOCRHCCIROIIOICRICRRICCCRRORO.add(k);
            return null;
        }
        return (V)object;
    }

    public List<V> CHRHRRCIOCRHOIOOIRCCOOCOICRRIR() {
        return this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.asMap().values().stream().filter(object -> object != HHHCICOCORCORIORIRHOCCIHOCCCRR && object != OIOHIHRIHRRRCHCOCIICCIIOCIOOIO && object != null).map(object -> object).toList();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (true) {
            boolean bl = false;
            try {
                RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = this;
                synchronized (rRHICHRIRRRCORIIIOICHIOIROCCRO) {
                    this.OHOHIRHIHHHHIORHHIOCIHRHCHHIIH();
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.IHRIOHRCRIHCCIHROHOROOCRRCRRCC.poll();
                    if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null && (this.OICCCIHOCOOHCROCOIRIHHRORIRIOI == null || this.OICCCIHOCOOHCROCOIRIHHRORIRIOI.getIfPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCOORRRCCCICHICIRHCCHICOIICRI) != null)) {
                        bl = true;
                        if (this.executorService == null) {
                            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                        } else {
                            this.executorService.execute(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
                        }
                    }
                }
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Fatal fetch thread exception %s", this.getName());
            }
            try {
                long l = bl ? Math.max(1L, this.IRHCIHICRIRRORIOHHHRRRRHOIOROI) : 10L;
                Thread.sleep(l);
            }
            catch (InterruptedException interruptedException) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Fetch thread %s interrupt %s", this.getName(), interruptedException);
                return;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO;
        Object k = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCOORRRCCCICHICIRHCCHICOIICRI;
        boolean bl = false;
        try {
            if (this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.getIfPresent(k) != HHHCICOCORCORIORIRHOCCIHOCCCRR) {
                return;
            }
            V v = this.IRIRRICCOHORHCCCIIOHOOCOIIROHI(k);
            bl = true;
            rRHICHRIRRRCORIIIOICHIOIROCCRO = this;
            synchronized (rRHICHRIRRRCORIIIOICHIOIROCCRO) {
                if (this.CCRHROCOHCICHHROCIIOCIHCHROORO.get(k) == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                    this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.put(k, v == null ? OIOHIHRIHRRRCHCOCIICCIIOCIOOIO : v);
                }
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, "Fetch thread task %s %s", this.getName(), k);
        }
        boolean bl2 = !bl && ++cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCCOROCIHCOROOHCHIHICOHHOHIIOO < this.CRCOHHHCROCRCRHCRHHRHRRROIRIOH;
        rRHICHRIRRRCORIIIOICHIOIROCCRO = this;
        synchronized (rRHICHRIRRRCORIIIOICHIOIROCCRO) {
            if (this.CCRHROCOHCICHHROCIIOCIHCHROORO.get(k) == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                if (bl2) {
                    this.IHRIOHRCRIHCCIHROHOROOCRRCRRCC.addFirst(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                } else {
                    this.CCRHROCOHCICHHROCIIOCIHCHROORO.remove(k);
                    if (!bl && this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.getIfPresent(k) == HHHCICOCORCORIORIRHOCCIHOCCCRR) {
                        this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.put(k, OIOHIHRIHRRRCHCOCIICCIIOCIOOIO);
                    }
                }
            }
        }
    }

    private void OHOHIRHIHHHHIORHHIOCIHRHCHHIIH() {
        if (this.IIOCRHCCIROIIOICRICRRICCCRRORO.isEmpty()) {
            return;
        }
        Iterator<K> iterator = this.IIOCRHCCIROIIOICRICRRICCCRRORO.iterator();
        while (iterator.hasNext()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            K k = iterator.next();
            iterator.remove();
            Object object = this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.getIfPresent(k);
            if (object == null) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K>(k);
                this.IHRIOHRCRIHCCIHROHOROOCRRCRRCC.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                this.CCRHROCOHCICHHROCIIOCIHCHROORO.put(k, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.put(k, HHHCICOCORCORIORIRHOCCIHOCCCRR);
                continue;
            }
            if (object != HHHCICOCORCORIORIRHOCCIHOCCCRR || (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.CCRHROCOHCICHHROCIIOCIHCHROORO.get(k)) == null || !this.IHRIOHRCRIHCCIHROHOROOCRRCRRCC.remove(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) continue;
            this.IHRIOHRCRIHCCIHROHOROOCRRCRRCC.addFirst(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    public synchronized void invalidateAll() {
        this.IHCCICRIOCICHOROIHIOHCROCHRIOO();
        this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.invalidateAll();
        if (this.OICCCIHOCOOHCROCOIRIHHRORIRIOI != null) {
            this.OICCCIHOCOOHCROCOIRIHHRORIRIOI.invalidateAll();
        }
    }

    public synchronized void IHCCICRIOCICHOROIHIOHCROCHRIOO() {
        if (this.CCRHROCOHCICHHROCIIOCIHCHROORO.isEmpty()) {
            return;
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("[" + this.getName() + "] Clearing tasks, keyToTask=%s taskQueue=%s keysToProcess=%s cache=%s]"), this.CCRHROCOHCICHHROCIIOCIHCHROORO.size(), this.IHRIOHRCRIHCCIHROHOROOCRRCRRCC.size(), this.IIOCRHCCIROIIOICRICRRICCCRRORO.size(), this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.size());
        Iterator<Map.Entry<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K>>> iterator = this.CCRHROCOHCICHHROCIIOCIHCHROORO.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<K, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K>> entry = iterator.next();
            iterator.remove();
            K k = entry.getKey();
            this.IIOCRHCCIROIIOICRICRRICCCRRORO.remove(k);
            Object object = this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.getIfPresent(k);
            if (object == HHHCICOCORCORIORIRHOCCIHOCCCRR) {
                this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.invalidate(k);
            }
            if (this.OICCCIHOCOOHCROCOIRIHHRORIRIOI != null) {
                this.OICCCIHOCOOHCROCOIRIHHRORIRIOI.invalidate(k);
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = entry.getValue();
            this.IHRIOHRCRIHCCIHROHOROOCRRCRRCC.remove(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    public String getInfo() {
        Collection collection = this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.asMap().values();
        return String.format("keysToProcess=%d, taskQueue=%d, keyToTask=%d, executor=%b, waitTime=%d, retries=%d, cache=%d, expiryCache=%s, nullMarkers=%d, processingMarkers=%d", this.IIOCRHCCIROIIOICRICRRICCCRRORO.size(), this.IHRIOHRCRIHCCIHROHOROOCRRCRRCC.size(), this.CCRHROCOHCICHHROCIIOCIHCHROORO.size(), this.executorService != null, this.IRHCIHICRIRRORIOHHHRRRRHOIOROI, this.CRCOHHHCROCRCRHCRHHRHRRROIRIOH, this.RCCIOIRHOORCCCOORIOICCCOHCIIIC.size(), this.OICCCIHOCOOHCROCOIRIHHRORIRIOI == null ? "N/A" : String.valueOf(this.OICCCIHOCOOHCROCOIRIHHRORIRIOI.size()), (int)collection.stream().filter(object -> object == OIOHIHRIHRRRCHCOCIICCIIOCIOOIO).count(), (int)collection.stream().filter(object -> object == HHHCICOCORCORIORIRHOCCIHOCCCRR).count());
    }

    static {
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K> {
        private final K COCOORRRCCCICHICIRHCCHICOIICRI;
        private volatile int CCCOROCIHCOROOHCHIHICOHHOHIIOO = 0;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(K k) {
            super();
            this.COCOORRRCCCICHICIRHCCHICOIICRI = k;
        }
    }
}

