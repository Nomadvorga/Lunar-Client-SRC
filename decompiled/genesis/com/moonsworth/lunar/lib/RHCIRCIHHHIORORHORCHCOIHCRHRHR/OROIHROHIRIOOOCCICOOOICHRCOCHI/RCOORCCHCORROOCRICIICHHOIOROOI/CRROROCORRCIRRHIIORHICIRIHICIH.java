package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.IOException;
import java.util.Arrays;

public final class CRROROCORRCIRRHIIORHICIRIHICIH {
   private static final char[] OIHHICCRRRIIOIRIROCOIRORORIHCO = ORHIICHHOORORCHROCCICIIICCRHHI.IRRCHIHIHHICOCHHRRIHHIIHCCRRRH(true);
   private static final byte[] CRCIIOOCRCIIRIICHCIIHROCRCRCII = ORHIICHHOORORCHROCCICIIICCRHHI.CROIOCROORICCRHCIOCIICIRCRHIOI(true);
   private static final int RHRIROHRRHOCORCHOIORORHHRHCOHH = 55296;
   private static final int CRCCORIOCIIHRROIIOCCIIHHCCIHIC = 56319;
   private static final int ORRHCCIHROCRHHOHHOCICCRIIHCHHI = 56320;
   private static final int CCHOIOCICCHCCOCHIHOHIRIOOHIOOH = 57343;
   static final int CHROHCCRCOOCHIOIIIRCHIOHOOICIO = 16;
   static final int IIIIOROICHCRCHOCIHIOICOHRCRORH = 32000;
   static final int COOCHOOHOOOORHRRRCHCIRHIIOCHIC = 24;
   static final int RIHCCCHIRCCORHRHIOICHHIHHICCOR = 32000;
   private static final CRROROCORRCIRRHIIORHICIRIHICIH CHOCOOICRHIHRRIIRIRHOHIRCHHRIC = new CRROROCORRCIRRHIIORHICIRIHICIH();

   public static CRROROCORRCIRRHIIORHICIRIHICIH CIHRHIIRHRCIHHORRCCHCRRCHCCHIC() {
      return CHOCOOICRHIHRRIIRIRHOHIRCHHRIC;
   }

