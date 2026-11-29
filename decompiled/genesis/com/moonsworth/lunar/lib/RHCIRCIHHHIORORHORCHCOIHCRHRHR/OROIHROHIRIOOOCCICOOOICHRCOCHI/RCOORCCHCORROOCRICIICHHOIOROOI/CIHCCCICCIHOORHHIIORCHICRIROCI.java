package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

public class CIHCCCICCIHOORHHIIORCHICRIROCI extends Reader {
   protected static final int ROIOIIIHHRRHRHCHOIOICORHCHRCRR = 1114111;
   protected static final char RCIHHICCIIHHROHCRCIRRIHRIOICCI = '\u0000';
   protected final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR HIIOOOIOOCICOHHCOOORCCORROOCHO;
   protected InputStream HRRRRROHICHOOHHCHIOROCRCRIIIRI;
   protected byte[] OIHROCOORHHRICOOICOCRICRRHOICH;
   protected int HOHHIOCRROHCIHRICHHRHICORRORCC;
   protected int CIOHCIIOIOIOOHIHROCCCHCRRIOCRH;
   protected final boolean IOHRRCOHRCCCHROCIOCRHRCROHROCH;
   protected char HIRIRRROHCOIRIRHCCRCRCIHOHOHIO = 0;
   protected int ORCIOROHHOOOHORRCIOCRCIHHOIORC;
   protected int IRCHICIHCCHRCOHHHIRRRRHCRIRCHI;
   protected final boolean OCICHCIHROOHCRORIIRCCHCCIORHRH;
   protected char[] HHHIHHIRIHOROOHRIOHHCRROIOICCC;

   public CIHCCCICCIHOORHHIIORCHICRIROCI(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, InputStream var2, byte[] var3, int var4, int var5, boolean var6) {
      this.HIIOOOIOOCICOHHCOOORCCORROOCHO = var1;
      this.HRRRRROHICHOOHHCHIOROCRCRIIIRI = var2;
      this.OIHROCOORHHRICOOICOCRICRRHOICH = var3;
      this.HOHHIOCRROHCIHRICHHRHICORRORCC = var4;
      this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH = var5;
      this.IOHRRCOHRCCCHROCIOCRHRCROHROCH = var6;
      this.OCICHCIHROOHCRORIIRCCHCCIORHRH = var2 != null;
   }

   @Override
   public void close() {
      InputStream var1 = this.HRRRRROHICHOOHHCHIOROCRCRIIIRI;
      if (var1 != null) {
         this.HRRRRROHICHOOHHCHIOROCRCRIIIRI = null;
         this.ICRCHCROCRIRIHOHIIOCCHOIRHORHC();
         var1.close();
      }
   }

   @Override
   public int read() {
      if (this.HHHIHHIRIHOROOHRIOHHCRROIOICCC == null) {
         this.HHHIHHIRIHOROOHRIOHHCRROIOICCC = new char[1];
      }

      return this.read(this.HHHIHHIRIHOROOHRIOHHCRROIOICCC, 0, 1) < 1 ? -1 : this.HHHIHHIRIHOROOHRIOHHCRROIOICCC[0];
   }

