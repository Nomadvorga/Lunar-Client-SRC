package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import java.math.BigDecimal;
import java.math.BigInteger;

public class ORHIICHHOORORCHROCCICIIICCRHHI extends RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   private static final BigInteger CIOOHIIOHICCOIRIICOOIOOOOOICOH = BigInteger.valueOf(-2147483648L);
   private static final BigInteger CIOHOIHCRIOCIHIOCCHRIRIIOHHHRC = BigInteger.valueOf(2147483647L);
   private static final BigInteger CHCHHRROORHIHHHIOHRRCIROCRHHOC = BigInteger.valueOf(Long.MIN_VALUE);
   private static final BigInteger CCHRROOCOOOICRIRRCCOICRRIHCOHI = BigInteger.valueOf(Long.MAX_VALUE);
   protected final BigInteger HHCOCCROROIIICIOIROOOHHHIOHHCI;

   public ORHIICHHOORORCHROCCICIIICCRHHI(BigInteger var1) {
      this.HHCOCCROROIIICIOIROOOHHHIOHHCI = var1;
   }

   public static ORHIICHHOORORCHROCCICIIICCRHHI RCOORCCHCORROOCRICIICHHOIOROOI(BigInteger var0) {
      return new ORHIICHHOORORCHROCCICIIICCRHHI(var0);
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI RRRRIRHCCOCCHCORRRHHHIICHOOIHH() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI OICIIOHHIORRHHHOOCHICOOCIORCHH() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.BIG_INTEGER;
   }

   @Override
   public boolean HOIROIHIHHRRORIROHRIOORRIOOROI() {
      return true;
   }

   @Override
   public boolean IRRROCCHCIORRCOOHIRIOCCOROROCC() {
      return true;
   }

   @Override
   public boolean CHIIOOORRCRHRRRICHRHRROOIHCCHR() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.compareTo(CIOOHIIOHICCOIRIICOOIOOOOOICOH) >= 0
         && this.HHCOCCROROIIICIOIROOOHHHIOHHCI.compareTo(CIOHOIHCRIOCIHIOCCHRIRIIOHHHRC) <= 0;
   }

   @Override
   public boolean HRCRCIHOROOOOHHRHHIHHCCHOCCOOI() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.compareTo(CHCHHRROORHIHHHIOHRRCIROCRHHOC) >= 0
         && this.HHCOCCROROIIICIOIROOOHHHIOHHCI.compareTo(CCHRROOCOOOICRIRRCCOICRRIHCOHI) <= 0;
   }

   @Override
   public Number OHRRCRRHCHHRICOHHHCOCICORRHORC() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI;
   }

   @Override
   public short shortValue() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.shortValue();
   }

   @Override
   public int intValue() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.intValue();
   }

   @Override
   public long longValue() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.longValue();
   }

   @Override
   public BigInteger bigIntegerValue() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI;
   }

   @Override
   public float floatValue() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.floatValue();
   }

   @Override
   public double doubleValue() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.doubleValue();
   }

   @Override
   public BigDecimal OORHCHHCCOOIOICOICHOHHCHIOCIRI() {
      return new BigDecimal(this.HHCOCCROROIIICIOIROOOHHHIOHHCI);
   }

   @Override
   public String OHROOIOCIIHHIORORCOHRIRCIOOCII() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.toString();
   }

   @Override
   public boolean asBoolean(boolean var1) {
      return !BigInteger.ZERO.equals(this.HHCOCCROROIIICIOIROOOHHHIOHHCI);
   }

   @Override
   public final void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      var1.ORHIICHHOORORCHROCCICIIICCRHHI(this.HHCOCCROROIIICIOIROOOHHHIOHHCI);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return !(var1 instanceof ORHIICHHOORORCHROCCICIIICCRHHI)
            ? false
            : ((ORHIICHHOORORCHROCCICIIICCRHHI)var1).HHCOCCROROIIICIOIROOOHHHIOHHCI.equals(this.HHCOCCROROIIICIOIROOOHHHIOHHCI);
      }
   }

   @Override
   public int hashCode() {
      return this.HHCOCCROROIIICIOIROOOHHHIOHHCI.hashCode();
   }
}
