package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.util.Arrays;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Serializable {
   private static final int RCIIIIIORROHHROOICIHHCCHIHROCR = 32;
   private static final long CROCIHHHOOOCCIHHHOOORRHCIHCCOI = 1L;
   protected static final char CCHRRCOIRRRCICOCOIOIIOOOIORRRC = '\u0000';
   public static final int ORHHICHRIOOIRHHHCCHRHORCHIHICH = -1;
   public static final int IRIOOHHIHHCHHCORRORCCOCRROORHR = -2;
   private final transient int[] IIRHRIHRRRHCOIHOORICOOHIHIIIOI = new int[128];
   private final transient char[] COCOCHRRIHRRCRHROHRIHRHOCCOOCI = new char[64];
   private final transient byte[] OHHHHIOCCIRICCOROIHOHIRIRHHCHH = new byte[64];
   final String ORRIIICOIORIORIROHORCIRRHOOIRR;
   private final char HCCRICRCICRRIIOROCHRHRCHHIIICO;
   private final int IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC;
   private final boolean IRRIRRHIHRICCOCHOIIORCHRCIHHCI;
   private final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR ROHHCIROHIOHORCCRCCHCRCRICOIOI;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, String var2, boolean var3, char var4, int var5) {
      this.ORRIIICOIORIORIROHORCIRRHOOIRR = var1;
      this.IRRIRRHIHRICCOCHOIIORCHRCIHHCI = var3;
      this.HCCRICRCICRRIIOROCHRHRCHHIIICO = var4;
      this.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC = var5;
      int var6 = var2.length();
      if (var6 != 64) {
         throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + var6 + ")");
      } else {
         var2.getChars(0, var6, this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI, 0);
         Arrays.fill(this.IIRHRIHRRRHCOIHOORICOOHIHIIIOI, -1);
         int var7 = 0;

         while (var7 < var6) {
            char var8 = this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var7];
            this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var7] = (byte)var8;
            this.IIRHRIHRRRHCOIHOORICOOHIHIIIOI[var8] = var7++;
         }

         if (var3) {
            this.IIRHRIHRRRHCOIHOORICOOHIHIIIOI[var4] = -2;
         }

         this.ROHHCIROHIOHORCCRCCHCRCRICOIOI = var3
            ? com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PADDING_REQUIRED
            : com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PADDING_FORBIDDEN;
      }
   }

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, String var2, int var3
   ) {
      this(var1, var2, var1.IRRIRRHIHRICCOCHOIIORCHRCIHHCI, var1.HCCRICRCICRRIIOROCHRHRCHHIIICO, var3);
   }

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      String var2,
      boolean var3,
      char var4,
      int var5
   ) {
      this(var1, var2, var3, var4, var1.ROHHCIROHIOHORCCRCCHCRCRICOIOI, var5);
   }

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      String var2,
      boolean var3,
      char var4,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5,
      int var6
   ) {
      this.ORRIIICOIORIORIROHORCIRRHOOIRR = var2;
      byte[] var7 = var1.OHHHHIOCCIRICCOROIHOHIRIRHHCHH;
      System.arraycopy(var7, 0, this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH, 0, var7.length);
      char[] var8 = var1.COCOCHRRIHRRCRHROHRIHRHOCCOOCI;
      System.arraycopy(var8, 0, this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI, 0, var8.length);
      int[] var9 = var1.IIRHRIHRRRHCOIHOORICOOHIHIIIOI;
      System.arraycopy(var9, 0, this.IIRHRIHRRRHCOIHOORICOOHIHIIIOI, 0, var9.length);
      this.IRRIRRHIHRICCOCHOIIORCHRCIHHCI = var3;
      this.HCCRICRCICRRIIOROCHRHRCHHIIICO = var4;
      this.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC = var6;
      this.ROHHCIROHIOHORCCRCCHCRCRICOIOI = var5;
   }

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      this(
         var1,
         var1.ORRIIICOIORIORIROHORCIRRHOOIRR,
         var1.IRRIRRHIHRICCOCHOIIORCHRCIHHCI,
         var1.HCCRICRCICRRIIOROCHRHRCHHIIICO,
         var2,
         var1.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC
      );
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RIORICHOHCOICORCOOIIIRHRCRROIH() {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PADDING_ALLOWED
      );
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR IIIROICIIRROOIOHCRCIORCOCHRCCI() {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PADDING_REQUIRED
      );
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR IHIHIRRROIHOICHRHIORHRORHRRHIC() {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PADDING_FORBIDDEN
      );
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      return var1 == this.ROHHCIROHIOHORCCRCCHCRCRICOIOI
         ? this
         : new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR ORRIIHIOHCIIOIOHORIHOIHOCHICCI(
      boolean var1
   ) {
      return var1 == this.IRRIRRHIHRICCOCHOIIORCHRCIHHCI
         ? this
         : new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this, this.ORRIIICOIORIORIROHORCIRRHOOIRR, var1, this.HCCRICRCICRRIIOROCHRHRCHHIIICO, this.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC
         );
   }

   protected Object readResolve() {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OROIHROHIRIOOOCCICOOOICHRCOCHI.IHICOIRORRIIHORHRIICHCCHHHHRHI(
         this.ORRIIICOIORIORIROHORCIRRHOOIRR
      );
      return this.IRRIRRHIHRICCOCHOIIORCHRCIHHCI == var1.IRRIRRHIHRICCOCHOIIORCHRCIHHCI
            && this.HCCRICRCICRRIIOROCHRHRCHHIIICO == var1.HCCRICRCICRRIIOROCHRHRCHHIIICO
            && this.ROHHCIROHIOHORCCRCCHCRCRICOIOI == var1.ROHHCIROHIOHORCCRCCHCRCRICOIOI
            && this.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC == var1.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC
            && this.IRRIRRHIHRICCOCHOIIORCHRCIHHCI == var1.IRRIRRHIHRICCOCHOIIORCHRCIHHCI
         ? var1
         : new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            this.ORRIIICOIORIORIROHORCIRRHOOIRR,
            this.IRRIRRHIHRICCOCHOIIORCHRCIHHCI,
            this.HCCRICRCICRRIIOROCHRHRCHHIIICO,
            this.ROHHCIROHIOHORCCRCCHCRCRICOIOI,
            this.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC
         );
   }

   public String getName() {
      return this.ORRIIICOIORIORIROHORCIRRHOOIRR;
   }

   public boolean IRHHCCRCOIORRRIIICIOCCIIRCOIRI() {
      return this.IRRIRRHIHRICCOCHOIIORCHRCIHHCI;
   }

   public boolean OHOHHCIHCCRRHCRCOIOIHIROIHOOCH() {
      return this.ROHHCIROHIOHORCCRCCHCRCRICOIOI
         == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PADDING_REQUIRED;
   }

   public boolean HRRHCHIOOICRHCOOCOOHORIROCOIIH() {
      return this.ROHHCIROHIOHORCCRCCHCRCRICOIOI
         != com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PADDING_FORBIDDEN;
   }

   public boolean CIICOCHROOOORCCICIOIOHIOCCROHR(char var1) {
      return var1 == this.HCCRICRCICRRIIOROCHRHRCHHIIICO;
   }

   public boolean HHHHOHROIIRHIHCRCRICCHHRCIHIIH(int var1) {
      return var1 == this.HCCRICRCICRRIIOROCHRHRCHHIIICO;
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HOORICCHIOOOIROHICCRHCOHOCHIIR() {
      return this.ROHHCIROHIOHORCCRCCHCRCRICOIOI;
   }

   public char IOOHIOICOOIORORCHROIOOICIIRHIR() {
      return this.HCCRICRCICRRIIOROCHRHRCHHIIICO;
   }

   public byte HRCORRCRIOOIHIRORIHHCHHCCHHOII() {
      return (byte)this.HCCRICRCICRRIIOROCHRHRCHHIIICO;
   }

   public int CRHCOCHHCCIRHHIHRIHHOHRRRIOIRH() {
      return this.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC;
   }

   public int CRHHIICHIHHRROHRRHCORCOHRCHCIO(char var1) {
      return var1 <= 127 ? this.IIRHRIHRRRHCOIHOORICOOHIHIIIOI[var1] : -1;
   }

   public int OOOROIOHCCIHHIRCHHIHCROHRHOOOR(int var1) {
      return var1 <= 127 ? this.IIRHRIHRRRHCOIHOORICOOHIHIIIOI[var1] : -1;
   }

   public int OCHHHRRCORHOOIICIROCOCIORICCOH(byte var1) {
      return var1 < 0 ? -1 : this.IIRHRIHRRRHCOIHOORICOOHIHIIIOI[var1];
   }

   public char RRHHIRRCRHCOCHORCHHRIRORHHOCRR(int var1) {
      return this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1];
   }

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, char[] var2, int var3) {
      var2[var3++] = this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1 >> 18 & 63];
      var2[var3++] = this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1 >> 12 & 63];
      var2[var3++] = this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1 >> 6 & 63];
      var2[var3++] = this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1 & 63];
      return var3;
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(StringBuilder var1, int var2) {
      var1.append(this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var2 >> 18 & 63]);
      var1.append(this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var2 >> 12 & 63]);
      var1.append(this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var2 >> 6 & 63]);
      var1.append(this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var2 & 63]);
   }

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, int var2, char[] var3, int var4) {
      var3[var4++] = this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1 >> 18 & 63];
      var3[var4++] = this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1 >> 12 & 63];
      if (this.IRHHCCRCOIORRRIIICIOCCIIRCOIRI()) {
         var3[var4++] = var2 == 2 ? this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1 >> 6 & 63] : this.HCCRICRCICRRIIOROCHRHRCHHIIICO;
         var3[var4++] = this.HCCRICRCICRRIIOROCHRHRCHHIIICO;
      } else if (var2 == 2) {
         var3[var4++] = this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var1 >> 6 & 63];
      }

      return var4;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(StringBuilder var1, int var2, int var3) {
      var1.append(this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var2 >> 18 & 63]);
      var1.append(this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var2 >> 12 & 63]);
      if (this.IRHHCCRCOIORRRIIICIOCCIIRCOIRI()) {
         var1.append(var3 == 2 ? this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var2 >> 6 & 63] : this.HCCRICRCICRRIIOROCHRHRCHHIIICO);
         var1.append(this.HCCRICRCICRRIIOROCHRHRCHHIIICO);
      } else if (var3 == 2) {
         var1.append(this.COCOCHRRIHRRCRHROHRIHRHOCCOOCI[var2 >> 6 & 63]);
      }
   }

   public byte RCHRIHHCOHORRHROIOIOCOIRIIRORH(int var1) {
      return this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1];
   }

   public int OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1, byte[] var2, int var3) {
      var2[var3++] = this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1 >> 18 & 63];
      var2[var3++] = this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1 >> 12 & 63];
      var2[var3++] = this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1 >> 6 & 63];
      var2[var3++] = this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1 & 63];
      return var3;
   }

   public int OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1, int var2, byte[] var3, int var4) {
      var3[var4++] = this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1 >> 18 & 63];
      var3[var4++] = this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1 >> 12 & 63];
      if (this.IRHHCCRCOIORRRIIICIOCCIIRCOIRI()) {
         byte var5 = (byte)this.HCCRICRCICRRIIOROCHRHRCHHIIICO;
         var3[var4++] = var2 == 2 ? this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1 >> 6 & 63] : var5;
         var3[var4++] = var5;
      } else if (var2 == 2) {
         var3[var4++] = this.OHHHHIOCCIRICCOROIHOHIRIRHHCHH[var1 >> 6 & 63];
      }

      return var4;
   }

   public String encode(byte[] var1) {
      return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, false);
   }

   public String ORHIICHHOORORCHROCCICIIICCRHHI(byte[] var1, boolean var2) {
      int var3 = var1.length;
      StringBuilder var4 = new StringBuilder(var3 + (var3 >> 2) + (var3 >> 3));
      if (var2) {
         var4.append('"');
      }

      int var5 = this.CRHCOCHHCCIRHHIHRIHHOHRRRIOIRH() >> 2;
      int var6 = 0;
      int var7 = var3 - 3;

      while (var6 <= var7) {
         int var8 = var1[var6++] << 8;
         var8 |= var1[var6++] & 255;
         var8 = var8 << 8 | var1[var6++] & 255;
         this.ORHIICHHOORORCHROCCICIIICCRHHI(var4, var8);
         if (--var5 <= 0) {
            var4.append('\\');
            var4.append('n');
            var5 = this.CRHCOCHHCCIRHHIHRIHHOHRRRIOIRH() >> 2;
         }
      }

      int var16 = var3 - var6;
      if (var16 > 0) {
         int var9 = var1[var6++] << 16;
         if (var16 == 2) {
            var9 |= (var1[var6++] & 255) << 8;
         }

         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var9, var16);
      }

      if (var2) {
         var4.append('"');
      }

      return var4.toString();
   }

   public String RHCIRCIHHHIORORHORCHCOIHCRHRHR(byte[] var1, boolean var2, String var3) {
      int var4 = var1.length;
      StringBuilder var5 = new StringBuilder(var4 + (var4 >> 2) + (var4 >> 3));
      if (var2) {
         var5.append('"');
      }

      int var6 = this.CRHCOCHHCCIRHHIHRIHHOHRRRIOIRH() >> 2;
      int var7 = 0;
      int var8 = var4 - 3;

      while (var7 <= var8) {
         int var9 = var1[var7++] << 8;
         var9 |= var1[var7++] & 255;
         var9 = var9 << 8 | var1[var7++] & 255;
         this.ORHIICHHOORORCHROCCICIIICCRHHI(var5, var9);
         if (--var6 <= 0) {
            var5.append(var3);
            var6 = this.CRHCOCHHCCIRHHIHRIHHOHRRRIOIRH() >> 2;
         }
      }

      int var17 = var4 - var7;
      if (var17 > 0) {
         int var10 = var1[var7++] << 16;
         if (var17 == 2) {
            var10 |= (var1[var7++] & 255) << 8;
         }

         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var10, var17);
      }

      if (var2) {
         var5.append('"');
      }

      return var5.toString();
   }

   public byte[] decode(String var1) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var2 = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI();
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      return var2.toByteArray();
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var2
   ) {
      int var3 = 0;
      int var4 = var1.length();

      while (var3 < var4) {
         char var5 = var1.charAt(var3++);
         if (var5 > ' ') {
            int var6 = this.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var5);
            if (var6 < 0) {
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, 0, null);
            }

            if (var3 >= var4) {
               this.HHRRHICRCHRIIHORHOIROORICCICII();
            }

            var5 = var1.charAt(var3++);
            var6 = this.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var5);
            if (var6 < 0) {
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, 1, null);
            }

            int var17 = var6 << 6 | var6;
            if (var3 >= var4) {
               if (!this.OHOHHCIHCCRRHCRCOIOIHIROIHOOCH()) {
                  var17 >>= 4;
                  var2.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var17);
                  break;
               }

               this.HHRRHICRCHRIIHORHOIROORICCICII();
            }

            var5 = var1.charAt(var3++);
            var6 = this.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var5);
            if (var6 < 0) {
               if (var6 != -2) {
                  this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, 2, null);
               }

               if (!this.HRRHCHIOOICRHCOOCOOHORIROCOIIH()) {
                  this.CHCICOOCRHHIOIIIHOHRHCIOCOIIIR();
               }

               if (var3 >= var4) {
                  this.HHRRHICRCHRIIHORHOIROORICCICII();
               }

               var5 = var1.charAt(var3++);
               if (!this.CIICOCHROOOORCCICIOIOHIOCCROHR(var5)) {
                  this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, 3, "expected padding character '" + this.IOOHIOICOOIORORCHROIOOICIIRHIR() + "'");
               }

               var17 >>= 4;
               var2.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var17);
            } else {
               var17 = var17 << 6 | var6;
               if (var3 >= var4) {
                  if (!this.OHOHHCIHCCRRHCRCOIOIHIROIHOOCH()) {
                     var17 >>= 2;
                     var2.RIOHOHIHHICIRROHRRHRHCRIIOCRIO(var17);
                     break;
                  }

                  this.HHRRHICRCHRIIHORHOIROORICCICII();
               }

               var5 = var1.charAt(var3++);
               var6 = this.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var5);
               if (var6 < 0) {
                  if (var6 != -2) {
                     this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, 3, null);
                  }

                  if (!this.HRRHCHIOOICRHCOOCOOHORIROCOIIH()) {
                     this.CHCICOOCRHHIOIIIHOHRHCIOCOIIIR();
                  }

                  var17 >>= 2;
                  var2.RIOHOHIHHICIRROHRRHRHCRIIOCRIO(var17);
               } else {
                  var17 = var17 << 6 | var6;
                  var2.ICOIOHCOIOHCROHIICROOOIOROIOHR(var17);
               }
            }
         }
      }
   }

   @Override
   public String toString() {
      return this.ORRIIICOIORIORIROHORCIRRHOOIRR;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
         return var2.HCCRICRCICRRIIOROCHRHRCHHIIICO == this.HCCRICRCICRRIIOROCHRHRCHHIIICO
            && var2.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC == this.IHHOIRCRRIIRHCOCRIHOCCIOHRCCHC
            && var2.IRRIRRHIHRICCOCHOIIORCHRCIHHCI == this.IRRIRRHIHRICCOCHOIIORCHRCIHHCI
            && var2.ROHHCIROHIOHORCCRCCHCRCRICOIOI == this.ROHHCIROHIOHORCCRCCHCRCRICOIOI
            && this.ORRIIICOIORIORIROHORCIRRHOOIRR.equals(var2.ORRIIICOIORIORIROHORCIRRHOOIRR);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.ORRIIICOIORIORIROHORCIRRHOOIRR.hashCode();
   }

   protected void RHCIRCIHHHIORORHORCHCOIHCRHRHR(char var1, int var2, String var3) {
      String var4;
      if (var1 <= ' ') {
         var4 = "Illegal white space character (code 0x"
            + Integer.toHexString(var1)
            + ") as character #"
            + (var2 + 1)
            + " of 4-char base64 unit: can only used between units";
      } else if (this.CIICOCHROOOORCCICIOIOHIOCCROHR(var1)) {
         var4 = "Unexpected padding character ('"
            + this.IOOHIOICOOIORORCHROIOOICIIRHIR()
            + "') as character #"
            + (var2 + 1)
            + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
      } else if (Character.isDefined(var1) && !Character.isISOControl(var1)) {
         var4 = "Illegal character '" + var1 + "' (code 0x" + Integer.toHexString(var1) + ") in base64 content";
      } else {
         var4 = "Illegal character (code 0x" + Integer.toHexString(var1) + ") in base64 content";
      }

      if (var3 != null) {
         var4 = var4 + ": " + var3;
      }

      throw new IllegalArgumentException(var4);
   }

   protected void HHRRHICRCHRIIHORHOIROORICCICII() {
      throw new IllegalArgumentException(this.ORHOHHIHOCICCOHORRHORIIHCICIIO());
   }

   protected void CHCICOOCRHHIOIIIHOHRHCIOCOIIIR() {
      throw new IllegalArgumentException(this.HHOHIRIICROIOIIRHRCIICCCIIOCOO());
   }

   protected String HHOHIRIICROIOIIRHRCIICCCIIOCOO() {
      return String.format(
         "Unexpected end of base64-encoded String: base64 variant '%s' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured",
         this.getName()
      );
   }

   public String ORHOHHIHOCICCOHORRHORIIHCICIIO() {
      return String.format(
         "Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end. This Base64Variant might have been incorrectly configured",
         this.getName(),
         this.IOOHIOICOOIORORCHROIOOICIIRHIR()
      );
   }

   public static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      PADDING_FORBIDDEN,
      PADDING_REQUIRED,
      PADDING_ALLOWED;
   }
}
