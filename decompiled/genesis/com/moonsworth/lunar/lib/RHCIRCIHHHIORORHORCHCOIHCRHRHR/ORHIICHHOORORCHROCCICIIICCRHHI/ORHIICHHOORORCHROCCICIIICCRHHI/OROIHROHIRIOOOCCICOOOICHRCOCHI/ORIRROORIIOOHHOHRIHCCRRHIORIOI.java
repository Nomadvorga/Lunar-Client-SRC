package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;

public class ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   private static final HashSet<String> OOHRRIRRRICCIRIIOCCHRRCIRIHIIH = new HashSet<>();

   public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> CRRCORCHIOCRROCCCHRORCOORCCRCI(
      Class<?> var0, String var1
   ) {
      if (var0.isPrimitive()) {
         if (var0 == int.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHOOOIOICIRCHRORCRRCIOCHRCHOO;
         }

         if (var0 == boolean.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.HIRRCOHIRROIRRCORIOCRCROCHCRCH;
         }

         if (var0 == long.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH.HRCIIRRCICHCICHICCRRHOHHHRCORR;
         }

         if (var0 == double.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI.IHHOHCHORCHOORHHIIORHROCROCCII;
         }

         if (var0 == char.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CHCHCCRHICOHRCRCCRHCIHOCIRRHIC;
         }

         if (var0 == byte.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OIRRIIRROOCIOCCCHCORORICHCOCOH;
         }

         if (var0 == short.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.IHCOHCICCORIIRCIRIORIICICHOIRC.HRHRROORRCHIOHRCROOCCIRHROIHIH;
         }

         if (var0 == float.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROCOHHOIHORRIRCIORIHORRROHOOI;
         }

         if (var0 == void.class) {
            return IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHHRCCCCCCRHOCRHHCOORIHOROORHR;
         }
      } else {
         if (!OOHRRIRRRICCIRIIOCCHRRCIRIHIIH.contains(var1)) {
            return null;
         }

         if (var0 == Integer.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOORRICHCROORCICIOCRCCCOOHCOOR;
         }

         if (var0 == Boolean.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.IOIIIHHRCOHICOIHROROIOIRIIRIRR;
         }

         if (var0 == Long.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH.HRIHHRRRIOIRHRIIRIOHOOOIOCCIOO;
         }

         if (var0 == Double.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI.HRCOCCIIIHHIOOOHRORHHCHROCRCCO;
         }

         if (var0 == Character.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CHCRCIHCCIRCIHICOROIROCIOICHIH;
         }

         if (var0 == Byte.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIOCCOORCRCIHROHCIOOHHCRCIIHCC;
         }

         if (var0 == Short.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRCCOOORIRHOHCROHOIRCOOOCRRI;
         }

         if (var0 == Float.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCIRRIRHIRRHRRHIIICRCHOOOHCICR;
         }

         if (var0 == Number.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRROROCORRCIRRHIIORHICIRIHICIH.HIIHOIIOCCCROHHOIOOHOORHHHOOCR;
         }

         if (var0 == BigDecimal.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OICCHCCCOCCCHIICRCOCOROROOHCRR;
         }

         if (var0 == BigInteger.class) {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.COORIOROHIRHCCOHRCRCRHOCCOHHIR;
         }
      }

      throw new IllegalArgumentException("Internal error: can't find deserializer for " + var0.getName());
   }

   static {
      Class[] var0 = new Class[]{
         Boolean.class,
         Byte.class,
         Short.class,
         Character.class,
         Integer.class,
         Long.class,
         Float.class,
         Double.class,
         Number.class,
         BigDecimal.class,
         BigInteger.class
      };

      for (Class var4 : var0) {
         OOHRRIRRRICCIRIIOCCHRRCIRIHIIH.add(var4.getName());
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class CCCRIROROCORHRRIIOCIOHRCROIOHH extends ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<Character> {
      private static final long IRIRICCOHRCCOCCIHCICIRIROCRIRI = 1L;
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.CCCRIROROCORHRRIIOCIOHRCROIOHH CHCHCCRHICOHRCRCCRHCIHOCIRRHIC = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         char.class, '\u0000'
      );
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.CCCRIROROCORHRRIIOCIOHRCROIOHH CHCRCIHCCIRCIHICOROIROCIOICHIH = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         Character.class, null
      );

      public CCCRIROROCORHRRIIOCIOHRCROIOHH(Class<Character> var1, Character var2) {
         super(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Integer,
            var2,
            '\u0000'
         );
      }

      public Character OHORHHIOCCIRHRCORCIRCIOCHICHRO(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         String var3;
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 1:
               var3 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this, this._valueClass);
               break;
            case 2:
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
            default:
               return (Character)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
            case 3:
               return this._deserializeFromArray(var1, var2);
            case 6:
               var3 = var1.getText();
               break;
            case 7:
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.logicalType(),
                  this._valueClass,
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.Integer
               );
               switch (var4) {
                  case Fail:
                     this._checkCoercionFail(var2, var4, this._valueClass, var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH(), "Integer value (" + var1.getText() + ")");
                  case AsNull:
                     return this.getNullValue(var2);
                  case AsEmpty:
                     return (Character)this.getEmptyValue(var2);
                  default:
                     int var5 = var1.CCRRIIHHHCIIHIRORRHCOCOCIOOHOC();
                     if (var5 >= 0 && var5 <= 65535) {
                        return (char)var5;
                     }

                     return (Character)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.handledType(), var5, "value outside valid Character range (0x0000 - 0xFFFF)");
               }
            case 11:
               if (this.ROCCOICIOHCRHROHIHHRORIOHRRCOO) {
                  this._verifyNullForPrimitive(var2);
               }

               return this.getNullValue(var2);
         }

         if (var3.length() == 1) {
            return var3.charAt(0);
         } else {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = this._checkFromStringCoercion(
               var2, var3
            );
            if (var7
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
               )
             {
               return this.getNullValue(var2);
            } else if (var7
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
               )
             {
               return (Character)this.getEmptyValue(var2);
            } else {
               var3 = var3.trim();
               return this._checkTextualNull(var2, var3)
                  ? this.getNullValue(var2)
                  : (Character)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.handledType(), var3, "Expected either Integer value code or 1-character String");
            }
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<Byte> {
      private static final long CCOIOIOHORCHHOROCHOOHOOOCIRIHC = 1L;
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH OIRRIIRROOCIOCCCHCORORICHCOCOH = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         byte.class, (byte)0
      );
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH RIOCCOORCRCIHROHCIOOHHCRCIIHCC = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         Byte.class, null
      );

      public CIHOHRHCCIIHROIICOIICCHCHRHHOH(Class<Byte> var1, Byte var2) {
         super(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Integer,
            var2,
            (byte)0
         );
      }

      public Byte HOHIHIIOOCICCHCHRCOIRRHIHICOHO(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (var1.HORIOHORCRCOHROHRIICCHOIRCOIOH()) {
            return var1.IOHCRCHOHRIOORHRIHRIIIHCICCRHC();
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseBytePrimitive(var1, var2) : this.OIICHOCICCIICIIOIHCCORIRCCRCHO(var1, var2);
         }
      }

      protected Byte OIICHOCICCIICIIOIHCCORIRCCRCHO(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         String var3;
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 1:
               var3 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this, this._valueClass);
               break;
            case 2:
            case 4:
            case 5:
            case 9:
            case 10:
            default:
               return (Byte)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
            case 3:
               return this._deserializeFromArray(var1, var2);
            case 6:
               var3 = var1.getText();
               break;
            case 7:
               return var1.IOHCRCHOHRIOORHRIHRIIIHCICCRHC();
            case 8:
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = this._checkFloatToIntCoercion(
                  var1, var2, this._valueClass
               );
               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
                  )
                {
                  return this.getNullValue(var2);
               }

               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
                  )
                {
                  return (Byte)this.getEmptyValue(var2);
               }

               return var1.IOHCRCHOHRIOORHRIHRIIIHCICCRHC();
            case 11:
               return this.getNullValue(var2);
         }

         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = this._checkFromStringCoercion(
            var2, var3
         );
         if (var9
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
            )
          {
            return this.getNullValue(var2);
         } else if (var9
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
            )
          {
            return (Byte)this.getEmptyValue(var2);
         } else {
            var3 = var3.trim();
            if (this._checkTextualNull(var2, var3)) {
               return this.getNullValue(var2);
            } else {
               int var5;
               try {
                  var5 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.parseInt(
                     var3
                  );
               } catch (IllegalArgumentException var7) {
                  return (Byte)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "not a valid Byte value");
               }

               return this._byteOverflow(var5)
                  ? (Byte)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "overflow, value cannot be represented as 8-bit value")
                  : (byte)var5;
            }
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static final class CRRCORCHIOCRROCCCHRORCOORCCRCI extends ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<Integer> {
      private static final long RRCOHCICOIIHORROHRIHORHOHCCCOR = 1L;
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI RHHOOOIOICIRCHRORCRRCIOCHRCHOO = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         int.class, 0
      );
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI OOORRICHCROORCICIOCRCCCOOHCOOR = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         Integer.class, null
      );

      public CRRCORCHIOCRROCCCHRORCOORCCRCI(Class<Integer> var1, Integer var2) {
         super(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Integer,
            var2,
            0
         );
      }

      @Override
      public boolean isCachable() {
         return true;
      }

      public Integer IIORCRCOIOOCCOHHOOIHOOOROOCHRH(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (var1.HORIOHORCRCOHROHRIICCHOIRCOIOH()) {
            return var1.CCRRIIHHHCIIHIRORRHCOCOCIOOHOC();
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseIntPrimitive(var1, var2) : this._parseInteger(var1, var2, Integer.class);
         }
      }

      public Integer ORHIICHHOORORCHROCCICIIICCRHHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var3
      ) {
         if (var1.HORIOHORCRCOHROHRIICCHOIRCOIOH()) {
            return var1.CCRRIIHHHCIIHIRORRHCOCOCIOOHOC();
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseIntPrimitive(var1, var2) : this._parseInteger(var1, var2, Integer.class);
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class CRROROCORRCIRRHIIORHICIRIHICIH extends IIHCRRRORCCHCOCRHOIHICRHROHRHO<Object> {
      public static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRROROCORRCIRRHIIORHICIRIHICIH HIIHOIIOCCCROHHOIOOHOORHHHOOCR = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRROROCORRCIRRHIIORHICIRIHICIH();

      public CRROROCORRCIRRHIIORHICIRIHICIH() {
         super(Number.class);
      }

      @Override
      public final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR logicalType() {
         return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Integer;
      }

      @Override
      public Object deserialize(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         String var3;
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 1:
               var3 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this, this._valueClass);
               break;
            case 2:
            case 4:
            case 5:
            default:
               return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
            case 3:
               return this._deserializeFromArray(var1, var2);
            case 6:
               var3 = var1.getText();
               break;
            case 7:
               if (var2.CIORCORHIRRHCIIIROHCHOIHOCIROO(F_MASK_INT_COERCIONS)) {
                  return this._coerceIntegral(var1, var2);
               }

               return var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
            case 8:
               if (var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_BIG_DECIMAL_FOR_FLOATS
                  )
                  && !var1.isNaN()) {
                  return var1.RRCICOROCCORIROHOHHCHHHCOHHCHR();
               }

               return var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
         }

         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = this._checkFromStringCoercion(
            var2, var3
         );
         if (var4
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
            )
          {
            return this.getNullValue(var2);
         } else if (var4
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
            )
          {
            return this.getEmptyValue(var2);
         } else {
            var3 = var3.trim();
            if (this._hasTextualNull(var3)) {
               return this.getNullValue(var2);
            } else if (this._isPosInf(var3)) {
               return Double.POSITIVE_INFINITY;
            } else if (this._isNegInf(var3)) {
               return Double.NEGATIVE_INFINITY;
            } else if (this._isNaN(var3)) {
               return Double.NaN;
            } else {
               try {
                  if (!this._isIntNumber(var3)) {
                     var1.ICOOICHIORRHHHRIRIRHHIHROCIICO().RRCHOCOCIROHRIRIRHCRROCRCHIORC(var3.length());
                     return var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                           com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_BIG_DECIMAL_FOR_FLOATS
                        )
                        ? com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.CIRCCRICOROCCHOHRHCRRHOIIICIOH(
                           var3,
                           var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_BIG_NUMBER_PARSER
                           )
                        )
                        : com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.IHHIHHCRHRRICOORHOOHRIHRHICRRH(
                           var3,
                           var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_DOUBLE_PARSER
                           )
                        );
                  } else {
                     var1.ICOOICHIORRHHHRIRIRHHIHROCIICO().HIOIIOOHHRIOHRRIOHORHOHCIORHCI(var3.length());
                     if (var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                        com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_BIG_INTEGER_FOR_INTS
                     )) {
                        return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(
                           var3,
                           var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_BIG_NUMBER_PARSER
                           )
                        );
                     } else {
                        long var5 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.IHCORRORHIHIROCRCICOCHIOOORRHC(
                           var3
                        );
                        return !var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                                 com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_LONG_FOR_INTS
                              )
                              && var5 <= 2147483647L
                              && var5 >= -2147483648L
                           ? (int)var5
                           : var5;
                     }
                  }
               } catch (IllegalArgumentException var7) {
                  return var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "not a valid number");
               }
            }
         }
      }

      @Override
      public Object deserializeWithType(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var3
      ) {
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 6:
            case 7:
            case 8:
               return this.deserialize(var1, var2);
            default:
               return var3.CCCIIORIOORRHHCHOIIICICCCHOCOC(var1, var2);
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class IHCOHCICCORIIRCIRIORIICICHOIRC extends ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<Short> {
      private static final long HCRCIHHOIOROCCCOROHORHRIROHOCI = 1L;
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.IHCOHCICCORIIRCIRIORIICICHOIRC HRHRROORRCHIOHRCROOCCIRHROIHIH = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.IHCOHCICCORIIRCIRIORIICICHOIRC(
         short.class, (short)0
      );
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.IHCOHCICCORIIRCIRIORIICICHOIRC CCCRCCOOORIRHOHCROHOIRCOOOCRRI = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.IHCOHCICCORIIRCIRIORIICICHOIRC(
         Short.class, null
      );

      public IHCOHCICCORIIRCIRIORIICICHOIRC(Class<Short> var1, Short var2) {
         super(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Integer,
            var2,
            (short)0
         );
      }

      public Short OIOHOIHIOIHOOIRCICHCHROCIHIHCR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (var1.HORIOHORCRCOHROHRIICCHOIRCOIOH()) {
            return var1.OICIRHOIORCIHOOHHOIIRCORHCIRIR();
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseShortPrimitive(var1, var2) : this.IHORCHICRROCRHOIHCOIRHCIHIHCII(var1, var2);
         }
      }

      protected Short IHORCHICRROCRHOIHCOIRHCIHIHCII(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         String var3;
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 1:
               var3 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this, this._valueClass);
               break;
            case 2:
            case 4:
            case 5:
            case 9:
            case 10:
            default:
               return (Short)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
            case 3:
               return this._deserializeFromArray(var1, var2);
            case 6:
               var3 = var1.getText();
               break;
            case 7:
               return var1.OICIRHOIORCIHOOHHOIIRCORHCIRIR();
            case 8:
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = this._checkFloatToIntCoercion(
                  var1, var2, this._valueClass
               );
               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
                  )
                {
                  return this.getNullValue(var2);
               }

               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
                  )
                {
                  return (Short)this.getEmptyValue(var2);
               }

               return var1.OICIRHOIORCIHOOHHOIIRCORHCIRIR();
            case 11:
               return this.getNullValue(var2);
         }

         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = this._checkFromStringCoercion(
            var2, var3
         );
         if (var9
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
            )
          {
            return this.getNullValue(var2);
         } else if (var9
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
            )
          {
            return (Short)this.getEmptyValue(var2);
         } else {
            var3 = var3.trim();
            if (this._checkTextualNull(var2, var3)) {
               return this.getNullValue(var2);
            } else {
               int var5;
               try {
                  var5 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.parseInt(
                     var3
                  );
               } catch (IllegalArgumentException var7) {
                  return (Short)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "not a valid Short value");
               }

               return this._shortOverflow(var5)
                  ? (Short)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "overflow, value cannot be represented as 16-bit value")
                  : (short)var5;
            }
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static final class OCHHHRRCORHOOIICIROCOCIORICCOH extends ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<Long> {
      private static final long ICHRICORCOICRORRHHHOOHOHCCHHRH = 1L;
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH HRCIIRRCICHCICHICCRRHOHHHRCORR = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH(
         long.class, 0L
      );
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH HRIHHRRRIOIRHRIIRIOHOOOIOCCIOO = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH(
         Long.class, null
      );

      public OCHHHRRCORHOOIICIROCOCIORICCOH(Class<Long> var1, Long var2) {
         super(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Integer,
            var2,
            0L
         );
      }

      @Override
      public boolean isCachable() {
         return true;
      }

      public Long ROHCICOOOIRIROCCCORIROIOOORRCH(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (var1.HORIOHORCRCOHROHRIICCHOIRCOIOH()) {
            return var1.getLongValue();
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseLongPrimitive(var1, var2) : this._parseLong(var1, var2, Long.class);
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static final class ORHIICHHOORORCHROCCICIIICCRHHI extends ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<Boolean> {
      private static final long HCIOHCCOIOHOCIHICHROROOCHOHHIC = 1L;
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI HIRRCOHIRROIRRCORIOCRCROCHCRCH = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI(
         boolean.class, Boolean.FALSE
      );
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI IOIIIHHRCOHICOIHROROIOIRIIRIRR = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI(
         Boolean.class, null
      );

      public ORHIICHHOORORCHROCCICIIICCRHHI(Class<Boolean> var1, Boolean var2) {
         super(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Boolean,
            var2,
            Boolean.FALSE
         );
      }

      public Boolean RHRHOHOIRROICORHCRHHCOROCORIOO(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var3 = var1.ROCIOHRCICHCCRROOCHHHHCHIOIIOI();
         if (var3 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE) {
            return Boolean.TRUE;
         } else if (var3 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE) {
            return Boolean.FALSE;
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseBooleanPrimitive(var1, var2) : this._parseBoolean(var1, var2, this._valueClass);
         }
      }

      public Boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var3
      ) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var4 = var1.ROCIOHRCICHCCRROOCHHHHCHIOIIOI();
         if (var4 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_TRUE) {
            return Boolean.TRUE;
         } else if (var4 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_FALSE) {
            return Boolean.FALSE;
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseBooleanPrimitive(var1, var2) : this._parseBoolean(var1, var2, this._valueClass);
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class OROIHROHIRIOOOCCICOOOICHRCOCHI extends IIHCRRRORCCHCOCRHOIHICRHROHRHO<BigInteger> {
      public static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI COORIOROHIRHCCOHRCRCRHOCCOHHIR = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI();

      public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         super(BigInteger.class);
      }

      @Override
      public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         return BigInteger.ZERO;
      }

      @Override
      public final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR logicalType() {
         return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Integer;
      }

      public BigInteger RIOIRIHCHROIIIOOROCHIHCCHIHIIC(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (var1.HORIOHORCRCOHROHRIICCHOIRCOIOH()) {
            return var1.CCHHCORHICICCHHRHHIOHIRRORIOIH();
         } else {
            String var3;
            switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
               case 1:
                  var3 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this, this._valueClass);
                  break;
               case 2:
               case 4:
               case 5:
               case 7:
               default:
                  return (BigInteger)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
               case 3:
                  return this._deserializeFromArray(var1, var2);
               case 6:
                  var3 = var1.getText();
                  break;
               case 8:
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = this._checkFloatToIntCoercion(
                     var1, var2, this._valueClass
                  );
                  if (var4
                     == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
                     )
                   {
                     return this.getNullValue(var2);
                  }

                  if (var4
                     == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
                     )
                   {
                     return (BigInteger)this.getEmptyValue(var2);
                  }

                  BigDecimal var5 = var1.RRCICOROCCORIROHOHHCHHHCOHHCHR();
                  var1.ICOOICHIORRHHHRIRIRHHIHROCIICO().COHOOOOOIOCOOCCCICCHCCHCRRCOII(var5.scale());
                  return var5.toBigInteger();
            }

            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = this._checkFromStringCoercion(
               var2, var3
            );
            if (var8
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
               )
             {
               return this.getNullValue(var2);
            } else if (var8
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
               )
             {
               return (BigInteger)this.getEmptyValue(var2);
            } else {
               var3 = var3.trim();
               if (this._hasTextualNull(var3)) {
                  return this.getNullValue(var2);
               } else {
                  var1.ICOOICHIORRHHHRIRIRHHIHROCIICO().HIOIIOOHHRIOHRRIOHORHOHCIORHCI(var3.length());

                  try {
                     return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(
                        var3,
                        var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_BIG_NUMBER_PARSER
                        )
                     );
                  } catch (IllegalArgumentException var6) {
                     return (BigInteger)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "not a valid representation");
                  }
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class RCOORCCHCORROOCRICIICHHOIOROOI extends ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<Double> {
      private static final long HRHHIOICHORCOCHHOCOIIHCCICOHIC = 1L;
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI IHHOHCHORCHOORHHIIORHROCROCCII = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI(
         double.class, 0.0
      );
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI HRCOCCIIIHHIOOOHRORHHCHROCRCCO = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI(
         Double.class, null
      );

      public RCOORCCHCORROOCRICIICHHOIOROOI(Class<Double> var1, Double var2) {
         super(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Float,
            var2,
            0.0
         );
      }

      public Double HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT
         )) {
            return var1.getDoubleValue();
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseDoublePrimitive(var1, var2) : this.ICIRHCHCHORORCROCRHROHHCHHOCHR(var1, var2);
         }
      }

      public Double OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var3
      ) {
         if (var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT
         )) {
            return var1.getDoubleValue();
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseDoublePrimitive(var1, var2) : this.ICIRHCHCHORORCROCRHROHHCHHOCHR(var1, var2);
         }
      }

      protected final Double ICIRHCHCHORORCROCRHROHHCHHOCHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         String var3;
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 1:
               var3 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this, this._valueClass);
               break;
            case 2:
            case 4:
            case 5:
            case 9:
            case 10:
            default:
               return (Double)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
            case 3:
               return this._deserializeFromArray(var1, var2);
            case 6:
               var3 = var1.getText();
               break;
            case 7:
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = this._checkIntToFloatCoercion(
                  var1, var2, this._valueClass
               );
               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
                  )
                {
                  return this.getNullValue(var2);
               }

               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
                  )
                {
                  return (Double)this.getEmptyValue(var2);
               }
            case 8:
               return var1.getDoubleValue();
            case 11:
               return this.getNullValue(var2);
         }

         Double var8 = this._checkDoubleSpecialValue(var3);
         if (var8 != null) {
            return var8;
         } else {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = this._checkFromStringCoercion(
               var2, var3
            );
            if (var9
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
               )
             {
               return this.getNullValue(var2);
            } else if (var9
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
               )
             {
               return (Double)this.getEmptyValue(var2);
            } else {
               var3 = var3.trim();
               if (this._checkTextualNull(var2, var3)) {
                  return this.getNullValue(var2);
               } else {
                  var1.ICOOICHIORRHHHRIRIRHHIHROCIICO().RRCHOCOCIROHRIRIRHCRROCRCHIORC(var3.length());

                  try {
                     return _parseDouble(
                        var3,
                        var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_DOUBLE_PARSER
                        )
                     );
                  } catch (IllegalArgumentException var6) {
                     return (Double)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "not a valid `Double` value");
                  }
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends IIHCRRRORCCHCOCRHOIHICRHROHRHO<BigDecimal> {
      public static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OICCHCCCOCCCHIICRCOCOROROOHCRR = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         super(BigDecimal.class);
      }

      @Override
      public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         return BigDecimal.ZERO;
      }

      @Override
      public final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR logicalType() {
         return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Float;
      }

      public BigDecimal RIRRCOCOICORRICCOHICCIORRCHOCO(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         String var3;
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 1:
               var3 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this, this._valueClass);
               break;
            case 2:
            case 4:
            case 5:
            default:
               return (BigDecimal)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
            case 3:
               return this._deserializeFromArray(var1, var2);
            case 6:
               var3 = var1.getText();
               break;
            case 7:
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = this._checkIntToFloatCoercion(
                  var1, var2, this._valueClass
               );
               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
                  )
                {
                  return this.getNullValue(var2);
               }

               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
                  )
                {
                  return (BigDecimal)this.getEmptyValue(var2);
               }
            case 8:
               return var1.RRCICOROCCORIROHOHHCHHHCOHHCHR();
         }

         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = this._checkFromStringCoercion(
            var2, var3
         );
         if (var8
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
            )
          {
            return this.getNullValue(var2);
         } else if (var8
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
            )
          {
            return (BigDecimal)this.getEmptyValue(var2);
         } else {
            var3 = var3.trim();
            if (this._hasTextualNull(var3)) {
               return this.getNullValue(var2);
            } else {
               var1.ICOOICHIORRHHHRIRIRHHIHROCIICO().RRCHOCOCIROHRIRIRHCRROCRCHIORC(var3.length());

               try {
                  return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.CIRCCRICOROCCHOHRHCRRHOIIICIOH(
                     var3,
                     var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_BIG_NUMBER_PARSER
                     )
                  );
               } catch (IllegalArgumentException var6) {
                  return (BigDecimal)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "not a valid representation");
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
   public static class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR<Float> {
      private static final long RRCHICOOCCCRHIOIHRRHCRRICROCIH = 1L;
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR OROCOHHOIHORRIRCIORIHORRROHOOI = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
         float.class, 0.0F
      );
      static final ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CCIRRIRHIRRHRRHIIICRCHOOOHCICR = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
         Float.class, null
      );

      public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Class<Float> var1, Float var2) {
         super(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Float,
            var2,
            0.0F
         );
      }

      public Float HCCOOCCICRRRICHIIIRRCOROCORIHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         if (var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NUMBER_FLOAT
         )) {
            return var1.HICIROIHHOCRRHCOOORRRHIHOHICRC();
         } else {
            return this.ROCCOICIOHCRHROHIHHRORIOHRRCOO ? this._parseFloatPrimitive(var1, var2) : this.OHRHORRHHRICOCIHCHORICOCRHRCCO(var1, var2);
         }
      }

      protected final Float OHRHORRHHRICOCIHCHORICOCRHRCCO(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
      ) {
         String var3;
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 1:
               var3 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this, this._valueClass);
               break;
            case 2:
            case 4:
            case 5:
            case 9:
            case 10:
            default:
               return (Float)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
            case 3:
               return this._deserializeFromArray(var1, var2);
            case 6:
               var3 = var1.getText();
               break;
            case 7:
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = this._checkIntToFloatCoercion(
                  var1, var2, this._valueClass
               );
               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
                  )
                {
                  return this.getNullValue(var2);
               }

               if (var4
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
                  )
                {
                  return (Float)this.getEmptyValue(var2);
               }
            case 8:
               return var1.HICIROIHHOCRRHCOOORRRHIHOHICRC();
            case 11:
               return this.getNullValue(var2);
         }

         Float var8 = this._checkFloatSpecialValue(var3);
         if (var8 != null) {
            return var8;
         } else {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = this._checkFromStringCoercion(
               var2, var3
            );
            if (var9
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsNull
               )
             {
               return this.getNullValue(var2);
            } else if (var9
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.AsEmpty
               )
             {
               return (Float)this.getEmptyValue(var2);
            } else {
               var3 = var3.trim();
               if (this._checkTextualNull(var2, var3)) {
                  return this.getNullValue(var2);
               } else {
                  try {
                     return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.OOIORHOIHRHICOHHCCCRHHICRORRII(
                        var3,
                        var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.USE_FAST_DOUBLE_PARSER
                        )
                     );
                  } catch (IllegalArgumentException var6) {
                     return (Float)var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(this._valueClass, var3, "not a valid `Float` value");
                  }
               }
            }
         }
      }
   }

   protected abstract static class RORCHCRHRCIRHCHROIRCOCCICRHOIR<T> extends IIHCRRRORCCHCOCRHOIHICRHROHRHO<T> {
      private static final long CHRORCCCRCCOCHCRRROIICIIHCHHRH = 1L;
      protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR OORCIHIRRCROOOOOOICCICICOOHHHR;
      protected final T OHOHHHOHCIOOOHCCHORIIRHORIRRIR;
      protected final T IOOIROROROOCHORHCRIIHRCCRCICOR;
      protected final boolean ROCCOICIOHCRHROHIHHRORIOHRRCOO;

      protected RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         Class<T> var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2,
         T var3,
         T var4
      ) {
         super(var1);
         this.OORCIHIRRCROOOOOOICCICICOOHHHR = var2;
         this.OHOHHHOHCIOOOHCCHORIIRHORIRRIR = (T)var3;
         this.IOOIROROROOCHORHCRIIHRCCRCICOR = (T)var4;
         this.ROCCOICIOHCRHROHIHHRORIOHRRCOO = var1.isPrimitive();
      }

      @Deprecated
      protected RORCHCRHRCIRHCHROIRCOCCICRHOIR(Class<T> var1, T var2, T var3) {
         this(
            var1,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OtherScalar,
            (T)var2,
            (T)var3
         );
      }

      @Override
      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR getNullAccessPattern() {
         if (this.ROCCOICIOHCRHROHIHHRORIOHRRCOO) {
            return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DYNAMIC;
         } else {
            return this.OHOHHHOHCIOOOHCCHORIIRHORIRRIR == null
               ? com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALWAYS_NULL
               : com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CONSTANT;
         }
      }

      @Override
      public final T getNullValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         if (this.ROCCOICIOHCRHROHIHHRORIOHRRCOO
            && var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.FAIL_ON_NULL_FOR_PRIMITIVES
            )) {
            var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this,
               "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to 'false' to allow)",
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IOHCHOCIRCHCHCOCCRCRCIROCOICII(
                  this.handledType()
               )
            );
         }

         return this.OHOHHHOHCIOOOHCCHORIIRHORIRRIR;
      }

      @Override
      public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
         return this.IOOIROROROOCHORHCRIIHRCCRCICOR;
      }

      @Override
      public final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR logicalType() {
         return this.OORCIHIRRCROOOOOOICCICICOOHHHR;
      }
   }
}
