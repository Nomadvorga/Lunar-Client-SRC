/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import com.google.protobuf.RpcCallback;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.function.Consumer;

public class HCCROCCCIOOCIORICICOICCCCIIIOI {
    public HCCROCCCIOOCIORICICOICCCCIIIOI() {
        super();
    }

    public static <T> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(T t2, Consumer<T> consumer) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
            try {
                consumer.accept(t2);
            }
            catch (Exception exception) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "PacketUtil");
            }
        });
    }

    public static <T> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T t2, RpcCallback<T> rpcCallback) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
            try {
                rpcCallback.run(t2);
            }
            catch (Exception exception) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "PacketUtil");
            }
        });
    }
}

