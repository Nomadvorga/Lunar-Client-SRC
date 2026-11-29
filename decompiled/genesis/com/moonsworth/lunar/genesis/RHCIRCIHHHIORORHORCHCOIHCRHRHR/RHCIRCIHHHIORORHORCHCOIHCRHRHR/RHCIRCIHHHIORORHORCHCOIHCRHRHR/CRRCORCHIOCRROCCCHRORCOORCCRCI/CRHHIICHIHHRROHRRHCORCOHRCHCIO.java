package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.Immutable;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

@Immutable
final class CRHHIICHIHHRROHRRHCORCOHRCHCIO extends ORHIICHHOORORCHROCCICIIICCRHHI {
   private final Mac RHOHCRCRCIRROICCHCHCCCRIRIORHC;
   private final Key IIOCIHOCOIIORHRRROROCROHIRICCC;
   private final String OIROIOOCHRRCIHCCOHRIRRICRIRICH;
   private final int RORHOICHRCORORHHROICRCHRIICCIO;
   private final boolean CHHHCHCHRCOOHHOHHHCHIOHRHHROCI;

   CRHHIICHIHHRROHRRHCORCOHRCHCIO(String var1, Key var2, String var3) {
      this.RHOHCRCRCIRROICCHCHCCCRIRIORHC = getMac(var1, var2);
      this.IIOCIHOCOIIORHRRROROCROHIRICCC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      this.OIROIOOCHRRCIHCCOHRIRRICRIRICH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var3
      );
      this.RORHOICHRCORORHHROICRCHRIICCIO = this.RHOHCRCRCIRROICCHCHCCCRIRIORHC.getMacLength() * 8;
      this.CHHHCHCHRCOOHHOHHHCHIOHRHHROCI = supportsClone(this.RHOHCRCRCIRROICCHCHCCCRIRIORHC);
   }

   @Override
   public int bits() {
      return this.RORHOICHRCORORHHROICRCHRIICCIO;
   }

   private static boolean supportsClone(Mac var0) {
      try {
         var0.clone();
         return true;
      } catch (CloneNotSupportedException var2) {
         return false;
      }
   }

   private static Mac getMac(String var0, Key var1) {
      try {
         Mac var2 = Mac.getInstance(var0);
         var2.init(var1);
         return var2;
      } catch (NoSuchAlgorithmException var3) {
         throw new IllegalStateException(var3);
      } catch (InvalidKeyException var4) {
         throw new IllegalArgumentException(var4);
      }
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IOOOOIHCHCIRRORRHOCHCROHCHHROC() {
      if (this.CHHHCHCHRCOOHHOHHHCHIOHRHHROCI) {
         try {
            return new CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR((Mac)this.RHOHCRCRCIRROICCHCHCCCRIRIORHC.clone());
         } catch (CloneNotSupportedException var2) {
         }
      }

      return new CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         getMac(this.RHOHCRCRCIRROICCHCHCCCRIRIORHC.getAlgorithm(), this.IIOCIHOCOIIORHRRROROCROHIRICCC)
      );
   }

   @Override
   public String toString() {
      return this.OIROIOOCHRRCIHCCOHRIRRICRIRICH;
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final Mac COHOICRCCCIORICIHOHORCCROOCORO;
      private boolean done;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Mac var1) {
         this.COHOICRCCCIORICIHOHORCCROOCORO = var1;
      }

      @Override
      protected void update(byte var1) {
         this.checkNotDone();
         this.COHOICRCCCIORICIHOHORCCROOCORO.update(var1);
      }

      @Override
      protected void update(byte[] var1) {
         this.checkNotDone();
         this.COHOICRCCCIORICIHOHORCCROOCORO.update(var1);
      }

      @Override
      protected void update(byte[] var1, int var2, int var3) {
         this.checkNotDone();
         this.COHOICRCCCIORICIHOHORCCROOCORO.update(var1, var2, var3);
      }

      @Override
      protected void update(ByteBuffer var1) {
         this.checkNotDone();
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         this.COHOICRCCCIORICIHOHORCCROOCORO.update(var1);
      }

      private void checkNotDone() {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            !this.done, "Cannot re-use a Hasher after calling hash() on it"
         );
      }

      @Override
      public IROORICIORORHHCIRCHOCRHIOOCHHR HIIORIOORORIRHHIHCORIIRICCOHHC() {
         this.checkNotDone();
         this.done = true;
         return IROORICIORORHHCIRCHOCRHIOOCHHR.OOIORHOIHRHICOHHCCCRHHICRORRII(this.COHOICRCCCIORICIHOHORCCROOCORO.doFinal());
      }
   }
}
