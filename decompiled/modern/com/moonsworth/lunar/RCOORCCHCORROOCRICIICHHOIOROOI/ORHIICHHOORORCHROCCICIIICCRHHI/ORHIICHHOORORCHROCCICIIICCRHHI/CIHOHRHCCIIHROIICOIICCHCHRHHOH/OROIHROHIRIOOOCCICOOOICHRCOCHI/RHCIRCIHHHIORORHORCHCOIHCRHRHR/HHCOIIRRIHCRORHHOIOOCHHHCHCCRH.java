package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.SubtitleOverlay;
import net.minecraft.client.gui.components.SubtitleOverlay.Subtitle;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SubtitleOverlay.class})
public class HHCOIIRRIHCRORHHOIOOCHHHCHCCRH {
   @Final
   @Shadow
   public List<Subtitle> subtitles;
   @Final
   @Shadow
   public List<Subtitle> audibleSubtitles$v1_20_3;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;",
         ordinal = 1
      )},
      cancellable = true
   )
   private void lunar$onRender$v1_16(
      PoseStack var1,
      CallbackInfo var2,
      @Local(ordinal = 1) int var3,
      @Local(ordinal = 0) Vec3 var4,
      @Local(ordinal = 1) Vec3 var5,
      @Local(ordinal = 3) Vec3 var6
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHROROCHCCRRHIHCRCROROHHIIHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HHRCRCIOIROCCRRRCRIIOIHCCIRIOH();
      if (var7.isEnabled()) {
         var2.cancel();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            GlStateManager._popMatrix$v1_16_1();
         }

         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.subtitles, var3, (COIIHHICRRRHRRCHHOIIORHHICIOOO)var4, (COIIHHICRRRHRRCHHOIIORHHICIOOO)var5, (COIIHHICRRRHRRCHHOIIORHHICIOOO)var6
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 19
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;",
         ordinal = 1
      )},
      cancellable = true
   )
   private void lunar$onRender$v1_20(
      GuiGraphics var1,
      CallbackInfo var2,
      @Local(ordinal = 1) int var3,
      @Local(ordinal = 0) Vec3 var4,
      @Local(ordinal = 1) Vec3 var5,
      @Local(ordinal = 3) Vec3 var6
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHROROCHCCRRHIHCRCROROHHIIHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HHRCRCIOIROCCRRRCRIIOIHCCIRIOH();
      if (var7.isEnabled()) {
         var2.cancel();
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.subtitles, var3, (COIIHHICRRRHRRCHHOIIORHHICIOOO)var4, (COIIHHICRRRHRRCHHOIIORHHICIOOO)var5, (COIIHHICRRRHRRCHHOIIORHHICIOOO)var6
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20,
      max = 35
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;",
         ordinal = 2
      )},
      cancellable = true
   )
   private void lunar$onRender$v1_20_3(
      GuiGraphics var1,
      CallbackInfo var2,
      @Local(ordinal = 1) int var3,
      @Local(ordinal = 0) Vec3 var4,
      @Local(ordinal = 1) Vec3 var5,
      @Local(ordinal = 2) Vec3 var6
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHROROCHCCRRHIHCRCROROHHIIHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HHRCRCIOIROCCRRRCRIIOIHCCIRIOH();
      if (var7.isEnabled()) {
         var2.cancel();
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.audibleSubtitles$v1_20_3,
            var3,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var4,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var5,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var6
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;",
         ordinal = 2
      )},
      cancellable = true
   )
   private void lunar$onRender$v26_1(
      GuiGraphicsExtractor var1,
      CallbackInfo var2,
      @Local(ordinal = 1) int var3,
      @Local(ordinal = 0) Vec3 var4,
      @Local(ordinal = 1) Vec3 var5,
      @Local(ordinal = 2) Vec3 var6
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHROROCHCCRRHIHCRCROROHHIIHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HHRCRCIOIROCCRRRCRIIOIHCCIRIOH();
      if (var7.isEnabled()) {
         var2.cancel();
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.audibleSubtitles$v1_20_3,
            var3,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var4,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var5,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var6
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;",
         ordinal = 1
      )},
      cancellable = true
   )
   private void lunar$onRender$v26_3(
      GuiGraphicsExtractor var1,
      CallbackInfo var2,
      @Local(ordinal = 0) int var3,
      @Local(ordinal = 0) Vec3 var4,
      @Local(ordinal = 1) Vec3 var5,
      @Local(ordinal = 2) Vec3 var6
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHROROCHCCRRHIHCRCROROHHIIHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HHRCRCIOIROCCRRRCRIIOIHCCIRIOH();
      if (var7.isEnabled()) {
         var2.cancel();
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.audibleSubtitles$v1_20_3,
            var3,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var4,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var5,
            (COIIHHICRRRHRRCHHOIIORHHICIOOO)var6
         );
      }
   }
}
