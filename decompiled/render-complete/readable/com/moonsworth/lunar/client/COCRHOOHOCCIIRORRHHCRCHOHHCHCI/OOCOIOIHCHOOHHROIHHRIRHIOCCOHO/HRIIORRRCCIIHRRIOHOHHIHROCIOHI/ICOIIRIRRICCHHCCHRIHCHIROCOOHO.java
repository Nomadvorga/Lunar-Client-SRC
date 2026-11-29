/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    @SerializedName(value="x")
    private float x;
    @SerializedName(value="y")
    private float y;
    @SerializedName(value="width")
    private float width;
    @SerializedName(value="height")
    private float height;
    transient private float IRIRROOIHIHIRRCIRHHHIICHCOORHC;

    public boolean isMouseOver(double d, double d2) {
        return d >= (double)this.OIIOIORCCOHRHCCOHOCOCHRICRRROO() && d <= (double)(this.OIIOIORCCOHRHCCOHOCOCHRICRRROO() + this.CRORCCROCOROOOROORCIHIOCOOCCOI()) && d2 >= (double)this.HRRHCHIHRIOIHCHCCROIRCRIROHRCC() && d2 <= (double)(this.HRRHCHIHRIOIHCHCCROIRCRIROHRCC() + this.CCCCCORHOHIOCHCIROOCOOOOCHHHCH());
    }

    public float OIIOIORCCOHRHCCOHOCOCHRICRRROO() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCOIIIHIRCIHIRRROHHRIRIHHOOCR(this.x);
    }

    public float HRRHCHIHRIOIHCHCCROIRCRIROHRCC() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCOIIIHIRCIHIRRROHHRIRIHHOOCR(this.y - this.IRIRROOIHIHIRRCIRHHHIICHCOORHC);
    }

    public float CRORCCROCOROOOROORCIHIOCOOCCOI() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCOIIIHIRCIHIRRROHHRIRIHHOOCR(this.width);
    }

    public float CCCCCORHOHIOCHCIROOCOOOOCHHHCH() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCOIIIHIRCIHIRRROHHRIRIHHOOCR(this.height);
    }

    @Generated
    public float getX() {
        return this.x;
    }

    @Generated
    public float getY() {
        return this.y;
    }

    @Generated
    public float getWidth() {
        return this.width;
    }

    @Generated
    public float getHeight() {
        return this.height;
    }

    @Generated
    public float RORIOCCIRCOOCORHIOOIORIOCHOOHH() {
        return this.IRIRROOIHIHIRRCIRHHHIICHCOORHC;
    }

    @Generated
    public void setX(float f) {
        this.x = f;
    }

    @Generated
    public void setY(float f) {
        this.y = f;
    }

    @Generated
    public void CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(float f) {
        this.width = f;
    }

    @Generated
    public void IICICHCOORCHOCOHHHRIICIRCOOROC(float f) {
        this.height = f;
    }

    @Generated
    public void RCORHCHCCORHIOICHIHCOOHHHOOHHH(float f) {
        this.IRIRROOIHIHIRRCIRHHHIICHCOORHC = f;
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(float f, float f2, float f3, float f4, float f5) {
        super();
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.IRIRROOIHIHIRRCIRHHHIICHCOORHC = f5;
    }
}

