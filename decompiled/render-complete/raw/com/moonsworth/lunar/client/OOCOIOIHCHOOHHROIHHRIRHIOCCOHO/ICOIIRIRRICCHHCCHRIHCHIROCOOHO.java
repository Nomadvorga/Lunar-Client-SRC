/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonObject;
import com.lunarclient.websocket.protocol.v1.WebSocketRichClosePush;
import com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.Optional;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    private static final long ICIIHRIOIHRIOOOCHOOOHOHHRCROCR = 15000L;
    private static final long HROCHCHIIRHHIHIICRCIOHIRIIHOIO = 1000L;
    private final long IOIIIOIHCROIRCOCIOORCOIRHCIIHH;
    private long CIICHOCCCCCOORHCOCHRHHCCCCOHHH;
    @Nullable
    private String CIORRCCRIHOHRROOCHRCRRRHRHCOHO;
    private long RHIOHCRHCHIOCICRROCCHRCCHCICRI;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable WebSocketRichClosePush webSocketRichClosePush, long l) {
        super();
        if (webSocketRichClosePush != null) {
            switch (webSocketRichClosePush.getReconnectDelay()) {
                default: {
                    throw new IncompatibleClassChangeError();
                }
                case RECONNECT_DELAY_UNSPECIFIED: 
                case UNRECOGNIZED: 
                case RECONNECT_DELAY_NORMAL: {
                    long l2 = 15000L;
                    break;
                }
                case RECONNECT_DELAY_IMMEDIATE: {
                    long l2 = this.CIICHOCCCCCOORHCOCHRHHCCCCOHHH = 1000L;
                }
            }
            this.CIORRCCRIHOHRROOCHRCRRRHRHCOHO = !webSocketRichClosePush.getReconnectAuthenticatorJwt().isEmpty() ? webSocketRichClosePush.getReconnectAuthenticatorJwt() : null;
        } else {
            this.CIICHOCCCCCOORHCOCHRHHCCCCOHHH = 15000L;
            this.CIORRCCRIHOHRROOCHRCRRRHRHCOHO = null;
        }
        this.RHIOHCRHCHIOCICRROCCHRCCHCICRI = System.currentTimeMillis();
        this.IOIIIOIHCROIRCOCIOORCOIRHCIIHH = l;
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable WebSocketRichClosePush webSocketRichClosePush) {
        this(webSocketRichClosePush, 120000L);
    }

    public boolean IOCCHCCHHIIORHIOCRIOORRHOOOIHR() {
        long l = System.currentTimeMillis() - this.RHIOHCRHCHIOCICRROCCHRCCHCICRI;
        if (l < this.CIICHOCCCCCOORHCOCHRHHCCCCOHHH) {
            return false;
        }
        this.CIICHOCCCCCOORHCOCHRHHCCCCOHHH = Math.min(this.CIICHOCCCCCOORHCOCHRHHCCCCOHHH * 2L, this.IOIIIOIHCROIRCOCIOORCOIRHCIIHH);
        this.RHIOHCRHCHIOCICRROCCHRCCHCICRI = System.currentTimeMillis();
        return true;
    }

    public Optional<String> RIHOHOHRRRRCRRCRRHOHORROHCIRRI() {
        if (this.CIORRCCRIHOHRROOCHRCRRRHRHCOHO == null) {
            return Optional.empty();
        }
        JsonObject jsonObject = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RHCOIHIIRICIRRCHIIOCRRRIRRCRCO(this.CIORRCCRIHOHRROOCHRCRRRHRHCOHO);
        if (!jsonObject.has("exp")) {
            return Optional.empty();
        }
        long l = jsonObject.get("exp").getAsLong() * 1000L;
        if (System.currentTimeMillis() >= l) {
            return Optional.empty();
        }
        return Optional.of(this.CIORRCCRIHOHRROOCHRCRRRHRHCOHO);
    }

    @Generated
    public void COICOHIIRHIHIRRICCROCCIHCHRCOI(@Nullable String string) {
        this.CIORRCCRIHOHRROOCHRCRRRHRHCOHO = string;
    }
}

