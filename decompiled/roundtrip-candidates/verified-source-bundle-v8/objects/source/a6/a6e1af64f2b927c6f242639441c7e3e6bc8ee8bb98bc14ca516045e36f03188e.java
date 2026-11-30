/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIHRICOHHRRCHICIICHOHCCIROROH;

import com.google.common.collect.ImmutableList;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.List;
import java.util.Locale;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRIOCOCRRRIOOROROCOHRHHOOHHOIR;
    private String key;
    private boolean disabled;
    private String name;
    private String HROOIOOCOORCCIRICOICROICIICCHC;
    private String RRHHCCICCCHCHCCCICHROICRRHROCO;
    private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CCICOOCOOIICORICCRCIICIRCRHIIH = ImmutableList.of();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public HHHIHHHCCHIORIOORIHOICHOORCOOR CHCCHHIHOORIICIHHIRIICIHHHCORR() {
        String string = this.HROOIOOCOORCCIRICOICROICIICCHC == null || this.HROOIOOCOORCCIRICOICROICIICCHC.isEmpty() ? "unknown" : this.HROOIOOCOORCCIRICOICROICIICCHC.toLowerCase(Locale.ROOT);
        return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/hypixel/" + string + ".webp");
    }

    public String CHRHOOOIOIIIRHRRHHOCHIRIICCIOO() {
        String string;
        String string2 = string = this.HRIOCOCRRRIOOROROCOHRHHOOHHOIR == null ? "/l " : "/play ";
        if (this.RRHHCCICCCHCHCCCICHROICRRHROCO == null || this.RRHHCCICCCHCHCCCICHROICRRHROCO.isEmpty()) {
            return string + this.key.toLowerCase(Locale.ROOT);
        }
        return this.RRHHCCICCCHCHCCCICHROICRRHROCO;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIOICOORHCOROIROIIIRHIROICOIHR() {
        return this.HRIOCOCRRRIOOROROCOHRHHOOHHOIR;
    }

    @Generated
    public String getKey() {
        return this.key;
    }

    @Generated
    public boolean isDisabled() {
        return this.disabled;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getIcon() {
        return this.HROOIOOCOORCCIRICOICROICIICCHC;
    }

    @Generated
    public String getCommand() {
        return this.RRHHCCICCCHCHCCCICHROICRRHROCO;
    }

    @Generated
    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OORCIRIRHHROCCIRCOCIRHRIOHCOHC() {
        return this.CCICOOCOOIICORICCRCIICIRCRHIIH;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HRIOCOCRRRIOOROROCOHRHHOOHHOIR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public void HHHICCOCCOHIICCHRIHIOOOHHHROHH(String string) {
        this.key = string;
    }

    @Generated
    public void HOCOROROOHOOCRHOROHHCIOOHIIIRO(boolean bl) {
        this.disabled = bl;
    }

    @Generated
    public void setName(String string) {
        this.name = string;
    }

    @Generated
    public void RRIOICOHOICCOHCIIORRHRIIHIOHRH(String string) {
        this.HROOIOOCOORCCIRICOICROICIICCHC = string;
    }

    @Generated
    public void OCHOHCIHCCICROHHRRHCCOCIIRHRHI(String string) {
        this.RRHHCCICCCHCHCCCICHROICRRHROCO = string;
    }

    @Generated
    public void HRIOHIIRHHRHHCRORHHIIIICCRRICC(List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list) {
        this.CCICOOCOOIICORICCRCIICIRCRHIIH = list;
    }

    @Generated
    public String toString() {
        return "HypixelGame(parent=" + String.valueOf(this.IIOICOORHCOROIROIIIRHIROICOIHR()) + ", key=" + this.getKey() + ", disabled=" + this.isDisabled() + ", name=" + this.getName() + ", icon=" + this.getIcon() + ", command=" + this.getCommand() + ", modes=" + String.valueOf(this.OORCIRIRHHROCCIRCOCIRHRIOHCOHC()) + ")";
    }
}

