package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent_v1_16_1;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent_v1_21_2;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var0, int var1, int var2, boolean var3) {
      boolean var4 = (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
         .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
         .ROOIHOHOCCRHOCRORCRHCCCIRHHOIR()
         .get();
      boolean var5 = !Minecraft.instance.player.getActiveEffects().isEmpty()
         && (
            !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RICOHHHCRCOHIORIIHCHCHHHCHOCIR().isEnabled()
               || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .RICOHHHCRCOHIORIIHCHCHHHCHOCIR()
                  .OHICOIIOIHROCICICICRORIHHICHCO()
                  .get()
         );
      boolean var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? ((RecipeBookComponent_v1_21_2)var0).isVisible()
         : ((RecipeBookComponent_v1_16_1)var0).isVisible();
      int var6;
      if (var7 && !var3) {
         if (!var4) {
            var6 = 177 + (var1 - var2 - 200) / 2;
         } else {
            var6 = (var1 - var2) / 2;
         }
      } else if (!var4 && var5 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 10) {
         var6 = 160 + (var1 - var2 - 200) / 2;
      } else {
         var6 = (var1 - var2) / 2;
      }

      return var6;
   }

   @Generated
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
