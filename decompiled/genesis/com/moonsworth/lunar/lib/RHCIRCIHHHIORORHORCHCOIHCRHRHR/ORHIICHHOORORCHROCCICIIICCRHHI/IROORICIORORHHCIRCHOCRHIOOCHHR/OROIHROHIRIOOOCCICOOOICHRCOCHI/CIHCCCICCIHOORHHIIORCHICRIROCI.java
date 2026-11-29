package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;

public class CIHCCCICCIHOORHHIIORCHICRIROCI extends CHIOICCRIHCRHRHIOOCOHIOCCCHCRH<InetSocketAddress> {
   public CIHCCCICCIHOORHHIIORCHICRIROCI() {
      super(InetSocketAddress.class);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      InetSocketAddress var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      InetAddress var4 = var1.getAddress();
      String var5 = var4 == null ? var1.getHostName() : var4.toString().trim();
      int var6 = var5.indexOf(47);
      if (var6 >= 0) {
         if (var6 == 0) {
            var5 = var4 instanceof Inet6Address ? "[" + var5.substring(1) + "]" : var5.substring(1);
         } else {
            var5 = var5.substring(0, var6);
         }
      }

      var2.writeString(var5 + ":" + var1.getPort());
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      InetSocketAddress var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH var4
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI var5 = var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var2,
         var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            InetSocketAddress.class,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING
         )
      );
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3);
      var4.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var5);
   }
}
