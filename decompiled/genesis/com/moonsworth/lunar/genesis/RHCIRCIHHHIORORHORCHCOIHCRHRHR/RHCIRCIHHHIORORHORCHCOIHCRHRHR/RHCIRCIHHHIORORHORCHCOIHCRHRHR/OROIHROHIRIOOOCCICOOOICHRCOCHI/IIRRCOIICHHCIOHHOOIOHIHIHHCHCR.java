package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
final class IIRRCOIICHHCIOHHOOIOHIHIHHCHCR extends CRRCORCHIOCRROCCCHRORCOORCCRCI implements Serializable {
   private final Pattern OOICIHORCCRCRHCHRCRCRRHHIROICH;
   private static final long OORIHOHCOIOIIHICIHHIRIHCOHHCCO = 0L;

   IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(Pattern var1) {
      this.OOICIHORCCRCRHCHRCRCRRHHIROICH = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
   }

   @Override
   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CCCRIROROCORHRRIIOCIOHRCROIOHH(CharSequence var1) {
      return new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OOICIHORCCRCRHCHRCRCRRHHIROICH.matcher(var1));
   }

   @Override
   public String pattern() {
      return this.OOICIHORCCRCRHCHRCRCRRHHIROICH.pattern();
   }

   @Override
   public int flags() {
      return this.OOICIHORCCRCRHCHRCRCRRHHIROICH.flags();
   }

   @Override
   public String toString() {
      return this.OOICIHORCCRCRHCHRCRCRRHHIROICH.toString();
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
      final Matcher ICIOHCOCIOCHOHRRRHORRHOOHIHCHR;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Matcher var1) {
         this.ICIOHCOCIOCHOHRRRHORRHOOHIHCHR = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      public boolean matches() {
         return this.ICIOHCOCIOCHOHRRRHORRHOOHIHCHR.matches();
      }

      @Override
      public boolean find() {
         return this.ICIOHCOCIOCHOHRRRHORRHOOHIHCHR.find();
      }

      @Override
      public boolean find(int var1) {
         return this.ICIOHCOCIOCHOHRRRHORRHOOHIHCHR.find(var1);
      }

      @Override
      public String replaceAll(String var1) {
         return this.ICIOHCOCIOCHOHRRRHORRHOOHIHCHR.replaceAll(var1);
      }

      @Override
      public int end() {
         return this.ICIOHCOCIOCHOHRRRHORRHOOHIHCHR.end();
      }

      @Override
      public int start() {
         return this.ICIOHCOCIOCHOHRRRHORRHOOHIHCHR.start();
      }
   }
}
