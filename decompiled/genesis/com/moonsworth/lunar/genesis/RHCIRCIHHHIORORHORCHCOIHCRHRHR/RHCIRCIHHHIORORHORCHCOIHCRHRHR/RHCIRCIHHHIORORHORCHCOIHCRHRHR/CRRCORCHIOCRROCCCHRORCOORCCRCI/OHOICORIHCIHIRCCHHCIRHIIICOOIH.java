package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public final class OHOICORIHCIHIRCCHHCIRHIIICOOIH extends FilterInputStream {
   private final CIORRIHHOHCOOOHRIIRORCORIIOIRH IHHOOHOROOOCIOCCIIICRCRCORCRIH;

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH(OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1, InputStream var2) {
      super(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         )
      );
      this.IHHOOHOROOOCIOCCIIICRCRCORCRIH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1.IOOOOIHCHCIRRORRHOCHCROHCHHROC()
      );
   }

   @CanIgnoreReturnValue
   @Override
   public int read() {
      int var1 = this.in.read();
      if (var1 != -1) {
         this.IHHOOHOROOOCIOCCIIICRCRCORCRIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)var1);
      }

      return var1;
   }

   @CanIgnoreReturnValue
   @Override
   public int read(byte[] var1, int var2, int var3) {
      int var4 = this.in.read(var1, var2, var3);
      if (var4 != -1) {
         this.IHHOOHOROOOCIOCCIIICRCRCORCRIH.IICORCHRCRCHRIRHCRRORIIRORCHCC(var1, var2, var4);
      }

      return var4;
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   @Override
   public void mark(int var1) {
   }

   @Override
   public void reset() {
      throw new IOException("reset not supported");
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR HIIORIOORORIRHHIHCORIIRICCOHHC() {
      return this.IHHOOHOROOOCIOCCIIICRCRCORCRIH.HIIORIOORORIRHHIHCORIIRICCOHHC();
   }
}
