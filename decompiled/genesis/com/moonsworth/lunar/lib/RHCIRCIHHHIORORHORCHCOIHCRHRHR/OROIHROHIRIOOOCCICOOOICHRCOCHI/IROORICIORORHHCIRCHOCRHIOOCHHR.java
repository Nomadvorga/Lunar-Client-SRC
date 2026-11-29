package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;

public class IROORICIORORHHCIRCHOCRHIOOCHHR implements Serializable {
   private static final long CHIOCCRIHHHIIORHOIHCICCHIHHHOO = 1L;
   public static final char RRIOHRIORIRRIRHHHCCHROHRICIIIH = '/';
   protected static final IROORICIORORHHCIRCHOCRHIOOCHHR ROOHIRCRORHRRIHRHHHHIICIIHOOOI = new IROORICIORORHHCIRCHOCRHIOOCHHR();
   protected final IROORICIORORHHCIRCHOCRHIOOCHHR HOORRIHCICHIIHROHOHRHHHCOOHOIR;
   protected volatile IROORICIORORHHCIRCHOCRHIOOCHHR OHCROIHIRHOHRHRHRRCOCROOIIRHIC;
   protected final String CRHRRRCCIHICHHCOHOIHHORCIIICCH;
   protected final int HRHICIHORCIHIOCCHCRCHICIOHOIRO;
   protected final String CORCROIICCOOCOOCIOOOOHRRHHOCCO;
   protected final int CROIHHOOCCCCIRICOOHIIIHIOCCIRO;
   protected int OCRHHCHHHIRCOHHRCICRRIRHRRORHC;

   protected IROORICIORORHHCIRCHOCRHIOOCHHR() {
      this.HOORRIHCICHIIHROHOHRHHHCOOHOIR = null;
      this.CORCROIICCOOCOOCIOOOOHRRHHOCCO = null;
      this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO = -1;
      this.CRHRRRCCIHICHHCOHOIHHORCIIICCH = "";
      this.HRHICIHORCIHIOCCHCRCHICIOHOIRO = 0;
   }

   protected IROORICIORORHHCIRCHOCRHIOOCHHR(String var1, int var2, String var3, IROORICIORORHHCIRCHOCRHIOOCHHR var4) {
      this.CRHRRRCCIHICHHCOHOIHHORCIIICCH = var1;
      this.HRHICIHORCIHIOCCHCRCHICIOHOIRO = var2;
      this.HOORRIHCICHIIHROHOHRHHHCOOHOIR = var4;
      this.CORCROIICCOOCOOCIOOOOHRRHHOCCO = var3;
      this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO = COCRROHRHCOIIOIOCRROIRROHCRHHO(var3);
   }

   protected IROORICIORORHHCIRCHOCRHIOOCHHR(String var1, int var2, String var3, int var4, IROORICIORORHHCIRCHOCRHIOOCHHR var5) {
      this.CRHRRRCCIHICHHCOHOIHHORCIIICCH = var1;
      this.HRHICIHORCIHIOCCHCRCHICIOHOIRO = var2;
      this.HOORRIHCICHIIHROHOHRHHHCOOHOIR = var5;
      this.CORCROIICCOOCOOCIOOOOHRRHHOCCO = var3;
      this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO = var4;
   }

   public static IROORICIORORHHCIRCHOCRHIOOCHHR IRORIHOOIOROHHOOORORCCCCRROHOC(String var0) {
      if (var0 != null && var0.length() != 0) {
         if (var0.charAt(0) != '/') {
            throw new IllegalArgumentException("Invalid input: JSON Pointer expression must start with '/': \"" + var0 + "\"");
         } else {
            return HIOCORIICROIROOCHIHOIIIHCRRCCO(var0);
         }
      } else {
         return ROOHIRCRORHRRIHRHHHHIICIIHOOOI;
      }
   }

   public static IROORICIORORHHCIRCHOCRHIOOCHHR HHCCHOIRIIIHIOIHHROCIHOOCOOIOR(String var0) {
      return IRORIHOOIOROHHOOORORCCCCRROHOC(var0);
   }

   public static IROORICIORORHHCIRCHOCRHIOOCHHR RCHOIOCCOHHIHOCORRROHOHICHRROO() {
      return ROOHIRCRORHRRIHRHHHHIICIIHOOOI;
   }

