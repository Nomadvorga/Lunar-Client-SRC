/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.authlib.properties.PropertyMap
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.PropertyMap;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CICIOCIOOCROCIORCRHOHHRRIOOHHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.IHIHROICRRHCROCIIIOOHIIHICORIH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.IROOICRHIOHHCHCHOCCRCROCRRCOHR;
import java.io.File;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;

public interface ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getPlayer();

    public void bridge$setPlayer(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getPlayerController();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO bridge$getWorld();

    public Optional<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> bridge$getPointedEntity();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getClientPacketListener();

    public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI bridge$getCurrentScreen();

    public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI bridge$getCurrentScreenOrRewind();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO bridge$getFontRenderer();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI bridge$getResourceManager();

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR bridge$getMcDefaultResourcePack();

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR bridge$getTextureManager();

    public IROOICRHIOHHCHCHOCCRCROCRRCOHR bridge$getSession();

    public PropertyMap bridge$getProfileProperties();

    public MinecraftSessionService bridge$getSessionService();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getGameRenderer();

    @Nullable
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getCurrentServerData();

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI bridge$getRenderItem();

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getSoundHandler();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=26)
    default public CRHICOOOCRHRIIHHOHHCRHICHIHROC bridge$getShaderManager() {
        throw new com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    public void bridge$setSession(IROOICRHIOHHCHCHOCCRCROCRRCOHR var1);

    public File bridge$getMcDataDir();

    public void bridge$displayScreen(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI var1);

    public void bridge$setCurrentScreenSilent(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI var1);

    public void bridge$openChat(String var1);

    public int bridge$displayWidth();

    public void bridge$setDisplayWidth(int var1);

    public int bridge$displayHeight();

    public void bridge$setDisplayHeight(int var1);

    public int bridge$logicalWidth();

    public int bridge$logicalHeight();

    public boolean bridge$unicode();

    public int bridge$getGuiScale();

    public void bridge$setGuiScale(int var1);

    public void bridge$updateFramebufferSize();

    public void bridge$loadWorld(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO var1);

    public void bridge$setWorldDirect(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO var1);

    public void bridge$refreshResources();

    public void bridge$shutdownMinecraftApplet();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getGameSettings();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    default public long bridge$getWindowId() {
        throw new RuntimeException("bridge$getWindowId() can only be called in Modern!");
    }

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO bridge$getWindow();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    default public void bridge$focusWindow() {
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getEntityRenderDispatcher();

    public long bridge$getSystemTime();

    public long bridge$getRealSystemTime();

    public IHIHROICRRHCROCIIIOOHIIHICORIH bridge$getTimer();

    public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getGuiIngame();

    public int bridge$getDebugFPS();

    public float bridge$getFrametime();

    default public float bridge$getGpuUtilization() {
        return -1.0f;
    }

    default public void bridge$enableGpuProfiling() {
    }

    default public void bridge$disableGpuProfiling() {
    }

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getMainRenderTarget();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getRenderViewEntity();

    public void bridge$setRenderViewEntity(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO bridge$getLevelRenderer();

    public boolean bridge$hasInGameFocus();

    public void bridge$setInGameFocus(boolean var1);

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI bridge$getTextureMap();

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI bridge$getTextureMapById(HHHIHHHCCHIORIOORIHOICHOORCOOR var1);

    public boolean bridge$isFullScreen();

    public void bridge$toggleFullscreen();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getEffectRenderer();

    public CICIOCIOOCROCIORCRHOHHRRIOOHHI bridge$getObjectMouseOver();

    public void bridge$submit(Runnable var1);

    public void bridge$schedule(Runnable var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getItemRenderer();

    public boolean bridge$isGamePaused();

    public boolean bridge$isDisplayCreated();

    public boolean bridge$isDisplayActive();

    public void bridge$setDisplayTitle(String var1);

    public void bridge$setRepeatEventsEnabled(boolean var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$lastServerData();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    @Nullable
    default public OHICCRROROHOORIOHHOIHIHHIRCOHC bridge$getRenderBuffers() {
        throw new RuntimeException("bridge$getRenderBuffers() can only be used in modern!");
    }

    default public Set<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> bridge$xrayBlocks() {
        return Collections.emptySet();
    }

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR bridge$getSelectedResourcePack();

    public List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> bridge$getAllSelectedPacks();

    public List<File> bridge$getClientResourcePacksFiles();

    public List<File> bridge$getServerResourcePacksFiles();

    public List<File> bridge$getAllBuiltInPacksFiles();

    @Nullable
    public String bridge$getBuiltInPackName(String var1);

    public Optional<InetSocketAddress> bridge$resolveAddress(String var1);

    public void bridge$connect(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1, HRRIHIOIRHRCOCIHRHIRIHRROCOOHI var2);

    public boolean bridge$isConnectedToRealms();

    public void bridge$updateDisplay();

    public boolean bridge$isWindowFocused();

    public boolean bridge$isFpsLimited();

    public COCIOCRRHIIRIROIHICIROOIIHCHIR bridge$getSkinManager();

    default public boolean bridge$renderChunkBorder() {
        return false;
    }

    default public void bridge$setRenderChunkBorder(boolean bl) {
    }

    public void bridge$setCurrentServer(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getIntegratedServer();

    public boolean bridge$isRunning();

    public boolean bridge$areResourcesLoaded();

    default public boolean bridge$hasOverlay() {
        return false;
    }

    public void bridge$processKeyboardAndMouse();

    public int bridge$getCreativeTab();

    public void bridge$setCreativeTab(int var1);

    public void bridge$clearLevel();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getLanguageManager();

    public void bridge$processRewindTick();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public void bridge$resizeDisplay();

    public void bridge$pickBlock();

    public void bridge$waitOnAllChunksRendering();

    public void bridge$renderToasts(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=30)
    default public void bridge$renderGuiRenderer(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
    }

    default public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, boolean bl) {
        this.bridge$overrideMainRenderTarget(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, bl, false);
    }

    public void bridge$overrideMainRenderTarget(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, boolean var2, boolean var3);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8)
    public void bridge$makePanorama(File var1, int var2, int var3);

    public int bridge$getProtocolVersion();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getSpectatedEntity();

    public void bridge$setSpectatedEntity(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1);

    public List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> bridge$getPieChartResults();

    public boolean bridge$isReducedDebugInfo();

    public boolean bridge$isMouseButtonDown(int var1);
}

