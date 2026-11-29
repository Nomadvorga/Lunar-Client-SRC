package com.moonsworth.lunar.modern.optifine.wrapper;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.optifine.Config;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 7
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   public boolean hasDynamicFov() {
      return Config.isDynamicFov();
   }

   public boolean hasSmoothBiomes() {
      return Config.isSmoothBiomes();
   }

   public boolean hasCustomColors() {
      return Config.isCustomColors();
   }

   public boolean hasCustomSky() {
      return Config.isCustomSky();
   }

   public boolean hasCustomFonts() {
      return Config.isCustomFonts();
   }

   public boolean hasCustomItems() {
      return Config.isCustomItems();
   }

   public boolean hasShowCapes() {
      return Config.isShowCapes();
   }

   public boolean hasConnectedTextures() {
      return Config.isConnectedTextures();
   }

   public boolean hasNaturalTextures() {
      return Config.isNaturalTextures();
   }

   public boolean hasConnectedTexturesFancy() {
      return Config.isConnectedTexturesFancy();
   }

   public boolean hasFastRender() {
      return Config.isFastRender();
   }

   public boolean hasTranslucentBlocksFancy() {
      return false;
   }

   public boolean hasShaders() {
      return Config.isShaders();
   }

   public boolean hasAntiAliasing() {
      return Config.isAntialiasing();
   }

   public int getAntialiasingLevel() {
      return Config.antialiasingLevel;
   }

   public boolean isZooming() {
      return Config.zoomMode;
   }

   public void setZooming(boolean var1) {
      Config.zoomMode = var1;
   }

   public void setFastRender(boolean var1) {
      Minecraft.getInstance().options.ofFastRender = var1;
   }

   public void setAntialiasingLevel(int var1) {
      Config.antialiasingLevel = var1;
   }

   public void setRenderRegions(boolean var1) {
      Config.gameSettings.ofRenderRegions = var1;
   }

   public boolean getRenderRegions() {
      return Config.gameSettings.ofRenderRegions;
   }

   public boolean isWeatherEnabled() {
      return Config.isWeatherEnabled();
   }

   public void updateFramebufferSize() {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$getMainRenderTarget()
         .bridge$createBindFramebuffer(
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$displayWidth(),
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$displayHeight()
         );
   }

   public void updateLevelRenderer() {
      Minecraft var1 = Minecraft.getInstance();
      var1.levelRenderer.resize(var1.window.width, var1.window.height);
      var1.levelRenderer.allChanged();
   }

   public boolean isFogOff() {
      return Config.isFogOff();
   }
}
