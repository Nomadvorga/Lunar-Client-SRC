/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 *  com.google.common.util.concurrent.UncheckedExecutionException
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CROHIIIHCIROOIIIRHORHOIIHOICHO;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CROHIIIHCIROOIIIRHORHOIIHOICHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public abstract class ICOIIRIRRICCHHCCHRIHCHIROCOOHO<F, T> {
    private final LoadingCache<F, T> OOOHIOIOIHHIIHHOCHRCRIHOIOHCHI = CacheBuilder.newBuilder().maximumSize(2500L).expireAfterAccess(5L, TimeUnit.MINUTES).build(new CacheLoader<F, T>(){

        @NotNull
        public T load(@NotNull F f) {
            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.this.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(f);
        }
    });

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    protected abstract HRIIORRRCCIIHRRIOHOHHIHROCIOHI COCICIOHOOIIHHHIRCHORHIIHOHRIR(F var1);

    protected abstract T OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1);

    private T OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(F f) {
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = this.COCICIOHOOIIHHHIRCHORHIIHOHRIR(f);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().OCORHOICRHHIIHIIRIIHHRIIORHHCH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hRIIORRRCCIIHRRIOHOHHIHROCIOHI::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(hRIIORRRCCIIHRRIOHOHHIHROCIOHI);
    }

    public T HHHIHHHCCHIORIOORIHOICHOORCOOR(F f) {
        try {
            return (T)this.OOOHIOIOIHHIIHHOCHRCRIHOIOHCHI.get(f);
        }
        catch (UncheckedExecutionException | ExecutionException throwable) {
            throw new IllegalStateException(throwable);
        }
    }

    public void invalidateAll() {
        this.OOOHIOIOIHHIIHHOCHRCRIHOIOHCHI.invalidateAll();
    }
}

