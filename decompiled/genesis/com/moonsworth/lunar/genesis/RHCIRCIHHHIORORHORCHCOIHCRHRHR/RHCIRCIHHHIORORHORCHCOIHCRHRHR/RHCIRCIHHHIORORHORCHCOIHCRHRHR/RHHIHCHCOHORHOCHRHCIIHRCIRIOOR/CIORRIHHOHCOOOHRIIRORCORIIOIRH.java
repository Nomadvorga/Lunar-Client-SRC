package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import java.util.Set;

abstract class CIORRIHHOHCOOOHRIIRORCORIIOIRH<N> extends ORHIICHHOORORCHROCCICIIICCRHHI<N> {
   protected abstract CRRCORCHIOCRROCCCHRORCOORCCRCI<N> IRHCHIIHCHIHRCCCHOHOIIIRCHROHI();

   @Override
   public Set<N> nodes() {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().nodes();
   }

   @Override
   protected long edgeCount() {
      return (long)this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().edges().size();
   }

   @Override
   public boolean isDirected() {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().isDirected();
   }

   @Override
   public boolean allowsSelfLoops() {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().allowsSelfLoops();
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> CHIHHIHOHORCCIOIORORHROICRCIOH() {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().CHIHHIHOHORCCIOIORORHROICRCIOH();
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> OCCOIIICCHRHHHIOROCHIICCCOCHOR() {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().OCCOIIICCHRHHHIOROCHIICCCOCHOR();
   }

   @Override
   public Set<N> adjacentNodes(N var1) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().adjacentNodes((N)var1);
   }

   @Override
   public Set<N> predecessors(N var1) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().predecessors((N)var1);
   }

   @Override
   public Set<N> successors(N var1) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().successors((N)var1);
   }

   @Override
   public Set<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> incidentEdges(N var1) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().incidentEdges((N)var1);
   }

   @Override
   public int degree(N var1) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().degree((N)var1);
   }

   @Override
   public int inDegree(N var1) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().inDegree((N)var1);
   }

   @Override
   public int outDegree(N var1) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().outDegree((N)var1);
   }

   @Override
   public boolean hasEdgeConnecting(N var1, N var2) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().hasEdgeConnecting((N)var1, (N)var2);
   }

   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      return this.IRHCHIIHCHIHRCCCHOHOIIIRCHROHI().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }
}
