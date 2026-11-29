package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIIRCOCIRRROCRCICORRRIOCRRIRRC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH<T, R> extends ORHIICHHOORORCHROCCICIIICCRHHI implements GenericDeclaration {
   <M extends AccessibleObject & Member> CCCRIROROCORHRRIIOCIOHRCROIOHH(M var1) {
      super((M)var1);
   }

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH<?, Object> ORHIICHHOORORCHROCCICIIICCRHHI(Method var0) {
      return new CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0);
   }

   public static <T> CCCRIROROCORHRRIIOCIOHRCROIOHH<T, T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Constructor<T> var0) {
      return new CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0);
   }

   public abstract boolean isOverridable();

   public abstract boolean isVarArgs();

   @CanIgnoreReturnValue
   public final R RORCHCRHRCIRHCHROIRCOCCICRHOIR(@Nullable T var1, Object... var2) {
      return (R)this.invokeInternal(var1, COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2));
   }

   public final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends R> OHCIRICHHRIOICRCHHIOICHCRROIRO() {
      return (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends R>)IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI(this.getGenericReturnType());
   }

   public final CIIRCOCIRRROCRCICORRRIOCRRIRRC<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> RIOCHROIHOOICRIORHOHOOICHIRRCR() {
      Type[] var1 = this.getGenericParameterTypes();
      Annotation[][] var2 = this.getParameterAnnotations();
      AnnotatedType[] var3 = this.getAnnotatedParameterTypes();
      CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.OCCORCOOIOICCRHCCOHHOIHCHRRRHR();

      for (int var5 = 0; var5 < var1.length; var5++) {
         var4.RHCRORHHHHHOOICIOORORRHCIHOCII(
            new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(this, var5, IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI(var1[var5]), var2[var5], var3[var5])
         );
      }

      return var4.IRICRCRCICCCCCROOCOOCOHRIORHRC();
   }

   public final CIIRCOCIRRROCRCICORRRIOCRRIRRC<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends Throwable>> HRIRRRICHOICHHHRORRICRRRHHOHHI() {
      CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.OCCORCOOIOICCRHCCOHHOIHCHRRRHR();

      for (Type var5 : this.getGenericExceptionTypes()) {
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var6 = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI(var5);
         var1.RHCRORHHHHHOOICIOORORRHCIHOCII(var6);
      }

      return var1.IRICRCRCICCCCCROOCOOCOHRIORHRC();
   }

   public final <R1 extends R> CCCRIROROCORHRRIIOCIOHRCROIOHH<T, R1> ROHCICOOOIRIROCCCORIROIOOORRCH(Class<R1> var1) {
      return this.ORHIICHHOORORCHROCCICIIICCRHHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var1));
   }

   public final <R1 extends R> CCCRIROROCORHRRIIOCIOHRCROIOHH<T, R1> ORHIICHHOORORCHROCCICIIICCRHHI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<R1> var1) {
      if (!var1.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.OHCIRICHHRIOICRCHHIOICHCRROIRO())) {
         throw new IllegalArgumentException("Invokable is known to return " + this.OHCIRICHHRIOICRCHHIOICHCRROIRO() + ", not " + var1);
      } else {
         return this;
      }
   }

   @Override
   public final Class<? super T> getDeclaringClass() {
      return (Class<? super T>)super.getDeclaringClass();
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> RICCRICIOIHOHHHOHIIHOORORIHOCR() {
      return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OIOHOIHIOIHOOIRCICHCHROCIHIHCR((Class<T>)this.getDeclaringClass());
   }

   abstract Object invokeInternal(@Nullable Object var1, Object[] var2);

   abstract Type[] getGenericParameterTypes();

   abstract AnnotatedType[] getAnnotatedParameterTypes();

   abstract Type[] getGenericExceptionTypes();

   abstract Annotation[][] getParameterAnnotations();

   abstract Type getGenericReturnType();

   public abstract AnnotatedType getAnnotatedReturnType();

   static class OROIHROHIRIOOOCCICOOOICHRCOCHI<T> extends CCCRIROROCORHRRIIOCIOHRCROIOHH<T, Object> {
      final Method RHOOOIHRCCIHCICCIRRIRHROCCHOCO;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(Method var1) {
         super(var1);
         this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO = var1;
      }

      @Override
      final Object invokeInternal(@Nullable Object var1, Object[] var2) {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.invoke(var1, var2);
      }

      @Override
      Type getGenericReturnType() {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.getGenericReturnType();
      }

      @Override
      Type[] getGenericParameterTypes() {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.getGenericParameterTypes();
      }

      @Override
      AnnotatedType[] getAnnotatedParameterTypes() {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.getAnnotatedParameterTypes();
      }

      @Override
      public AnnotatedType getAnnotatedReturnType() {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.getAnnotatedReturnType();
      }

      @Override
      Type[] getGenericExceptionTypes() {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.getGenericExceptionTypes();
      }

      @Override
      final Annotation[][] getParameterAnnotations() {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.getParameterAnnotations();
      }

      @Override
      public final TypeVariable<?>[] getTypeParameters() {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.getTypeParameters();
      }

      @Override
      public final boolean isOverridable() {
         return !this.CHHOCOORHOIROORCHRHCOCIHCHOIRI()
            && !this.HHOOHOCHICHCIRRIOIRRRHHCRIRCII()
            && !this.RCICIHIORCHOCHCRRICROICOOCIROI()
            && !Modifier.isFinal(this.getDeclaringClass().getModifiers());
      }

      @Override
      public final boolean isVarArgs() {
         return this.RHOOOIHRCCIHCICCIRRIRHROCCHOCO.isVarArgs();
      }
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<T> extends CCCRIROROCORHRRIIOCIOHRCROIOHH<T, T> {
      final Constructor<?> RICHOICRRCRHOIIIHHCORCRCRRRIRR;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Constructor<?> var1) {
         super(var1);
         this.RICHOICRRCRHOIIIHHCORCRCRRRIRR = var1;
      }

      @Override
      final Object invokeInternal(@Nullable Object var1, Object[] var2) {
         try {
            return this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.newInstance(var2);
         } catch (InstantiationException var4) {
            throw new RuntimeException(this.RICHOICRRCRHOIIIHHCORCRCRRRIRR + " failed.", var4);
         }
      }

      @Override
      Type getGenericReturnType() {
         Class var1 = this.getDeclaringClass();
         TypeVariable[] var2 = var1.getTypeParameters();
         return (Type)(var2.length > 0 ? OOIOHIROHHHOCIRHHIIIRROOOCHOCR.newParameterizedType(var1, var2) : var1);
      }

      @Override
      Type[] getGenericParameterTypes() {
         Type[] var1 = this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.getGenericParameterTypes();
         if (var1.length > 0 && this.mayNeedHiddenThis()) {
            Class[] var2 = this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.getParameterTypes();
            if (var1.length == var2.length && var2[0] == this.getDeclaringClass().getEnclosingClass()) {
               return Arrays.copyOfRange(var1, 1, var1.length);
            }
         }

         return var1;
      }

      @Override
      AnnotatedType[] getAnnotatedParameterTypes() {
         return this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.getAnnotatedParameterTypes();
      }

      @Override
      public AnnotatedType getAnnotatedReturnType() {
         return this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.getAnnotatedReturnType();
      }

      @Override
      Type[] getGenericExceptionTypes() {
         return this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.getGenericExceptionTypes();
      }

      @Override
      final Annotation[][] getParameterAnnotations() {
         return this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.getParameterAnnotations();
      }

      @Override
      public final TypeVariable<?>[] getTypeParameters() {
         TypeVariable[] var1 = this.getDeclaringClass().getTypeParameters();
         TypeVariable[] var2 = this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.getTypeParameters();
         TypeVariable[] var3 = new TypeVariable[var1.length + var2.length];
         System.arraycopy(var1, 0, var3, 0, var1.length);
         System.arraycopy(var2, 0, var3, var1.length, var2.length);
         return var3;
      }

      @Override
      public final boolean isOverridable() {
         return false;
      }

      @Override
      public final boolean isVarArgs() {
         return this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.isVarArgs();
      }

      private boolean mayNeedHiddenThis() {
         Class var1 = this.RICHOICRRCRHOIIIHHCORCRCRRRIRR.getDeclaringClass();
         if (var1.getEnclosingConstructor() != null) {
            return true;
         } else {
            Method var2 = var1.getEnclosingMethod();
            return var2 != null ? !Modifier.isStatic(var2.getModifiers()) : var1.getEnclosingClass() != null && !Modifier.isStatic(var1.getModifiers());
         }
      }
   }
}
