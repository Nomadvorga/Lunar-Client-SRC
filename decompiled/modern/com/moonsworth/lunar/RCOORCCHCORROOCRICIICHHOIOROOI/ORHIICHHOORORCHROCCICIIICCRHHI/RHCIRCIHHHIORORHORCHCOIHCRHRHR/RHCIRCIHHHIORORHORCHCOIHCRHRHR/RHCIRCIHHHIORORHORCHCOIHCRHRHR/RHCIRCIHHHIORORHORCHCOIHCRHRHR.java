package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;
import lombok.Generated;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.OnlineServerEntry;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public static void ORCHHROHIHOORHOHHCRRCOOIROCCIC(Object var0) {
      if (var0 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
         var1.lunar$setDraggingServer(null);
      }
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var0, double var1, double var3, int var5) {
      if (var5 == 0 && var0 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI var6) {
         ServerData var7 = var6.lunar$getDraggingServer();
         if (var7 != null) {
            ServerSelectionList var8 = (ServerSelectionList)var0;
            ServerList var9 = var8.screen.getServers();
            int var10 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9, var7);
            if (var10 == -1) {
               var6.lunar$setDraggingServer(null);
            } else if (((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0)
               .bridge$getEntryAtPosition(var1, var3) instanceof OnlineServerEntry var12) {
               int var13 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9, var12.getServerData());
               if (var13 != -1) {
                  CIHOHRHCCIIHROIICOIICCHCHRHHOH var14 = (CIHOHRHCCIIHROIICOIICCHCHRHHOH)var9;
                  int var15 = var10;

                  while (var15 != var13) {
                     int var16 = var15 < var13 ? var15 + 1 : var15 - 1;
                     if (!var14.bridge$canSwapServers(var15, var16)) {
                        break;
                     }

                     ((ORHIICHHOORORCHROCCICIIICCRHHI)var12).bridge$swap(var15, var16);
                     var15 = var16;
                  }
               }
            }
         }
      }
   }

   private static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(ServerList var0, ServerData var1) {
      for (int var2 = 0; var2 < var0.size(); var2++) {
         if (var0.get(var2) == var1) {
            return var2;
         }
      }

      return -1;
   }

   @Generated
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