   public char[] OHRORHRIHIIHOCCOHHIOORIIRCOOCH(String var1) {
      int var2 = var1.length();
      char[] var3 = new char[COIHRHRCRRCHROOHHIHCIRROIHORRI(var2)];
      int[] var4 = ORHIICHHOORORCHROCCICIIICCRHHI.IIIHCCROICCIIRHCCCRRIHOOOROHRI();
      int var5 = var4.length;
      int var6 = 0;
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI var7 = null;
      int var8 = 0;
      char[] var9 = null;

      while (var6 < var2) {
         char var10 = var1.charAt(var6);
         if (var10 < var5 && var4[var10] != 0) {
            if (var9 == null) {
               var9 = this.CCIRRIRCOCRHCHRHRCRCIOIIRHOHIC();
            }

            var10 = var1.charAt(var6++);
            int var11 = var4[var10];
            int var12 = var11 < 0 ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var9) : this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11, var9);
            if (var8 + var12 > var3.length) {
               int var13 = var3.length - var8;
               if (var13 > 0) {
                  System.arraycopy(var9, 0, var3, var8, var13);
               }

               if (var7 == null) {
                  var7 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI.CRROROCORRCIRRHIIORHICIRIHICIH(
                     var3
                  );
               }

               try {
                  var3 = var7.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
               } catch (IOException var16) {
                  throw new IllegalStateException(var16);
               }

               int var14 = var12 - var13;
               System.arraycopy(var9, var13, var3, 0, var14);
               var8 = var14;
            } else {
               System.arraycopy(var9, 0, var3, var8, var12);
               var8 += var12;
            }
         } else {
            if (var8 >= var3.length) {
               if (var7 == null) {
                  var7 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI.CRROROCORRCIRRHIIORHICIRIHICIH(
                     var3
                  );
               }

               try {
                  var3 = var7.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
               } catch (IOException var17) {
                  throw new IllegalStateException(var17);
               }

               var8 = 0;
            }

            var3[var8++] = var10;
            if (++var6 >= var2) {
               break;
            }
         }
      }

      if (var7 == null) {
         return Arrays.copyOfRange(var3, 0, var8);
      } else {
         var7.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var8);

         try {
            return var7.RRRHCCRHRIROOCCIIHIHOIOOHIIRRO();
         } catch (IOException var15) {
            throw new IllegalStateException(var15);
         }
      }
   }

   public char[] IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(CharSequence var1) {
      if (var1 instanceof String) {
         return this.OHRORHRIHIIHOCCOHHIOORIIRCOOCH((String)var1);
      } else {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI var2 = null;
         int var3 = var1.length();
         char[] var4 = new char[COIHRHRCRRCHROOHHIHCIRROIHORRI(var3)];
         int[] var5 = ORHIICHHOORORCHROCCICIIICCRHHI.IIIHCCROICCIIRHCCCRRIHOOOROHRI();
         int var6 = var5.length;
         int var7 = 0;
         int var8 = 0;
         char[] var9 = null;

         while (var7 < var3) {
            char var10 = var1.charAt(var7);
            if (var10 < var6 && var5[var10] != 0) {
               if (var9 == null) {
                  var9 = this.CCIRRIRCOCRHCHRHRCRCIOIIRHOHIC();
               }

               var10 = var1.charAt(var7++);
               int var11 = var5[var10];
               int var12 = var11 < 0 ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var9) : this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11, var9);
               if (var8 + var12 > var4.length) {
                  int var13 = var4.length - var8;
                  if (var13 > 0) {
                     System.arraycopy(var9, 0, var4, var8, var13);
                  }

                  if (var2 == null) {
                     var2 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI.CRROROCORRCIRRHIIORHICIRIHICIH(
                        var4
                     );
                  }

                  try {
                     var4 = var2.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                  } catch (IOException var16) {
                     throw new IllegalStateException(var16);
                  }

                  int var14 = var12 - var13;
                  System.arraycopy(var9, var13, var4, 0, var14);
                  var8 = var14;
               } else {
                  System.arraycopy(var9, 0, var4, var8, var12);
                  var8 += var12;
               }
            } else {
               if (var8 >= var4.length) {
                  if (var2 == null) {
                     var2 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI.CRROROCORRCIRRHIIORHICIRIHICIH(
                        var4
                     );
                  }

                  try {
                     var4 = var2.HCOIRHCRHIICHOIOHCCIROIRRICOIO();
                  } catch (IOException var17) {
                     throw new IllegalStateException(var17);
                  }

                  var8 = 0;
               }

               var4[var8++] = var10;
               if (++var7 >= var3) {
                  break;
               }
            }
         }

         if (var2 == null) {
            return Arrays.copyOfRange(var4, 0, var8);
         } else {
            var2.RHHORCCIOCOIIIHRIIHHOIROHRHCII(var8);

            try {
               return var2.RRRHCCRHRIROOCCIIHIHOIOOHIIRRO();
            } catch (IOException var15) {
               throw new IllegalStateException(var15);
            }
         }
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CharSequence var1, StringBuilder var2) {
      int[] var3 = ORHIICHHOORORCHROCCICIIICCRHHI.IIIHCCROICCIIRHCCCRRIHOOOROHRI();
      int var4 = var3.length;
      int var5 = 0;
      int var6 = var1.length();
      char[] var7 = null;

      while (var5 < var6) {
         char var8 = var1.charAt(var5);
         if (var8 < var4 && var3[var8] != 0) {
            if (var7 == null) {
               var7 = this.CCIRRIRCOCRHCHRHRCRCIOIIRHOHIC();
            }

            var8 = var1.charAt(var5++);
            int var9 = var3[var8];
            int var10 = var9 < 0 ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, var7) : this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var9, var7);
            var2.append(var7, 0, var10);
         } else {
            var2.append(var8);
            if (++var5 >= var6) {
               break;
            }
         }
      }
   }

   public byte[] OICRHICCIICOCIIIOROORIOHHOHRIC(String var1) {
      int var2 = 0;
      int var3 = var1.length();
      int var4 = 0;
      byte[] var5 = new byte[RHOHCRRHCCRRCHHCORHHCOOHHHRHCC(var3)];
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var6 = null;

      label91:
      while (var2 < var3) {
         int[] var7 = ORHIICHHOORORCHROCCICIIICCRHHI.IIIHCCROICCIIRHCCCRRIHOOOROHRI();

         do {
            int var8 = var1.charAt(var2);
            if (var8 > 127 || var7[var8] != 0) {
               if (var6 == null) {
                  var6 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
                     var5, var4
                  );
               }

               if (var4 >= var5.length) {
                  var5 = var6.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
                  var4 = 0;
               }

               var8 = var1.charAt(var2++);
               if (var8 <= 127) {
                  int var9 = var7[var8];
                  var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, var9, var6, var4);
                  var5 = var6.OICHOIORORORIHHOOHOORIHIHOIROI();
               } else {
                  if (var8 <= 2047) {
                     var5[var4++] = (byte)(192 | var8 >> 6);
                     var8 = 128 | var8 & '?';
                  } else if (var8 >= '\ud800' && var8 <= '\udfff') {
                     if (var8 > '\udbff') {
                        COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
                     }

                     if (var2 >= var3) {
                        COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
                     }

                     var8 = CHORRCOHCRROIOCRHRCCHRIIIHCHIR(var8, var1.charAt(var2++));
                     if (var8 > 1114111) {
                        COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
                     }

                     var5[var4++] = (byte)(240 | var8 >> 18);
                     if (var4 >= var5.length) {
                        var5 = var6.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
                        var4 = 0;
                     }

                     var5[var4++] = (byte)(128 | var8 >> 12 & 63);
                     if (var4 >= var5.length) {
                        var5 = var6.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
                        var4 = 0;
                     }

                     var5[var4++] = (byte)(128 | var8 >> 6 & 63);
                     var8 = 128 | var8 & 63;
                  } else {
                     var5[var4++] = (byte)(224 | var8 >> '\f');
                     if (var4 >= var5.length) {
                        var5 = var6.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
                        var4 = 0;
                     }

                     var5[var4++] = (byte)(128 | var8 >> 6 & 63);
                     var8 = 128 | var8 & '?';
                  }

                  if (var4 >= var5.length) {
                     var5 = var6.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
                     var4 = 0;
                  }

                  var5[var4++] = (byte)var8;
               }
               continue label91;
            }

            if (var4 >= var5.length) {
               if (var6 == null) {
                  var6 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
                     var5, var4
                  );
               }

               var5 = var6.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var4 = 0;
            }

            var5[var4++] = (byte)var8;
         } while (++var2 < var3);

         return var6 == null ? Arrays.copyOfRange(var5, 0, var4) : var6.HCIICOOHCRICCOHORRCCOICCICHCCC(var4);
      }

      return var6 == null ? Arrays.copyOfRange(var5, 0, var4) : var6.HCIICOOHCRICCOHORRCCOICCICHCCC(var4);
   }

   public byte[] RCOIORCOICOCICOHOIHIICCHHORCRC(String var1) {
      int var2 = 0;
      int var3 = var1.length();
      int var4 = 0;
      byte[] var5 = new byte[RHOHCRRHCCRRCHHCORHHCOOHHHRHCC(var3)];
      int var6 = var5.length;
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var7 = null;

      while (var2 < var3) {
         int var8;
         for (var8 = var1.charAt(var2++); var8 <= 127; var8 = var1.charAt(var2++)) {
            if (var4 >= var6) {
               if (var7 == null) {
                  var7 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
                     var5, var4
                  );
               }

               var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var6 = var5.length;
               var4 = 0;
            }

            var5[var4++] = (byte)var8;
            if (var2 >= var3) {
               return var7 == null ? Arrays.copyOfRange(var5, 0, var4) : var7.HCIICOOHCRICCOHORRCCOICCICHCCC(var4);
            }
         }

         if (var7 == null) {
            var7 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
               var5, var4
            );
         }

         if (var4 >= var6) {
            var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
            var6 = var5.length;
            var4 = 0;
         }

         if (var8 < 2048) {
            var5[var4++] = (byte)(192 | var8 >> 6);
         } else if (var8 >= 55296 && var8 <= 57343) {
            if (var8 > 56319) {
               COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
            }

            if (var2 >= var3) {
               COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
            }

            var8 = CHORRCOHCRROIOCRHRCCHRIIIHCHIR(var8, var1.charAt(var2++));
            if (var8 > 1114111) {
               COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
            }

            var5[var4++] = (byte)(240 | var8 >> 18);
            if (var4 >= var6) {
               var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var6 = var5.length;
               var4 = 0;
            }

            var5[var4++] = (byte)(128 | var8 >> 12 & 63);
            if (var4 >= var6) {
               var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var6 = var5.length;
               var4 = 0;
            }

            var5[var4++] = (byte)(128 | var8 >> 6 & 63);
         } else {
            var5[var4++] = (byte)(224 | var8 >> 12);
            if (var4 >= var6) {
               var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var6 = var5.length;
               var4 = 0;
            }

            var5[var4++] = (byte)(128 | var8 >> 6 & 63);
         }

         if (var4 >= var6) {
            var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
            var6 = var5.length;
            var4 = 0;
         }

         var5[var4++] = (byte)(128 | var8 & 63);
      }

      return var7 == null ? Arrays.copyOfRange(var5, 0, var4) : var7.HCIICOOHCRICCOHORRCCOICCICHCCC(var4);
   }

   public byte[] IROORICIORORHHCIRCHOCRHIOOCHHR(CharSequence var1) {
      int var2 = 0;
      int var3 = var1.length();
      int var4 = 0;
      byte[] var5 = new byte[RHOHCRRHCCRRCHHCORHHCOOHHHRHCC(var3)];
      int var6 = var5.length;
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var7 = null;

      while (var2 < var3) {
         int var8;
         for (var8 = var1.charAt(var2++); var8 <= 127; var8 = var1.charAt(var2++)) {
            if (var4 >= var6) {
               if (var7 == null) {
                  var7 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
                     var5, var4
                  );
               }

               var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var6 = var5.length;
               var4 = 0;
            }

            var5[var4++] = (byte)var8;
            if (var2 >= var3) {
               return var7 == null ? Arrays.copyOfRange(var5, 0, var4) : var7.HCIICOOHCRICCOHORRCCOICCICHCCC(var4);
            }
         }

         if (var7 == null) {
            var7 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
               var5, var4
            );
         }

         if (var4 >= var6) {
            var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
            var6 = var5.length;
            var4 = 0;
         }

         if (var8 < 2048) {
            var5[var4++] = (byte)(192 | var8 >> 6);
         } else if (var8 >= 55296 && var8 <= 57343) {
            if (var8 > 56319) {
               COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
            }

            if (var2 >= var3) {
               COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
            }

            var8 = CHORRCOHCRROIOCRHRCCHRIIIHCHIR(var8, var1.charAt(var2++));
            if (var8 > 1114111) {
               COICROOHHOOCHOCCRHOCCIORRCOHOI(var8);
            }

            var5[var4++] = (byte)(240 | var8 >> 18);
            if (var4 >= var6) {
               var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var6 = var5.length;
               var4 = 0;
            }

            var5[var4++] = (byte)(128 | var8 >> 12 & 63);
            if (var4 >= var6) {
               var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var6 = var5.length;
               var4 = 0;
            }

            var5[var4++] = (byte)(128 | var8 >> 6 & 63);
         } else {
            var5[var4++] = (byte)(224 | var8 >> 12);
            if (var4 >= var6) {
               var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
               var6 = var5.length;
               var4 = 0;
            }

            var5[var4++] = (byte)(128 | var8 >> 6 & 63);
         }

         if (var4 >= var6) {
            var5 = var7.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
            var6 = var5.length;
            var4 = 0;
         }

         var5[var4++] = (byte)(128 | var8 & 63);
      }

      return var7 == null ? Arrays.copyOfRange(var5, 0, var4) : var7.HCIICOOHCRICCOHORRCCOICCICHCCC(var4);
   }

   private char[] CCIRRIRCOCRHCHRHRCRCIOIIRHOHIC() {
      return new char[]{'\\', '\u0000', '0', '0', '\u0000', '\u0000'};
   }

   private int RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, char[] var2) {
      var2[1] = 'u';
      var2[4] = OIHHICCRRRIIOIRIROCOIRORORIHCO[var1 >> 4];
      var2[5] = OIHHICCRRRIIOIRIROCOIRORORIHCO[var1 & 15];
      return 6;
   }

   private int OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1, char[] var2) {
      var2[1] = (char)var1;
      return 2;
   }

   private int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      int var1,
      int var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var3,
      int var4
   ) {
      var3.HCICOHCOHCHCOOIHCHHHRROIIIIIIH(var4);
      var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR(92);
      if (var2 < 0) {
         var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR(117);
         if (var1 > 255) {
            int var5 = var1 >> 8;
            var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR(CRCIIOOCRCIIRIICHCIIHROCRCRCII[var5 >> 4]);
            var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR(CRCIIOOCRCIIRIICHCIIHROCRCRCII[var5 & 15]);
            var1 &= 255;
         } else {
            var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR(48);
            var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR(48);
         }

         var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR(CRCIIOOCRCIIRIICHCIIHROCRCRCII[var1 >> 4]);
         var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR(CRCIIOOCRCIIRIICHCIIHROCRCRCII[var1 & 15]);
      } else {
         var3.ICRICIICOOIRCRCRCHIRRHIHROOHIR((byte)var2);
      }

      return var3.OIIICOCHRHRHCROIRCCRCIOHICOHRH();
   }

   private static int CHORRCOHCRROIOCRHRCCHRIIIHCHIR(int var0, int var1) {
      if (var1 >= 56320 && var1 <= 57343) {
         return 65536 + (var0 - 55296 << 10) + (var1 - 56320);
      } else {
         throw new IllegalArgumentException(
            "Broken surrogate pair: first char 0x" + Integer.toHexString(var0) + ", second 0x" + Integer.toHexString(var1) + "; illegal combination"
         );
      }
   }

   private static void COICROOHHOOCHOCCRHOCCIORRCOHOI(int var0) {
      throw new IllegalArgumentException(OHOICORIHCIHIRCCHHCIRHIIICOOIH.HCHHOCRRCIRRRICHCHHCHRHIOHICHH(var0));
   }

   static int COIHRHRCRRCHROOHHIHCIRROIHORRI(int var0) {
      int var1 = Math.max(16, var0 + Math.min(6 + (var0 >> 3), 1000));
      return Math.min(var1, 32000);
   }

   static int RHOHCRRHCCRRCHHCORHHCOOHHHRHCC(int var0) {
      int var1 = Math.max(24, var0 + 6 + (var0 >> 1));
      return Math.min(var1, 32000);
   }
}
