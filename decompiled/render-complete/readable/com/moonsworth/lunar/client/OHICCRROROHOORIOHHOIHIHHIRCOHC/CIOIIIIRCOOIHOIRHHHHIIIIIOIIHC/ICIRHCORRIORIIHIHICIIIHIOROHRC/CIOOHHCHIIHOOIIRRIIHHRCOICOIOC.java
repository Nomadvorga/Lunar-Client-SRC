/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.StringUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICIRHCORRIORIIHIHICIIIHIOROHRC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.HOCOROROOHOOCRHOROHHCIOOHIIIRO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Arrays;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private HHHIHHHCCHIORIOORIHOICHOORCOOR ORHICHHHHRHOHOOIHIOICCIIOCCCCI;
    private int volume;
    private String prettyName;
    private String[] COIRIRIOIOCHCRCCRHCRRRIIRICOHO;
    private String HHIIOORRHOHIIHIIORCROCHHICCOCC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, int n) {
        super();
        this.ORHICHHHHRHOHOOIHIOICCIIOCCCCI = hHHIHHHCCHIORIOORIHOICHOORCOOR;
        this.volume = n;
        String string = this.ORHICHHHHRHOHOOIHIOICCIIOCCCCI.bridge$getPath();
        String[] stringArray = string.split("\\.");
        this.COIRIRIOIOCHCRCCRHCRRRIIRICOHO = Arrays.copyOfRange(stringArray, 0, stringArray.length - 1);
        this.HHIIOORRHOHIIHIIORCROCHHICCOCC = stringArray[stringArray.length - 1];
        this.prettyName = HOCOROROOHOOCRHOROHHCIOOHIIIRO.ICRIOHICHCCOIOCRCIICRICORRIHCR(stringArray[stringArray.length - 1]);
    }

    public String RHIRHICCHHOOIIIIHCIORCHCHICIRI() {
        return StringUtils.join((Object[])this.COIRIRIOIOCHCRCCRHCRRRIIRICOHO, (String)".");
    }

    public String ROOHIIOHICOHHCICCCIRCORRCOOOHO() {
        return this.RHIRHICCHHOOIIIIHCIORCHCHICIRI() + "." + this.HHIIOORRHOHIIHIIORCROCHHICCOCC;
    }

    public void setVolume(int n) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI() != null && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().IORHCIHRHRCOROOCIOCOOCIHCOROIH().isEnabled()) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSoundHandler().bridge$getSoundEngine().bridge$setPlayingSoundVolume(this.ORHICHHHHRHOHOOIHIOICCIIOCCCCI, (float)n * 0.01f);
            this.volume = n;
        }
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getLocation() {
        return this.ORHICHHHHRHOHOOIHIOICCIIOCCCCI;
    }

    @Generated
    public int getVolume() {
        return this.volume;
    }

    @Generated
    public String getPrettyName() {
        return this.prettyName;
    }

    @Generated
    public String[] HRCIIOCORCOROCCHOHCICIRRCCOIRH() {
        return this.COIRIRIOIOCHCRCCRHCRRRIIRICOHO;
    }

    @Generated
    public String CHRRRCCORIIHIIIHIIHOHHRRCOOHOH() {
        return this.HHIIOORRHOHIIHIIORCROCHHICCOCC;
    }

    @Generated
    public void IRIRROCOOOIICCOOORRRRRCOHCIOOO(String string) {
        this.prettyName = string;
    }

    @Generated
    public void HHIICHROIRHHCIRCIIOCOOHICCRIOC(String[] stringArray) {
        this.COIRIRIOIOCHCRCCRHCRRRIIRICOHO = stringArray;
    }

    @Generated
    public void HOROCIIORHOIRHORHHCHOIIRHHHCRH(String string) {
        this.HHIIOORRHOHIIHIIORCROCHHICCOCC = string;
    }
}

