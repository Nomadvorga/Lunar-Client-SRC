package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCCORRCIIORIRHIRRCORRRCOIHCC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRHCOCCOCCIHRORORCRHOHHRIIOORO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRCOCROORICHRHIIIORCIRCHHCCCHR;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

final class CRROROCORRCIRRHIIORHICIRIHICIH<N, E> extends OROIHROHIRIOOOCCICOOOICHRCOCHI<N, E> {
   @LazyInit
   private transient Reference<CICCCORRCIIORIRHIRRCORRRCOIHCC<N>> predecessorsReference;
   @LazyInit
   private transient Reference<CICCCORRCIIORIRHIRRCORRRCOIHCC<N>> successorsReference;

   private CRROROCORRCIRRHIIORHICIRIHICIH(Map<E, N> var1, Map<E, N> var2, int var3) {
      super(var1, var2, var3);
   }

   static <N, E> CRROROCORRCIRRHIIORHICIRIHICIH<N, E> ICOHHHICOIHOOIIIIHHIIHHHCICCRH() {
      return new CRROROCORRCIRRHIIORHICIRIHICIH<>(new HashMap<>(2, 1.0F), new HashMap<>(2, 1.0F), 0);
   }

   static <N, E> CRROROCORRCIRRHIIORHICIRIHICIH<N, E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<E, N> var0, Map<E, N> var1, int var2) {
      return new CRROROCORRCIRRHIIORHICIRIHICIH<>(
         IRHCOCCOCCIHRORORCRHOHHRIIOORO.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(var0), IRHCOCCOCCIHRORORCRHOHHRIIOORO.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(var1), var2
      );
   }

   @Override
   public Set<N> predecessors() {
      return Collections.unmodifiableSet(this.HRCOCRICROCORIHRHIIRRHCRORRIOH().elementSet());
   }

   private CICCCORRCIIORIRHIRRCORRRCOIHCC<N> HRCOCRICROCORIHRHIIRRHCRORRIOH() {
      Object var1 = getReference(this.predecessorsReference);
      if (var1 == null) {
         var1 = RRCOCROORICHRHIIIORCIRCHHCCCHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.OICOCRHRRHRHCHCOOCRHOCCOIOHICO.values());
         this.predecessorsReference = new SoftReference<>((CICCCORRCIIORIRHIRRCORRRCOIHCC<N>)var1);
      }

      return (CICCCORRCIIORIRHIRRCORRRCOIHCC<N>)var1;
   }

   @Override
   public Set<N> successors() {
      return Collections.unmodifiableSet(this.ORCCCRHHRHIIHRROICROCCOROCOOHO().elementSet());
   }

   private CICCCORRCIIORIRHIRRCORRRCOIHCC<N> ORCCCRHHRHIIHRROICROCCOROCOOHO() {
      Object var1 = getReference(this.successorsReference);
      if (var1 == null) {
         var1 = RRCOCROORICHRHIIIORCIRCHHCCCHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.ORCCIIIHROCOHRRROROROHHCCRHHOO.values());
         this.successorsReference = new SoftReference<>((CICCCORRCIIORIRHIRRCORRRCOIHCC<N>)var1);
      }

      return (CICCCORRCIIORIRHIRRCORRRCOIHCC<N>)var1;
   }

   @Override
   public Set<E> edgesConnecting(final N var1) {
      return new COCRRIIORICRHHIIIIORHRCHRIOCHR<E>(this.ORCCIIIHROCOHRRROROROHHCCRHHOO, var1) {
         @Override
         public int size() {
            return CRROROCORRCIRRHIIORHICIRIHICIH.this.ORCCCRHHRHIIHRROICROCCOROCOOHO().count(var1);
         }
      };
   }

   @Override
   public N removeInEdge(E var1, boolean var2) {
      Object var3 = super.removeInEdge((E)var1, var2);
      CICCCORRCIIORIRHIRRCORRRCOIHCC var4 = getReference(this.predecessorsReference);
      if (var4 != null) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            var4.remove(var3)
         );
      }

      return (N)var3;
   }

   @Override
   public N removeOutEdge(E var1) {
      Object var2 = super.removeOutEdge((E)var1);
      CICCCORRCIIORIRHIRRCORRRCOIHCC var3 = getReference(this.successorsReference);
      if (var3 != null) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            var3.remove(var2)
         );
      }

      return (N)var2;
   }

   @Override
   public void addInEdge(E var1, N var2, boolean var3) {
      super.addInEdge((E)var1, (N)var2, var3);
      CICCCORRCIIORIRHIRRCORRRCOIHCC var4 = getReference(this.predecessorsReference);
      if (var4 != null) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            var4.add(var2)
         );
      }
   }

   @Override
   public void addOutEdge(E var1, N var2) {
      super.addOutEdge((E)var1, (N)var2);
      CICCCORRCIIORIRHIRRCORRRCOIHCC var3 = getReference(this.successorsReference);
      if (var3 != null) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            var3.add(var2)
         );
      }
   }

   @Nullable
   private static <T> T getReference(@Nullable Reference<T> var0) {
      return (T)(var0 == null ? null : var0.get());
   }
}
