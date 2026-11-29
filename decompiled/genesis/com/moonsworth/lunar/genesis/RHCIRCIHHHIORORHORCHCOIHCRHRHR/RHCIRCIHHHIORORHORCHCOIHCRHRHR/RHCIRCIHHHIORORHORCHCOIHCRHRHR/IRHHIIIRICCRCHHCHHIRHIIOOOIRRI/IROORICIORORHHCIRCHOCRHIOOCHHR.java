package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
final class IROORICIORORHHCIRCHOCRHIOOCHHR {
   final String IRHHHORHRORRCIHOOIHCICCOIHCCIH;
   final int HOCOHOCRRHICOOCRHHORHHCOOOHIOC;

   private IROORICIORORHHCIRCHOCRHIOOCHHR(String var1, int var2) {
      this.IRHHHORHRORRCIHOOIHCICCOIHCCIH = var1;
      this.HOCOHOCRRHICOOCRHHORHHCOOOHIOC = var2;
   }

   static IROORICIORORHHCIRCHOCRHIOOCHHR CCCIHIIHCCRORIHHRCICHCIORCIOOC(String var0) {
      if (var0.length() == 0) {
         throw new NumberFormatException("empty string");
      } else {
         char var3 = var0.charAt(0);
         String var1;
         byte var2;
         if (var0.startsWith("0x") || var0.startsWith("0X")) {
            var1 = var0.substring(2);
            var2 = 16;
         } else if (var3 == '#') {
            var1 = var0.substring(1);
            var2 = 16;
         } else if (var3 == '0' && var0.length() > 1) {
            var1 = var0.substring(1);
            var2 = 8;
         } else {
            var1 = var0;
            var2 = 10;
         }

         return new IROORICIORORHHCIRCHOCRHIOOCHHR(var1, var2);
      }
   }
}
