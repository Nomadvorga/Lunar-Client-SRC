package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRHCOCCOCCIHRORORCRHOHHRIIOORO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRIOHIIROHIROCIHCICIIHRORCCRRC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public final class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   private final RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI HHORIORCHCIORHORCOHOCHOIHHORIR;

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR() {
      this.HHORIORCHCIORHORCOHOCHOIHHORIR = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
   }

   private RORCHCRHRCIRHCHROIRCOCCICRHOIR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      this.HHORIORCHCIORHORCOHOCHOIHHORIR = var1;
   }

   static RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(Type var0) {
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR()
         .OHRHORRHHRICOCIHCHORICOCRHRCCO(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(var0));
   }

   static RORCHCRHRCIRHCHROIRCOCCICRHOIR OROIHROHIRIOOOCCICOOOICHRCOCHI(Type var0) {
      Type var1 = RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RROHORHHOCRRCHIRICHHHCRCIRCCOO.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0);
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR()
         .OHRHORRHHRICOCIHCHORICOCRHRCCO(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(var1));
   }

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(Type var1, Type var2) {
      HashMap var3 = RRIOHIIROHIROCIHCICIIHRORCCRRC.newHashMap();
      populateTypeMappings(var3, COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1), COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2));
      return this.OHRHORRHHRICOCIHCHORICOCRHRCCO(var3);
   }

   RORCHCRHRCIRHCHROIRCOCCICRHOIR OHRHORRHHRICOCIHCHORICOCRHRCCO(Map<RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI, ? extends Type> var1) {
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(this.HHORIORCHCIORHORCOHOCHOIHHORIR.IIORCRCOIOOCCOHHOOIHOOOROOCHRH(var1));
   }

   private static void populateTypeMappings(final Map<RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI, Type> var0, Type var1, final Type var2) {
      if (!var1.equals(var2)) {
         (new IROORICIORORHHCIRCHOCRHIOOCHHR() {
               @Override
               void visitTypeVariable(TypeVariable<?> var1) {
                  var0.put(new RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI(var1), var2);
               }

               @Override
               void visitWildcardType(WildcardType var1) {
                  if (var2 instanceof WildcardType) {
                     WildcardType var2x = (WildcardType)var2;
                     Type[] var3 = var1.getUpperBounds();
                     Type[] var4 = var2x.getUpperBounds();
                     Type[] var5 = var1.getLowerBounds();
                     Type[] var6 = var2x.getLowerBounds();
                     COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
                        var3.length == var4.length && var5.length == var6.length, "Incompatible type: %s vs. %s", var1, var2
                     );

                     for (int var7 = 0; var7 < var3.length; var7++) {
                        RORCHCRHRCIRHCHROIRCOCCICRHOIR.populateTypeMappings(var0, var3[var7], var4[var7]);
                     }

                     for (int var8 = 0; var8 < var5.length; var8++) {
                        RORCHCRHRCIRHCHROIRCOCCICRHOIR.populateTypeMappings(var0, var5[var8], var6[var8]);
                     }
                  }
               }

               @Override
               void visitParameterizedType(ParameterizedType var1) {
                  if (!(var2 instanceof WildcardType)) {
                     ParameterizedType var2x = RORCHCRHRCIRHCHROIRCOCCICRHOIR.expectArgument(ParameterizedType.class, var2);
                     if (var1.getOwnerType() != null && var2x.getOwnerType() != null) {
                        RORCHCRHRCIRHCHROIRCOCCICRHOIR.populateTypeMappings(var0, var1.getOwnerType(), var2x.getOwnerType());
                     }

                     COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1.getRawType().equals(var2x.getRawType()), "Inconsistent raw type: %s vs. %s", var1, var2);
                     Type[] var3 = var1.getActualTypeArguments();
                     Type[] var4 = var2x.getActualTypeArguments();
                     COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var3.length == var4.length, "%s not compatible with %s", var1, var2x);

                     for (int var5 = 0; var5 < var3.length; var5++) {
                        RORCHCRHRCIRHCHROIRCOCCICRHOIR.populateTypeMappings(var0, var3[var5], var4[var5]);
                     }
                  }
               }

               @Override
               void visitGenericArrayType(GenericArrayType var1) {
                  if (!(var2 instanceof WildcardType)) {
                     Type var2x = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.getComponentType(var2);
                     COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2x != null, "%s is not an array type.", var2);
                     RORCHCRHRCIRHCHROIRCOCCICRHOIR.populateTypeMappings(var0, var1.getGenericComponentType(), var2x);
                  }
               }

               @Override
               void visitClass(Class<?> var1) {
                  if (!(var2 instanceof WildcardType)) {
                     throw new IllegalArgumentException("No type mapping from " + var1 + " to " + var2);
                  }
               }
            })
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{var1});
      }
   }

   public Type resolveType(Type var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      if (var1 instanceof TypeVariable) {
         return this.HHORIORCHCIORHORCOHOCHOIHHORIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR((TypeVariable<?>)var1);
      } else if (var1 instanceof ParameterizedType) {
         return this.resolveParameterizedType((ParameterizedType)var1);
      } else if (var1 instanceof GenericArrayType) {
         return this.resolveGenericArrayType((GenericArrayType)var1);
      } else {
         return (Type)(var1 instanceof WildcardType ? this.resolveWildcardType((WildcardType)var1) : var1);
      }
   }

   Type[] resolveTypesInPlace(Type[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = this.resolveType(var1[var2]);
      }

      return var1;
   }

   private Type[] resolveTypes(Type[] var1) {
      Type[] var2 = new Type[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.resolveType(var1[var3]);
      }

      return var2;
   }

   private WildcardType resolveWildcardType(WildcardType var1) {
      Type[] var2 = var1.getLowerBounds();
      Type[] var3 = var1.getUpperBounds();
      return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CRRCORCHIOCRROCCCHRORCOORCCRCI(this.resolveTypes(var2), this.resolveTypes(var3));
   }

   private Type resolveGenericArrayType(GenericArrayType var1) {
      Type var2 = var1.getGenericComponentType();
      Type var3 = this.resolveType(var2);
      return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newArrayType(var3);
   }

   private ParameterizedType resolveParameterizedType(ParameterizedType var1) {
      Type var2 = var1.getOwnerType();
      Type var3 = var2 == null ? null : this.resolveType(var2);
      Type var4 = this.resolveType(var1.getRawType());
      Type[] var5 = var1.getActualTypeArguments();
      Type[] var6 = this.resolveTypes(var5);
      return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newParameterizedTypeWithOwner(var3, (Class<?>)var4, var6);
   }

   private static <T> T expectArgument(Class<T> var0, Object var1) {
      try {
         return (T)var0.cast(var1);
      } catch (ClassCastException var3) {
         throw new IllegalArgumentException(var1 + " is not a " + var0.getSimpleName());
      }
   }

   private static class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
      static final RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH RROHORHHOCRRCHIRICHHHCRCIRCCOO = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
      private final AtomicInteger HIIOHCOCRCCOIIIOOIRHOHORCOHIOO;

      private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
         this(new AtomicInteger());
      }

      private CIHOHRHCCIIHROIICOIICCHCHRHHOH(AtomicInteger var1) {
         this.HIIOHCOCRCCOIIIOOIRHOHORCOHIOO = var1;
      }

      final Type CCCRIROROCORHRRIIOCIOHRCROIOHH(Type var1) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         if (var1 instanceof Class) {
            return var1;
         } else if (var1 instanceof TypeVariable) {
            return var1;
         } else if (var1 instanceof GenericArrayType) {
            GenericArrayType var8 = (GenericArrayType)var1;
            return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newArrayType(
               this.IICOORCHCHICIIOROORCHCCCRHCIOH().CCCRIROROCORHRRIIOCIOHRCROIOHH(var8.getGenericComponentType())
            );
         } else if (!(var1 instanceof ParameterizedType)) {
            if (var1 instanceof WildcardType) {
               WildcardType var7 = (WildcardType)var1;
               Type[] var9 = var7.getLowerBounds();
               return (Type)(var9.length == 0 ? this.captureAsTypeVariable(var7.getUpperBounds()) : var1);
            } else {
               throw new AssertionError("must have been one of the known types");
            }
         } else {
            ParameterizedType var2 = (ParameterizedType)var1;
            Class var3 = (Class)var2.getRawType();
            TypeVariable[] var4 = var3.getTypeParameters();
            Type[] var5 = var2.getActualTypeArguments();

            for (int var6 = 0; var6 < var5.length; var6++) {
               var5[var6] = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var4[var6]).CCCRIROROCORHRRIIOCIOHRCROIOHH(var5[var6]);
            }

            return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newParameterizedTypeWithOwner(
               this.IICOORCHCHICIIOROORCHCCCRHCIOH().captureNullable(var2.getOwnerType()), var3, var5
            );
         }
      }

      TypeVariable<?> captureAsTypeVariable(Type[] var1) {
         String var2 = "capture#"
            + this.HIIOHCOCRCCOIIIOOIRHOHORCOHIOO.incrementAndGet()
            + "-of ? extends "
            + ORIRROORIIOOHHOHRIHCCRRHIORIOI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR('&').IROORICIORORHHCIRCHOCRHIOOCHHR(var1);
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newArtificialTypeVariable(RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class, var2, var1);
      }

      private RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH OROIHROHIRIOOOCCICOOOICHRCOCHI(final TypeVariable<?> var1) {
         return new RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.HIIOHCOCRCCOIIIOOIRHOHORCOHIOO) {
            @Override
            TypeVariable<?> captureAsTypeVariable(Type[] var1x) {
               LinkedHashSet var2 = new LinkedHashSet<>(Arrays.asList(var1x));
               var2.addAll(Arrays.asList(var1.getBounds()));
               if (var2.size() > 1) {
                  var2.remove(Object.class);
               }

               return super.captureAsTypeVariable(var2.toArray(new Type[0]));
            }
         };
      }

      private RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH IICOORCHCHICIIOROORCHCCCRHCIOH() {
         return new RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.HIIOHCOCRCCOIIIOOIRHOHORCOHIOO);
      }

      private Type captureNullable(@Nullable Type var1) {
         return var1 == null ? null : this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
      }
   }

   static final class ORHIICHHOORORCHROCCICIIICCRHHI {
      private final TypeVariable<?> HOCIOIOICOICRCHOORHHIHIIIIRIIO;

      ORHIICHHOORORCHROCCICIIICCRHHI(TypeVariable<?> var1) {
         this.HOCIOIOICOICRCHOORHHIHIIIIRIIO = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      public int hashCode() {
         return CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(
            this.HOCIOIOICOICRCHOORHHIHIIIIRIIO.getGenericDeclaration(), this.HOCIOIOICOICRCHOORHHIHIIIIRIIO.getName()
         );
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 instanceof RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI) {
            RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)var1;
            return this.equalsTypeVariable(var2.HOCIOIOICOICRCHOORHHIHIIIIRIIO);
         } else {
            return false;
         }
      }

      @Override
      public String toString() {
         return this.HOCIOIOICOICRCHOORHHIHIIIIRIIO.toString();
      }

      static RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI CIHOHRHCCIIHROIICOIICCHCHRHHOH(Type var0) {
         return var0 instanceof TypeVariable ? new RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI((TypeVariable<?>)var0) : null;
      }

      boolean equalsType(Type var1) {
         return var1 instanceof TypeVariable ? this.equalsTypeVariable((TypeVariable<?>)var1) : false;
      }

      private boolean equalsTypeVariable(TypeVariable<?> var1) {
         return this.HOCIOIOICOICRCHOORHHIHIIIIRIIO.getGenericDeclaration().equals(var1.getGenericDeclaration())
            && this.HOCIOIOICOICRCHOORHHIHIIIIRIIO.getName().equals(var1.getName());
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      private final IRHCOCCOCCIHRORORCRHOHHRIIOORO<RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI, Type> HHHHIHIRCRHROIIHCIRCIICHORIHRO;

      OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         this.HHHHIHIRCRHROIIHCIRCIICHORIHRO = IRHCOCCOCCIHRORORCRHOHHRIIOORO.OCHICCCHHHIIROOCRHIIIHOHICOHOR();
      }

      private OROIHROHIRIOOOCCICOOOICHRCOCHI(IRHCOCCOCCIHRORORCRHOHHRIIOORO<RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI, Type> var1) {
         this.HHHHIHIRCRHROIIHCIRCIICHORIHRO = var1;
      }

      final RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI IIORCRCOIOOCCOHHOOIHOOOROOCHRH(
         Map<RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI, ? extends Type> var1
      ) {
         IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = IRHCOCCOCCIHRORORCRHOHHRIIOORO.HICCCROOCCCIHCRCOICOOOHRIHCCHO();
         var2.IHHIHHCRHRRICOORHOOHRIHRHICRRH(this.HHHHIHIRCRHROIIHCIRCIICHORIHRO);

         for (Entry var4 : var1.entrySet()) {
            RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var5 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)var4.getKey();
            Type var6 = (Type)var4.getValue();
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var5.equalsType(var6), "Type variable %s bound to itself", var5);
            var2.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var5, var6);
         }

         return new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2.RRIIROHRCOOIOIORIRROICHHIRHHOR());
      }

      final Type RHCIRCIHHHIORORHORCHCOIHCRHRHR(final TypeVariable<?> var1) {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI() {
            @Override
            public Type RHCIRCIHHHIORORHORCHCOIHCRHRHR(TypeVariable<?> var1x, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
               return (Type)(var1x.getGenericDeclaration().equals(var1.getGenericDeclaration())
                  ? var1x
                  : OROIHROHIRIOOOCCICOOOICHRCOCHI.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var2));
            }
         };
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3);
      }

      Type RHCIRCIHHHIORORHORCHCOIHCRHRHR(TypeVariable<?> var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         Type var3 = this.HHHHIHIRCRHROIIHCIRCIICHORIHRO.get(new RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI(var1));
         if (var3 == null) {
            Type[] var4 = var1.getBounds();
            if (var4.length == 0) {
               return var1;
            } else {
               Type[] var5 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR(var2).resolveTypes(var4);
               return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRIICCHRHHICRCOIOHHOCOOIHCHROR
                     && Arrays.equals((Object[])var4, (Object[])var5)
                  ? var1
                  : OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newArtificialTypeVariable(var1.getGenericDeclaration(), var1.getName(), var5);
            }
         } else {
            return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(var2).resolveType(var3);
         }
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends IROORICIORORHHCIRCHOCRHIOOCHHR {
      private final Map<RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI, Type> CICIRHORRRHRRCIHRROHCCCHIOCCHO = RRIOHIIROHIROCIHCICIIHRORCCRRC.newHashMap();

      static IRHCOCCOCCIHRORORCRHOHHRIIOORO<RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI, Type> ORHIICHHOORORCHROCCICIIICCRHHI(Type var0) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
         var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{var0});
         return IRHCOCCOCCIHRORORCRHOHHRIIOORO.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(var1.CICIRHORRRHRRCIHRROHCCCHIOCCHO);
      }

      @Override
      void visitClass(Class<?> var1) {
         this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{var1.getGenericSuperclass()});
         this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1.getGenericInterfaces());
      }

      @Override
      void visitParameterizedType(ParameterizedType var1) {
         Class var2 = (Class)var1.getRawType();
         TypeVariable[] var3 = var2.getTypeParameters();
         Type[] var4 = var1.getActualTypeArguments();
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(var3.length == var4.length);

         for (int var5 = 0; var5 < var3.length; var5++) {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(new RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI(var3[var5]), var4[var5]);
         }

         this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{var2});
         this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{var1.getOwnerType()});
      }

      @Override
      void visitTypeVariable(TypeVariable<?> var1) {
         this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1.getBounds());
      }

      @Override
      void visitWildcardType(WildcardType var1) {
         this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1.getUpperBounds());
      }

      private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var1, Type var2) {
         if (!this.CICIRHORRRHRRCIHRROHCCCHIOCCHO.containsKey(var1)) {
            for (Type var3 = var2;
               var3 != null;
               var3 = this.CICIRHORRRHRRCIHRROHCCCHIOCCHO
                  .get(RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var3))
            ) {
               if (var1.equalsType(var3)) {
                  Type var4 = var2;

                  while (var4 != null) {
                     var4 = this.CICIRHORRRHRRCIHRROHCCCHIOCCHO
                        .remove(RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4));
                  }

                  return;
               }
            }

            this.CICIRHORRRHRRCIHRROHCCCHIOCCHO.put(var1, var2);
         }
      }
   }
}
