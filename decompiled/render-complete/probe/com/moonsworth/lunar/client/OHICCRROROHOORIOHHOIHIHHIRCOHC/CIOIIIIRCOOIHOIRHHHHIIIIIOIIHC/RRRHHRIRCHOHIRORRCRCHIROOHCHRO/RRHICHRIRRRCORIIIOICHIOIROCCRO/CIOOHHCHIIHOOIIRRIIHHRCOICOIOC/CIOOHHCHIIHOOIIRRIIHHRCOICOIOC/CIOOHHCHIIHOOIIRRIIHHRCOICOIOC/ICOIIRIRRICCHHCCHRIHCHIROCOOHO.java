/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final List<String> RORCIIRHCRROOCHHHRRIIHRCRIIIOI = List.of("It is certain", "It is decidedly so", "Without a doubt", "Yes definitely", "You may rely on it", "As I see it, yes", "Most likely", "Outlook good", "Yes", "Signs point to yes", "Reply hazy, try again", "Ask again later", "Better not tell you now", "Cannot predict now", "Concentrate and ask again", "Don't count on it", "My reply is no", "My sources say no", "Outlook not so good", "Very doubtful");

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    @Override
    public String getCommand() {
        return "eightball";
    }

    @Override
    public List<String> getAliases() {
        return List.of("8ball");
    }

    @Override
    public boolean isEnabledByDefault() {
        return false;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String[] stringArray, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        String string3 = RORCIIRHCRROOCHHHRRIIHRCRIIIOI.get(ThreadLocalRandom.current().nextInt(RORCIIRHCRROOCHHHRRIIHRCRIIIOI.size()));
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, string3);
    }

    static {
    }
}

