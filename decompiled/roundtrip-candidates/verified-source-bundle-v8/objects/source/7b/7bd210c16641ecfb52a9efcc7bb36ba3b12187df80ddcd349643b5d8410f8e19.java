/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.webosr.config.BrowserConfig;
import com.moonsworth.webosr.config.EngineConfig;
import com.moonsworth.webosr.javascript.FunctionBus;
import com.moonsworth.webosr.wrappers.Browser;
import lombok.Generated;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T extends EngineConfig> {
    private final String RRRCCCIIORCHICHOIOOHHHHHORCHCC;
    private final FunctionBus OIICOHOOOCHRRCRIRCRIHORHRIRCHR;
    private final boolean CIORHCIHIICORHICIHCCHRCRRCRIRR;
    private T IOIHIHCHOCCIHOOCIROOOCHCOIOHCI;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, boolean bl) {
        super();
        this.RRRCCCIIORCHICHOIOOHHHHHORCHCC = string;
        this.CIORHCIHIICORHICIHCCHRCRRCRIRR = bl;
        this.OIICOHOOOCHRRCRIRCRIHORHRIRCHR = new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    protected abstract T OIRROICCOIHRICORCICHIHOROCRIIC();

    public final T IROCHOCROHCCCIHHOICCHCHCIRHOHC() {
        if (this.IOIHIHCHOCCIHOOCIROOOCHCOIOHCI == null) {
            this.IOIHIHCHOCCIHOOCIROOOCHCOIOHCI = this.OIRROICCOIHRICORCICHIHOROCRIIC();
            ((EngineConfig)this.IOIHIHCHOCCIHOOCIROOOCHCOIOHCI).textureHandler = com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIHIHIIRCRORCRRCOIOOOIIICOCHHR();
            ((EngineConfig)this.IOIHIHCHOCCIHOOCIROOOCHCOIOHCI).clipboard = new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
            ((EngineConfig)this.IOIHIHCHOCCIHOOCIROOOCHCOIOHCI).fileSystem = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.CIORHCIHIICORHICIHCCHRCRRCRIRR);
            ((EngineConfig)this.IOIHIHCHOCCIHOOCIROOOCHCOIOHCI).remoteDebugPort = 9222;
        }
        return this.IOIHIHCHOCCIHOOCIROOOCHCOIOHCI;
    }

    public final Browser CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, double d, Browser.Listener listener) {
        try {
            BrowserConfig browserConfig = new BrowserConfig();
            browserConfig.accelerated = false;
            browserConfig.width = n;
            browserConfig.height = n2;
            browserConfig.initialScale = d;
            browserConfig.eventHandler = listener;
            browserConfig.transparent = true;
            Browser browser = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHCRIOIICOIHHIICCCRCROIORHCC().createBrowser(browserConfig);
            browser.bindFunction("lunarInternalInvoke", this.OIICOHOOOCHRRCRIRCRIHORHRIRCHR);
            return browser;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public final String getUserAgent() {
        return "LunarClient " + com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHICICIIIHIRCRIIIIHHROHHOIOORR() + " (" + COIRICIRIIORIRCORHOHICHOHHHRHO.CHHRRIHHCIHRCRIIOHIORRRRHRCIRR + "; " + com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIRHCRIIRHRIROCCOIHHROHHCCCORR + "; " + this.RRRCCCIIORCHICHOIOOHHHHHORCHCC + ")";
    }

    @Generated
    public String IIROIHOIHRHHCCRHHOHIOICRCRCOHI() {
        return this.RRRCCCIIORCHICHOIOOHHHHHORCHCC;
    }

    @Generated
    public FunctionBus CHIIIRCIHHHCRCHCHCHOHIOIRCHOIH() {
        return this.OIICOHOOOCHRRCRIRCRIHORHRIRCHR;
    }
}

