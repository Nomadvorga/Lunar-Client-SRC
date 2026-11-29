package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI<T> implements Comparable<OROIHROHIRIOOOCCICOOOICHRCOCHI<T>> {
   protected final Type IRCOOORHIHCIOHHOIHOICCIHCCRCCO;

   protected OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      Type var1 = this.getClass().getGenericSuperclass();
      if (var1 instanceof Class) {
         throw new IllegalArgumentException("Internal error: TypeReference constructed without actual type information");
      } else {
         this.IRCOOORHIHCIOHHOIHOICCIHCCRCCO = ((ParameterizedType)var1).getActualTypeArguments()[0];
      }
   }

   public Type getType() {
      return this.IRCOOORHIHCIOHHOIHOICCIHCCRCCO;
   }

   public int ORHIICHHOORORCHROCCICIIICCRHHI(OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var1) {
      return 0;
   }
}
