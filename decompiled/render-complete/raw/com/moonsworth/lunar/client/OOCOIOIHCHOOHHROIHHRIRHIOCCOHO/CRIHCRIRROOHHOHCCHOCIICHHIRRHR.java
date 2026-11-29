/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.Proxy;
import java.util.UUID;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    private static final Constructor<YggdrasilAuthenticationService> OHRRRHHHHOCCOHHHCORHROROHCROHI;

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
    }

    public static YggdrasilAuthenticationService OHROHHCOOOHRHHOHIRIRCHHHHHHHHH() {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 19) {
            return new YggdrasilAuthenticationService(Proxy.NO_PROXY);
        }
        try {
            return OHRRRHHHHOCCOHHHCORHROROHCROHI.newInstance(Proxy.NO_PROXY, UUID.randomUUID().toString());
        }
        catch (IllegalAccessException | InstantiationException | InvocationTargetException reflectiveOperationException) {
            throw new RuntimeException("Failed to create profile repository through reflection.", reflectiveOperationException);
        }
    }

    static {
        try {
            OHRRRHHHHOCCOHHHCORHROROHCROHI = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 19 ? null : YggdrasilAuthenticationService.class.getDeclaredConstructor(Proxy.class, String.class);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            throw new RuntimeException(noSuchMethodException);
        }
    }
}

