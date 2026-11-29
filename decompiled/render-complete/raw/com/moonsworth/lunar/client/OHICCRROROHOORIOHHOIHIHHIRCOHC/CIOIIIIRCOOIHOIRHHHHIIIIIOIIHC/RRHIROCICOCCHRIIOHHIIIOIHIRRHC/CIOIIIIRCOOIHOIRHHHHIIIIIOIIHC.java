/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC;

import com.lunarclient.gameipc.browser.v1.OpenUrlRequest;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.awt.image.BufferedImage;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.UUID;
import java.util.function.IntConsumer;
import javax.imageio.ImageIO;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends Thread {
    private final Path OIOHOOCOIIHHHHOCHHCOROCHRRCRCR;
    @Nullable
    private final UUID IOCIHHIHIICRROCHORCHHCROHROOHR;
    private final boolean ORIOIORHICCHHHCRRIROCHOHIIRCCO;
    private final boolean CHIHRHCICHCHRRRCICCCOIIRIIRHRI;
    private final String RRRRORORHCOOCCCOHRROROIOCOCCRI;
    private final IntConsumer ROIRCRRHRIORORIHHORRRCRIRCRCCO;
    private final String CRCCCIIOHOHROHICCRRCCRRCRORHIO;
    private final String IHCROHIICCCHHORIORRHCCCOCOROOI;

    @Override
    public void run() {
        try {
            if (this.CHIHRHCICHCHRRRCICCCOIIRIIRHRI) {
                BufferedImage bufferedImage = ImageIO.read(this.OIOHOOCOIIHHHHOCHHCOROCHRRCRCR.toFile());
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHCOHRIHROHHICHRHIIOOHCIIOIH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(bufferedImage);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$getChatGUI().bridge$addMessage(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().HIROOCOHCROOIIICROIHHCHCORORIO("Copied screenshot.")));
                return;
            }
            String string = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.OIOHOOCOIIHHHHOCHHCOROCHRRCRCR, this.RRRRORORHCOOCCCOHRROROIOCOCCRI, this.IOCIHHIHIICRROCHORCHHCROHROOHR, this.ROIRCRRHRIORORIHHORRRCRIRCRCCO, this.CRCCCIIOHOHROHICCRRCCRRCRORHIO, this.IHCROHIICCCHHORIORRHCCCOCOROOI).HIHRCOIHIRRIIHOIHICRHOOIHRIRIR();
            if (this.ORIOIORHICCHHHCRRIROCHOHIIRCCO) {
                String string2 = "Look what I am up to %F0%9F%91%80";
                string2 = string2.replace(" ", "%20");
                String string3 = "https://twitter.com/intent/tweet?url=" + URLEncoder.encode(string, StandardCharsets.UTF_8) + "&via=LunarClient&text=" + string2;
                URI uRI = new URI(string3);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, string3, uRI, false)));
                return;
            }
            OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, OpenUrlRequest.Initiator.INITIATOR_SCREENSHOT_UPLOAD);
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.INFO, CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI("screenshotOpened", new Object[0]));
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(null));
        }
        catch (Exception exception) {
            if (this.ROIRCRRHRIORORIHHORRRCRIRCRCCO != null) {
                this.ROIRCRRHRIORORIHHORRRCRIRCRCCO.accept(100);
            }
            exception.printStackTrace();
        }
    }

    @Generated
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Path path, @Nullable UUID uUID, boolean bl, boolean bl2, String string, IntConsumer intConsumer, String string2, String string3) {
        super();
        this.OIOHOOCOIIHHHHOCHHCOROCHRRCRCR = path;
        this.IOCIHHIHIICRROCHORCHHCROHROOHR = uUID;
        this.ORIOIORHICCHHHCRRIROCHOHIIRCCO = bl;
        this.CHIHRHCICHCHRRRCICCCOIIRIIRHRI = bl2;
        this.RRRRORORHCOOCCCOHRROROIOCOCCRI = string;
        this.ROIRCRRHRIORORIHHORRRCRIRCRCCO = intConsumer;
        this.CRCCCIIOHOHROHICCRRCCRRCRORHIO = string2;
        this.IHCROHIICCCHHORIORRHCCCOCOROOI = string3;
    }
}

