package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import java.beans.ConstructorProperties;
import java.beans.Transient;

public class CRRCORCHIOCRROCCCHRORCOORCCRCI extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   private final Class<?> HIRRCROHOOCHIHROICOICIIICHCCCO;

   public CRRCORCHIOCRROCCCHRORCOORCCRCI() {
      Class<ConstructorProperties> var1 = Transient.class;
      var1 = ConstructorProperties.class;
      this.HIRRCROHOOCHIHROICOICIIICHCCCO = var1;
   }

   @Override
   public Boolean COIIHHICRRRHRRCHHOIIORHHICIOOO(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      Transient var2 = var1.getAnnotation(Transient.class);
      return var2 != null ? var2.value() : null;
   }

   @Override
   public Boolean OOCOCHORHCRCROHCICCHIIRCHCOIIR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      ConstructorProperties var2 = var1.getAnnotation(ConstructorProperties.class);
      return var2 != null ? Boolean.TRUE : null;
   }

   @Override
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2 = var1.HCHICOROORROROROHRRHCHIOCIIRCI();
      if (var2 != null) {
         ConstructorProperties var3 = var2.getAnnotation(ConstructorProperties.class);
         if (var3 != null) {
            String[] var4 = var3.value();
            int var5 = var1.getIndex();
            if (var5 < var4.length) {
               return RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIRCIRICOHCCRORICCCRHIRHCRCRRR(var4[var5]);
            }
         }
      }

      return null;
   }
}
