/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.lunarclient.election.ElectionResponse;
import com.lunarclient.election.mayor.Mayor;
import com.lunarclient.election.perk.Perk;
import com.lunarclient.util.skyblock.SkyBlockElectionUtil;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private ElectionResponse CHHORCORIHCIIIOHHCCROICICIRHRH;
    private long IRHHHCRRROCHIIRCHCHCCICRCHOOII = -1L;

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
        this.handle(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, this::OCOCOCCRHCHOHCCHOROCHRHOIIIIRR);
    }

    private void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
        long l = RRHICHRIRRRCORIIIOICHIOIROCCRO.OCHIHOCIICIICOHHHRRCHRRIHORCRI();
        if (this.IRHHHCRRROCHIIRCHCHCCICRCHOOII < 0L || this.IRHHHCRRROCHIIRCHCHCCICRCHOOII < 105900L && l >= 105900L) {
            new Thread(() -> {
                this.CHHORCORIHCIIIOHHCCROICICIRHRH = SkyBlockElectionUtil.getElectionSync();
            }).start();
        }
        this.IRHHHCRRROCHIIRCHCHCCICRCHOOII = l;
    }

    public boolean RICIHHRRRHIOIRRIIHOORICHICIORC(String string) {
        if (this.CHHORCORIHCIIIOHHCCROICICIRHRH == null) {
            return false;
        }
        Mayor mayor = this.CHHORCORIHCIIIOHHCCROICICIRHRH.mayor();
        for (Perk perk : mayor.perks()) {
            if (!perk.name().equals(string)) continue;
            return true;
        }
        if (mayor.minister() != null) {
            return mayor.minister().perk().name().equals(string);
        }
        return false;
    }

    @Override
    protected void onEnable() {
        this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(null);
    }
}

