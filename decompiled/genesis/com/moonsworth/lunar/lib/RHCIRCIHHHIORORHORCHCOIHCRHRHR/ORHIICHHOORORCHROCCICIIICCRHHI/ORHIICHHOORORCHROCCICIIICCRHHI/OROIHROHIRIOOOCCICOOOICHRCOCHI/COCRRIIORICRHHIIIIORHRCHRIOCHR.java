package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

@com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public class COCRRIIORICRHHIIIIORHRCHRIOCHR
   extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH
   implements Serializable {
   private static final long IIHIHHCCCHCHORRHOOOOHICCHRIRCI = 1L;
   public static final int RCICOOIIOIOHCCIOHHOIIROHRHRCHI = 1;
   public static final int OIRCIHCROHHIOHHHIHOOCIHHOROHRR = 2;
   public static final int HCHOIHHCOCOICRCCIHRICROOCRICOC = 3;
   public static final int RIOCCHRCHCCHIOIRCHHIOHIIRRCHHR = 4;
   public static final int IIOICOHHRHRRIOIRIRHRRCHHROCHRI = 5;
   public static final int ORIRIRHROIOICCCHRORCRHHCRHRIHR = 6;
   public static final int CIIOIRIHOIORRROCHCOICCORIHOCCR = 7;
   public static final int IOHIIOOHHOHORHCRIHIOIRRRRRCCOR = 8;
   public static final int ROHOCCRHHRRRORIHIHCHRCIHCCOIOO = 9;
   public static final int HIROHOIIIROIHRORRHCICIRORIOCIC = 10;
   public static final int COOICORORHHROCHRCOHIORRRRIHRIO = 11;
   public static final int OCIHRHRIHOCIHHHHORIRCICICCHCCH = 12;
   public static final int OHRRRCIORCIRHORIOOHIORHCRCIRHC = 13;
   public static final int HHIIHCOICHCHCIRHCIRHICIHIORHRR = 14;
   public static final int CRIIIIIHCHHOIHHORCHHORCROIRCRC = 15;
   public static final int HOHICROIOIOCICCICIIHOHIRRHROIH = 16;
   public static final int COIHOCORRHIROHCICCOORHCOOHOCOI = 17;
   protected final int RCOOROIIHRHHICRCRCOIOHIIIROROI;
   protected final Class<?> OOOOROHOOOHIRIRIHOIRIIRHHRHCOI;
   protected final CIORRIHHOHCOOOHRIIRORCORIIOIRH<?> RORRCIIOOCIRROHCCRRHIRCRHHCHHR;

   protected COCRRIIORICRHHIIIIORHRCHRIOCHR(int var1, Class<?> var2) {
      this(var1, var2, null);
   }

   protected COCRRIIORICRHHIIIIORHRCHRIOCHR(int var1, Class<?> var2, CIORRIHHOHCOOOHRIIRORCORIIOIRH<?> var3) {
      this.RCOOROIIHRHHICRCRCOIOHIIIROROI = var1;
      this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI = var2;
      this.RORRCIIOOCIRROHCCRRHIRCRHHCHHR = var3;
   }

   public static COCRRIIORICRHHIIIIORHRCHRIOCHR CCIROOOHIHOICOORHICRIORICOICIO(Class<?> var0) {
      if (var0 != String.class && var0 != Object.class && var0 != CharSequence.class && var0 != Serializable.class) {
         byte var1;
         if (var0 == UUID.class) {
            var1 = 12;
         } else if (var0 == Integer.class) {
            var1 = 5;
         } else if (var0 == Long.class) {
            var1 = 6;
         } else if (var0 == Date.class) {
            var1 = 10;
         } else if (var0 == Calendar.class) {
            var1 = 11;
         } else if (var0 == Boolean.class) {
            var1 = 1;
         } else if (var0 == Byte.class) {
            var1 = 2;
         } else if (var0 == Character.class) {
            var1 = 4;
         } else if (var0 == Short.class) {
            var1 = 3;
         } else if (var0 == Float.class) {
            var1 = 7;
         } else if (var0 == Double.class) {
            var1 = 8;
         } else if (var0 == URI.class) {
            var1 = 13;
         } else if (var0 == URL.class) {
            var1 = 14;
         } else if (var0 == Class.class) {
            var1 = 15;
         } else {
            if (var0 == Locale.class) {
               CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCHOHHHIOCHHRCRCHIROIHIIHICRRH(Locale.class);
               return new COCRRIIORICRHHIIIIORHRCHRIOCHR(9, var0, var3);
            }

            if (var0 == Currency.class) {
               CIORRIHHOHCOOOHRIIRORCORIIOIRH var2 = CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCHOHHHIOCHHRCRCHIROIHIIHICRRH(Currency.class);
               return new COCRRIIORICRHHIIIIORHRCHRIOCHR(16, var0, var2);
            }

            if (var0 != byte[].class) {
               return null;
            }

            var1 = 17;
         }

         return new COCRRIIORICRHHIIIIORHRCHRIOCHR(var1, var0);
      } else {
         return COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(var0);
      }
   }

   @Override
   public Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (var1 == null) {
         return null;
      } else {
         try {
            Object var3 = this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var2);
            if (var3 != null) {
               return var3;
            }
         } catch (Exception var4) {
            return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI,
               var1,
               "not a valid representation, problem: (%s) %s",
               var4.getClass().getName(),
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RROHRHCCHOHRRRCIOHHIICIRHRICCC(
                  var4
               )
            );
         }

         return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOCCHCHCHICHHCOORHRCOIRIOIORHR(
                  this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI
               )
               && var2.RRCICRRHOCCRRHIRCOHCCHICRHCHCO()
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.READ_UNKNOWN_ENUM_VALUES_AS_NULL
                  )
            ? null
            : var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI, var1, "not a valid representation");
      }
   }

   public Class<?> CCICRCRHCORROOIOCRRICIHIHIOHOO() {
      return this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI;
   }

   protected Object CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      switch (this.RCOOROIIHRHHICRCRCOIOHIIIROROI) {
         case 1:
            if ("true".equals(var1)) {
               return Boolean.TRUE;
            } else {
               if ("false".equals(var1)) {
                  return Boolean.FALSE;
               }

               return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI, var1, "value not 'true' or 'false'");
            }
         case 2:
            int var11 = this.RIIHIHRRRIHCCICORORIRRRORIRICH(var1);
            if (var11 >= -128 && var11 <= 255) {
               return (byte)var11;
            }

            return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI, var1, "overflow, value cannot be represented as 8-bit value");
         case 3:
            int var3 = this.RIIHIHRRRIHCCICORORIRRRORIRICH(var1);
            if (var3 >= -32768 && var3 <= 32767) {
               return (short)var3;
            }

            return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI, var1, "overflow, value cannot be represented as 16-bit value");
         case 4:
            if (var1.length() == 1) {
               return var1.charAt(0);
            }

            return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI, var1, "can only convert 1-character Strings");
         case 5:
            return this.RIIHIHRRRIHCCICORORIRRRORIRICH(var1);
         case 6:
            return this.CRRHHCIOHCHHIOIROOCHIIOHRCOHCH(var1);
         case 7:
            return (float)this._parseDouble(var1);
         case 8:
            return this._parseDouble(var1);
         case 9:
            try {
               return this.RORRCIIOOCIRROHCCRRHIRCRHHCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2);
            } catch (IllegalArgumentException var10) {
               return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1, var10);
            }
         case 10:
            return var2.RCORCOHRHRRCROHOHCIHOIRIIRIROC(var1);
         case 11:
            return var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2.RCORCOHRHRRCROHOHCIHOIRIIRIROC(var1));
         case 12:
            try {
               return UUID.fromString(var1);
            } catch (Exception var9) {
               return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1, var9);
            }
         case 13:
            try {
               return URI.create(var1);
            } catch (Exception var8) {
               return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1, var8);
            }
         case 14:
            try {
               return new URL(var1);
            } catch (MalformedURLException var7) {
               return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1, var7);
            }
         case 15:
            try {
               return var2.findClass(var1);
            } catch (Exception var6) {
               return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI, var1, "unable to parse key as Class");
            }
         case 16:
            try {
               return this.RORRCIIOOCIRROHCCRRHIRCRHHCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2);
            } catch (IllegalArgumentException var5) {
               return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1, var5);
            }
         case 17:
            try {
               return var2.RRCICRRHOCCRRHIRCOHCCHICRHCHCO().OCRIRCRCCOOOIHOHCHHOCOIIIIIROR().decode(var1);
            } catch (IllegalArgumentException var4) {
               return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1, var4);
            }
         default:
            throw new IllegalStateException("Internal error: unknown key type " + this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI);
      }
   }

   protected int RIIHIHRRRIHCCICORORIRRRORIRICH(String var1) {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.parseInt(
         var1
      );
   }

   protected long CRRHHCIOHCHHIOIROOCHIIOHRCOHCH(String var1) {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.IHCORRORHIHIROCRCICOCHIOOORRHC(
         var1
      );
   }

   protected double _parseDouble(String var1) {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.HIOHCCOORRCICHORHOCHHIOOHOHCCC(
         var1
      );
   }

   protected Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1, String var2, Exception var3
   ) {
      return var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI,
         var2,
         "problem: %s",
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RROHRHCCHOHRRRCIOHHIICIRHRICCC(
            var3
         )
      );
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   static final class CCCRIROROCORHRRIIOCIOHRCROIOHH extends COCRRIIORICRHHIIIIORHRCHRIOCHR {
      private static final long HRHICHHICCRCOORCHHCHRICOHCRRRR = 1L;
      private static final COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH ORHROOCCIHCRCCCHCCHCHRRCIHCOHR = new COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         String.class
      );
      private static final COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH IHIOCCRCRIICRCCOIOCHICHIOIORIH = new COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         Object.class
      );

      private CCCRIROROCORHRRIIOCIOHRCROIOHH(Class<?> var1) {
         super(-1, var1);
      }

      public static COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(Class<?> var0) {
         if (var0 == String.class) {
            return ORHROOCCIHCRCCCHCCHCHRRCIHCOHR;
         } else {
            return var0 == Object.class ? IHIOCCRCRIICRCCOIOCHICHIOIORIH : new COCRRIIORICRHHIIIIORHRCHRIOCHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0);
         }
      }

      @Override
      public Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         return var1;
      }
   }

   static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends COCRRIIORICRHHIIIIORHRCHRIOCHR {
      private static final long HRIHCRHCICIRRCCHOROIIHCOHHHCCO = 1L;
      final Method ROCRIHROIRRRHIICIRHOCHCIRHCRIR;

      public CIHOHRHCCIIHROIICOIICCHCHRHHOH(Method var1) {
         super(-1, var1.getDeclaringClass());
         this.ROCRIHROIRRRHIICIRHOCHCIRHCRIR = var1;
      }

      @Override
      public Object CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         return this.ROCRIHROIRRRHIICIRHOCHCIRHCRIR.invoke(null, var1);
      }
   }

   static final class ORHIICHHOORORCHROCCICIIICCRHHI extends COCRRIIORICRHHIIIIORHRCHRIOCHR {
      private static final long HORICHHICCHICICOORIRIIRIIHHRCC = 1L;
      protected final Constructor<?> CROIOOCIIIHCICCRRHIICRCIIHCRIH;

      public ORHIICHHOORORCHROCCICIIICCRHHI(Constructor<?> var1) {
         super(-1, var1.getDeclaringClass());
         this.CROIOOCIIIHCICCRRHIICRCIIHCRIH = var1;
      }

      @Override
      public Object CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         return this.CROIOOCIIIHCICCRRHIICRCIIHCRIH.newInstance(var1);
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends COCRRIIORICRHHIIIIORHRCHRIOCHR {
      private static final long RIRIHIRRHIHCRIIRHOHROHRCHOHOCI = 1L;
      protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR IICOHHIHHRHOCHICCRIHIHHRIIRCCC;
      protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR IOCRCICIHOOHOOROHHHRIHIHIOORRI;
      protected volatile com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR OCIRIRRIOORHRRHRRIRIIOIOHRCIHO;
      protected volatile com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR OROHOHIRIIHRORHOCOCCRCORIRCRIH;
      protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR IRRIIIRIIICIICHHHCCOCOOICRCIRH;
      protected final Enum<?> CIHOIIOORCRRHIRHRIOCCHICOHIOII;

      protected OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var2
      ) {
         super(-1, var1.CIHHCRIRCOHIOHHOHCICHRIRIRCORO());
         this.IICOHHIHHRHOCHICCRIHIHHRIIRCCC = var1;
         this.IOCRCICIHOOHOOROHHHRIHIHIOORRI = var2;
         this.CIHOIIOORCRRHIRHRIOCCHICOHIOII = var1.CCRCCHROOROHICHORCCCHHCIIHCHHI();
         this.IRRIIIRIIICIICHHHCCOCOOICRCIRH = null;
      }

      protected OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR var3
      ) {
         super(-1, var1.CIHHCRIRCOHIOHHOHCICHRIRIRCORO());
         this.IICOHHIHHRHOCHICCRIHIHHRIIRCCC = var1;
         this.IOCRCICIHOOHOOROHHHRIHIHIOORRI = var2;
         this.CIHOIIOORCRRHIRHRIOCCHICOHIOII = var1.CCRCCHROOROHICHORCCCHHCIIHCHHI();
         this.IRRIIIRIIICIICHHHCCOCOOICRCIRH = var3;
      }

      @Override
      public Object CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (this.IOCRCICIHOOHOOROHHHRIHIHIOORRI != null) {
            try {
               return this.IOCRCICIHOOHOOROHHHRIHIHIOORRI.RCHIOHOOCOICOCIIHOIRCRIHIOHICC(var1);
            } catch (Exception var5) {
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HORHHICRICRIRORRRICCCOOHOHHIHI(
                  var5
               );
            }
         }

         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR var3 = this.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
            var2
         );
         Enum var4 = var3.CRCORCIIRORCOHCIHCICROIOHIRCCH(var1);
         if (var4 == null
            && var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IROORICIORORHHCIRCHOCRHIOOCHHR.READ_ENUM_KEYS_USING_INDEX
            )) {
            var3 = this.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2);
            var4 = var3.CRCORCIIRORCOHCIHCICROIOHIRCCH(var1);
         }

         if (var4 == null) {
            if (this.CIHOIIOORCRRHIRHRIOCCHICOHIOII != null
               && var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE
               )) {
               var4 = this.CIHOIIOORCRRHIRHRIOCCHICOHIOII;
            } else if (!var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.READ_UNKNOWN_ENUM_VALUES_AS_NULL
            )) {
               return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.OOOOROHOOOHIRIRIHOIRIIRHHRHCOI, var1, "not one of the values accepted for Enum class: %s", var3.RIIOIIICROIHCHIIOCIROOOOOOIHHO()
               );
            }
         }

         return var4;
      }

      protected com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR HRHRHOIHHCROROIOIRHOCRRIROCIRH(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1
      ) {
         if (this.IRRIIIRIIICIICHHHCCOCOOICRCIRH != null) {
            return this.IRRIIIRIIICIICHHHCCOCOOICRCIRH;
         } else {
            return var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.READ_ENUMS_USING_TO_STRING
               )
               ? this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1)
               : this.IICOHHIHHRHOCHICCRIHIHHRIIRCCC;
         }
      }

      private com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1
      ) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR var2 = this.OCIRIRRIOORHRRHRRIRIIOIOHRCIHO;
         if (var2 == null) {
            synchronized (this) {
               var2 = this.OCIRIRRIOORHRRHRRIRIIOIOHRCIHO;
               if (var2 == null) {
                  var2 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
                     var1.RRCICRRHOCCRRHIRCOHCCHICRHCHCO(), this.IICOHHIHHRHOCHICCRIHIHHRIIRCCC.CIHHCRIRCOHIOHHOHCICHRIRIRCORO()
                  );
                  this.OCIRIRRIOORHRRHRRIRIIOIOHRCIHO = var2;
               }
            }
         }

         return var2;
      }

      private com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR ORIRROORIIOOHHOHRIHCCRRHIORIOI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1
      ) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR var2 = this.OROHOHIRIIHRORHOCOCCRCORIRCRIH;
         if (var2 == null) {
            synchronized (this) {
               var2 = this.OROHOHIRIIHRORHOCOCCRCORIRCRIH;
               if (var2 == null) {
                  var2 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRCORCHIOCRROCCCHRORCOORCCRCI(
                     var1.RRCICRRHOCCRRHIRCOHCCHICRHCHCO(), this.IICOHHIHHRHOCHICCRIHIHHRIIRCCC.CIHHCRIRCOHIOHHOHCICHRIRIRCORO()
                  );
                  this.OROHOHIRIIHRORHOCOCCRCORIRCRIH = var2;
               }
            }
         }

         return var2;
      }
   }

   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH
      implements Serializable {
      private static final long OROCHCCRORCHCCOIROOICOIICICIRC = 1L;
      protected final Class<?> COCCORIHCIIHIRIORHHOCROIOHHCCH;
      protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> RRHHHOHICROIRHOORCOROCICCOHRRI;

      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Class<?> var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> var2
      ) {
         this.COCCORIHCIIHIRIORHHOCROIOHHCCH = var1;
         this.RRHHHOHICROIRHOORCOROCICCOHRRI = var2;
      }

      @Override
      public final Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         String var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (var1 == null) {
            return null;
         } else {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI var3 = var2.IRRRHHOCIHRHRHORCIHORCRRROCOCO();
            var3.writeString(var1);

            try {
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4 = var3.HRCCCIORHCHIRHOIOOIIOORHOOIOCC();
               var4.CIORRCRHCOIROOIOICICROIHHICHIO();
               Object var5 = this.RRHHHOHICROIRHOORCOROCICCOHRRI.deserialize(var4, var2);
               return var5 != null ? var5 : var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.COCCORIHCIIHIRIORHHOCROIOHHCCH, var1, "not a valid representation");
            } catch (Exception var6) {
               return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.COCCORIHCIIHIRIORHHOCROIOHHCCH, var1, "not a valid representation: %s", var6.getMessage());
            }
         }
      }

      public Class<?> CCICRCRHCORROOIOCRRICIHIHIOHOO() {
         return this.COCCORIHCIIHIRIORHHOCROIOHHCCH;
      }
   }
}
