package com.moonsworth.lunar.ichor.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public class ORIRROORIIOOHHOHRIHCCRRHIORIOI implements com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private static final Map<String, Pattern> RROOICIORHRIHORCOICHCOROCOCCHH = new ConcurrentHashMap<>();
   private final Pattern HRIORHICIRHORHCIRICCIHCCRCHRCR;

   public ORIRROORIIOOHHOHRIHCCRRHIORIOI(String var1) {
      this.HRIORHICIRHORHCIRICCIHCCRCHRCR = com.moonsworth.lunar.ichor.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIRRHOROOCROOOIRCRCOICIIORCOIH(var1);
   }

   @Override
   public boolean shouldApply(com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      return this.HRIORHICIRHORHCIRICCIHCCRCHRCR.matcher(var1.className()).matches();
   }
}
