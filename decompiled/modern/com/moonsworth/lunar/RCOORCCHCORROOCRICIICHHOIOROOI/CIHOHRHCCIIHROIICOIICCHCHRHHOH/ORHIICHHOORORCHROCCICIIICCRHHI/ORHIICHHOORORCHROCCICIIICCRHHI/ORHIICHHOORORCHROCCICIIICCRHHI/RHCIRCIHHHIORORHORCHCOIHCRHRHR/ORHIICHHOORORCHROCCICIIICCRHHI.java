package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
public final class ORHIICHHOORORCHROCCICIIICCRHHI {
   public static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable ScreenRectangle var0, @Nullable ScreenRectangle var1) {
      if (var0 == var1) {
         return 0;
      } else if (var0 == null) {
         return -1;
      } else if (var1 == null) {
         return 1;
      } else {
         int var2 = Integer.compare(var0.top(), var1.top());
         if (var2 != 0) {
            return var2;
         } else {
            var2 = Integer.compare(var0.bottom(), var1.bottom());
            if (var2 != 0) {
               return var2;
            } else {
               var2 = Integer.compare(var0.left(), var1.left());
               return var2 != 0 ? var2 : Integer.compare(var0.right(), var1.right());
            }
         }
      }
   }

   public static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable TextureSetup var0, @Nullable TextureSetup var1) {
      if (var0 == var1) {
         return 0;
      } else if (var0 == null) {
         return -1;
      } else {
         return var1 == null
            ? 1
            : Integer.compare(
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var0)
                  .lunar$sortKey(),
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                  .lunar$sortKey()
            );
      }
   }
}
