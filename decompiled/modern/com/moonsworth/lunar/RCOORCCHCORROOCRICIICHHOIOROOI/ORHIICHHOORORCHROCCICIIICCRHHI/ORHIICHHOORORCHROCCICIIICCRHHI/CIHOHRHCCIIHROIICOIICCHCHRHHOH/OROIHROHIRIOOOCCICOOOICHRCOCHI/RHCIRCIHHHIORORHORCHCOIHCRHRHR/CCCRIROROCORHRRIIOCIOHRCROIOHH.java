package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.recipebook.RecipeBookTabButton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({AbstractWidget.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapMethod(
      method = {"render$v1_16_1"}
   )
   private void lunar$pauseGuiTint$v1_16_1(PoseStack var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$pauseGuiTint(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @WrapMethod(
      method = {"render$v1_20_0"}
   )
   private void lunar$pauseGuiTint$v1_20_0(GuiGraphics var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$pauseGuiTint(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"extractRenderState$v26_1"}
   )
   private void lunar$pauseGuiTint$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$pauseGuiTint(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @WrapMethod(
      method = {"renderButton$v1_16_1"}
   )
   private void lunar$tintWidgetBackground$v1_16_1(PoseStack var1, int var2, int var3, float var4, Operation<Void> var5) {
      Runnable var6 = () -> var5.call(new Object[]{var1, var2, var3, var4});
      if (!(this instanceof AbstractButton) && !(this instanceof AbstractSliderButton)) {
         var6.run();
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
            var6
         );
      }
   }

   @Unique
   private void lunar$pauseGuiTint(Runnable var1) {
      if (this instanceof RecipeBookTabButton) {
         var1.run();
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OIHHOROOHICCRIHHICHOIOOICCOCRC();

         try {
            var1.run();
         } finally {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIROIHCIRIOHCRRRCCOHRRCIRORHR();
         }
      }
   }
}
