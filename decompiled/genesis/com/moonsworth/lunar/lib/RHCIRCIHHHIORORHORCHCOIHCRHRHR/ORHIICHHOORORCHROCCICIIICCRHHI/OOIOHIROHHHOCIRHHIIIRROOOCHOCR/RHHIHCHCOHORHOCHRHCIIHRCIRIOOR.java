package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import java.util.Collection;
import java.util.Map;

public enum RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   Array,
   Collection,
   Map,
   POJO,
   Untyped,
   Integer,
   Float,
   Boolean,
   Enum,
   Textual,
   Binary,
   DateTime,
   OtherScalar;

   public static RHHIHCHCOHORHOCHRHCIIHRCIRIOOR fromClass(Class<?> var0, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1) {
      if (var0.isEnum()) {
         return Enum;
      } else if (var0.isArray()) {
         return var0 == byte[].class ? Binary : Array;
      } else if (Collection.class.isAssignableFrom(var0)) {
         return Collection;
      } else if (Map.class.isAssignableFrom(var0)) {
         return Map;
      } else {
         return var0 == String.class ? Textual : var1;
      }
   }
}
