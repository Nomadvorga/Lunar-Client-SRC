package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;

@Deprecated
public class IROORICIORORHHCIRCHOCRHIOOCHHR extends DateFormat {
   private static final long OOOORCCOHHRIOOCOOCIROCORICCOHH = 1L;

   public IROORICIORORHHCIRCHOCRHIOOCHHR() {
      this.numberFormat = new DecimalFormat();
      this.calendar = new GregorianCalendar();
   }

   @Override
   public StringBuffer format(Date var1, StringBuffer var2, FieldPosition var3) {
      var2.append(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.format(var1));
      return var2;
   }

   @Override
   public Date parse(String var1, ParsePosition var2) {
      try {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.parse(var1, var2);
      } catch (ParseException var4) {
         return null;
      }
   }

   @Override
   public Date parse(String var1) {
      return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.parse(var1, new ParsePosition(0));
   }

   @Override
   public Object clone() {
      return this;
   }
}
