package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIICOCHROOOORCCICIOIOHIOCCROHR;
import java.io.Serializable;
import java.lang.annotation.Annotation;

public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR extends CIICOCHROOOORCCICIOIOHIOCCROHR implements Serializable {
   private static final long serialVersionUID = 1L;

   protected OOIOHIROHHHOCIRHHIIIRROOOCHOCR(HORHHICRICRIRORRRICCCOOHOHHIHI var1) {
      super(var1);
   }

   protected OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var1
   ) {
      super(var1.getMetadata());
   }

   protected OOIOHIROHHHOCIRHHIIIRROOOCHOCR(OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1) {
      super(var1);
   }

   @Override
   public abstract String getName();

   @Override
   public abstract RROHRHCCHOHRRRCIOHHIICIRHRICCC getFullName();

   public <A extends Annotation> A findAnnotation(Class<A> var1) {
      Annotation var2 = this.getAnnotation(var1);
      if (var2 == null) {
         var2 = this.getContextAnnotation(var1);
      }

      return (A)var2;
   }

   @Override
   public abstract <A extends Annotation> A getAnnotation(Class<A> var1);

   @Override
   public abstract <A extends Annotation> A getContextAnnotation(Class<A> var1);

   public abstract void serializeAsField(
      Object var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   );

   public abstract void serializeAsOmittedField(
      Object var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   );

   public abstract void serializeAsElement(
      Object var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   );

   public abstract void serializeAsPlaceholder(
      Object var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   );

   @Override
   public abstract void depositSchemaProperty(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   );

   @Deprecated
   public abstract void depositSchemaProperty(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   );
}
