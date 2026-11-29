package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({VideoSettingsScreen.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"addOptions$v1_21_0"},
      at = {@At("TAIL")}
   )
   private void lunar$lockExclusiveFullscreen$v26_1(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().ROCCICOIOROCHIRHCCHOIRIIHOHOOI() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .ICORHRICOORROCCHOOROCIHIHIROOO()) {
         OptionsSubScreen var2 = (OptionsSubScreen)this;
         AbstractWidget var3 = var2.list$v1_21_11.findOption(var2.options.exclusiveFullscreen$v26_1());
         if (var3 != null) {
            var3.active = false;
            var3.setTooltip$v1_19_3(
               Tooltip.create(
                  CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                     .HOHCICRCRCCOIHRHIRCRROIORCCHII(
                        OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OICHORHOCRIRIORIHIOOIICIHRCROC()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.components", "exclusiveFullscreenLockedByLunar", new Object[0])
                     )
               )
            );
         }
      }
   }
}
