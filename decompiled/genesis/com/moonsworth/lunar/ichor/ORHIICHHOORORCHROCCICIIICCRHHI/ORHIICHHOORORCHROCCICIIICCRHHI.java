package com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import org.objectweb.asm.ClassWriter;

public final class ORHIICHHOORORCHROCCICIIICCRHHI extends ClassWriter {
   private final CCCRIROROCORHRRIIOCIOHRCROIOHH RRIHICOIHOHICHHHRROHCOHCIOHORO;
   private final com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI IHROOOORHOCCIOCHRORIRHHCOIIRIR;
   private final RHCIRCIHHHIORORHORCHCOIHCRHRHR OCCCHOHOIHOHCHIORRCHIRCOHHIHOO;

   public ORHIICHHOORORCHROCCICIIICCRHHI(int var1, CCCRIROROCORHRRIIOCIOHRCROIOHH var2, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var3) {
      super(var1);
      this.RRIHICOIHOHICHHHRROHCOHCIOHORO = var2;
      this.IHROOOORHOCCIOCHRORIRHHCOIIRIR = var3;
      this.OCCCHOHOIHOHCHIORRCHIRCOHHIHOO = new com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var2, var3
      );
   }

   @Override
   protected String getCommonSuperClass(String var1, String var2) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OCCCHOHOIHOHCHIORRCHIRCOHHIHOO, var1, var2);
   }

   public static String RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHCIRCIHHHIORORHORCHCOIHCRHRHR var0, String var1, String var2) {
      OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var0.provide(var1);
      OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = var0.provide(var2);
      if (var3 == null || var4 == null) {
         return "java/lang/Object";
      } else if (var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4)) {
         return var3.name();
      } else if (var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3)) {
         return var4.name();
      } else if (var3.ROIHHHHOHIIHCHCHOHIORORICOHIOI() != null && var4.ROIHHHHOHIIHCHCHOHIORORICOHIOI() != null) {
         do {
            var3 = var3.ROIHHHHOHIIHCHCHOHIORORICOHIOI();
         } while (!var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4));

         return var3.name();
      } else {
         return "java/lang/Object";
      }
   }
}
