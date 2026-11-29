package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI<N> extends RHCIRCIHHHIORORHORCHCOIHCRHRHR<N> implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> {
   @Override
   public final boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)) {
         return false;
      } else {
         HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2 = (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var1;
         return this.isDirected() == var2.isDirected() && this.nodes().equals(var2.nodes()) && this.edges().equals(var2.edges());
      }
   }

   @Override
   public final int hashCode() {
      return this.edges().hashCode();
   }

   @Override
   public String toString() {
      return "isDirected: " + this.isDirected() + ", allowsSelfLoops: " + this.allowsSelfLoops() + ", nodes: " + this.nodes() + ", edges: " + this.edges();
   }
}
