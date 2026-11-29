package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRIRHCIHRHIIORRRCOIHOOHHIRIHOI;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

abstract class IROORICIORORHHCIRCHOCRHIOOCHHR {
   private final Set<Type> ROOIROOIRCICRHOHCIOOCOIHIIHOCR = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.newHashSet();

   public final void CIHOHRHCCIIHROIICOIICCHCHRHHOH(Type... var1) {
      for (Type var5 : var1) {
         if (var5 != null && this.ROOIROOIRCICRHOHCIOOCOIHIIHOCR.add(var5)) {
            boolean var6 = false;

            try {
               if (var5 instanceof TypeVariable) {
                  this.visitTypeVariable((TypeVariable<?>)var5);
               } else if (var5 instanceof WildcardType) {
                  this.visitWildcardType((WildcardType)var5);
               } else if (var5 instanceof ParameterizedType) {
                  this.visitParameterizedType((ParameterizedType)var5);
               } else if (var5 instanceof Class) {
                  this.visitClass((Class<?>)var5);
               } else {
                  if (!(var5 instanceof GenericArrayType)) {
                     throw new AssertionError("Unknown type: " + var5);
                  }

                  this.visitGenericArrayType((GenericArrayType)var5);
               }

               var6 = true;
            } finally {
               if (!var6) {
                  this.ROOIROOIRCICRHOHCIOOCOIHIIHOCR.remove(var5);
               }
            }
         }
      }
   }

   void visitClass(Class<?> var1) {
   }

   void visitGenericArrayType(GenericArrayType var1) {
   }

   void visitParameterizedType(ParameterizedType var1) {
   }

   void visitTypeVariable(TypeVariable<?> var1) {
   }

   void visitWildcardType(WildcardType var1) {
   }
}
