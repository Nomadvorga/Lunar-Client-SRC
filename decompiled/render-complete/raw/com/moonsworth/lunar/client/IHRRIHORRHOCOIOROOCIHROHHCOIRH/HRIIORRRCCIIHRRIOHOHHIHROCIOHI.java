/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH;

import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public abstract class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private int OOHOHCRRHCCHOCROCHOIOOHOOICIIH = 0;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    protected abstract void onEnable();

    protected abstract void onDisable();

    @Override
    public void CIICCHIIIRCRICORICCOIIOOCRROHO() {
        ++this.OOHOHCRRHCCHOCROCHOIOOHOOICIIH;
        if (this.OOHOHCRRHCCHOCROCHOIOOHOOICIIH == 1) {
            this.onEnable();
        }
    }

    @Override
    public void IIIOCRHCCHCOCCICHOHRIHHHHROCCH() {
        --this.OOHOHCRRHCCHOCROCHOIOOHOOICIIH;
        if (this.OOHOHCRRHCCHOCROCHOIOOHOOICIIH == 0) {
            this.onDisable();
        }
    }
}

