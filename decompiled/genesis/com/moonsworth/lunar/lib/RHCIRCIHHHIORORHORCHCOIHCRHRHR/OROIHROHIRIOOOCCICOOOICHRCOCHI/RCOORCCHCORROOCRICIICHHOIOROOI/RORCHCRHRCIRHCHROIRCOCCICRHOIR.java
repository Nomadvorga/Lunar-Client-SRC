package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.InputStream;

public final class RORCHCRHRCIRHCHROIRCOCCICRHOIR extends InputStream {
   private final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR OHHOORHIIICICCCICRIRCIIRRIOOIC;
   private final InputStream HCCCHIRCHCHCOCHRHCIICIORHOCHIR;
   private byte[] OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO;
   private int HOHHIOCRROHCIHRICHHRHICORRORCC;
   private final int HIHOOHCIROHROIOHCOCHIRRIIIRRIH;

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, InputStream var2, byte[] var3, int var4, int var5) {
      this.OHHOORHIIICICCCICRIRCIIRRIOOIC = var1;
      this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR = var2;
      this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO = var3;
      this.HOHHIOCRROHCIHRICHHRHICORRORCC = var4;
      this.HIHOOHCIROHROIOHCOCHIRRIIIRRIH = var5;
   }

   @Override
   public int available() {
      return this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO != null
         ? this.HIHOOHCIROHROIOHCOCHIRRIIIRRIH - this.HOHHIOCRROHCIHRICHHRHICORRORCC
         : this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR.available();
   }

   @Override
   public void close() {
      this.OOCIHIOIOOIHICIRIHRIRHHRIIIRHH();
      this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR.close();
   }

   @Override
   public synchronized void mark(int var1) {
      if (this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO == null) {
         this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR.mark(var1);
      }
   }

   @Override
   public boolean markSupported() {
      return this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO == null && this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR.markSupported();
   }

   @Override
   public int read() {
      if (this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO != null) {
         int var1 = this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO[this.HOHHIOCRROHCIHRICHHRHICORRORCC++] & 255;
         if (this.HOHHIOCRROHCIHRICHHRHICORRORCC >= this.HIHOOHCIROHROIOHCOCHIRRIIIRRIH) {
            this.OOCIHIOIOOIHICIRIHRIRHHRIIIRHH();
         }

         return var1;
      } else {
         return this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR.read();
      }
   }

   @Override
   public int read(byte[] var1) {
      return this.read(var1, 0, var1.length);
   }

   @Override
   public int read(byte[] var1, int var2, int var3) {
      if (this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO != null) {
         int var4 = this.HIHOOHCIROHROIOHCOCHIRRIIIRRIH - this.HOHHIOCRROHCIHRICHHRHICORRORCC;
         if (var3 > var4) {
            var3 = var4;
         }

         System.arraycopy(this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO, this.HOHHIOCRROHCIHRICHHRHICORRORCC, var1, var2, var3);
         this.HOHHIOCRROHCIHRICHHRHICORRORCC += var3;
         if (this.HOHHIOCRROHCIHRICHHRHICORRORCC >= this.HIHOOHCIROHROIOHCOCHIRRIIIRRIH) {
            this.OOCIHIOIOOIHICIRIHRIRHHRIIIRHH();
         }

         return var3;
      } else {
         return this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR.read(var1, var2, var3);
      }
   }

   @Override
   public synchronized void reset() {
      if (this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO == null) {
         this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR.reset();
      }
   }

   @Override
   public long skip(long var1) {
      long var3 = 0L;
      if (this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO != null) {
         int var5 = this.HIHOOHCIROHROIOHCOCHIRRIIIRRIH - this.HOHHIOCRROHCIHRICHHRHICORRORCC;
         if ((long)var5 > var1) {
            this.HOHHIOCRROHCIHRICHHRHICORRORCC += (int)var1;
            return var1;
         }

         this.OOCIHIOIOOIHICIRIHRIRHHRIIIRHH();
         var3 += (long)var5;
         var1 -= (long)var5;
      }

      if (var1 > 0L) {
         var3 += this.HCCCHIRCHCHCOCHRHCIICIORHOCHIR.skip(var1);
      }

      return var3;
   }

   private void OOCIHIOIOOIHICIRIHRIRHHRIIIRHH() {
      byte[] var1 = this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO;
      if (var1 != null) {
         this.OOOOCRRRIHOHOCOOOCRIRHRCHHHIRO = null;
         if (this.OHHOORHIIICICCCICRIRCIIRRIOOIC != null) {
            this.OHHOORHIIICICCCICRIRCIIRRIOOIC.IOIRHRCORCORHCHIIIOOCHIRICCCRC(var1);
         }
      }
   }
}
