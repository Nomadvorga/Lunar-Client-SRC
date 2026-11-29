package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   private final Map<Character, String> ICHIHICRHCCRCIHORRORICHHCORCRI;
   private int max = -1;

   public CCCRIROROCORHRRIIOCIOHRCROIOHH() {
      this.ICHIHICRHCCRCIHORRORICHHCORCRI = new HashMap<>();
   }

   @CanIgnoreReturnValue
   public CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(char var1, String var2) {
      this.ICHIHICRHCCRCIHORRORICHHCORCRI.put(var1, COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2));
      if (var1 > this.max) {
         this.max = var1;
      }

      return this;
   }

   @CanIgnoreReturnValue
   public CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(char[] var1, String var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);

      for (char var6 : var1) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var2);
      }

      return this;
   }

   public char[][] toArray() {
      char[][] var1 = new char[this.max + 1][];

      for (Entry var3 : this.ICHIHICRHCCRCIHORRORICHHCORCRI.entrySet()) {
         var1[var3.getKey()] = ((String)var3.getValue()).toCharArray();
      }

      return var1;
   }

   public RCOORCCHCORROOCRICIICHHOIOROOI RIHIRCRICOOIOIHIROIIRHCOHCOHOH() {
      return new CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.toArray());
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      private final char[][] CHIHRROOCOIHRCHRIRHICIOHRHOOII;
      private final int CCRROROHIHIICOCOHORIICOCCROCIC;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(char[][] var1) {
         this.CHIHRROOCOIHRCHRIRHICIOHRHOOII = var1;
         this.CCRROROHIHIICOCOHORIICOCCROCIC = var1.length;
      }

      @Override
      public String escape(String var1) {
         int var2 = var1.length();

         for (int var3 = 0; var3 < var2; var3++) {
            char var4 = var1.charAt(var3);
            if (var4 < this.CHIHRROOCOIHRCHRIRHICIOHRHOOII.length && this.CHIHRROOCOIHRCHRIRHICIOHRHOOII[var4] != null) {
               return this.HIRRCRHRCICRRCHRRIHROICHCCIRRH(var1, var3);
            }
         }

         return var1;
      }

      @Override
      protected char[] escape(char var1) {
         return var1 < this.CCRROROHIHIICOCOHORIICOCCROCIC ? this.CHIHRROOCOIHRCHRIRHICIOHRHOOII[var1] : null;
      }
   }
}
