package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {DebugScreenOverlay.class},
   priority = 1020
)
public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 32
   )
   @Inject(
      method = {"getGameInformation$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$addTurboEntitiesStats(CallbackInfoReturnable<List<String>> var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IRIRIHOHHHIOICICHHICOHROHRCOII()
         .RHORICHCROORHIOHCHRORIIIOOCRCC((List)var1.getReturnValue());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"getGameInformation$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$addAsyncMemUsage(CallbackInfoReturnable<List<String>> var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCRRHORIOIOIIHRCHHIIRICHOHHIOR()
         .RHORICHCROORHIOHCHRORIIIOOCRCC((List)var1.getReturnValue());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderDebugScreen(PoseStack var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderDebugScreen(GuiGraphics var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderDebugScreen(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @ModifyReturnValue(
      method = {"showProfilerChart$v1_20_2"},
      at = {@At("RETURN")}
   )
   private boolean lunar$showPieChart(boolean var1) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCRRIHOHOIHOOORHIOORRCCCRIOROC()
         ? true
         : var1;
   }
}
