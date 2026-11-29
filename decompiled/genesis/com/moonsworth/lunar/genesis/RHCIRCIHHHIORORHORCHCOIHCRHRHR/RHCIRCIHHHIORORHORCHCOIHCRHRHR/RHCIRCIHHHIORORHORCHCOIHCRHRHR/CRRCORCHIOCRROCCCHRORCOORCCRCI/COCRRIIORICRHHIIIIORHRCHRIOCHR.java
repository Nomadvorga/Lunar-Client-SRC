package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.Nullable;

@Immutable
final class COCRRIIORICRHHIIIIORHRCHRIOCHR extends ORHIICHHOORORCHROCCICIIICCRHHI implements Serializable {
   static final OOIOHIROHHHOCIRHHIIIRROOOCHOCR ORHCOCICCRRICRROOIIORHHROHHOHC = new COCRRIIORICRHHIIIIORHRCHRIOCHR(
      2, 4, 506097522914230528L, 1084818905618843912L
   );
   private final int OROCRORHIRCCCCIHCRCOOOOORHIOIR;
   private final int RROOOHOOOOIOHOIIHHRHIHIHHHRRRR;
   private final long RIHRCORIHICIOOCOOIOIICROOIOCIO;
   private final long IHOOHHRHIIHROHHIIOCHHOORHICCHI;
   private static final long ORROORIOIRCHIHORCHCCHOOOCHRHOR = 0L;

   COCRRIIORICRHHIIIIORHRCHRIOCHR(int var1, int var2, long var3, long var5) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", var2
      );
      this.OROCRORHIRCCCCIHCRCOOOOORHIOIR = var1;
      this.RROOOHOOOOIOHOIIHHRHIHIHHHRRRR = var2;
      this.RIHRCORIHICIOOCOOIOIICROOIOCIO = var3;
      this.IHOOHHRHIIHROHHIIOCHHOORHICCHI = var5;
   }

   @Override
   public int bits() {
      return 64;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IOOOOIHCHCIRRORRHOCHCROHCHHROC() {
      return new COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.OROCRORHIRCCCCIHCRCOOOOORHIOIR, this.RROOOHOOOOIOHOIIHHRHIHIHHHRRRR, this.RIHRCORIHICIOOCOOIOIICROOIOCIO, this.IHOOHHRHIIHROHHIIOCHHOORHICCHI
      );
   }

   @Override
   public String toString() {
      return "Hashing.sipHash"
         + this.OROCRORHIRCCCCIHCRCOOOOORHIOIR
         + ""
         + this.RROOOHOOOOIOHOIIHHRHIHIHHHRRRR
         + "("
         + this.RIHRCORIHICIOOCOOIOIICROOIOCIO
         + ", "
         + this.IHOOHHRHIIHROHHIIOCHHOORHICCHI
         + ")";
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (!(var1 instanceof COCRRIIORICRHHIIIIORHRCHRIOCHR)) {
         return false;
      } else {
         COCRRIIORICRHHIIIIORHRCHRIOCHR var2 = (COCRRIIORICRHHIIIIORHRCHRIOCHR)var1;
         return this.OROCRORHIRCCCCIHCRCOOOOORHIOIR == var2.OROCRORHIRCCCCIHCRCOOOOORHIOIR
            && this.RROOOHOOOOIOHOIIHHRHIHIHHHRRRR == var2.RROOOHOOOOIOHOIIHHRHIHIHHHRRRR
            && this.RIHRCORIHICIOOCOOIOIICROOIOCIO == var2.RIHRCORIHICIOOCOOIOIICROOIOCIO
            && this.IHOOHHRHIIHROHHIIOCHHOORHICCHI == var2.IHOOHHRHIIHROHHIIOCHHOORHICCHI;
      }
   }

   @Override
   public int hashCode() {
      return (int)(
         (long)(this.getClass().hashCode() ^ this.OROCRORHIRCCCCIHCRCOOOOORHIOIR ^ this.RROOOHOOOOIOHOIIHHRHIHIHHHRRRR)
            ^ this.RIHRCORIHICIOOCOOIOIICROOIOCIO
            ^ this.IHOOHHRHIIHROHHIIOCHHOORHICCHI
      );
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RCOORCCHCORROOCRICIICHHOIOROOI {
      private static final int OHRHOIIRRCIHCICRIOIOOIHHRHCOOO = 8;
      private final int HRRIOROIHOOOHOCIRHRCCHCIIHOCHO;
      private final int OORCOOORRRHHCCHRIICRCCROOIOHIR;
      private long v0 = 8317987319222330741L;
      private long v1 = 7237128888997146477L;
      private long v2 = 7816392313619706465L;
      private long v3 = 8387220255154660723L;
      private long b = 0L;
      private long finalM = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, int var2, long var3, long var5) {
         super(8);
         this.HRRIOROIHOOOHOCIRHRCCHCIIHOCHO = var1;
         this.OORCOOORRRHHCCHRIICRCCROOIOHIR = var2;
         this.v0 ^= var3;
         this.v1 ^= var5;
         this.v2 ^= var3;
         this.v3 ^= var5;
      }

      @Override
      protected void process(ByteBuffer var1) {
         this.b += 8L;
         this.processM(var1.getLong());
      }

      @Override
      protected void processRemaining(ByteBuffer var1) {
         this.b = this.b + (long)var1.remaining();

         for (byte var2 = 0; var1.hasRemaining(); var2 += 8) {
            this.finalM = this.finalM ^ ((long)var1.get() & 255L) << var2;
         }
      }

      @Override
      protected IROORICIORORHHCIRCHOCRHIOOCHHR HRHOOICRIHOIOORROHROOOHCRCHOOO() {
         this.finalM = this.finalM ^ this.b << 56;
         this.processM(this.finalM);
         this.v2 ^= 255L;
         this.sipRound(this.OORCOOORRRHHCCHRIICRCCROOIOHIR);
         return IROORICIORORHHCIRCHOCRHIOOCHHR.ICRIORROHOOHHHHIOCHRIHOIRCCCHH(this.v0 ^ this.v1 ^ this.v2 ^ this.v3);
      }

      private void processM(long var1) {
         this.v3 ^= var1;
         this.sipRound(this.HRRIOROIHOOOHOCIRHRCCHCIIHOCHO);
         this.v0 ^= var1;
      }

      private void sipRound(int var1) {
         for (int var2 = 0; var2 < var1; var2++) {
            this.v0 = this.v0 + this.v1;
            this.v2 = this.v2 + this.v3;
            this.v1 = Long.rotateLeft(this.v1, 13);
            this.v3 = Long.rotateLeft(this.v3, 16);
            this.v1 = this.v1 ^ this.v0;
            this.v3 = this.v3 ^ this.v2;
            this.v0 = Long.rotateLeft(this.v0, 32);
            this.v2 = this.v2 + this.v1;
            this.v0 = this.v0 + this.v3;
            this.v1 = Long.rotateLeft(this.v1, 17);
            this.v3 = Long.rotateLeft(this.v3, 21);
            this.v1 = this.v1 ^ this.v2;
            this.v3 = this.v3 ^ this.v0;
            this.v2 = Long.rotateLeft(this.v2, 32);
         }
      }
   }
}
