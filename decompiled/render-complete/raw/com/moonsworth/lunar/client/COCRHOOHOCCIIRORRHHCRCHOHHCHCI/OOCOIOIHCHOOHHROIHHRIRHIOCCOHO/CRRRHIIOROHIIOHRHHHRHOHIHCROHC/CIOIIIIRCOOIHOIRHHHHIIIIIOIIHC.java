/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.webosr.handler.Logger;
import com.moonsworth.webosr.wrappers.Browser;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements Logger {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Override
    public void onBrowserMessage(Browser browser, Logger.Level level, String string, String string2, int n) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(level, string2);
    }

    @Override
    public void onStandardOut(Logger.Level level, String string) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(level, string);
    }

    @Override
    public void onStandardErr(Logger.Level level, String string) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(level, string);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Logger.Level level, String string) {
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isDebug() || level == Logger.Level.ERROR) {
            String string2 = "[%s] %s";
            switch (level) {
                case DEBUG: {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("GameUI Debug", (Object)string2, level.name(), string);
                    break;
                }
                case INFO: {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("GameUI", (Object)string2, level.name(), string);
                    break;
                }
                case WARNING: {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("GameUI", (Object)string2, level.name(), string);
                    break;
                }
                case ERROR: {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("GameUI", (Object)string2, level.name(), string);
                }
            }
        }
    }
}

