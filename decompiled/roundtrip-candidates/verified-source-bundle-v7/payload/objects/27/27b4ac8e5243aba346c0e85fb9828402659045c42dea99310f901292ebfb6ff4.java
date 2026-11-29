/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final String RRHHCCICCCHCHCCCICHROICRRHROCO;
    private final String IORIICOHIOHHHOOIIHRCROOIORCOOC;
    private final List<String> RRORHRCROOIHIHRCROHCRHHHIIHIHR = new ArrayList<String>();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
        super();
        this.RRHHCCICCCHCHCCCICHROICRRHROCO = string;
        int n = string.indexOf(32);
        this.IORIICOHIOHHHOOIIHRCROOIORCOOC = n > 2 ? string.substring(0, n) : string;
    }

    public boolean RIOOOCICOOICIOCHCRHIICOOIRHHHI(String string) {
        return string.equals(this.IORIICOHIOHHHOOIIHRCROOIORCOOC);
    }

    public void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(List<String> list) {
        this.RRORHRCROOIHIHRCROHCRHHHIIHIHR.addAll(list);
    }

    public void RIHCCORIIOOHOIHHICCHRRHRCHHCIH(String string) {
        this.RRORHRCROOIHIHRCROHCRHHHIIHIHR.add(string);
    }

    public boolean RIHRCICIOIRHICHHROIIOOOCCCIHOI() {
        return !this.RRHHCCICCCHCHCCCICHROICRRHROCO.contains(" ");
    }

    @Generated
    public String getCommand() {
        return this.RRHHCCICCCHCHCCCICHROICRRHROCO;
    }

    @Generated
    public String CHCCRRRHOICCCORHHHROHCICOROOII() {
        return this.IORIICOHIOHHHOOIIHRCROOIORCOOC;
    }

    @Generated
    public List<String> RCIRHROHICHOCRRHOIICCIOIHCCOHI() {
        return this.RRORHRCROOIHIHRCROHCRHHHIIHIHR;
    }
}

