package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

class ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   protected static final OHOICORIHCIHIRCCHHCIRHIIICOOIH[] CHHCIICRCHHRHIORCCHIHOOIHHCOOI = new OHOICORIHCIHIRCCHHCIRHIIICOOIH[0];
   protected static final Annotation[] OHIOIRROIROOHRCHRCHRCHICHCIRHH = new Annotation[0];
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI IOCIOCCIOICCRHHHROOCOCOIIIRRCR;

   protected ORIRROORIIOOHHOHRIHCCRRHIORIOI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR = var1;
   }

   protected final CIORRIHHOHCOOOHRIIRORCORIIOIRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(Annotation[] var1) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var2 = CIORRIHHOHCOOOHRIIRORCORIIOIRH.ROICRCORCORIOCCHICCCCCHRHRHCHI();
      int var3 = 0;

      for (int var4 = var1.length; var3 < var4; var3++) {
         Annotation var5 = var1[var3];
         var2 = var2.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var5);
         if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5)) {
            var2 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var5);
         }
      }

      return var2;
   }

   protected final CIORRIHHOHCOOOHRIIRORCORIIOIRH OROIHROHIRIOOOCCICOOOICHRCOCHI(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, Annotation[] var2) {
      int var3 = 0;

      for (int var4 = var2.length; var3 < var4; var3++) {
         Annotation var5 = var2[var3];
         var1 = var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var5);
         if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5)) {
            var1 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var5);
         }
      }

      return var1;
   }

   protected final CIORRIHHOHCOOOHRIIRORCORIIOIRH OROIHROHIRIOOOCCICOOOICHRCOCHI(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, Annotation var2) {
      Annotation[] var3 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ROOOOIRORIROCOHRHROOCCICIORCCO(
         var2.annotationType()
      );
      int var4 = 0;

      for (int var5 = var3.length; var4 < var5; var4++) {
         Annotation var6 = var3[var4];
         if (!CRRCORCHIOCRROCCCHRORCOORCCRCI(var6)) {
            if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6)) {
               if (!var1.ORHIICHHOORORCHROCCICIIICCRHHI(var6)) {
                  var1 = var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var6);
                  var1 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var6);
               }
            } else {
               var1 = var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var6);
            }
         }
      }

      return var1;
   }

   protected final CIORRIHHOHCOOOHRIIRORCORIIOIRH ORHIICHHOORORCHROCCICIIICCRHHI(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, Annotation[] var2) {
      int var3 = 0;

      for (int var4 = var2.length; var3 < var4; var3++) {
         Annotation var5 = var2[var3];
         if (!var1.ORHIICHHOORORCHROCCICIIICCRHHI(var5)) {
            var1 = var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var5);
            if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5)) {
               var1 = this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var5);
            }
         }
      }

      return var1;
   }

   protected final CIORRIHHOHCOOOHRIIRORCORIIOIRH ORHIICHHOORORCHROCCICIIICCRHHI(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, Annotation var2) {
      Annotation[] var3 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ROOOOIRORIROCOHRHROOCCICIORCCO(
         var2.annotationType()
      );
      int var4 = 0;

      for (int var5 = var3.length; var4 < var5; var4++) {
         Annotation var6 = var3[var4];
         if (!CRRCORCHIOCRROCCCHRORCOORCCRCI(var6) && !var1.ORHIICHHOORORCHROCCICIIICCRHHI(var6)) {
            var1 = var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var6);
            if (this.IOCIOCCIOICCRHHHROOCOCOIIIRRCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6)) {
               var1 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var6);
            }
         }
      }

      return var1;
   }

   protected static final boolean CRRCORCHIOCRROCCCHRORCOORCCRCI(Annotation var0) {
      return var0 instanceof Target || var0 instanceof Retention;
   }

   static OHOICORIHCIHIRCCHHCIRHIIICOOIH CRHRCCIRIORCOHRRORORRCHHHCOOHC() {
      return new OHOICORIHCIHIRCCHHCIRHIIICOOIH();
   }

   static OHOICORIHCIHIRCCHHCIRHIIICOOIH[] ICIRIIHHOOOCIOCCCHIORORCRIOIOI(int var0) {
      if (var0 == 0) {
         return CHHCIICRCHHRHIORCCHIHOOIHHCOOI;
      } else {
         OHOICORIHCIHIRCCHHCIRHIIICOOIH[] var1 = new OHOICORIHCIHIRCCHHCIRHIIICOOIH[var0];

         for (int var2 = 0; var2 < var0; var2++) {
            var1[var2] = CRHRCCIRIORCOHRRORORRCHHHCOOHC();
         }

         return var1;
      }
   }
}
