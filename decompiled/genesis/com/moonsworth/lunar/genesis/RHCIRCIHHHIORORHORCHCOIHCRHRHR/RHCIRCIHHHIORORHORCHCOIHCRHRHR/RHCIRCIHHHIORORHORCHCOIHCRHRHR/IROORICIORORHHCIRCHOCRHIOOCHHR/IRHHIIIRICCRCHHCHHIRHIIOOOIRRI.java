package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIIRCOCIRRROCRCICORRRIOCRRIRRC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HCIIOIIIRHRICOHCRICCRRHICHORRI;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIRRCRRCIICRRIRICCOHRROHIOICO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ICOHOOOOCRIRIHCIICICIRRCCROIHO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRHCOCCOCCIHRORORCRHOHHRIIOORO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIHOIOIHIIHHORRORRIICOCHRCIIII;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIIRCHROICOICIIOHCRRRIRRROCORI;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRIOHIIROHIROCIHCICIIHRORCCRRC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public abstract class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> extends OCHHHRRCORHOOIICIROCOCIORICCOH<T> implements Serializable {
   private final Type OIIRIORHRHCOHRRCRCROCOOOORCRRO;
   @Nullable
   private transient RORCHCRHRCIRHCHROIRCOCCICRHOIR IOIOOICOCRIHIHICIRHOIOCIRICICC;
   @Nullable
   private transient RORCHCRHRCIRHCHROIRCOCCICRHOIR OOHOORRCHCRICICCIHIIHHRRCHICRO;
   private static final long OCHOIRCCOHICIRRCHRCRORRRHCIHOI = 3637540370352322684L;

   protected IRHHIIIRICCRCHHCHHIRHIIOOOIRRI() {
      this.OIIRIORHRHCOHRRCRCROCOOOORCRRO = this.OHHRHCOOCHIIIOOOHCCRORRHOHHIRI();
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
         !(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof TypeVariable),
         "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.",
         this.OIIRIORHRHCOHRRCRCROCOOOORCRRO
      );
   }

   protected IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(Class<?> var1) {
      Type var2 = super.OHHRHCOOCHIIIOOOHCCRORRHOHHIRI();
      if (var2 instanceof Class) {
         this.OIIRIORHRHCOHRRCRCROCOOOORCRRO = var2;
      } else {
         this.OIIRIORHRHCOHRRCRCROCOOOORCRRO = RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1).resolveType(var2);
      }
   }

   private IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(Type var1) {
      this.OIIRIORHRHCOHRRCRCROCOOOORCRRO = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
   }

   public static <T> IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> OIOHOIHIOIHOOIRCICHCHROCIHIHCR(Class<T> var0) {
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(var0);
   }

   public static IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> RCOORCCHCORROOCRICIICHHOIOROOI(Type var0) {
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0);
   }

   public final Class<? super T> ORRRRRIOOHCHRROIORCIHICHHIRCRH() {
      return this.OHOCIRCCIIIIIIOIICRCRCCHCHIHHO().COCHRCIRHHRCROOORIHRCIRHRHHCIH().next();
   }

   public final Type IIHHHHRRCIRCRHIOIIHRIORHOOICRC() {
      return this.OIIRIORHRHCOHRRCRCROCOOOORCRRO;
   }

   public final <X> IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CRROROCORRCIRRHIIORHICIRIHICIH<X> var1, IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<X> var2
   ) {
      RORCHCRHRCIRHCHROIRCOCCICRHOIR var3 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR()
         .OHRHORRHHRICOCIHCHORICOCRHRCCO(
            IRHCOCCOCCIHRORORCRHOHHRIIOORO.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
               new RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI(var1.IICHROCCCRHIOIRHCRIIOHIRCIIOOO), var2.OIIRIORHRHCOHRRCRCROCOOOORCRRO
            )
         );
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(var3.resolveType(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO));
   }

   public final <X> IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRROROCORRCIRRHIIORHICIRIHICIH<X> var1, Class<X> var2) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var2));
   }

   public final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Type var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      return RCOORCCHCORROOCRICIICHHOIOROOI(this.IIIHHOCRCIHIIOHRIRCHRIROIRIHCI().resolveType(var1));
   }

   private IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> CRRCORCHIOCRROCCCHRORCOORCCRCI(Type var1) {
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = RCOORCCHCORROOCRICIICHHOIOROOI(this.ROICOCCCROIOOIIRIOOOOHOCRIOIRI().resolveType(var1));
      var2.OOHOORRCHCRICICCIHIIHHRRCHICRO = this.OOHOORRCHCRICICCIHIIHHRRCHICRO;
      var2.IOIOOICOCRIHIHICIRHOIOCIRICICC = this.IOIOOICOCRIHIHICIRHOIOCIRICICC;
      return var2;
   }

   @Nullable
   final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T> CCOOCRCCRIROHOHORRRIOIICRICCCI() {
      if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof TypeVariable) {
         return this.OCHHHRRCORHOOIICIROCOCIORICCOH(((TypeVariable)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getBounds()[0]);
      } else if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof WildcardType) {
         return this.OCHHHRRCORHOOIICIROCOCIORICCOH(((WildcardType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getUpperBounds()[0]);
      } else {
         Type var1 = this.ORRRRRIOOHCHRROIORCIHICHHIRCRH().getGenericSuperclass();
         return (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>)(var1 == null ? null : this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1));
      }
   }

   @Nullable
   private IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T> OCHHHRRCORHOOIICIROCOCIORICCOH(Type var1) {
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = RCOORCCHCORROOCRICIICHHOIOROOI(var1);
      return var2.ORRRRRIOOHCHRROIORCIHICHHIRCRH().isInterface() ? null : var2;
   }

   final CIIRCOCIRRROCRCICORRRIOCRRIRRC<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> RCIIORRRCHHRRORHROOOCIHRCORORI() {
      if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof TypeVariable) {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(((TypeVariable)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getBounds());
      } else if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof WildcardType) {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(((WildcardType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getUpperBounds());
      } else {
         CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.OCCORCOOIOICCRHCCOHHOIHCHRRRHR();

         for (Type var5 : this.ORRRRRIOOHCHRROIORCIHICHHIRCRH().getGenericInterfaces()) {
            IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var6 = this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var5);
            var1.RHCRORHHHHHOOICIOORORRHCIHOCII(var6);
         }

         return var1.IRICRCRCICCCCCROOCOOCOHRIORHRC();
      }
   }

   private CIIRCOCIRRROCRCICORRRIOCRRIRRC<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Type[] var1) {
      CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.OCCORCOOIOICCRHCCOHHOIHCHRRRHR();

      for (Type var6 : var1) {
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var7 = RCOORCCHCORROOCRICIICHHOIOROOI(var6);
         if (var7.ORRRRRIOOHCHRROIORCIHICHHIRCRH().isInterface()) {
            var2.RHCRORHHHHHOOICIOORORRHCIHOCII(var7);
         }
      }

      return var2.IRICRCRCICCCCCROOCOOCOHRIORHRC();
   }

   public final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR ROIHHCIOICIORRHRICCRHHCCHOOIHO() {
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR();
   }

   public final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T> IHORCHICRROCRHOIHCOIRHCIHIHCII(Class<? super T> var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(this.someRawTypeIsSubclassOf(var1), "%s is not a super class of %s", var1, this);
      if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof TypeVariable) {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, ((TypeVariable)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getBounds());
      } else if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof WildcardType) {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, ((WildcardType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getUpperBounds());
      } else {
         return var1.isArray()
            ? this.HCIIOIIIRHRICOHCRICCRRHICHORRI(var1)
            : this.CRRCORCHIOCRROCCCHRORCOORCCRCI(CCHCIRIHRCIORCCICROORRCCRORRCC(var1).OIIRIORHRHCOHRRCRCROCOOOORCRRO);
      }
   }

   public final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends T> OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(Class<?> var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         !(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this
      );
      if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof WildcardType) {
         return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, ((WildcardType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getLowerBounds());
      } else if (this.RRRRCRIHHIHHOIICOIRHOORHIRCICO()) {
         return this.IORHHOIRIROCHCOHORCOIIHIHCICCR(var1);
      } else {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(this.ORRRRRIOOHCHRROIORCIHICHHIRCRH().isAssignableFrom(var1), "%s isn't a subclass of %s", var1, this);
         Type var2 = this.resolveTypeArgsForSubclass(var1);
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3 = RCOORCCHCORROOCRICIICHHOIOROOI(var2);
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var3.CCCRIROROCORHRRIIOCIOHRCROIOHH(this), "%s does not appear to be a subtype of %s", var3, this);
         return var3;
      }
   }

   public final boolean CIHOHRHCCIIHROIICOIICCHCHRHHOH(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> var1) {
      return var1.RORCHCRHRCIRHCHROIRCOCCICRHOIR(this.IIHHHHRRCIRCRHIOIIHRIORHOOICRC());
   }

   public final boolean CRROROCORRCIRRHIIORHICIRIHICIH(Type var1) {
      return RCOORCCHCORROOCRICIICHHOIOROOI(var1).RORCHCRHRCIRHCHROIRCOCCICRHOIR(this.IIHHHHRRCIRCRHIOIIHRIORHOOICRC());
   }

   public final boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> var1) {
      return this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1.IIHHHHRRCIRCRHIOIIHRIORHOOICRC());
   }

   public final boolean RORCHCRHRCIRHCHROIRCOCCICRHOIR(Type var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      if (var1 instanceof WildcardType) {
         return ORHIICHHOORORCHROCCICIIICCRHHI(((WildcardType)var1).getLowerBounds()).isSupertypeOf(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
      } else if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof WildcardType) {
         return ORHIICHHOORORCHROCCICIIICCRHHI(((WildcardType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getUpperBounds()).isSubtypeOf(var1);
      } else if (!(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof TypeVariable)) {
         if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof GenericArrayType) {
            return RCOORCCHCORROOCRICIICHHOIOROOI(var1).isSupertypeOfArray((GenericArrayType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
         } else if (var1 instanceof Class) {
            return this.someRawTypeIsSubclassOf((Class<?>)var1);
         } else if (var1 instanceof ParameterizedType) {
            return this.isSubtypeOfParameterizedType((ParameterizedType)var1);
         } else {
            return var1 instanceof GenericArrayType ? this.isSubtypeOfArrayType((GenericArrayType)var1) : false;
         }
      } else {
         return this.OIIRIORHRHCOHRRCRCROCOOOORCRRO.equals(var1)
            || ORHIICHHOORORCHROCCICIIICCRHHI(((TypeVariable)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getBounds()).isSubtypeOf(var1);
      }
   }

   public final boolean RRRRCRIHHIHHOIICOIRHOORHIRCICO() {
      return this.COCOROIOIOIRHRCHHICIRORHOIHOOR() != null;
   }

   public final boolean CCOHORCOOHHIROHOCRIOCCOCCIROHR() {
      return this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof Class && ((Class)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).isPrimitive();
   }

   public final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> RCHIHOHIIHIOCICHOHHRHOCIIOIHHH() {
      if (this.CCOHORCOOHHIROHOCRIOCCOCCIROHR()) {
         Class var1 = (Class)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO;
         return OIOHOIHIOIHOOIRCICHCHROCIHIHCR(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.wrap(
               var1
            )
         );
      } else {
         return this;
      }
   }

   private boolean isWrapper() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.allWrapperTypes()
         .contains(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
   }

   public final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> ROIRIRRIHCIROIOCIHIRRCOOCRCCRI() {
      if (this.isWrapper()) {
         Class var1 = (Class)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO;
         return OIOHOIHIOIHOOIRCICHCHROCIHIHCR(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.unwrap(
               var1
            )
         );
      } else {
         return this;
      }
   }

   @Nullable
   public final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> COCOROIOIOIRHRCHHICIRORHOIHOOR() {
      Type var1 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.getComponentType(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
      return var1 == null ? null : RCOORCCHCORROOCRICIICHHOIOROOI(var1);
   }

   public final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH<T, Object> CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      Method var1
   ) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(this.someRawTypeIsSubclassOf(var1.getDeclaringClass()), "%s not declared by %s", var1, this);
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI<T>(
         var1
      ) {
         @Override
         Type getGenericReturnType() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.ROICOCCCROIOOIIRIOOOOHOCRIOIRI().resolveType(super.getGenericReturnType());
         }

         @Override
         Type[] getGenericParameterTypes() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.IIIHHOCRCIHIIOHRIRCHRIROIRIHCI().resolveTypesInPlace(super.getGenericParameterTypes());
         }

         @Override
         Type[] getGenericExceptionTypes() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.ROICOCCCROIOOIIRIOOOOHOCRIOIRI().resolveTypesInPlace(super.getGenericExceptionTypes());
         }

         @Override
         public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> RICCRICIOIHOHHHOHIIHOORORIHOCR() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this;
         }

         @Override
         public String toString() {
            return this.RICCRICIOIHOHHHOHIIHOORORIHOCR() + "." + super.toString();
         }
      };
   }

   public final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH<T, T> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Constructor<?> var1
   ) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1.getDeclaringClass() == this.ORRRRRIOOHCHRROIORCIHICHHIRCRH(), "%s not declared by %s", var1, this.ORRRRRIOOHCHRROIORCIHICHHIRCRH()
      );
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<T>(
         var1
      ) {
         @Override
         Type getGenericReturnType() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.ROICOCCCROIOOIIRIOOOOHOCRIOIRI().resolveType(super.getGenericReturnType());
         }

         @Override
         Type[] getGenericParameterTypes() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.IIIHHOCRCIHIIOHRIRCHRIROIRIHCI().resolveTypesInPlace(super.getGenericParameterTypes());
         }

         @Override
         Type[] getGenericExceptionTypes() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.ROICOCCCROIOOIIRIOOOOHOCRIOIRI().resolveTypesInPlace(super.getGenericExceptionTypes());
         }

         @Override
         public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> RICCRICIOIHOHHHOHIIHOORORIHOCR() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this;
         }

         @Override
         public String toString() {
            return this.RICCRICIOIHOHHHOHIIHOORORIHOCR()
               + "("
               + ORIRROORIIOOHHOHRIHCCRRHIORIOI.RIRIROHCOOROCCICIHORROICHOHCII(", ").IROORICIORORHHCIRCHOCRHIOOCHHR(this.getGenericParameterTypes())
               + ")";
         }
      };
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 instanceof IRHHIIIRICCRCHHCHHIRHIIOOOIRRI) {
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var1;
         return this.OIIRIORHRHCOHRRCRCROCOOOORCRRO.equals(var2.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.OIIRIORHRHCOHRRCRCROCOOOORCRRO.hashCode();
   }

   @Override
   public String toString() {
      return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.toString(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
   }

   protected Object writeReplace() {
      return RCOORCCHCORROOCRICIICHHOIOROOI(new RORCHCRHRCIRHCHROIRCOCCICRHOIR().resolveType(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO));
   }

   @CanIgnoreReturnValue
   final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> CRICCCCIHRRCCOIIHHCHORRHOOOHCR() {
      (new IROORICIORORHHCIRCHOCRHIOOCHHR() {
            @Override
            void visitTypeVariable(TypeVariable<?> var1) {
               throw new IllegalArgumentException(
                  IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.OIIRIORHRHCOHRRCRCROCOOOORCRRO + "contains a type variable and is not safe for the operation"
               );
            }

            @Override
            void visitWildcardType(WildcardType var1) {
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1.getLowerBounds());
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1.getUpperBounds());
            }

            @Override
            void visitParameterizedType(ParameterizedType var1) {
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1.getActualTypeArguments());
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{var1.getOwnerType()});
            }

            @Override
            void visitGenericArrayType(GenericArrayType var1) {
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{var1.getGenericComponentType()});
            }
         })
         .CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{this.OIIRIORHRHCOHRRCRCROCOOOORCRRO});
      return this;
   }

   private boolean someRawTypeIsSubclassOf(Class<?> var1) {
      HIIRRCRRCIICRRIRICCOHRROHIOICO var2 = this.OHOCIRCCIIIIIIOIICRCRCCHCHIHHO().COCHRCIRHHRCROOORIHRCIRHRHHCIH();

      while (var2.hasNext()) {
         Class var3 = (Class)var2.next();
         if (var1.isAssignableFrom(var3)) {
            return true;
         }
      }

      return false;
   }

   private boolean isSubtypeOfParameterizedType(ParameterizedType var1) {
      Class var2 = RCOORCCHCORROOCRICIICHHOIOROOI(var1).ORRRRRIOOHCHRROIORCIHICHHIRCRH();
      if (!this.someRawTypeIsSubclassOf(var2)) {
         return false;
      } else {
         TypeVariable[] var3 = var2.getTypeParameters();
         Type[] var4 = var1.getActualTypeArguments();

         for (int var5 = 0; var5 < var3.length; var5++) {
            Type var6 = this.ROICOCCCROIOOIIRIOOOOHOCRIOIRI().resolveType(var3[var5]);
            if (!RCOORCCHCORROOCRICIICHHOIOROOI(var6).is(var4[var5], var3[var5])) {
               return false;
            }
         }

         return Modifier.isStatic(((Class)var1.getRawType()).getModifiers()) || var1.getOwnerType() == null || this.isOwnedBySubtypeOf(var1.getOwnerType());
      }
   }

   private boolean isSubtypeOfArrayType(GenericArrayType var1) {
      if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof Class) {
         Class var3 = (Class)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO;
         return !var3.isArray()
            ? false
            : OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var3.getComponentType()).RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1.getGenericComponentType());
      } else if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof GenericArrayType) {
         GenericArrayType var2 = (GenericArrayType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO;
         return RCOORCCHCORROOCRICIICHHOIOROOI(var2.getGenericComponentType()).RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1.getGenericComponentType());
      } else {
         return false;
      }
   }

   private boolean isSupertypeOfArray(GenericArrayType var1) {
      if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof Class) {
         Class var2 = (Class)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO;
         return !var2.isArray()
            ? var2.isAssignableFrom(Object[].class)
            : RCOORCCHCORROOCRICIICHHOIOROOI(var1.getGenericComponentType()).RORCHCRHRCIRHCHROIRCOCCICRHOIR(var2.getComponentType());
      } else {
         return this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof GenericArrayType
            ? RCOORCCHCORROOCRICIICHHOIOROOI(var1.getGenericComponentType())
               .RORCHCRHRCIRHCHROIRCOCCICRHOIR(((GenericArrayType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getGenericComponentType())
            : false;
      }
   }

   private boolean is(Type var1, TypeVariable<?> var2) {
      if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO.equals(var1)) {
         return true;
      } else if (!(var1 instanceof WildcardType)) {
         return canonicalizeWildcardsInType(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).equals(canonicalizeWildcardsInType(var1));
      } else {
         WildcardType var3 = canonicalizeWildcardType(var2, (WildcardType)var1);
         return OROIHROHIRIOOOCCICOOOICHRCOCHI(var3.getUpperBounds()).isSupertypeOf(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO)
            && OROIHROHIRIOOOCCICOOOICHRCOCHI(var3.getLowerBounds()).isSubtypeOf(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
      }
   }

   private static Type canonicalizeTypeArg(TypeVariable<?> var0, Type var1) {
      return (Type)(var1 instanceof WildcardType ? canonicalizeWildcardType(var0, (WildcardType)var1) : canonicalizeWildcardsInType(var1));
   }

   private static Type canonicalizeWildcardsInType(Type var0) {
      if (var0 instanceof ParameterizedType) {
         return canonicalizeWildcardsInParameterizedType((ParameterizedType)var0);
      } else {
         return var0 instanceof GenericArrayType
            ? OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newArrayType(canonicalizeWildcardsInType(((GenericArrayType)var0).getGenericComponentType()))
            : var0;
      }
   }

   private static WildcardType canonicalizeWildcardType(TypeVariable<?> var0, WildcardType var1) {
      Type[] var2 = var0.getBounds();
      ArrayList var3 = new ArrayList();

      for (Type var7 : var1.getUpperBounds()) {
         if (!ORHIICHHOORORCHROCCICIIICCRHHI(var2).isSubtypeOf(var7)) {
            var3.add(canonicalizeWildcardsInType(var7));
         }
      }

      return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1.getLowerBounds(), var3.toArray(new Type[0]));
   }

   private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType var0) {
      Class var1 = (Class)var0.getRawType();
      TypeVariable[] var2 = var1.getTypeParameters();
      Type[] var3 = var0.getActualTypeArguments();

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = canonicalizeTypeArg(var2[var4], var3[var4]);
      }

      return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newParameterizedTypeWithOwner(var0.getOwnerType(), var1, var3);
   }

   private static IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OROIHROHIRIOOOCCICOOOICHRCOCHI(Type[] var0) {
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, false);
   }

   private static IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR ORHIICHHOORORCHROCCICIIICCRHHI(Type[] var0) {
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, true);
   }

   private RIHOIOIHIIHHORRORRIICOCHRCIIII<Class<? super T>> OHOCIRCCIIIIIIOIICRCRCCHCHIHHO() {
      final RIHOIOIHIIHHORRORRIICOCHRCIIII.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = RIHOIOIHIIHHORRORRIICOCHRCIIII.CCRIHRIRCHORROHCHIIRIRRIOCRHOH();
      (new IROORICIORORHHCIRCHOCRHIOOCHHR() {
            @Override
            void visitTypeVariable(TypeVariable<?> var1x) {
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1x.getBounds());
            }

            @Override
            void visitWildcardType(WildcardType var1x) {
               this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1x.getUpperBounds());
            }

            @Override
            void visitParameterizedType(ParameterizedType var1x) {
               var1.COCCCOIRCHCRIOIHRCOCCCHIIIRRIC((Class)var1x.getRawType());
            }

            @Override
            void visitClass(Class<?> var1x) {
               var1.COCCCOIRCHCRIOIHRCOCCCHIIIRRIC(var1x);
            }

            @Override
            void visitGenericArrayType(GenericArrayType var1x) {
               var1.COCCCOIRCHCRIOIHRCOCCCHIIIRRIC(
                  OOIOHIROHHHOCIRHHIIIRROOOCHOCR.getArrayClass(
                     IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI(var1x.getGenericComponentType()).ORRRRRIOOHCHRROIORCIHICHHIRCRH()
                  )
               );
            }
         })
         .CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{this.OIIRIORHRHCOHRRCRCROCOOOORCRRO});
      return var1.CORHICORIHHCOIHCIIIHCCICHHCIRC();
   }

   private boolean isOwnedBySubtypeOf(Type var1) {
      for (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3 : this.ROIHHCIOICIORRHRICCRHHCCHOOIHO()) {
         Type var4 = var3.getOwnerTypeIfPresent();
         if (var4 != null && RCOORCCHCORROOCRICIICHHOIOROOI(var4).RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1)) {
            return true;
         }
      }

      return false;
   }

   @Nullable
   private Type getOwnerTypeIfPresent() {
      if (this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof ParameterizedType) {
         return ((ParameterizedType)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getOwnerType();
      } else {
         return this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof Class ? ((Class)this.OIIRIORHRHCOHRRCRCROCOOOORCRRO).getEnclosingClass() : null;
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static <T> IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends T> CCHCIRIHRCIORCCICROORRCCRORRCC(Class<T> var0) {
      if (var0.isArray()) {
         Type var4 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newArrayType(CCHCIRIHRCIORCCICROORRCCRORRCC(var0.getComponentType()).OIIRIORHRHCOHRRCRCROCOOOORCRRO);
         return (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends T>)RCOORCCHCORROOCRICIICHHOIOROOI(var4);
      } else {
         TypeVariable[] var1 = var0.getTypeParameters();
         Type var2 = var0.isMemberClass() && !Modifier.isStatic(var0.getModifiers())
            ? CCHCIRIHRCIORCCICROORRCCRORRCC(var0.getEnclosingClass()).OIIRIORHRHCOHRRCRCROCOOOORCRRO
            : null;
         return var1.length <= 0 && (var2 == null || var2 == var0.getEnclosingClass())
            ? OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var0)
            : RCOORCCHCORROOCRICIICHHOIOROOI(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newParameterizedTypeWithOwner(var2, var0, var1));
      }
   }

   private RORCHCRHRCIRHCHROIRCOCCICRHOIR ROICOCCCROIOOIIRIOOOOHOCRIOIRI() {
      RORCHCRHRCIRHCHROIRCOCCICRHOIR var1 = this.OOHOORRCHCRICICCIHIIHHRRCHICRO;
      if (var1 == null) {
         var1 = this.OOHOORRCHCRICICCIHIIHHRRCHICRO = RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
      }

      return var1;
   }

   private RORCHCRHRCIRHCHROIRCOCCICRHOIR IIIHHOCRCIHIIOHRIRCHRIROIRIHCI() {
      RORCHCRHRCIRHCHROIRCOCCICRHOIR var1 = this.IOIOOICOCRIHIHICIRHOIOCIRICICC;
      if (var1 == null) {
         var1 = this.IOIOOICOCRIHIHICIRHOIOCIRICICC = RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
      }

      return var1;
   }

   private IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<? super T> var1, Type[] var2) {
      for (Type var6 : var2) {
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var7 = RCOORCCHCORROOCRICIICHHOIOROOI(var6);
         if (var7.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1)) {
            return var7.IHORCHICRROCRHOIHCOIRHCIHIHCII(var1);
         }
      }

      throw new IllegalArgumentException(var1 + " isn't a super type of " + this);
   }

   private IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends T> OROIHROHIRIOOOCCICOOOICHRCOCHI(Class<?> var1, Type[] var2) {
      if (var2.length > 0) {
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3 = RCOORCCHCORROOCRICIICHHOIOROOI(var2[0]);
         return var3.OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(var1);
      } else {
         throw new IllegalArgumentException(var1 + " isn't a subclass of " + this);
      }
   }

   private IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T> HCIIOIIIRHRICOHCRICCRRHICHORRI(Class<? super T> var1) {
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         this.COCOROIOIOIRHRCHHICIRORHOIHOOR(), "%s isn't a super type of %s", var1, this
      );
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var3 = var2.IHORCHICRROCRHOIHCOIRHCIHIHCII((Class<? super T>)var1.getComponentType());
      return (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>)RCOORCCHCORROOCRICIICHHOIOROOI(newArrayClassOrGenericArrayType(var3.OIIRIORHRHCOHRRCRCROCOOOORCRRO));
   }

   private IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends T> IORHHOIRIROCHCOHORCOIIHIHCICCR(Class<?> var1) {
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = this.COCOROIOIOIRHRCHHICIRORHOIHOOR().OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(var1.getComponentType());
      return (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends T>)RCOORCCHCORROOCRICIICHHOIOROOI(newArrayClassOrGenericArrayType(var2.OIIRIORHRHCOHRRCRCROCOOOORCRRO));
   }

   private Type resolveTypeArgsForSubclass(Class<?> var1) {
      if (!(this.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof Class)
         || var1.getTypeParameters().length != 0 && this.ORRRRRIOOHCHRROIORCIHICHHIRCRH().getTypeParameters().length == 0) {
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = CCHCIRIHRCIORCCICROORRCCRORRCC(var1);
         Type var3 = var2.IHORCHICRROCRHOIHCOIRHCIHIHCII(this.ORRRRRIOOHCHRROIORCIHICHHIRCRH()).OIIRIORHRHCOHRRCRCROCOOOORCRRO;
         return new RORCHCRHRCIRHCHROIRCOCCICRHOIR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, this.OIIRIORHRHCOHRRCRCROCOOOORCRRO)
            .resolveType(var2.OIIRIORHRHCOHRRCRCROCOOOORCRRO);
      } else {
         return var1;
      }
   }

   private static Type newArrayClassOrGenericArrayType(Type var0) {
      return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.JAVA7.newArrayType(var0);
   }

   private abstract static class CCCRIROROCORHRRIIOCIOHRCROIOHH<K> {
      static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?>> OIIICCOORHHCOCRIOHCORHCIIOOHRR = new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?>>() {
         Class<?> CRROROCORRCIRRHIIORHICIRIHICIH(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> var1) {
            return var1.ORRRRRIOOHCHRROIORCIHICHHIRCRH();
         }

         Iterable<? extends IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?>> RORCHCRHRCIRHCHROIRCOCCICRHOIR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> var1) {
            return var1.RCIIORRRCHHRRORHROOOCIHRCORORI();
         }

         @Nullable
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> IHCOHCICCORIIRCIRIORIICICHOIRC(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> var1) {
            return var1.CCOOCRCCRIROHOHORRRIOIICRICCCI();
         }
      };
      static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH<Class<?>> HIHOIIHOIORICOCHICRRORORCCRRRC = new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH<Class<?>>() {
         Class<?> getRawType(Class<?> var1) {
            return var1;
         }

         Iterable<? extends Class<?>> getInterfaces(Class<?> var1) {
            return Arrays.asList(var1.getInterfaces());
         }

         @Nullable
         Class<?> getSuperclass(Class<?> var1) {
            return var1.getSuperclass();
         }
      };

      private CCCRIROROCORHRRIIOCIOHRCROIOHH() {
      }

      final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH<K> HRRCRROIIROORHOIOIHCHCIICOIHHC() {
         return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K>(this) {
            @Override
            Iterable<? extends K> getInterfaces(K var1) {
               return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
            }

            @Override
            CIIRCOCIRRROCRCICORRRIOCRRIRRC<K> CCHCIRIHRCIORCCICROORRCCRORRCC(Iterable<? extends K> var1) {
               CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.OCCORCOOIOICCRHCCOHHOIHCHRRRHR();

               for (Object var4 : var1) {
                  if (!this.getRawType((K)var4).isInterface()) {
                     var2.RHCRORHHHHHOOICIOORORRHCIHOCII(var4);
                  }
               }

               return super.CCHCIRIHRCIORCCICROORRCCRORRCC(var2.IRICRCRCICCCCCROOCOOCOHRIORHRC());
            }
         };
      }

      final CIIRCOCIRRROCRCICORRRIOCRRIRRC<K> RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(K var1) {
         return this.CCHCIRIHRCIORCCICROORRCCRORRCC(CIIRCOCIRRROCRCICORRRIOCRRIRRC.CIOHCRRCROROHOCHHRCHOHRCROIICO((K)var1));
      }

      CIIRCOCIRRROCRCICORRRIOCRRIRRC<K> CCHCIRIHRCIORCCICROORRCCRORRCC(Iterable<? extends K> var1) {
         HashMap var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.newHashMap();

         for (Object var4 : var1) {
            this.collectTypes((K)var4, var2);
         }

         return ORHIICHHOORORCHROCCICIIICCRHHI(var2, RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI().ROORHHOHIRRIOCOIRCORRRICIOROCH());
      }

      @CanIgnoreReturnValue
      private int collectTypes(K var1, Map<? super K, Integer> var2) {
         Integer var3 = (Integer)var2.get(var1);
         if (var3 != null) {
            return var3;
         } else {
            int var4 = this.getRawType((K)var1).isInterface() ? 1 : 0;

            for (Object var6 : this.getInterfaces((K)var1)) {
               var4 = Math.max(var4, this.collectTypes((K)var6, var2));
            }

            Object var7 = this.getSuperclass((K)var1);
            if (var7 != null) {
               var4 = Math.max(var4, this.collectTypes((K)var7, var2));
            }

            var2.put(var1, var4 + 1);
            return var4 + 1;
         }
      }

      private static <K, V> CIIRCOCIRRROCRCICORRRIOCRRIRRC<K> ORHIICHHOORORCHROCCICIIICCRHHI(final Map<K, V> var0, final Comparator<? super V> var1) {
         RIIRCHROICOICIIOHCRRRIRRROCORI var2 = new RIIRCHROICOICIIOHCRRRIRRROCORI<K>() {
            @Override
            public int compare(K var1x, K var2) {
               return var1.compare(var0.get(var1x), var0.get(var2));
            }
         };
         return var2.OCHHHRRCORHOOIICIROCOCIORICCOH(var0.keySet());
      }

      abstract Class<?> getRawType(K var1);

      abstract Iterable<? extends K> getInterfaces(K var1);

      @Nullable
      abstract K getSuperclass(K var1);

      private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<K> extends IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH<K> {
         private final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH<K> IIROCIIRCRHHIRRCROCHOHHOCROICH;

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH<K> var1) {
            this.IIROCIIRCRHHIRRCROCHOHHOCROICH = var1;
         }

         @Override
         Class<?> getRawType(K var1) {
            return this.IIROCIIRCRHHIRRCROCHOHHOCROICH.getRawType((K)var1);
         }

         @Override
         Iterable<? extends K> getInterfaces(K var1) {
            return this.IIROCIIRCRHHIRRCROCHOHHOCROICH.getInterfaces((K)var1);
         }

         @Override
         K getSuperclass(K var1) {
            return this.IIROCIIRCRHHIRRCROCHOHHOCROICH.getSuperclass((K)var1);
         }
      }
   }

   private static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<T> extends IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> {
      private static final long HIHHHRHCCRIIHCHRHORORICICIRROI = 0L;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(Type var1) {
         super(var1);
      }
   }

   private final class ORHIICHHOORORCHROCCICIIICCRHHI extends IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
      private final transient IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR IIOICHIHOIOOIRCHCHHIHIOROIIOIO;
      @Nullable
      private transient RIHOIOIHIIHHORRORRIICOCHRCIIII<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> IHIICOORRCOHHCCRHCICICRIIRROCR;
      private static final long OIIORROOHIIHCCRHCHIIHRCCROCOCI = 0L;

      ORHIICHHOORORCHROCCICIIICCRHHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2) {
         this.IIOICHIHOIOOIRCHCHHIHIOROIIOIO = var2;
      }

      @Override
      protected Set<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> delegate() {
         RIHOIOIHIIHHORRORRIICOCHRCIIII var1 = this.IHIICOORRCOHHCCRHCICICRIIRROCR;
         return var1 == null
            ? (
               this.IHIICOORRCOHHCCRHCICICRIIRROCR = HCIIOIIIRHRICOHCRICCRRHICHORRI.IHCOHCICCORIIRCIRIORIICICHOIRC(this.IIOICHIHOIOOIRCHCHHIHIOROIIOIO)
                  .RCOORCCHCORROOCRICIICHHOIOROOI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI.INTERFACE_ONLY)
                  .IHHHHOIOHORRHIRHORHCCIOHCHICOR()
            )
            : var1;
      }

      @Override
      public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CORCRCOIICHHIIIOOOHHORCOOHIOHR() {
         return this;
      }

      @Override
      public Set<Class<? super T>> rawTypes() {
         CIIRCOCIRRROCRCICORRRIOCRRIRRC var1 = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIHOIIHOIORICOCHICRRORORCCRRRC
            .CCHCIRIHRCIORCCICROORRCCRORRCC(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.OHOCIRCCIIIIIIOIICRCRCCHCHIHHO());
         return HCIIOIIIRHRICOHCRICCRRHICHORRI.IHCOHCICCORIIRCIRIORIICICHOIRC(var1)
            .RCOORCCHCORROOCRICIICHHOIOROOI(new HCCOHCHROCCHIOOHCORCHCOORICRIO<Class<?>>() {
               public boolean apply(Class<?> var1) {
                  return var1.isInterface();
               }
            })
            .IHHHHOIOHORRHIRHORHCCIOHCHICOR();
      }

      @Override
      public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CCRIRHOOCRHIIROHROCCRHRCOCOCRR() {
         throw new UnsupportedOperationException("interfaces().classes() not supported.");
      }

      private Object readResolve() {
         return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.ROIHHCIOICIORRHRICCRHHCCHOOIHO().CORCRCOIICHHIIIOOOHHORCOOHIOHR();
      }
   }

   private final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
      @Nullable
      private transient RIHOIOIHIIHHORRORRIICOCHRCIIII<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> HCOICOHCRCOHOOIROOCCHIOHROHIHC;
      private static final long RHIICHOROHHRCRCHHCHHHCCRIICCRH = 0L;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      }

      @Override
      protected Set<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> delegate() {
         RIHOIOIHIIHHORRORRIICOCHRCIIII var1 = this.HCOICOHCRCOHOOIROOCCHIOHROHIHC;
         if (var1 == null) {
            CIIRCOCIRRROCRCICORRRIOCRRIRRC var2 = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIIICCOORHHCOCRIOHCORHCIIOOHRR
               .HRRCRROIIROORHOIOIHCHCIICOIHHC()
               .RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this);
            return this.HCOICOHCRCOHOOIROOCCHIOHROHIHC = HCIIOIIIRHRICOHCRICCRRHICHORRI.IHCOHCICCORIIRCIRIORIICICHOIRC(var2)
               .RCOORCCHCORROOCRICIICHHOIOROOI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI.IGNORE_TYPE_VARIABLE_OR_WILDCARD)
               .IHHHHOIOHORRHIRHORHCCIOHCHICOR();
         } else {
            return var1;
         }
      }

      @Override
      public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CCRIRHOOCRHIIROHROCCRHRCOCOCRR() {
         return this;
      }

      @Override
      public Set<Class<? super T>> rawTypes() {
         CIIRCOCIRRROCRCICORRRIOCRRIRRC var1 = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIHOIIHOIORICOCHICRRORORCCRRRC
            .HRRCRROIIROORHOIOIHCHCIICOIHHC()
            .CCHCIRIHRCIORCCICROORRCCRORRCC(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.OHOCIRCCIIIIIIOIICRCRCCHCHIHHO());
         return RIHOIOIHIIHHORRORRIICOCHRCIIII.IICORCHRCRCHRIRHCRRORIIRORCHCC(var1);
      }

      @Override
      public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CORCRCOIICHHIIIOOOHHORCOOHIOHR() {
         throw new UnsupportedOperationException("classes().interfaces() not supported.");
      }

      private Object readResolve() {
         return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.ROIHHCIOICIORRHRICCRHHCCHOOIHO().CCRIRHOOCRHIIROHROCCRHRCOCOCRR();
      }
   }

   private static enum RCOORCCHCORROOCRICIICHHOIOROOI implements HCCOHCHROCCHIOOHCORCHCOORICRIO<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?>> {
      IGNORE_TYPE_VARIABLE_OR_WILDCARD {
         public boolean apply(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> var1) {
            return !(var1.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof TypeVariable) && !(var1.OIIRIORHRHCOHRRCRCROCOOOORCRRO instanceof WildcardType);
         }
      },
      INTERFACE_ONLY {
         public boolean apply(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> var1) {
            return var1.ORRRRRIOOHCHRROIORCIHICHHIRCRH().isInterface();
         }
      };

      private RCOORCCHCORROOCRICIICHHOIOROOI() {
      }
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final Type[] HIIOHRIHCRRRCRHRIRROOCRCOROORC;
      private final boolean OHHCCRRHRIIIHOOCHHHOHHCHOCRICH;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Type[] var1, boolean var2) {
         this.HIIOHRIHCRRRCRHRIRROOCRCOROORC = var1;
         this.OHHCCRRHRIIIHOOCHHHOHHCHOCRICH = var2;
      }

      boolean isSubtypeOf(Type var1) {
         for (Type var5 : this.HIIOHRIHCRRRCRHRIRROOCRCOROORC) {
            if (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI(var5).RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1) == this.OHHCCRRHRIIIHOOCHHHOHHCHOCRICH
               )
             {
               return this.OHHCCRRHRIIIHOOCHHHOHHCHOCRICH;
            }
         }

         return !this.OHHCCRRHRIIIHOOCHHHOHHCHOCRICH;
      }

      boolean isSupertypeOf(Type var1) {
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2 = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI(var1);

         for (Type var6 : this.HIIOHRIHCRRRCRHRIRROOCRCOROORC) {
            if (var2.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var6) == this.OHHCCRRHRIIIHOOCHHHOHHCHOCRICH) {
               return this.OHHCCRRHRIIIHOOCHHHOHHCHOCRICH;
            }
         }

         return !this.OHHCCRRHRIIIHOOCHHHOHHCHOCRICH;
      }
   }

   public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends ICOHOOOOCRIRIHCIICICIRRCCROIHO<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> implements Serializable {
      @Nullable
      private transient RIHOIOIHIIHHORRORRIICOCHRCIIII<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> ROCHIOIIIICRCIICOCCIIIICOCOIHI;
      private static final long OOIOIRRCHRHHRHHRROOIRIHHHRICII = 0L;

      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR() {
      }

      public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CORCRCOIICHHIIIOOOHHORCOOHIOHR() {
         return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.new ORHIICHHOORORCHROCCICIIICCRHHI(this);
      }

      public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T>.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CCRIRHOOCRHIIROHROCCRHRCOCOCRR() {
         return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI();
      }

      @Override
      protected Set<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? super T>> delegate() {
         RIHOIOIHIIHHORRORRIICOCHRCIIII var1 = this.ROCHIOIIIICRCIICOCCIIIICOCOIHI;
         if (var1 == null) {
            CIIRCOCIRRROCRCICORRRIOCRRIRRC var2 = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIIICCOORHHCOCRIOHCORHCIIOOHRR
               .RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this);
            return this.ROCHIOIIIICRCIICOCCIIIICOCOIHI = HCIIOIIIRHRICOHCRICCRRHICHORRI.IHCOHCICCORIIRCIRIORIICICHOIRC(var2)
               .RCOORCCHCORROOCRICIICHHOIOROOI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI.IGNORE_TYPE_VARIABLE_OR_WILDCARD)
               .IHHHHOIOHORRHIRHORHCCIOHCHICOR();
         } else {
            return var1;
         }
      }

      public Set<Class<? super T>> rawTypes() {
         CIIRCOCIRRROCRCICORRRIOCRRIRRC var1 = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIHOIIHOIORICOCHICRRORORCCRRRC
            .CCHCIRIHRCIORCCICROORRCCRORRCC(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.this.OHOCIRCCIIIIIIOIICRCRCCHCHIHHO());
         return RIHOIOIHIIHHORRORRIICOCHRCIIII.IICORCHRCRCHRIRHCRRORIIRORCHCC(var1);
      }
   }
}
