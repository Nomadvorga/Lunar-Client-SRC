package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;

import java.util.Iterator;

public abstract class OHOICORIHCIHIRCCHHCIRHIIICOOIH<T>
   implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   public OHOICORIHCIHIRCCHHCIRHIIICOOIH<T> unwrappingSerializer(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1
   ) {
      return this;
   }

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH<T> replaceDelegatee(OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var1) {
      throw new UnsupportedOperationException();
   }

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> withFilterId(Object var1) {
      return this;
   }

   public abstract void serialize(
      T var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   );

   public void serializeWithType(
      T var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH var4
   ) {
      Class var5 = this.handledType();
      if (var5 == null) {
         var5 = var1.getClass();
      }

      var3.RCOORCCHCORROOCRICIICHHOIOROOI(
         var5, String.format("Type id handling not implemented for type %s (by serializer of type %s)", var5.getName(), this.getClass().getName())
      );
   }

   public Class<T> handledType() {
      return null;
   }

   @Deprecated
   public boolean isEmpty(T var1) {
      return this.isEmpty(null, (T)var1);
   }

   public boolean isEmpty(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, T var2) {
      return var2 == null;
   }

   public boolean usesObjectId() {
      return false;
   }

   public boolean isUnwrappingSerializer() {
      return false;
   }

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> getDelegatee() {
      return null;
   }

   public Iterator<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR> properties() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IOIRORRORHOROOIIOCIIHOIOIOOOOR();
   }

   @Override
   public void acceptJsonFormatVisitor(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      var1.RRIICOOICHCROIHHHOHROHOIOROORH(var2);
   }

   public abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends OHOICORIHCIHIRCCHHCIRHIIICOOIH<Object> {
   }
}
