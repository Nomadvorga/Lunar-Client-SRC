/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.awt.Color;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
    private int CCRHROOIHIOCRHIOIOOIIHCHOOHOCI;
    private int ICRIOHRICRHIRCCHHOCRORICOHCORI;
    private boolean OIHIHICIRRHORCRHCORIRRCIOCIHRR;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(long l, int n, int n2) {
        super(l);
        this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI = n;
        this.ICRIOHRICRHIRCCHHOCRORICOHCORI = n2;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, int n2) {
        this(125L, n, n2);
    }

    public float OHRHCHRCRHRRHICOCRRCOROHIOCHOO(boolean bl) {
        this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR(bl);
        if (!this.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
            return this.OIHIHICIRRHORCRHCORIRRCIOCIHRR ? 1.0f : 0.0f;
        }
        float f = super.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
        if (this.OIHIHICIRRHORCRHCORIRRCIOCIHRR) {
            return f;
        }
        return 1.0f - f;
    }

    public int OHCOOCHRIORIROIHHCOOIRRCCHOCOC(boolean bl) {
        this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR(bl);
        if (this.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
            float f = super.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
            Color color = new Color(this.OIHIHICIRRHORCRHCORIRRCIOCIHRR ? this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI : this.ICRIOHRICRHIRCCHHOCRORICOHCORI, true);
            Color color2 = new Color(this.OIHIHICIRRHORCRHCORIRRCIOCIHRR ? this.ICRIOHRICRHIRCCHHOCRORICOHCORI : this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI, true);
            int n = (int)Math.abs(f * (float)color2.getRed() + (1.0f - f) * (float)color.getRed());
            int n2 = (int)Math.abs(f * (float)color2.getGreen() + (1.0f - f) * (float)color.getGreen());
            int n3 = (int)Math.abs(f * (float)color2.getBlue() + (1.0f - f) * (float)color.getBlue());
            int n4 = (int)Math.abs(f * (float)color2.getAlpha() + (1.0f - f) * (float)color.getAlpha());
            return (n4 & 0xFF) << 24 | (n & 0xFF) << 16 | (n2 & 0xFF) << 8 | n3 & 0xFF;
        }
        return bl ? this.ICRIOHRICRHIRCCHHOCRORICOHCORI : this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI;
    }

    private void HROOHCOIOIOCOHHHCIOHHOOCRHROOR(boolean bl) {
        if (bl && !this.OIHIHICIRRHORCRHCORIRRCIOCIHRR) {
            this.OIHIHICIRRHORCRHCORIRRCIOCIHRR = true;
            this.start();
        } else if (this.OIHIHICIRRHORCRHCORIRRCIOCIHRR && !bl) {
            this.OIHIHICIRRHORCRHCORIRRCIOCIHRR = false;
            this.start();
        }
    }

    @Generated
    public void CCRHRCHCHRROCRRCRIICHCHRRHRRRH(int n) {
        this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI = n;
    }

    @Generated
    public void HIROCRRRRIOROOOCOHRIHICHCIRRIC(int n) {
        this.ICRIOHRICRHIRCCHHOCRORICOHCORI = n;
    }

    @Generated
    public int IHHCHORHCHCIOOOIHRRHHICIRCRHRR() {
        return this.ICRIOHRICRHIRCCHHOCRORICOHCORI;
    }
}

