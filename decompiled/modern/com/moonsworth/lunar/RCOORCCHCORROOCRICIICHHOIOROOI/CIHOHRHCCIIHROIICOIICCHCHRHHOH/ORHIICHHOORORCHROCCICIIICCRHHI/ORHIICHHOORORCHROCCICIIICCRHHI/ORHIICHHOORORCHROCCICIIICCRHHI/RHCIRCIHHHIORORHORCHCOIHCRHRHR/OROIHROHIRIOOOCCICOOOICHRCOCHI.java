package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Comparator;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
public final class OROIHROHIRIOOOCCICOOOICHRCOCHI implements Comparator<GuiElementRenderState> {
   public static final OROIHROHIRIOOOCCICOOOICHRCOCHI HRHORICHROIHIROHHIICCHIIHRHOII = new OROIHROHIRIOOOCCICOOOICHRCOCHI();

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(GuiElementRenderState var1, GuiElementRenderState var2) {
      int var3 = ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.scissorArea(), var2.scissorArea());
      if (var3 != 0) {
         return var3;
      } else {
         int var4;
         int var5;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var4 = var1.pipeline$v26_3().getSortKey();
            var5 = var2.pipeline$v26_3().getSortKey();
         } else {
            var4 = var1.pipeline$v26_1().getSortKey$v1_21_6();
            var5 = var2.pipeline$v26_1().getSortKey$v1_21_6();
         }

         var3 = Integer.compare(var4, var5);
         return var3 != 0 ? var3 : ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.textureSetup(), var2.textureSetup());
      }
   }
}
