package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHRIIOHRRICCRRCRHHRHCHHHRRCIIH;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IRHCOCCOCCIHRORORCRHOHHRIIOORO;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

final class CHCRRRHICORRHCHROCHIOHRROIRCRR<N, V> implements HRHRHOIHHCROROIOIRHOCRRIROCIRH<N, V> {
   private final Map<N, V> HICCIHHHORCIIHIHRCRICICOOOCCOC;

   private CHCRRRHICORRHCHROCHIOHRROIRCRR(Map<N, V> var1) {
      this.HICCIHHHORCIIHIHRCRICICOOOCCOC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   static <N, V> CHCRRRHICORRHCHROCHIOHRROIRCRR<N, V> RCOORCCHCORROOCRICIICHHOIOROOI(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> var0) {
      switch (var0.CCOCRORIIRCHCCICIOIIIHRHOHIOIR()) {
         case UNORDERED:
            return new CHCRRRHICORRHCHROCHIOHRROIRCRR<>(new HashMap<>(2, 1.0F));
         case STABLE:
            return new CHCRRRHICORRHCHROCHIOHRROIRCRR<>(new LinkedHashMap<>(2, 1.0F));
         default:
            throw new AssertionError(var0.CCOCRORIIRCHCCICIOIIIHRHOHIOIR());
      }
   }

   static <N, V> CHCRRRHICORRHCHROCHIOHRROIRCRR<N, V> HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(Map<N, V> var0) {
      return new CHCRRRHICORRHCHROCHIOHRROIRCRR<>(IRHCOCCOCCIHRORORCRHOHHRIIOORO.IROIOHIOOCRRCROHIRIOHIRRRRHCRI(var0));
   }

   @Override
   public Set<N> adjacentNodes() {
      return Collections.unmodifiableSet(this.HICCIHHHORCIIHIHRCRICICOOOCCOC.keySet());
   }

   @Override
   public Set<N> predecessors() {
      return this.adjacentNodes();
   }

   @Override
   public Set<N> successors() {
      return this.adjacentNodes();
   }

   @Override
   public Iterator<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> incidentEdgeIterator(final N var1) {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.HICCIHHHORCIIHIHRCRICICOOOCCOC.keySet().iterator(),
         new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N, IROORICIORORHHCIRCHOCRHIOOCHHR<N>>(
            
         ) {
            public IROORICIORORHHCIRCHOCRHIOOCHHR<N> IIIIOIRHHRIHHOOCRHOOOIRROHHRII(N var1x) {
               return IROORICIORORHHCIRCHOCRHIOOCHHR.OOCOCHORHCRCROHCICCHIIRCHCOIIR((N)var1, (N)var1x);
            }
         }
      );
   }

   @Override
   public V value(N var1) {
      return this.HICCIHHHORCIIHIHRCRICICOOOCCOC.get(var1);
   }

   @Override
   public void removePredecessor(N var1) {
      Object var2 = this.removeSuccessor((N)var1);
   }

   @Override
   public V removeSuccessor(N var1) {
      return this.HICCIHHHORCIIHIHRCRICICOOOCCOC.remove(var1);
   }

   @Override
   public void addPredecessor(N var1, V var2) {
      Object var3 = this.addSuccessor((N)var1, (V)var2);
   }

   @Override
   public V addSuccessor(N var1, V var2) {
      return this.HICCIHHHORCIIHIHRCRICICOOOCCOC.put((N)var1, (V)var2);
   }
}
