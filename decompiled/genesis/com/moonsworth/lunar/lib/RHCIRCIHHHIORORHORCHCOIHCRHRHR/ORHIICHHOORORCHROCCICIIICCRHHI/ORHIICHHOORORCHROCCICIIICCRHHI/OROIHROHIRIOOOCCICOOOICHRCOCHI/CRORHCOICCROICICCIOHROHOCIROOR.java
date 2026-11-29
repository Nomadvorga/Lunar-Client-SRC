package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

public abstract class CRORHCOICCROICICCIOHROHOCIROOR<T>
   extends IICORCHRCRCHRIRHCRRORIIRORCHCC<T>
   implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH {
   private static final long serialVersionUID = 2L;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI _fullType;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO _valueInstantiator;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI _valueTypeDeserializer;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<Object> _valueDeserializer;

   public CRORHCOICCROICICCIOHROHOCIROOR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var3,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> var4
   ) {
      super(var1);
      this._valueInstantiator = var2;
      this._fullType = var1;
      this._valueDeserializer = var4;
      this._valueTypeDeserializer = var3;
   }

   @Deprecated
   public CRORHCOICCROICICCIOHROHOCIROOR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> var3
   ) {
      this(var1, null, var2, var3);
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> createContextual(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR var3 = this._valueDeserializer;
      if (var3 == null) {
         var3 = var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this._fullType.HCIHRIRCHRROIHOHORICCCCCCOHCII(), var2);
      } else {
         var3 = var1.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3, var2, this._fullType.HCIHRIRCHRROIHOHORICCCCCCOHCII());
      }

      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var4 = this._valueTypeDeserializer;
      if (var4 != null) {
         var4 = var4.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2);
      }

      return var3 == this._valueDeserializer && var4 == this._valueTypeDeserializer ? this : this.withResolved(var4, var3);
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR getNullAccessPattern() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DYNAMIC;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR getEmptyAccessPattern() {
      return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DYNAMIC;
   }

   protected abstract CRORHCOICCROICICCIOHROHOCIROOR<T> withResolved(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> var2
   );

   @Override
   public abstract T getNullValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1);

   @Override
   public Object getEmptyValue(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      return this.getNullValue(var1);
   }

   public abstract T referenceValue(Object var1);

   public abstract T updateReference(T var1, Object var2);

   public abstract Object getReferenced(T var1);

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO getValueInstantiator() {
      return this._valueInstantiator;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI getValueType() {
      return this._fullType;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR logicalType() {
      return this._valueDeserializer != null ? this._valueDeserializer.logicalType() : super.logicalType();
   }

   @Override
   public Boolean supportsUpdate(com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1) {
      return this._valueDeserializer == null ? null : this._valueDeserializer.supportsUpdate(var1);
   }

   @Override
   public T deserialize(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2
   ) {
      if (this._valueInstantiator != null) {
         Object var4 = this._valueInstantiator.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2);
         return this.deserialize(var1, var2, (T)var4);
      } else {
         Object var3 = this._valueTypeDeserializer == null
            ? this._valueDeserializer.deserialize(var1, var2)
            : this._valueDeserializer.deserializeWithType(var1, var2, this._valueTypeDeserializer);
         return this.referenceValue(var3);
      }
   }

   @Override
   public T deserialize(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
      T var3
   ) {
      Boolean var5 = this._valueDeserializer.supportsUpdate(var2.RRCICRRHOCCRRHIRCOHCCHICRHCHCO());
      Object var4;
      if (!var5.equals(Boolean.FALSE) && this._valueTypeDeserializer == null) {
         var4 = this.getReferenced((T)var3);
         if (var4 == null) {
            var4 = this._valueTypeDeserializer == null
               ? this._valueDeserializer.deserialize(var1, var2)
               : this._valueDeserializer.deserializeWithType(var1, var2, this._valueTypeDeserializer);
            return this.referenceValue(var4);
         }

         var4 = this._valueDeserializer.deserialize(var1, var2, var4);
      } else {
         var4 = this._valueTypeDeserializer == null
            ? this._valueDeserializer.deserialize(var1, var2)
            : this._valueDeserializer.deserializeWithType(var1, var2, this._valueTypeDeserializer);
      }

      return this.updateReference((T)var3, var4);
   }

   @Override
   public Object deserializeWithType(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI var3
   ) {
      if (var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.VALUE_NULL
      )) {
         return this.getNullValue(var2);
      } else {
         return this._valueTypeDeserializer == null
            ? this.deserialize(var1, var2)
            : this.referenceValue(this._valueTypeDeserializer.ROIIRIIIRORIRIRRCRCRCCCCIICHRO(var1, var2));
      }
   }
}
