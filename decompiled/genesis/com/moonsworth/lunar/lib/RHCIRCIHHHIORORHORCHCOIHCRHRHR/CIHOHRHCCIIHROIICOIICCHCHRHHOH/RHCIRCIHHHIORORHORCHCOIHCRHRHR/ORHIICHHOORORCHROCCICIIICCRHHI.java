package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.ref.SoftReference;

public final class ORHIICHHOORORCHROCCICIIICCRHHI extends Reader {
   private static final int IHCHOHORHHCRCOIHCCHIORCCIOHRIO = 8000;
   protected static final ThreadLocal<SoftReference<byte[][]>> RHICRIRRHICIHRCRIHHIRCHRIOCIHR = new ThreadLocal<>();
   protected final byte[][] HRHOIROROCROCRCRHIIHCOHRCIRCOC;
   private InputStream IIRCCCOICROHHRCRIIHOOCCHIRHOOH;
   private final boolean OOROORCCHCCCRCOIHIROIHHHOIHCII;
   protected byte[] CRROIORROOIIHRROIRCRIHHRIHIROR;
   protected int CIHIROHHOICCRRRIIROHCICHRHHHOO;
   protected int CHHIOCOHIIHOOICHIHOHRIRCHIIIIH;
   protected int ORIRRCHCRIHHCCOICCOCRORROICRRC = -1;
   int ORCIOROHHOOOHORRCIOCRCIHHOIORC = 0;
   int IRCHICIHCCHRCOHHHIRRRRHCRIRCHI = 0;
   private char[] IHIROHROIOIIIHCHIROOHRIHORCCOC = null;

   public ORHIICHHOORORCHROCCICIIICCRHHI(InputStream var1, boolean var2) {
      super(var1 == null ? new Object() : var1);
      this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH = var1;
      this.HRHOIROROCROCRCRHIIHCOHRCIRCOC = ICCHROOICCRCICOOIIHHCHHIROIHIO();
      byte[] var3 = this.HRHOIROROCROCRCRHIIHCOHRCIRCOC[0];
      if (var3 == null) {
         var3 = new byte[8000];
      } else {
         this.HRHOIROROCROCRCRHIIHCOHRCIRCOC[0] = null;
      }

      this.CRROIORROOIIHRROIRCRIHHRIHIROR = var3;
      this.CIHIROHHOICCRRRIIROHCICHRHHHOO = 0;
      this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH = 0;
      this.OOROORCCHCCCRCOIHIROIHHHOIHCII = var2;
   }

   public ORHIICHHOORORCHROCCICIIICCRHHI(byte[] var1, int var2, int var3, boolean var4) {
      super(new Object());
      this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH = null;
      this.CRROIORROOIIHRROIRCRIHHRIHIROR = var1;
      this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var2;
      this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH = var2 + var3;
      this.OOROORCCHCCCRCOIHIROIHHHOIHCII = var4;
      this.HRHOIROROCROCRCRHIIHCOHRCIRCOC = (byte[][])null;
   }

   private static byte[][] ICCHROOICCRCICOOIIHHCHHIROIHIO() {
      byte[][] var0 = (byte[][])null;
      SoftReference var1 = RHICRIRRHICIHRCRIHHIRCHRIOCIHR.get();
      if (var1 != null) {
         var0 = (byte[][])var1.get();
      }

      if (var0 == null) {
         var0 = new byte[1][];
         RHICRIRRHICIHRCRIHHIRCHRIOCIHR.set(new SoftReference<>(var0));
      }

      return var0;
   }

   protected final boolean IHRRCOIHHRIHICIIHROCIIHRIOOOCR() {
      return this.HRHOIROROCROCRCRHIIHCOHRCIRCOC != null;
   }

   @Override
   public void close() {
      InputStream var1 = this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH;
      if (var1 != null) {
         this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH = null;
         if (this.OOROORCCHCCCRCOIHIROIHHHOIHCII) {
            var1.close();
         }
      }

      this.RIRCIICRCORIOOIHCRHCRRCIOOICRR();
   }

   @Override
   public int read() {
      if (this.IHIROHROIOIIIHCHIROOHRIHORCCOC == null) {
         this.IHIROHROIOIIIHCHIROOHRIHORCCOC = new char[1];
      }

      return this.read(this.IHIROHROIOIIIHCHIROOHRIHORCCOC, 0, 1) < 1 ? -1 : this.IHIROHROIOIIIHCHIROOHRIHORCCOC[0];
   }

   @Override
   public int read(char[] var1) {
      return this.read(var1, 0, var1.length);
   }

