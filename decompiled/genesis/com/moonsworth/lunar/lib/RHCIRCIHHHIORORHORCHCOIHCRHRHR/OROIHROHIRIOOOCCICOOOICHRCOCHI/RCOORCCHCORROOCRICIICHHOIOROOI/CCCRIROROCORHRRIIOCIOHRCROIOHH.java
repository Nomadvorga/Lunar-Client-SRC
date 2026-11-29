package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.File;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class CCCRIROROCORHRRIIOCIOHRCROIOHH implements Serializable {
   private static final long IRIOOIIIHOOCHIRCCHCIICORHCHHHO = 1L;
   protected static final CCCRIROROCORHRRIIOCIOHRCROIOHH OORIIOIOCIRIHCIIRHCCCIORHCCHCI = new CCCRIROROCORHRRIIOCIOHRCROIOHH(false, null);
   public static final int IOHIICCHHOCRICRICIICIHICHCRRRH = 500;
   protected final transient Object RHOIHCOOOCIROHIOROOIHIIHRHROCR;
   protected final int CCCROCRIOCROICOICCCOCRHHRRIHOR;
   protected final int CIOHCIIOIOIOOHIHROCCCHCRRIOCRH;
   protected final boolean CHHRIHHOCOCCHHHCOHCROHCRICRIHR;

   protected CCCRIROROCORHRRIIOCIOHRCROIOHH(boolean var1, Object var2) {
      this(var1, var2, -1, -1);
   }

   protected CCCRIROROCORHRRIIOCIOHRCROIOHH(boolean var1, Object var2, int var3, int var4) {
      this.CHHRIHHOCOCCHHHCOHCROHCRICRIHR = var1;
      this.RHOIHCOOOCIROHIOROOIHIIHRHROCR = var2;
      this.CCCROCRIOCROICOICCCOCRHHRRIHOR = var3;
      this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH = var4;
   }

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH IRCRRIHHCCIHRICRRCOCCHCICIOIOH() {
      return OORIIOIOCIRIHCIIRHCCCIORHCCHCI;
   }

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH OROIHROHIRIOOOCCICOOOICHRCOCHI(boolean var0, Object var1) {
      return new CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1);
   }

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean var0, Object var1, int var2, int var3) {
      return new CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1, var2, var3);
   }

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH ORHIICHHOORORCHROCCICIIICCRHHI(boolean var0, Object var1) {
      return var1 instanceof CCCRIROROCORHRRIIOCIOHRCROIOHH ? (CCCRIROROCORHRRIIOCIOHRCROIOHH)var1 : new CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1);
   }

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH OROOIOIOHIIHICHRCORORHRRIRRRRI(Object var0) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(false, var0);
   }

   private void readObject(ObjectInputStream var1) {
   }

   private void writeObject(ObjectOutputStream var1) {
   }

   protected Object readResolve() {
      return OORIIOIOCIRIHCIIRHCCCIORHCCHCI;
   }

   public boolean CIIHOCIHCCIIIIIHHCCIIORHOCOOCH() {
      return this.CHHRIHHOCOCCHHHCOHCROHCRICRIHR;
   }

   public Object HHIOORHCIOHHIROOOHCCIOCORCHOIR() {
      return this.RHOIHCOOOCIROHIOROOIHIIHRHROCR;
   }

   public int CIOROOOORROOROOICRICOORIOHCRHO() {
      return this.CCCROCRIOCROICOICCCOCRHHRRIHOR;
   }

   public int CIIICCRHOHIICOHORRIOHOOHIRCCOO() {
      return this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH;
   }

   protected int OROOCCOOOHOOIIOIRROIOICOROROII() {
      return 500;
   }

   public String COOOIICRIOIOOCCCIOHHOCRIHOOIIC() {
      return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(new StringBuilder(200)).toString();
   }

   public StringBuilder CIHOHRHCCIIHROIICOIICCHCHRHHOH(StringBuilder var1) {
      Object var2 = this.HHIOORHCIOHHIROOOHCCIOCORCHOIR();
      if (var2 == null) {
         var1.append("UNKNOWN");
         return var1;
      } else {
         Class var3 = var2 instanceof Class ? (Class)var2 : var2.getClass();
         String var4 = var3.getName();
         if (var4.startsWith("java.")) {
            var4 = var3.getSimpleName();
         } else if (var2 instanceof byte[]) {
            var4 = "byte[]";
         } else if (var2 instanceof char[]) {
            var4 = "char[]";
         }

         var1.append('(').append(var4).append(')');
         if (this.CIIHOCIHCCIIIIIHHCCIIORHOCOOCH()) {
            String var5 = " chars";
            int var7 = this.OROOCCOOOHOOIIOIRROIOICOROROII();
            int[] var8 = new int[]{this.CIOROOOORROOROOICRICOORIOHCRHO(), this.CIIICCRHOHIICOHORRIOHOOHIRCCOO()};
            String var6;
            if (var2 instanceof CharSequence) {
               var6 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((CharSequence)var2, var8, var7);
            } else if (var2 instanceof char[]) {
               var6 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((char[])var2, var8, var7);
            } else if (var2 instanceof byte[]) {
               var6 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((byte[])var2, var8, var7);
               var5 = " bytes";
            } else {
               var6 = null;
            }

            if (var6 != null) {
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var6);
               if (var8[1] > var7) {
                  var1.append("[truncated ").append(var8[1] - var7).append(var5).append(']');
               }
            }
         } else if (var2 instanceof byte[]) {
            int var9 = this.CIIICCRHOHIICOHORRIOHOOHIRCCOO();
            if (var9 < 0) {
               var9 = ((byte[])var2).length;
            }

            var1.append('[').append(var9).append(" bytes]");
         }

         return var1;
      }
   }

   protected String RHCIRCIHHHIORORHORCHCOIHCRHRHR(CharSequence var1, int[] var2, int var3) {
      this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var1.length());
      int var4 = var2[0];
      int var5 = Math.min(var2[1], var3);
      return var1.subSequence(var4, var4 + var5).toString();
   }

   protected String RHCIRCIHHHIORORHORCHCOIHCRHRHR(char[] var1, int[] var2, int var3) {
      this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var1.length);
      int var4 = var2[0];
      int var5 = Math.min(var2[1], var3);
      return new String(var1, var4, var5);
   }

   protected String RHCIRCIHHHIORORHORCHCOIHCRHRHR(byte[] var1, int[] var2, int var3) {
      this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var1.length);
      int var4 = var2[0];
      int var5 = Math.min(var2[1], var3);
      return new String(var1, var4, var5, StandardCharsets.UTF_8);
   }

   protected void OROIHROHIRIOOOCCICOOOICHRCOCHI(int[] var1, int var2) {
      int var3 = var1[0];
      if (var3 < 0) {
         var3 = 0;
      } else if (var3 >= var2) {
         var3 = var2;
      }

      var1[0] = var3;
      int var4 = var1[1];
      int var5 = var2 - var3;
      if (var4 < 0 || var4 > var5) {
         var1[1] = var5;
      }
   }

   protected int CIHOHRHCCIIHROIICOIICCHCHRHHOH(StringBuilder var1, String var2) {
      var1.append('"');
      int var3 = 0;

      for (int var4 = var2.length(); var3 < var4; var3++) {
         char var5 = var2.charAt(var3);
         if (!Character.isISOControl(var5) || !this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var5)) {
            var1.append(var5);
         }
      }

      var1.append('"');
      return var2.length();
   }

   protected boolean CIHOHRHCCIIHROIICOIICCHCHRHHOH(StringBuilder var1, int var2) {
      if (var2 != 13 && var2 != 10) {
         var1.append('\\');
         var1.append('u');
         var1.append(ORHIICHHOORORCHROCCICIIICCRHHI.RIROHIIIHIORRCORRIRHCIIOIOCIIO(var2 >> 12 & 15));
         var1.append(ORHIICHHOORORCHROCCICIIICCRHHI.RIROHIIIHIORRCORRIRHCIIOIOCIIO(var2 >> 8 & 15));
         var1.append(ORHIICHHOORORCHROCCICIIICCRHHI.RIROHIIIHIORRCORRIRHCIIOIOCIIO(var2 >> 4 & 15));
         var1.append(ORHIICHHOORORCHROCCICIIICCRHHI.RIROHIIIHIORRCORRIRHCIIOIOCIIO(var2 & 15));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (!(var1 instanceof CCCRIROROCORHRRIIOCIOHRCROIOHH)) {
         return false;
      } else {
         CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = (CCCRIROROCORHRRIIOCIOHRCROIOHH)var1;
         if (this.CCCROCRIOCROICOICCCOCRHHRRIHOR == var2.CCCROCRIOCROICOICCCOCRHHRRIHOR
            && this.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH == var2.CIOHCIIOIOIOOHIHROCCCHCRRIOCRH) {
            Object var3 = var2.RHOIHCOOOCIROHIOROOIHIIHRHROCR;
            if (this.RHOIHCOOOCIROHIOROOIHIIHRHROCR == null) {
               return var3 == null;
            } else if (var3 == null) {
               return false;
            } else {
               return !(this.RHOIHCOOOCIROHIOROOIHIIHRHROCR instanceof File)
                     && !(this.RHOIHCOOOCIROHIOROOIHIIHRHROCR instanceof URL)
                     && !(this.RHOIHCOOOCIROHIOROOIHIIHRHROCR instanceof URI)
                  ? this.RHOIHCOOOCIROHIOROOIHIIHRHROCR == var2.RHOIHCOOOCIROHIOROOIHIIHRHROCR
                  : this.RHOIHCOOOCIROHIOROOIHIIHRHROCR.equals(var3);
            }
         } else {
            return false;
         }
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.RHOIHCOOOCIROHIOROOIHIIHRHROCR);
   }
}
