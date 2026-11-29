package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.lang.reflect.Constructor;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.TimeZone;

public class CRROROCORRCIRRHIIORHICIRIHICIH {
   private static final HashSet<String> ROCCRHRHHOOICIOHOCOCHCIHIIRCIR = new HashSet<>();

   public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> CRRCORCHIOCRROCCCHRORCOORCCRCI(
      Class<?> var0, String var1
   ) {
      if (ROCCRHRHHOOICIOHOCOCHCIHIIRCIR.contains(var1)) {
         if (var0 == Calendar.class) {
            return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
         }

         if (var0 == Date.class) {
            return CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI.ORRCCOIIHRROORRCOOHOOOICIOIHOI;
         }

         if (var0 == GregorianCalendar.class) {
            return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(GregorianCalendar.class);
         }
      }

      return null;
   }

   public static boolean ROOCIRHOHIOCIHIHHHORIIHOCIOROH(Class<?> var0) {
      return ROCCRHRHHOOICIOHOCOCHCIHIIRCIR.contains(var0.getName());
   }

   static {
      ROCCRHRHHOOICIOHOCOCHCIHIIRCIR.add("java.util.Calendar");
      ROCCRHRHHOOICIOHOCOCHCIHIIRCIR.add("java.util.GregorianCalendar");
      ROCCRHRHHOOICIOHOCOCHCIHIIRCIR.add("java.util.Date");
   }

   public static class CCCRIROROCORHRRIIOCIOHRCROIOHH extends CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI<Timestamp> {
      public CCCRIROROCORHRRIIOCIOHRCROIOHH() {
         super(Timestamp.class);
      }

      public CCCRIROROCORHRRIIOCIOHRCROIOHH(CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1, DateFormat var2, String var3) {
         super(var1, var2, var3);
      }

      protected CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH CCCRIROROCORHRRIIOCIOHRCROIOHH(DateFormat var1, String var2) {
         return new CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH(this, var1, var2);
      }

      @Override
      public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         return new Timestamp(0L);
      }

