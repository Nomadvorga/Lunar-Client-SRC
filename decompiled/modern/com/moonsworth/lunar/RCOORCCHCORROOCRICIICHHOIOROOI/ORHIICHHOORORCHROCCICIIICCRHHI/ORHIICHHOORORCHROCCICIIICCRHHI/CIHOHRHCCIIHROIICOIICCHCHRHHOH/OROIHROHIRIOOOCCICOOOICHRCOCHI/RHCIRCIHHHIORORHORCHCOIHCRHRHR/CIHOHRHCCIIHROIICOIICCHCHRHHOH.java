package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({AbstractSliderButton.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @WrapMethod(
      method = {"renderWidget$v1_19_4"}
   )
   private void lunar$tintSlider$v1_19_4(PoseStack var1, int var2, int var3, float var4, Operation<Void> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
         () -> var5.call(new Object[]{var1, var2, var3, var4})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @WrapMethod(
      method = {"renderWidget$v1_20_0"}
   )
   private void lunar$tintSlider$v1_20_0(GuiGraphics var1, int var2, int var3, float var4, Operation<Void> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
         () -> var5.call(new Object[]{var1, var2, var3, var4})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"extractWidgetRenderState$v26_1"}
   )
   private void lunar$tintSlider$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4, Operation<Void> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IROORICIORORHHCIRCHOCRHIOOCHHR(
         () -> var5.call(new Object[]{var1, var2, var3, var4})
      );
   }
}
