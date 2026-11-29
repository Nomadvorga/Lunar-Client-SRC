package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.Arrays;
import java.util.UUID;

public class OORCIIICCRCICIIOORRCHCROCRHCII extends CIORRIHHOHCOOOHRIIRORCORIIOIRH<UUID> {
   private static final long ICOOIOROORIOCOIOHCIOIORORCHCRH = 1L;
   static final int[] IHRIRCIORIRROHOIIIOCOOCICCOICO = new int[127];

   public OORCIIICCRCICIIOORRCHCROCRHCII() {
      super(UUID.class);
   }

   @Override
   public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      return new UUID(0L, 0L);
   }

   protected UUID CCCRIROROCORHRRIIOCIOHRCROIOHH(
      String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (var1.length() != 36) {
         if (var1.length() == 24) {
            byte[] var15 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIOHRRCROIRIOORRHCIICHHHCOCHCR()
               .decode(var1);
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var15, var2);
         } else {
            return this.RCOORCCHCORROOCRICIICHHOIOROOI(var1, var2);
         }
      } else {
         if (var1.charAt(8) != '-' || var1.charAt(13) != '-' || var1.charAt(18) != '-' || var1.charAt(23) != '-') {
            this.RCOORCCHCORROOCRICIICHHOIOROOI(var1, var2);
         }

         long var3 = (long)this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, 0, var2);
         var3 <<= 32;
         long var5 = (long)this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, 9, var2) << 16;
         var5 |= (long)this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, 14, var2);
         long var7 = var3 + var5;
         int var9 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, 19, var2) << 16 | this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, 24, var2);
         var3 = (long)var9;
         var3 <<= 32;
         var5 = (long)this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, 28, var2);
         var5 = var5 << 32 >>> 32;
         long var10 = var3 | var5;
         return new UUID(var7, var10);
      }
   }

   protected UUID OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Object var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      return var1 instanceof byte[] ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((byte[])var1, var2) : (UUID)super.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
   }

   private UUID RCOORCCHCORROOCRICIICHHOIOROOI(
      String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      return (UUID)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.handledType(), var1, "UUID has to be represented by standard 36-char representation");
   }

   int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var1, int var2, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var3
   ) {
      return (this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2, var3) << 24)
         + (this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2 + 2, var3) << 16)
         + (this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2 + 4, var3) << 8)
         + this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2 + 6, var3);
   }

   int OROIHROHIRIOOOCCICOOOICHRCOCHI(
      String var1, int var2, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var3
   ) {
      return (this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2, var3) << 8) + this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2 + 2, var3);
   }

   int ORHIICHHOORORCHROCCICIIICCRHHI(
      String var1, int var2, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var3
   ) {
      char var4 = var1.charAt(var2);
      char var5 = var1.charAt(var2 + 1);
      if (var4 <= 127 && var5 <= 127) {
         int var6 = IHRIRCIORIRROHOIIIOCOOCICCOICO[var4] << 4 | IHRIRCIORIRROHOIIIOCOOCICCOICO[var5];
         if (var6 >= 0) {
            return var6;
         }
      }

      return var4 <= 127 && IHRIRCIORIRROHOIIIOCOOCICCOICO[var4] >= 0
         ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2 + 1, var3, var5)
         : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3, var4);
   }

   int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var1,
      int var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var3,
      char var4
   ) {
      throw var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, this.handledType(), String.format("Non-hex character '%c' (value 0x%s), not valid for UUID String", var4, Integer.toHexString(var4))
      );
   }

   private UUID RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      byte[] var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (var1.length != 16) {
         throw com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var2.OHCOOCCCHRROCORCRCCCRHCIRROHHI(), "Can only construct UUIDs from byte[16]; got " + var1.length + " bytes", var1, this.handledType()
         );
      } else {
         return new UUID(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, 0), IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1, 8));
      }
   }

   private static long IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(byte[] var0, int var1) {
      long var2 = (long)ORIRROORIIOOHHOHRIHCCRRHIORIOI(var0, var1) << 32;
      long var4 = (long)ORIRROORIIOOHHOHRIHCCRRHIORIOI(var0, var1 + 4);
      var4 = var4 << 32 >>> 32;
      return var2 | var4;
   }

   private static int ORIRROORIIOOHHOHRIHCCRRHIORIOI(byte[] var0, int var1) {
      return var0[var1] << 24 | (var0[var1 + 1] & 0xFF) << 16 | (var0[var1 + 2] & 0xFF) << 8 | var0[var1 + 3] & 0xFF;
   }

   static {
      Arrays.fill(IHRIRCIORIRROHOIIIOCOOCICCOICO, -1);
      int var0 = 0;

      while (var0 < 10) {
         IHRIRCIORIRROHOIIIOCOOCICCOICO[48 + var0] = var0++;
      }

      for (int var1 = 0; var1 < 6; var1++) {
         IHRIRCIORIRROHOIIIOCOOCICCOICO[97 + var1] = 10 + var1;
         IHRIRCIORIRROHOIIIOCOOCICCOICO[65 + var1] = 10 + var1;
      }
   }
}
