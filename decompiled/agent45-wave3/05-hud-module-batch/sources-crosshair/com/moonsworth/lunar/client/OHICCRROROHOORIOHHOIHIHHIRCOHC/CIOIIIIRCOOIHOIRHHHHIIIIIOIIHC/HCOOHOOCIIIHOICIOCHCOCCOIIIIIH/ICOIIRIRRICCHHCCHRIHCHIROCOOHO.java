/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.image.BufferedImage;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    final private HHHIHHHCCHIORIOORIHOICHOORCOOR HOCHOOIRIHHCCOORROORHHRRHCOIIO;
    final private Supplier<BufferedImage> OOCIRHIOHIIOROIRHRIRCHOIRCCHOC;
    final private boolean RRORHROHRCHRRIROHRRRHRICCRICOH;
    volatile private BufferedImage image = null;
    private boolean loaded = false;
    private boolean RHCIIORHCIHCROCHCCROCIRIRHCIRH = true;
    private boolean OOOHHICCCCCICHRHIHCRRHRHOOOHIH = false;
    private long RICCRHHRIOIRRRCCIOIRRRROHHIHRC = -1L;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, Supplier<BufferedImage> supplier, boolean bl) {
        super();
        string = string.toLowerCase(Locale.ROOT);
        this.HOCHOOIRIHHCCOORROORHHRRHCOIIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "custom_crosshair_" + string);
        this.OOCIRHIOHIIOROIRHRIRCHOIRCCHOC = supplier;
        this.RRORHROHRCHRRIROHRRRHRICCRICOH = bl;
    }

    public void reload() {
        this.RICCRHHRIOIRRRCCIOIRRRROHHIHRC = System.currentTimeMillis();
        this.HHORIIOIIHRIHHCRCRRICOOIIOCIRH();
    }

    public void RHRRHIRCOOCRIRRCOICHCICIOHHOCH() {
        this.RICCRHHRIOIRRRCCIOIRRRROHHIHRC = -1L;
        this.RHCIIORHCIHCROCHCCROCIRIRHCIRH = true;
        this.OOOHHICCCCCICHRHIHCRRHRHOOOHIH = false;
        this.image = null;
        if (this.loaded) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.HOCHOOIRIHHCCOORROORHHRRHCOIIO);
            this.loaded = false;
        }
    }

    private void HHORIIOIIHRIHHCRCRRICOOIIOCIRH() {
        if (this.RICCRHHRIOIRRRCCIOIRRRROHHIHRC == -1L || this.OOOHHICCCCCICHRHIHCRRHRHOOOHIH) {
            return;
        }
        if (!this.RRORHROHRCHRRIROHRRRHRICCRICOH || System.currentTimeMillis() - this.RICCRHHRIOIRRRCCIOIRRRROHHIHRC >= 500L) {
            this.RICCRHHRIOIRRRCCIOIRRRROHHIHRC = -1L;
            this.RHCIIORHCIHCROCHCCROCIRIRHCIRH = true;
        }
    }

    public Optional<HHHIHHHCCHIORIOORIHOICHOORCOOR> HHIORIOCRORIROCOIIRRRICCIRICOI() {
        if (this.HOIOHOHORIOIOCCOCHORHCICHRRCRO()) {
            return Optional.of(this.HOCHOOIRIHHCCOORROORHHRRHCOIIO);
        }
        return Optional.empty();
    }

    private boolean HOIOHOHORIOIOCCOCHORHCICHRRCRO() {
        if (!this.OOOHHICCCCCICHRHIHCRRHRHOOOHIH) {
            this.HHORIIOIIHRIHHCRCRRICOOIIOCIRH();
            if (this.RHCIIORHCIHCROCHCCROCIRIRHCIRH) {
                this.RHCIIORHCIHCROCHCCROCIRIRHCIRH = false;
                this.OOOHHICCCCCICHRHIHCRRHRHOOOHIH = true;
                if (this.RRORHROHRCHRRIROHRRRHRICCRICOH) {
                    IOOIRIRICCIHRCHRIRIROHIRHICROH.COIRRRROHOIIRRIRCCRHIOIOCOHIHR().execute(() -> {
                        this.image = this.OOCIRHIOHIIOROIRHRIRCHOIRCCHOC.get();
                        IOOIRIRICCIHRCHRIRIROHIRHICROH.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(this::update);
                    });
                } else {
                    this.image = this.OOCIRHIOHIIOROIRHRIRCHOIRCCHOC.get();
                    this.update();
                }
            }
        }
        return this.loaded && !this.OOOHHICCCCCICHRHIHCRRHRHOOOHIH && this.RICCRHHRIOIRRRCCIOIRRRROHHIHRC == -1L;
    }

    private void update() {
        if (!this.OOOHHICCCCCICHRHIHCRRHRHOOOHIH) {
            return;
        }
        try {
            if (this.loaded) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.HOCHOOIRIHHCCOORROORHHRRHCOIIO);
                this.loaded = false;
            }
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$loadTexture(this.HOCHOOIRIHHCCOORROORHHRRHCOIIO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.image));
            this.loaded = true;
        }
        finally {
            this.image = null;
            this.OOOHHICCCCCICHRHIHCRRHRHOOOHIH = false;
        }
    }
}

