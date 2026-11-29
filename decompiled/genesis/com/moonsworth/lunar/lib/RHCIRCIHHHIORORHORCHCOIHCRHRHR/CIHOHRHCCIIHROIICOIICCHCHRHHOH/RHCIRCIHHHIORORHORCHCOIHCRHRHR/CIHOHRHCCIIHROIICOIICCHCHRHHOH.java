package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.lang.ref.SoftReference;

public final class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends Writer {
   static final int ICIOCOCHIHIIIHCHHHOICCIRCRIOHH = 55296;
   static final int OICRCIOCCRHCOHHOHHRHCOHIHRRHHH = 56319;
   static final int RCROICOCIOHRRHHHIOCHRHCHRCOOHI = 56320;
   static final int HHCCHHOHIRHIHRICHIHORCORCOOOOH = 57343;
   private static final int RIOCCICRRHIIICRIORRCCRIROHOCOI = 8000;
   protected static final ThreadLocal<SoftReference<byte[][]>> OIIRIRCIIIOOCRCIORCIORROIICHOR = new ThreadLocal<>();
   protected final byte[][] RHCCICIIHRIOCRHCICRROHOCROROIC;
   private OutputStream RHOCRHROHIRRHRRRRIHOIOHIRCOOOO;
   private byte[] CCRHRIHOIHCICOIROCROHCHCIOCROO;
   private final int IOOICIHIHCOROHHCRICICICOHROHHR;
   private int OOROICHRCHIOROHCIORROOHIICROHC;
   int ORIRRCHCRIHHCCOICCOCRORROICRRC = 0;

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(OutputStream var1) {
      this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO = var1;
      this.RHCCICIIHRIOCRHCICRROHOCROROIC = ICCHROOICCRCICOOIIHHCHHIROIHIO();
      byte[] var2 = this.RHCCICIIHRIOCRHCICRROHOCROROIC[0];
      if (var2 == null) {
         var2 = new byte[8000];
      } else {
         this.RHCCICIIHRIOCRHCICRROHOCROROIC[0] = null;
      }

      this.CCRHRIHOIHCICOIROCROHCHCIOCROO = var2;
      this.IOOICIHIHCOROHHCRICICICOHROHHR = this.CCRHRIHOIHCICOIROCROHCHCIOCROO.length - 4;
      this.OOROICHRCHIOROHCIORROOHIICROHC = 0;
   }

   private static byte[][] ICCHROOICCRCICOOIIHHCHHIROIHIO() {
      byte[][] var0 = (byte[][])null;
      SoftReference var1 = OIIRIRCIIIOOCRCIORCIORROIICHOR.get();
      if (var1 != null) {
         var0 = (byte[][])var1.get();
      }

      if (var0 == null) {
         var0 = new byte[1][];
         OIIRIRCIIIOOCRCIORCIORROIICHOR.set(new SoftReference<>(var0));
      }

      return var0;
   }

   @Override
   public Writer append(char var1) {
      this.write(var1);
      return this;
   }

   @Override
   public void close() {
      if (this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO != null) {
         if (this.OOROICHRCHIOROHCIORROOHIICROHC > 0) {
            this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO.write(this.CCRHRIHOIHCICOIROCROHCHCIOCROO, 0, this.OOROICHRCHIOROHCIORROOHIICROHC);
            this.OOROICHRCHIOROHCIORROOHIICROHC = 0;
         }

         OutputStream var1 = this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO;
         this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO = null;
         if (this.RHCCICIIHRIOCRHCICRROHOCROROIC != null) {
            byte[] var2 = this.CCRHRIHOIHCICOIROCROHCHCIOCROO;
            if (var2 != null) {
               this.CCRHRIHOIHCICOIROCROHCHCIOCROO = null;
               this.RHCCICIIHRIOCRHCICRROHOCROROIC[0] = var2;
            }
         }

         var1.close();
         int var3 = this.ORIRRCHCRIHHCCOICCOCRORROICRRC;
         this.ORIRRCHCRIHHCCOICCOCRORROICRRC = 0;
         if (var3 > 0) {
            this.CHOIICOIHHOCRRCOCRCICRHHIIOOOI(var3);
         }
      }
   }

   @Override
   public void flush() {
      if (this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO != null) {
         if (this.OOROICHRCHIOROHCIORROOHIICROHC > 0) {
            this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO.write(this.CCRHRIHOIHCICOIROCROHCHCIOCROO, 0, this.OOROICHRCHIOROHCIORROOHIICROHC);
            this.OOROICHRCHIOROHCIORROOHIICROHC = 0;
         }

         this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO.flush();
      }
   }

