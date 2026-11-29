package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Modifier;

public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   protected OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   }

   public abstract <A extends Annotation> A getAnnotation(Class<A> var1);

   public abstract boolean hasAnnotation(Class<?> var1);

   public abstract boolean RCOORCCHCORROOCRICIICHHOIOROOI(Class<? extends Annotation>[] var1);

   public abstract AnnotatedElement HOOOCOIHROHCICIOHHIHOOOHRORICC();

   protected abstract int getModifiers();

   public boolean isPublic() {
      return Modifier.isPublic(this.getModifiers());
   }

   public abstract String getName();

   public abstract com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI getType();

   public abstract Class<?> getRawType();

   @Deprecated
   public abstract Iterable<Annotation> IRRHICOIHIOOROOCHOHOIIOOOIRCHH();

   @Override
   public abstract boolean equals(Object var1);

   @Override
   public abstract int hashCode();

   @Override
   public abstract String toString();
}
