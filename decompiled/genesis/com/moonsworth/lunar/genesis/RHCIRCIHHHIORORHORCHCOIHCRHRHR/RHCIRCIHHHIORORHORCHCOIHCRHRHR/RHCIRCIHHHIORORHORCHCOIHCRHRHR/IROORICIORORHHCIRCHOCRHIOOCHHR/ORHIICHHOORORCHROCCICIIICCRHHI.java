package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import org.checkerframework.checker.nullness.qual.Nullable;

class ORHIICHHOORORCHROCCICIIICCRHHI extends AccessibleObject implements Member {
   private final AccessibleObject OIHRIIOIHOHOHRIOIICOOROOCOHRHH;
   private final Member ORHOORHRHORRCOORHCHIRICCCCRHOR;

   <M extends AccessibleObject & Member> ORHIICHHOORORCHROCCICIIICCRHHI(M var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      this.OIHRIIOIHOHOHRIOIICOOROOCOHRHH = var1;
      this.ORHOORHRHORRCOORHCHIRICCCCRHOR = (Member)var1;
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<?> RICCRICIOIHOHHHOHIIHOORORIHOCR() {
      return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(this.getDeclaringClass());
   }

   @Override
   public final boolean isAnnotationPresent(Class<? extends Annotation> var1) {
      return this.OIHRIIOIHOHOHRIOIICOOROOCOHRHH.isAnnotationPresent(var1);
   }

   @Override
   public final <A extends Annotation> A getAnnotation(Class<A> var1) {
      return this.OIHRIIOIHOHOHRIOIICOOROOCOHRHH.getAnnotation(var1);
   }

   @Override
   public final Annotation[] getAnnotations() {
      return this.OIHRIIOIHOHOHRIOIICOOROOCOHRHH.getAnnotations();
   }

   @Override
   public final Annotation[] getDeclaredAnnotations() {
      return this.OIHRIIOIHOHOHRIOIICOOROOCOHRHH.getDeclaredAnnotations();
   }

   @Override
   public final void setAccessible(boolean var1) {
      this.OIHRIIOIHOHOHRIOIICOOROOCOHRHH.setAccessible(var1);
   }

   @Override
   public final boolean isAccessible() {
      return this.OIHRIIOIHOHOHRIOIICOOROOCOHRHH.isAccessible();
   }

   @Override
   public Class<?> getDeclaringClass() {
      return this.ORHOORHRHORRCOORHCHIRICCCCRHOR.getDeclaringClass();
   }

   @Override
   public final String getName() {
      return this.ORHOORHRHORRCOORHCHIRICCCCRHOR.getName();
   }

   @Override
   public final int getModifiers() {
      return this.ORHOORHRHORRCOORHCHIRICCCCRHOR.getModifiers();
   }

   @Override
   public final boolean isSynthetic() {
      return this.ORHOORHRHORRCOORHCHIRICCCCRHOR.isSynthetic();
   }

   public final boolean IHCCIRROCRIHRORCHHHRICRRIOIROO() {
      return Modifier.isPublic(this.getModifiers());
   }

   public final boolean RIIICRIOOOCRCIHCIHRICIRCHRIICO() {
      return Modifier.isProtected(this.getModifiers());
   }

   public final boolean RIROIIHOROCHCOCIORRROIHHIICIHI() {
      return !this.HHOOHOCHICHCIRRIOIRRRHHCRIRCII() && !this.IHCCIRROCRIHRORCHHHRICRRIOIROO() && !this.RIIICRIOOOCRCIHCIHRICIRCHRIICO();
   }

   public final boolean HHOOHOCHICHCIRRIOIRRRHHCRIRCII() {
      return Modifier.isPrivate(this.getModifiers());
   }

   public final boolean RCICIHIORCHOCHCRRICROICOOCIROI() {
      return Modifier.isStatic(this.getModifiers());
   }

   public final boolean CHHOCOORHOIROORCHRHCOCIHCHOIRI() {
      return Modifier.isFinal(this.getModifiers());
   }

   public final boolean RHOOCRIORIRCRHCCCICOHOOOHIHCCO() {
      return Modifier.isAbstract(this.getModifiers());
   }

   public final boolean IOROCRRCIORCCHHCIHOHHCOIIHHCIH() {
      return Modifier.isNative(this.getModifiers());
   }

   public final boolean HOCHRIHHCRHHCOIRRIOOCRIOCRHCCR() {
      return Modifier.isSynchronized(this.getModifiers());
   }

   final boolean CRRRICIOOORHROHOOHRRRIIOHCCIRH() {
      return Modifier.isVolatile(this.getModifiers());
   }

   final boolean IHIRHICOCCIRHCRIRCROOCOHHOHCOC() {
      return Modifier.isTransient(this.getModifiers());
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (!(var1 instanceof ORHIICHHOORORCHROCCICIIICCRHHI)) {
         return false;
      } else {
         ORHIICHHOORORCHROCCICIIICCRHHI var2 = (ORHIICHHOORORCHROCCICIIICCRHHI)var1;
         return this.RICCRICIOIHOHHHOHIIHOORORIHOCR().equals(var2.RICCRICIOIHOHHHOHIIHOORORIHOCR())
            && this.ORHOORHRHORRCOORHCHIRICCCCRHOR.equals(var2.ORHOORHRHORRCOORHCHIRICCCCRHOR);
      }
   }

   @Override
   public int hashCode() {
      return this.ORHOORHRHORRCOORHCHIRICCCCRHOR.hashCode();
   }

   @Override
   public String toString() {
      return this.ORHOORHRHORRCOORHCHIRICCCCRHOR.toString();
   }
}
