package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
final class RORHIICOCCORRHOOCIHRHRCOCRHHOR extends IICORCHRCRCHRIRHCRRORIIRORCHCC<Object> {
   private static final long IOCRCHCHHHOHRRCIHRCHOOCIRHHHHO = 1L;
   protected static final Object[] CIROCCHOORHCCRICRRIHIHHROCOCCO = new Object[0];
   public static final RORHIICOCCORRHOOCIHRHRCOCRHHOR IOHICOHORORRRRIORRIIRORCRICHOC = new RORHIICOCCORRHOOCIHRHRCOCRHHOR();
   protected final boolean CHCCIHOHIRORIOIIRHHCHRHCCOIHII;

   public RORHIICOCCORRHOOCIHRHRCOCRHHOR() {
      this(false);
   }

   protected RORHIICOCCORRHOOCIHRHRCOCRHHOR(boolean var1) {
      super(Object.class);
      this.CHCCIHOHIRORIOIIRHHCHRHCCOIHII = var1;
   }

   public static RORHIICOCCORRHOOCIHRHRCOCRHHOR IOOROICIOCOIIHHHRCCIROIOOIRICH(boolean var0) {
      return var0 ? new RORHIICOCCORRHOOCIHRHRCOCRHHOR(true) : IOHICOHORORRRRIORRIIRORCRICHOC;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR logicalType() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.Untyped;
   }

   @Override
   public Boolean supportsUpdate(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1) {
      return this.CHCCIHOHIRORIOIIRHHCHRHCCOIHII ? Boolean.FALSE : null;
   }

