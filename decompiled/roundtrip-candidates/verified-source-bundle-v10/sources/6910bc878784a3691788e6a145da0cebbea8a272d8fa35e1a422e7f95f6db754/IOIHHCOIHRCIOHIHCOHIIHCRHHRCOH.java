/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.List;
import javax.annotation.Nullable;
import lombok.Generated;
import net.kyori.adventure.text.Component;

public class IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    final private HRIIORRRCCIIHRRIOHOHHIHROCIOHI COIOHIHHIORHIIIOOROICHCOORIIHI;
    private double x;
    private double y;
    private double z;
    private List<Component> lines;
    @Nullable
    private Component CRCHORIOHORIRHCRICRHRHCHHCICOI;

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Component component) {
        if (this.lines.isEmpty()) {
            return;
        }
        int n = this.lines.indexOf(this.CICCOHROIOCORHIIHIORCICRHROOCI());
        n = Math.max(0, n);
        this.lines.set(n, component);
        this.CRCHORIOHORIRHCRICRHRHCHHCICOI = component;
    }

    public Component CICCOHROIOCORHIIHIORCICRHROOCI() {
        if (this.lines.isEmpty()) {
            return null;
        }
        return this.CRCHORIOHORIRHCRICRHRHCHHCICOI == null ? this.lines.get(0) : this.CRCHORIOHORIRHCRICRHRHCHHCICOI;
    }

    @Generated
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI IRIRCICCRIROHIIRCCHICOHIOIIHOR() {
        return this.COIOHIHHIORHIIIOOROICHCOORIIHI;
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
    public double getZ() {
        return this.z;
    }

    @Generated
    public List<Component> getLines() {
        return this.lines;
    }

    @Generated
    public IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, double d, double d2, double d3, List<Component> list, @Nullable Component component) {
        super();
        this.COIOHIHHIORHIIIOOROICHCOORIIHI = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        this.x = d;
        this.y = d2;
        this.z = d3;
        this.lines = list;
        this.CRCHORIOHORIRHCRICRHRHCHHCICOI = component;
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
    public void IHRRIHORRHOCOIOROOCIHROHHCOIRH(double d) {
        this.z = d;
    }

    @Generated
    public void RCORHCHCCORHIOICHIHCOOHHHOOHHH(List<Component> list) {
        this.lines = list;
    }
}

