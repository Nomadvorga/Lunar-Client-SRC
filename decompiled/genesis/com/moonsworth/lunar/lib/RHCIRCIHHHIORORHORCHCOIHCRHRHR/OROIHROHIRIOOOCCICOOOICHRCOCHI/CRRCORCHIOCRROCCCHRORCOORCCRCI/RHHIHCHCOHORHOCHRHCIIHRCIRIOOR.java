package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import java.util.Arrays;

public final class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends ORHIICHHOORORCHROCCICIIICCRHHI {
   private final int IOOIIOHCCICCOCHICHRORHHOIRHRIC;
   private final int IRHCCOCORHCCORRIIHRIOIHHOOHOHC;
   private final int ICCOIHHOIIOCROHHHOHOHRHRORIIIO;
   private final int OHOHOOHOROIROCHHRCCHCHIOIOCOIO;
   private final int RHHICHOHORIOIICHICOORORCOHCCHO;
   private final int[] IRCRICCOCHIHOROCHICOHORIHOOROI;

   RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(String var1, int var2, int var3, int var4, int var5, int var6, int[] var7, int var8) {
      super(var1, var2);
      this.IOOIIOHCCICCOCHICHRORHHOIRHRIC = var3;
      this.IRHCCOCORHCCORRIIHRIOIHHOOHOHC = var4;
      this.ICCOIHHOIIOCROHHHOHOHRHRORIIIO = var5;
      this.OHOHOOHOROIROCHHRCCHCHIOIOCOIO = var6;
      this.IRCRICCOCHIHOROCHICOHORIHOOROI = var7;
      this.RHHICHOHORIOIICHICOORORCOHCCHO = var8;
   }

   public static RHHIHCHCOHORHOCHRHCIIHRCIRIOOR RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var0, int var1, int[] var2, int var3) {
      if (var3 < 4) {
         throw new IllegalArgumentException();
      } else {
         int var4 = var2[0];
         int var5 = var2[1];
         int var6 = var2[2];
         int var7 = var2[3];
         int var8 = var3 - 4;
         int[] var9;
         if (var8 > 0) {
            var9 = Arrays.copyOfRange(var2, 4, var3);
         } else {
            var9 = null;
         }

         return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var0, var1, var4, var5, var6, var7, var9, var3);
      }
   }

   @Override
   public boolean OICICCHIRCCHOORRRIHRCICCIOHCRR(int var1) {
      return false;
   }

   @Override
   public boolean CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(int var1, int var2) {
      return false;
   }

   @Override
   public boolean CICIRIHIHICHRCICCCHORCIHCORROO(int var1, int var2, int var3) {
      return false;
   }

   @Override
   public boolean RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(int[] var1, int var2) {
      if (var2 != this.RHHICHOHORIOIICHICOORORCOHCCHO) {
         return false;
      } else if (var1[0] != this.IOOIIOHCCICCOCHICHRORHHOIRHRIC) {
         return false;
      } else if (var1[1] != this.IRHCCOCORHCCORRIIHRIOIHHOOHOHC) {
         return false;
      } else if (var1[2] != this.ICCOIHHOIIOCROHHHOHOHRHRORIIIO) {
         return false;
      } else if (var1[3] != this.OHOHOOHOROIROCHHRCCHCHIOIOCOIO) {
         return false;
      } else {
         switch (var2) {
            case 8:
               if (var1[7] != this.IRCRICCOCHIHOROCHICOHORIHOOROI[3]) {
                  return false;
               }
            case 7:
               if (var1[6] != this.IRCRICCOCHIHOROCHICOHORIHOOROI[2]) {
                  return false;
               }
            case 6:
               if (var1[5] != this.IRCRICCOCHIHOROCHICOHORIHOOROI[1]) {
                  return false;
               }
            case 5:
               if (var1[4] != this.IRCRICCOCHIHOROCHICOHORIHOOROI[0]) {
                  return false;
               }
            case 4:
               return true;
            default:
               return this.RRIICOOICHCROIHHHOHROHOIOROORH(var1);
         }
      }
   }

   private final boolean RRIICOOICHCROIHHHOHROHOIOROORH(int[] var1) {
      int var2 = this.RHHICHOHORIOIICHICOORORCOHCCHO - 4;

      for (int var3 = 0; var3 < var2; var3++) {
         if (var1[var3 + 4] != this.IRCRICCOCHIHOROCHICOHORIHOOROI[var3]) {
            return false;
         }
      }

      return true;
   }
}
