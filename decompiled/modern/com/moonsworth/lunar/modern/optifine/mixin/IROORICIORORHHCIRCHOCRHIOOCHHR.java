package com.moonsworth.lunar.modern.optifine.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.optifine.Lagometer;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Lagometer.class})
public class IROORICIORORHHCIRCHOCRHIOOCHHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 21
   )
   @Inject(
      method = {"renderLagometer"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$renderLagometer(GuiGraphics var0, int var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 20
   )
   @Inject(
      method = {"showLagometer"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @Dynamic
   private static void lunar$showLagometer(GuiGraphics var0, int var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"showLagometer"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @Dynamic
   private static void lunar$showLagometer(PoseStack var0, int var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         var2.cancel();
      }
   }
}
