package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

public class CHIOICCRIHCRHRHIOOCOHIOCCCHCRH
   extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI {
   private static final long OOIOCICOOOCRIRCRCOOOOCIIHRHOIO = 1L;
   protected static final String CCOIRIOHIIOORIHHIROIHCCHOHHRII = "message";
   protected static final String HHOIORHIICCRROOIHORCHRIRRRHRCR = "suppressed";
   protected static final String HCHRIRIHRHOOIOIHCCCRHRICHIOCIO = "localizedMessage";

   @Deprecated
   public CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      super(var1);
      this.HIIRHIRIOIRHIHHIHIIOHOCRORHRRH = false;
   }

   public static CHIOICCRIHCRHRHIOOCOHIOCCCHCRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var0,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      return new CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(var1);
   }

   protected CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var2
   ) {
      super(var1, var2);
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<Object> unwrappingDeserializer(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1
   ) {
      return this.getClass() != CHIOICCRIHCRHRHIOOCOHIOCCCHCRH.class ? this : new CHIOICCRIHCRHRHIOOCOHIOCCCHCRH(this, var1);
   }

   @Override
   public Object OCHHHRRCORHOOIICIROCOCIORICCOH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (this.CCCRCRRRIHRIIOROCORIOORHIIIOOR != null) {
         return this.CRROROCORRCIRRHIIORHICIRIHICIH(var1, var2);
      } else if (this.IRHOOIIHCCIHRRIHRCIRHCRHHHHICI != null) {
         return this.COCIHIRCRCOCOCIIRIRCCOHCHIRIOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2, this.IRHOOIIHCCIHRRIHRCIRHCRHHHHICI.deserialize(var1, var2));
      } else if (this.ORCROCHCHIIORRCHIIRIHCHCOROIOH.isAbstract()) {
         return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.handledType(), this.getValueInstantiator(), var1, "abstract type (need to add/enable type information?)"
         );
      } else {
         boolean var3 = this.COCIHIRCRCOCOCIIRIRCCOHCHIRIOH.ORRRIHOCHRRCRRICCOCCHOHHCRICCI();
         boolean var4 = this.COCIHIRCRCOCOCIIRIRCCOHCHIRIOH.OIRRROOOHCOOHOHOHRIOHCCRORHOCR();
         if (!var3 && !var4) {
            return var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.handledType(),
               this.getValueInstantiator(),
               var1,
               "Throwable needs a default constructor, a single-String-arg constructor; or explicit @JsonCreator"
            );
         } else {
            Throwable var5 = null;
            Object[] var6 = null;
            Throwable[] var7 = null;
            int var8 = 0;

            while (
               !var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.END_OBJECT
               )
            ) {
               String var9 = var1.ORCRIOOIIHOCOOHCCROHHRHIROCHHR();
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var10 = this.HIHIICIROHRRIRCOIOIIHHOCIIIIRC
                  .IOOICHRCOCRCHCOOOICCHCHICHCHHH(var9);
               var1.CIORRCRHCOIROOIOICICROIHHICHIO();
               if (var10 != null) {
                  if (var5 != null) {
                     var10.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var2, var5);
                  } else {
                     if (var6 == null) {
                        int var11 = this.HIHIICIROHRRIRCOIOIIHHOCIIIIRC.size();
                        var6 = new Object[var11 + var11];
                     }

                     var6[var8++] = var10;
                     var6[var8++] = var10.CRORHCOICCROICICCIOHROHOCIROOR(var1, var2);
                  }
               } else if ("message".equalsIgnoreCase(var9) && var3) {
                  var5 = (Throwable)this.COCIHIRCRCOCOCIIRIRCCOHCHIRIOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var1.getValueAsString());
               } else if (this.IIOHHHICCHOIHROIHIRCCHIIHCHOHO != null && this.IIOHHHICCHOIHROIHIRCCHIIHCHOHO.contains(var9)) {
                  var1.ICIHCHCRRIOIHIROCCIRIICRRROIRC();
               } else if ("suppressed".equalsIgnoreCase(var9)) {
                  var7 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, Throwable[].class);
               } else if ("localizedMessage".equalsIgnoreCase(var9)) {
                  var1.ICIHCHCRRIOIHIROCCIRIICRRROIRC();
               } else if (this.RCORICOCRHRCOORRCHCCCOHOCCHHRC != null) {
                  this.RCORICOCRHRCOORRCHCCCOHOCCHHRC.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2, var5, var9);
               } else {
                  this.handleUnknownProperty(var1, var2, var5, var9);
               }

               var1.CIORRCRHCOIROOIOICICROIHHICHIO();
            }

            if (var5 == null) {
               if (var3) {
                  var5 = (Throwable)this.COCIHIRCRCOCOCIIRIRCCOHCHIRIOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, null);
               } else {
                  var5 = (Throwable)this.COCIHIRCRCOCOCIIRIRCCOHCHIRIOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2);
               }
            }

            if (var6 != null) {
               byte var14 = 0;

               for (int var16 = var8; var14 < var16; var14 += 2) {
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var18 = (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)var6[var14];
                  var18.set(var5, var6[var14 + 1]);
               }
            }

            if (var7 != null) {
               for (Throwable var12 : var7) {
                  var5.addSuppressed(var12);
               }
            }

            return var5;
         }
      }
   }
}