   @Override
   public void write(char[] var1) {
      this.write(var1, 0, var1.length);
   }

   @Override
   public void write(char[] var1, int var2, int var3) {
      if (var3 < 2) {
         if (var3 == 1) {
            this.write(var1[var2]);
         }
      } else {
         if (this.ORIRRCHCRIHHCCOICCOCRORROICRRC > 0) {
            char var4 = var1[var2++];
            var3--;
            this.write(this.OCHCOORCOOCHRROIOOCOCOHRRRICOO(var4));
         }

         int var11 = this.OOROICHRCHIOROHCIORROOHIICROHC;
         byte[] var5 = this.CCRHRIHOIHCICOIROCROHCHCIOCROO;
         int var6 = this.IOOICIHIHCOROHHCRICICICOHROHHR;
         var3 += var2;

         while (var2 < var3) {
            if (var11 >= var6) {
               this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO.write(var5, 0, var11);
               var11 = 0;
            }

            char var7;
            var7 = var1[var2++];
            label67:
            if (var7 < 128) {
               var5[var11++] = (byte)var7;
               int var8 = var3 - var2;
               int var9 = var6 - var11;
               if (var8 > var9) {
                  var8 = var9;
               }

               for (int var19 = var8 + var2; var2 < var19; var5[var11++] = (byte)var7) {
                  var7 = var1[var2++];
                  if (var7 >= 128) {
                     break label67;
                  }
               }
               continue;
            }

            if (var7 < 2048) {
               var5[var11++] = (byte)(192 | var7 >> 6);
               var5[var11++] = (byte)(128 | var7 & 63);
            } else if (var7 >= 55296 && var7 <= 57343) {
               if (var7 > 56319) {
                  this.OOROICHRCHIOROHCIORROOHIICROHC = var11;
                  this.CHOIICOIHHOCRRCOCRCICRHHIIOOOI(var7);
               }

               this.ORIRRCHCRIHHCCOICCOCRORROICRRC = var7;
               if (var2 >= var3) {
                  break;
               }

               var7 = this.OCHCOORCOOCHRROIOOCOCOHRRRICOO(var1[var2++]);
               if (var7 > 1114111) {
                  this.OOROICHRCHIOROHCIORROOHIICROHC = var11;
                  this.CHOIICOIHHOCRRCOCRCICRHHIIOOOI(var7);
               }

               var5[var11++] = (byte)(240 | var7 >> 18);
               var5[var11++] = (byte)(128 | var7 >> 12 & 63);
               var5[var11++] = (byte)(128 | var7 >> 6 & 63);
               var5[var11++] = (byte)(128 | var7 & 63);
            } else {
               var5[var11++] = (byte)(224 | var7 >> 12);
               var5[var11++] = (byte)(128 | var7 >> 6 & 63);
               var5[var11++] = (byte)(128 | var7 & 63);
            }
         }

         this.OOROICHRCHIOROHCIORROOHIICROHC = var11;
      }
   }

   @Override
   public void write(int var1) {
      if (this.ORIRRCHCRIHHCCOICCOCRORROICRRC > 0) {
         var1 = this.OCHCOORCOOCHRROIOOCOCOHRRRICOO(var1);
      } else if (var1 >= 55296 && var1 <= 57343) {
         if (var1 > 56319) {
            this.CHOIICOIHHOCRRCOCRCICRHHIIOOOI(var1);
         }

         this.ORIRRCHCRIHHCCOICCOCRORROICRRC = var1;
         return;
      }

      if (this.OOROICHRCHIOROHCIORROOHIICROHC >= this.IOOICIHIHCOROHHCRICICICOHROHHR) {
         this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO.write(this.CCRHRIHOIHCICOIROCROHCHCIOCROO, 0, this.OOROICHRCHIOROHCIORROOHIICROHC);
         this.OOROICHRCHIOROHCIORROOHIICROHC = 0;
      }

      if (var1 < 128) {
         this.CCRHRIHOIHCICOIROCROHCHCIOCROO[this.OOROICHRCHIOROHCIORROOHIICROHC++] = (byte)var1;
      } else {
         int var2 = this.OOROICHRCHIOROHCIORROOHIICROHC;
         if (var1 < 2048) {
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(192 | var1 >> 6);
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(128 | var1 & 63);
         } else if (var1 <= 65535) {
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(224 | var1 >> 12);
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(128 | var1 >> 6 & 63);
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(128 | var1 & 63);
         } else {
            if (var1 > 1114111) {
               this.CHOIICOIHHOCRRCOCRCICRHHIIOOOI(var1);
            }

            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(240 | var1 >> 18);
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(128 | var1 >> 12 & 63);
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(128 | var1 >> 6 & 63);
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO[var2++] = (byte)(128 | var1 & 63);
         }

         this.OOROICHRCHIOROHCIORROOHIICROHC = var2;
      }
   }

