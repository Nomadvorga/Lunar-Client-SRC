package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.EnumMap;
import java.util.Map;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class HOHIHIIOOCICCHCHRCOIRRHIHICOHO<K extends Enum<K>, V extends Enum<V>>
   extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<K, V> {
   private transient Class<K> keyType;
   private transient Class<V> valueType;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final long HHHOIICRIRHCRRICHCROHRHRIHOICO = 0L;

   public static <K extends Enum<K>, V extends Enum<V>> HOHIHIIOOCICCHCHRCOIRRHIHICOHO<K, V> CRRCORCHIOCRROCCCHRORCOORCCRCI(Class<K> var0, Class<V> var1) {
      return new HOHIHIIOOCICCHCHRCOIRRHIHICOHO<>(var0, var1);
   }

   public static <K extends Enum<K>, V extends Enum<V>> HOHIHIIOOCICCHCHRCOIRRHIHICOHO<K, V> IOHOIRHOROHCIHROHHIIOROHCOHCCO(Map<K, V> var0) {
      HOHIHIIOOCICCHCHRCOIRRHIHICOHO var1 = CRRCORCHIOCRROCCCHRORCOORCCRCI(inferKeyType(var0), inferValueType(var0));
      var1.putAll(var0);
      return var1;
   }

   private HOHIHIIOOCICCHCHRCOIRRHIHICOHO(Class<K> var1, Class<V> var2) {
      super(new EnumMap<>(var1), new EnumMap<>(var2));
      this.keyType = var1;
      this.valueType = var2;
   }

   static <K extends Enum<K>> Class<K> inferKeyType(Map<K, ?> var0) {
      if (var0 instanceof HOHIHIIOOCICCHCHRCOIRRHIHICOHO) {
         return ((HOHIHIIOOCICCHCHRCOIRRHIHICOHO)var0).keyType();
      } else if (var0 instanceof OIICHOCICCIICIIOIHCCORIRCCRCHO) {
         return ((OIICHOCICCIICIIOIHCCORIRCCRCHO)var0).keyType();
      } else {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            !var0.isEmpty()
         );
         return ((Enum)var0.keySet().iterator().next()).getDeclaringClass();
      }
   }

   private static <V extends Enum<V>> Class<V> inferValueType(Map<?, V> var0) {
      if (var0 instanceof HOHIHIIOOCICCHCHRCOIRRHIHICOHO) {
         return ((HOHIHIIOOCICCHCHRCOIRRHIHICOHO)var0).valueType;
      } else {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            !var0.isEmpty()
         );
         return ((Enum)var0.values().iterator().next()).getDeclaringClass();
      }
   }

   public Class<K> keyType() {
      return this.keyType;
   }

   public Class<V> valueType() {
      return this.valueType;
   }

   K checkKey(K var1) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         (K)var1
      );
   }

   V checkValue(V var1) {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         (V)var1
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeObject(this.keyType);
      var1.writeObject(this.valueType);
      HCCHCHCCOHIICIORIRORRIRRHIHROH.writeMap(this, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      this.keyType = (Class<K>)var1.readObject();
      this.valueType = (Class<V>)var1.readObject();
      this.setDelegates(new EnumMap<>(this.keyType), new EnumMap<>(this.valueType));
      HCCHCHCCOHIICIORIRORRIRRHIHROH.populateMap(this, var1);
   }
}
