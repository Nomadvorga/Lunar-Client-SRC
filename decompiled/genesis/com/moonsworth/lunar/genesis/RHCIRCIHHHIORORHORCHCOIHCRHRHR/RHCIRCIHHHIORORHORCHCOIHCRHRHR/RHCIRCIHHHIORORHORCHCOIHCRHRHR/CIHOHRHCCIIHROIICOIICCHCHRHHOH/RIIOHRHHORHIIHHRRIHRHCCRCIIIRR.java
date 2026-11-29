package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.io.Serializable;
import java.util.Iterator;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
final class RIIOHRHHORHIIHHRRIHRHCCRCIIIRR extends RIIRCHROICOICIIOHCRRRIRRROCORI<Comparable> implements Serializable {
   static final RIIOHRHHORHIIHHRRIHRHCCRCIIIRR IRIHCOOHIOOCIHRRIHHCICCOHHIHRH = new RIIOHRHHORHIIHHRRIHRHCCRCIIIRR();
   private static final long IHCRCHOHRRCHORORIOIRHHRHIOROCI = 0L;

   public int compare(Comparable var1, Comparable var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return var1 == var2 ? 0 : var2.compareTo(var1);
   }

   @Override
   public <S extends Comparable> RIIRCHROICOICIIOHCRRRIRRROCORI<S> ROORHHOHIRRIOCOIRCORRRICIOROCH() {
      return RIIRCHROICOICIIOHCRRRIRRROCORI.RIOCIOORCRRICIOIRCCOICRIIRIOHI();
   }

   public <E extends Comparable> E min(E var1, E var2) {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC.max((E)var1, (E)var2);
   }

   public <E extends Comparable> E min(E var1, E var2, E var3, E... var4) {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC.max((E)var1, (E)var2, (E)var3, (E[])var4);
   }

   public <E extends Comparable> E min(Iterator<E> var1) {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC.max(var1);
   }

   public <E extends Comparable> E min(Iterable<E> var1) {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC.max(var1);
   }

   public <E extends Comparable> E max(E var1, E var2) {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC.min((E)var1, (E)var2);
   }

   public <E extends Comparable> E max(E var1, E var2, E var3, E... var4) {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC.min((E)var1, (E)var2, (E)var3, (E[])var4);
   }

   public <E extends Comparable> E max(Iterator<E> var1) {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC.min(var1);
   }

   public <E extends Comparable> E max(Iterable<E> var1) {
      return OROIIOCHIICCIICRRRIOORRHCOCHOH.RHICRICROIIOOOIIHCCRCCRIRIOCHC.min(var1);
   }

   private Object readResolve() {
      return IRIHCOOHIOOCIHRRIHHCICCOHHIHRH;
   }

   @Override
   public String toString() {
      return "Ordering.natural().reverse()";
   }

   private RIIOHRHHORHIIHHRRIHRHCCRCIIIRR() {
   }
}
