package com.moonsworth.lunar.ichor.util;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   private static final ThreadLocal<CCCRIROROCORHRRIIOCIOHRCROIOHH> ICHRIROOHOHCCRICHOHHCICOHHRHCI = ThreadLocal.withInitial(
      CCCRIROROCORHRRIIOCIOHRCROIOHH::new
   );
   private final Map<String, Deque<String>> OCOCROHOCHHIHRRRHHIRCOCROOHRHH = new HashMap<>();

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH OCRHIHCRIIOIHCHCHRCCROOIHIHHRR() {
      return ICHRIROOHOHCCRICHOHHCICOHHRHCI.get();
   }

   public String CRHCICCHICHHRRIIHHHOCOHIHCRHRH(String var1) {
      String var2 = CHIOICCRIHCRHRHIOOCOHIOCCCHCRH.repeat("*", 70);
      Object var3 = "/" + var2 + "\\\n";
      String var4 = "\\" + var2 + "/\n";
      StringBuilder var5 = new StringBuilder();

      for (Iterator var6 = this.HIIOIICHOHRIHCRCHROOIRHRHCCHCH(var1).descendingIterator(); var6.hasNext(); var5.append(" *|\n")) {
         String var7 = "|* " + (String)var6.next();
         var5.append(var7);
         int var8 = var3.length() - (var7.length() + 2);
         if (var8 > 0) {
            var5.append(CHIOICCRIHCRHRHIOOCOHIOCCCHCRH.repeat(" ", var8 - 2));
         }
      }

      return var3 + var5 + var4;
   }

   public Deque<String> HIIOIICHOHRIHCRCHROOIRHRHCCHCH(String var1) {
      return this.OCOCROHOCHHIHRRRHHIRCOCROOHRHH.computeIfAbsent(var1, var0 -> new ArrayDeque<>());
   }

   public void RRHROOCROHIROIORRIROHOORHRIROI(String var1, String var2) {
      this.HIIOIICHOHRIHCRCHROOIRHRHCCHCH(var1).push(var2);
   }

   public void CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH(String var1, String var2) {
      this.HIIOIICHOHRIHCRCHROOIRHRHCCHCH(var1).removeFirstOccurrence(var2);
   }
}
