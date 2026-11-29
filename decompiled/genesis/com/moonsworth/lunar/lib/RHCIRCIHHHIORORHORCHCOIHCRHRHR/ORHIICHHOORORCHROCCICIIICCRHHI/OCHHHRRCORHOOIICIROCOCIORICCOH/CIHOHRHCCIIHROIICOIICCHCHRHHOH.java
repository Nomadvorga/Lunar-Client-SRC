package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HICIOHHOROCHOCRHOHCCHHOCCIHOHO;
import java.util.HashMap;
import java.util.Map;

public enum CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   STRING,
   NUMBER,
   INTEGER,
   BOOLEAN,
   OBJECT,
   ARRAY,
   NULL,
   ANY;

   private static final Map<String, CIHOHRHCCIIHROIICOIICCHCHRHHOH> _byLCName = new HashMap<>();

   @HICIOHHOROCHOCRHOHCCHHOCCIHOHO
   public String value() {
      return this.name().toLowerCase();
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR
   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH forValue(String var0) {
      return _byLCName.get(var0);
   }

   static {
      for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 : values()) {
         _byLCName.put(var3.name().toLowerCase(), var3);
      }
   }
}
