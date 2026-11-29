package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIIRCOCIRRROCRCICORRRIOCRRIRRC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIRRCRRCIICRRIRICCOHRROHIOICO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRHCOCCOCCIHRORORCRHOHHRIIOORO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OICRCCIHHCROIIIRRIOIIOOOHOHOIC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.nullness.qual.Nullable;

final class OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   private static final HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Type, String> IIRHRCRIOORIRCRIRHRIIRHIOOHROC = new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<Type, String>() {
      public String apply(Type var1) {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.typeName(var1);
      }
   };
   private static final ORIRROORIIOOHHOHRIHCCRRHIORIOI OHHOCRICIOROOIOICICCOHRHCRCCHC = ORIRROORIIOOHHOHRIHCCRRHIORIOI.RIRIROHCOOROCCICIHORROICHOHCII(", ")
      .CCIOOROOHCOCIOCIIOCCCHIHHHOHOI("null");

   static Type newArrayType(Type var0) {
      if (var0 instanceof WildcardType) {
         WildcardType var1 = (WildcardType)var0;
         Type[] var2 = var1.getLowerBounds();
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2.length <= 1, "Wildcard cannot have more than one lower bounds.");
         if (var2.length == 1) {
            return supertypeOf(newArrayType(var2[0]));
         } else {
            Type[] var3 = var1.getUpperBounds();
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var3.length == 1, "Wildcard should have only one upper bound.");
            return subtypeOf(newArrayType(var3[0]));
         }
      } else {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.newArrayType(var0);
      }
   }

   static ParameterizedType newParameterizedTypeWithOwner(@Nullable Type var0, Class<?> var1, Type... var2) {
      if (var0 == null) {
         return newParameterizedType(var1, var2);
      } else {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1.getEnclosingClass() != null, "Owner type for unenclosed %s", var1);
         return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1, var2);
      }
   }

   static ParameterizedType newParameterizedType(Class<?> var0, Type... var1) {
      return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.JVM_BEHAVIOR.getOwnerType(var0), var0, var1
      );
   }

   static <D extends GenericDeclaration> TypeVariable<D> newArtificialTypeVariable(D var0, String var1, Type... var2) {
      return newTypeVariableImpl((D)var0, var1, var2.length == 0 ? new Type[]{Object.class} : var2);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static WildcardType subtypeOf(Type var0) {
      return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CRRCORCHIOCRROCCCHRORCOORCCRCI(new Type[0], new Type[]{var0});
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static WildcardType supertypeOf(Type var0) {
      return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CRRCORCHIOCRROCCCHRORCOORCCRCI(new Type[]{var0}, new Type[]{Object.class});
   }

   static String toString(Type var0) {
      return var0 instanceof Class ? ((Class)var0).getName() : var0.toString();
   }

   @Nullable
   static Type getComponentType(Type var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      final AtomicReference var1 = new AtomicReference();
      (new IROORICIORORHHCIRCHOCRHIOOCHHR() {
         @Override
         void visitTypeVariable(TypeVariable<?> var1x) {
            var1.set(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.subtypeOfComponentType(var1x.getBounds()));
         }

         @Override
         void visitWildcardType(WildcardType var1x) {
            var1.set(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.subtypeOfComponentType(var1x.getUpperBounds()));
         }

         @Override
         void visitGenericArrayType(GenericArrayType var1x) {
            var1.set(var1x.getGenericComponentType());
         }

         @Override
         void visitClass(Class<?> var1x) {
            var1.set(var1x.getComponentType());
         }
      }).CIHOHRHCCIIHROIICOIICCHCHRHHOH(new Type[]{var0});
      return (Type)var1.get();
   }

   @Nullable
   private static Type subtypeOfComponentType(Type[] var0) {
      for (Type var4 : var0) {
         Type var5 = getComponentType(var4);
         if (var5 != null) {
            if (var5 instanceof Class) {
               Class var6 = (Class)var5;
               if (var6.isPrimitive()) {
                  return var6;
               }
            }

            return subtypeOf(var5);
         }
      }

      return null;
   }

   private static <D extends GenericDeclaration> TypeVariable<D> newTypeVariableImpl(D var0, String var1, Type[] var2) {
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RCOORCCHCORROOCRICIICHHOIOROOI var3 = new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RCOORCCHCORROOCRICIICHHOIOROOI<>(var0, var1, var2);
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.newProxy(
         TypeVariable.class, new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var3)
      );
   }

   private static Type[] toArray(Collection<Type> var0) {
      return var0.toArray(new Type[0]);
   }

   private static Iterable<Type> filterUpperBounds(Iterable<Type> var0) {
      return OICRCCIHHCROIIIRRIOIIOOOHOHOIC.ORHIICHHOORORCHROCCICIIICCRHHI(
         var0, IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI(IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.CICCHHOOCIHHOIIORCICIIHCCHRHOI(Object.class))
      );
   }

   private static void disallowPrimitiveType(Type[] var0, String var1) {
      for (Type var5 : var0) {
         if (var5 instanceof Class) {
            Class var6 = (Class)var5;
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var6.isPrimitive(), "Primitive type '%s' used as %s", var6, var1);
         }
      }
   }

   static Class<?> getArrayClass(Class<?> var0) {
      return Array.newInstance(var0, 0).getClass();
   }

   private OOIOHIROHHHOCIRHHIIIRROOOCHOCR() {
   }

   private static final class CCCRIROROCORHRRIIOCIOHRCROIOHH implements Serializable, ParameterizedType {
      @Nullable
      private final Type HIHOCOCHHCRCCHIIRRHCHCIRIROORO;
      private final CIIRCOCIRRROCRCICORRRIOCRRIRRC<Type> CIHHCIHHCIHCHRCRIOOIIOROHOOIRC;
      private final Class<?> RCRHCORHHHCRRCOORHCRRCORIHHHRO;
      private static final long ORCCIORCHHRHRRCOIRHIOICHCRCROI = 0L;

      CCCRIROROCORHRRIIOCIOHRCROIOHH(@Nullable Type var1, Class<?> var2, Type[] var3) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var3.length == var2.getTypeParameters().length);
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.disallowPrimitiveType(var3, "type parameter");
         this.HIHOCOCHHCRCCHIIRRHCHCIRIROORO = var1;
         this.RCRHCORHHHCRRCOORHCRRCORIHHHRO = var2;
         this.CIHHCIHHCIHCHRCRIOOIIOROHOOIRC = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.usedInGenericType(var3);
      }

      @Override
      public Type[] getActualTypeArguments() {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.toArray(this.CIHHCIHHCIHCHRCRIOOIIOROHOOIRC);
      }

      @Override
      public Type getRawType() {
         return this.RCRHCORHHHCRRCOORHCRRCORIHHHRO;
      }

      @Override
      public Type getOwnerType() {
         return this.HIHOCOCHHCRCCHIIRRHCHCIRIROORO;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.HIHOCOCHHCRCCHIIRRHCHCIRIROORO != null && OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.jdkTypeDuplicatesOwnerName()) {
            var1.append(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.typeName(this.HIHOCOCHHCRCCHIIRRHCHCIRIROORO)).append('.');
         }

         return var1.append(this.RCRHCORHHHCRRCOORHCRRCORIHHHRO.getName())
            .append('<')
            .append(
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OHHOCRICIOROOIOICICCOHRHCRCCHC
                  .CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     OICRCCIHHCROIIIRRIOIIOOOHOHOIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        this.CIHHCIHHCIHCHRCRIOOIIOROHOOIRC, OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IIRHRCRIOORIRCRIRHRIIRHIOOHROC
                     )
                  )
            )
            .append('>')
            .toString();
      }

      @Override
      public int hashCode() {
         return (this.HIHOCOCHHCRCCHIIRRHCHCIRIROORO == null ? 0 : this.HIHOCOCHHCRCCHIIRRHCHCIRIROORO.hashCode())
            ^ this.CIHHCIHHCIHCHRCRIOOIIOROHOOIRC.hashCode()
            ^ this.RCRHCORHHHCRRCOORHCRRCORIHHHRO.hashCode();
      }

      @Override
      public boolean equals(Object var1) {
         if (!(var1 instanceof ParameterizedType)) {
            return false;
         } else {
            ParameterizedType var2 = (ParameterizedType)var1;
            return this.getRawType().equals(var2.getRawType())
               && CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(this.getOwnerType(), var2.getOwnerType())
               && Arrays.equals((Object[])this.getActualTypeArguments(), (Object[])var2.getActualTypeArguments());
         }
      }
   }

   static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<X> {
      static final boolean IRIICCHRHHICRCOIOHHOCOOIHCHROR = !OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class.getTypeParameters()[0]
         .equals(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newArtificialTypeVariable(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class, "X"));
   }

   static final class CRRCORCHIOCRROCCCHRORCOORCCRCI implements Serializable, WildcardType {
      private final CIIRCOCIRRROCRCICORRRIOCRRIRRC<Type> HOICCOCHORRHOCCOCHRRHCHROOORIH;
      private final CIIRCOCIRRROCRCICORRRIOCRRIRRC<Type> COIROHRRHHOCHOICCRHOCHOCHRROIO;
      private static final long CORCHIROCCRCHCIICRORIIHOOHRORR = 0L;

      CRRCORCHIOCRROCCCHRORCOORCCRCI(Type[] var1, Type[] var2) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.disallowPrimitiveType(var1, "lower bound for wildcard");
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.disallowPrimitiveType(var2, "upper bound for wildcard");
         this.HOICCOCHORRHOCCOCHRRHCHROOORIH = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.usedInGenericType(var1);
         this.COIROHRRHHOCHOICCRHOCHOCHRROIO = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.usedInGenericType(var2);
      }

      @Override
      public Type[] getLowerBounds() {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.toArray(this.HOICCOCHORRHOCCOCHRRHCHROOORIH);
      }

      @Override
      public Type[] getUpperBounds() {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.toArray(this.COIROHRRHHOCHOICCRHOCHOCHRROIO);
      }

      @Override
      public boolean equals(Object var1) {
         if (!(var1 instanceof WildcardType)) {
            return false;
         } else {
            WildcardType var2 = (WildcardType)var1;
            return this.HOICCOCHORRHOCCOCHRRHCHROOORIH.equals(Arrays.asList(var2.getLowerBounds()))
               && this.COIROHRRHHOCHOICCRHOCHOCHRROIO.equals(Arrays.asList(var2.getUpperBounds()));
         }
      }

      @Override
      public int hashCode() {
         return this.HOICCOCHORRHOCCOCHRRHCHROOORIH.hashCode() ^ this.COIROHRRHHOCHOICCRHOCHOCHRROIO.hashCode();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder("?");
         HIIRRCRRCIICRRIRICCOHRROHIOICO var2 = this.HOICCOCHORRHOCCOCHRRHCHROOORIH.COCHRCIRHHRCROOORIHRCIRHRHHCIH();

         while (var2.hasNext()) {
            Type var3 = (Type)var2.next();
            var1.append(" super ").append(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.typeName(var3));
         }

         for (Type var5 : OOIOHIROHHHOCIRHHIIIRROOOCHOCR.filterUpperBounds(this.COIROHRRHHOCHOICCRHOCHOCHRROIO)) {
            var1.append(" extends ").append(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.typeName(var5));
         }

         return var1.toString();
      }
   }

   static enum ORHIICHHOORORCHROCCICIIICCRHHI {
      JAVA6 {
         GenericArrayType newArrayType(Type var1) {
            return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
         }

         @Override
         Type usedInGenericType(Type var1) {
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
            if (var1 instanceof Class) {
               Class var2 = (Class)var1;
               if (var2.isArray()) {
                  return new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2.getComponentType());
               }
            }

            return var1;
         }
      },
      JAVA7 {
         @Override
         Type newArrayType(Type var1) {
            return (Type)(var1 instanceof Class
               ? OOIOHIROHHHOCIRHHIIIRROOOCHOCR.getArrayClass((Class<?>)var1)
               : new OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1));
         }

         @Override
         Type usedInGenericType(Type var1) {
            return COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         }
      },
      JAVA8 {
         @Override
         Type newArrayType(Type var1) {
            return JAVA7.newArrayType(var1);
         }

         @Override
         Type usedInGenericType(Type var1) {
            return JAVA7.usedInGenericType(var1);
         }

         @Override
         String typeName(Type var1) {
            try {
               Method var2 = Type.class.getMethod("getTypeName");
               return (String)var2.invoke(var1);
            } catch (NoSuchMethodException var3) {
               throw new AssertionError("Type.getTypeName should be available in Java 8");
            } catch (InvocationTargetException var4) {
               throw new RuntimeException(var4);
            } catch (IllegalAccessException var5) {
               throw new RuntimeException(var5);
            }
         }
      },
      JAVA9 {
         @Override
         Type newArrayType(Type var1) {
            return JAVA8.newArrayType(var1);
         }

         @Override
         Type usedInGenericType(Type var1) {
            return JAVA8.usedInGenericType(var1);
         }

         @Override
         String typeName(Type var1) {
            return JAVA8.typeName(var1);
         }

         @Override
         boolean jdkTypeDuplicatesOwnerName() {
            return false;
         }
      };

      static final OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI CURRENT;

      private ORHIICHHOORORCHROCCICIIICCRHHI() {
      }

      abstract Type newArrayType(Type var1);

      abstract Type usedInGenericType(Type var1);

      final CIIRCOCIRRROCRCICORRRIOCRRIRRC<Type> usedInGenericType(Type[] var1) {
         CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.OCCORCOOIOICCRHCCOHHOIHCHRRRHR();

         for (Type var6 : var1) {
            var2.RHCRORHHHHHOOICIOORORRHCIHOCII(this.usedInGenericType(var6));
         }

         return var2.IRICRCRCICCCCCROOCOOCOHRIORHRC();
      }

      String typeName(Type var1) {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.toString(var1);
      }

      boolean jdkTypeDuplicatesOwnerName() {
         return true;
      }

      static {
         if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
            if ((new OCHHHRRCORHOOIICIROCOCIORICCOH<Entry<String, int[][]>>() {
            }).OHHRHCOOCHIIIOOOHCCRORRHOHHIRI().toString().contains("java.util.Map.java.util.Map")) {
               CURRENT = JAVA8;
            } else {
               CURRENT = JAVA9;
            }
         } else if ((new OCHHHRRCORHOOIICIROCOCIORICCOH<int[]>() {
         }).OHHRHCOOCHIIIOOOHCCRORRHOHHIRI() instanceof Class) {
            CURRENT = JAVA7;
         } else {
            CURRENT = JAVA6;
         }
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI implements Serializable, GenericArrayType {
      private final Type IHRIICCRCRCOOOROIIIIROHOHOHOIC;
      private static final long OOIRCOICCRCOICCRICHHHOHRHIHHCO = 0L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(Type var1) {
         this.IHRIICCRCRCOOOROIIIIROHOHOHOIC = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI.CURRENT.usedInGenericType(var1);
      }

      @Override
      public Type getGenericComponentType() {
         return this.IHRIICCRCRCOOOROIIIIROHOHOHOIC;
      }

      @Override
      public String toString() {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.toString(this.IHRIICCRCRCOOOROIIIIROHOHOHOIC) + "[]";
      }

      @Override
      public int hashCode() {
         return this.IHRIICCRCRCOOOROIIIIROHOHOHOIC.hashCode();
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 instanceof GenericArrayType) {
            GenericArrayType var2 = (GenericArrayType)var1;
            return CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(this.getGenericComponentType(), var2.getGenericComponentType());
         } else {
            return false;
         }
      }
   }

   private static final class RCOORCCHCORROOCRICIICHHOIOROOI<D extends GenericDeclaration> {
      private final D COORHROOIRHCRIOIHHIIHIOCORORCC;
      private final String CIHHHOCOCRIOIHOCIRIOIHRORROICO;
      private final CIIRCOCIRRROCRCICORRRIOCRRIRRC<Type> OIHORRHROHHRCOIIICCHORHHIIHHCO;

      RCOORCCHCORROOCRICIICHHOIOROOI(D var1, String var2, Type[] var3) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.disallowPrimitiveType(var3, "bound for type variable");
         this.COORHROOIRHCRIOIHHIIHIOCORORCC = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull((D)var1);
         this.CIHHHOCOCRIOIHOCIRIOIHRORROICO = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
         this.OIHORRHROHHRCOIIICCHORHHIIHHCO = CIIRCOCIRRROCRCICORRRIOCRRIRRC.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var3);
      }

      public Type[] getBounds() {
         return OOIOHIROHHHOCIRHHIIIRROOOCHOCR.toArray(this.OIHORRHROHHRCOIIICCHORHHIIHHCO);
      }

      public D getGenericDeclaration() {
         return this.COORHROOIRHCRIOIHHIIHIOCORORCC;
      }

      public String getName() {
         return this.CIHHHOCOCRIOIHOCIRIOIHRORROICO;
      }

      public String getTypeName() {
         return this.CIHHHOCOCRIOIHOCIRIOIHRORROICO;
      }

      @Override
      public String toString() {
         return this.CIHHHOCOCRIOIHOCIRIOIHRORROICO;
      }

      @Override
      public int hashCode() {
         return this.COORHROOIRHCRIOIHHIIHIOCORORCC.hashCode() ^ this.CIHHHOCOCRIOIHOCIRIOIHRORROICO.hashCode();
      }

      @Override
      public boolean equals(Object var1) {
         if (OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRIICCHRHHICRCOIOHHOCOOIHCHROR) {
            if (var1 != null
               && Proxy.isProxyClass(var1.getClass())
               && Proxy.getInvocationHandler(var1) instanceof OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR) {
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4 = (OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)Proxy.getInvocationHandler(
                  var1
               );
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RCOORCCHCORROOCRICIICHHOIOROOI var3 = var4.IOOIHCIORCOCIHOOIHICIIOIOCOCOR;
               return this.CIHHHOCOCRIOIHOCIRIOIHRORROICO.equals(var3.getName())
                  && this.COORHROOIRHCRIOIHHIIHIOCORORCC.equals(var3.getGenericDeclaration())
                  && this.OIHORRHROHHRCOIIICCHORHHIIHHCO.equals(var3.OIHORRHROHHRCOIIICCHORHHIIHHCO);
            } else {
               return false;
            }
         } else if (!(var1 instanceof TypeVariable)) {
            return false;
         } else {
            TypeVariable var2 = (TypeVariable)var1;
            return this.CIHHHOCOCRIOIHOCIRIOIHRORROICO.equals(var2.getName()) && this.COORHROOIRHCRIOIHHIIHIOCORORCC.equals(var2.getGenericDeclaration());
         }
      }
   }

   private static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      OWNED_BY_ENCLOSING_CLASS {
         @Nullable
         @Override
         Class<?> getOwnerType(Class<?> var1) {
            return var1.getEnclosingClass();
         }
      },
      LOCAL_CLASS_HAS_NO_OWNER {
         @Nullable
         @Override
         Class<?> getOwnerType(Class<?> var1) {
            return var1.isLocalClass() ? null : var1.getEnclosingClass();
         }
      };

      static final OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR JVM_BEHAVIOR = detectJvmBehavior();

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Nullable
      abstract Class<?> getOwnerType(Class<?> var1);

      private static OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR detectJvmBehavior() {
         Class var0 = (new RHCIRCIHHHIORORHORCHCOIHCRHRHR<String>() {
         }).getClass();
         ParameterizedType var1 = (ParameterizedType)var0.getGenericSuperclass();

         for (OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 : values()) {
            class RHCIRCIHHHIORORHORCHCOIHCRHRHR<T> {
            }

            if (var5.getOwnerType(RHCIRCIHHHIORORHORCHCOIHCRHRHR.class) == var1.getOwnerType()) {
               return var5;
            }
         }

         throw new AssertionError();
      }
   }

   private static final class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements InvocationHandler {
      private static final IRHCOCCOCCIHRORORCRHOHHRIIOORO<String, Method> HRHOHORHROOIORHOOIRHIRRIOCOIHI;
      private final OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RCOORCCHCORROOCRICIICHHOIOROOI<?> IOOIHCIORCOCIHOOIHICIIOIOCOCOR;

      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RCOORCCHCORROOCRICIICHHOIOROOI<?> var1) {
         this.IOOIHCIORCOCIHOOIHICIIOIOCOCOR = var1;
      }

      @Override
      public Object invoke(Object var1, Method var2, Object[] var3) {
         String var4 = var2.getName();
         Method var5 = HRHOHORHROOIORHOOIRHIRRIOCOIHI.get(var4);
         if (var5 == null) {
            throw new UnsupportedOperationException(var4);
         } else {
            try {
               return var5.invoke(this.IOOIHCIORCOCIHOOIHICIIOIOCOCOR, var3);
            } catch (InvocationTargetException var7) {
               throw var7.getCause();
            }
         }
      }

      static {
         IRHCOCCOCCIHRORORCRHOHHRIIOORO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0 = IRHCOCCOCCIHRORORCRHOHHRIIOORO.HICCCROOCCCIHCRCOICOOOHRIHCCHO();

         for (Method var4 : OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RCOORCCHCORROOCRICIICHHOIOROOI.class.getMethods()) {
            if (var4.getDeclaringClass().equals(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RCOORCCHCORROOCRICIICHHOIOROOI.class)) {
               try {
                  var4.setAccessible(true);
               } catch (AccessControlException var6) {
               }

               var0.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var4.getName(), var4);
            }
         }

         HRHOHORHROOIORHOOIRHIRRIOCOIHI = var0.RRIIROHRCOOIOIORIRROICHHIRHHOR();
      }
   }
}
