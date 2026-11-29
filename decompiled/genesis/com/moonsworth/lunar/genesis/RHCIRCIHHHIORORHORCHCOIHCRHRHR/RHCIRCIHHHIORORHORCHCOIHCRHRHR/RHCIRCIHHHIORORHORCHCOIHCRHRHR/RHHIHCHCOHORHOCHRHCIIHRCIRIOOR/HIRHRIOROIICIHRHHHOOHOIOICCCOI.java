package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIIRCOCIRRROCRCICORRRIOCRRIRRC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIRRCRRCIICRRIRICCOHRROHIOICO;

final class HIRHRIOROIICIHRHHHOOHOIOICCCOI<N, E> extends IHOIHCCHCHHOHRIIHHHIIRICOCICHO<N, E> implements IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<N, E> {
   HIRHRIOROIICIHRHHHOOHOIOICCCOI(OOCOCHORHCRCROHCICCHIIRCHCOIIR<? super N, ? super E> var1) {
      super(var1);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean addNode(N var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "node"
      );
      if (this.CIHIORCICOOCHOHOIRIICICOIRRRHI((N)var1)) {
         return false;
      } else {
         this.OHORIROHIOCOROIHOCCRIRROCOIHHH((N)var1);
         return true;
      }
   }

   @CanIgnoreReturnValue
   private HIRRCRHRCICRRCHRRIHROICHCCIRRH<N, E> OHORIROHIOCOROIHOCCRIRROCOIHHH(N var1) {
      HIRRCRHRCICRRCHRRIHROICHCCIRRH var2 = this.RHRCHICOOCIIHIRRIIOHIICRRRCICC();
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
         this.OIIIOIIRHRHCCCORCHRROCHICCRCRO.HICIOHHOROCHOCRHOHCCHHOCCIHOHO((N)var1, var2) == null
      );
      return var2;
   }

   @CanIgnoreReturnValue
   @Override
   public boolean addEdge(N var1, N var2, E var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "nodeU"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2, "nodeV"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var3, "edge"
      );
      if (this.HCIOHHRICCCIOHCOOIORHORHHORICO((E)var3)) {
         IROORICIORORHHCIRCHOCRHIOOCHHR var7 = this.ROIOIHCIRICCCROIORHRCHCROHCIHR((E)var3);
         IROORICIORORHHCIRCHOCRHIOOCHHR var8 = IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1, var2);
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var7.equals(var8),
            "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.",
            var3,
            var7,
            var8
         );
         return false;
      } else {
         HIRRCRHRCICRRCHRRIHROICHCCIRRH var4 = this.OIIIOIIRHRHCCCORCHRROCHICCRCRO.get(var1);
         if (!this.allowsParallelEdges()) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
               var4 == null || !var4.successors().contains(var2),
               "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.",
               var1,
               var2
            );
         }

         boolean var5 = var1.equals(var2);
         if (!this.allowsSelfLoops()) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
               !var5,
               "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.",
               var1
            );
         }

         if (var4 == null) {
            var4 = this.OHORIROHIOCOROIHOCCRIRROCOIHHH((N)var1);
         }

         var4.addOutEdge(var3, var2);
         HIRRCRHRCICRRCHRRIHROICHCCIRRH var6 = this.OIIIOIIRHRHCCCORCHRROCHICCRCRO.get(var2);
         if (var6 == null) {
            var6 = this.OHORIROHIOCOROIHOCCRIRROCOIHHH((N)var2);
         }

         var6.addInEdge(var3, var1, var5);
         this.IOCORHHOIOCCRRRCCHRCRRRIHIIRCR.HICIOHHOROCHOCRHOHCCHHOCCIHOHO((E)var3, (N)var1);
         return true;
      }
   }

   @CanIgnoreReturnValue
   @Override
   public boolean CIHOHRHCCIIHROIICOIICCHCHRHHOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1, E var2) {
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
      return this.addEdge((N)var1.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), (N)var1.CHHORRRCIRRHRICRORHHOCHCIRHIOI(), (E)var2);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean removeNode(N var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "node"
      );
      HIRRCRHRCICRRCHRRIHROICHCCIRRH var2 = this.OIIIOIIRHRHCCCORCHRROCHICCRCRO.get(var1);
      if (var2 == null) {
         return false;
      } else {
         HIIRRCRRCIICRRIRICCOHRROHIOICO var3 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.HORHHICRICRIRORRRICCCOOHOHHIHI(var2.incidentEdges())
            .COCHRCIRHHRCROOORIHRCIRHRHHCIH();

         while (var3.hasNext()) {
            Object var4 = var3.next();
            this.removeEdge((E)var4);
         }

         this.OIIIOIIRHRHCCCORCHRROCHICCRCRO.IIHRIRRICRCIHHCRCIIROIROROCHOI(var1);
         return true;
      }
   }

   @CanIgnoreReturnValue
   @Override
   public boolean removeEdge(E var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "edge"
      );
      Object var2 = this.IOCORHHOIOCCRRRCCHRCRRRIHIIRCR.get(var1);
      if (var2 == null) {
         return false;
      } else {
         HIRRCRHRCICRRCHRRIHROICHCCIRRH var3 = this.OIIIOIIRHRHCCCORCHRROCHICCRCRO.get(var2);
         Object var4 = var3.adjacentNode(var1);
         HIRRCRHRCICRRCHRRIHROICHCCIRRH var5 = this.OIIIOIIRHRHCCCORCHRROCHICCRCRO.get(var4);
         var3.removeOutEdge(var1);
         var5.removeInEdge(var1, this.allowsSelfLoops() && var2.equals(var4));
         this.IOCORHHOIOCCRRRCCHRCRRRIHIIRCR.IIHRIRRICRCIHHCRCIIROIROROCHOI(var1);
         return true;
      }
   }

   private HIRRCRHRCICRRCHRRIHROICHCCIRRH<N, E> RHRCHICOOCIIHIRRIIOHIICRRRCICC() {
      return (HIRRCRHRCICRRCHRRIHROICHCCIRRH<N, E>)(this.isDirected()
         ? (
            this.allowsParallelEdges()
               ? CRROROCORRCIRRHIIORHICIRIHICIH.ICOHHHICOIHOOIIIIHHIIHHHCICCRH()
               : RORCHCRHRCIRHCHROIRCOCCICRHOIR.HHOIIIRIORHHRCHCROORCRHHIRRROO()
         )
         : (
            this.allowsParallelEdges()
               ? CICRCCRIICCIIOHIIOHOCRRIHCOCHI.IOHHHRCIRHOHRHHCHRCRIHCIHOCHOI()
               : RRIICOOICHCROIHHHOHROHOIOROORH.HRRHCIRCCHROCOOIIRRORHRIOOHRHR()
         ));
   }
}
