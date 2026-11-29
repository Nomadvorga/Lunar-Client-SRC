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

final class CICRCCRIICCIIOHIIOHOCRRIHCOCHI<N, E> extends RCOORCCHCORROOCRICIICHHOIOROOI<N, E> {
   @LazyInit
   private transient Reference<CICCCORRCIIORIRHIRRCORRRCOIHCC<N>> adjacentNodesReference;

   private CICRCCRIICCIIOHIIOHOCRRIHCOCHI(Map<E, N> var1) {
      super(var1);
   }

   static <N, E> CICRCCRIICCIIOHIIOHOCRRIHCOCHI<N, E> IOHHHRCIRHOHRHHCHRCRIHCIHOCHOI() {
      return new CICRCCRIICCIIOHIIOHOCRRIHCOCHI<>(new HashMap<>(2, 1.0F));
   }

   static <N, E> CICRCCRIICCIIOHIIOHOCRRIHCOCHI<N, E> ICIRHCHCHORORCROCRHROHHCHHOCHR(Map<E, N> var0) {
      return new CICRCCRIICCIIOHIIOHOCRRIHCOCHI<>(IRHCOCCOCCIHRORORCRHOHHRIIOORO.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(var0));
   }

   @Override
   public Set<N> adjacentNodes() {
      return Collections.unmodifiableSet(this.HIHRCOHHIOCOCCICCCIROHHRHCHOHC().elementSet());
   }

   private CICCCORRCIIORIRHIRRCORRRCOIHCC<N> HIHRCOHHIOCOCCICCCIROHHRHCHOHC() {
      Object var1 = getReference(this.adjacentNodesReference);
      if (var1 == null) {
         var1 = RRCOCROORICHRHIIIORCIRCHHCCCHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.CHHRIIROCORCHRCHCOOIRRIRRRORRH.values());
         this.adjacentNodesReference = new SoftReference<>((CICCCORRCIIORIRHIRRCORRRCOIHCC<N>)var1);
      }

      return (CICCCORRCIIORIRHIRRCORRRCOIHCC<N>)var1;
   }

   @Override
   public Set<E> edgesConnecting(final N var1) {
      return new COCRRIIORICRHHIIIIORHRCHRIOCHR<E>(this.CHHRIIROCORCHRCHCOOIRRIRRRORRH, var1) {
         @Override
         public int size() {
            return CICRCCRIICCIIOHIIOHOCRRIHCOCHI.this.HIHRCOHHIOCOCCICCCIROHHRHCHOHC().count(var1);
         }
      };
   }

   @Override
   public N removeInEdge(E var1, boolean var2) {
      return !var2 ? this.removeOutEdge((E)var1) : null;
   }

   @Override
   public N removeOutEdge(E var1) {
      Object var2 = super.removeOutEdge((E)var1);
      CICCCORRCIIORIRHIRRCORRRCOIHCC var3 = getReference(this.adjacentNodesReference);
      if (var3 != null) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
            var3.remove(var2)
         );
      }

      return (N)var2;
   }

   @Override
   public void addInEdge(E var1, N var2, boolean var3) {
      if (!var3) {
         this.addOutEdge((E)var1, (N)var2);
      }
   }

   @Override
   public void addOutEdge(E var1, N var2) {
      super.addOutEdge((E)var1, (N)var2);
      CICCCORRCIIORIRHIRRCORRRCOIHCC var3 = getReference(this.adjacentNodesReference);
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