   public static IROORICIORORHHCIRCHOCRHIOOCHHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH var0, boolean var1) {
      if (var0 == null) {
         return ROOHIRCRORHRRIHRHHHHIICIIHOOOI;
      } else {
         if (!var0.OIIORHCIRORHIRIOCICOCRRRHRHCRO() && (!var1 || !var0.IIHHOROIRORHHRCHHOIOIIIHHCRIRI() || !var0.ICHOOIRRHIOIOICOHIHICOROOIICCH())) {
            var0 = var0.HCOORCHICCRCRCRCRCCOCCRHCOCCRI();
         }

         IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = null;

         int var3;
         for (var3 = 0; var0 != null; var0 = var0.HCOORCHICCRCRCRCRCCOCCRHCOCCRI()) {
            if (var0.OIIHOHOICHCOCCRHIHHIHRRIRRHRRH()) {
               String var4 = var0.RHROCHHCRIIOHCOIOICHICOIHOIHOO();
               if (var4 == null) {
                  var4 = "";
               }

               var3 += 2 + var4.length();
               var2 = new IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var4, -1);
            } else if (var0.OOHOOORCHCRRCIHCOCHCCROROHIICH() || var1) {
               int var10 = var0.ORHCOOHHRRROIHORCCORRIHCHIICHR();
               var3 += 6;
               var2 = new IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, null, var10);
            }
         }

         if (var2 == null) {
            return ROOHIRCRORHRRIHRHHHHIICIIHOOOI;
         } else {
            StringBuilder var11 = new StringBuilder(var3);

            IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5;
            for (var5 = null; var2 != null; var2 = var2.HORCHHOHCRHIIIOORROIIIROHCHHCR) {
               var5 = var2;
               var2.OROCIIRCRRHRHIIRRHCIHIIHCRCHRI = var11.length();
               var11.append('/');
               if (var2.IHIHIOHOCRCOHHRCRHCCIOHCOICIHC != null) {
                  OROIHROHIRIOOOCCICOOOICHRCOCHI(var11, var2.IHIHIOHOCRCOHHRCRHCCIOHCOICIHC);
               } else {
                  var11.append(var2.ICCHICIOOOCROCRIHROHOIOHICHIIR);
               }
            }

            String var6 = var11.toString();
            IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = var5;

            IROORICIORORHHCIRCHOCRHIOOCHHR var8;
            for (var8 = ROOHIRCRORHRRIHRHHHHIICIIHOOOI; var7 != null; var7 = var7.OHCHROORCHRIHHOHHOORIOCRHCORCI) {
               if (var7.IHIHIOHOCRCOHHRCRHCCIOHCOICIHC != null) {
                  var8 = new IROORICIORORHHCIRCHOCRHIOOCHHR(var6, var7.OROCIIRCRRHRHIIRRHCIHIIHCRCHRI, var7.IHIHIOHOCRCOHHRCRHCCIOHCOICIHC, var8);
               } else {
                  int var9 = var7.ICCHICIOOOCROCRIHROHOIOHICHIIR;
                  var8 = new IROORICIORORHHCIRCHOCRHIOOCHHR(var6, var7.OROCIIRCRRHRHIIRRHCIHIIHCRCHRI, String.valueOf(var9), var9, var8);
               }
            }

            return var8;
         }
      }
   }

   private static void OROIHROHIRIOOOCCICOOOICHRCOCHI(StringBuilder var0, String var1) {
      int var2 = 0;

      for (int var3 = var1.length(); var2 < var3; var2++) {
         char var4 = var1.charAt(var2);
         if (var4 == '/') {
            var0.append("~1");
         } else if (var4 == '~') {
            var0.append("~0");
         } else {
            var0.append(var4);
         }
      }
   }

   public int length() {
      return this.CRHRRRCCIHICHHCOHOIHHORCIIICCH.length() - this.HRHICIHORCIHIOCCHCRCHICIOHOIRO;
   }

   public boolean matches() {
      return this.HOORRIHCICHIIHROHOHRHHHCOOHOIR == null;
   }

   public String COOCOIRORHICHRHHHRCROICRCRIIHO() {
      return this.CORCROIICCOOCOOCIOOOOHRRHHOCCO;
   }

   public int OIOCHRIOIRROCCRCIIOCOHCOIROHCR() {
      return this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO;
   }

   public boolean OCOIOROOHICOICIOIOCIRHORIRRORO() {
      return this.CORCROIICCOOCOOCIOOOOHRRHHOCCO != null;
   }

   public boolean IICIRHOIHCRORHIROIROORROOCCROO() {
      return this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO >= 0;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR RIHIIOCCHIOCOROOCRCCRRIRCCCRCO() {
      IROORICIORORHHCIRCHOCRHIOOCHHR var1 = this;
      if (this == ROOHIRCRORHRRIHRHHHHIICIIHOOOI) {
         return null;
      } else {
         while (true) {
            IROORICIORORHHCIRCHOCRHIOOCHHR var2 = var1.HOORRIHCICHIIHROHOHRHHHCOOHOIR;
            if (var1.HOORRIHCICHIIHROHOHRHHHCOOHOIR == ROOHIRCRORHRRIHRHHHHIICIIHOOOI) {
               return var1;
            }

            var1 = var2;
         }
      }
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      if (this == ROOHIRCRORHRRIHRHHHHIICIIHOOOI) {
         return var1;
      } else if (var1 == ROOHIRCRORHRRIHRHHHHIICIIHOOOI) {
         return this;
      } else {
         String var2 = this.CRHRRRCCIHICHHCOHOIHHORCIIICCH;
         if (var2.endsWith("/")) {
            var2 = var2.substring(0, var2.length() - 1);
         }

         return IRORIHOOIOROHHOOORORCCCCRROHOC(var2 + var1.CRHRRRCCIHICHHCOHOIHHORCIIICCH);
      }
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR RHIIROHORIRIRRRCCCCIIHICRHOIIR(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         if (var1.charAt(0) != '/') {
            var1 = '/' + var1;
         }

         String var2 = this.CRHRRRCCIHICHHCOHOIHHORCIIICCH;
         if (var2.endsWith("/")) {
            var2 = var2.substring(0, var2.length() - 1);
         }

         return IRORIHOOIOROHHOOORORCCCCRROHOC(var2 + var1);
      } else {
         return this;
      }
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR RCOHOHCOOOROIOOHHCCRORROIOOHCI(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("Negative index cannot be appended");
      } else {
         String var2 = this.CRHRRRCCIHICHHCOHOIHHORCIIICCH;
         if (var2.endsWith("/")) {
            var2 = var2.substring(0, var2.length() - 1);
         }

         return IRORIHOOIOROHHOOORORCCCCRROHOC(var2 + '/' + var1);
      }
   }

   public boolean CHCIHCRICCOICRHRHOOOOOIHHHCCCR(String var1) {
      return this.HOORRIHCICHIIHROHOHRHHHCOOHOIR != null && this.CORCROIICCOOCOOCIOOOOHRRHHOCCO.equals(var1);
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR OHHIOHCIRCROIOORICROCIHHIHOICI(String var1) {
      return this.HOORRIHCICHIIHROHOHRHHHCOOHOIR != null && this.CORCROIICCOOCOOCIOOOOHRRHHOCCO.equals(var1) ? this.HOORRIHCICHIIHROHOHRHHHCOOHOIR : null;
   }

   public boolean CCOROCORROOCCICOIRIIOCHCIRRROH(int var1) {
      return var1 == this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO && var1 >= 0;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR OIHICOCICIOCCIRCHHHRHOOIROIOCI(int var1) {
      return var1 == this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO && var1 >= 0 ? this.HOORRIHCICHIIHROHOHRHHHCOOHOIR : null;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR CCIHOCCIHOOORCRICOORCIRIOOIHOI() {
      return this.HOORRIHCICHIIHROHOHRHHHCOOHOIR;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR CIOIROICCCOHOHHIORRHICIHCHROHC() {
      IROORICIORORHHCIRCHOCRHIOOCHHR var1 = this.OHCROIHIRHOHRHRHRRCOCROOIIRHIC;
      if (var1 == null) {
         if (this != ROOHIRCRORHRRIHRHHHHIICIIHOOOI) {
            var1 = this.IRICRIHCCOHIRIRCRCOIRCICIRCOHC();
         }

         this.OHCROIHIRHOHRHRHRRCOCROOIIRHIC = var1;
      }

      return var1;
   }

   @Override
   public String toString() {
      return this.HRHICIHORCIHIOCCHCRCHICIOHOIRO <= 0
         ? this.CRHRRRCCIHICHHCOHOIHHORCIIICCH
         : this.CRHRRRCCIHICHHCOHOIHHORCIIICCH.substring(this.HRHICIHORCIHIOCCHCRCHICIOHOIRO);
   }

   @Override
   public int hashCode() {
      int var1 = this.OCRHHCHHHIRCOHHRCICRRIRHRRORHC;
      if (var1 == 0) {
         var1 = this.toString().hashCode();
         if (var1 == 0) {
            var1 = -1;
         }

         this.OCRHHCHHHIRCOHHRCICRRIRHRRORHC = var1;
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (!(var1 instanceof IROORICIORORHHCIRCHOCRHIOOCHHR)) {
         return false;
      } else {
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.CRHRRRCCIHICHHCOHOIHHORCIIICCH, this.HRHICIHORCIHIOCCHCRCHICIOHOIRO, var2.CRHRRRCCIHICHHCOHOIHHORCIIICCH, var2.HRHICIHORCIHIOCCHCRCHICIOHOIRO
         );
      }
   }

   private final boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, int var2, String var3, int var4) {
      int var5 = var1.length();
      if (var5 - var2 != var3.length() - var4) {
         return false;
      } else {
         while (var2 < var5) {
            if (var1.charAt(var2++) != var3.charAt(var4++)) {
               return false;
            }
         }

         return true;
      }
   }

   private static final int COCRROHRHCOIIOIOCRROIRROHCRHHO(String var0) {
      int var1 = var0.length();
      if (var1 != 0 && var1 <= 10) {
         char var2 = var0.charAt(0);
         if (var2 <= '0') {
            return var1 == 1 && var2 == 48 ? 0 : -1;
         } else if (var2 > '9') {
            return -1;
         } else {
            for (int var3 = 1; var3 < var1; var3++) {
               var2 = var0.charAt(var3);
               if (var2 > '9' || var2 < '0') {
                  return -1;
               }
            }

            if (var1 == 10) {
               long var6 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.IHCORRORHIHIROCRCICOCHIOOORRHC(
                  var0
               );
               if (var6 > 2147483647L) {
                  return -1;
               }
            }

            return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.parseInt(
               var0
            );
         }
      } else {
         return -1;
      }
   }

   protected static IROORICIORORHHCIRCHOCRHIOOCHHR HIOCORIICROIROOCHIHOIIIHCRRCCO(String var0) {
      IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = null;
      int var8 = 1;
      int var3 = var0.length();
      int var4 = 0;

      while (var8 < var3) {
         char var5 = var0.charAt(var8);
         if (var5 == '/') {
            var1 = new IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4, var0.substring(var4 + 1, var8));
            var4 = var8++;
         } else if (var5 == '~' && ++var8 < var3) {
            StringBuilder var6 = new StringBuilder(32);
            var8 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var4 + 1, var8, var6);
            String var7 = var6.toString();
            if (var8 < 0) {
               return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var4, var7, var1);
            }

            var1 = new IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4, var7);
            var4 = var8++;
         }
      }

      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var4, var0.substring(var4 + 1), var1);
   }

   private static IROORICIORORHHCIRCHOCRHIOOCHHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var0, int var1, String var2, IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      IROORICIORORHHCIRCHOCRHIOOCHHR var4 = new IROORICIORORHHCIRCHOCRHIOOCHHR(var0, var1, var2, ROOHIRCRORHRRIHRHHHHIICIIHOOOI);

      while (var3 != null) {
         var4 = new IROORICIORORHHCIRCHOCRHIOOCHHR(var0, var3.ROHCORIIHHRHIHIOHCIICOHOIOHOIO, var3.segment, var4);
         var3 = var3.RCIRHROHIIIIOIHRHIICHORRROOOIH;
      }

      return var4;
   }

   protected static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var0, int var1, int var2, StringBuilder var3) {
      int var4 = var0.length();
      int var5 = var2 - 1 - var1;
      if (var5 > 0) {
         var3.append(var0, var1, var2 - 1);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var0.charAt(var2++));

      while (var2 < var4) {
         char var6 = var0.charAt(var2);
         if (var6 == '/') {
            return var2;
         }

         if (var6 == '~' && ++var2 < var4) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var0.charAt(var2++));
         } else {
            var3.append(var6);
         }
      }

      return -1;
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(StringBuilder var0, char var1) {
      if (var1 == '0') {
         var1 = '~';
      } else if (var1 == '1') {
         var1 = '/';
      } else {
         var0.append('~');
      }

      var0.append(var1);
   }

   protected IROORICIORORHHCIRCHOCRHIOOCHHR IRICRIHCCOHIRIRCRCOIRCICIRCOHC() {
      IROORICIORORHHCIRCHOCRHIOOCHHR var1 = this.RIHIIOCCHIOCOROOCRCCRRIRCCCRCO();
      if (var1 == this) {
         return ROOHIRCRORHRRIHRHHHHIICIIHOOOI;
      } else {
         int var2 = var1.length();
         IROORICIORORHHCIRCHOCRHIOOCHHR var3 = this.HOORRIHCICHIIHROHOHRHHHCOOHOIR;
         String var4 = this.toString();
         return new IROORICIORORHHCIRCHOCRHIOOCHHR(
            var4.substring(0, var4.length() - var2),
            0,
            this.CORCROIICCOOCOOCIOOOOHRRHHOCCO,
            this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO,
            var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1)
         );
      }
   }

   protected IROORICIORORHHCIRCHOCRHIOOCHHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, IROORICIORORHHCIRCHOCRHIOOCHHR var2) {
      if (this == var2) {
         return ROOHIRCRORHRRIHRHHHHIICIIHOOOI;
      } else {
         IROORICIORORHHCIRCHOCRHIOOCHHR var3 = this.HOORRIHCICHIIHROHOHRHHHCOOHOIR;
         String var4 = this.toString();
         return new IROORICIORORHHCIRCHOCRHIOOCHHR(
            var4.substring(0, var4.length() - var1),
            0,
            this.CORCROIICCOOCOOCIOOOOHRRHHOCCO,
            this.CROIHHOOCCCCIRICOOHIIIHIOCCIRO,
            var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2)
         );
      }
   }

   private Object writeReplace() {
      return new IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI(this.toString());
   }

   static class ORHIICHHOORORCHROCCICIIICCRHHI implements Externalizable {
      private String HCOIIOOICCRHCIOIOIRCORRHHOHHIH;

      public ORHIICHHOORORCHROCCICIIICCRHHI() {
      }

      ORHIICHHOORORCHROCCICIIICCRHHI(String var1) {
         this.HCOIIOOICCRHCIOIOIRCORRHHOHHIH = var1;
      }

      @Override
      public void writeExternal(ObjectOutput var1) {
         var1.writeUTF(this.HCOIIOOICCRHCIOIOIRCORRHHOHHIH);
      }

      @Override
      public void readExternal(ObjectInput var1) {
         this.HCOIIOOICCRHCIOIOIRCORRHHOHHIH = var1.readUTF();
      }

      private Object readResolve() {
         return IROORICIORORHHCIRCHOCRHIOOCHHR.IRORIHOOIOROHHOOORORCCCCRROHOC(this.HCOIIOOICCRHCIOIOIRCORRHHOHHIH);
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      public final IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI HORCHHOHCRHIIIOORROIIIROHCHHCR;
      public final String IHIHIOHOCRCOHHRCRHCCIOHCOICIHC;
      public final int ICCHICIOOOCROCRIHROHOIOHICHIIR;
      public int OROCIIRCRRHRHIIRRHCIHIIHCRCHRI;
      public IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI OHCHROORCHRIHHOHHOORIOCRHCORCI;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, String var2, int var3) {
         this.HORCHHOHCRHIIIOORROIIIROHCHHCR = var1;
         this.IHIHIOHOCRCOHHRCRHCCIOHCOICIHC = var2;
         this.ICCHICIOOOCROCRIHROHOIOHICHIIR = var3;
         if (var1 != null) {
            var1.OHCHROORCHRIHHOHHOORIOCRHCORCI = this;
         }
      }
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      public final IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RCIRHROHIIIIOIHRHIICHORRROOOIH;
      public final int ROHCORIIHHRHIHIOHCIICOHOIOHOIO;
      public final String segment;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2, String var3) {
         this.RCIRHROHIIIIOIHRHIICHORRROOOIH = var1;
         this.ROHCORIIHHRHIHIOHCIICOHOIOHOIO = var2;
         this.segment = var3;
      }
   }
}
