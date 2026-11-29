/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import lombok.Generated;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private int CRCIHCHCCCHOOOOOIOCHIHOHCCOOCO;
    private int height;
    private int ROOIHORICHHCHCHHIRCRHCCCCCCCOC;
    private int minWidth;
    private int width;
    private int maxWidth;

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, int n2, int n3, int n4, int n5, int n6) {
        return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, n2, n3, n4, n5, n6);
    }

    @Generated
    public int IRIIRCHIRCRHHOHOIRROCIOHIRHOCR() {
        return this.CRCIHCHCCCHOOOOOIOCHIHOHCCOOCO;
    }

    @Generated
    public int getHeight() {
        return this.height;
    }

    @Generated
    public int HOICRHCCRIHCIRCRRHRRHCRHIOIOIC() {
        return this.ROOIHORICHHCHCHHIRCRHCCCCCCCOC;
    }

    @Generated
    public int COOHOHORCCRRCRHIHCIIRIRCOIORII() {
        return this.minWidth;
    }

    @Generated
    public int getWidth() {
        return this.width;
    }

    @Generated
    public int getMaxWidth() {
        return this.maxWidth;
    }

    @Generated
    public void RIHCHRHCOIHIIOIRIHOROCOCCCROHH(int n) {
        this.CRCIHCHCCCHOOOOOIOCHIHOHCCOOCO = n;
    }

    @Generated
    public void setHeight(int n) {
        this.height = n;
    }

    @Generated
    public void COCOIIIHIRCIHIRRROHHRIRIHHOOCR(int n) {
        this.ROOIHORICHHCHCHHIRCRHCCCCCCCOC = n;
    }

    @Generated
    public void setMinWidth(int n) {
        this.minWidth = n;
    }

    @Generated
    public void setWidth(int n) {
        this.width = n;
    }

    @Generated
    public void setMaxWidth(int n) {
        this.maxWidth = n;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO)) {
            return false;
        }
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)object;
        if (!oOOIOHCCCRHHIIRHHIORRIOIRORICO.canEqual(this)) {
            return false;
        }
        if (this.IRIIRCHIRCRHHOHOIRROCIOHIRHOCR() != oOOIOHCCCRHHIIRHHIORRIOIRORICO.IRIIRCHIRCRHHOHOIRROCIOHIRHOCR()) {
            return false;
        }
        if (this.getHeight() != oOOIOHCCCRHHIIRHHIORRIOIRORICO.getHeight()) {
            return false;
        }
        if (this.HOICRHCCRIHCIRCRRHRRHCRHIOIOIC() != oOOIOHCCCRHHIIRHHIORRIOIRORICO.HOICRHCCRIHCIRCRRHRRHCRHIOIOIC()) {
            return false;
        }
        if (this.COOHOHORCCRRCRHIHCIIRIRCOIORII() != oOOIOHCCCRHHIIRHHIORRIOIRORICO.COOHOHORCCRRCRHIHCIIRIRCOIORII()) {
            return false;
        }
        if (this.getWidth() != oOOIOHCCCRHHIIRHHIORRIOIRORICO.getWidth()) {
            return false;
        }
        return this.getMaxWidth() == oOOIOHCCCRHHIIRHHIORRIOIRORICO.getMaxWidth();
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.IRIIRCHIRCRHHOHOIRROCIOHIRHOCR();
        n2 = n2 * 59 + this.getHeight();
        n2 = n2 * 59 + this.HOICRHCCRIHCIRCRRHRRHCRHIOIOIC();
        n2 = n2 * 59 + this.COOHOHORCCRRCRHIHCIIRIRCOIORII();
        n2 = n2 * 59 + this.getWidth();
        n2 = n2 * 59 + this.getMaxWidth();
        return n2;
    }

    @Generated
    public String toString() {
        return "HudSize(minHeight=" + this.IRIIRCHIRCRHHOHOIRROCIOHIRHOCR() + ", height=" + this.getHeight() + ", maxHeight=" + this.HOICRHCCRIHCIRCRRHRRHCRHIOIOIC() + ", minWidth=" + this.COOHOHORCCRRCRHIHCIIRIRCOIORII() + ", width=" + this.getWidth() + ", maxWidth=" + this.getMaxWidth() + ")";
    }

    @Generated
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO(int n, int n2, int n3, int n4, int n5, int n6) {
        super();
        this.CRCIHCHCCCHOOOOOIOCHIHOHCCOOCO = n;
        this.height = n2;
        this.ROOIHORICHHCHCHHIRCRHCCCCCCCOC = n3;
        this.minWidth = n4;
        this.width = n5;
        this.maxWidth = n6;
    }
}

