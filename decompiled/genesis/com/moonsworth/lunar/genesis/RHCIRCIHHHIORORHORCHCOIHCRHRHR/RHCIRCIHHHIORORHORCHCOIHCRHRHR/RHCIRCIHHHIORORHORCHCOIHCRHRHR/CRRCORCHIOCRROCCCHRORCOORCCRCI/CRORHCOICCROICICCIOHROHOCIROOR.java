package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

@Immutable
final class CRORHCOICCROICICCIOHROHOCIROOR extends ORHIICHHOORORCHROCCICIIICCRHHI implements Serializable {
   private final MessageDigest HRCHIIOCRRCCROHIHOIHHCHROOOIHI;
   private final int RHCIHIHCOOOHHHIRCOOHIRHRRIIHIO;
   private final boolean OOHCICRHHROHIRHRCHHORRCOHCORIR;
   private final String CIOCCRORRHIIHHICCOCROHRIRHOCIH;

   CRORHCOICCROICICCIOHROHOCIROOR(String var1, String var2) {
      this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI = getMessageDigest(var1);
      this.RHCIHIHCOOOHHHIRCOOHIRHRRIIHIO = this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI.getDigestLength();
      this.CIOCCRORRHIIHHICCOCROHRIRHOCIH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      this.OOHCICRHHROHIRHRCHHORRCOHCORIR = supportsClone(this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI);
   }

   CRORHCOICCROICICCIOHROHOCIROOR(String var1, int var2, String var3) {
      this.CIOCCRORRHIIHHICCOCROHRIRHOCIH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var3
      );
      this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI = getMessageDigest(var1);
      int var4 = this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI.getDigestLength();
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2 >= 4 && var2 <= var4, "bytes (%s) must be >= 4 and < %s", var2, var4
      );
      this.RHCIHIHCOOOHHHIRCOOHIRHRRIIHIO = var2;
      this.OOHCICRHHROHIRHRCHHORRCOHCORIR = supportsClone(this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI);
   }

   private static boolean supportsClone(MessageDigest var0) {
      try {
         var0.clone();
         return true;
      } catch (CloneNotSupportedException var2) {
         return false;
      }
   }

   @Override
   public int bits() {
      return this.RHCIHIHCOOOHHHIRCOOHIRHRRIIHIO * 8;
   }

   @Override
   public String toString() {
      return this.CIOCCRORRHIIHHICCOCROHRIRHOCIH;
   }

   private static MessageDigest getMessageDigest(String var0) {
      try {
         return MessageDigest.getInstance(var0);
      } catch (NoSuchAlgorithmException var2) {
         throw new AssertionError(var2);
      }
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IOOOOIHCHCIRRORRHOCHCROHCHHROC() {
      if (this.OOHCICRHHROHIRHRCHHORRCOHCORIR) {
         try {
            return new CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (MessageDigest)this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI.clone(), this.RHCIHIHCOOOHHHIRCOOHIRHRRIIHIO
            );
         } catch (CloneNotSupportedException var2) {
         }
      }

      return new CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         getMessageDigest(this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI.getAlgorithm()), this.RHCIHIHCOOOHHHIRCOOHIRHRRIIHIO
      );
   }

   Object writeReplace() {
      return new CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         this.HRCHIIOCRRCCROHIHOIHHCHROOOIHI.getAlgorithm(), this.RHCIHIHCOOOHHHIRCOOHIRHRRIIHIO, this.CIOCCRORRHIIHHICCOCROHRIRHOCIH
      );
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI implements Serializable {
      private final String IOORHOIROICHRRICCRORRRIRCCCOCO;
      private final int IHRHICIOICHHROOOCHCCRCCHIOICRO;
      private final String RCCIRHHCOHRHHOIIRHRCROCORCHOCR;
      private static final long RHRIRIICRHHRRRCOIORRHHCRRCRHOO = 0L;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, int var2, String var3) {
         this.IOORHOIROICHRRICCRORRRIRCCCOCO = var1;
         this.IHRHICIOICHHROOOCHCCRCCHIOICRO = var2;
         this.RCCIRHHCOHRHHOIIRHRCROCORCHOCR = var3;
      }

      private Object readResolve() {
         return new CRORHCOICCROICICCIOHROHOCIROOR(
            this.IOORHOIROICHRRICCRORRRIRCCCOCO, this.IHRHICIOICHHROOOCHCCRCCHIOICRO, this.RCCIRHHCOHRHHOIIRHRCROCORCHOCR
         );
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final MessageDigest OORCCRCORHOOOORORCOCHCIRIHCHRO;
      private final int CIRRORHRCHCRRRHIRHOIIORIOORHCC;
      private boolean done;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(MessageDigest var1, int var2) {
         this.OORCCRCORHOOOORORCOCHCIRIHCHRO = var1;
         this.CIRRORHRCHCRRRHIRHOIIORIOORHCC = var2;
      }

      @Override
      protected void update(byte var1) {
         this.checkNotDone();
         this.OORCCRCORHOOOORORCOCHCIRIHCHRO.update(var1);
      }

      @Override
      protected void update(byte[] var1, int var2, int var3) {
         this.checkNotDone();
         this.OORCCRCORHOOOORORCOCHCIRIHCHRO.update(var1, var2, var3);
      }

      @Override
      protected void update(ByteBuffer var1) {
         this.checkNotDone();
         this.OORCCRCORHOOOORORCOCHCIRIHCHRO.update(var1);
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
         return this.CIRRORHRCHCRRRHIRHOIIORIOORHCC == this.OORCCRCORHOOOORORCOCHCIRIHCHRO.getDigestLength()
            ? IROORICIORORHHCIRCHOCRHIOOCHHR.OOIORHOIHRHICOHHCCCRHHICRORRII(this.OORCCRCORHOOOORORCOCHCIRIHCHRO.digest())
            : IROORICIORORHHCIRCHOCRHIOOCHHR.OOIORHOIHRHICOHHCCCRHHICRORRII(
               Arrays.copyOf(this.OORCCRCORHOOOORORCOCHCIRIHCHRO.digest(), this.CIRRORHRCHCRRRHIRHOIIORIOORHCC)
            );
      }
   }
}
