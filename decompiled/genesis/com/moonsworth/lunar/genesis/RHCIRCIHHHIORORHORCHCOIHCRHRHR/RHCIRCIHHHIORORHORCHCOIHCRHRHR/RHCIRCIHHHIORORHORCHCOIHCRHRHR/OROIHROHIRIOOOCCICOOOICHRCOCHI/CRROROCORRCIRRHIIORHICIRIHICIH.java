package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class CRROROCORRCIRRHIIORHICIRIHICIH {
   private static final Double CHOHIOICHCCROCCROICHHHHRICRHIH = 0.0;
   private static final Float IHOHRIOOICIIORCOCCIOOHCHOCHCCH = 0.0F;

   private CRROROCORRCIRRHIIORHICIRIHICIH() {
   }

   @Nullable
   public static <T> T defaultValue(Class<T> var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      if (var0 == boolean.class) {
         return (T)Boolean.FALSE;
      } else if (var0 == char.class) {
         return (T)'\u0000';
      } else if (var0 == byte.class) {
         return (T)(byte)0;
      } else if (var0 == short.class) {
         return (T)(short)0;
      } else if (var0 == int.class) {
         return (T)0;
      } else if (var0 == long.class) {
         return (T)0L;
      } else if (var0 == float.class) {
         return (T)IHOHRIOOICIIORCOCCIOOHCHOCHCCH;
      } else {
         return (T)(var0 == double.class ? CHOHIOICHCCROCCROICHHHHRICRHIH : null);
      }
   }
}
