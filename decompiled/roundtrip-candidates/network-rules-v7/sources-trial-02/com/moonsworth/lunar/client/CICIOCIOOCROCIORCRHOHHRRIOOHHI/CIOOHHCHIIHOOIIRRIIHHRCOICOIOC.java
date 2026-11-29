/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI;

import com.google.common.base.Predicate;
import com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import lombok.Generated;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COHIHRHROOCCHCORCHOOCRCIICHRRH() {
        try {
            final Predicate<String> predicate = LazyBlocklist.IIRCOOOCICHIICCIROHCCRCHORICRC();
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(){
    
                @Override
                public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
                    String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCRROHRIORRIHCOOCRHORHCHIIRIIR();
                    String string2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIOCIIORIIIRHCRHHORHOCHCHHICIC();
                    return !predicate.apply(string) && !predicate.apply(string2);
                }
    
                @Override
                public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
                    String string = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getHost();
                    return !predicate.apply(string);
                }
            };
        } catch (Throwable throwable) {
            throw throwable;
        }
    }

    public static class LazyBlocklist {
        static private Class<?> HHHROOROHRCRHOIHRHHOHHOCHOIOIR;
        static private Constructor<?> HHOIHHHCHIICCHRRHHHICCIROIICRH;
        static private final AtomicReference<Object> CIRHIHHRRHOICOOCHRHIRCOHCCOOHI;

        public LazyBlocklist() {
            super();
        }

        private static Predicate<String> OHRCOCICCCIHCOHRHHHRRHHRHIIICH() {
            try {
                Predicate<String> predicate = string -> false;
                if (HHOIHHHCHIICCHRRHHHICCIROIICRH == null) {
                    return predicate;
                }
                try {
                    URLConnection uRLConnection = new URL("https://sessionserver.mojang.com/blockedservers").openConnection();
                    try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), StandardCharsets.ISO_8859_1));){
                        Collection collection = bufferedReader.lines().collect(Collectors.toSet());
                        predicate = (Predicate)HHOIHHHCHIICCHRRHHHICCIROIICRH.newInstance(collection);
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                    }
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
                return predicate;
            } catch (Throwable throwable) {
                throw throwable;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Generated
        public static Predicate<String> IIRCOOOCICHIICCIROHCCRCHORICRC() {
            Object atomicReference = CIRHIHHRRHOICOOCHRHIRCOHCCOOHI.get();
            if (atomicReference == null) {
                synchronized (CIRHIHHRRHOICOOCHRHIRCOHCCOOHI) {
                    atomicReference = CIRHIHHRRHOICOOCHRHIRCOHCCOOHI.get();
                    if (atomicReference == null) {
                        Predicate<String> predicate = LazyBlocklist.OHRCOCICCCIHCOHRHHHRRHHRHIIICH();
                        atomicReference = predicate == null ? CIRHIHHRRHOICOOCHRHIRCOHCCOOHI : predicate;
                        CIRHIHHRRHOICOOCHRHIRCOHCCOOHI.set(atomicReference);
                    }
                }
            }
            return (Predicate)(atomicReference == CIRHIHHRRHOICOOCHRHIRCOHCCOOHI ? null : atomicReference);
        }

        static {
            CIRHIHHRRHOICOOCHRHIRCOHCCOOHI = new AtomicReference();
            try {
                HHHROOROHRCRHOIHRHHOHHOCHOIOIR = Class.forName("com.mojang.patchy.BlockedServers");
                HHOIHHHCHIICCHRRHHHICCIROIICRH = HHHROOROHRCRHOIHRHHOHHOCHOIOIR.getConstructor(Collection.class);
            }
            catch (ClassNotFoundException | NoSuchMethodException reflectiveOperationException) {
                System.err.println("Failed to find BlockList using Reflection");
                reflectiveOperationException.printStackTrace();
            }
        }
    }
}