   @Override
   public void write(String var1) {
      this.write(var1, 0, var1.length());
   }

   @Override
   public void write(String var1, int var2, int var3) {
      if (var3 < 2) {
         if (var3 == 1) {
            this.write(var1.charAt(var2));
         }
      } else {
         if (this.ORIRRCHCRIHHCCOICCOCRORROICRRC > 0) {
            char var4 = var1.charAt(var2++);
            var3--;
            this.write(this.OCHCOORCOOCHRROIOOCOCOHRRRICOO(var4));
         }

         int var11 = this.OOROICHRCHIOROHCIORROOHIICROHC;
         byte[] var5 = this.CCRHRIHOIHCICOIROCROHCHCIOCROO;
         int var6 = this.IOOICIHIHCOROHHCRICICICOHROHHR;
         var3 += var2;

         while (var2 < var3) {
            if (var11 >= var6) {
               this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO.write(var5, 0, var11);
               var11 = 0;
            }

            char var7;
            var7 = var1.charAt(var2++);
            label67:
            if (var7 < 128) {
               var5[var11++] = (byte)var7;
               int var8 = var3 - var2;
               int var9 = var6 - var11;
               if (var8 > var9) {
                  var8 = var9;
               }

               for (int var19 = var8 + var2; var2 < var19; var5[var11++] = (byte)var7) {
                  var7 = var1.charAt(var2++);
                  if (var7 >= 128) {
                     break label67;
                  }
               }
               continue;
            }

            if (var7 < 2048) {
               var5[var11++] = (byte)(192 | var7 >> 6);
               var5[var11++] = (byte)(128 | var7 & 63);
            } else if (var7 >= 55296 && var7 <= 57343) {
               if (var7 > 56319) {
                  this.OOROICHRCHIOROHCIORROOHIICROHC = var11;
                  this.CHOIICOIHHOCRRCOCRCICRHHIIOOOI(var7);
               }

               this.ORIRRCHCRIHHCCOICCOCRORROICRRC = var7;
               if (var2 >= var3) {
                  break;
               }

               var7 = this.OCHCOORCOOCHRROIOOCOCOHRRRICOO(var1.charAt(var2++));
               if (var7 > 1114111) {
                  this.OOROICHRCHIOROHCIORROOHIICROHC = var11;
                  this.CHOIICOIHHOCRRCOCRCICRHHIIOOOI(var7);
               }

               var5[var11++] = (byte)(240 | var7 >> 18);
               var5[var11++] = (byte)(128 | var7 >> 12 & 63);
               var5[var11++] = (byte)(128 | var7 >> 6 & 63);
               var5[var11++] = (byte)(128 | var7 & 63);
            } else {
               var5[var11++] = (byte)(224 | var7 >> 12);
               var5[var11++] = (byte)(128 | var7 >> 6 & 63);
               var5[var11++] = (byte)(128 | var7 & 63);
            }
         }

         this.OOROICHRCHIOROHCIORROOHIICROHC = var11;
      }
   }

   private int OCHCOORCOOCHRROIOOCOCOHRRRICOO(int var1) {
      int var2 = this.ORIRRCHCRIHHCCOICCOCRORROICRRC;
      this.ORIRRCHCRIHHCCOICCOCRORROICRRC = 0;
      if (var1 >= 56320 && var1 <= 57343) {
         return 65536 + (var2 - 55296 << 10) + (var1 - 56320);
      } else {
         throw new IOException(
            "Broken surrogate pair: first char 0x" + Integer.toHexString(var2) + ", second 0x" + Integer.toHexString(var1) + "; illegal combination"
         );
      }
   }

   private void CHOIICOIHHOCRRCOCRCICRHHIIOOOI(int var1) {
      if (var1 > 1114111) {
         throw new IOException("Illegal character point (0x" + Integer.toHexString(var1) + ") to output; max is 0x10FFFF as per RFC 4627");
      } else if (var1 >= 55296) {
         if (var1 <= 56319) {
            throw new IOException("Unmatched first part of surrogate pair (0x" + Integer.toHexString(var1) + ")");
         } else {
            throw new IOException("Unmatched second part of surrogate pair (0x" + Integer.toHexString(var1) + ")");
         }
      } else {
         throw new IOException("Illegal character point (0x" + Integer.toHexString(var1) + ") to output");
      }
   }
}
