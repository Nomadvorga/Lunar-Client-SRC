package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   private final OOCOCHORHCRCROHCICCHIIRCHCOIIR RHCOHHRORIRHCICOOICRCCOIICOIHC;
   private final boolean OOCCHRIHORROICHHRHROIHCRHIRCRH;
   private RCOORCCHCORROOCRICIICHHOIOROOI CCCRRIOIHHHOHIIHHIOHCOOORICIHH;

   RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2,
      boolean var3
   ) {
      super(var1);
      this.RHCOHHRORIRHCICOOICRCCOIICOIHC = var2;
      this.OOCCHRIHORROICHHRHROIHCRHIRCRH = var3;
   }

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var0,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIORRIHHOHCOOOHRIIRORCORIIOIRH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3,
      Class<?> var4,
      boolean var5
   ) {
      var5 |= var4 != null;
      return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var0, var2, var5).RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3, var4);
   }

   CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIORRIHHOHCOOOHRIIRORCORIIOIRH var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2,
      Class<?> var3
   ) {
      List var4 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var3);
      List var5 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2, var3);
      if (this.OOCCHRIHORROICHHRHROIHCRHIRCRH) {
         if (this.CCCRRIOIHHHOHIIHHIOHCOOORICIHH != null
            && this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH((CRROROCORRCIRRHIIORHICIRIHICIH)this.CCCRRIOIHHHOHIIHHIOHCOOORICIHH)) {
            this.CCCRRIOIHHHOHIIHHIOHCOOORICIHH = null;
         }

         int var6 = var4.size();

         while (--var6 >= 0) {
            if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH((CRROROCORRCIRRHIIORHICIRIHICIH)var4.get(var6))) {
               var4.remove(var6);
            }
         }

         var6 = var5.size();

         while (--var6 >= 0) {
            if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH((CRROROCORRCIRRHIIORHICIRIHICIH)var5.get(var6))) {
               var5.remove(var6);
            }
         }
      }

      return new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.CCCRRIOIHHHOHIIHHIOHCOOORICIHH, var4, var5);
   }

   private List<RCOORCCHCORROOCRICIICHHOIOROOI> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1, Class<?> var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = null;
      ArrayList var4 = null;
      if (!var1.HHIHHCCCICRRIOOHIIIHHCROIOCRRH()) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var5 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOOCRHICIIHOIOOHRIHORRICHRHORO(
            var1.OHCHHRHOCROIROIICIIHHRRHHCHCHC()
         );

         for (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 : var5) {
            if (ORHIICHHOORORCHROCCICIIICCRHHI(var9.RRCOCHHCCRRCRHCRIOCROHRCIHIRRC())) {
               if (var9.CCCIOOHRCOIOCCIROIRCROCICOCCHH() == 0) {
                  var3 = var9;
               } else {
                  if (var4 == null) {
                     var4 = new ArrayList();
                  }

                  var4.add(var9);
               }
            }
         }
      }

      Object var14;
      int var15;
      if (var4 == null) {
         var14 = Collections.emptyList();
         if (var3 == null) {
            return (List<RCOORCCHCORROOCRICIICHHOIOROOI>)var14;
         }

         var15 = 0;
      } else {
         var15 = var4.size();
         var14 = new ArrayList(var15);

         for (int var16 = 0; var16 < var15; var16++) {
            var14.add(null);
         }
      }

      if (var2 != null) {
         RROHRHCCHOHRRRCIOHHIICIRHRICCC[] var17 = null;

         for (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 : com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOOCRHICIIHOIOOHRIHORRICHRHORO(
            var2
         )) {
            if (var11.CCCIOOHRCOIOCCIROIRCROCICOCCHH() == 0) {
               if (var3 != null) {
                  this.CCCRRIOIHHHOHIIHHIOHCOOORICIHH = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var11);
                  var3 = null;
               }
            } else if (var4 != null) {
               if (var17 == null) {
                  var17 = new RROHRHCCHOHRRRCIOHHIICIRHRICCC[var15];

                  for (int var12 = 0; var12 < var15; var12++) {
                     var17[var12] = new RROHRHCCHOHRRRCIOHHIICIRHRICCC(
                        ((com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.get(
                              var12
                           ))
                           .RRCOCHHCCRRCRHCRIOCROHRCIHIRRC()
                     );
                  }
               }

               RROHRHCCHOHRRRCIOHHIICIRHRICCC var22 = new RROHRHCCHOHRRRCIOHHIICIRHRICCC(var11.RRCOCHHCCRRCRHCRIOCROHRCIHIRRC());

               for (int var13 = 0; var13 < var15; var13++) {
                  if (var22.equals(var17[var13])) {
                     var14.set(
                        var13,
                        this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.get(
                              var13
                           ),
                           var11
                        )
                     );
                     break;
                  }
               }
            }
         }
      }

      if (var3 != null) {
         this.CCCRRIOIHHHOHIIHHIOHCOOORICIHH = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, null);
      }

      for (int var18 = 0; var18 < var15; var18++) {
         RCOORCCHCORROOCRICIICHHOIOROOI var20 = (RCOORCCHCORROOCRICIICHHOIOROOI)var14.get(var18);
         if (var20 == null) {
            var14.set(
               var18,
               this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.get(
                     var18
                  ),
                  null
               )
            );
         }
      }

      return (List<RCOORCCHCORROOCRICIICHHOIOROOI>)var14;
   }

   private List<RORCHCRHRCIRHCHROIRCOCCICRHOIR> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIORRIHHOHCOOOHRIIRORCORIIOIRH var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2,
      Class<?> var3
   ) {
      ArrayList var4 = null;

      for (Method var8 : com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCOIROOROIIIORIOOIRRRRRHCIIHH(
         var2.OHCHHRHOCROIROIICIIHHRRHHCHCHC()
      )) {
         if (CCCRIROROCORHRRIIOCIOHRCROIOHH(var8)) {
            if (var4 == null) {
               var4 = new ArrayList();
            }

            var4.add(var8);
         }
      }

      if (var4 == null) {
         return Collections.emptyList();
      } else {
         OOCOCHORHCRCROHCICCHIIRCHCOIIR var15 = this.RHCOHHRORIRHCICOOICRCCOIICOIHC;
         int var16 = var4.size();
         ArrayList var17 = new ArrayList(var16);

         for (int var18 = 0; var18 < var16; var18++) {
            var17.add(null);
         }

         if (var3 != null) {
            RROHRHCCHOHRRRCIOHHIICIRHRICCC[] var19 = null;

            for (Method var12 : var3.getDeclaredMethods()) {
               if (CCCRIROROCORHRRIIOCIOHRCROIOHH(var12)) {
                  if (var19 == null) {
                     var19 = new RROHRHCCHOHRRRCIOHHIICIRHRICCC[var16];

                     for (int var13 = 0; var13 < var16; var13++) {
                        var19[var13] = new RROHRHCCHOHRRRCIOHHIICIRHRICCC((Method)var4.get(var13));
                     }
                  }

                  RROHRHCCHOHRRRCIOHHIICIRHRICCC var24 = new RROHRHCCHOHRRRCIOHHIICIRHRICCC(var12);

                  for (int var14 = 0; var14 < var16; var14++) {
                     if (var24.equals(var19[var14])) {
                        var17.set(var14, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((Method)var4.get(var14), var15, var12));
                        break;
                     }
                  }
               }
            }
         }

         for (int var20 = 0; var20 < var16; var20++) {
            RORCHCRHRCIRHCHROIRCOCCICRHOIR var21 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR)var17.get(var20);
            if (var21 == null) {
               Method var22 = (Method)var4.get(var20);
               OOCOCHORHCRCROHCICCHIIRCHCOIIR var23 = IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var22, var2, var1, var15);
               var17.set(var20, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var22, var23, null));
            }
         }

         return var17;
      }
   }

   private static boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(Method var0) {
      return Modifier.isStatic(var0.getModifiers()) && !var0.isSynthetic();
   }

   protected RCOORCCHCORROOCRICIICHHOIOROOI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      return new RCOORCCHCORROOCRICIICHHOIOROOI(
         this.RHCOHHRORIRHCICOOICRCCOIICOIHC,
         var1.RRCOCHHCCRRCRHCRIOCROHRCIHIRRC(),
         this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2),
         CHHCIICRCHHRHIORCCHIHOOIHHCOOI
      );
   }

   protected RCOORCCHCORROOCRICIICHHOIOROOI OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      int var3 = var1.CCCIOOHRCOIOCCIROIRCROCICOCCHH();
      if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR == null) {
         return new RCOORCCHCORROOCRICIICHHOIOROOI(
            this.RHCOHHRORIRHCICOOICRCCOIICOIHC, var1.RRCOCHHCCRRCRHCRIOCROHRCIHIRRC(), CRHRCCIRIORCOHRRORORRCHHHCOOHC(), ICIRIIHHOOOCIOCCCHIORORCRIOIOI(var3)
         );
      } else if (var3 == 0) {
         return new RCOORCCHCORROOCRICIICHHOIOROOI(
            this.RHCOHHRORIRHCICOOICRCCOIICOIHC,
            var1.RRCOCHHCCRRCRHCRIOCROHRCIHIRRC(),
            this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2),
            CHHCIICRCHHRHIORCCHIHOOIHHCOOI
         );
      } else {
         Annotation[][] var5 = var1.getParameterAnnotations();
         OHOICORIHCIHIRCCHHCIRHIIICOOIH[] var4;
         if (var3 != var5.length) {
            var4 = null;
            Class var6 = var1.getDeclaringClass();
            if (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOCCHCHCHICHHCOORHRCOIRIOIORHR(
                  var6
               )
               && var3 == var5.length + 2) {
               Annotation[][] var8 = var5;
               var5 = new Annotation[var5.length + 2][];
               System.arraycopy(var8, 0, var5, 2, var8.length);
               var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, (Annotation[][])null);
            } else if (var6.isMemberClass() && var3 == var5.length + 1) {
               Annotation[][] var7 = var5;
               var5 = new Annotation[var5.length + 1][];
               System.arraycopy(var7, 0, var5, 1, var7.length);
               var5[0] = OHIOIRROIROOHRCHRCHRCHICHCIRHH;
               var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, (Annotation[][])null);
            }

            if (var4 == null) {
               throw new IllegalStateException(
                  String.format(
                     "Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations",
                     var1.getDeclaringClass().getName(),
                     var3,
                     var5.length
                  )
               );
            }
         } else {
            var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var2 == null ? (Annotation[][])null : var2.getParameterAnnotations());
         }

         return new RCOORCCHCORROOCRICIICHHOIOROOI(
            this.RHCOHHRORIRHCICOOICRCCOIICOIHC, var1.RRCOCHHCCRRCRHCRIOCROHRCIHIRRC(), this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2), var4
         );
      }
   }

   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(Method var1, OOCOCHORHCRCROHCICCHIIRCHCOIIR var2, Method var3) {
      int var4 = var1.getParameterCount();
      if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR == null) {
         return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(var2, var1, CRHRCCIRIORCOHRRORORRCHHHCOOHC(), ICIRIIHHOOOCIOCCCHIORORCRIOIOI(var4));
      } else {
         return var4 == 0
            ? new RORCHCRHRCIRHCHROIRCOCCICRHOIR(var2, var1, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3), CHHCIICRCHHRHIORCCHIHOOIHHCOOI)
            : new RORCHCRHRCIRHCHROIRCOCCICRHOIR(
               var2,
               var1,
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3),
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.getParameterAnnotations(), var3 == null ? (Annotation[][])null : var3.getParameterAnnotations())
            );
      }
   }

   private OHOICORIHCIHIRCCHHCIRHIIICOOIH[] RHCIRCIHHHIORORHORCHCOIHCRHRHR(Annotation[][] var1, Annotation[][] var2) {
      if (this.OOCCHRIHORROICHHRHROIHCRHIRCRH) {
         int var3 = var1.length;
         OHOICORIHCIHIRCCHHCIRHIIICOOIH[] var4 = new OHOICORIHCIHIRCCHHCIRHIIICOOIH[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               CIORRIHHOHCOOOHRIIRORCORIIOIRH.ROICRCORCORIOCCHICCCCCHRHRHCHI(), var1[var5]
            );
            if (var2 != null) {
               var6 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6, var2[var5]);
            }

            var4[var5] = var6.COHCRHCCIHIHIIRHIOCOHCHRIORHCR();
         }

         return var4;
      } else {
         return CHHCIICRCHHRHIORCCHIHOOIHHCOOI;
      }
   }

   private OHOICORIHCIHIRCCHHCIRHIIICOOIH ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      if (this.OOCCHRIHORROICHHRHROIHCRHIRCRH) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.getDeclaredAnnotations());
         if (var2 != null) {
            var3 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3, var2.getDeclaredAnnotations());
         }

         return var3.COHCRHCCIHIHIIRHIOCOHCHRIORHCR();
      } else {
         return CRHRCCIRIORCOHRRORORRCHHHCOOHC();
      }
   }

   private final OHOICORIHCIHIRCCHHCIRHIIICOOIH RHCIRCIHHHIORORHORCHCOIHCRHRHR(AnnotatedElement var1, AnnotatedElement var2) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.getDeclaredAnnotations());
      if (var2 != null) {
         var3 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3, var2.getDeclaredAnnotations());
      }

      return var3.COHCRHCCIHIHIIRHIOCOHCHRIORHCR();
   }

   private static boolean ORHIICHHOORORCHROCCICIIICCRHHI(Constructor<?> var0) {
      return !var0.isSynthetic();
   }
}
