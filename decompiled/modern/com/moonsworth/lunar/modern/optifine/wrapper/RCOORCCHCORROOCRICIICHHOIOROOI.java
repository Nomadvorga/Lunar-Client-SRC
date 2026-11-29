package com.moonsworth.lunar.modern.optifine.wrapper;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.optifine.Config;
import net.optifine.CustomColors;
import net.optifine.util.TextureUtils;

public class RCOORCCHCORROOCRICIICHHOIOROOI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI {
   private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH CHHHOCCCCCHRICOIIOIIOIHIHOHHHR;
   private final OCHHHRRCORHOOIICIROCOCIORICCOH IIOIHOHHCIOIIOIHCOHORIIIHIHHIH;
   private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR OCCIORHRRHHRCIIRCIRCIROIIRCCOO;
   private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RCOORCCHCORROOCRICIICHHOIOROOI CCOCRIICRHORRICRIRIOCRHCHCCIIR;
   private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.CCCRIROROCORHRRIIOCIOHRCROIOHH RIHCOROIRICCHROCCHCRIIRHCORORO;
   private boolean reloading;

   public RCOORCCHCORROOCRICIICHHOIOROOI() {
      try {
         Class.forName("net.optifine.Config");
      } catch (ClassNotFoundException var2) {
         Class.forName("Config");
      }

      this.CHHHOCCCCCHRICOIIOIIOIHIHOHHHR = new RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      this.IIOIHOHHCIOIIOIHCOHORIIIHIHHIH = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR();
      this.OCCIORHRRHHRCIIRCIRCIROIIRCCOO = new CIHOHRHCCIIHROIICOIICCHCHRHHOH();
      this.CCOCRIICRHORRICRIRIOCRHCHCCIIR = new ORHIICHHOORORCHROCCICIIICCRHHI();
      this.RIHCOROIRICCHROCCHCRIIRHCORORO = new OROIHROHIRIOOOCCICOOOICHRCOCHI();
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> getCustomItems() {
      return Config.isCustomItems() ? Optional.of(this.OCCIORHRRHHRCIIRCIRCIROIIRCCOO) : Optional.empty();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.CCCRIROROCORHRRIIOCIOHRCROIOHH getConnectedTextures() {
      return this.RIHCOROIRICCHROCCHCRIIRHCORORO;
   }

   public int getBossTextColor(int var1) {
      return !this.CHHHOCCCCCHRICOIIOIIOIHIHOHHHR.hasCustomColors() ? var1 : CustomColors.getBossTextColor(var1);
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RCOORCCHCORROOCRICIICHHOIOROOI> getCustomColors() {
      return Config.isCustomColors() ? Optional.of(this.CCOCRIICRHORRICRIRIOCRHCHCCIIR) : Optional.empty();
   }

   public void waitOnAllChunksRendering(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      ((Minecraft)var1).levelRenderer.loadVisibleChunksCounter = 0;
   }

   public void callSpriteUpdate(OHOICORIHCIHIRCCHHCIRHIIICOOIH var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         ((TextureAtlasSprite)var1).setTextureAtlas$v1_19_3(TextureUtils.getTextureMapBlocks());
      }

      ((TextureAtlasSprite)var1).update(Minecraft.getInstance().getResourceManager());
   }

   public void updateMultiTextureSprite(OHOICORIHCIHIRCCHHCIRHIIICOOIH var1) {
      if (Config.isMultiTexture()) {
         TextureAtlasSprite var2 = (TextureAtlasSprite)var1;
         if (var2.spriteSingle != null) {
            var2.bindSpriteTexture();
            var2.spriteSingle.uploadFirstFrame();
         }
      }
   }

   @Generated
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH getConfig() {
      return this.CHHHOCCCCCHRICOIIOIIOIHIHOHHHR;
   }

   @Generated
   public OCHHHRRCORHOOIICIROCOCIORICCOH getShaders() {
      return this.IIOIHOHHCIOIIOIHCOHORIIIHIHHIH;
   }

   @Generated
   public boolean isReloading() {
      return this.reloading;
   }

   @Generated
   public void setReloading(boolean var1) {
      this.reloading = var1;
   }
}
