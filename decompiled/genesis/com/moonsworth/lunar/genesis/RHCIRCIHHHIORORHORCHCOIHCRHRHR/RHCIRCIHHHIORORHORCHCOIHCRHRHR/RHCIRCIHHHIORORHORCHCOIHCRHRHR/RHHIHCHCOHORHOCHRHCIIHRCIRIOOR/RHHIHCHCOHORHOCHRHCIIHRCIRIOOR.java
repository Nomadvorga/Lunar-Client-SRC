package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRIOHIIROHIROCIHCICIIHRORCCRRC;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<N, V> extends RHCIRCIHHHIORORHORCHCOIHCRHRHR<N> implements IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> {
   @Override
   public HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> IIRHOHORORCCRORCORCIOHOHIHOCCC() {
      return new ORHIICHHOORORCHROCCICIIICCRHHI<N>() {
         @Override
         public Set<N> nodes() {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.nodes();
         }

         @Override
         public Set<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> edges() {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.edges();
         }

         @Override
         public boolean isDirected() {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.isDirected();
         }

         @Override
         public boolean allowsSelfLoops() {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.allowsSelfLoops();
         }

         @Override
         public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> CHIHHIHOHORCCIOIORORHROICRCIOH() {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.CHIHHIHOHORCCIOIORORHROICRCIOH();
         }

         @Override
         public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> OCCOIIICCHRHHHIOROCHIICCCOCHOR() {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.OCCOIIICCHRHHHIOROCHIICCCOCHOR();
         }

         @Override
         public Set<N> adjacentNodes(N var1) {
            return (Set<N>)RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.adjacentNodes(var1);
         }

         @Override
         public Set<N> predecessors(N var1) {
            return (Set<N>)RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.predecessors(var1);
         }

         @Override
         public Set<N> successors(N var1) {
            return (Set<N>)RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.successors(var1);
         }

         @Override
         public int degree(N var1) {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.degree(var1);
         }

         @Override
         public int inDegree(N var1) {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.inDegree(var1);
         }

         @Override
         public int outDegree(N var1) {
            return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.outDegree(var1);
         }
      };
   }

   @Override
   public Optional<V> edgeValue(N var1, N var2) {
      return Optional.ofNullable(this.edgeValueOrDefault((N)var1, (N)var2, null));
   }

   @Override
   public Optional<V> OCHHHRRCORHOOIICIROCOCIORICCOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      return Optional.ofNullable(this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, null));
   }

   @Override
   public final boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof IHHIHHCRHRRICOORHOOHRIHRHICRRH)) {
         return false;
      } else {
         IHHIHHCRHRRICOORHOOHRIHRHICRRH var2 = (IHHIHHCRHRRICOORHOOHRIHRHICRRH)var1;
         return this.isDirected() == var2.isDirected()
            && this.nodes().equals(var2.nodes())
            && RHCIRCIHHHIORORHORCHCOIHCRHRHR(this).equals(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2));
      }
   }

   @Override
   public final int hashCode() {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(this).hashCode();
   }

   @Override
   public String toString() {
      return "isDirected: "
         + this.isDirected()
         + ", allowsSelfLoops: "
         + this.allowsSelfLoops()
         + ", nodes: "
         + this.nodes()
         + ", edges: "
         + RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
   }

   private static <N, V> Map<IROORICIORORHHCIRCHOCRHIOOCHHR<N>, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(final IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1 = new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<IROORICIORORHHCIRCHOCRHIOOCHHR<N>, V>(
         
      ) {
         public V CRROROCORRCIRRHIIORHICIRIHICIH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
            return (V)var0.edgeValueOrDefault(var1.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), var1.CHHORRRCIRRHRICRORHHOCHCIRHIOI(), null);
         }
      };
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.edges(), var1);
   }
}
