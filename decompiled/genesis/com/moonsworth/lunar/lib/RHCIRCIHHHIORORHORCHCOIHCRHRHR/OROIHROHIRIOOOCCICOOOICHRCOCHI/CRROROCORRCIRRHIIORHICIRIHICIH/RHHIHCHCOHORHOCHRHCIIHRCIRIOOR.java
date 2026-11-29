package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.util.concurrent.ConcurrentHashMap;

public final class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends ConcurrentHashMap<String, String> {
   private static final long IOCCIRORHORIRHHIIOHRRRIHICROCH = 1L;
   private static final int RIHIOHRIOIHHRCRRCRHORRCOIRCHII = 180;
   public static final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR HIHRRHIOHIHIRROIHHCRCHIORHRHOC = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR();
   private final Object IRIHROIHHHHICCCOCOIIOORROCIRIO = new Object();

   private RHHIHCHCOHORHOCHRHCIIHRCIRIOOR() {
      super(180, 0.8F, 4);
   }

   public String ORRRHRHHCHRRHHHIOHRHHHRCIIRCOH(String var1) {
      String var2 = this.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         if (this.size() >= 180) {
            synchronized (this.IRIHROIHHHHICCCOCOIIOORROCIRIO) {
               if (this.size() >= 180) {
                  this.clear();
               }
            }
         }

         var2 = var1.intern();
         this.put(var2, var2);
         return var2;
      }
   }
}
