package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.Arrays;

abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   public static final String ORCRRCOHCOIOHIROORHCCCHIOROICR = "offset < 0 or length > str.length";
   public static final String HOOHHCICOIOCRRRCCIHRROCHCOOICH = "illegal syntax";
   public static final String CHIIRRIOOOCIOHORRICCICRIOIRRIH = "value exceeds limits";
   static final byte CCHIRHRIHCCRRHIHCCORIRRCHOCHRO = -4;
   static final byte RHCOOICROHHRHRROROHCROHIIOHOCO = -1;
   static final byte[] HICOOOCRRIRHHROCOCROOIORHCHIOO = new byte[256];

   protected static byte charAt(byte[] var0, int var1, int var2) {
      return var1 < var2 ? var0[var1] : 0;
   }

   protected static char charAt(char[] var0, int var1, int var2) {
      return var1 < var2 ? var0[var1] : '\u0000';
   }

   protected static char charAt(CharSequence var0, int var1, int var2) {
      return var1 < var2 ? var0.charAt(var1) : '\u0000';
   }

   protected static int lookupHex(byte var0) {
      return HICOOOCRRIRHHROCOCROOIORHCHIOO[var0 & 0xFF];
   }

   protected static int lookupHex(char var0) {
      return var0 < 128 ? HICOOOCRRIRHHROCOCROOIORHCHIOO[var0] : -1;
   }

   static {
      Arrays.fill(HICOOOCRRIRHHROCOCROOIORHCHIOO, (byte)-1);

      for (char var0 = '0'; var0 <= '9'; var0++) {
         HICOOOCRRIRHHROCOCROOIORHCHIOO[var0] = (byte)(var0 - '0');
      }

      for (char var1 = 'A'; var1 <= 'F'; var1++) {
         HICOOOCRRIRHHROCOCROOIORHCHIOO[var1] = (byte)(var1 - 'A' + 10);
      }

      for (char var2 = 'a'; var2 <= 'f'; var2++) {
         HICOOOCRRIRHHROCOCROOIORHCHIOO[var2] = (byte)(var2 - 'a' + 10);
      }

      for (char var3 = '.'; var3 <= '.'; var3++) {
         HICOOOCRRIRHHROCOCROOIORHCHIOO[var3] = -4;
      }
   }
}
