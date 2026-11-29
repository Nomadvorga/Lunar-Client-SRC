package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIICOCHROOOORCCICIOIOHIOCCROHR;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORHIICOCCORRHOOCIHRHRCOCRHHOR;

public class OHOICORIHCIHIRCCHHCIRHIIICOOIH extends RORHIICOCCORRHOOCIHRHRCOCRHHOR {
   public OHOICORIHCIHIRCCHHCIRHIIICOOIH() {
      super(Object.class);
   }

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH(Class<?> var1) {
      super(var1);
   }

   @Override
   public void serialize(
      Object var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      if (var3.CRROROCORRCIRRHIIORHICIRIHICIH(COIIHHICRRRHRRCHHOIIORHHICIOOO.FAIL_ON_EMPTY_BEANS)) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var1);
      }

      super.serialize(var1, var2, var3);
   }

   @Override
   public void serializeWithType(
      Object var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH var4
   ) {
      if (var3.CRROROCORRCIRRHIIORHICIRIHICIH(COIIHHICRRRHRRCHHOIIORHHICIOOO.FAIL_ON_EMPTY_BEANS)) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var1);
      }

      super.serializeWithType(var1, var2, var3, var4);
   }

   protected void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Object var2) {
      Class var3 = var2.getClass();
      if (CIICOCHROOOORCCICIOIOHIOCCROHR.ICIOHCIIOHROHIOHOHIHOOIRCHIHCO(var3)) {
         var1.RCOORCCHCORROOCRICIICHHOIOROOI(
            this.handledType(),
            String.format(
               "No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS). This appears to be a native image, in which case you may need to configure reflection for the class that is to be serialized",
               var3.getName()
            )
         );
      } else {
         var1.RCOORCCHCORROOCRICIICHHOIOROOI(
            this.handledType(),
            String.format(
               "No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)",
               var3.getName()
            )
         );
      }
   }
}
