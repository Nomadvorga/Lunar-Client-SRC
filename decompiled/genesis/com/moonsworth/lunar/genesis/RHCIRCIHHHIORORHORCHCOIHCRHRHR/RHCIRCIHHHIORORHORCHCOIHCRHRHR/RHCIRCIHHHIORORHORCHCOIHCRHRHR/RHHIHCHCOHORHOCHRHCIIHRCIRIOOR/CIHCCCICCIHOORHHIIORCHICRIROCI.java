package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import java.util.Optional;
import java.util.Set;

abstract class CIHCCCICCIHOORHHIIORCHICRIROCI<N, E> extends CCCRIROROCORHRRIIOCIOHRCROIOHH<N, E> {
   protected abstract COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> RIHROHOICIOHCRORCRIHRIROCRORHC();

   @Override
   public Set<N> nodes() {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().nodes();
   }

   @Override
   public Set<E> edges() {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().edges();
   }

   @Override
   public boolean isDirected() {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().isDirected();
   }

   @Override
   public boolean allowsParallelEdges() {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().allowsParallelEdges();
   }

   @Override
   public boolean allowsSelfLoops() {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().allowsSelfLoops();
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> CHIHHIHOHORCCIOIORORHROICRCIOH() {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().CHIHHIHOHORCCIOIORORHROICRCIOH();
   }

   @Override
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<E> RRIIHOCHCCIRRHOOOOHHHOIIHCHIOI() {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().RRIIHOCHCCIRRHOOOOHHHOIIHCHIOI();
   }

   @Override
   public Set<N> adjacentNodes(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().adjacentNodes((N)var1);
   }

   @Override
   public Set<N> predecessors(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().predecessors((N)var1);
   }

   @Override
   public Set<N> successors(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().successors((N)var1);
   }

   @Override
   public Set<E> incidentEdges(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().incidentEdges((N)var1);
   }

   @Override
   public Set<E> inEdges(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().inEdges((N)var1);
   }

   @Override
   public Set<E> outEdges(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().outEdges((N)var1);
   }

   @Override
   public IROORICIORORHHCIRCHOCRHIOOCHHR<N> ROIOIHCIRICCCROIORHRCHCROHCIHR(E var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().ROIOIHCIRICCCROIORHRCHCROHCIHR((E)var1);
   }

   @Override
   public Set<E> adjacentEdges(E var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().adjacentEdges((E)var1);
   }

   @Override
   public int degree(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().degree((N)var1);
   }

   @Override
   public int inDegree(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().inDegree((N)var1);
   }

   @Override
   public int outDegree(N var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().outDegree((N)var1);
   }

   @Override
   public Set<E> edgesConnecting(N var1, N var2) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().edgesConnecting((N)var1, (N)var2);
   }

   @Override
   public Set<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
   }

   @Override
   public Optional<E> edgeConnecting(N var1, N var2) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().edgeConnecting((N)var1, (N)var2);
   }

   @Override
   public Optional<E> CCCRIROROCORHRRIIOCIOHRCROIOHH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
   }

   @Override
   public E edgeConnectingOrNull(N var1, N var2) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().edgeConnectingOrNull((N)var1, (N)var2);
   }

   @Override
   public E RCOORCCHCORROOCRICIICHHOIOROOI(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().RCOORCCHCORROOCRICIICHHOIOROOI(var1);
   }

   @Override
   public boolean hasEdgeConnecting(N var1, N var2) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().hasEdgeConnecting((N)var1, (N)var2);
   }

   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      return this.RIHROHOICIOHCRORCRIHRIROCRORHC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }
}
