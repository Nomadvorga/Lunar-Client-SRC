package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import java.math.BigDecimal;
import java.math.BigInteger;

public class ORIRROORIIOOHHOHRIHCCRRHIORIOI extends RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   protected final short CCCHOROHHHOCIHCRHOCICRRROHRCHI;

   public ORIRROORIIOOHHOHRIHCCRRHIORIOI(short var1) {
      this.CCCHOROHHHOCIHCRHOCICRRROHRCHI = var1;
   }

   public static ORIRROORIIOOHHOHRIHCCRRHIORIOI RORCHCRHRCIRHCHROIRCOCCICRHOIR(short var0) {
      return new ORIRROORIIOOHHOHRIHCCRRHIORIOI(var0);
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI RRRRIRHCCOCCHCORRRHHHIICHOOIHH() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI OICIIOHHIORRHHHOOCHICOOCIORCHH() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.INT;
   }

   @Override
   public boolean HOIROIHIHHRRORIROHRIOORRIOOROI() {
      return true;
   }

   @Override
   public boolean IOCCHOIHCRRRCCICCIIRIOIOHORRHR() {
      return true;
   }

   @Override
   public boolean CHIIOOORRCRHRRRICHRHRROOIHCCHR() {
      return true;
   }

   @Override
   public boolean HRCRCIHOROOOOHHRHHIHHCCHOCCOOI() {
      return true;
   }

   @Override
   public Number OHRRCRRHCHHRICOHHHCOCICORRHORC() {
      return this.CCCHOROHHHOCIHCRHOCICRRROHRCHI;
   }

   @Override
   public short shortValue() {
      return this.CCCHOROHHHOCIHCRHOCICRRROHRCHI;
   }

   @Override
   public int intValue() {
      return this.CCCHOROHHHOCIHCRHOCICRRROHRCHI;
   }

   @Override
   public long longValue() {
      return (long)this.CCCHOROHHHOCIHCRHOCICRRROHRCHI;
   }

   @Override
   public float floatValue() {
      return (float)this.CCCHOROHHHOCIHCRHOCICRRROHRCHI;
   }

   @Override
   public double doubleValue() {
      return (double)this.CCCHOROHHHOCIHCRHOCICRRROHRCHI;
   }

   @Override
   public BigDecimal OORHCHHCCOOIOICOICHOHHCHIOCIRI() {
      return BigDecimal.valueOf((long)this.CCCHOROHHHOCIHCRHOCICRRROHRCHI);
   }

   @Override
   public BigInteger bigIntegerValue() {
      return BigInteger.valueOf((long)this.CCCHOROHHHOCIHCRHOCICRRROHRCHI);
   }

   @Override
   public String OHROOIOCIIHHIORORCOHRIRCIOOCII() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.toString(
         this.CCCHOROHHHOCIHCRHOCICRRROHRCHI
      );
   }

   @Override
   public boolean asBoolean(boolean var1) {
      return this.CCCHOROHHHOCIHCRHOCICRRROHRCHI != 0;
   }

   @Override
   public final void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      var1.RCOORCCHCORROOCRICIICHHOIOROOI(this.CCCHOROHHHOCIHCRHOCICRRROHRCHI);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return var1 instanceof ORIRROORIIOOHHOHRIHCCRRHIORIOI
            ? ((ORIRROORIIOOHHOHRIHCCRRHIORIOI)var1).CCCHOROHHHOCIHCRHOCICRRROHRCHI == this.CCCHOROHHHOCIHCRHOCICRRROHRCHI
            : false;
      }
   }

   @Override
   public int hashCode() {
      return this.CCCHOROHHHOCIHCRHOCICRRROHRCHI;
   }
}