   @Override
   public Object deserialize(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
         case 1:
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1,
               var2,
               RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CICHCCHORRORCHICIHRIIROHHHRORC(
                  var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.DUPLICATE_PROPERTIES
                  )
               )
            );
         case 2:
            return RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHHIHIRHRIRROHCIIHCHHHROOCCIRC();
         case 3:
            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, var2, RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIORHCHIORRCCCHHHRCIOHHHCICORI()
            );
         case 4:
         default:
            return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
         case 5:
            return this.ICRRCRCOCRCICHHROOIRIIROICCRCO(var1, var2);
         case 6:
            return var1.getText();
         case 7:
            if (var2.CIORCORHIRRHCIIIROHCHOIHOCIROO(F_MASK_INT_COERCIONS)) {
               return this._coerceIntegral(var1, var2);
            }

            return var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
         case 8:
            if (var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_BIG_DECIMAL_FOR_FLOATS
            )) {
               return var1.RRCICOROCCORIROHOHHCHHHCOHHCHR();
            }

            return var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
         case 9:
            return Boolean.TRUE;
         case 10:
            return Boolean.FALSE;
         case 11:
            return null;
         case 12:
            return var1.CCHIIOHHIIHRIOIIHRRCOCOROHIHRH();
      }
   }

   @Override
   public Object deserializeWithType(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var3
   ) {
      switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
         case 1:
         case 3:
         case 5:
            return var3.ROIIRIIIRORIRIRRCRCRCCCCIICHRO(var1, var2);
         case 2:
         case 4:
         default:
            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2, var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO());
      }
   }

   @Override
   public Object deserialize(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
      Object var3
   ) {
      if (this.CHCCIHOHIRORIOIIRHHCHRHCCOIHII) {
         return this.deserialize(var1, var2);
      } else {
         switch (var1.HRCCHOICCRHOOHHICHICCHCCRRHIOO()) {
            case 1:
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var9 = var1.CIORRCRHCOIROOIOICICROIHHICHIO();
               if (var9 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.END_OBJECT) {
                  return var3;
               }
            case 5:
               if (var3 instanceof Map) {
                  Map var10 = (Map)var3;
                  String var5 = var1.ORCRIOOIIHOCOOHCCROHHRHIROCHHR();

                  do {
                     var1.CIORRCRHCOIROOIOICICROIHHICHIO();
                     Object var6 = var10.get(var5);
                     Object var7;
                     if (var6 != null) {
                        var7 = this.deserialize(var1, var2, var6);
                     } else {
                        var7 = this.deserialize(var1, var2);
                     }

                     if (var7 != var6) {
                        var10.put(var5, var7);
                     }
                  } while ((var5 = var1.OIOOICHCICHOICIRCROCIRCRHHIHCO()) != null);

                  return var3;
               }
               break;
            case 2:
            case 4:
               return var3;
            case 3:
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var4 = var1.CIORRCRHCOIROOIOICICROIHHICHIO();
               if (var4 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.END_ARRAY) {
                  return var3;
               }

               if (var3 instanceof Collection) {
                  Collection var8 = (Collection)var3;

                  do {
                     var8.add(this.deserialize(var1, var2));
                  } while (
                     var1.CIORRCRHCOIROOIOICICROIHHICHIO()
                        != com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.END_ARRAY
                  );

                  return var3;
               }
         }

         return this.deserialize(var1, var2);
      }
   }

   private Object ICRRCRCOCRCICHHROOIRIIROICCRCO(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CICHCCHORRORCHICIHRIIROHHHRORC(
         var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.DUPLICATE_PROPERTIES
         )
      );

      for (String var4 = var1.ORCRIOOIIHOCOOHCCROHHRHIROCHHR(); var4 != null; var4 = var1.OIOOICHCICHOICIRCROCIRCRHHIHCO()) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var6 = var1.CIORRCRHCOIROOIOICICROIHHICHIO();
         if (var6 == null) {
            var6 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
         }

         Object var5;
         switch (var6.id()) {
            case 1:
               var5 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3.IRICRORCCRHIIHIHICHCOIIHRORIRO());
               break;
            case 2:
               return var3.IROHOCHRORIRHOOOCOIHCRHHRHHHCR();
            case 3:
               var5 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3.CCRRIRRHCCIIIRICOROIIOCHIOOHIO());
               break;
            default:
               var5 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2, var6.id());
         }

         var3.putValue(var4, var5);
      }

      return var3.IROHOCHRORIRHOOOCOIHCRHHRHHHCR();
   }

   private Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
      RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      boolean var4 = var2.CIORCORHIRRHCIIIROHCHOIHOCIROO(F_MASK_INT_COERCIONS);
      boolean var5 = var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_JAVA_ARRAY_FOR_JSON_ARRAY
      );
      RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = var3;

      label93:
      while (true) {
         if (!var6.IRCCRRRRHCIRCHOHIIROROCHRCIHOC()) {
            while (true) {
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var10 = var1.CIORRCRHCOIROOIOICICROIHHICHIO();
               if (var10 == null) {
                  var10 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
               }

               Object var11;
               switch (var10.id()) {
                  case 1:
                     var6 = var6.IRICRORCCRHIIHIHICHCOIIHRORIRO();
                     continue label93;
                  case 2:
                  case 5:
                  default:
                     return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
                  case 3:
                     var6 = var6.CCRRIRRHCCIIIRICOROIIOCHIOOHIO();
                     continue label93;
                  case 4:
                     if (var6 == var3) {
                        return var6.HCICHCRHHIHOIICIHIROORIHHOHHHR(var5);
                     }

                     var6 = var6.RCHCOROROHOCCOOCHCRHRRHICHRRIR(var5);
                     continue label93;
                  case 6:
                     var11 = var1.getText();
                     break;
                  case 7:
                     var11 = var4 ? this._coerceIntegral(var1, var2) : var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
                     break;
                  case 8:
                     var11 = var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                           com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_BIG_DECIMAL_FOR_FLOATS
                        )
                        ? var1.RRCICOROCCORIROHOHHCHHHCOHHCHR()
                        : var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
                     break;
                  case 9:
                     var11 = Boolean.TRUE;
                     break;
                  case 10:
                     var11 = Boolean.FALSE;
                     break;
                  case 11:
                     var11 = null;
                     break;
                  case 12:
                     var11 = var1.CCHIIOHHIIHRIOIIHRRCOCOROHIHRH();
               }

               var6.RCRHCHOORIOOIHHCIIIROHIOIOOCCO(var11);
            }
         } else {
            for (String var7 = var1.OIOOICHCICHOICIRCROCIRCRHHIHCO(); var7 != null; var7 = var1.OIOOICHCICHOICIRCROCIRCRHHIHCO()) {
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var9 = var1.CIORRCRHCOIROOIOICICROIHHICHIO();
               if (var9 == null) {
                  var9 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.NOT_AVAILABLE;
               }

               Object var8;
               switch (var9.id()) {
                  case 1:
                     var6 = var6.HIIORICHRRHRHIOCOIRCRCHOROOHHH(var7);
                     continue;
                  case 2:
                  case 4:
                  case 5:
                  default:
                     return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
                  case 3:
                     var6 = var6.IHCCHOCRIICOIHIROIHIOIRIOOCRIC(var7);
                     continue label93;
                  case 6:
                     var8 = var1.getText();
                     break;
                  case 7:
                     var8 = var4 ? this._coerceIntegral(var1, var2) : var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
                     break;
                  case 8:
                     var8 = var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                           com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_BIG_DECIMAL_FOR_FLOATS
                        )
                        ? var1.RRCICOROCCORIROHOHHCHHHCOHHCHR()
                        : var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
                     break;
                  case 9:
                     var8 = Boolean.TRUE;
                     break;
                  case 10:
                     var8 = Boolean.FALSE;
                     break;
                  case 11:
                     var8 = null;
                     break;
                  case 12:
                     var8 = var1.CCHIIOHHIIHRIOIIHRRCOCOROHIHRH();
               }

               var6.putValue(var7, var8);
            }

            if (var6 == var3) {
               return var6.IROHOCHRORIRHOOOCOIHCRHHRHHHCR();
            }

            var6 = var6.HCICIROCICIORRORRCCHOCIICHCCHH();
         }
      }
   }

   private Object OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
      int var3
   ) {
      switch (var3) {
         case 6:
            return var1.getText();
         case 7:
            if (var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_BIG_INTEGER_FOR_INTS
            )) {
               return var1.CCHHCORHICICCHHRHHIOHIRRORIOIH();
            }

            return var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
         case 8:
            if (var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.USE_BIG_DECIMAL_FOR_FLOATS
            )) {
               return var1.RRCICOROCCORIROHOHHCHHHCOHHCHR();
            }

            return var1.HIIRCOORCOIOORCHRRIRIOCHCORHCH();
         case 9:
            return Boolean.TRUE;
         case 10:
            return Boolean.FALSE;
         case 11:
            return null;
         case 12:
            return var1.CCHIIOHHIIHRIOIIHRRCOCOROHIHRH();
         default:
            return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getValueType(var2), var1);
      }
   }

   protected Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
      Map<String, Object> var3,
      String var4,
      Object var5,
      Object var6,
      String var7
   ) {
      boolean var8 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.DUPLICATE_PROPERTIES
      );
      if (var8) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4, var5, var6);
      }

      while (var7 != null) {
         var1.CIORRCRHCOIROOIOICICROIHHICHIO();
         var6 = this.deserialize(var1, var2);
         var5 = var3.put(var7, var6);
         if (var5 != null && var8) {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var7, var5, var6);
         }

         var7 = var1.OIOOICHCICHOICIRCROCIRCRHHIHCO();
      }

      return var3;
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<String, Object> var1, String var2, Object var3, Object var4) {
      if (var3 instanceof List) {
         ((List)var3).add(var4);
         var1.put(var2, var3);
      } else {
         ArrayList var5 = new ArrayList();
         var5.add(var3);
         var5.add(var4);
         var1.put(var2, var5);
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HIOROOHOHCCCHICCIRRHIHICCIOOOH;
      private RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR OCOIRHRRCHIOIOIRORIRIHIIIRHHCC;
      private boolean OCHHCHHIIRICCORIIOCHIORHIHROOH;
      private boolean CHOICCCCOIRHHOCRCIORICRCOHRHCO;
      private String IIIOROCRORRCRHHCRICICIRHRCCORO;
      private Map<String, Object> CORCCHRRROIOCIORICROIIIROORIRO;
      private List<Object> OHCCICCIOORCICOIHRRCIHHRICHOII;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
         this.HIOROOHOHCCCHICCIRRHIHICCIOOOH = var1;
         this.OCHHCHHIIRICCORIIOCHIORHIHROOH = false;
         this.CHOICCCCOIRHHOCRCIORICRCOHRHCO = false;
      }

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, boolean var2, boolean var3) {
         this.HIOROOHOHCCCHICCIRRHIHICCIOOOH = var1;
         this.OCHHCHHIIRICCORIIOCHIORHIHROOH = var2;
         this.CHOICCCCOIRHHOCRCIORICRCOHRHCO = var3;
      }

      public static RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CICHCCHORRORCHICIHRIIROHHHRORC(boolean var0) {
         return new RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, true, var0);
      }

      public static RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RIORHCHIORRCCCHHHRCIOHHHCICORI() {
         return new RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(null);
      }

      private RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HORRCOHRIOCIOROIRIOIHOHOIOCRHR() {
         this.OCHHCHHIIRICCORIIOCHIORHIHROOH = false;
         return this;
      }

      private RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CHHCOICHHCROOCCCIIRRICOCCIICIH(boolean var1) {
         this.OCHHCHHIIRICCORIIOCHIORHIHROOH = true;
         this.CHOICCCCOIRHHOCRCIORICRCOHRHCO = var1;
         return this;
      }

      public RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR IRICRORCCRHIIHIHICHCOIIHRORIRO() {
         return this.OCOIRHRRCHIOIOIRORIRIHIIIRHHCC == null
            ? new RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, true, this.CHOICCCCOIRHHOCRCIORICRCOHRHCO)
            : this.OCOIRHRRCHIOIOIRORIRIHIIIRHHCC.CHHCOICHHCROOCCCIIRRICOCCIICIH(this.CHOICCCCOIRHHOCRCIORICRCOHRHCO);
      }

      public RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HIIORICHRRHRHIOCOIRCRCHOROOHHH(String var1) {
         this.IIIOROCRORRCRHHCRICICIRHRCCORO = var1;
         return this.OCOIRHRRCHIOIOIRORIRIHIIIRHHCC == null
            ? new RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, true, this.CHOICCCCOIRHHOCRCIORICRCOHRHCO)
            : this.OCOIRHRRCHIOIOIRORIRIHIIIRHHCC.CHHCOICHHCROOCCCIIRRICOCCIICIH(this.CHOICCCCOIRHHOCRCIORICRCOHRHCO);
      }

      public RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CCRRIRRHCCIIIRICOROIIOCHIOOHIO() {
         return this.OCOIRHRRCHIOIOIRORIRIHIIIRHHCC == null
            ? new RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this)
            : this.OCOIRHRRCHIOIOIRORIRIHIIIRHHCC.HORRCOHRIOCIOROIRIOIHOHOIOCRHR();
      }

      public RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR IHCCHOCRIICOIHIROIHIOIRIOOCRIC(String var1) {
         this.IIIOROCRORRCRHHCRICICIRHRCCORO = var1;
         return this.OCOIRHRRCHIOIOIRORIRIHIIIRHHCC == null
            ? new RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this)
            : this.OCOIRHRRCHIOIOIRORIRIHIIIRHHCC.HORRCOHRIOCIOROIRIOIHOHOIOCRHR();
      }

      public boolean IRCCRRRRHCIRCHOHIIROROCHRCIHOC() {
         return this.OCHHCHHIIRICCORIIOCHIORHIHROOH;
      }

      public void putValue(String var1, Object var2) {
         if (this.CHOICCCCOIRHHOCRCIORICRCOHRHCO) {
            this.IICORCHRCRCHRIRHCRRORIIRORCHCC(var1, var2);
         } else {
            if (this.CORCCHRRROIOCIORICROIIIROORIRO == null) {
               this.CORCCHRRROIOCIORICROIIIROORIRO = new LinkedHashMap<>();
            }

            this.CORCCHRRROIOCIORICROIIIROORIRO.put(var1, var2);
         }
      }

      public RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR OORRICCORHIIIRHHRHIIHCOORRIOHI(Object var1) {
         String var2 = Objects.requireNonNull(this.IIIOROCRORRCRHHCRICICIRHRCCORO);
         this.IIIOROCRORRCRHHCRICICIRHRCCORO = null;
         if (this.CHOICCCCOIRHHOCRCIORICRCOHRHCO) {
            this.IICORCHRCRCHRIRHCRRORIIRORCHCC(var2, var1);
            return this;
         } else {
            if (this.CORCCHRRROIOCIORICROIIIROORIRO == null) {
               this.CORCCHRRROIOCIORICROIIIROORIRO = new LinkedHashMap<>();
            }

            this.CORCCHRRROIOCIORICROIIIROORIRO.put(var2, var1);
            return this;
         }
      }

      public void RCRHCHOORIOOIHHCIIIROHIOIOOCCO(Object var1) {
         if (this.OHCCICCIOORCICOIHRRCIHHRICHOII == null) {
            this.OHCCICCIOORCICOIHRRCIHHRICHOII = new ArrayList<>();
         }

         this.OHCCICCIOORCICOIHRRCIHHRICHOII.add(var1);
      }

      public Object IROHOCHRORIRHOOOCOIHCRHHRHHHCR() {
         return this.CORCCHRRROIOCIORICROIIIROORIRO == null ? OHHIHIRHRIRROHCIIHCHHHROOCCIRC() : this.CORCCHRRROIOCIORICROIIIROORIRO;
      }

      public RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCICIROCICIORRORRCCHOCIICHCCHH() {
         Object var1;
         if (this.CORCCHRRROIOCIORICROIIIROORIRO == null) {
            var1 = new LinkedHashMap();
         } else {
            var1 = this.CORCCHRRROIOCIORICROIIIROORIRO;
            this.CORCCHRRROIOCIORICROIIIROORIRO = null;
         }

         if (this.HIOROOHOHCCCHICCIRRHIHICCIOOOH.IRCCRRRRHCIRCHOHIIROROCHRCIHOC()) {
            return this.HIOROOHOHCCCHICCIRRHIHICCIOOOH.OORRICCORHIIIRHHRHIIHCOORRIOHI(var1);
         } else {
            this.HIOROOHOHCCCHICCIRRHIHICCIOOOH.RCRHCHOORIOOIHHCIIIROHIOIOOCCO(var1);
            return this.HIOROOHOHCCCHICCIRRHIHICCIOOOH;
         }
      }

      public Object HCICHCRHHIHOIICIHIROORIHHOHHHR(boolean var1) {
         if (this.OHCCICCIOORCICOIHRRCIHHRICHOII == null) {
            return var1 ? RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIROCCHOORHCCRICRRIHIHHROCOCCO : HHRIOIIHRHICIOORCIOHRHOIIIORCR();
         } else {
            return var1
               ? this.OHCCICCIOORCICOIHRRCIHHRICHOII.toArray(RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIROCCHOORHCCRICRRIHIHHROCOCCO)
               : this.OHCCICCIOORCICOIHRRCIHHRICHOII;
         }
      }

      public RORHIICOCCORRHOOCIHRHRCOCRHHOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RCHCOROROHOCCOOCHCRHRRHICHRRIR(boolean var1) {
         Object var2;
         if (this.OHCCICCIOORCICOIHRRCIHHRICHOII == null) {
            if (var1) {
               var2 = RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIROCCHOORHCCRICRRIHIHHROCOCCO;
            } else {
               var2 = HHRIOIIHRHICIOORCIOHRHOIIIORCR();
            }
         } else {
            if (var1) {
               var2 = this.OHCCICCIOORCICOIHRRCIHHRICHOII.toArray(RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIROCCHOORHCCRICRRIHIHHROCOCCO);
            } else {
               var2 = this.OHCCICCIOORCICOIHRRCIHHRICHOII;
            }

            this.OHCCICCIOORCICOIHRRCIHHRICHOII = null;
         }

         if (this.HIOROOHOHCCCHICCIRRHIHICCIOOOH.IRCCRRRRHCIRCHOHIIROROCHRCIHOC()) {
            return this.HIOROOHOHCCCHICCIRRHIHICCIOOOH.OORRICCORHIIIRHHRHIIHCOORRIOHI(var2);
         } else {
            this.HIOROOHOHCCCHICCIRRHIHICCIOOOH.RCRHCHOORIOOIHHCIIIROHIOIOOCCO(var2);
            return this.HIOROOHOHCCCHICCIRRHIHICCIOOOH;
         }
      }

      private void IICORCHRCRCHRIRHCRRORIIRORCHCC(String var1, Object var2) {
         if (this.CORCCHRRROIOCIORICROIIIROORIRO == null) {
            this.CORCCHRRROIOCIORICROIIIROORIRO = new LinkedHashMap<>();
            this.CORCCHRRROIOCIORICROIIIROORIRO.put(var1, var2);
         } else {
            Object var3 = this.CORCCHRRROIOCIORICROIIIROORIRO.put(var1, var2);
            if (var3 != null) {
               if (var3 instanceof List) {
                  ((List)var3).add(var2);
                  this.CORCCHRRROIOCIORICROIIIROORIRO.put(var1, var3);
               } else {
                  ArrayList var4 = new ArrayList();
                  var4.add(var3);
                  var4.add(var2);
                  this.CORCCHRRROIOCIORICROIIIROORIRO.put(var1, var4);
               }
            }
         }
      }

      public static Map<String, Object> OHHIHIRHRIRROHCIIHCHHHROOCCIRC() {
         return new LinkedHashMap<>(2);
      }

      public static List<Object> HHRIOIIHRHICIOORCIOHRHOIIIORCR() {
         return new ArrayList<>(2);
      }
   }
}
