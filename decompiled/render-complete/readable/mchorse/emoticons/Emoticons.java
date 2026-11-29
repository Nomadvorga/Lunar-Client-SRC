/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons;

import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import mchorse.emoticons.ClientProxy;
import mchorse.emoticons.common.emotes.Emotes;

public final class Emoticons {
    public Emoticons() {
        super();
    }

    public static void register() {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICRICRHCRCCOHROHIHCHHIOIOIOHC.submit(() -> {
            Emotes.register();
            new ClientProxy().init();
        });
    }
}

