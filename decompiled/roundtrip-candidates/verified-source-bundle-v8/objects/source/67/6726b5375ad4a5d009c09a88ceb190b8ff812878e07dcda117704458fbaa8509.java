/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.moonsworth.lunar.client.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import lombok.Generated;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static final Map<Class<? extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RHHCOOOCOIRRRICIOROOHOOOCCCHII = new ConcurrentHashMap<Class<? extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        Class<?> clazz = null;
        for (Class<?> clazz2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getClass().getInterfaces()) {
            if (!CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class.isAssignableFrom(clazz2)) continue;
            clazz = clazz2;
        }
        if (clazz == null) {
            throw new RuntimeException("Unable to find ExternalLink interface for class: " + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getClass().getName());
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("[Ichor/External Link]", (Object)"Registering external class %s as %s.", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getClass().getName(), clazz.getName());
        RHHCOOOCOIRRRICIOROOHOOOCCCHII.put(clazz, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public static <T extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> Optional<T> ROHRORIOICHORHHHCRCIIRRHCCCOIR(Class<T> clazz) {
        return Optional.ofNullable(RHHCOOOCOIRRRICIOROOHOOOCCCHII.get(clazz));
    }

    public static <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<? extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> clazz, Supplier<T> supplier, Supplier<T> supplier2) {
        return RHHCOOOCOIRRRICIOROOHOOOCCCHII.containsKey(clazz) ? supplier.get() : supplier2.get();
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

