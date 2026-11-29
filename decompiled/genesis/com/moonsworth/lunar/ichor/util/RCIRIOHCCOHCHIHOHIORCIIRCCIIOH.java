package com.moonsworth.lunar.ichor.util;

public class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH implements com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private final String[] IHRRRHIHRCRCCRRROIICICHCHCORII;

   public RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(String... var1) {
      this.IHRRRHIHRCRCCRRROIICICHCHCORII = var1;
   }

   @Override
   public boolean shouldApply(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      String var2 = var1.className();

      for (String var6 : this.IHRRRHIHRCRCCRRROIICICHCHCORII) {
         if (var2.startsWith(var6)) {
            return true;
         }
      }

      return false;
   }
}
