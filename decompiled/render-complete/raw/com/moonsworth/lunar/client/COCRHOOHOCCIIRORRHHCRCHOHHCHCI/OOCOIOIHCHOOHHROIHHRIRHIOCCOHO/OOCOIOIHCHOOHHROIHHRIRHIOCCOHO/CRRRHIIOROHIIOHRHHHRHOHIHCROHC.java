/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.webosr.config.EngineConfig;
import com.moonsworth.webosr.config.SystemConfig;
import com.moonsworth.webosr.config.UltralightConfig;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<UltralightConfig> {
    private final boolean HOIIOICRRCOOCIIOORRCOCOCCHIIRO;
    private final int sampleSizeGPU;
    private final String resourcePath;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(boolean bl, int n, String string) {
        super("UL", false);
        this.HOIIOICRRCOOCIIOORRCOCOCCHIIRO = bl;
        this.sampleSizeGPU = n;
        this.resourcePath = string;
    }

    public UltralightConfig RIOHCIOCICCICCRHRICRCOHOHRIHOC() {
        UltralightConfig ultralightConfig = new UltralightConfig();
        ultralightConfig.sampleSizeGPU = this.sampleSizeGPU;
        ultralightConfig.resourcePath = this.resourcePath;
        SystemConfig systemConfig = new SystemConfig();
        systemConfig.display = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getWindow().bridge$getDisplayHandle();
        systemConfig.window = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getWindow().bridge$getWindowHandle();
        ultralightConfig.system = systemConfig;
        return ultralightConfig;
    }

    @Override
    public /* synthetic */ EngineConfig OIRROICCOIHRICORCICHIHOROCRIIC() {
        return this.RIOHCIOCICCICCRHRICRCOHOHRIHOC();
    }
}

