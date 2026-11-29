package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public abstract class IROORICIORORHHCIRCHOCRHIOOCHHR {
   private static final char[] IIHHIOOCCCCHRORRROHRICOOOIORCR = "0123456789abcdef".toCharArray();

   IROORICIORORHHCIRCHOCRHIOOCHHR() {
   }

   public abstract int bits();

   public abstract int asInt();

   public abstract long asLong();

   public abstract long padToLong();

   public abstract byte[] asBytes();

   @CanIgnoreReturnValue
   public int writeBytesTo(byte[] var1, int var2, int var3) {
      var3 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.min(
         var3, this.bits() / 8
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
         var2, var2 + var3, var1.length
      );
      this.writeBytesToImpl(var1, var2, var3);
      return var3;
   }

   abstract void writeBytesToImpl(byte[] var1, int var2, int var3);

   byte[] getBytesInternal() {
      return this.asBytes();
   }

   abstract boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR var1);

   public static IROORICIORORHHCIRCHOCRHIOOCHHR HRHRROIOCORHCOIHCHRICROCRRHRRR(int var0) {
      return new IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0);
   }

   public static IROORICIORORHHCIRCHOCRHIOOCHHR ICRIORROHOOHHHHIOCHRIHOIRCCCHH(long var0) {
      return new IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI(var0);
   }

   public static IROORICIORORHHCIRCHOCRHIOOCHHR IHHIHHCRHRRICOORHOOHRIHRHICRRH(byte[] var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0.length >= 1, "A HashCode must contain at least 1 byte."
      );
      return OOIORHOIHRHICOHHCCCRHHICRORRII((byte[])var0.clone());
   }

   static IROORICIORORHHCIRCHOCRHIOOCHHR OOIORHOIHRHICOHHCCCRHHICRORRII(byte[] var0) {
      return new IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
   }

   public static IROORICIORORHHCIRCHOCRHIOOCHHR OCHHIHCHRIRCHICRHHHROCHOROORHH(String var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0.length() >= 2, "input string (%s) must have at least 2 characters", var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0.length() % 2 == 0, "input string (%s) must have an even number of characters", var0
      );
      byte[] var1 = new byte[var0.length() / 2];

      for (byte var2 = 0; var2 < var0.length(); var2 += 2) {
         int var3 = decode(var0.charAt(var2)) << 4;
         int var4 = decode(var0.charAt(var2 + 1));
         var1[var2 / 2] = (byte)(var3 + var4);
      }

      return OOIORHOIHRHICOHHCCCRHHICRORRII(var1);
   }

   private static int decode(char var0) {
      if (var0 >= '0' && var0 <= '9') {
         return var0 - 48;
      } else if (var0 >= 'a' && var0 <= 'f') {
         return var0 - 97 + 10;
      } else {
         throw new IllegalArgumentException("Illegal hexadecimal character: " + var0);
      }
   }

   @Override
   public final boolean equals(@Nullable Object var1) {
      if (!(var1 instanceof IROORICIORORHHCIRCHOCRHIOOCHHR)) {
         return false;
      } else {
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
         return this.bits() == var2.bits() && this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
      }
   }

   @Override
   public final int hashCode() {
      if (this.bits() >= 32) {
         return this.asInt();
      } else {
         byte[] var1 = this.getBytesInternal();
         int var2 = var1[0] & 255;

         for (int var3 = 1; var3 < var1.length; var3++) {
            var2 |= (var1[var3] & 255) << var3 * 8;
         }

         return var2;
      }
   }

   @Override
   public final String toString() {
      byte[] var1 = this.getBytesInternal();
      StringBuilder var2 = new StringBuilder(2 * var1.length);

      for (byte var6 : var1) {
         var2.append(IIHHIOOCCCCHRORRROHRICOOOIORCR[var6 >> 4 & 15]).append(IIHHIOOCCCCHRORRROHRICOOOIORCR[var6 & 15]);
      }

      return var2.toString();
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI extends IROORICIORORHHCIRCHOCRHIOOCHHR implements Serializable {
      final long HROCICRHIRIHOCHOHRHIOORHCROIHC;
      private static final long OCCICIRCROCHHRORROHHRCHCICHHOI = 0L;

      ORHIICHHOORORCHROCCICIIICCRHHI(long var1) {
         this.HROCICRHIRIHOCHOHRHIOORHCROIHC = var1;
      }

      @Override
      public int bits() {
         return 64;
      }

      @Override
      public byte[] asBytes() {
         return new byte[]{
            (byte)((int)this.HROCICRHIRIHOCHOHRHIOORHCROIHC),
            (byte)((int)(this.HROCICRHIRIHOCHOHRHIOORHCROIHC >> 8)),
            (byte)((int)(this.HROCICRHIRIHOCHOHRHIOORHCROIHC >> 16)),
            (byte)((int)(this.HROCICRHIRIHOCHOHRHIOORHCROIHC >> 24)),
            (byte)((int)(this.HROCICRHIRIHOCHOHRHIOORHCROIHC >> 32)),
            (byte)((int)(this.HROCICRHIRIHOCHOHRHIOORHCROIHC >> 40)),
            (byte)((int)(this.HROCICRHIRIHOCHOHRHIOORHCROIHC >> 48)),
            (byte)((int)(this.HROCICRHIRIHOCHOHRHIOORHCROIHC >> 56))
         };
      }

      @Override
      public int asInt() {
         return (int)this.HROCICRHIRIHOCHOHRHIOORHCROIHC;
      }

      @Override
      public long asLong() {
         return this.HROCICRHIRIHOCHOHRHIOORHCROIHC;
      }

      @Override
      public long padToLong() {
         return this.HROCICRHIRIHOCHOHRHIOORHCROIHC;
      }

      @Override
      void writeBytesToImpl(byte[] var1, int var2, int var3) {
         for (int var4 = 0; var4 < var3; var4++) {
            var1[var2 + var4] = (byte)((int)(this.HROCICRHIRIHOCHOHRHIOORHCROIHC >> var4 * 8));
         }
      }

      @Override
      boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
         return this.HROCICRHIRIHOCHOHRHIOORHCROIHC == var1.asLong();
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends IROORICIORORHHCIRCHOCRHIOOCHHR implements Serializable {
      final int CRCRCIHRIHCCCOICIOHHHIIRIOHROC;
      private static final long ROCOCRRCHCHIIOHRORCRICCHHCOIRC = 0L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1) {
         this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC = var1;
      }

      @Override
      public int bits() {
         return 32;
      }

      @Override
      public byte[] asBytes() {
         return new byte[]{
            (byte)this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC,
            (byte)(this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC >> 8),
            (byte)(this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC >> 16),
            (byte)(this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC >> 24)
         };
      }

      @Override
      public int asInt() {
         return this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC;
      }

      @Override
      public long asLong() {
         throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
      }

      @Override
      public long padToLong() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.toLong(
            this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC
         );
      }

      @Override
      void writeBytesToImpl(byte[] var1, int var2, int var3) {
         for (int var4 = 0; var4 < var3; var4++) {
            var1[var2 + var4] = (byte)(this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC >> var4 * 8);
         }
      }

      @Override
      boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
         return this.CRCRCIHRIHCCCOICIOHHHIIRIOHROC == var1.asInt();
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends IROORICIORORHHCIRCHOCRHIOOCHHR implements Serializable {
      final byte[] COHOROIHHCIHHCRCRIIHHRHHRHOORO;
      private static final long OIHRIORROIICIHICRICRRHOROIORCH = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(byte[] var1) {
         this.COHOROIHHCIHHCRCRIIHHRHHRHOORO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public int bits() {
         return this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.length * 8;
      }

      @Override
      public byte[] asBytes() {
         return (byte[])this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.clone();
      }

      @Override
      public int asInt() {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.length >= 4,
            "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).",
            this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.length
         );
         return this.COHOROIHHCIHHCRCRIIHHRHHRHOORO[0] & 0xFF
            | (this.COHOROIHHCIHHCRCRIIHHRHHRHOORO[1] & 0xFF) << 8
            | (this.COHOROIHHCIHHCRCRIIHHRHHRHOORO[2] & 0xFF) << 16
            | (this.COHOROIHHCIHHCRCRIIHHRHHRHOORO[3] & 0xFF) << 24;
      }

      @Override
      public long asLong() {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.length >= 8,
            "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).",
            this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.length
         );
         return this.padToLong();
      }

      @Override
      public long padToLong() {
         long var1 = (long)(this.COHOROIHHCIHHCRCRIIHHRHHRHOORO[0] & 255);

         for (int var3 = 1; var3 < Math.min(this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.length, 8); var3++) {
            var1 |= ((long)this.COHOROIHHCIHHCRCRIIHHRHHRHOORO[var3] & 255L) << var3 * 8;
         }

         return var1;
      }

      @Override
      void writeBytesToImpl(byte[] var1, int var2, int var3) {
         System.arraycopy(this.COHOROIHHCIHHCRCRIIHHRHHRHOORO, 0, var1, var2, var3);
      }

      @Override
      byte[] getBytesInternal() {
         return this.COHOROIHHCIHHCRCRIIHHRHHRHOORO;
      }

      @Override
      boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
         if (this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.length != var1.getBytesInternal().length) {
            return false;
         } else {
            boolean var2 = true;

            for (int var3 = 0; var3 < this.COHOROIHHCIHHCRCRIIHHRHHRHOORO.length; var3++) {
               var2 &= this.COHOROIHHCIHHCRCRIIHHRHHRHOORO[var3] == var1.getBytesInternal()[var3];
            }

            return var2;
         }
      }
   }
}
