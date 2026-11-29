/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC;

import com.lunarclient.common.v1.LunarClientVersion;
import com.lunarclient.common.v1.MinecraftVersion;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.common.v1.Vector3f;
import com.lunarclient.websocket.screenshot.v1.Dimensions;
import com.lunarclient.websocket.screenshot.v1.ExtraScreenshotData;
import com.lunarclient.websocket.screenshot.v1.Perspective;
import com.lunarclient.websocket.screenshot.v1.PlayerState;
import com.lunarclient.websocket.screenshot.v1.RecordScreenshotRequest;
import com.lunarclient.websocket.screenshot.v1.ScreenshotMessage;
import com.lunarclient.websocket.screenshot.v1.ScreenshotPlayer;
import com.lunarclient.websocket.screenshot.v1.Weather;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.IROOICRHIOHHCHCHOCCRCROCRRCOHR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.function.Function;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageOutputStream;
import lombok.Generated;
import mchorse.emoticons.capabilities.cosmetic.EmoteController;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends Thread {
    private static final String HRORROCCCHOHHHHHROROIOHCCIIROR = "javax_imageio_png_1.0";
    private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CCRRHOHCCCRICCIHRRRRROIHCIROOO;
    private int[] CRIHCOOICIHOICOCICOOHOIHHHCOII;
    private final int IICCHRHCOHICORIIOHHRHHHHIHOROR;
    private final int IOOROROCOIIIHHHIIRCORRHRORORRO;
    private final com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIICRCOHCHROCIHOORRCCOOCHHRIIO;
    private final File ORIOIOHRHRRIRICRCIHHOCIICHRRIH;
    private boolean HHROIRCOHROROHHOIOCRROCIHCICII;
    private final Function<int[], BufferedImage> CROIOIHCIIHICOIHIIIHCHIHHCIOIH;
    private final Runnable OOORRIIHHRHIOHIRRCICOOHIOICCCC;

    @Override
    public void run() {
        BufferedImage bufferedImage;
        int n;
        int n2;
        int n3;
        int[] nArray = this.CRIHCOOICIHOICOCICOOHOIHHHCOII;
        for (int i = 0; i < nArray.length; ++i) {
            n3 = nArray[i];
            n2 = n3 & 0xFF;
            n = n3 & 0xFF00;
            int n4 = n3 & 0xFF0000;
            nArray[i] = n2 << 16 | n | n4 >> 16;
        }
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CRIHCOOICIHOICOCICOOHOIHHHCOII, this.IICCHRHCOHICORIIOHHRHHHHIHOROR, this.IOOROROCOIIIHHHIIRCORRHRORORRO);
        if (this.CROIOIHCIIHICOIHIIIHCHIHHCIOIH != null) {
            bufferedImage = this.CROIOIHCIIHICOIHIIIHCHIHHCIOIH.apply(this.CRIHCOOICIHOICOCICOOHOIHHHCOII);
        } else if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().OCCICOHIOIHOIIIIOCICIHCRIIHIHI()) {
            bufferedImage = new BufferedImage(this.RIICRCOHCHROCIHOORRCCOOCHHRIIO.bridge$framebufferWidth(), this.RIICRCOHCHROCIHOORRCCOOCHHRIIO.bridge$framebufferHeight(), 1);
            for (n2 = n3 = this.RIICRCOHCHROCIHOORRCCOOCHHRIIO.bridge$framebufferTextureHeight() - this.RIICRCOHCHROCIHOORRCCOOCHHRIIO.bridge$framebufferHeight(); n2 < this.RIICRCOHCHROCIHOORRCCOOCHHRIIO.bridge$framebufferTextureHeight(); ++n2) {
                for (n = 0; n < this.RIICRCOHCHROCIHOORRCCOOCHHRIIO.bridge$framebufferWidth(); ++n) {
                    bufferedImage.setRGB(n, n2 - n3, this.CRIHCOOICIHOICOCICOOHOIHHHCOII[n2 * this.RIICRCOHCHROCIHOORRCCOOCHHRIIO.bridge$framebufferTextureWidth() + n]);
                }
            }
        } else {
            bufferedImage = new BufferedImage(this.IICCHRHCOHICORIIOHHRHHHHIHOROR, this.IOOROROCOIIIHHHIIRCORRHRORORRO, 1);
            bufferedImage.setRGB(0, 0, this.IICCHRHCOHICORIIOHHRHHHHIHOROR, this.IOOROROCOIIIHHHIIRCORRHRORORRO, this.CRIHCOOICIHOICOCICOOHOIHHHCOII, 0, this.IICCHRHCOHICORIIOHHRHHHHIHOROR);
        }
        try {
            if (!this.HHROIRCOHROROHHOIOCRROCIHCICII) {
                this.ORIOIOHRHRRIRICRCIHHOCIICHRRIH.getParentFile().mkdirs();
                ImageIO.write((RenderedImage)bufferedImage, "png", this.ORIOIOHRHRRIRICRCIHHOCIICHRRIH);
                this.OOORRIIHHRHIOHIRRCICOOHIOICCCC.run();
                return;
            }
            UUID uUID = UUID.randomUUID();
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage, uUID);
            if (this.CCRRHOHCCCRICCIHRRRRROIHCIROOO != null) {
                TextComponent.Builder builder;
                String string;
                String string2 = this.ORIOIOHRHRRIRICRCIHHOCIICHRRIH.getName();
                if (this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.IRRIIIRHHOIRIRCHOHHHCIROHIIRRR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                    string = this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("savedAndCopiedScreenshot", new Object[0]);
                    com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHCOHRIHROHHICHRHIIOOHCIIOIH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(bufferedImage);
                } else {
                    string = this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("savedScreenshot", new Object[0]);
                }
                TextComponent.Builder builder2 = Component.text();
                builder2.append(Component.text(string).decorate(TextDecoration.UNDERLINED));
                TextComponent.Builder builder3 = (TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)Component.text().decorate(TextDecoration.BOLD)).color(NamedTextColor.GOLD)).content(" [" + this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("open", new Object[0]) + "]").clickEvent(ClickEvent.openFile(this.ORIOIOHRHRRIRICRCIHHOCIICHRRIH.getCanonicalPath()))).hoverEvent(HoverEvent.showText(Component.text(string2)));
                builder2.append(builder3);
                if (!COIRICIRIIORIRCORHOHICHOHHHRHO.ROICCHCIICCCCRRIHCIHHHRHOIIIHC && this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.RCRROIHIRCHHCHOOICIHHOOOHHOOHI().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                    builder = (TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)Component.text().decorate(TextDecoration.BOLD)).color(NamedTextColor.BLUE)).content(" [" + this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("copy", new Object[0]) + "]").clickEvent(ClickEvent.runCommand(this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.HRHICIRRCOCCCHHCROHIHRORRCCCHI() + "_copy " + string2))).hoverEvent(HoverEvent.showText(Component.text(this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("copyTheScreenshot", new Object[0]))));
                    builder2.append(builder);
                }
                if (this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.COIRIOCCRHHROIROICCRRHHIIIIRCR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                    builder = (TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)Component.text().decorate(TextDecoration.BOLD)).color(NamedTextColor.GREEN)).content(" [" + this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("upload", new Object[0]) + "]").clickEvent(ClickEvent.runCommand(this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.HRHICIRRCOCCCHHCROHIHRORRCCCHI() + " " + string2 + " " + String.valueOf(uUID)))).hoverEvent(HoverEvent.showText(Component.text(this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("uploadTo", new Object[0])).append(Component.text("Lunar Screenshots & open", (TextColor)NamedTextColor.GREEN))));
                    builder2.append(builder);
                }
                if (this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.HCRHRHCROIHCCRHOHCCOHHOCRCHIRC().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                    builder = (TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)((TextComponent.Builder)Component.text().decorate(TextDecoration.BOLD)).color(NamedTextColor.AQUA)).content(" [" + this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("tweet", new Object[0]) + "]").clickEvent(ClickEvent.runCommand(this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.HRHICIRRCOCCCHHCROHIHRORRCCCHI() + "_tweet " + string2))).hoverEvent(HoverEvent.showText(Component.text(this.CCRRHOHCCCRICCIHRRRRROIHCIROOO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("uploadTo", new Object[0])).append(Component.text("Lunar Screenshots & Tweet", (TextColor)NamedTextColor.AQUA))));
                    builder2.append(builder);
                }
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$getChatGUI().bridge$addMessage(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asBridge((Component)builder2.build())));
            }
            this.OOORRIIHHRHIOHIRRCICOOHIOICCCC.run();
        }
        catch (IOException iOException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.warn("Couldn't save screenshot", iOException);
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BufferedImage bufferedImage, UUID uUID) {
        ImageWriter imageWriter = ImageIO.getImageWritersByFormatName("png").next();
        ImageWriteParam imageWriteParam = imageWriter.getDefaultWriteParam();
        try {
            IIOMetadata iIOMetadata = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(imageWriter, imageWriteParam, bufferedImage, uUID);
            try (ImageOutputStream imageOutputStream = ImageIO.createImageOutputStream(this.ORIOIOHRHRRIRICRCIHHOCIICHRRIH);){
                if (imageOutputStream == null) {
                    throw new IOException("Failed to create image output stream: " + this.ORIOIOHRHRRIRICRCIHHOCIICHRRIH.getAbsolutePath());
                }
                imageWriter.setOutput(imageOutputStream);
                imageWriter.write(iIOMetadata, new IIOImage(bufferedImage, null, iIOMetadata), imageWriteParam);
            }
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Save Screenshot with Metadata");
            ImageIO.write((RenderedImage)bufferedImage, "png", this.ORIOIOHRHRRIRICRCIHHOCIICHRRIH);
        }
    }

    private IIOMetadata CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ImageWriter imageWriter, ImageWriteParam imageWriteParam, BufferedImage bufferedImage, UUID uUID) {
        Object object;
        Object object2;
        ImageTypeSpecifier imageTypeSpecifier = ImageTypeSpecifier.createFromBufferedImageType(1);
        IIOMetadata iIOMetadata = imageWriter.getDefaultImageMetadata(imageTypeSpecifier, imageWriteParam);
        if (iIOMetadata.isReadOnly() || !iIOMetadata.isStandardMetadataFormatSupported()) {
            throw new IllegalArgumentException("The writer does not support metadata!");
        }
        IIOMetadataNode iIOMetadataNode = new IIOMetadataNode("tEXt");
        ExtraScreenshotData extraScreenshotData = ExtraScreenshotData.newBuilder().setMcVersion(MinecraftVersion.newBuilder().setEnum(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().getId())).setLunarVersion(LunarClientVersion.newBuilder().setGitBranch(com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC).setGitCommit(com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHHCOCIHRROHCHIIIHROHORICROO).setSemver(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHICICIIIHIRCRIIIIHHROHHOIOORR())).setLocation(com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IORRCIHOOHOORIORIHCHCOIIHROHOR()).build();
        IROOICRHIOHHCHCHOCCRCROCRRCOHR iROOICRHIOHHCHCHOCCRCROCRRCOHR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession();
        com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OHRIIIRRHCIHROHICRHROCHRRORRRI();
        ScreenshotMessage.Builder builder = ScreenshotMessage.newBuilder().setAuthor(UuidAndUsername.newBuilder().setUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null ? new UUID(0L, 0L) : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHOCHHIRIOHRROOHICCRIROIIROCRR())).setUsername(iROOICRHIOHHCHCHOCCRCROCRRCOHR == null ? "unknown" : iROOICRHIOHHCHCHOCCRCROCRRCOHR.bridge$getUsername())).setPerspective(this.RRHOROCHIOOIOIIICCOHHHCHOCOCRH(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGameSettings().bridge$getThirdPersonView())).setHasHud(!OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGameSettings().bridge$isHideGui());
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC != null && iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
            builder.addAllStates(this.OHICCRROROHOORIOHHOIHIHHIRCOHC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC)).setLocalId(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(uUID)).setYaw(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getRotationYawHead()).setPitch((float)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getRotationPitch()).setHealth(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getHealth()).setMaxHealth(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getMaxHealth()).setFoodLevel(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getFoodStats().bridge$getFoodLevel()).setSaturationLevel(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getFoodStats().bridge$getSaturationLevel());
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().OHHRICRHIRIHIHOCIHCRCHOHHCCRCH().HCOCHIOOORRRCRIRHORORHOHRHCIII().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                object2 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.fromBiomeBridgeOrNull(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRICRRRRCICCOHOOOCCHOOROIHCRCH());
                if (object2 != null) {
                    builder.setBiome("minecraft:" + ((com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)object2)).getResourceLocation());
                } else {
                    builder.setBiome(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRICRRRRCICCOHOOOCCHOOROIHCRCH().bridge$getBiomeName());
                }
                object = new ArrayList();
                for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 : iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getPlayerEntities()) {
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == cRRRHIIOROHIIOHRHHHRHOHIHCROHC2) {
                        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGameSettings().bridge$getThirdPersonView() == 0) continue;
                        object.add(this.RRHICHRIRRRCORIIIOICHIOIROCCRO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2));
                        continue;
                    }
                    if (!(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2) <= 100.0) || !OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getLevelRenderer().bridge$isVisible(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.bridge$getBoundingBoxForCulling())) continue;
                    object.add(this.RRHICHRIRRRCORIIIOICHIOIROCCRO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC2));
                }
                builder.addAllPlayers((Iterable<? extends ScreenshotPlayer>)object).setDimension(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getDimensionKey()).setPos(Vector3f.newBuilder().setX((float)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosX()).setY((float)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosY()).setZ((float)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosZ())).setDayTime(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getDayTime()).setWeather(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$isThundering() ? Weather.WEATHER_THUNDER : (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$isRaining() ? (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$isSnowing(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getBlockPos()) ? Weather.WEATHER_SNOW : Weather.WEATHER_RAIN) : Weather.WEATHER_CLEAR));
            }
        } else {
            builder.setBiome("unknown").addAllPlayers(List.of()).setDimension("unknown").setYaw(0.0f).setPitch(0.0f).setPos(Vector3f.newBuilder().build()).setDayTime(0L).setWeather(Weather.WEATHER_UNSPECIFIED);
        }
        object2 = builder.build();
        object = Base64.getEncoder();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iIOMetadataNode, "lc_1", ((Base64.Encoder)object).encodeToString(object2.toByteArray()));
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iIOMetadataNode, "lc_2", ((Base64.Encoder)object).encodeToString(extraScreenshotData.toByteArray()));
        IIOMetadataNode iIOMetadataNode2 = new IIOMetadataNode("javax_imageio_png_1.0");
        iIOMetadataNode2.appendChild(iIOMetadataNode);
        iIOMetadata.mergeTree("javax_imageio_png_1.0", iIOMetadataNode2);
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC() != null && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO() != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().ORIRHCHHIIIRHHIICOHHIRCIOHHCRO().IIHCHHHCORRRIIHOHCOOOCRHIOROHC().recordScreenshot(null, RecordScreenshotRequest.newBuilder().setScreenshot(object2.toBuilder().setSize(Dimensions.newBuilder().setWidth(bufferedImage.getWidth()).setHeight(bufferedImage.getHeight()))).build(), recordScreenshotResponse -> {});
        }
        return iIOMetadata;
    }

    private Perspective RRHOROCHIOOIOIIICCOHHHCHOCOCRH(int n) {
        return switch (n) {
            case 0 -> Perspective.PERSPECTIVE_FIRST;
            case 1 -> Perspective.PERSPECTIVE_BACK;
            case 2 -> Perspective.PERSPECTIVE_FRONT;
            default -> Perspective.PERSPECTIVE_UNSPECIFIED;
        };
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IIOMetadataNode iIOMetadataNode, String string, String string2) {
        IIOMetadataNode iIOMetadataNode2 = new IIOMetadataNode("tEXtEntry");
        iIOMetadataNode2.setAttribute("keyword", string);
        iIOMetadataNode2.setAttribute("value", string2);
        iIOMetadataNode.appendChild(iIOMetadataNode2);
    }

    private ScreenshotPlayer RRHICHRIRRRCORIIIOICHIOIROCCRO(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        ScreenshotPlayer.Builder builder = ScreenshotPlayer.newBuilder().setPlayer(UuidAndUsername.newBuilder().setUsername(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getName()).setUuid(OCHHHHHRIHRHHOORORCIHOOOIOHIRC.OORHCRIROIRCRHHOHIORRHIIHHOIRH(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID()))).addAllStates(this.OHICCRROROHOORIOHHOIHIHHIRCOHC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC)).addAllCosmetics((Iterable<? extends Integer>)this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(cRRRHIIOROHIIOHRHHHRHOHIHCROHC));
        this.COCIOCRRHIIRIROIHICIROOIIHCHIR(cRRRHIIOROHIIOHRHHHRHOHIHCROHC).ifPresent(builder::setEmote);
        return builder.build();
    }

    private List<PlayerState> OHICCRROROHOORIOHHOIHIHHIRCOHC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSleeping()) {
            return List.of(PlayerState.PLAYER_STATE_SLEEPING);
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isElytraFlying()) {
            return List.of(PlayerState.PLAYER_STATE_ELYTRA_FLYING);
        }
        ArrayList<PlayerState> arrayList = new ArrayList<PlayerState>();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isFlying()) {
            arrayList.add(PlayerState.PLAYER_STATE_FLYING);
        } else if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSprinting()) {
            arrayList.add(PlayerState.PLAYER_STATE_SPRINTING);
        } else if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isVisiblyCrouching()) {
            arrayList.add(PlayerState.PLAYER_STATE_SNEAKING);
        } else if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSwimming()) {
            arrayList.add(PlayerState.PLAYER_STATE_SWIMMING);
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isRiding()) {
            arrayList.add(PlayerState.PLAYER_STATE_RIDING);
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isJumping()) {
            arrayList.add(PlayerState.PLAYER_STATE_JUMPING);
        } else if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getFallDistance() > 1.0) {
            arrayList.add(PlayerState.PLAYER_STATE_FALLING);
        }
        if (arrayList.isEmpty()) {
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRIRROCOOOIICCOOORRRRRCOHCIOOO() > 0.25) {
                arrayList.add(PlayerState.PLAYER_STATE_WALKING);
            } else {
                arrayList.add(PlayerState.PLAYER_STATE_STANDING);
            }
        }
        return arrayList;
    }

    private IntArrayList OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        List<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO> list = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HOCCCRICHOCIOIOHROCCRCCOHRIOHC().RHOOCIRCIOICHIOOOCHOIHRRROIIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID());
        if (list == null) {
            return new IntArrayList(0);
        }
        IntArrayList intArrayList = new IntArrayList(list.size());
        for (com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO : list) {
            intArrayList.add((int)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RHHHIHROCHIIHOIHRCCRCRIHCHCROC().CIHIOHCCIRCOCCRIHCHHOHCCHHRHRI());
        }
        return intArrayList;
    }

    private OptionalInt COCIOCRRHIIRIROIHICIROOIIHCHIR(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        EmoteController emoteController = (EmoteController)EmoteController.get(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (emoteController != null && emoteController.emote != null) {
            String string = emoteController.emote.name;
            for (Map.Entry entry : OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.IOCIHCIRCIOORCRRHHHRHIOCHRCHCO.entrySet()) {
                if (!((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)entry.getValue()).getId().equals(string)) continue;
                return OptionalInt.of((Integer)entry.getKey());
            }
        }
        return OptionalInt.empty();
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, int[] nArray, int n, int n2, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, File file, boolean bl, Function<int[], BufferedImage> function, Runnable runnable) {
        super();
        this.CCRRHOHCCCRICCIHRRRRROIHCIROOO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        this.CRIHCOOICIHOICOCICOOHOIHHHCOII = nArray;
        this.IICCHRHCOHICORIIOHHRHHHHIHOROR = n;
        this.IOOROROCOIIIHHHIIRCORRHRORORRO = n2;
        this.RIICRCOHCHROCIHOORRCCOOCHHRIIO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.ORIOIOHRHRRIRICRCIHHOCIICHRRIH = file;
        this.HHROIRCOHROROHHOIOCRROCIHCICII = bl;
        this.CROIOIHCIIHICOIHIIIHCHIHHCIOIH = function;
        this.OOORRIIHHRHIOHIRRCICOOHIOICCCC = runnable;
    }
}

