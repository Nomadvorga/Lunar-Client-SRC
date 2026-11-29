package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.math.Matrix4f;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.Component;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.CubeMap;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Panorama;
import net.minecraft.client.renderer.PanoramaRenderer;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.CardinalLighting.Type;
import net.minecraft.world.level.dimension.DimensionType.CardinalLightType;

public class CIHCCCICCIHOORHHIIORCHICRIROCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private float HCRHRIICRHRRRIHORRRCHHCRHRIIHC = 0.0F;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   private PanoramaRenderer RCCOHRHRIHHOROIIRHRROORHHCRRHC;

   public void RHHCIHRIHOIRICIIHRHIORHCCOIHCH() {
      this.CIHHIROOHHCCORIHHHRHRCHHCCIRHR();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
         Lighting.setupForFlatItems$v1_16_1();
      } else {
         Lighting var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            var1 = Minecraft.getInstance().gameRenderer.lighting$v26_2();
         } else {
            var1 = Minecraft.getInstance().gameRenderer.getLighting$v1_21_6();
         }

         var1.setupFor$v1_21_6(Entry.ITEMS_FLAT);
      }
   }

   public void HOCHRCORCIROOHCRHCCRHICIHORIHH() {
      this.CIHHIROOHHCCORIHHHRHRCHHCCIRHR();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         Lighting var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            var1 = Minecraft.getInstance().gameRenderer.lighting$v26_2();
         } else {
            var1 = Minecraft.getInstance().gameRenderer.getLighting$v1_21_6();
         }

         if (Minecraft.getInstance().level == null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               var1.updateLevel$v26_1(Type.DEFAULT);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
               var1.updateLevel$v1_21_11(CardinalLightType.DEFAULT);
            } else {
               var1.updateLevel$v1_21_6(false);
            }
         }

         var1.setupFor$v1_21_6(Entry.LEVEL);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         Lighting.setupLevel$v1_20_5();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         RenderSystem.setShaderLights$v1_19_3(Lighting.DIFFUSE_LIGHT_0$v1_19_3, Lighting.DIFFUSE_LIGHT_1$v1_19_3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.setShaderLights$v1_17_0(Lighting.DIFFUSE_LIGHT_0$v1_16_1, Lighting.DIFFUSE_LIGHT_1$v1_16_1);
      } else {
         Matrix4f var2 = new Matrix4f();
         var2.setIdentity();
         Lighting.setupLevel$v1_16_1(var2);
      }
   }

   public void RCOOCOHOIHHRIIOHCHCHHOCOHRHHOI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         Lighting.turnOff$v1_16_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
         Lighting.setupFor3DItems$v1_16_1();
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      List<Component> var2,
      double var3,
      double var5,
      double var7,
      float var9,
      boolean var10,
      boolean var11,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var12
   ) {
      PoseStack var13 = new PoseStack();
      var13.pushPose();
      var13.translate(var3, var5 + (double)var9, var7);
      Object var14;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         var14 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
            256
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         var14 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)MultiBufferSource.immediate$v1_21_0(
            Tesselator.getInstance().buffer$v1_21_0
         );
      } else {
         var14 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)MultiBufferSource.immediate$v1_16_1(
            Tesselator.getInstance().getBuilder$v1_16_1()
         );
      }

      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (Font)var1,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI)var12,
         var13,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var14,
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR(),
         var2,
         (Component)var2.get(0)
      );
      var14.bridge$endBatch();
      var13.popPose();
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      Component var2,
      double var3,
      double var5,
      double var7,
      float var9,
      boolean var10,
      boolean var11,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var12
   ) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, List.of(var2), var3, var5, var7, var9, var10, var11, var12);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2
   ) {
      PoseStack var3 = (PoseStack)var1.HOCOHICHOHIORIOCHOCOHOIRIOIORR();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         AvatarRenderState var10 = (AvatarRenderState)var2;
         if (var10.nameTag != null) {
            LevelRenderer var11 = Minecraft.instance.levelRenderer;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               var11.submitNodeStorage$v1_21_9
                  .submitNameTag$v26_2(
                     var3,
                     var10.nameTagAttachment,
                     0,
                     var10.nameTag,
                     !var10.isDiscrete,
                     var10.lightCoords$v1_21_9,
                     var11.levelRenderState$v26_1.cameraRenderState
                  );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICORRHIHHCCRORORIROOORCOICOIOH()
                  .submitNameTag$v26_1(
                     var3,
                     var10.nameTagAttachment,
                     0,
                     var10.nameTag,
                     !var10.isDiscrete,
                     var10.lightCoords$v1_21_9,
                     var10.distanceToCameraSq,
                     var11.levelRenderState$v26_1.cameraRenderState
                  );
            } else {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICORRHIHHCCRORORIROOORCOICOIOH()
                  .submitNameTag$v1_21_9(
                     var3,
                     var10.nameTagAttachment,
                     0,
                     var10.nameTag,
                     !var10.isDiscrete,
                     var10.lightCoords$v1_21_9,
                     var10.distanceToCameraSq,
                     var11.levelRenderState$v1_21_9.cameraRenderState
                  );
            }
         }
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)Minecraft.getInstance()
            .getEntityRenderDispatcher();
         String var5 = var2.bridge$getSkinType();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.bridge$getSkinMap()
            .get(var5);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            if (var2.bridge$getNameTagAttachment() == null) {
               return;
            }
         } else if (!((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var6)
            .bridge$shouldShowName((AbstractClientPlayer)var2)) {
            return;
         }

         MultiBufferSource var7 = (MultiBufferSource)var1.CCRIIOCIROOCIOOORCOHIOORHRHHCC().orElseThrow();
         int var8 = (Integer)var1.HIOCIIIIORROOROIHOIORRIRRROHOC().orElseThrow();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var6)
               .bridge$renderNameTag$v1_21_2((AvatarRenderState)var2, ((AvatarRenderState)var2).nameTag, var3, var7, var8);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            AbstractClientPlayer var9 = (AbstractClientPlayer)var2;
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var6)
               .bridge$renderNameTag$v1_20_5(var9, var9.getDisplayName(), var3, var7, var8, 0.0F);
         } else {
            AbstractClientPlayer var12 = (AbstractClientPlayer)var2;
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var6)
               .bridge$renderNameTag$v1_16_1(var12, var12.getDisplayName(), var3, var7, var8);
         }
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      boolean var2
   ) {
      Minecraft var3 = Minecraft.getInstance();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (this.RCCHHHCRHOIRHOICHRHHIHHCRROCOH()) {
            Screen var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? var3.gui.screen$v26_2 : var3.screen$v1_16_1;
            if (var8 != null) {
               GuiGraphicsExtractor var9 = (GuiGraphicsExtractor)var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow();
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR)var8)
                  .bridge$extractPanorama$v26_1(var9, var3.deltaTracker$v1_21_2.getGameTimeDeltaTicks());
               if (var2) {
                  var9.blurBeforeThisStratum();
               }
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if (this.RCCHHHCRHOIRHOICHRHHIHHCRROCOH()) {
            if (var3.screen$v1_16_1 != null) {
               GuiGraphics var7 = (GuiGraphics)var1.OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow();
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR)var3.screen$v1_16_1)
                  .bridge$renderPanorama$v1_20_5(var7, var3.deltaTracker$v1_21_2.getGameTimeDeltaTicks());
               if (var2) {
                  var7.blurBeforeThisStratum$v1_21_6();
               }
            }
         }
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var4 = var1.IRORIORIHOIRRIOCCOOCCHHOIOHHHC()
            .RCHHRCHROICOHCCCHIIHOIHRCIHORO()
            .OCIIRCIIRRIOCCHRHIICIIOROHCOCO();
         float var5 = var4.IOHHHIRRHCOHIHRIICIHICHCHHCRIH();
         if (var5 > this.HCRHRIICRHRRRIHORRRCHHCRHRIIHC) {
            var5 -= this.HCRHRIICRHRRRIHORRRCHHCRHRIIHC;
         }

         this.HCRHRIICRHRRRIHORRRCHHCRHRIIHC = var4.IOHHHIRRHCOHIHRIICIHICHCHHCRIH();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            GuiGraphics var10 = (GuiGraphics)var4.OIHOHRIOIHCCHHHRCHCHICOROORROI()
               .orElseGet(
                  () -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)GuiGraphics.newInstance$v1_20_0(
                        var3,
                        (BufferSource)var4.CCRIIOCIROOCIOOORCOHIOORHRHHCC()
                           .orElseGet(
                              () -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var3.renderBuffers$v1_16_1()
                                    .bufferSource$v1_16_1()
                           )
                     )
               );
            Screen.PANORAMA$v1_20_5.render$v1_20_5(var10, var3.window.width, var3.window.height, 1.0F, var5);
            if (var2) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                  var3.gameRenderer.processBlurEffect$v1_20_5(var4.IOHHHIRRHCOHIHRIICIHICHCHHCRIH());
               } else {
                  var3.gameRenderer.processBlurEffect$v1_21_2();
               }
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
               var3.getMainRenderTarget$v1_16_1().bindWrite$v1_16_1(false);
            }
         } else {
            if (this.RCCOHRHRIHHOROIIRHRROORHHCRRHC == null) {
               RROHRHCCHOHRRRCIOHHIICIRHRICCC var6 = RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI(
                  "minecraft", "textures/gui/title/background/panorama"
               );
               this.RCCOHRHRIHHOROIIRHRROORHHCRRHC = new PanoramaRenderer(new CubeMap((Identifier)var6));
            }

            this.RCCOHRHRIHHOROIIRHRROORHHCRRHC.render$v1_16_1(var5, 1.0F);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   private boolean RCCHHHCRHOIRHOICHRHHIHHCRROCOH() {
      Identifier var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
         var1 = PanoramaRenderer.PANORAMA_OVERLAY$v1_20_5;
      } else {
         var1 = Panorama.PANORAMA_OVERLAY;
      }

      AbstractTexture var2 = Minecraft.getInstance().textureManager.getTexture(var1);
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? var2 != null && var2.texture$v26_3 != null : var2 != null && var2.texture$v1_21_5 != null;
   }

   public void CIHHIROOHHCCORIHHHRHRCHHCCIRHR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         Lighting.turnBackOn$v1_16_1();
      }
   }

   public void OICROIOHIRCRRIICRIOHHRRCOCIHII() {
      this.CIHHIROOHHCCORIHHHRHRCHHCCIRHR();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
         Lighting.setupForEntityInInventory$v1_17_0();
      }
   }
}
