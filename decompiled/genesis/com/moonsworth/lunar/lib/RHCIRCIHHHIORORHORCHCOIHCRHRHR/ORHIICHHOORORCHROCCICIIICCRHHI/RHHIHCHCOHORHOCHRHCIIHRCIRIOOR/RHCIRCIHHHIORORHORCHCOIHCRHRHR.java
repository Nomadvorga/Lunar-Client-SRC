package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIICOCHROOOORCCICIOIOHIOCCROHR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public static String[] OCICCHRRRCCIIRIIORORCCCHIIRICI(Class<?> var0) {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CROCOCCCRHIRCCCRROOIRRIHOICICC()
         .OCICCHRRRCCIIRIIORORCCCHIIRICI(var0);
   }

   public static RCOORCCHCORROOCRICIICHHOIOROOI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CRRCORCHIOCRROCCCHRORCOORCCRCI var0,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      List<String> var2
   ) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1.OOCCOIHIHOHCIOIRHCOHIROCHOIRIH(), var0.HOCIIROOIOOOCRIOHCIHIRHHCIIIRO(), var0.RRCICRRHOCCRRHIRCOHCCHICRHCHCO(), var2
      );
   }

   public static RCOORCCHCORROOCRICIICHHOIOROOI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var0,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var2,
      List<String> var3
   ) {
      return new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var0, var1, var2
         )
         .RRCCROIRHCOICCOCCHOIHHOOHHCRCO(var3);
   }

   static class ORHIICHHOORORCHROCCICIIICCRHHI {
      private final Method RROCHHIOIHRIHCOCCCIHCORHRRHCHR;
      private final Method IOCOOHCHICIRRRCIOIIRIHOOIHRORH;
      private final Method OOICIIOIHHRRRCOHCRIRICCRHCRRRO;
      private static final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI IHRCIIORCHHCICHOCCRRRICOHHRRCH;
      private static final RuntimeException RCOOIHRHOHOOCHOIIOHHROHCRCHCCR;

      private ORHIICHHOORORCHROCCICIIICCRHHI() {
         try {
            this.RROCHHIOIHRIHCOCCCIHCORHRRHCHR = Class.class.getMethod("getRecordComponents");
            Class var1 = Class.forName("java.lang.reflect.RecordComponent");
            this.IOCOOHCHICIRRRCIOIIRIHOOIHRORH = var1.getMethod("getName");
            this.OOICIIOIHHRRRCOHCRIRICCRHCRRRO = var1.getMethod("getType");
         } catch (Exception var2) {
            throw new RuntimeException(
               String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", var2.getClass().getName(), var2.getMessage()), var2
            );
         }
      }

      public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI CROCOCCCRHIRCCCRROOIRRIHOICICC() {
         if (RCOOIHRHOHOOCHOIIOHHROHCRCHCCR != null) {
            throw RCOOIHRHOHOOCHOIIOHHROHCRCHCCR;
         } else {
            return IHRCIIORCHHCICHOCCRRRICOHHRRCH;
         }
      }

      public String[] OCICCHRRRCCIIRIIORORCCCHIIRICI(Class<?> var1) {
         Object[] var2 = this.ROCCCRCCICIHCICHCIROHOCCICCHCI(var1);
         if (var2 == null) {
            return null;
         } else {
            String[] var3 = new String[var2.length];

            for (int var4 = 0; var4 < var2.length; var4++) {
               try {
                  var3[var4] = (String)this.IOCOOHCHICIRRRCIOIIRIHOOIHRORH.invoke(var2[var4]);
               } catch (Exception var6) {
                  throw new IllegalArgumentException(
                     String.format(
                        "Failed to access name of field #%d (of %d) of Record type %s",
                        var4,
                        var2.length,
                        com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
                           var1
                        )
                     ),
                     var6
                  );
               }
            }

            return var3;
         }
      }

      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI[] CICCCORRCIIORIRHIRRCORRRCOIHCC(
         Class<?> var1
      ) {
         Object[] var2 = this.ROCCCRCCICIHCICHCIROHOCCICCHCI(var1);
         if (var2 == null) {
            return null;
         } else {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI[] var3 = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI[var2.length];

            for (int var4 = 0; var4 < var2.length; var4++) {
               String var5;
               try {
                  var5 = (String)this.IOCOOHCHICIRRRCIOIIRIHOOIHRORH.invoke(var2[var4]);
               } catch (Exception var9) {
                  throw new IllegalArgumentException(
                     String.format(
                        "Failed to access name of field #%d (of %d) of Record type %s",
                        var4,
                        var2.length,
                        com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
                           var1
                        )
                     ),
                     var9
                  );
               }

               Class var6;
               try {
                  var6 = (Class)this.OOICIIOIHHRRRCOHCRIRICCRHCRRRO.invoke(var2[var4]);
               } catch (Exception var8) {
                  throw new IllegalArgumentException(
                     String.format(
                        "Failed to access type of field #%d (of %d) of Record type %s",
                        var4,
                        var2.length,
                        com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
                           var1
                        )
                     ),
                     var8
                  );
               }

               var3[var4] = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var6, var5
               );
            }

            return var3;
         }
      }

      protected Object[] ROCCCRCCICIHCICHCIROHOCCICCHCI(Class<?> var1) {
         try {
            return (Object[])this.RROCHHIOIHRIHCOCCCIHCORHRRHCHR.invoke(var1);
         } catch (Exception var3) {
            if (CIICOCHROOOORCCICIOIOHIOCCROHR.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var3)) {
               return null;
            } else {
               throw new IllegalArgumentException(
                  "Failed to access RecordComponents of type "
                     + com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
                        var1
                     )
               );
            }
         }
      }

      static {
         RuntimeException var0 = null;
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var1 = null;

         try {
            var1 = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI();
         } catch (RuntimeException var3) {
            var0 = var3;
         }

         IHRCIIORCHHCICHOCCRRRICOHHRRCH = var1;
         RCOOIHRHOHOOCHOIIOHHROHCRCHCCR = var0;
      }
   }

   static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      public final Class<?> RHCRRRCIHHIOOOIRRICHIRHCRIRHRO;
      public final String RRIHCCOORRHORCRIHHHROIICRRRIOR;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(Class<?> var1, String var2) {
         this.RHCRRRCIHHIOOOIRRICHIRHCRIRHRO = var1;
         this.RRIHCCOORRHORCRIHHHROIICRRRIOR = var2;
      }
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      protected final CIHOHRHCCIIHROIICOIICCHCHRHHOH HHROIHHROOOOHORRHIIHHCRCRHHRRR;
      protected final OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> OCHHORHIRHOIIORCRCHRRHRRHHIRHR;
      protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI CRHRHIRIOOCOHHICHIICOHORRHOIRO;
      protected final List<RCOORCCHCORROOCRICIICHHOIOROOI> OIHIHIIHRIROOIRIOHCCIIHCIICCRR;
      protected final RCOORCCHCORROOCRICIICHHOIOROOI ICOCOHOOOIRCCIHIHHHRRCHIHHHOOO;
      protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI[] HICCIHOOOHHOHHRCIIIIRCOOCCRORC;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
         OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var3
      ) {
         this.HHROIHHROOOOHORRHIIHHCRCRHHRRR = var1;
         this.CRHRHIRIOOCOHHICHIICOHORRHOIRO = var2;
         this.OCHHORHIRHOIIORCRCHRRHRRHHIRHR = var3;
         this.HICCIHOOOHHOHHRCIIIIRCOOCCRORC = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CROCOCCCRHIRCCCRROOIRRIHOICICC()
            .CICCCORRCIIORIRHIRRCORRRCOIHCC(var1.getRawType());
         if (this.HICCIHOOOHHOHHRCIIIIRCOOCCRORC == null) {
            this.OIHIHIIHRIROOIRIOHCCIIHCIICCRR = var1.getConstructors();
            this.ICOCOHOOOIRCCIHIHHHRRCHIHHHOOO = null;
         } else {
            int var4 = this.HICCIHOOOHHOHHRCIIIIRCOOCCRORC.length;
            RCOORCCHCORROOCRICIICHHOIOROOI var5 = null;
            if (var4 == 0) {
               var5 = var1.RHIRRRHHHICCRICRHOHRICRRIRRIIO();
               this.OIHIHIIHRIROOIRIOHCCIIHCIICCRR = Collections.singletonList(var5);
            } else {
               this.OIHIHIIHRIROOIRIOHCCIIHCIICCRR = var1.getConstructors();

               label40:
               for (RCOORCCHCORROOCRICIICHHOIOROOI var7 : this.OIHIHIIHRIROOIRIOHCCIIHCIICCRR) {
                  if (var7.ICCRCCORHIIHIIOIIRCRCHCIROCIHH() == var4) {
                     for (int var8 = 0; var8 < var4; var8++) {
                        if (!var7.RHIROORRROHOCICORHHOHHIOIIIOOO(var8).equals(this.HICCIHOOOHHOHHRCIIIIRCOOCCRORC[var8].RHCRRRCIHHIOOOIRRICHIRHCRIRHRO)) {
                           continue label40;
                        }
                     }

                     var5 = var7;
                     break;
                  }
               }
            }

            if (var5 == null) {
               throw new IllegalArgumentException(
                  "Failed to find the canonical Record constructor of type "
                     + com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(
                        this.HHROIHHROOOOHORRHIIHHCRCRHHRRR.getType()
                     )
               );
            }

            this.ICOCOHOOOIRCCIHIHHHRRCHIHHHOOO = var5;
         }
      }

      public RCOORCCHCORROOCRICIICHHOIOROOI RRCCROIRHCOICCOCCHOIHHOOHHCRCO(List<String> var1) {
         for (RCOORCCHCORROOCRICIICHHOIOROOI var3 : this.OIHIHIIHRIROOIRIOHCCIIHCIICCRR) {
            RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = this.CRHRHIRIOOCOHHICHIICOHORRHOIRO
               .CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.OCHHORHIRHOIIORCRCHRRHRRHHIRHR, var3);
            if (null != var4 && RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DISABLED != var4) {
               if (RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DELEGATING == var4) {
                  return null;
               }

               if (var3 != this.ICOCOHOOOIRCCIHIHHHRRCHIHHHOOO) {
                  return null;
               }
            }
         }

         if (this.HICCIHOOOHHOHHRCIIIIRCOOCCRORC == null) {
            return null;
         } else {
            for (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 : this.HICCIHOOOHHOHHRCIIIIRCOOCCRORC) {
               var1.add(var5.RRIHCCOORRHORCRIHHHROIICRRRIOR);
            }

            return this.ICOCOHOOOIRCCIHIHHHRRCHIHHHOOO;
         }
      }
   }
}
