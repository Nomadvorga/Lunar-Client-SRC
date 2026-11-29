package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import java.util.Optional;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

abstract class OHOICORIHCIHIRCCHHCIRHIIICOOIH<N, V> extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<N, V> {
   protected abstract IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> ICCOIIHCRCRROOHCCRCICHIRIOORCO();

   @Override
   public Set<N> nodes() {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().nodes();
   }

   @Override
   protected long edgeCount() {
      return (long)this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().edges().size();
   }

   @Override
   public boolean isDirected() {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().isDirected();
   }

   @Override
   public boolean allowsSelfLoops() {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().allowsSelfLoops();
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> CHIHHIHOHORCCIOIORORHROICRCIOH() {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().CHIHHIHOHORCCIOIORORHROICRCIOH();
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> OCCOIIICCHRHHHIOROCHIICCCOCHOR() {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().OCCOIIICCHRHHHIOROCHIICCCOCHOR();
   }

   @Override
   public Set<N> adjacentNodes(N var1) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().adjacentNodes((N)var1);
   }

   @Override
   public Set<N> predecessors(N var1) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().predecessors((N)var1);
   }

   @Override
   public Set<N> successors(N var1) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().successors((N)var1);
   }

   @Override
   public int degree(N var1) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().degree((N)var1);
   }

   @Override
   public int inDegree(N var1) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().inDegree((N)var1);
   }

   @Override
   public int outDegree(N var1) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().outDegree((N)var1);
   }

   @Override
   public boolean hasEdgeConnecting(N var1, N var2) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().hasEdgeConnecting((N)var1, (N)var2);
   }

   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @Override
   public Optional<V> edgeValue(N var1, N var2) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().edgeValue((N)var1, (N)var2);
   }

   @Override
   public Optional<V> OCHHHRRCORHOOIICIROCOCIORICCOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().OCHHHRRCORHOOIICIROCOCIORICCOH(var1);
   }

   @Nullable
   @Override
   public V edgeValueOrDefault(N var1, N var2, @Nullable V var3) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().edgeValueOrDefault((N)var1, (N)var2, (V)var3);
   }

   @Nullable
   @Override
   public V RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1, @Nullable V var2) {
      return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, (V)var2);
   }
}
