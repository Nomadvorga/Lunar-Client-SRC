package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI extends OCHHHRRCORHOOIICIROCOCIORICCOH {
   private final char[][] HHHCRCCIIHCCIHCRHCHHCIHHHIRRRH;
   private final int OHHOHIHRCCCROIOCRHOROIHICHCRHI;
   private final int RICCHIROIOICCCIRIRRIHOORROCHCO;
   private final int ORRCOOHOROOOHRHICIIHRRROIHCHOH;
   private final char CHOCRHHHHHIIROOCIHOIHCOIOCICOI;
   private final char IOHHOOCOHRHHCCHCCOHROIIRHIOCHR;

   protected ORHIICHHOORORCHROCCICIIICCRHHI(Map<Character, String> var1, int var2, int var3, @Nullable String var4) {
      this(OROIHROHIRIOOOCCICOOOICHRCOCHI.OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1), var2, var3, var4);
   }

   protected ORHIICHHOORORCHROCCICIIICCRHHI(OROIHROHIRIOOOCCICOOOICHRCOCHI var1, int var2, int var3, @Nullable String var4) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      this.HHHCRCCIIHCCIHCRHCHHCIHHHIRRRH = var1.getReplacementArray();
      this.OHHOHIHRCCCROIOCRHOROIHICHCRHI = this.HHHCRCCIIHCCIHCRHCHHCIHHHIRRRH.length;
      if (var3 < var2) {
         var3 = -1;
         var2 = Integer.MAX_VALUE;
      }

      this.RICCHIROIOICCCIRIRRIHOORROCHCO = var2;
      this.ORRCOOHOROOOHRHICIIHRRROIHCHOH = var3;
      if (var2 >= 55296) {
         this.CHOCRHHHHHIIROOCIHOIHCOIOCICOI = '\uffff';
         this.IOHHOOCOHRHHCCHCCOHROIIRHIOCHR = 0;
      } else {
         this.CHOCRHHHHHIIROOCIHOIHCOIOCICOI = (char)var2;
         this.IOHHOOCOHRHHCCHCCOHROIIRHIOCHR = (char)Math.min(var3, 55295);
      }
   }

   @Override
   public final String escape(String var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);

      for (int var2 = 0; var2 < var1.length(); var2++) {
         char var3 = var1.charAt(var2);
         if (var3 < this.OHHOHIHRCCCROIOCRHOROIHICHCRHI && this.HHHCRCCIIHCCIHCRHCHHCIHHHIRRRH[var3] != null
            || var3 > this.IOHHOOCOHRHHCCHCCOHROIIRHIOCHR
            || var3 < this.CHOCRHHHHHIIROOCIHOIHCOIOCICOI) {
            return this.HICIOHHOROCHOCRHOHCCHHOCCIHOHO(var1, var2);
         }
      }

      return var1;
   }

   @Override
   protected final char[] escape(int var1) {
      if (var1 < this.OHHOHIHRCCCROIOCRHOROIHICHCRHI) {
         char[] var2 = this.HHHCRCCIIHCCIHCRHCHHCIHHHIRRRH[var1];
         if (var2 != null) {
            return var2;
         }
      }

      return var1 >= this.RICCHIROIOICCCIRIRRIHOORROCHCO && var1 <= this.ORRCOOHOROOOHRHICIIHRRROIHCHOH ? null : this.escapeUnsafe(var1);
   }

   @Override
   protected final int nextEscapeIndex(CharSequence var1, int var2, int var3) {
      while (var2 < var3) {
         char var4 = var1.charAt(var2);
         if ((var4 >= this.OHHOHIHRCCCROIOCRHOROIHICHCRHI || this.HHHCRCCIIHCCIHCRHCHHCIHHHIRRRH[var4] == null)
            && var4 <= this.IOHHOOCOHRHHCCHCCOHROIIRHIOCHR
            && var4 >= this.CHOCRHHHHHIIROOCIHOIHCOIOCICOI) {
            var2++;
            continue;
         }
         break;
      }

      return var2;
   }

   protected abstract char[] escapeUnsafe(int var1);
}