   @Override
   public int read(char[] var1, int var2, int var3) {
      if (this.OIHROCOORHHRICOOICOCRICRRHOICH == null) {
         return -1;
      } else if (var3 < 1) {
         return var3;
      } else {
         if (var2 < 0 || var2 + var3 > var1.length) {
            this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1, var2, var3);
         }

         int var4 = var2;
         int var5 = var3 + var2;
         if (this.HIRIRRROHCOIRIRHCCRCRCIHOHOHIO != 0) {
            var4 = var2 + 1;
            var1[var2] = this.HIRIRRROHCOIRIRHCCRCRCIHOHOHIO;
            this.HIRIRRROHCOIRIRHCCRCRCIHOHOHIO = 0;
         } else {
            int var6 = this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH - this.HOHHIOCRROHCIHRICHHRHICORRORCC;
            if (var6 < 4 && !this.ICOIHIIHCHOCRHIRHROCICHOROHHOH(var6)) {
               if (var6 == 0) {
                  return -1;
               }

               this.RIIRCHROICOICIIOHCRRRIRRROCORI(this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH - this.HOHHIOCRROHCIHRICHHRHICORRORCC, 4);
            }
         }

         int var11 = this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH - 4;

         while (var4 < var5 && this.HOHHIOCRROHCIHRICHHRHICORRORCC <= var11) {
            int var7 = this.HOHHIOCRROHCIHRICHHRHICORRORCC;
            int var8;
            int var9;
            if (this.IOHRRCOHRCCCHROCIOCRHRCROHROCH) {
               var8 = this.OIHROCOORHHRICOOICOCRICRRHOICH[var7] << 8 | this.OIHROCOORHHRICOOICOCRICRRHOICH[var7 + 1] & 255;
               var9 = (this.OIHROCOORHHRICOOICOCRICRRHOICH[var7 + 2] & 255) << 8 | this.OIHROCOORHHRICOOICOCRICRRHOICH[var7 + 3] & 255;
            } else {
               var9 = this.OIHROCOORHHRICOOICOCRICRRHOICH[var7] & 255 | (this.OIHROCOORHHRICOOICOCRICRRHOICH[var7 + 1] & 255) << 8;
               var8 = this.OIHROCOORHHRICOOICOCRICRRHOICH[var7 + 2] & 255 | this.OIHROCOORHHRICOOICOCRICRRHOICH[var7 + 3] << 8;
            }

            this.HOHHIOCRROHCIHRICHHRHICORRORCC += 4;
            if (var8 != 0) {
               var8 &= 65535;
               int var10 = var8 - 1 << 16 | var9;
               if (var8 > 16) {
                  this.ORHIICHHOORORCHROCCICIIICCRHHI(var10, var4 - var2, String.format(" (above 0x%08x)", 1114111));
               }

               var1[var4++] = (char)(55296 + (var10 >> 10));
               var9 = 56320 | var10 & 1023;
               if (var4 >= var5) {
                  this.HIRIRRROHCOIRIRHCCRCRCIHOHOHIO = (char)var10;
                  break;
               }
            }

            var1[var4++] = (char)var9;
         }

         int var12 = var4 - var2;
         this.ORCIOROHHOOOHORRCIOCRCIHHOIORC += var12;
         return var12;
      }
   }

   private void RIIRCHROICOICIIOHCRRRIRRROCORI(int var1, int var2) {
      int var3 = this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI + var1;
      int var4 = this.ORCIOROHHOOOHORRCIOCRCIHHOIORC;
      throw new CharConversionException(
         "Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + var1 + ", needed " + var2 + ", at char #" + var4 + ", byte #" + var3 + ")"
      );
   }

   private void ORHIICHHOORORCHROCCICIIICCRHHI(int var1, int var2, String var3) {
      int var4 = this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI + this.HOHHIOCRROHCIHRICHHRHICORRORCC - 1;
      int var5 = this.ORCIOROHHOOOHORRCIOCRCIHHOIORC + var2;
      throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(var1) + var3 + " at char #" + var5 + ", byte #" + var4 + ")");
   }

   private boolean ICOIHIIHCHOCRHIRHROCICHOROHHOH(int var1) {
      if (this.HRRRRROHICHOOHHCHIOROCRCRIIIRI != null && this.OIHROCOORHHRICOOICOCRICRRHOICH != null) {
         this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI = this.IRCHICIHCCHRCOHHHIRRRRHCRIRCHI + (this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH - var1);
         if (var1 > 0) {
            if (this.HOHHIOCRROHCIHRICHHRHICORRORCC > 0) {
               System.arraycopy(this.OIHROCOORHHRICOOICOCRICRRHOICH, this.HOHHIOCRROHCIHRICHHRHICORRORCC, this.OIHROCOORHHRICOOICOCRICRRHOICH, 0, var1);
               this.HOHHIOCRROHCIHRICHHRHICORRORCC = 0;
            }

            this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH = var1;
         } else {
            this.HOHHIOCRROHCIHRICHHRHICORRORCC = 0;
            int var2 = this.HRRRRROHICHOOHHCHIOROCRCRIIIRI.read(this.OIHROCOORHHRICOOICOCRICRRHOICH);
            if (var2 < 1) {
               this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH = 0;
               if (var2 < 0) {
                  if (this.OCICHCIHROOHCRORIIRCCHCCIORHRH) {
                     this.ICRCHCROCRIRIHOHIIOCCHOIRHORHC();
                  }

                  return false;
               }

               this.OHRRRRIROHCORIRRRCHCICROCHCHRO();
            }

            this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH = var2;
         }

         while (this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH < 4) {
            int var3 = this.HRRRRROHICHOOHHCHIOROCRCRIIIRI
               .read(
                  this.OIHROCOORHHRICOOICOCRICRRHOICH,
                  this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH,
                  this.OIHROCOORHHRICOOICOCRICRRHOICH.length - this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH
               );
            if (var3 < 1) {
               if (var3 < 0) {
                  if (this.OCICHCIHROOHCRORIIRCCHCCIORHRH) {
                     this.ICRCHCROCRIRIHOHIIOCCHOIRHORHC();
                  }

                  this.RIIRCHROICOICIIOHCRRRIRRROCORI(this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH, 4);
               }

               this.OHRRRRIROHCORIRRRCHCICROCHCHRO();
            }

            this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH += var3;
         }

         return true;
      } else {
         return false;
      }
   }

   private void ICRCHCROCRIRIHOHIIOCCHOIRHORHC() {
      byte[] var1 = this.OIHROCOORHHRICOOICOCRICRRHOICH;
      if (var1 != null) {
         this.OIHROCOORHHRICOOICOCRICRRHOICH = null;
         if (this.HIIOOOIOOCICOHHCOOORCCORROOCHO != null) {
            this.HIIOOOIOOCICOHHCOOORCCORROOCHO.IOIRHRCORCORHCHIIIOOCHIRICCCRC(var1);
         }
      }
   }

   private void RORCHCRHRCIRHCHROIRCOCCICRHOIR(char[] var1, int var2, int var3) {
      throw new ArrayIndexOutOfBoundsException(String.format("read(buf,%d,%d), cbuf[%d]", var2, var3, var1.length));
   }

   private void OHRRRRIROHCORIRRRCHCICROCHCHRO() {
      throw new IOException("Strange I/O stream, returned 0 bytes on read");
   }
}
