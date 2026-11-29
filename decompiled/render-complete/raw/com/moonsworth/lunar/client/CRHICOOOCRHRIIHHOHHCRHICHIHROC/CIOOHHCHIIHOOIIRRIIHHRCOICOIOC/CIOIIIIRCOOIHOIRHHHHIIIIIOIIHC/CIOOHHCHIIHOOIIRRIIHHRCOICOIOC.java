/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import java.util.Collection;
import java.util.HashMap;
import software.bernie.geckolib3.core.builder.Animation;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private HashMap<String, Animation> CIHHCHHOOICHOCHRHICICHOIHOCCHR = new HashMap();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public Animation IICIHCHIOCHROIIIHROIIRRCHRRORC(String string) {
        return this.CIHHCHHOOICHOCHRHICICHOIHOCCHR.get(string);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Animation animation) {
        this.CIHHCHHOOICHOCHRHICICHOIHOCCHR.put(string, animation);
    }

    public Collection<Animation> OIIIIIRHRCCHHIIOHOHROCHOCHRIIO() {
        return this.CIHHCHHOOICHOCHRHICICHOIHOCCHR.values();
    }
}