      public Timestamp IHOIHCCHCHHOHRIIHHHIIRICOCICHO(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         Date var3 = this._parseDate(var1, var2);
         return var3 == null ? null : new Timestamp(var3.getTime());
      }
   }

   public static class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI<java.sql.Date> {
      public CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
         super(java.sql.Date.class);
      }

      public CIHOHRHCCIIHROIICOIICCHCHRHHOH(CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, DateFormat var2, String var3) {
         super(var1, var2, var3);
      }

      protected CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH CIHOHRHCCIIHROIICOIICCHCHRHHOH(DateFormat var1, String var2) {
         return new CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this, var1, var2);
      }

      @Override
      public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         return new java.sql.Date(0L);
      }

      public java.sql.Date OORCIIICCRCICIIOORRCHCROCRHCII(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         Date var3 = this._parseDate(var1, var2);
         return var3 == null ? null : new java.sql.Date(var3.getTime());
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class ORHIICHHOORORCHROCCICIIICCRHHI extends CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI<Date> {
      public static final CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI ORRCCOIIHRROORRCOOHOOOICIOIHOI = new CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI();

      public ORHIICHHOORORCHROCCICIIICCRHHI() {
         super(Date.class);
      }

      public ORHIICHHOORORCHROCCICIIICCRHHI(CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var1, DateFormat var2, String var3) {
         super(var1, var2, var3);
      }

      protected CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI ORHIICHHOORORCHROCCICIIICCRHHI(DateFormat var1, String var2) {
         return new CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(this, var1, var2);
      }

      @Override
      public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         return new Date(0L);
      }

      public Date HIRHRIOROIICIHRHHHOOHOIOICCCOI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         return this._parseDate(var1, var2);
      }
   }

   protected abstract static class OROIHROHIRIOOOCCICOOOICHRCOCHI<T>
      extends IIHCRRRORCCHCOCRHOIHICRHROHRHO<T>
      implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH {
      protected final DateFormat HHCOHIOHROOCIIHRCIIROHOIHHCOII;
      protected final String ROIIOHCIIHRCOCRCIOOCHIROHIOCCC;

      protected OROIHROHIRIOOOCCICOOOICHRCOCHI(Class<?> var1) {
         super(var1);
         this.HHCOHIOHROOCIIHRCIIROHOIHHCOII = null;
         this.ROIIOHCIIHRCOCRCIOOCHIROHIOCCC = null;
      }

      protected OROIHROHIRIOOOCCICOOOICHRCOCHI(CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var1, DateFormat var2, String var3) {
         super(var1._valueClass);
         this.HHCOHIOHROOCIIHRCIIROHOIHHCOII = var2;
         this.ROIIOHCIIHRCOCRCIOOCHIROHIOCCC = var3;
      }

      protected abstract CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> OROIHROHIRIOOOCCICOOOICHRCOCHI(DateFormat var1, String var2);

      @Override
      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR logicalType() {
         return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.DateTime;
      }

      @Override
      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> createContextual(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
      ) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = this.findFormatOverrides(
            var1, var2, this.handledType()
         );
         if (var3 != null) {
            TimeZone var4 = var3.getTimeZone();
            Boolean var5 = var3.ORHIRRCIRCCOHHIRIIIHRHCHHCCCHI();
            if (var3.CHRICHCRCRCHRIROOHCCRRHHICIHHO()) {
               String var12 = var3.getPattern();
               Locale var14 = var3.OROCOROCCCCHIROIOOOHHOROCIHOIO() ? var3.getLocale() : var1.getLocale();
               SimpleDateFormat var19 = new SimpleDateFormat(var12, var14);
               if (var4 == null) {
                  var4 = var1.getTimeZone();
               }

               var19.setTimeZone(var4);
               if (var5 != null) {
                  var19.setLenient(var5);
               }

               return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var19, var12);
            }

            if (var4 != null) {
               DateFormat var10 = var1.RRCICRRHOCCRRHIRCOHCCHICRHCHCO().HOIORCOICCCCIIOOOIRIHHCHOIOHRR();
               if (var10.getClass()
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO.class
                  )
                {
                  Locale var13 = var3.OROCOROCCCCHIROIOOOHHOROCIHOIO() ? var3.getLocale() : var1.getLocale();
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO var16 = (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO)var10;
                  var16 = var16.CRRCORCHIOCRROCCCHRORCOORCCRCI(var4);
                  var16 = var16.OCHHHRRCORHOOIICIROCOCIORICCOH(var13);
                  if (var5 != null) {
                     var16 = var16.ICRCIICHCHRORCHIHHCRCCICRIIOII(var5);
                  }

                  var10 = var16;
               } else {
                  var10 = (DateFormat)var10.clone();
                  var10.setTimeZone(var4);
                  if (var5 != null) {
                     var10.setLenient(var5);
                  }
               }

               return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var10, this.ROIIOHCIIHRCOCRCIOOCHIROHIOCCC);
            }

            if (var5 != null) {
               DateFormat var6 = var1.RRCICRRHOCCRRHIRCOHCCHICRHCHCO().HOIORCOICCCCIIOOOIRIHHCHOIOHRR();
               String var7 = this.ROIIOHCIIHRCOCRCIOOCHIROHIOCCC;
               if (var6.getClass()
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO.class
                  )
                {
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO var8 = (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO)var6;
                  var8 = var8.ICRCIICHCHRORCHIHHCRCCICRIIOII(var5);
                  var6 = var8;
                  var7 = var8.toPattern();
               } else {
                  var6 = (DateFormat)var6.clone();
                  var6.setLenient(var5);
                  if (var6 instanceof SimpleDateFormat) {
                     ((SimpleDateFormat)var6).toPattern();
                  }
               }

               if (var7 == null) {
                  var7 = "[unknown]";
               }

               return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6, var7);
            }
         }

         return this;
      }

      @Override
      protected Date _parseDate(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (this.HHCOHIOHROOCIIHRCIIROHOIHHCOII != null
            && var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_STRING
            )) {
            String var3 = var1.getText().trim();
            if (var3.isEmpty()) {
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = this._checkFromStringCoercion(
                  var2, var3
               );
               switch (var9) {
                  case AsEmpty:
                     return new Date(0L);
                  case AsNull:
                  case TryConvert:
                  default:
                     return null;
               }
            } else {
               synchronized (this.HHCOHIOHROOCIIHRCIIROHOIHHCOII) {
                  Date var10000;
                  try {
                     var10000 = this.HHCOHIOHROOCIIHRCIIROHOIHHCOII.parse(var3);
                  } catch (ParseException var7) {
                     return (Date)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.handledType(), var3, "expected format \"%s\"", this.ROIIOHCIIHRCOCRCIOOCHIROHIOCCC);
                  }

                  return var10000;
               }
            }
         } else {
            return super._parseDate(var1, var2);
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI<Calendar> {
      protected final Constructor<Calendar> OHHCOOCHOOOCHHRIHIHCHIICHIIIOH;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         super(Calendar.class);
         this.OHHCOOCHOOOCHHRIHIHCHIICHIIIOH = null;
      }

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<? extends Calendar> var1) {
         super(var1);
         this.OHHCOOCHOOOCHHRIHIHCHIICHIIIOH = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            var1, false
         );
      }

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, DateFormat var2, String var3) {
         super(var1, var2, var3);
         this.OHHCOOCHOOOCHHRIHIHCHIICHIIIOH = var1.OHHCOOCHOOOCHHRIHIHCHIICHIIIOH;
      }

      protected CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(DateFormat var1, String var2) {
         return new CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1, var2);
      }

      @Override
      public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         GregorianCalendar var2 = new GregorianCalendar();
         var2.setTimeInMillis(0L);
         return var2;
      }

      public Calendar CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         Date var3 = this._parseDate(var1, var2);
         if (var3 == null) {
            return null;
         } else if (this.OHHCOOCHOOOCHHRIHIHCHIICHIIIOH == null) {
            return var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var3);
         } else {
            try {
               Calendar var4 = this.OHHCOOCHOOOCHHRIHIHCHIICHIIIOH.newInstance();
               var4.setTimeInMillis(var3.getTime());
               TimeZone var5 = var2.getTimeZone();
               if (var5 != null) {
                  var4.setTimeZone(var5);
               }

               return var4;
            } catch (Exception var6) {
               return (Calendar)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.handledType(), var3, var6);
            }
         }
      }
   }
}
