package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

abstract class OCHHHRRCORHOOIICIROCOCIORICCOH<T> {
   final Type OHHRHCOOCHIIIOOOHCCRORRHOHHIRI() {
      Type var1 = this.getClass().getGenericSuperclass();
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 instanceof ParameterizedType, "%s isn't parameterized", var1);
      return ((ParameterizedType)var1).getActualTypeArguments()[0];
   }
}
