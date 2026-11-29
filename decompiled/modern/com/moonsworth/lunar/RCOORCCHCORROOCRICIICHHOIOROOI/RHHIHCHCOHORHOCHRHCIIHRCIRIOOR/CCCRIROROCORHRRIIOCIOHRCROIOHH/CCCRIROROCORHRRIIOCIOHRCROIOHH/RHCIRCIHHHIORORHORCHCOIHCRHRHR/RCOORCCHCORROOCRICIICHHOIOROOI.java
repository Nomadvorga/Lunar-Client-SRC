package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.util.HCCOOCCICRRRICHIIIRRCOROCORIHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.TextComponent.Builder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.gui.Font.PreparedText;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.LightCoordsUtil;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public class RCOORCCHCORROOCRICIICHHOIOROOI {
   private static final boolean COHRRICOHCOIOIHOHCIHHIOHROIHCC = false;
   public static final Component RHIRIHCIOHCOCCRICCOIRHOORCHCIH = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
      .HOHCICRCRCCOIHRHIRCRROIORCCHII("   ");
   public static final com.moonsworth.lunar.lib.adventure.text.Component OOICIHHHCOORICIOCHIHCHCIOCHOOR = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
      (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RHIRIHCIOHCOCCRICCOIRHOORCHCIH
   );
   private static final int HHIIRIIRCIOCOHIROOOROOCHHROROR;
   private static final int IOCHIIIIOOIIHICHHOOORRORICORRI;
   private static final int CCOCCORHCHORHCHIHCOIRRCOHIHCCR;
   private static final int ICRHRCHCIOHRHRCOOCHRCCCHRCCOIO;

   public static void init() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               RCOORCCHCORROOCRICIICHHOIOROOI::CIHOHRHCCIIHROIICOIICCHCHRHHOH,
               1
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   private static void CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0
   ) {
      if (!var0.isCancelled()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1 = var0.CICIHICOCHORRIIROCIOHRIRICROII();
         if (var1 != null) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHORHHIOCCIRHRCORCIRCIOCHICHRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .RHRHHICROIOIICRIIIOOOORIOCHHCR();
            if (var1 == OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()
               && var2.isEnabled()
               && (Boolean)var2.IIOROIHIIHRIHIHCROCRHHHHIIRCHH().get()) {
               List var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$getPassengers();

               for (int var4 = 0; var4 < var3.size(); var4++) {
                  if (!((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3.get(var4))
                     .bridge$isTextDisplay()) {
                     var0.setCancelled(true);
                     return;
                  }
               }
            }

            if (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1)) {
               int var7 = -1;

               for (int var8 = 0; var8 < var0.IOICROCCIOOHOCOORHRICIIIIHOIHH(); var8++) {
                  if (RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var0.CCOCOHOCHICRCRIIHROCRCHROICICH(var8))) {
                     var7 = var8;
                     break;
                  }
               }

               if (var7 != -1) {
                  boolean var9 = HORHHICRICRIRORRRICCCOOHOHHIHI(var1);
                  boolean var5 = RROHRHCCHOHRRRCIOHHIICIRHRICCC(var1);
                  Builder var6 = com.moonsworth.lunar.lib.adventure.text.Component.text();
                  if (var9) {
                     var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(HHIIRIIRCIOCOHIROOOROOCHHROROR, true);
                     var6.append(OOICIHHHCOORICIOCHIHCHCIOCHOOR);
                  }

                  var6.append(var0.HRRHIRHIICRICHHIORIORIORRRIHRC(var7));
                  if (var5) {
                     var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(IOCHIIIIOOIIHICHHOOORRORICORRI, true);
                     var6.append(OOICIHHHCOORICIOCHIHCHCIOCHOOR);
                  }

                  var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var6.build());
                  var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     CCOCCORHCHORHCHIHCOIRRCOHIHCCR,
                     Minecraft.getInstance()
                           .font
                           .width(
                              (FormattedText)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                                 var0.HRRHIRHIICRICHHIORIORIORRRIHRC(var7)
                              )
                           )
                        * 2
                  );
                  var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICRHRCHCIOHRHRCOOCHRCCCHRCCOIO, var7);
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI var0,
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      boolean var2 = (Boolean)var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(HHIIRIIRCIOCOHIROOOROOCHHROROR, false);
      boolean var3 = (Boolean)var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(IOCHIIIIOOIIHICHHOOORRORICORRI, false);
      if (var2 || var3) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4 = var0.IIOHIORICCCRCHIROHRCHHIIRHICHC();
         if (var4 != null) {
            boolean var5 = var4.bridge$isDiscrete();
            boolean var6 = !var5;
            int var7 = (Integer)var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(CCOCCORHCHORHCHIHCOIRRCOHIHCCR, 0);
            PoseStack var8 = (PoseStack)var0.IIROIRHIIIICRCHCHHRIRIOIHCHOOC();
            var8.pushPose();
            var8.translate(0.0, (double)(9 * (Integer)var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(ICRHRCHCIOHRHRCOOCHRCCCHRCCOIO, 0)), 0.0);
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var4,
               var2,
               var3,
               (PoseStack)var0.IIROIRHIIIICRCHCHHRIRIOIHCHOOC(),
               var0.HIHOOIIOCHHHOIHRRCHIIOIORCRRRO(),
               0.0F,
               var7,
               var0.ROHORCIRCHOCICCOIHCHRORHOORHIH(),
               var5,
               false,
               var1
            );
            if (var6 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var4,
                  var2,
                  var3,
                  (PoseStack)var0.IIROIRHIIIICRCHCHHRIRIOIHCHOOC(),
                  var0.HIHOOIIOCHHHOIHRRCHIIOIORCRRRO(),
                  0.0F,
                  var7,
                  var0.ROHORCIRCHOCICCOIHCHRORHOORHIH(),
                  true,
                  true,
                  var1
               );
            }

            var8.popPose();
         }
      }
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Font var0,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var1,
      PoseStack var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3,
      int var4,
      List<com.moonsworth.lunar.lib.adventure.text.Component> var5,
      com.moonsworth.lunar.lib.adventure.text.Component var6
   ) {
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, var3, var4, var5, var6, var7);
      var7.CCCOOHCRRRRRCRIRIHROHHRIIHRCCC();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         if (var3 instanceof OOIOHIROHHHOCIRHHIIIRROOOCHOCR var8) {
            var8.bridge$endBatch();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 && var3 instanceof BufferSource var9) {
         var9.endBatch();
      }
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Font var0,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var1,
      PoseStack var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3,
      int var4,
      List<com.moonsworth.lunar.lib.adventure.text.Component> var5,
      com.moonsworth.lunar.lib.adventure.text.Component var6,
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION != 6) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI();
         if (var8.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
            IROORICIORORHHCIRCHOCRHIOOCHHR var9 = var8.CIRCRIROCCCOORROOHCCCOIOCOICII().OHRCHIOICIIHRHCOOICIOHOOOIIHHH();
            if ((Boolean)var9.ORCIIHRCIRICIICHHCCHCIIHHRIOII().get() && !(Boolean)var9.IORHRCICOCICHOHCRIRIRHCOHCRHCC().get()) {
               return;
            }
         }

         HCCOHCHROCCHIOOHCORCHCOORICRIO var14 = (HCCOHCHROCCHIOOHCORCHCOORICRIO)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(HCCOHCHROCCHIOOHCORCHCOORICRIO.class, () -> new HCCOHCHROCCHIOOHCORCHCOORICRIO(var1, 0.0, 0.0, 0.0, var5, var6));
         if ((var14 == null || !var14.isCancelled())
            && !com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RICHHCCOIHCROHROICHORIRIIHHCOI
            )
          {
            double var10 = var14 == null ? 0.0 : var14.getY();

            for (com.moonsworth.lunar.lib.adventure.text.Component var13 : var14 == null ? var5 : var14.getLines()) {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var13, var10, var2, var3, var4, var7);
               var10 += 0.2857142857142857;
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Font var0,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var1,
      com.moonsworth.lunar.lib.adventure.text.Component var2,
      double var3,
      PoseStack var5,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6,
      int var7
   ) {
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, var3, var5, var6, var7, var8);
      var8.CCCOOHCRRRRRCRIRIHROHHRIIHRCCC();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         if (var6 instanceof OOIOHIROHHHOCIRHHIIIRROOOCHOCR var9) {
            var9.bridge$endBatch();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 && var6 instanceof BufferSource var10) {
         var10.endBatch();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Font var0,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var1,
      com.moonsworth.lunar.lib.adventure.text.Component var2,
      double var3,
      PoseStack var5,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6,
      int var7,
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8
   ) {
      double var9;
      boolean var10000;
      label150: {
         var9 = var1.bridge$distanceToCameraSq();
         if (var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var12
            && var12.HCORIHRHCCCICRRHROHHIOCRHRICHO()) {
            var10000 = true;
            break label150;
         }

         var10000 = false;
      }

      boolean var11 = var10000;
      if (var11) {
         var9 = 0.0;
      }

      if (!(var9 > 4096.0) && var2 != null) {
         boolean var34 = var1.bridge$isDiscrete();
         boolean var13 = !var34;
         boolean var14 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
         boolean var15 = var14
            && HORHHICRICRIRORRRICCCOOHOHHIHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1
            );
         boolean var16 = var14
            && RROHRHCCHOHRRRCIOHHIICIRHRICCC(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1
            );
         COIIHHICRRRHRRCHHOIIORHHICIOOO var17 = var1.bridge$getNameTagAttachment();
         var5.pushPose();
         if (var17 != null) {
            var5.translate(var17.bridge$xCoord(), var17.bridge$yCoord() + var3 + 0.5, var17.bridge$zCoord());
         } else {
            var5.translate(0.0, (double)var1.bridge$getHeight() + var3 + 0.5, 0.0);
         }

         if (!var11) {
            EntityRenderDispatcher var18 = Minecraft.getInstance().entityRenderDispatcher;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               var5.rotate$v26_3(var18.camera.rotation$v1_19_3());
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               var5.mulPose$v1_21_5(var18.camera.rotation$v1_19_3());
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
               var5.mulPose$v1_21_5(var18.cameraOrientation$v1_19_3());
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               var5.mulPose$v1_19_3(var18.cameraOrientation$v1_19_3());
            } else {
               var5.mulPose$v1_16_1(var18.cameraOrientation$v1_16_1());
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
            var5.scale(0.025F, -0.025F, 0.025F);
         } else {
            var5.scale(-0.025F, -0.025F, 0.025F);
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var35 = ORHIICHHOORORCHROCCICIIICCRHHI(
            var5
         );
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHORHHIOCCIRHRCORCIRCIOCHICHRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var19 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RHRHHICROIOIICRIIIOOOORIOCHHCR();
         float var20 = var19.ICHICCRCCCOHHROCIRIIRRCOCORICI() * Minecraft.getInstance().options.getBackgroundOpacity(0.25F);
         int var21 = (int)(var20 * 255.0F) << 24;
         HCCOOCCICRRRICHIIIRRCOROCORIHR var23 = HCCOOCCICRRRICHIIIRRCOROCORIHR.CCHOOORCCOCHOHRRHORCCROCOIOICI(
            () -> (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var2)
         );
         int var24;
         if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var25) {
            if (var25.getWidth() != -1) {
               var24 = var25.getWidth();
            } else {
               var24 = var0.width((FormattedText)var23.get());
               var25.setWidth(var24);
            }
         } else {
            var24 = var0.width((FormattedText)var23.get());
         }

         if (var16) {
            var2 = var2.append(com.moonsworth.lunar.lib.adventure.text.Component.text("   "));
         }

         FormattedCharSequence var37;
         if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var26) {
            if (var26.ICIOHCIIOHROHIOHOHIHOOIRCHIHCO() != null) {
               var37 = (FormattedCharSequence)var26.ICIOHCIIOHROHIOHOHIHOOIRCHIHCO();
            } else {
               var37 = ((Component)var23.get()).getVisualOrderText$v1_16_5();
               var26.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var37);
            }
         } else {
            var37 = ((Component)var23.get()).getVisualOrderText$v1_16_5();
         }

         FormattedCharSequence var38;
         if (!var15 && !var16) {
            var38 = var37;
         } else {
            int var27 = var0.width("   ");
            var24 += var15 ? var27 : 0;
            var24 += var16 ? var27 : 0;
            var38 = var3x -> {
               if (var15) {
                  for (int var4 = 0; var4 < 3; var4++) {
                     if (!var3x.accept(var4, Style.EMPTY, 32)) {
                        return false;
                     }
                  }
               }

               if (!var37.accept((var1xx, var2xx, var3xx) -> var3x.accept(var1xx + 3, var2xx, var3xx))) {
                  return false;
               } else {
                  if (var16) {
                     for (int var5x = 0; var5x < 3; var5x++) {
                        if (!var3x.accept(var5x, Style.EMPTY, 32)) {
                           return false;
                        }
                     }
                  }

                  return true;
               }
            };
         }

         float var39 = -((float)var24) / 2.0F;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RIOHICIIRHCOIHIIORIOROIOOIOHRC().isEnabled()) {
            var38 = (FormattedCharSequence)((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                  .IHRCOHCIRIOOIRROOCCIRRIHRORRHI()
                  .get())
               .COIIHHICRRRHRRCHHOIIORHHICIOOO(var38);
         }

         boolean var28 = var19.isEnabled() && (Boolean)var19.IIIOCRHCIRICOCRHCOOOROICOICIIH().get() && !var34;
         int var29 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? 128 : 32;
         int var30 = 16777215 | var29 << 24;
         FormattedCharSequence var31 = var38;
         var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var13,
            () -> {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  PreparedText var10 = var0.prepareText$v1_21_11(var31, var39, 0.0F, var30, var28, false, var21);
                  var10.visit(
                     new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var6,
                        (Matrix4f)var35,
                        var13 ? DisplayMode.SEE_THROUGH : DisplayMode.NORMAL,
                        var7
                     )
                  );
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  var0.drawInBatch$v26_1(
                     var31,
                     var39,
                     0.0F,
                     var30,
                     var28,
                     (Matrix4fc)var35,
                     (MultiBufferSource)var6,
                     var13 ? DisplayMode.SEE_THROUGH : DisplayMode.NORMAL,
                     var21,
                     var7
                  );
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                  var0.drawInBatch$v1_21_6(
                     var31,
                     var39,
                     0.0F,
                     var30,
                     var28,
                     (Matrix4f)var35,
                     (MultiBufferSource)var6,
                     var13 ? DisplayMode.SEE_THROUGH : DisplayMode.NORMAL,
                     var21,
                     var7
                  );
               } else {
                  RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, true, true, var31, var39, 0.0F, var30, var28, var35, (MultiBufferSource)var6, var13, var21, var7);
               }
            }
         );
         if (var14) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var15, var16, var5, var6, var39, var24, var7, var34, false, var8);
         }

         if (var13) {
            byte var40 = -1;
            int var33;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               var33 = LightCoordsUtil.lightCoordsWithEmission(var7, 2);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var33 = LightTexture.lightCoordsWithEmission$v1_21_2(var7, 2);
            } else {
               var33 = var7;
            }

            var8.HCCOOCCICRRRICHIIIRRCOROCORIHR(
               () -> {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                     PreparedText var7x = var0.prepareText$v1_21_11(var31, var39, 0.0F, -1, var28, false, var33);
                     var7x.visit(
                        new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var6,
                           (Matrix4f)var35,
                           DisplayMode.NORMAL,
                           var33
                        )
                     );
                  } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                     var0.drawInBatch$v26_1(var31, var39, 0.0F, -1, var28, (Matrix4fc)var35, (MultiBufferSource)var6, DisplayMode.NORMAL, 0, var33);
                  } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                     var0.drawInBatch$v1_21_6(var31, var39, 0.0F, -1, var28, (Matrix4f)var35, (MultiBufferSource)var6, DisplayMode.NORMAL, 0, var33);
                  } else {
                     RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, true, true, var31, var39, 0.0F, -1, var28, var35, (MultiBufferSource)var6, false, 0, var33);
                  }
               }
            );
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29 && var14) {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var15, var16, var5, var6, var39, var24, var33, true, true, var8);
            }
         }

         var5.popPose();
      }
   }

   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI ORHIICHHOORORCHROCCICIIICCRHHI(
      PoseStack var0
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)(
            new Matrix4f(var0.last().pose$v1_19_3())
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var0.last()
            .pose$v1_16_1()
            .copy();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 29
   )
   private static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Font var0,
      boolean var1,
      boolean var2,
      FormattedCharSequence var3,
      float var4,
      float var5,
      int var6,
      boolean var7,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8,
      MultiBufferSource var9,
      boolean var10,
      int var11,
      int var12
   ) {
      var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
         ? var6
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$adjustColor$v1_16_1(
            var6
         );
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var13;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         var13 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)(
            new Matrix4f((Matrix4f)var8)
         );
      } else {
         var13 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)((com.mojang.math.Matrix4f)var8)
            .copy();
      }

      if (var7) {
         OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2, var3, var4, var5, var6, true, var8, var9, var10, 0, var12);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            Vector3f var14 = new Vector3f(0.0F, 0.0F, OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24 ? 0.5F : -0.5F);
            ((Matrix4f)var13).translate(var14);
         } else {
            ((com.mojang.math.Matrix4f)var13).multiply(com.mojang.math.Matrix4f.createTranslateMatrix(0.0F, 0.0F, -0.5F));
         }
      }

      var4 = OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2, var3, var4, var5, var6, false, var13, var9, var10, var11, var12);
      return (int)var4 + (var7 ? 1 : 0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 29
   )
   private static float OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Font var0,
      boolean var1,
      boolean var2,
      FormattedCharSequence var3,
      float var4,
      float var5,
      int var6,
      boolean var7,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8,
      MultiBufferSource var9,
      boolean var10,
      int var11,
      int var12
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var13 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var9, var4, var5, var6, var7, var8, var10, var12
      );
      var3.accept(var13);
      return var13.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, var11, var4);
   }

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var0,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, (Supplier<String>)(() -> ((Component)var1).getString()));
   }

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var0,
      com.moonsworth.lunar.lib.adventure.text.Component var1
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0,
         (Supplier<String>)(() -> ((Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                  var1
               ))
               .getString())
      );
   }

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var0,
      Supplier<String> var1
   ) {
      return !RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var0)
         ? false
         : RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var0,
            (String)var1.get()
         );
   }

   public static boolean RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var0
   ) {
      if (var0.bridge$isDiscrete()) {
         return false;
      } else if (var0 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1
         )
       {
         Map var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().COCOCIHIROOCIOIIROROOHROHIHCOR().IHCOIIIHICICCRRCHRHIIOCROIOCRH();
         return var2.containsKey(var1.bridge$getUniqueID());
      } else {
         return false;
      }
   }

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0,
      String var1
   ) {
      String var2 = var0.bridge$getName();
      return var1 != null && var1.contains(var2);
   }

   public static boolean HORHHICRICRIRORRRICCCOOHOHHIHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0
   ) {
      Map var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().COCOCIHIROOCIOIIROROOHROHIHCOR().IHCOIIIHICICCRRCHRHIIOCROIOCRH();
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
         var0.bridge$getUniqueID()
      );
      return var2 != null
         && (
            var2.IIOOHROIIRHIOHHHOHCIIHRRROOHII()
               || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
                  .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
                  .HRIIIRROIOCIOIHCIOCCRIIICICCIR()
                  .get()
         );
   }

   public static boolean RROHRHCCHOHRRRCIOHHIICIRHRICCC(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0
   ) {
      Map var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().COCOCIHIROOCIOIIROROOHROHIHCOR().IHCOIIIHICICCRRCHRHIIOCROIOCRH();
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(
         var0.bridge$getUniqueID()
      );
      return var2 != null
         && var2.RRHCIHOORCHOIORHRRHOOOHOIHCRHC() != null
         && (
            var2.IIOOHROIIRHIOHHHOHCIIHRRROOHII()
               || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
                  .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
                  .OHORIORIIHRIOCIHIHCHIOCRROOOCI()
                  .get()
         );
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var0,
      boolean var1,
      boolean var2,
      PoseStack var3,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4,
      float var5,
      int var6,
      int var7,
      boolean var8,
      boolean var9,
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10
   ) {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = (com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .COCOCIHIROOCIOIIROROOHROHIHCOR()
         .IHCOIIIHICICCRRCHRHIIOCROIOCRH()
         .get(
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var0)
               .bridge$getUniqueID()
         );
      if (var11 != null) {
         if (var1) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, var3, var5, -1.0F, var7, var4, var8, var9, var10);
            if (var11.RIICHRCHOHHICRCRIRICHOHOOIOCHH()) {
               var3.pushPose();
               var3.translate(0.0, 0.0, OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24 ? 0.5 : -0.5);
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var5 + 7.25F, 0.5F, var7, var11.OROCRICCHCICRCHCRHCHORCCROOCIR(), var4, var8, var9, var10);
               var3.popPose();
            }
         }

         if (var2) {
            OROIHROHIRIOOOCCICOOOICHRCOCHI(var11, var3, (float)var6 / 2.0F - 10.0F, 0.5F, var7, var4, var8, var9, var10);
         }
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0,
      PoseStack var1,
      float var2,
      float var3,
      int var4,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5,
      boolean var6,
      boolean var7,
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8
   ) {
      float var9 = 0.0F;
      float var10 = 0.0F;
      float var11 = var0.CCIOCRIIRCRHCCIORIHICHIHOORCCI();
      float var12 = var0.ORIHIHOCRCIRCCOIRCOCCHIIICOIRH();
      float var13 = var0.OHCIOCORHOCCIIIOHHOCRCHHOCCHOC();
      float var14 = var9 / 10.0F;
      float var15 = var10 / 10.0F;
      float var16 = (var9 + 10.0F) / 10.0F;
      float var17 = (var10 + 10.0F) / 10.0F;
      float var18 = var2 + 10.0F;
      float var19 = var3 + 10.0F;
      float var20 = var6 ? 0.15F : 1.0F;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         Matrix4f var21 = new Matrix4f(var1.last().pose$v1_19_3());
         var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
            () -> {
               VertexConsumer var16x = (VertexConsumer)var5.bridge$getBuffer(
                     var7 ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRICHRCIOCCHOIIOOHIRCRCICHHICC : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHIROIIHOCHHCOCOIROOCIICHRCCOR
                  )
                  .orElseThrow();
               var16x.addVertex$v1_21_11(var21, var2, var3, 0.0F)
                  .setColor$v1_21_0(var11, var12, var13, var20)
                  .setUv$v1_21_0(var14, var15)
                  .setLight$v1_21_0(var4);
               var16x.addVertex$v1_21_11(var21, var2, var19, 0.0F)
                  .setColor$v1_21_0(var11, var12, var13, var20)
                  .setUv$v1_21_0(var14, var17)
                  .setLight$v1_21_0(var4);
               var16x.addVertex$v1_21_11(var21, var18, var19, 0.0F)
                  .setColor$v1_21_0(var11, var12, var13, var20)
                  .setUv$v1_21_0(var16, var17)
                  .setLight$v1_21_0(var4);
               var16x.addVertex$v1_21_11(var21, var18, var3, 0.0F)
                  .setColor$v1_21_0(var11, var12, var13, var20)
                  .setUv$v1_21_0(var16, var15)
                  .setLight$v1_21_0(var4);
            }
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         Matrix4f var22 = new Matrix4f(var1.last().pose$v1_19_3());
         var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
            () -> {
               VertexConsumer var16x = (VertexConsumer)var5.bridge$getBuffer(
                     var7 ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRICHRCIOCCHOIIOOHIRCRCICHHICC : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHIROIIHOCHHCOCOIROOCIICHRCCOR
                  )
                  .orElseThrow();
               var16x.addVertex$v1_21_0(var22, var2, var3, 0.0F)
                  .setColor$v1_21_0(var11, var12, var13, var20)
                  .setUv$v1_21_0(var14, var15)
                  .setLight$v1_21_0(var4);
               var16x.addVertex$v1_21_0(var22, var2, var19, 0.0F)
                  .setColor$v1_21_0(var11, var12, var13, var20)
                  .setUv$v1_21_0(var14, var17)
                  .setLight$v1_21_0(var4);
               var16x.addVertex$v1_21_0(var22, var18, var19, 0.0F)
                  .setColor$v1_21_0(var11, var12, var13, var20)
                  .setUv$v1_21_0(var16, var17)
                  .setLight$v1_21_0(var4);
               var16x.addVertex$v1_21_0(var22, var18, var3, 0.0F)
                  .setColor$v1_21_0(var11, var12, var13, var20)
                  .setUv$v1_21_0(var16, var15)
                  .setLight$v1_21_0(var4);
            }
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         Matrix4f var23 = new Matrix4f(var1.last().pose$v1_19_3());
         var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
            () -> {
               VertexConsumer var16x = (VertexConsumer)var5.bridge$getBuffer(
                     var7 ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRICHRCIOCCHOIIOOHIRCRCICHHICC : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHIROIIHOCHHCOCOIROOCIICHRCCOR
                  )
                  .orElseThrow();
               var16x.vertex$v1_19_3(var23, var2, var3, 0.0F)
                  .color$v1_16_1(var11, var12, var13, var20)
                  .uv$v1_16_1(var14, var15)
                  .uv2$v1_16_1(var4)
                  .endVertex$v1_16_1();
               var16x.vertex$v1_19_3(var23, var2, var19, 0.0F)
                  .color$v1_16_1(var11, var12, var13, var20)
                  .uv$v1_16_1(var14, var17)
                  .uv2$v1_16_1(var4)
                  .endVertex$v1_16_1();
               var16x.vertex$v1_19_3(var23, var18, var19, 0.0F)
                  .color$v1_16_1(var11, var12, var13, var20)
                  .uv$v1_16_1(var16, var17)
                  .uv2$v1_16_1(var4)
                  .endVertex$v1_16_1();
               var16x.vertex$v1_19_3(var23, var18, var3, 0.0F)
                  .color$v1_16_1(var11, var12, var13, var20)
                  .uv$v1_16_1(var16, var15)
                  .uv2$v1_16_1(var4)
                  .endVertex$v1_16_1();
            }
         );
      } else {
         com.mojang.math.Matrix4f var24 = var1.last().pose$v1_16_1().copy();
         var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
            () -> {
               VertexConsumer var16x = (VertexConsumer)var5.bridge$getBuffer(
                     var7 ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRICHRCIOCCHOIIOOHIRCRCICHHICC : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHIROIIHOCHHCOCOIROOCIICHRCCOR
                  )
                  .orElseThrow();
               var16x.vertex$v1_16_1(var24, var2, var3, 0.0F)
                  .color$v1_16_1(var11, var12, var13, var20)
                  .uv$v1_16_1(var14, var15)
                  .uv2$v1_16_1(var4)
                  .endVertex$v1_16_1();
               var16x.vertex$v1_16_1(var24, var2, var19, 0.0F)
                  .color$v1_16_1(var11, var12, var13, var20)
                  .uv$v1_16_1(var14, var17)
                  .uv2$v1_16_1(var4)
                  .endVertex$v1_16_1();
               var16x.vertex$v1_16_1(var24, var18, var19, 0.0F)
                  .color$v1_16_1(var11, var12, var13, var20)
                  .uv$v1_16_1(var16, var17)
                  .uv2$v1_16_1(var4)
                  .endVertex$v1_16_1();
               var16x.vertex$v1_16_1(var24, var18, var3, 0.0F)
                  .color$v1_16_1(var11, var12, var13, var20)
                  .uv$v1_16_1(var16, var15)
                  .uv2$v1_16_1(var4)
                  .endVertex$v1_16_1();
            }
         );
      }
   }

   private static void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0,
      PoseStack var1,
      float var2,
      float var3,
      int var4,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5,
      boolean var6,
      boolean var7,
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8
   ) {
      if (var0.RRHCIHOORCHOIORHRRHOOOHOIHCRHC() != null) {
         com.moonsworth.lunar.client.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
            var0.RRHCIHOORCHOIORHRRHOOOHOIHCRHC()
         );
         if (var9.OICCOOHHHROROIRIIOOIIIOIHRHOIR()) {
            var9.ICRIHOHOHCHOIORCCRHCIOROCOIHOO();
            float var10 = 0.0F;
            float var11 = 0.0F;
            short var12 = 255;
            short var13 = 255;
            short var14 = 255;
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var15 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1)
               .bridge$last()
               .bridge$pose()
               .bridge$copy();
            var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
               () -> {
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI var13x;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                     var13x = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var5.bridge$getBuffer(
                           var7
                              ? (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)RenderTypes.textSeeThrough(
                                 (Identifier)var0.RRHCIHOORCHOIORHRRHOOOHOIHCRHC().OROCORROIRROIRCIOIRHOCOCRROCRH()
                              )
                              : (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)RenderTypes.text(
                                 (Identifier)var0.RRHCIHOORCHOIORHRRHOOOHOIHCRHC().OROCORROIRROIRCIOIRHOCOCRROCRH()
                              )
                        )
                        .orElseThrow();
                  } else {
                     var13x = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var5.bridge$getBuffer(
                           var7
                              ? (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)RenderType.textSeeThrough(
                                 (Identifier)var0.RRHCIHOORCHOIORHRRHOOOHOIHCRHC().OROCORROIRROIRCIOIRHOCOCRROCRH()
                              )
                              : (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)RenderType.text(
                                 (Identifier)var0.RRHCIHOORCHOIORHRRHOOOHOIHCRHC().OROCORROIRROIRCIOIRHOCOCRROCRH()
                              )
                        )
                        .orElseThrow();
                  }

                  float var14x = var10 / 8.0F;
                  float var15x = var11 / 8.0F;
                  float var16 = (var10 + 8.0F) / 8.0F;
                  float var17 = (var11 + 8.0F) / 8.0F;
                  float var18 = var2 + 8.0F;
                  float var19 = var3 + 8.0F;
                  int var20 = var6 ? 38 : 255;
                  int var21 = var4 & 65535;
                  int var22 = var4 >> 16 & 65535;
                  var13x.bridge$vertex(var15, var2, var3, 0.0F)
                     .bridge$color(var12, var13, var14, var20)
                     .bridge$uv(var14x, var15x)
                     .bridge$uv2(var21, var22)
                     .bridge$endVertex();
                  var13x.bridge$vertex(var15, var2, var19, 0.0F)
                     .bridge$color(var12, var13, var14, var20)
                     .bridge$uv(var14x, var17)
                     .bridge$uv2(var21, var22)
                     .bridge$endVertex();
                  var13x.bridge$vertex(var15, var18, var19, 0.0F)
                     .bridge$color(var12, var13, var14, var20)
                     .bridge$uv(var16, var17)
                     .bridge$uv2(var21, var22)
                     .bridge$endVertex();
                  var13x.bridge$vertex(var15, var18, var3, 0.0F)
                     .bridge$color(var12, var13, var14, var20)
                     .bridge$uv(var16, var15x)
                     .bridge$uv2(var21, var22)
                     .bridge$endVertex();
               }
            );
         }
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      PoseStack var0,
      float var1,
      float var2,
      int var3,
      int var4,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5,
      boolean var6,
      boolean var7,
      RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8
   ) {
      float var9 = 0.0F;
      float var10 = 0.0F;
      int var11 = (int)((var6 ? 0.15F : 1.0F) * 255.0F);
      int var12 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IRCORCHOIHICRIHORORCIHIRCIIIIR(var4);
      int var13 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.OCCRHIHORRIHIRRCCORROCOHROHOHH(var4);
      int var14 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IHRCCHCOHHOIIIIHRICHOHHHCRIHRI(var4);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         Matrix4f var15 = new Matrix4f(var0.last().pose$v1_19_3());
         var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
            () -> {
               VertexConsumer var12x = (VertexConsumer)var5.bridge$getBuffer(
                     var7 ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIORIOOIIOIRCHIHIRCIHCHHRRHHOO : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRIIOOCHCIORIORCHOICRROCCHRCO
                  )
                  .orElseThrow();
               var12x.addVertex$v1_21_11(var15, var1, var2, 0.0F)
                  .setColor$v1_21_0(var12, var13, var14, var11)
                  .setUv$v1_21_0(var9 / 3.0F, var10 / 3.0F)
                  .setLight$v1_21_0(var3);
               var12x.addVertex$v1_21_11(var15, var1, var2 + 3.0F, 0.0F)
                  .setColor$v1_21_0(var12, var13, var14, var11)
                  .setUv$v1_21_0(var9 / 3.0F, (var10 + 3.0F) / 3.0F)
                  .setLight$v1_21_0(var3);
               var12x.addVertex$v1_21_11(var15, var1 + 3.0F, var2 + 3.0F, 0.0F)
                  .setColor$v1_21_0(var12, var13, var14, var11)
                  .setUv$v1_21_0((var9 + 3.0F) / 3.0F, (var10 + 3.0F) / 3.0F)
                  .setLight$v1_21_0(var3);
               var12x.addVertex$v1_21_11(var15, var1 + 3.0F, var2, 0.0F)
                  .setColor$v1_21_0(var12, var13, var14, var11)
                  .setUv$v1_21_0((var9 + 3.0F) / 3.0F, var10 / 3.0F)
                  .setLight$v1_21_0(var3);
            }
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         Matrix4f var16 = new Matrix4f(var0.last().pose$v1_19_3());
         var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
            () -> {
               VertexConsumer var12x = (VertexConsumer)var5.bridge$getBuffer(
                     var7 ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIORIOOIIOIRCHIHIRCIHCHHRRHHOO : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRIIOOCHCIORIORCHOICRROCCHRCO
                  )
                  .orElseThrow();
               var12x.addVertex$v1_21_0(var16, var1, var2, 0.0F)
                  .setColor$v1_21_0(var12, var13, var14, var11)
                  .setUv$v1_21_0(var9 / 3.0F, var10 / 3.0F)
                  .setLight$v1_21_0(var3);
               var12x.addVertex$v1_21_0(var16, var1, var2 + 3.0F, 0.0F)
                  .setColor$v1_21_0(var12, var13, var14, var11)
                  .setUv$v1_21_0(var9 / 3.0F, (var10 + 3.0F) / 3.0F)
                  .setLight$v1_21_0(var3);
               var12x.addVertex$v1_21_0(var16, var1 + 3.0F, var2 + 3.0F, 0.0F)
                  .setColor$v1_21_0(var12, var13, var14, var11)
                  .setUv$v1_21_0((var9 + 3.0F) / 3.0F, (var10 + 3.0F) / 3.0F)
                  .setLight$v1_21_0(var3);
               var12x.addVertex$v1_21_0(var16, var1 + 3.0F, var2, 0.0F)
                  .setColor$v1_21_0(var12, var13, var14, var11)
                  .setUv$v1_21_0((var9 + 3.0F) / 3.0F, var10 / 3.0F)
                  .setLight$v1_21_0(var3);
            }
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         Matrix4f var17 = new Matrix4f(var0.last().pose$v1_19_3());
         var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
            () -> {
               VertexConsumer var12x = (VertexConsumer)var5.bridge$getBuffer(
                     var7 ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIORIOOIIOIRCHIHIRCIHCHHRRHHOO : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRIIOOCHCIORIORCHOICRROCCHRCO
                  )
                  .orElseThrow();
               var12x.vertex$v1_19_3(var17, var1, var2, 0.0F)
                  .color$v1_16_1(var12, var13, var14, var11)
                  .uv$v1_16_1(var9 / 3.0F, var10 / 3.0F)
                  .uv2$v1_16_1(var3)
                  .endVertex$v1_16_1();
               var12x.vertex$v1_19_3(var17, var1, var2 + 3.0F, 0.0F)
                  .color$v1_16_1(var12, var13, var14, var11)
                  .uv$v1_16_1(var9 / 3.0F, (var10 + 3.0F) / 3.0F)
                  .uv2$v1_16_1(var3)
                  .endVertex$v1_16_1();
               var12x.vertex$v1_19_3(var17, var1 + 3.0F, var2 + 3.0F, 0.0F)
                  .color$v1_16_1(var12, var13, var14, var11)
                  .uv$v1_16_1((var9 + 3.0F) / 3.0F, (var10 + 3.0F) / 3.0F)
                  .uv2$v1_16_1(var3)
                  .endVertex$v1_16_1();
               var12x.vertex$v1_19_3(var17, var1 + 3.0F, var2, 0.0F)
                  .color$v1_16_1(var12, var13, var14, var11)
                  .uv$v1_16_1((var9 + 3.0F) / 3.0F, var10 / 3.0F)
                  .uv2$v1_16_1(var3)
                  .endVertex$v1_16_1();
            }
         );
      } else {
         com.mojang.math.Matrix4f var18 = var0.last().pose$v1_16_1().copy();
         var8.OHRHORRHHRICOCIHCHORICOCRHRCCO(
            () -> {
               VertexConsumer var12x = (VertexConsumer)var5.bridge$getBuffer(
                     var7 ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIORIOOIIOIRCHIHIRCIHCHHRRHHOO : RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRIIOOCHCIORIORCHOICRROCCHRCO
                  )
                  .orElseThrow();
               var12x.vertex$v1_16_1(var18, var1, var2, 0.0F)
                  .color$v1_16_1(var12, var13, var14, var11)
                  .uv$v1_16_1(var9 / 3.0F, var10 / 3.0F)
                  .uv2$v1_16_1(var3)
                  .endVertex$v1_16_1();
               var12x.vertex$v1_16_1(var18, var1, var2 + 3.0F, 0.0F)
                  .color$v1_16_1(var12, var13, var14, var11)
                  .uv$v1_16_1(var9 / 3.0F, (var10 + 3.0F) / 3.0F)
                  .uv2$v1_16_1(var3)
                  .endVertex$v1_16_1();
               var12x.vertex$v1_16_1(var18, var1 + 3.0F, var2 + 3.0F, 0.0F)
                  .color$v1_16_1(var12, var13, var14, var11)
                  .uv$v1_16_1((var9 + 3.0F) / 3.0F, (var10 + 3.0F) / 3.0F)
                  .uv2$v1_16_1(var3)
                  .endVertex$v1_16_1();
               var12x.vertex$v1_16_1(var18, var1 + 3.0F, var2, 0.0F)
                  .color$v1_16_1(var12, var13, var14, var11)
                  .uv$v1_16_1((var9 + 3.0F) / 3.0F, var10 / 3.0F)
                  .uv2$v1_16_1(var3)
                  .endVertex$v1_16_1();
            }
         );
      }
   }

   static {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         HHIIRIIRCIOCOHIROOOROOCHHROROR = IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHRCOHRCICCOCCRHIRIOCHRIIRRIHI();
         IOCHIIIIOOIIHICHHOOORRORICORRI = IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHRCOHRCICCOCCRHIRIOCHRIIRRIHI();
         CCOCCORHCHORHCHIHCOIRRCOHIHCCR = IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHRCOHRCICCOCCRHIRIOCHRIIRRIHI();
         ICRHRCHCIOHRHRCOOCHRCCCHRCCOIO = IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHRCOHRCICCOCCRHIRIOCHRIIRRIHI();
      } else {
         ICRHRCHCIOHRHRCOOCHRCCCHRCCOIO = -1;
         CCOCCORHCHORHCHIHCOIRRCOHIHCCR = -1;
         IOCHIIIIOOIIHICHHOOORRORICORRI = -1;
         HHIIRIIRCIOCOHIROOOROOCHHROROR = -1;
      }
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final List<Runnable> RROOIRRHRCHOCICORIHHRHRHHCHOIR = new ArrayList<>();
      private final List<Runnable> IRCROCCIRROCIIIRHCIHRHICIORIIO = new ArrayList<>();

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean var1, Runnable var2) {
         if (var1) {
            this.OHRHORRHHRICOCIHCHORICOCRHRCCO(var2);
         } else {
            this.HCCOOCCICRRRICHIIIRRCOROCORIHR(var2);
         }
      }

      public void HCCOOCCICRRRICHIIIRRCOROCORIHR(Runnable var1) {
         if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.BETTER_TEXT_BATCHING
            .isEnabled()) {
            this.RROOIRRHRCHOCICORIHHRHRHHCHOIR.add(var1);
         } else {
            var1.run();
         }
      }

      public void OHRHORRHHRICOCIHCHORICOCRHRCCO(Runnable var1) {
         if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.BETTER_TEXT_BATCHING
            .isEnabled()) {
            this.IRCROCCIRROCIIIRHCIHRHICIORIIO.add(var1);
         } else {
            var1.run();
         }
      }

      public void CCCOOHCRRRRRCRIRIHROHHRIIHRCCC() {
         this.CCIRCHIIOIRHICRCCCCHIIOCHORRRR();
         this.RCOICIOORCOROROCHROHOHHIICRIOI();
      }

      public void RCOICIOORCOROROCHROHOHHIICRIOI() {
         this.RROOIRRHRCHOCICORIHHRHRHHCHOIR.forEach(Runnable::run);
      }

      public void CCIRCHIIOIRHICRCCCCHIIOCHORRRR() {
         this.IRCROCCIRROCIIIRHCIHRHICIORIIO.forEach(Runnable::run);
      }
   }
}
