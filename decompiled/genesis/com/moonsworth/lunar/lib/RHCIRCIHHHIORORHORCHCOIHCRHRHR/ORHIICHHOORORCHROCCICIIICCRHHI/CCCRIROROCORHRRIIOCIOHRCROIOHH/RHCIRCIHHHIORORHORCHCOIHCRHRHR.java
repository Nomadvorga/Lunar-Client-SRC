package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.Duration;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   static final DatatypeFactory OHICROROOCCOIRIORICHCORHHORCRH;
   protected static final int CORCOCRORRRHOCRHHOOIHRIOHOHRCC = 1;
   protected static final int CHHRIHRCIHOCCOIIRCOCRICORORCOO = 2;
   protected static final int HHIRIRCHRRCRRRCOROICHCIICRRCHH = 3;

   @Override
   public IROORICIORORHHCIRCHOCRHIOOCHHR<?> findBeanDeserializer(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var3
   ) {
      Class var4 = var1.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
      if (var4 == QName.class) {
         return new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var4, 3
         );
      } else if (var4 == XMLGregorianCalendar.class) {
         return new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var4, 2
         );
      } else {
         return var4 == Duration.class
            ? new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var4, 1
            )
            : null;
      }
   }

   @Override
   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, Class<?> var2
   ) {
      return var2 == QName.class || var2 == XMLGregorianCalendar.class || var2 == Duration.class;
   }

   static {
      try {
         OHICROROOCCOIRIORICHCORHHORCRH = DatatypeFactory.newInstance();
      } catch (DatatypeConfigurationException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CIORRIHHOHCOOOHRIIRORCORIIOIRH<Object> {
      private static final long IIOIHOHOCROHIHROROHHIHRRCCIHRO = 1L;
      protected final int HORICCHROCHOOROICCORIIORRRCHIO;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var1, int var2) {
         super(var1);
         this.HORICCHROCHOOROICCORIIORRRCHIO = var2;
      }

      @Override
      public Object deserialize(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         return this.HORICCHROCHOOROICCORIIORRRCHIO == 2
               && var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_INT
               )
            ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, this._parseDate(var1, var2))
            : super.deserialize(var1, var2);
      }

      @Override
      protected Object OROIHROHIRIOOOCCICOOOICHRCOCHI(
         String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         switch (this.HORICCHROCHOOROICCORIIORRRCHIO) {
            case 1:
               return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHICROROOCCOIRIORICHCORHHORCRH
                  .newDuration(var1);
            case 2:
               Date var3;
               try {
                  var3 = this._parseDate(var1, var2);
               } catch (OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5) {
                  return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHICROROOCCOIRIORICHCORHHORCRH
                     .newXMLGregorianCalendar(var1);
               }

               return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3);
            case 3:
               return QName.valueOf(var1);
            default:
               throw new IllegalStateException();
         }
      }

      protected XMLGregorianCalendar RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1, Date var2
      ) {
         if (var2 == null) {
            return null;
         } else {
            GregorianCalendar var3 = new GregorianCalendar();
            var3.setTime(var2);
            TimeZone var4 = var1.getTimeZone();
            if (var4 != null) {
               var3.setTimeZone(var4);
            }

            return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHICROROOCCOIRIORICHCORHHORCRH
               .newXMLGregorianCalendar(var3);
         }
      }
   }
}
