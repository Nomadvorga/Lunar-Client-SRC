package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HCCOHCHROCCHIOOHCORCHCOORICRIO extends DateFormat {
   protected static final String IHIOHRRHCOROCRHCIRCRHORHHCOOHC = "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d";
   protected static final Pattern OCIHIIIIOCHHCOCOCIOOHCHOHHCCIO = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");
   protected static final Pattern HRICRHIHIRHHOORHIIOCOCOORRHIOI;
   public static final String OCRIORRHOHRCHCCOHCIROHRIHOCOHH = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
   protected static final String HOHCHIOHROHHRHRIIIOOHCHOIRIOIR = "yyyy-MM-dd";
   protected static final String HCROROHCICIICROCROHHOOORHIOOHC = "EEE, dd MMM yyyy HH:mm:ss zzz";
   protected static final String[] HCCRCOHORIIOHRCHCIOOCHOHRCOOIO;
   protected static final TimeZone OOHHICCCRIHIOHHRRRHCHOHCOCIRHI;
   protected static final Locale RIHOCOOIRHROOHHOIHHHIHRIIRIRHC;
   protected static final DateFormat RCCCRCIORRRHRHHROIOIIRRCHIHOII;
   public static final HCCOHCHROCCHIOOHCORCHCOORICRIO ICCHOORCHHRHICOIOOHIRROICCOHHH;
   protected static final Calendar IRCOIRHCCHOIIRRCRRHIOIRIOCCICO;
   protected transient TimeZone CHIOICCHCOCCIIRRRCRCCIIOOIIIIR;
   protected final Locale CRHIOOCHCOOICRIHIICHRORHRORRRC;
   protected Boolean RHCCCCIOROHIIRRIOOIOHCOCOOIHOO;
   private transient Calendar OIHOOOOIIHRIOOHOOCOCOCHICRIOOO;
   private transient DateFormat RRIHRCOCHCCHICHRIHROHOHHIRHIRC;
   private boolean CIHOIIRHIOOHHRIRHIRHORICIRIRRI = true;

   public HCCOHCHROCCHIOOHCORCHCOORICRIO() {
      this.CRHIOOCHCOOICRIHIICHRORHRORRRC = RIHOCOOIRHROOHHOIHHHIHRIIRIRHC;
   }

   @Deprecated
   public HCCOHCHROCCHIOOHCORCHCOORICRIO(TimeZone var1, Locale var2) {
      this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR = var1;
      this.CRHIOOCHCOOICRIHIICHRORHRORRRC = var2;
   }

   protected HCCOHCHROCCHIOOHCORCHCOORICRIO(TimeZone var1, Locale var2, Boolean var3) {
      this(var1, var2, var3, false);
   }

   protected HCCOHCHROCCHIOOHCORCHCOORICRIO(TimeZone var1, Locale var2, Boolean var3, boolean var4) {
      this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR = var1;
      this.CRHIOOCHCOOICRIHIICHRORHRORRRC = var2;
      this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO = var3;
      this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI = var4;
   }

   public static TimeZone OCCRIRCHCCORHCOCCCOIROOHOOCCOR() {
      return OOHHICCCRIHIOHHRRRHCHOHCOCIRHI;
   }

   public HCCOHCHROCCHIOOHCORCHCOORICRIO CRRCORCHIOCRROCCCHRORCOORCCRCI(TimeZone var1) {
      if (var1 == null) {
         var1 = OOHHICCCRIHIOHHRRRHCHOHCOCIRHI;
      }

      return var1 != this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR && !var1.equals(this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR)
         ? new HCCOHCHROCCHIOOHCORCHCOORICRIO(
            var1, this.CRHIOOCHCOOICRIHIICHRORHRORRRC, this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO, this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI
         )
         : this;
   }

   public HCCOHCHROCCHIOOHCORCHCOORICRIO OCHHHRRCORHOOIICIROCOCIORICCOH(Locale var1) {
      return var1.equals(this.CRHIOOCHCOOICRIHIICHRORHRORRRC)
         ? this
         : new HCCOHCHROCCHIOOHCORCHCOORICRIO(
            this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR, var1, this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO, this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI
         );
   }

   public HCCOHCHROCCHIOOHCORCHCOORICRIO ICRCIICHCHRORCHIHHCRCCICRIIOII(Boolean var1) {
      return HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(var1, this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO)
         ? this
         : new HCCOHCHROCCHIOOHCORCHCOORICRIO(
            this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR, this.CRHIOOCHCOOICRIHIICHRORHRORRRC, var1, this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI
         );
   }

   public HCCOHCHROCCHIOOHCORCHCOORICRIO RHOHOCICIHIIRRHIHCCCOOIRIIRRHC(boolean var1) {
      return this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI == var1
         ? this
         : new HCCOHCHROCCHIOOHCORCHCOORICRIO(
            this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR, this.CRHIOOCHCOOICRIHIICHRORHRORRRC, this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO, var1
         );
   }

   public HCCOHCHROCCHIOOHCORCHCOORICRIO CIRHIOOROOOORHHIOIOOHRRRROIHHR() {
      return new HCCOHCHROCCHIOOHCORCHCOORICRIO(
         this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR, this.CRHIOOCHCOOICRIHIICHRORHRORRRC, this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO, this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI
      );
   }

   @Deprecated
   public static DateFormat RHCIRCIHHHIORORHORCHCOIHCRHRHR(TimeZone var0, Locale var1) {
      SimpleDateFormat var2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX", var1);
      var2.setTimeZone(OOHHICCCRIHIOHHRRRHCHOHCOCIRHI);
      return var2;
   }

   @Deprecated
   public static DateFormat OROIHROHIRIOOOCCICOOOICHRCOCHI(TimeZone var0, Locale var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCCCRCIORRRHRHHROIOIIRRCHIHOII, "EEE, dd MMM yyyy HH:mm:ss zzz", var0, var1, null);
   }

   @Override
   public TimeZone getTimeZone() {
      return this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR;
   }

   @Override
   public void setTimeZone(TimeZone var1) {
      if (!var1.equals(this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR)) {
         this.IRIROIOCIOHIIORHHRRHCOHCRRCCRR();
         this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR = var1;
      }
   }

   @Override
   public void setLenient(boolean var1) {
      Boolean var2 = var1;
      if (!HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(var2, this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO)) {
         this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO = var2;
         this.IRIROIOCIOHIIORHHRRHCOHCRRCCRR();
      }
   }

   @Override
   public boolean isLenient() {
      return this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO == null || this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO;
   }

   public boolean ORICRICOOHHORIIORRRIRIOORCHCHO() {
      return this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI;
   }

   @Override
   public Date parse(String var1) {
      var1 = var1.trim();
      ParsePosition var2 = new ParsePosition(0);
      Date var3 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         StringBuilder var4 = new StringBuilder();

         for (String var8 : HCCRCOHORIIOHRCHCIOOCHOHRCOOIO) {
            if (var4.length() > 0) {
               var4.append("\", \"");
            } else {
               var4.append('"');
            }

            var4.append(var8);
         }

         var4.append('"');
         throw new ParseException(
            String.format("Cannot parse date \"%s\": not compatible with any of standard forms (%s)", var1, var4.toString()), var2.getErrorIndex()
         );
      }
   }

   @Override
   public Date parse(String var1, ParsePosition var2) {
      try {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      } catch (ParseException var4) {
         return null;
      }
   }

   protected Date RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, ParsePosition var2) {
      if (this.IIOROROIIRHHCRICOIIOICHIHIRRRR(var1)) {
         return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2);
      } else {
         int var3 = var1.length();

         while (--var3 >= 0) {
            char var4 = var1.charAt(var3);
            if ((var4 < '0' || var4 > '9') && (var3 > 0 || var4 != '-')) {
               break;
            }
         }

         return var3 >= 0
               || var1.charAt(0) != '-'
                  && !com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.RRIICOOICHCROIHHHOHROHOIOROORH(
                     var1, false
                  )
            ? this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, var2)
            : this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2);
      }
   }

   @Override
   public StringBuffer format(Date var1, StringBuffer var2, FieldPosition var3) {
      TimeZone var4 = this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR;
      if (var4 == null) {
         var4 = OOHHICCCRIHIOHHRRRHCHOHCOCIRHI;
      }

      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, this.CRHIOOCHCOOICRIHIICHRORHRORRRC, var1, var2);
      return var2;
   }

   protected void RHCIRCIHHHIORORHORCHCOIHCRHRHR(TimeZone var1, Locale var2, Date var3, StringBuffer var4) {
      Calendar var5 = this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1);
      var5.setTime(var3);
      int var6 = var5.get(1);
      if (var5.get(0) == 0) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var6);
      } else {
         if (var6 > 9999) {
            var4.append('+');
         }

         CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4, var6);
      }

      var4.append('-');
      OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var5.get(2) + 1);
      var4.append('-');
      OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var5.get(5));
      var4.append('T');
      OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var5.get(11));
      var4.append(':');
      OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var5.get(12));
      var4.append(':');
      OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var5.get(13));
      var4.append('.');
      ORHIICHHOORORCHROCCICIIICCRHHI(var4, var5.get(14));
      int var7 = var1.getOffset(var5.getTimeInMillis());
      if (var7 != 0) {
         int var8 = Math.abs(var7 / 60000 / 60);
         int var9 = Math.abs(var7 / 60000 % 60);
         var4.append((char)(var7 < 0 ? '-' : '+'));
         OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var8);
         if (this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI) {
            var4.append(':');
         }

         OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var9);
      } else if (this.CIHOIIRHIOOHHRIRHIRHORICIRIRRI) {
         var4.append("+00:00");
      } else {
         var4.append("+0000");
      }
   }

   protected void RHCIRCIHHHIORORHORCHCOIHCRHRHR(StringBuffer var1, int var2) {
      if (var2 == 1) {
         var1.append("+0000");
      } else {
         int var3 = var2 - 1;
         var1.append('-');
         CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var3);
      }
   }

   private static void OROIHROHIRIOOOCCICOOOICHRCOCHI(StringBuffer var0, int var1) {
      int var2 = var1 / 10;
      if (var2 == 0) {
         var0.append('0');
      } else {
         var0.append((char)(48 + var2));
         var1 -= 10 * var2;
      }

      var0.append((char)(48 + var1));
   }

   private static void ORHIICHHOORORCHROCCICIIICCRHHI(StringBuffer var0, int var1) {
      int var2 = var1 / 100;
      if (var2 == 0) {
         var0.append('0');
      } else {
         var0.append((char)(48 + var2));
         var1 -= var2 * 100;
      }

      OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1);
   }

   private static void CIHOHRHCCIIHROIICOIICCHCHRHHOH(StringBuffer var0, int var1) {
      int var2 = var1 / 100;
      if (var2 == 0) {
         var0.append('0').append('0');
      } else {
         if (var2 > 99) {
            var0.append(var2);
         } else {
            OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var2);
         }

         var1 -= 100 * var2;
      }

      OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1);
   }

   @Override
   public String toString() {
      return String.format(
         "DateFormat %s: (timezone: %s, locale: %s, lenient: %s)",
         this.getClass().getName(),
         this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR,
         this.CRHIOOCHCOOICRIHIICHRORHRORRRC,
         this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO
      );
   }

   public String toPattern() {
      StringBuilder var1 = new StringBuilder(100);
      var1.append("[one of: '").append("yyyy-MM-dd'T'HH:mm:ss.SSSX").append("', '").append("EEE, dd MMM yyyy HH:mm:ss zzz").append("' (");
      var1.append(Boolean.FALSE.equals(this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO) ? "strict" : "lenient").append(")]");
      return var1.toString();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 == this;
   }

   @Override
   public int hashCode() {
      return System.identityHashCode(this);
   }

   protected boolean IIOROROIIRHHCRICOIIOICHIHIRRRR(String var1) {
      return var1.length() >= 7
         && Character.isDigit(var1.charAt(0))
         && Character.isDigit(var1.charAt(3))
         && var1.charAt(4) == '-'
         && Character.isDigit(var1.charAt(5));
   }

   private Date OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, ParsePosition var2) {
      long var3;
      try {
         var3 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.IHCOHCICCORIIRCIRIORIICICHOIRC.IHCORRORHIHIROCRCICOCHIOOORRHC(
            var1
         );
      } catch (NumberFormatException var6) {
         throw new ParseException(String.format("Timestamp value %s out of 64-bit value range", var1), var2.getErrorIndex());
      }

      return new Date(var3);
   }

   protected Date ORHIICHHOORORCHROCCICIIICCRHHI(String var1, ParsePosition var2) {
      try {
         return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var2);
      } catch (IllegalArgumentException var4) {
         throw new ParseException(String.format("Cannot parse date \"%s\", problem: %s", var1, var4.getMessage()), var2.getErrorIndex());
      }
   }

   protected Date CIHOHRHCCIIHROIICOIICCHCHRHHOH(String var1, ParsePosition var2) {
      int var3 = var1.length();
      TimeZone var4 = OOHHICCCRIHIOHHRRRHCHOHCOCIRHI;
      if (this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR != null && 'Z' != var1.charAt(var3 - 1)) {
         var4 = this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR;
      }

      Calendar var5 = this.OCHHHRRCORHOOIICIROCOCIORICCOH(var4);
      var5.clear();
      String var6;
      if (var3 <= 10) {
         Matcher var7 = OCIHIIIIOCHHCOCOCIOOHCHOHHCCIO.matcher(var1);
         if (var7.matches()) {
            int var8 = OIICHOCICCIICIIOIHCCORIRCCRCHO(var1, 0);
            int var9 = OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, 5) - 1;
            int var10 = OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, 8);
            var5.set(var8, var9, var10, 0, 0, 0);
            var5.set(14, 0);
            return var5.getTime();
         }

         var6 = "yyyy-MM-dd";
      } else {
         Matcher var19 = HRICRHIHIRHHOORHIIOCOCOORRHIOI.matcher(var1);
         if (var19.matches()) {
            int var20 = var19.start(2);
            int var22 = var19.end(2);
            int var24 = var22 - var20;
            if (var24 > 1) {
               int var11 = OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, var20 + 1) * 3600;
               if (var24 >= 5) {
                  var11 += OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, var22 - 2) * 60;
               }

               if (var1.charAt(var20) == '-') {
                  var11 *= -1000;
               } else {
                  var11 *= 1000;
               }

               var5.set(15, var11);
               var5.set(16, 0);
            }

            int var26 = OIICHOCICCIICIIOIHCCORIRCCRCHO(var1, 0);
            int var12 = OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, 5) - 1;
            int var13 = OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, 8);
            int var14 = OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, 11);
            int var15 = OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, 14);
            int var16;
            if (var3 > 16 && var1.charAt(16) == ':') {
               var16 = OHORHHIOCCIRHRCORCIRCIOCHICHRO(var1, 17);
            } else {
               var16 = 0;
            }

            var5.set(var26, var12, var13, var14, var15, var16);
            var20 = var19.start(1) + 1;
            var22 = var19.end(1);
            int var17 = 0;
            if (var20 >= var22) {
               var5.set(14, 0);
            } else {
               var17 = 0;
               int var18 = var22 - var20;
               switch (var18) {
                  default:
                     if (var18 > 9) {
                        throw new ParseException(
                           String.format(
                              "Cannot parse date \"%s\": invalid fractional seconds '%s'; can use at most 9 digits", var1, var19.group(1).substring(1)
                           ),
                           var20
                        );
                     }
                  case 3:
                     var17 += var1.charAt(var20 + 2) - '0';
                  case 2:
                     var17 += 10 * (var1.charAt(var20 + 1) - '0');
                  case 1:
                     var17 += 100 * (var1.charAt(var20) - '0');
                  case 0:
                     var5.set(14, var17);
               }
            }

            return var5.getTime();
         }

         var6 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
      }

      throw new ParseException(
         String.format(
            "Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", var1, var6, this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO
         ),
         0
      );
   }

   private static int OIICHOCICCIICIIOIHCCORIRCCRCHO(String var0, int var1) {
      return 1000 * (var0.charAt(var1) - 48) + 100 * (var0.charAt(var1 + 1) - 48) + 10 * (var0.charAt(var1 + 2) - 48) + (var0.charAt(var1 + 3) - 48);
   }

   private static int OHORHHIOCCIRHRCORCIRCIOCHICHRO(String var0, int var1) {
      return 10 * (var0.charAt(var1) - 48) + (var0.charAt(var1 + 1) - 48);
   }

   protected Date CCCRIROROCORHRRIIOCIOHRCROIOHH(String var1, ParsePosition var2) {
      if (this.RRIHRCOCHCCHICHRIHROHOHHIRHIRC == null) {
         this.RRIHRCOCHCCHICHRIHROHOHHIRHIRC = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            RCCCRCIORRRHRHHROIOIIRRCHIHOII,
            "EEE, dd MMM yyyy HH:mm:ss zzz",
            this.CHIOICCHCOCCIIRRRCRCCIIOOIIIIR,
            this.CRHIOOCHCOOICRIHIICHRORHRORRRC,
            this.RHCCCCIOROHIIRRIOOIOHCOCOOIHOO
         );
      }

      return this.RRIHRCOCHCCHICHRIHROHOHHIRHIRC.parse(var1, var2);
   }

   private static final DateFormat RHCIRCIHHHIORORHORCHCOIHCRHRHR(DateFormat var0, String var1, TimeZone var2, Locale var3, Boolean var4) {
      if (!var3.equals(RIHOCOOIRHROOHHOIHHHIHRIIRIRHC)) {
         var0 = new SimpleDateFormat(var1, var3);
         var0.setTimeZone(var2 == null ? OOHHICCCRIHIOHHRRRHCHOHCOCIRHI : var2);
      } else {
         var0 = (DateFormat)var0.clone();
         if (var2 != null) {
            var0.setTimeZone(var2);
         }
      }

      if (var4 != null) {
         var0.setLenient(var4);
      }

      return var0;
   }

   protected void IRIROIOCIOHIIORHHRRHCOHCRRCCRR() {
      this.RRIHRCOCHCCHICHRIHROHOHHIRHIRC = null;
   }

   protected Calendar OCHHHRRCORHOOIICIROCOCIORICCOH(TimeZone var1) {
      Calendar var2 = this.OIHOOOOIIHRIOOHOOCOCOCHICRIOOO;
      if (var2 == null) {
         this.OIHOOOOIIHRIOOHOOCOCOCHICRIOOO = var2 = (Calendar)IRCOIRHCCHOIIRRCRRHIOIRIOCCICO.clone();
      }

      if (!var2.getTimeZone().equals(var1)) {
         var2.setTimeZone(var1);
      }

      var2.setLenient(this.isLenient());
      return var2;
   }

   protected static <T> boolean HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(T var0, T var1) {
      return var0 == var1 ? true : var0 != null && var0.equals(var1);
   }

   static {
      Object var0 = null;

      try {
         var0 = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
      } catch (Exception var2) {
         throw new RuntimeException(var2);
      }

      HRICRHIHIRHHOORHIIOCOCOORRHIOI = (Pattern)var0;
      HCCRCOHORIIOHRCHCIOOCHOHRCOOIO = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
      OOHHICCCRIHIOHHRRRHCHOHCOCIRHI = TimeZone.getTimeZone("UTC");
      RIHOCOOIRHROOHHOIHHHIHRIIRIRHC = Locale.US;
      RCCCRCIORRRHRHHROIOIIRRCHIHOII = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", RIHOCOOIRHROOHHOIHHHIHRIIRIRHC);
      RCCCRCIORRRHRHHROIOIIRRCHIHOII.setTimeZone(OOHHICCCRIHIOHHRRRHCHOHCOCIRHI);
      ICCHOORCHHRHICOIOOHIRROICCOHHH = new HCCOHCHROCCHIOOHCORCHCOORICRIO();
      IRCOIRHCCHOIIRRCRRHIOIRIOCCICO = new GregorianCalendar(OOHHICCCRIHIOHHRRRHCHOHCOCIRHI, RIHOCOOIRHROOHHOIHHHIHRIIRIRHC);
   }
}
