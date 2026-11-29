package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.Immutable;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

@Immutable
abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI extends ORHIICHHOORORCHROCCICIIICCRHHI {
   final OOIOHIROHHHOCIRHHIIIRROOOCHOCR[] OOHCCCRRORCHOCOCRHIOIRHHOOICCR;
   private static final long IRORIROCHRHOHHRCIRRORHHOIIHCCR = 0L;

   OROIHROHIRIOOOCCICOOOICHRCOCHI(OOIOHIROHHHOCIRHHIIIRROOOCHOCR... var1) {
      for (OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5 : var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var5
         );
      }

      this.OOHCCCRRORCHOCOCRHIOIRHHOOICCR = var1;
   }

   abstract IROORICIORORHHCIRCHOCRHIOOCHHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH[] var1);

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IOOOOIHCHCIRRORRHOCHCROHCHHROC() {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH[] var1 = new CIORRIHHOHCOOOHRIIRORCORIIOIRH[this.OOHCCCRRORCHOCOCRHIOIRHHOOICCR.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = this.OOHCCCRRORCHOCOCRHIOIRHHOOICCR[var2].IOOOOIHCHCIRRORRHOCHCROHCHHROC();
      }

      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IRRORIICOCCIHRCOOCOICRRHORIHRO(int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 >= 0
      );
      CIORRIHHOHCOOOHRIIRORCORIIOIRH[] var2 = new CIORRIHHOHCOOOHRIIRORCORIIOIRH[this.OOHCCCRRORCHOCOCRHIOIRHHOOICCR.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.OOHCCCRRORCHOCOCRHIOIRHHOOICCR[var3].IRRORIICOCCIHRCOOCOICRRHORIHRO(var1);
      }

      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2);
   }

   private CIORRIHHOHCOOOHRIIRORCORIIOIRH OROIHROHIRIOOOCCICOOOICHRCOCHI(final CIORRIHHOHCOOOHRIIRORCORIIOIRH[] var1) {
      return new CIORRIHHOHCOOOHRIIRORCORIIOIRH() {
         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(byte var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 : var1) {
               var5.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH CHCRRRHICORRHCHROCHIOHRROIRCRR(byte[] var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 : var1) {
               var5.CHCRRRHICORRHCHROCHIOHRROIRCRR(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH IICORCHRCRCHRIRHCRRORIIRORCHCC(byte[] var1x, int var2, int var3) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var7 : var1) {
               var7.IICORCHRCRCHRIRHCRRORIIRORCHCC(var1x, var2, var3);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH OOIOHIROHHHOCIRHHIIIRROOOCHOCR(ByteBuffer var1x) {
            int var2 = var1x.position();

            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 : var1) {
               ((Buffer)var1x).position(var2);
               var6.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH CIHOHRHCCIIHROIICOIICCHCHRHHOH(short var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 : var1) {
               var5.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH OICCHHHCIRCOOIRHCHCORRCHHOIIRR(int var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 : var1) {
               var5.OICCHHHCIRCOOIRHCHCORRCHHOIIRR(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH HIRCICHHOOHHOCOIHHHRIOIORIOCCH(long var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 : var1) {
               var6.HIRCICHHOOHHOCOIHHHRIOIORIOCCH(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH RRCRRRIIORCCHCOHHCOCCORCCOIIIH(float var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 : var1) {
               var5.RRCRRRIIORCCHCOHHCOCCORCCOIIIH(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH IHRICOCOCCIRIRROROHOROOCRCCRCO(double var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 : var1) {
               var6.IHRICOCOCCIRIRROROHOROOCRCCRCO(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH HRHICORORIRHROOROOHHOCHRRIRRRI(boolean var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 : var1) {
               var5.HRHICORORIRHROOROOHHOCHRRIRRRI(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(char var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 : var1) {
               var5.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH RCOORCCHCORROOCRICIICHHOIOROOI(CharSequence var1x) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 : var1) {
               var5.RCOORCCHCORROOCRICIICHHOIOROOI(var1x);
            }

            return this;
         }

         @Override
         public CIORRIHHOHCOOOHRIIRORCORIIOIRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(CharSequence var1x, Charset var2) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 : var1) {
               var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var2);
            }

            return this;
         }

         @Override
         public <T> CIORRIHHOHCOOOHRIIRORCORIIOIRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(T var1x, IHCOHCICCORIIRCIRIORIICICHOIRC<? super T> var2) {
            for (CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 : var1) {
               var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var2);
            }

            return this;
         }

         @Override
         public IROORICIORORHHCIRCHOCRHIOOCHHR HIIORIOORORIRHHIHCORIIRICCOHHC() {
            return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
         }
      };
   }
}