   @Override
   public int read(char[] var1, int var2, int var3) {
      if (this.CRROIORROOIIHRROIRCRIHHRIHIROR == null) {
         return -1;
      } else {
         var3 += var2;
         int var4 = var2;
         if (this.ORIRRCHCRIHHCCOICCOCRORROICRRC >= 0) {
            var4 = var2 + 1;
            var1[var2] = (char)this.ORIRRCHCRIHHCCOICCOCRORROICRRC;
            this.ORIRRCHCRIHHCCOICCOCRORROICRRC = -1;
            if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO >= this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
               this.ORCIOROHHOOOHORRCIOCRCIHHOIORC++;
               return 1;
            }
         } else {
            int var5 = this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH - this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
            if (var5 < 4
               && (var5 < 1 || this.CRROIORROOIIHRROIRCRIHHRIHIROR[this.CIHIROHHOICCRRRIIROHCICHRHHHOO] < 0)
               && !this.ICOIHIIHCHOCRHIRHROCICHOROHHOH(var5)) {
               return -1;
            }
         }

         byte[] var13 = this.CRROIORROOIIHRROIRCRIHHRIHIROR;
         int var6 = this.CIHIROHHOICCRRRIIROHCICHRHHHOO;
         int var7 = this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH;

         while (var4 < var3) {
            byte var8;
            var8 = var13[var6++];
            label80:
            if (var8 >= 0) {
               var1[var4++] = (char)var8;
               int var9 = var3 - var4;
               int var10 = var7 - var6;

               for (int var11 = var6 + (var10 < var9 ? var10 : var9); var6 < var11; var1[var4++] = (char)var8) {
                  var8 = var13[var6++];
                  if (var8 < 0) {
                     break label80;
                  }
               }
               break;
            }

            byte var18;
            if ((var8 & 224) == 192) {
               var8 &= 31;
               var18 = 1;
            } else if ((var8 & 240) == 224) {
               var8 &= 15;
               var18 = 2;
            } else if ((var8 & 248) == 240) {
               var8 &= 15;
               var18 = 3;
            } else {
               this.IHHRCHCHIHOHRCHICRICRRIHHICOII(var8 & 0xFF, var4 - var2);
               var18 = 1;
            }

            if (var7 - var6 < var18) {
               var6--;
               break;
            }

            byte var19 = var13[var6++];
            if ((var19 & 192) != 128) {
               this.OORIRROCORORHCOOOOIRHHCHOHHICI(var19 & 255, var4 - var2);
            }

            var8 = var8 << 6 | var19 & 63;
            if (var18 > 1) {
               var19 = var13[var6++];
               if ((var19 & 192) != 128) {
                  this.OORIRROCORORHCOOOOIRHHCHOHHICI(var19 & 255, var4 - var2);
               }

               var8 = var8 << 6 | var19 & 63;
               if (var18 > 2) {
                  var19 = var13[var6++];
                  if ((var19 & 192) != 128) {
                     this.OORIRROCORORHCOOOOIRHHCHOHHICI(var19 & 255, var4 - var2);
                  }

                  var8 = var8 << 6 | var19 & 63;
                  var8 -= 65536;
                  var1[var4++] = (char)(55296 + (var8 >> 10));
                  var8 = 56320 | var8 & 1023;
                  if (var4 >= var3) {
                     this.ORIRRCHCRIHHCCOICCOCRORROICRRC = var8;
                     break;
                  }
               }
            }

            var1[var4++] = (char)var8;
            if (var6 >= var7) {
               break;
            }
         }

         this.CIHIROHHOICCRRRIIROHCICHRHHHOO = var6;
         int var17 = var4 - var2;
         this.ORCIOROHHOOOHORRCIOCRCIHHOIORC += var17;
         return var17;
      }
   }

   protected final InputStream CHRRRIHRCIRROIHHHIIHCROOHRROIC() {
      return this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH;
   }

   protected final int RHRRRORRRHHHCOCOORHOHRHCIOIRCR() {
      this.CIHIROHHOICCRRRIIROHCICHRHHHOO = 0;
      this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH = 0;
      if (this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH != null) {
         int var1 = this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH.read(this.CRROIORROOIIHRROIRCRIHHRIHIROR, 0, this.CRROIORROOIIHRROIRCRIHHRIHIROR.length);
         if (var1 > 0) {
            this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH = var1;
         }

         return var1;
      } else {
         return -1;
      }
   }

   protected final int OHHRRIOHIROIHCHHCOCCOHCIOCHROC(int var1) {
      if (this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH != null) {
         int var2 = this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH.read(this.CRROIORROOIIHRROIRCRIHHRIHIROR, var1, this.CRROIORROOIIHRROIRCRIHHRIHIROR.length - var1);
         if (var2 > 0) {
            this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH += var2;
         }

         return var2;
      } else {
         return -1;
      }
   }

   public final void RIRCIICRCORIOOIHCRHCRRCIOOICRR() {
      if (this.HRHOIROROCROCRCRHIIHCOHRCIRCOC != null) {
         byte[] var1 = this.CRROIORROOIIHRROIRCRIHHRIHIROR;
         if (var1 != null) {
            this.CRROIORROOIIHRROIRCRIHHRIHIROR = null;
            this.HRHOIROROCROCRCRHIIHCOHRCIRCOC[0] = var1;
         }
      }
   }

   private void IHHRCHCHIHOHRCHICRICRRIHHICOII(int var1, int var2) {
      int var3 = this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI + this.CIHIROHHOICCRRRIIROHCICHRHHHOO - 1;
      int var4 = this.ORCIOROHHOOOHORRCIOCRCIHHOIORC + var2 + 1;
      throw new CharConversionException("Invalid UTF-8 start byte 0x" + Integer.toHexString(var1) + " (at char #" + var4 + ", byte #" + var3 + ")");
   }

   private void OORIRROCORORHCOOOOIRHHCHOHHICI(int var1, int var2) {
      int var3 = this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI + this.CIHIROHHOICCRRRIIROHCICHRHHHOO - 1;
      int var4 = this.ORCIOROHHOOOHORRCIOCRCIHHOIORC + var2;
      throw new CharConversionException("Invalid UTF-8 middle byte 0x" + Integer.toHexString(var1) + " (at char #" + var4 + ", byte #" + var3 + ")");
   }

   private void RIIRCHROICOICIIOHCRRRIRRROCORI(int var1, int var2) {
      int var3 = this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI + var1;
      int var4 = this.ORCIOROHHOOOHORRCIOCRCIHHOIORC;
      throw new CharConversionException(
         "Unexpected EOF in the middle of a multi-byte char: got " + var1 + ", needed " + var2 + ", at char #" + var4 + ", byte #" + var3 + ")"
      );
   }

   private boolean ICOIHIIHCHOCRHIRHROCICHOROHHOH(int var1) {
      this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI = this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI + (this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH - var1);
      if (var1 > 0) {
         if (this.CIHIROHHOICCRRRIIROHCICHRHHHOO > 0) {
            if (!this.IHRRCOIHHRIHICIIHROCIIHRIOOOCR() && this.IIRCCCOICROHHRCRIIHOOCCHIRHOOH == null) {
               throw new IOException(String.format("End-of-input after first %d byte(s) of a UTF-8 character: needed at least one more", var1));
            }

            for (int var2 = 0; var2 < var1; var2++) {
               this.CRROIORROOIIHRROIRCRIHHRIHIROR[var2] = this.CRROIORROOIIHRROIRCRIHHRIHIROR[this.CIHIROHHOICCRRRIIROHCICHRHHHOO + var2];
            }

            this.CIHIROHHOICCRRRIIROHCICHRHHHOO = 0;
            this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH = var1;
         }
      } else {
         int var5 = this.RHRRRORRRHHHCOCOORHOHRHCIOIRCR();
         if (var5 < 1) {
            this.RIRCIICRCORIOOIHCRHCRRCIOOICRR();
            if (var5 < 0) {
               return false;
            }

            this.OHRRRRIROHCORIRRRCHCICROCHCHRO();
         }
      }

      byte var6 = this.CRROIORROOIIHRROIRCRIHHRIHIROR[this.CIHIROHHOICCRRRIIROHCICHRHHHOO];
      if (var6 >= 0) {
         return true;
      } else {
         byte var3;
         if ((var6 & 224) == 192) {
            var3 = 2;
         } else if ((var6 & 240) == 224) {
            var3 = 3;
         } else {
            if ((var6 & 248) != 240) {
               return true;
            }

            var3 = 4;
         }

         while (this.CIHIROHHOICCRRRIIROHCICHRHHHOO + var3 > this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH) {
            int var4 = this.OHHRRIOHIROIHCHHCOCCOHCIOCHROC(this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH);
            if (var4 < 1) {
               if (var4 < 0) {
                  this.RIRCIICRCORIOOIHCRHCRRCIOOICRR();
                  this.RIIRCHROICOICIIOHCRRRIRRROCORI(this.CHHIOCOHIIHOOICHIHOHRIRCHIIIIH, var3);
               }

               this.OHRRRRIROHCORIRRRCHCICROCHCHRO();
            }
         }

         return true;
      }
   }

   protected void RORCHCRHRCIRHCHROIRCOCCICRHOIR(char[] var1, int var2, int var3) {
      throw new ArrayIndexOutOfBoundsException("read(buf," + var2 + "," + var3 + "), cbuf[" + var1.length + "]");
   }

   protected void OHRRRRIROHCORIRRRCHCICROCHCHRO() {
      throw new IOException("Strange I/O stream, returned 0 bytes on read");
   }
}
