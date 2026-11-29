package com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public record OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   private final String RIRCRCIHHHORICOOCHHHCHCIRCRORH;
   private final OROIHROHIRIOOOCCICOOOICHRCOCHI CHOCHRRCOROHRHRCOCRRHIIIICRRRI;
   private final List<OROIHROHIRIOOOCCICOOOICHRCOCHI> interfaces;
   public static final OROIHROHIRIOOOCCICOOOICHRCOCHI RHIIROIOIRHIHIIIOCHHICCOORCCCC = new OROIHROHIRIOOOCCICOOOICHRCOCHI("java/lang/Object", null, List.of());

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, OROIHROHIRIOOOCCICOOOICHRCOCHI var2, List<OROIHROHIRIOOOCCICOOOICHRCOCHI> var3) {
      this.RIRCRCIHHHORICOOCHHHCHCIRCRORH = var1;
      this.CHOCHRRCOROHRHRCOCRRHIIIICRRRI = var2;
      this.interfaces = var3;
   }

   public String name() {
      return this.RIRCRCIHHHORICOOCHHHCHCIRCRORH.replace('.', '/');
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      if (this.RIRCRCIHHHORICOOCHHHCHCIRCRORH.equals(var1.RIRCRCIHHHORICOOCHHHCHCIRCRORH)) {
         return true;
      } else {
         LinkedHashSet var2 = new LinkedHashSet();

         for (OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var1; var3 != null; var3 = var3.CHOCHRRCOROHRHRCOCRRHIIIICRRRI) {
            var2.add(var3.RIRCRCIHHHORICOOCHHHCHCIRCRORH);
         }

         if (var2.contains(this.RIRCRCIHHHORICOOCHHHCHCIRCRORH)) {
            return true;
         } else {
            Set var4 = OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
            return var4.contains(this.RIRCRCIHHHORICOOCHHHCHCIRCRORH);
         }
      }
   }

   private static Set<String> OROIHROHIRIOOOCCICOOOICHRCOCHI(OROIHROHIRIOOOCCICOOOICHRCOCHI var0) {
      LinkedHashSet var1 = new LinkedHashSet();

      for (OROIHROHIRIOOOCCICOOOICHRCOCHI var3 : var0.interfaces) {
         var1.add(var3.RIRCRCIHHHORICOOCHHHCHCIRCRORH);
         var1.addAll(OROIHROHIRIOOOCCICOOOICHRCOCHI(var3));
      }

      return var1;
   }

   public OROIHROHIRIOOOCCICOOOICHRCOCHI ROIHHHHOHIIHCHCHOHIORORICOHIOI() {
      return this.CHOCHRRCOROHRHRCOCRRHIIIICRRRI;
   }

   public List<OROIHROHIRIOOOCCICOOOICHRCOCHI> ORICHRRIOCOHIOCRHCCICHHOOCRROH() {
      return this.interfaces;
   }
}
