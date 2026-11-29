package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.Immutable;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;

@Immutable
abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH extends ORHIICHHOORORCHROCCICIIICCRHHI {
   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IOOOOIHCHCIRRORRHOCHCROHCHHROC() {
      return this.IRRORIICOCCIHRCOOCOICRRHORIHRO(32);
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IRRORIICOCCIHRCOOCOICRRHORIHRO(int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 >= 0
      );
      return new CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @Override
   public IROORICIORORHHCIRCHOCRHIOOCHHR OOCHHHOIOCIIORCRIOROIIROOIRROO(int var1) {
      return this.RRIICOOICHCROIHHHOHROHOIOROORH(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(var1).array());
   }

   @Override
   public IROORICIORORHHCIRCHOCRHIOOCHHR HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(long var1) {
      return this.RRIICOOICHCROIHHHOHROHOIOROORH(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(var1).array());
   }

   @Override
   public IROORICIORORHHCIRCHOCRHIOOCHHR CRRCORCHIOCRROCCCHRORCOORCCRCI(CharSequence var1) {
      int var2 = var1.length();
      ByteBuffer var3 = ByteBuffer.allocate(var2 * 2).order(ByteOrder.LITTLE_ENDIAN);

      for (int var4 = 0; var4 < var2; var4++) {
         var3.putChar(var1.charAt(var4));
      }

      return this.RRIICOOICHCROIHHHOHROHOIOROORH(var3.array());
   }

   @Override
   public IROORICIORORHHCIRCHOCRHIOOCHHR ORHIICHHOORORCHROCCICIIICCRHHI(CharSequence var1, Charset var2) {
      return this.RRIICOOICHCROIHHHOHROHOIOROORH(var1.toString().getBytes(var2));
   }

   @Override
   public abstract IROORICIORORHHCIRCHOCRHIOOCHHR HCCOHCHROCCHIOOHCORCHCOORICRIO(byte[] var1, int var2, int var3);

   @Override
   public IROORICIORORHHCIRCHOCRHIOOCHHR CIHCCCICCIHOORHHIIORCHICRIROCI(ByteBuffer var1) {
      return this.IRRORIICOCCIHRCOOCOICRRHORIHRO(var1.remaining()).OOIOHIROHHHOCIRHHIIIRROOOCHOCR(var1).HIIORIOORORIRHHIHCORIIRICCOHHC();
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends ByteArrayOutputStream {
      OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1) {
         super(var1);
      }

      void write(ByteBuffer var1) {
         int var2 = var1.remaining();
         if (this.count + var2 > this.buf.length) {
            this.buf = Arrays.copyOf(this.buf, this.count + var2);
         }

         var1.get(this.buf, this.count, var2);
         this.count += var2;
      }

      byte[] byteArray() {
         return this.buf;
      }

      int length() {
         return this.count;
      }
   }

   private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      final CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI HIRROOHHIROHIHCOIHIROCHCCHCCCR;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var2) {
         this.HIRROOHHIROHIHCOIHIROCHCCHCCCR = new CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2);
      }

      @Override
      public CIORRIHHOHCOOOHRIIRORCORIIOIRH RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(byte var1) {
         this.HIRROOHHIROHIHCOIHIROCHCCHCCCR.write(var1);
         return this;
      }

      @Override
      public CIORRIHHOHCOOOHRIIRORCORIIOIRH IICORCHRCRCHRIRHCRRORIIRORCHCC(byte[] var1, int var2, int var3) {
         this.HIRROOHHIROHIHCOIHIROCHCCHCCCR.write(var1, var2, var3);
         return this;
      }

      @Override
      public CIORRIHHOHCOOOHRIIRORCORIIOIRH OOIOHIROHHHOCIRHHIIIRROOOCHOCR(ByteBuffer var1) {
         this.HIRROOHHIROHIHCOIHIROCHCCHCCCR.write(var1);
         return this;
      }

      @Override
      public IROORICIORORHHCIRCHOCRHIOOCHHR HIIORIOORORIRHHIHCORIIRICCOHHC() {
         return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.HCCOHCHROCCHIOOHCORCHCOORICRIO(
            this.HIRROOHHIROHIHCOIHIROCHCCHCCCR.byteArray(), 0, this.HIRROOHHIROHIHCOIHIROCHCCHCCCR.length()
         );
      }
   }
}
