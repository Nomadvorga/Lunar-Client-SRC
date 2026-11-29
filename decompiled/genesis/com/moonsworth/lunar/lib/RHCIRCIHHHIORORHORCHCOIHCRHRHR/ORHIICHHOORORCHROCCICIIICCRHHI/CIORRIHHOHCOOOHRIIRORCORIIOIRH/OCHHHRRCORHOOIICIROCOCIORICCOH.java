package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class OCHHHRRCORHOOIICIROCOCIORICCOH implements Serializable {
   private static final long OORHCRRIOOCCCROOORHIRCOIRCICOI = 1L;
   private static final OCHHHRRCORHOOIICIROCOCIORICCOH ROHICOCOCRORHRICHHIROIOCHROHRC = new OCHHHRRCORHOOIICIROCOCIORICCOH(1, 0, new Object[4]);
   private final int IRIRRRCCHHCRCIRIICIHIIIRHIICRR;
   private final int OHCIIOIRCIRRCCIRICHRICRRRHIICI;
   private final Object[] CHHCIIRHHOCRHHCCIHRIHORRIHHOOI;

   private OCHHHRRCORHOOIICIROCOCIORICCOH(int var1, int var2, Object[] var3) {
      this.IRIRRRCCHHCRCIRIICIHIIIRHIICRR = var1;
      this.OHCIIOIRCIRRCCIRICHRICRRRHIICI = var2;
      this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI = var3;
   }

   public static <T> OCHHHRRCORHOOIICIROCOCIORICCOH HCICOOROOIHHHHOCICIHRORRHCIRHC(Map<String, T> var0) {
      if (var0.isEmpty()) {
         return ROHICOCOCRORHRICHHIROIOCHROHRC;
      } else {
         int var1 = COIIHHRCCCICHHCORIORHOICIHCRIH(var0.size());
         int var2 = var1 - 1;
         int var3 = (var1 + (var1 >> 1)) * 2;
         Object[] var4 = new Object[var3];
         byte var5 = 0;

         for (Entry var7 : var0.entrySet()) {
            String var8 = (String)var7.getKey();
            if (var8 != null) {
               int var9 = var8.hashCode() & var2;
               int var10 = var9 + var9;
               if (var4[var10] != null) {
                  var10 = var1 + (var9 >> 1) << 1;
                  if (var4[var10] != null) {
                     var10 = (var1 + (var1 >> 1) << 1) + var5;
                     var5 += 2;
                     if (var10 >= var4.length) {
                        var4 = Arrays.copyOf(var4, var4.length + 4);
                     }
                  }
               }

               var4[var10] = var8;
               var4[var10 + 1] = var7.getValue();
            }
         }

         return new OCHHHRRCORHOOIICIROCOCIORICCOH(var2, var5, var4);
      }
   }

   private static final int COIIHHRCCCICHHCORIORHOICIHCRIH(int var0) {
      if (var0 <= 5) {
         return 8;
      } else if (var0 <= 12) {
         return 16;
      } else {
         int var1 = var0 + (var0 >> 2);
         byte var2 = 32;

         while (var2 < var1) {
            var2 += var2;
         }

         return var2;
      }
   }

   public Object IRIHCORCRIRCCIHHCCIOCCIIROHOOC(String var1) {
      int var2 = var1.hashCode() & this.IRIRRRCCHHCRCIRIICIHIIIRHIICRR;
      int var3 = var2 << 1;
      Object var4 = this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var3];
      return var4 != var1 && !var1.equals(var4) ? this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2, var4) : this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var3 + 1];
   }

   private final Object ORHIICHHOORORCHROCCICIIICCRHHI(String var1, int var2, Object var3) {
      if (var3 == null) {
         return null;
      } else {
         int var4 = this.IRIRRRCCHHCRCIRIICIHIIIRHIICRR + 1;
         int var5 = var4 + (var2 >> 1) << 1;
         var3 = this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var5];
         if (var1.equals(var3)) {
            return this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var5 + 1];
         } else {
            if (var3 != null) {
               int var6 = var4 + (var4 >> 1) << 1;

               for (int var7 = var6 + this.OHCIIOIRCIRRCCIRICHRICRRRHIICI; var6 < var7; var6 += 2) {
                  var3 = this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var6];
                  if (var3 == var1 || var1.equals(var3)) {
                     return this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var6 + 1];
                  }
               }
            }

            return null;
         }
      }
   }

   public Object CHOHOOICCORIICIRHIRHOHOOHCORII(String var1) {
      byte var2 = 0;

      for (int var3 = this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI.length; var2 < var3; var2 += 2) {
         Object var4 = this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var2];
         if (var4 != null) {
            String var5 = (String)var4;
            if (var5.equalsIgnoreCase(var1)) {
               return this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var2 + 1];
            }
         }
      }

      return null;
   }

   public List<String> HIRCRCCIOOHCIIOHOCRRIOCHRHOIIO() {
      int var1 = this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI.length;
      ArrayList var2 = new ArrayList(var1 >> 2);

      for (byte var3 = 0; var3 < var1; var3 += 2) {
         Object var4 = this.CHHCIIRHHOCRHHCCIHRIHORRIHHOOI[var3];
         if (var4 != null) {
            var2.add((String)var4);
         }
      }

      return var2;
   }
}
