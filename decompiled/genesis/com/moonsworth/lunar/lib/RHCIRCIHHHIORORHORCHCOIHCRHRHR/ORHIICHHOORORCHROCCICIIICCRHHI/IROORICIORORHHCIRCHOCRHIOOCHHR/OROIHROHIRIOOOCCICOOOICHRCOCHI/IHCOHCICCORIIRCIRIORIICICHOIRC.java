package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC<T>
   extends CHIOICCRIHCRHRHIOOCOHIOCCCHCRH<T>
   implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH {
   protected final Boolean HIORCCRRHIORHCIRCHCRCRHICHRIHC;
   protected final DateFormat OCOIOIRHORIRRHIIIIRCHCCHOHRIRC;
   protected final AtomicReference<DateFormat> CCIHCHICORHHIHRCCOROOOORIHOOOI;

   protected IHCOHCICCORIIRCIRIORIICICHOIRC(Class<T> var1, Boolean var2, DateFormat var3) {
      super(var1);
      this.HIORCCRRHIORHCIRCHCRCRHICHRIHC = var2;
      this.OCOIOIRHORIRRHIIIIRCHCCHOHRIRC = var3;
      this.CCIHCHICORHHIHRCCOROOOORIHOOOI = var3 == null ? null : new AtomicReference<>();
   }

   public abstract IHCOHCICCORIIRCIRIORIICICHOIRC<T> OROIHROHIRIOOOCCICOOOICHRCOCHI(Boolean var1, DateFormat var2);

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> createContextual(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = this.findFormatOverrides(
         var1, var2, this.handledType()
      );
      if (var3 == null) {
         return this;
      } else {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI var4 = var3.CCCIOHROCCIOCIROCHOHIRHIHCIORO();
         if (var4.isNumeric()) {
            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(Boolean.TRUE, null);
         } else if (var3.CHRICHCRCRCHRIROOHCCRRHHICIHHO()) {
            Locale var12 = var3.OROCOROCCCCHIROIOOOHHOROCIHOIO() ? var3.getLocale() : var1.getLocale();
            SimpleDateFormat var13 = new SimpleDateFormat(var3.getPattern(), var12);
            TimeZone var14 = var3.ORHRROCIROHCOHICOCIHIRRCHHCCOO() ? var3.getTimeZone() : var1.getTimeZone();
            var13.setTimeZone(var14);
            return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(Boolean.FALSE, var13);
         } else {
            boolean var5 = var3.OROCOROCCCCHIROIOOOHHOROCIHOIO();
            boolean var6 = var3.ORHRROCIROHCOHICOCIHIRRCHHCCOO();
            boolean var7 = var4
               == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.STRING;
            if (!var5 && !var6 && !var7) {
               return this;
            } else {
               DateFormat var8 = var1.HRIIOIIIRCHHCIIRCOHHHRCROOHCOH().HOIORCOICCCCIIOOOIRIHHCHOIOHRR();
               if (var8 instanceof com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO
                  )
                {
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO var16 = (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.HCCOHCHROCCHIOOHCORCHCOORICRIO)var8;
                  if (var3.OROCOROCCCCHIROIOOOHHOROCIHOIO()) {
                     var16 = var16.OCHHHRRCORHOOIICIROCOCIORICCOH(var3.getLocale());
                  }

                  if (var3.ORHRROCIROHCOHICOCIHIRRCHHCCOO()) {
                     var16 = var16.CRRCORCHIOCRROCCCHRORCOORCCRCI(var3.getTimeZone());
                  }

                  return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(Boolean.FALSE, var16);
               } else {
                  if (!(var8 instanceof SimpleDateFormat)) {
                     var1.RCOORCCHCORROOCRICIICHHOIOROOI(
                        this.handledType(),
                        String.format(
                           "Configured `DateFormat` (%s) not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`", var8.getClass().getName()
                        )
                     );
                  }

                  SimpleDateFormat var9 = (SimpleDateFormat)var8;
                  if (var5) {
                     var9 = new SimpleDateFormat(var9.toPattern(), var3.getLocale());
                  } else {
                     var9 = (SimpleDateFormat)var9.clone();
                  }

                  TimeZone var10 = var3.getTimeZone();
                  boolean var11 = var10 != null && !var10.equals(var9.getTimeZone());
                  if (var11) {
                     var9.setTimeZone(var10);
                  }

                  return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(Boolean.FALSE, var9);
               }
            }
         }
      }
   }

   @Override
   public boolean isEmpty(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, T var2) {
      return false;
   }

   protected abstract long ORICOROHOHIRHIIRCHRHCHIICRORHH(T var1);

   @Deprecated
   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH getSchema(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Type var2
   ) {
      return this.createSchemaNode(this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1) ? "number" : "string", true);
   }

   @Override
   public void acceptJsonFormatVisitor(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1.RHOOIHIROICHHIOIHOIIIHHIIOHOCR()));
   }

   @Override
   public abstract void serialize(
      T var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   );

   protected boolean RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1
   ) {
      if (this.HIORCCRRHIORHCIRCHCRCRHICHRIHC != null) {
         return this.HIORCCRRHIORHCIRCHCRCRHICHRIHC;
      } else if (this.OCOIOIRHORIRRHIIIIRCHCCHOHRIRC == null) {
         if (var1 != null) {
            return var1.CRROROCORRCIRRHIIORHICIRIHICIH(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.WRITE_DATES_AS_TIMESTAMPS
            );
         } else {
            throw new IllegalArgumentException("Null SerializerProvider passed for " + this.handledType().getName());
         }
      } else {
         return false;
      }
   }

   protected void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2,
      boolean var3
   ) {
      if (var3) {
         this.visitIntFormat(
            var1,
            var2,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.LONG,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR.UTC_MILLISEC
         );
      } else {
         this.visitStringFormat(
            var1,
            var2,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.IROORICIORORHHCIRCHOCRHIOOCHHR.DATE_TIME
         );
      }
   }

   protected void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Date var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      if (this.OCOIOIRHORIRRHIIIIRCHCCHOHRIRC == null) {
         var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      } else {
         DateFormat var4 = this.CCIHCHICORHHIHRCCOROOOORIHOOOI.getAndSet(null);
         if (var4 == null) {
            var4 = (DateFormat)this.OCOIOIRHORIRRHIIIIRCHCCHOHRIRC.clone();
         }

         var2.writeString(var4.format(var1));
         this.CCIHCHICORHHIHRCCOROOOORIHOOOI.compareAndSet(null, var4);
      }
   }
}
