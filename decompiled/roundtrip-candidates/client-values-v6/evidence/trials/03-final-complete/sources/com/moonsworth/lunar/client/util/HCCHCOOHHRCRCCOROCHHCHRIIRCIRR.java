/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import lombok.Generated;

public class HCCHCOOHHRCRCCOROCHHCHRIIRCIRR {
    private double x;
    private double y;
    private double width;
    private double height;

    public void OCHORCHHROCROCRIOIORCOICOIICHC() {
        this.x = 0.0;
        this.y = 0.0;
        this.width = 0.0;
        this.height = 0.0;
    }

    public double left() {
        return this.getX();
    }

    public double IICOHIIRROCOHOHHIOHHHHIICIHHIR() {
        return this.getY();
    }

    public double HRRICHIICOHRHRRHHCRRIHIRCOORRC() {
        return this.getX() + this.getWidth();
    }

    public double CRCHIROROCIRRICROIOOICIIIHIRRO() {
        return this.getY() + this.getHeight();
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HCCHCOOHHRCRCCOROCHHCHRIIRCIRR hCCHCOOHHRCRCCOROCHHCHRIIRCIRR) {
        return this.getX() < hCCHCOOHHRCRCCOROCHHCHRIIRCIRR.HRRICHIICOHRHRRHHCRRIHIRCOORRC() && this.HRRICHIICOHRHRRHHCRRIHIRCOORRC() > hCCHCOOHHRCRCCOROCHHCHRIIRCIRR.left() && this.IICOHIIRROCOHOHHIOHHHHIICIHHIR() < hCCHCOOHHRCRCCOROCHHCHRIIRCIRR.CRCHIROROCIRRICROIOOICIIIHIRRO() && this.CRCHIROROCIRRICROIOOICIIIHIRRO() > hCCHCOOHHRCRCCOROCHHCHRIIRCIRR.IICOHIIRROCOHOHHIOHHHHIICIHHIR();
    }

    public boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HCCHCOOHHRCRCCOROCHHCHRIIRCIRR hCCHCOOHHRCRCCOROCHHCHRIIRCIRR) {
        return hCCHCOOHHRCRCCOROCHHCHRIIRCIRR.left() >= this.left() && hCCHCOOHHRCRCCOROCHHCHRIIRCIRR.IICOHIIRROCOHOHHIOHHHHIICIHHIR() >= this.IICOHIIRROCOHOHHIOHHHHIICIHHIR() && hCCHCOOHHRCRCCOROCHHCHRIIRCIRR.HRRICHIICOHRHRRHHCRRIHIRCOORRC() <= this.HRRICHIICOHRHRRHHCRRIHIRCOORRC() && hCCHCOOHHRCRCCOROCHHCHRIIRCIRR.CRCHIROROCIRRICROIOOICIIIHIRRO() <= this.CRCHIROROCIRRICROIOOICIIIHIRRO();
    }

    @Generated
    public double getX() {
        return this.x;
    }

    @Generated
    public double getY() {
        return this.y;
    }

    @Generated
    public double getWidth() {
        return this.width;
    }

    @Generated
    public double getHeight() {
        return this.height;
    }

    @Generated
    public void setX(double d) {
        this.x = d;
    }

    @Generated
    public void setY(double d) {
        this.y = d;
    }

    @Generated
    public void setWidth(double d) {
        this.width = d;
    }

    @Generated
    public void setHeight(double d) {
        this.height = d;
    }

    @Generated
    public HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(double d, double d2, double d3, double d4) {
        super();
        this.x = d;
        this.y = d2;
        this.width = d3;
        this.height = d4;
    }

    @Generated
    public HCCHCOOHHRCRCCOROCHHCHRIIRCIRR() {
        super();
    }
}

