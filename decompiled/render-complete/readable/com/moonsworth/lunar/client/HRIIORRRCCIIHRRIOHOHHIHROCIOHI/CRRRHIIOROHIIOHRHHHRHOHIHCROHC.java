/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import mchorse.emoticons.morph.Morph;
import mchorse.emoticons.morph.MorphConfiguration;
import mchorse.emoticons.morph.MorphEntry;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    final private int OOROCHOIOCIRRRROIRORCOROCHIRCH;
    final private List<Morph> morphs;
    final private Map<Morph, OOOIOHCCCRHHIIRHHIORRIOIRORICO> OHORCCORCORHHIHRCICIICHHCRCRIO;
    private int time;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(MorphConfiguration morphConfiguration, String string, int n) {
        super();
        MorphEntry morphEntry = morphConfiguration.morphs().get(string);
        if (morphEntry == null) {
            throw new IllegalArgumentException("No morph is available with name " + string + " in the morph configuration.");
        }
        this.OOROCHOIOCIRRRROIRORCOROCHIRCH = n;
        this.morphs = Collections.unmodifiableList(morphEntry.getMorphs());
        this.OHORCCORCORHHIHRCICIICHHCRCRIO = new HashMap<Morph, OOOIOHCCCRHHIIRHHIORRIOIRORICO>();
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        if (this.morphs == null) {
            this.OHORCCORCORHHIHRCICIICHHCRCRIO.clear();
            return;
        }
        for (Morph morph : this.morphs) {
            boolean bl;
            Objects.requireNonNull(morph);
            boolean bl2 = bl = (long)n >= morph.getStart() && (long)n < morph.getLength() + morph.getStart();
            if (!bl) {
                OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = this.OHORCCORCORHHIHRCICIICHHCRCRIO.get(morph);
                if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) continue;
                oOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOHRRCCCICOCCHCROHHOHRCICCOR();
                if (oOOIOHCCCRHHIIRHHIORRIOIRORICO.OCOIIHOCHCCCRRCICIRCCHRCHIHRRC()) continue;
                this.OHORCCORCORHHIHRCICIICHHCRCRIO.remove(morph);
                continue;
            }
            this.OHORCCORCORHHIHRCICIICHHCRCRIO.computeIfAbsent(morph, morph2 -> Objects.requireNonNull(OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(morph, rRHICHRIRRRCORIIIOICHIOIROCCRO)));
        }
    }

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Consumer<OOOIOHCCCRHHIIRHHIORRIOIRORICO> consumer) {
        this.OHORCCORCORHHIHRCICIICHHCRCRIO.values().forEach(consumer);
    }

    public boolean OHRHIOCHIHHRICOICRCORIHCOOCOIC() {
        return !this.OHORCCORCORHHIHRCICIICHHCRCRIO.isEmpty();
    }

    public void update(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.time++, rRHICHRIRRRCORIIIOICHIOIROCCRO);
        this.time %= this.OOROCHOIOCIRRRROIRORCOROCHIRCH;
    }
}

