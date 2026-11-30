/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.common.collect.ImmutableSet;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.webosr.input.Mouse;
import com.moonsworth.webosr.wrappers.Browser;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements Browser.Listener {
    private static final Set<String> HIROOHCICOHIIIHORCIOIIHOOHROHC = ImmutableSet.of((Object)"lunarclientprod.com", (Object)"lunarclientdev.com", (Object)"lunarclientcdn.com", (Object)"lunarclient.com", (Object)"moonsworth.com", (Object)"moonsworth.store", (Object[])new String[]{"mymoonsworth.store", "mcstats.com", "mcstats.cloud", "gstatic.com", "ingest.sentry.io", "googletagmanager.com", "googleoptimize.com", "fonts.googleapis.com", "moonsworthllc.workers.dev", "sky.shiiyu.moe", "nmsr.nickac.dev", "klipy.com", "cdn.jsdelivr.net", "cdn.discordapp.com", "pbs.twimg.com", "static-cdn.jtvnw.net", "yt3.googleusercontent.com", "yt3.ggpht.com"});
    private static final Map<Browser, Mouse.Cursor> IRRROOCRCCHCIHIICORIROCHROIHCO = new HashMap<Browser, Mouse.Cursor>();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Override
    public void onBeginLoad(Browser browser, long l, boolean bl, String string) {
        Browser.Listener.super.onBeginLoad(browser, l, bl, string);
    }

    @Override
    public void onFinishLoad(Browser browser, long l, boolean bl, String string) {
        Browser.Listener.super.onFinishLoad(browser, l, bl, string);
    }

    @Override
    public void onFailLoading(Browser browser, long l, boolean bl, String string, String string2, String string3, int n) {
        Browser.Listener.super.onFailLoading(browser, l, bl, string, string2, string3, n);
    }

    @Override
    public void onWindowObjectReady(Browser browser, long l, boolean bl, String string) {
        if (!string.startsWith(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getUrl())) {
            return;
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO().CHRIIHCRCCCOHRHOORHHOIOICOHCCC().set(false);
    }

    @Override
    public void onDocumentReady(Browser browser, long l, boolean bl, String string) {
        if (!string.startsWith(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getUrl())) {
            return;
        }
        browser.evalNoResult("    (function() {\n        let eventBus = document.createElement(\"b\"); // Ultralight doesn't like constructing EventTarget directly\n\n        window.lunarInternalAccept = function(name, data) {\n            eventBus.dispatchEvent(new CustomEvent(name, {detail: data}));\n        };\n        window.lunarReady = {READY};\n        window.lunar = new Proxy({\n                subscribe(name, cb) {\n                    eventBus.addEventListener(name, cb);\n                },\n                unsubscribe(name, cb) {\n                    eventBus.removeEventListener(name, cb);\n                }\n            }, {\n                get(obj, prop) {\n                    if (obj.hasOwnProperty(prop)) return obj[prop];\n                    return async (...args) => {\n                        let val = window[`lunarInternalInvoke`](prop, ...args);\n                        if (typeof val === 'symbol') return \"\";\n                        return val;\n                    };\n                }\n            });\n    })();\n".replace("{READY}", OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CIOCIOHHHHIORCOOOHHCCRHHHHHRRC() ? "true" : "false"));
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO().OOROCHOHHIRIOHCHRHIOIOIOOHIHOO().set(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CIOCIOHHHHIORCOOOHHCCRHHHHHRRC());
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("WebOSR", (Object)"Lunar Context Created", new Object[0]);
        this.CHCCRRRRIHRHCCHRRORROOOIHRROIH();
    }

    protected void CHCCRRRRIHRHCCHRRORROOOIHRROIH() {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO().CHRIIHCRCCCOHRHOORHHOIOICOHCCC().set(true);
    }

    @Override
    public void onUpdateHistory(Browser browser) {
        Browser.Listener.super.onUpdateHistory(browser);
    }

    @Override
    public boolean onNetworkRequest(Browser browser, String string, String string3, String string4, String string5, String string6, String string7) {
        try {
            if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOHOHORROHCOOCROCRIIOHROHIIHRR()) {
                return true;
            }
            if (string.startsWith("file:")) {
                return true;
            }
            String string8 = new URL(string).getAuthority();
            if (HIROOHCICOHIIIHORCIOIIHOOHROHC.stream().anyMatch(string2 -> string8.equals(string2) || string8.endsWith("." + string2))) {
                return true;
            }
            if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isDebug() && string8.equals("localhost:3000")) {
                return true;
            }
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("WebOSR", (Object)"Load filter blocked: (%s)[%s]", string8, string);
            return false;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("WebOSR", (Object)"Load filter error: %s", string);
            return false;
        }
    }

    @Override
    public String onEnforcePublicKey(Browser browser, String string, String string2, String string3, String string4, String string5, String string6) {
        return Browser.Listener.super.onEnforcePublicKey(browser, string, string2, string3, string4, string5, string6);
    }

    @Override
    public void onChangeTitle(Browser browser, String string) {
        Browser.Listener.super.onChangeTitle(browser, string);
    }

    @Override
    public void onChangeURL(Browser browser, String string) {
        Browser.Listener.super.onChangeURL(browser, string);
    }

    @Override
    public void onChangeTooltip(Browser browser, String string) {
        Browser.Listener.super.onChangeTooltip(browser, string);
    }

    @Override
    public void onRequestClose(Browser browser) {
        Browser.Listener.super.onRequestClose(browser);
    }

    @Override
    public void onCursorChange(Browser browser, Mouse.Cursor cursor2) {
        if (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().CCIICCHIIORRHIRHOOHCOHROOOCOHH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO();
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHRHRCCICHCIROCICHRCHORCIRIROR().ICOHHICIHOCOOIOICHCORIORIRRCOO() || oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCHIIHCHHIIIICICOOIOOIICRRIRH() != null && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCHIIHCHHIIIICICOOIOOIICRRIRH().ICOHHICIHOCOOIOICHCORIORIRRCOO()) {
                IRRROOCRCCHCIHIICORIROCHROIHCO.put(browser, cursor2);
            } else {
                IRRROOCRCCHCIHIICORIROCHROIHCO.put(browser, Mouse.Cursor.PASS_THROUGH);
            }
            Mouse.Cursor cursor3 = IRRROOCRCCHCIHIICORIROCHROIHCO.values().stream().filter(cursor -> !this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Mouse.Cursor)((Object)cursor))).findFirst().orElse(Mouse.Cursor.PASS_THROUGH);
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.setCursor(cursor3);
        } else {
            IRRROOCRCCHCIHIICORIROCHROIHCO.clear();
        }
    }

    private boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Mouse.Cursor cursor) {
        return cursor == Mouse.Cursor.PASS_THROUGH || cursor == Mouse.Cursor.POINTER;
    }

    static {
    }
}

