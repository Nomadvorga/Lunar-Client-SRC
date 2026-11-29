package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HICIOHHOROCHOCRHOHCCHHOCCIHOHO;

public enum IROORICIORORHHCIRCHOCRHIOOCHHR {
   COLOR("color"),
   DATE("date"),
   DATE_TIME("date-time"),
   EMAIL("email"),
   HOST_NAME("host-name"),
   IP_ADDRESS("ip-address"),
   IPV6("ipv6"),
   PHONE("phone"),
   REGEX("regex"),
   STYLE("style"),
   TIME("time"),
   URI("uri"),
   UTC_MILLISEC("utc-millisec"),
   UUID("uuid");

   private final String _desc;

   private IROORICIORORHHCIRCHOCRHIOOCHHR(String var3) {
      this._desc = var3;
   }

   @HICIOHHOROCHOCRHOHCCHHOCCIHOHO
   @Override
   public String toString() {
      return this._desc;
   }
}
