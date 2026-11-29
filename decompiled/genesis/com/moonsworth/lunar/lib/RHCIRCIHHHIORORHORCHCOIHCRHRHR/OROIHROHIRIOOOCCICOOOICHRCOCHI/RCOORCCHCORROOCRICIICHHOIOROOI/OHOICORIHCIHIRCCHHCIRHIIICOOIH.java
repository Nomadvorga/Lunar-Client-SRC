package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

public final class OHOICORIHCIHIRCCHHCIRHIIICOOIH extends Writer {
   static final int ORCHHOCCOHOCHOCHCOIRROHCIOHIRC = 55296;
   static final int CHCHCHOICCHCRIIIHCRCHRHIRCOIHO = 56319;
   static final int IROCCCORIHHIRHOCRIRHHHOCRHRRCH = 56320;
   static final int OOCOCIIRRCIHORIROOHCRICOOORHIR = 57343;
   private final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR IIOIRRHIIRRICOOHHHRRCOORRICCIR;
   private OutputStream RHOCRHROHIRRHRRRRIHOIOHIRCOOOO;
   private byte[] CCRHRIHOIHCICOIROCROHCHCIOCROO;
   private final int OCHOIHIRCOCIHRCCOCCHHOCHRCCIHH;
   private int OOROICHRCHIOROHCIORROOHIICROHC;
   private int ORIRRCHCRIHHCCOICCOCRORROICRRC;

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, OutputStream var2) {
      this.IIOIRRHIIRRICOOHHHRRCOORRICCIR = var1;
      this.RHOCRHROHIRRHRRRRIHOIOHIRCOOOO = var2;
      this.CCRHRIHOIHCICOIROCROHCHCIOCROO = var1.HCOOIHOHIIHCOOIRRIRCHCHIORRICO();
      this.OCHOIHIRCOCIHRCCOCCHHOCHRCCIHH = this.CCRHRIHOIHCICOIROCROHCHCIOCROO.length - 4;
      this.OOROICHRCHIOROHCIORROOHIICROHC = 0;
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
         byte[] var2 = this.CCRHRIHOIHCICOIROCROHCHCIOCROO;
         if (var2 != null) {
            this.CCRHRIHOIHCICOIROCROHCHCIOCROO = null;
            this.IIOIRRHIIRRICOOHHHRRCOORRICCIR.CHRCHOIOIOIHHCCHHRIOOIORHOHIHO(var2);
         }

         var1.close();
         int var3 = this.ORIRRCHCRIHHCCOICCOCRORROICRRC;
         this.ORIRRCHCRIHHCCOICCOCRORROICRRC = 0;
         if (var3 > 0) {
            HORHCIRHHHCOHIHHHOHCICOCCOCHOH(var3);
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
         int var6 = this.OCHOIHIRCOCIHRCCOCCHHOCHRCCIHH;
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
                  HORHCIRHHHCOHIHHHOHCICOCCOCHOH(var7);
               }

               this.ORIRRCHCRIHHCCOICCOCRORROICRRC = var7;
               if (var2 >= var3) {
                  break;
               }

               var7 = this.OCHCOORCOOCHRROIOOCOCOHRRRICOO(var1[var2++]);
               if (var7 > 1114111) {
                  this.OOROICHRCHIOROHCIORROOHIICROHC = var11;
                  HORHCIRHHHCOHIHHHOHCICOCCOCHOH(var7);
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
            HORHCIRHHHCOHIHHHOHCICOCCOCHOH(var1);
         }

         this.ORIRRCHCRIHHCCOICCOCRORROICRRC = var1;
         return;
      }

      if (this.OOROICHRCHIOROHCIORROOHIICROHC >= this.OCHOIHIRCOCIHRCCOCCHHOCHRCCIHH) {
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
               HORHCIRHHHCOHIHHHOHCICOCCOCHOH(var1);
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
         int var6 = this.OCHOIHIRCOCIHRCCOCCHHOCHRCCIHH;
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
                  HORHCIRHHHCOHIHHHOHCICOCCOCHOH(var7);
               }

               this.ORIRRCHCRIHHCCOICCOCRORROICRRC = var7;
               if (var2 >= var3) {
                  break;
               }

               var7 = this.OCHCOORCOOCHRROIOOCOCOHRRRICOO(var1.charAt(var2++));
               if (var7 > 1114111) {
                  this.OOROICHRCHIOROHCIORROOHIICROHC = var11;
                  HORHCIRHHHCOHIHHHOHCICOCCOCHOH(var7);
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

   protected int OCHCOORCOOCHRROIOOCOCOHRRRICOO(int var1) {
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

   protected static void HORHCIRHHHCOHIHHHOHCICOCCOCHOH(int var0) {
      throw new IOException(HCHHOCRRCIRRRICHCHHCHRHIOHICHH(var0));
   }

   protected static String HCHHOCRRCIRRRICHCHHCHRHIOHICHH(int var0) {
      if (var0 > 1114111) {
         return "Illegal character point (0x" + Integer.toHexString(var0) + ") to output; max is 0x10FFFF as per RFC 4627";
      } else if (var0 >= 55296) {
         return var0 <= 56319
            ? "Unmatched first part of surrogate pair (0x" + Integer.toHexString(var0) + ")"
            : "Unmatched second part of surrogate pair (0x" + Integer.toHexString(var0) + ")";
      } else {
         return "Illegal character point (0x" + Integer.toHexString(var0) + ") to output";
      }
   }
}
