package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map.Entry;

public class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH
   extends com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements Serializable {
   private static final long serialVersionUID = 1L;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR _nameTransformer;

   public RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var2
   ) {
      super(var1);
      this._nameTransformer = var2;
   }

   protected RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var3
   ) {
      super(var1, var3);
      this._nameTransformer = var2;
   }

   public RCIRIOHCCOHCHIHOHIORCIIRCCIIOH rename(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1
   ) {
      String var2 = this._name.getValue();
      String var3 = var1.HIICCIHHOOICHCIRIHIICHIOOIOIOI(var2);
      var1 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, this._nameTransformer
      );
      return this._new(
         var1,
         new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
            var3
         )
      );
   }

   protected RCIRIOHCCOHCHIHOHIORCIIRCCIIOH _new(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var2
   ) {
      return new RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(this, var1, var2);
   }

   @Override
   public boolean isUnwrapping() {
      return true;
   }

   @Override
   public void serializeAsField(
      Object var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      Object var4 = this.get(var1);
      if (var4 != null) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var5 = this._serializer;
         if (var5 == null) {
            Class var6 = var4.getClass();
            RORCHCRHRCIRHCHROIRCOCCICRHOIR var7 = this._dynamicSerializers;
            var5 = var7.CCIORHHIIICOIHCICHROIRCIRICCHC(var6);
            if (var5 == null) {
               var5 = this._findAndAddDynamic(var7, var6, var3);
            }
         }

         if (this._suppressableValue != null) {
            if (MARKER_FOR_EMPTY == this._suppressableValue) {
               if (var5.isEmpty(var3, var4)) {
                  return;
               }
            } else if (this._suppressableValue.equals(var4)) {
               return;
            }
         }

         if (var4 != var1 || !this._handleSelfReference(var1, var2, var3, var5)) {
            if (!var5.isUnwrappingSerializer()) {
               var2.ORHIICHHOORORCHROCCICIIICCRHHI(this._name);
            }

            if (this._typeSerializer == null) {
               var5.serialize(var4, var2, var3);
            } else {
               var5.serializeWithType(var4, var2, var3, this._typeSerializer);
            }
         }
      }
   }

   @Override
   public void assignSerializer(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<Object> var1
   ) {
      if (var1 != null) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var2 = this._nameTransformer;
         if (var1.isUnwrappingSerializer() && var1 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH) {
            var2 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2, ((HRHRHOIHHCROROIOIRHOCRRIROCIRH)var1).RHIIRRHHIIRHHOHHICIOROOHIOCCII
            );
         }

         var1 = var1.unwrappingSerializer(var2);
      }

      super.assignSerializer(var1);
   }

   @Override
   public void depositSchemaProperty(
      final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC var1,
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var3 = var2.ORHIICHHOORORCHROCCICIIICCRHHI(
            this.getType(), this
         )
         .unwrappingSerializer(this._nameTransformer);
      if (var3.isUnwrappingSerializer()) {
         var3.acceptJsonFormatVisitor(
            new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2
            ) {
               @Override
               public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC OORCIIICCRCICIIOORRCHCROCRHCII(
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1x
               ) {
                  return var1;
               }
            },
            this.getType()
         );
      } else {
         super.depositSchemaProperty(var1, var2);
      }
   }

   @Override
   protected void _depositSchemaProperty(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HRHRHOIHHCROROIOIRHOCRRIROCIRH var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = var2.OIOIHOIRCCORRIHIRRHHOCCHHIOIIO(
         "properties"
      );
      if (var3 != null) {
         Iterator var4 = var3.RRRORRCCICIORRRHIIHRIOOOICOCOH();

         while (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            String var6 = (String)var5.getKey();
            if (this._nameTransformer != null) {
               var6 = this._nameTransformer.HIICCIHHOOICHCIRIHIICHIOOIOIOI(var6);
            }

            var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var6, (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var5.getValue()
            );
         }
      }
   }

   @Override
   protected com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<Object> _findAndAddDynamic(
      RORCHCRHRCIRHCHROIRCOCCICRHOIR var1, Class<?> var2, OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var4;
      if (this._nonTrivialBaseType != null) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var5 = var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this._nonTrivialBaseType, var2
         );
         var4 = var3.ORHIICHHOORORCHROCCICIIICCRHHI(var5, this);
      } else {
         var4 = var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, this);
      }

      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var7 = this._nameTransformer;
      if (var4.isUnwrappingSerializer() && var4 instanceof HRHRHOIHHCROROIOIRHOCRRIROCIRH) {
         var7 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var7, ((HRHRHOIHHCROROIOIRHOCRRIROCIRH)var4).RHIIRRHHIIRHHOHHICIOROOHIOCCII
         );
      }

      var4 = var4.unwrappingSerializer(var7);
      this._dynamicSerializers = this._dynamicSerializers.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var2, var4);
      return var4;
   }
}
