package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.Comparator;
import net.minecraft.client.gui.render.state.GuiElementRenderState;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 35
)
public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Comparator<GuiElementRenderState> {
   public static final RHCIRCIHHHIORORHORCHCOIHCRHRHR IIHOIRRCHCOIOIRHCORHRHIIOORIRH = new RHCIRCIHHHIORORHORCHCOIHCRHRHR();

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(GuiElementRenderState var1, GuiElementRenderState var2) {
      int var3 = ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.scissorArea(), var2.scissorArea());
      if (var3 != 0) {
         return var3;
      } else {
         var3 = Integer.compare(var1.pipeline().getSortKey$v1_21_6(), var2.pipeline().getSortKey$v1_21_6());
         return var3 != 0 ? var3 : ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.textureSetup(), var2.textureSetup());
      }
   }
}
