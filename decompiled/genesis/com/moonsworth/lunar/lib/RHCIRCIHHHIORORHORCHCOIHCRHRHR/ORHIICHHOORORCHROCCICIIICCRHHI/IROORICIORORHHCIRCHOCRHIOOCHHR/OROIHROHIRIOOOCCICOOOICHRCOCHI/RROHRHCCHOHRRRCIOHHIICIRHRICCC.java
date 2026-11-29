package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

public abstract class RROHRHCCHOHRRRCIOHHIICIRHRICCC<T>
   extends HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>
   implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH {
   private static final long serialVersionUID = 1L;
   public static final Object MARKER_FOR_EMPTY = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NON_EMPTY;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI _referredType;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH _property;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH _valueTypeSerializer;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<Object> _valueSerializer;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR _unwrapper;
   protected transient com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR _dynamicSerializers;
   protected final Object _suppressableValue;
   protected final boolean _suppressNulls;

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RORCHCRHRCIRHCHROIRCOCCICRHOIR var1,
      boolean var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<Object> var4
   ) {
      super(var1);
      this._referredType = var1.HCIHRIRCHRROIHOHORICCCCCCOHCII();
      this._property = null;
      this._valueTypeSerializer = var3;
      this._valueSerializer = var4;
      this._unwrapper = null;
      this._suppressableValue = null;
      this._suppressNulls = false;
      this._dynamicSerializers = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RROHOIIROCORRRCCICIOORCIHIRHRC();
   }

   protected RROHRHCCHOHRRRCIOHHIICIRHRICCC(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC<?> var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var4,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var5,
      Object var6,
      boolean var7
   ) {
      super(var1);
      this._referredType = var1._referredType;
      this._dynamicSerializers = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RROHOIIROCORRRCCICIOORCIHIRHRC();
      this._property = var2;
      this._valueTypeSerializer = var3;
      this._valueSerializer = var4;
      this._unwrapper = var5;
      this._suppressableValue = var6;
      this._suppressNulls = var7;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<T> unwrappingSerializer(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var1
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var2 = this._valueSerializer;
      if (var2 != null) {
         var2 = var2.unwrappingSerializer(var1);
         if (var2 == this._valueSerializer) {
            return this;
         }
      }

      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var3 = this._unwrapper
            == null
         ? var1
         : com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1, this._unwrapper
         );
      return this._valueSerializer == var2 && this._unwrapper == var3 ? this : this.withResolved(this._property, this._valueTypeSerializer, var2, var3);
   }

   protected abstract RROHRHCCHOHRRRCIOHHIICIRHRICCC<T> withResolved(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var4
   );

   public abstract RROHRHCCHOHRRRCIOHHIICIRHRICCC<T> withContentInclusion(Object var1, boolean var2);

   protected abstract boolean _isValuePresent(T var1);

   protected abstract Object _getReferenced(T var1);

   protected abstract Object _getReferencedIfPresent(T var1);

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> createContextual(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH var3 = this._valueTypeSerializer;
      if (var3 != null) {
         var3 = var3.RCOORCCHCORROOCRICIICHHOIOROOI(var2);
      }

      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var4 = this.findAnnotatedContentSerializer(
         var1, var2
      );
      if (var4 == null) {
         var4 = this._valueSerializer;
         if (var4 == null) {
            if (this._useStatic(var1, var2, this._referredType)) {
               var4 = this._findSerializer(var1, this._referredType, var2);
            }
         } else {
            var4 = var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var2);
         }
      }

      RROHRHCCHOHRRRCIOHHIICIRHRICCC var5;
      if (this._property == var2 && this._valueTypeSerializer == var3 && this._valueSerializer == var4) {
         var5 = this;
      } else {
         var5 = this.withResolved(var2, var3, var4, this._unwrapper);
      }

      if (var2 != null) {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = var2.findPropertyInclusion(
            var1.HRIIOIIIRCHHCIIRCOHHHRCROOHCOH(), this.handledType()
         );
         if (var6 != null) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = var6.OICHRROIIRIOCIHIRRCHOCOHOOHOCR();
            if (var7
               != com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USE_DEFAULTS
               )
             {
               Object var8;
               boolean var9;
               switch (var7) {
                  case NON_DEFAULT:
                     var8 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RIOIRIHCHROIIIOOROCHIHCCHIHIIC(
                        this._referredType
                     );
                     var9 = true;
                     if (var8 != null && var8.getClass().isArray()) {
                        var8 = com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.OOOICROORRRIICCRROORCOORHICIOH(
                           var8
                        );
                     }
                     break;
                  case NON_ABSENT:
                     var9 = true;
                     var8 = this._referredType.OHOIIRRICRRRIHRCOHIIIHCIROCROR() ? MARKER_FOR_EMPTY : null;
                     break;
                  case NON_EMPTY:
                     var9 = true;
                     var8 = MARKER_FOR_EMPTY;
                     break;
                  case CUSTOM:
                     var8 = var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, var6.RICROOCHCRHIHHROCIRCHOCIOHHRHR());
                     if (var8 == null) {
                        var9 = true;
                     } else {
                        var9 = var1.OCHHRRRRIIOHRHOIOIOCROICCRCCOC(var8);
                     }
                     break;
                  case NON_NULL:
                     var8 = null;
                     var9 = true;
                     break;
                  case ALWAYS:
                  default:
                     var8 = null;
                     var9 = false;
               }

               if (this._suppressableValue != var8 || this._suppressNulls != var9) {
                  var5 = var5.withContentInclusion(var8, var9);
               }
            }
         }
      }

      return var5;
   }

   protected boolean _useStatic(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3
   ) {
      if (var3.ROHHRIROIHIHIHIOOHORROIHOHRRRO()) {
         return false;
      } else if (var3.isFinal()) {
         return true;
      } else if (var3.OICHCIIOORHCROCORHOORHHROIOOOI()) {
         return true;
      } else {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = var1.HOCIIROOIOOOCRIOHCIHIRHHCIIIRO();
         if (var4 != null && var2 != null) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CRROROCORRCIRRHIIORHICIRIHICIH var5 = var2.getMember();
            if (var5 != null) {
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = var4.CIHCCCICCIHOORHHIIORCHICRIROCI(
                  var2.getMember()
               );
               if (var6
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.STATIC
                  )
                {
                  return true;
               }

               if (var6
                  == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.DYNAMIC
                  )
                {
                  return false;
               }
            }
         }

         return var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.USE_STATIC_TYPING
         );
      }
   }

   @Override
   public boolean isEmpty(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, T var2) {
      if (!this._isValuePresent((T)var2)) {
         return true;
      } else {
         Object var3 = this._getReferenced((T)var2);
         if (var3 == null) {
            return this._suppressNulls;
         } else if (this._suppressableValue == null) {
            return false;
         } else {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var4 = this._valueSerializer;
            if (var4 == null) {
               try {
                  var4 = this._findCachedSerializer(var1, var3.getClass());
               } catch (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6) {
                  throw new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HCCOHCHROCCHIOOHCORCHCOORICRIO(var6);
               }
            }

            return this._suppressableValue == MARKER_FOR_EMPTY ? var4.isEmpty(var1, var3) : this._suppressableValue.equals(var3);
         }
      }
   }

   @Override
   public boolean isUnwrappingSerializer() {
      return this._unwrapper != null;
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI getReferredType() {
      return this._referredType;
   }

   @Override
   public void serialize(
      T var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      Object var4 = this._getReferencedIfPresent((T)var1);
      if (var4 == null) {
         if (this._unwrapper == null) {
            var3.HRHRHOIHHCROROIOIRHOCRRIROCIRH(var2);
         }
      } else {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var5 = this._valueSerializer;
         if (var5 == null) {
            var5 = this._findCachedSerializer(var3, var4.getClass());
         }

         if (this._valueTypeSerializer != null) {
            var5.serializeWithType(var4, var2, var3, this._valueTypeSerializer);
         } else {
            var5.serialize(var4, var2, var3);
         }
      }
   }

   @Override
   public void serializeWithType(
      T var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH var4
   ) {
      Object var5 = this._getReferencedIfPresent((T)var1);
      if (var5 == null) {
         if (this._unwrapper == null) {
            var3.HRHRHOIHHCROROIOIRHOCRRIROCIRH(var2);
         }
      } else {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var6 = this._valueSerializer;
         if (var6 == null) {
            var6 = this._findCachedSerializer(var3, var5.getClass());
         }

         var6.serializeWithType(var5, var2, var3, var4);
      }
   }

   @Override
   public void acceptJsonFormatVisitor(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var3 = this._valueSerializer;
      if (var3 == null) {
         var3 = this._findSerializer(var1.RHOOIHIROICHHIOIHOIIIHHIIOHOCR(), this._referredType, this._property);
         if (this._unwrapper != null) {
            var3 = var3.unwrappingSerializer(this._unwrapper);
         }
      }

      var3.acceptJsonFormatVisitor(var1, this._referredType);
   }

   private final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<Object> _findCachedSerializer(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Class<?> var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var3 = this._dynamicSerializers
         .CCIORHHIIICOIHCICHROIRCIRICCHC(var2);
      if (var3 == null) {
         if (this._referredType.OHIHOOIRORRCHOHIHHCHCOHHIORIIR()) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4 = var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this._referredType, var2
            );
            var3 = var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4, this._property);
         } else {
            var3 = var1.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, this._property);
         }

         if (this._unwrapper != null) {
            var3 = var3.unwrappingSerializer(this._unwrapper);
         }

         this._dynamicSerializers = this._dynamicSerializers.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var2, var3);
      }

      return var3;
   }

   private final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<Object> _findSerializer(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3
   ) {
      return var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var3);
   }
}
