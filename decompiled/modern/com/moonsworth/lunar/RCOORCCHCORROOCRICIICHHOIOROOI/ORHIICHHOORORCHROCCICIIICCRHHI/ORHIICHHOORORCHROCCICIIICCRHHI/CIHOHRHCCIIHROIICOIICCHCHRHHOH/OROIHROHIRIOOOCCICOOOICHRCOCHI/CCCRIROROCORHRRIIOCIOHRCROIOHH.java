package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(
   value = {Gui.class},
   priority = 10000
)
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"extractRenderState$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;extractRenderStateWithTooltipAndSubtitles$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"
      )}
   )
   private void lunar$overwriteGuiRender$v26_2(Screen var1, GuiGraphicsExtractor var2, int var3, int var4, float var5, Operation<Void> var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var7 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHRICROCHOORIOOCCRRICHHIROOOO
         .CHIRCROICRHOICOCRHHRIROHHHCOOO();
      if (!var7.HHHCCHORHHRCIOCHOOCOOOOROIRCIR()) {
         if (var7.OOHHIOOOCIHIRCHRROOCOCOCROCCHR()) {
            var6.call(new Object[]{var1, var2, -1, -1, var5});
         } else {
            var6.call(new Object[]{var1, var2, var3, var4, var5});
         }
      }

      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var8 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2
      );
      var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen(), var8, var3, var4, var5);
   }
}
