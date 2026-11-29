package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHRIIOHRRICCRRCRHHRHCHHHRRCIIH;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRIRHCIHRHIIORRRCOIHOOHHIRIHOI;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIHOIOIHIIHHORRORRIICOCHRCIIII;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRIOHIIROHIROCIHCICIIHRORCCRRC;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH<N, E> implements COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> {
   @Override
   public HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> IIRHOHORORCCRORCORCIOHOHIHOCCC() {
      return new ORHIICHHOORORCHROCCICIIICCRHHI<N>() {
         @Override
         public Set<N> nodes() {
            return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.nodes();
         }

         @Override
         public Set<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> edges() {
            return (Set<IROORICIORORHHCIRCHOCRHIOOCHHR<N>>)(CCCRIROROCORHRRIIOCIOHRCROIOHH.this.allowsParallelEdges()
               ? super.edges()
               : new AbstractSet<IROORICIORORHHCIRCHOCRHIOOCHHR<N>>() {
                  @Override
                  public Iterator<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> iterator() {
                     return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        CCCRIROROCORHRRIIOCIOHRCROIOHH.this.edges().iterator(),
                        new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<E, IROORICIORORHHCIRCHOCRHIOOCHHR<N>>(
                           
                        ) {
                           public IROORICIORORHHCIRCHOCRHIOOCHHR<N> IIIIOIRHHRIHHOOCRHOOOIRROHHRII(E var1) {
                              return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.ROIOIHCIRICCCROIORHRCHCROHCIHR(var1);
                           }
                        }
                     );
                  }

                  @Override
                  public int size() {
                     return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.edges().size();
                  }

                  @Override
                  public boolean contains(@Nullable Object var1) {
                     if (!(var1 instanceof IROORICIORORHHCIRCHOCRHIOOCHHR)) {
                        return false;
                     } else {
                        IROORICIORORHHCIRCHOCRHIOOCHHR var2 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
                        return ORHIICHHOORORCHROCCICIIICCRHHI(var2)
                           && nodes().contains(var2.OOHOHORIICHOOIHOCCOCIIHCHIRCCR())
                           && successors((N)var2.OOHOHORIICHOOIHOCCOCIIHCHIRCCR()).contains(var2.CHHORRRCIRRHRICRORHHOCHCIRHIOI());
                     }
                  }
               });
         }

         @Override
         public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> CHIHHIHOHORCCIOIORORHROICRCIOH() {
            return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.CHIHHIHOHORCCIOIORORHROICRCIOH();
         }

         @Override
         public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> OCCOIIICCHRHHHIOROCHIICCCOCHOR() {
            return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IICOHHCHCRCOOCHRRCOOICRIOHCIHI();
         }

         @Override
         public boolean isDirected() {
            return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.isDirected();
         }

         @Override
         public boolean allowsSelfLoops() {
            return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.allowsSelfLoops();
         }

         @Override
         public Set<N> adjacentNodes(N var1) {
            return (Set<N>)CCCRIROROCORHRRIIOCIOHRCROIOHH.this.adjacentNodes(var1);
         }

         @Override
         public Set<N> predecessors(N var1) {
            return (Set<N>)CCCRIROROCORHRRIIOCIOHRCROIOHH.this.predecessors(var1);
         }

         @Override
         public Set<N> successors(N var1) {
            return (Set<N>)CCCRIROROCORHRRIIOCIOHRCROIOHH.this.successors(var1);
         }
      };
   }

   @Override
   public int degree(N var1) {
      return this.isDirected()
         ? com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.saturatedAdd(
            this.inEdges((N)var1).size(), this.outEdges((N)var1).size()
         )
         : com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.saturatedAdd(
            this.incidentEdges((N)var1).size(), this.edgesConnecting((N)var1, (N)var1).size()
         );
   }

   @Override
   public int inDegree(N var1) {
      return this.isDirected() ? this.inEdges((N)var1).size() : this.degree((N)var1);
   }

   @Override
   public int outDegree(N var1) {
      return this.isDirected() ? this.outEdges((N)var1).size() : this.degree((N)var1);
   }

   @Override
   public Set<E> adjacentEdges(E var1) {
      IROORICIORORHHCIRCHOCRHIOOCHHR var2 = this.ROIOIHCIRICCCROIORHRCHCROHCIHR((E)var1);
      CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.OCHHHRRCORHOOIICIROCOCIORICCOH var3 = CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.ORHIICHHOORORCHROCCICIIICCRHHI(
         this.incidentEdges((N)var2.OOHOHORIICHOOIHOCCOCIIHCHIRCCR()), this.incidentEdges((N)var2.CHHORRRCIRRHRICRORHHOCHCIRHIOI())
      );
      return CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.CCCRIROROCORHRRIIOCIOHRCROIOHH(var3, RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC(var1));
   }

   @Override
   public Set<E> edgesConnecting(N var1, N var2) {
      Set var3 = this.outEdges((N)var1);
      Set var4 = this.inEdges((N)var2);
      return var3.size() <= var4.size()
         ? Collections.unmodifiableSet(
            CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, this.IIHCRRRORCCHCOCRHOIHICRHROHRHO((N)var1, (N)var2))
         )
         : Collections.unmodifiableSet(
            CRIRHCIHRHIIORRRCOIHOOHHIRIHOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, this.IIHCRRRORCCHCOCRHOIHICRHROHRHO((N)var2, (N)var1))
         );
   }

   @Override
   public Set<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
      return this.edgesConnecting((N)var1.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), (N)var1.CHHORRRCIRRHRICRORHHOCHCIRHIOI());
   }

   private com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<E> IIHCRRRORCCHCOCRHOIHICRHROHRHO(
      final N var1, final N var2
   ) {
      return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO<E>(
         
      ) {
         @Override
         public boolean apply(E var1x) {
            return CCCRIROROCORHRRIIOCIOHRCROIOHH.this.ROIOIHCIRICCCROIORHRCHCROHCIHR(var1x).IROOHRICRICIIIIIRHOHCRRRICHORO(var1).equals(var2);
         }
      };
   }

   @Override
   public Optional<E> edgeConnecting(N var1, N var2) {
      return Optional.ofNullable(this.edgeConnectingOrNull((N)var1, (N)var2));
   }

   @Override
   public Optional<E> CCCRIROROCORHRRIIOCIOHRCROIOHH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
      return this.edgeConnecting((N)var1.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), (N)var1.CHHORRRCIRRHRICRORHHOCHCIRHIOI());
   }

   @Nullable
   @Override
   public E edgeConnectingOrNull(N var1, N var2) {
      Set var3 = this.edgesConnecting((N)var1, (N)var2);
      switch (var3.size()) {
         case 0:
            return null;
         case 1:
            return (E)var3.iterator().next();
         default:
            throw new IllegalArgumentException(
               String.format(
                  "Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.", var1, var2
               )
            );
      }
   }

   @Nullable
   @Override
   public E RCOORCCHCORROOCRICIICHHOIOROOI(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
      return this.edgeConnectingOrNull((N)var1.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), (N)var1.CHHORRRCIRRHRICRORHHOCHCIRHIOI());
   }

   @Override
   public boolean hasEdgeConnecting(N var1, N var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2
      );
      return this.nodes().contains(var1) && this.successors((N)var1).contains(var2);
   }

   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return !this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1)
         ? false
         : this.hasEdgeConnecting((N)var1.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), (N)var1.CHHORRRCIRRHRICRORHHOCHCIRHIOI());
   }

   protected final void RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(IROORICIORORHHCIRCHOCRHIOOCHHR<?> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1), "Mismatch: unordered endpoints cannot be used with directed graphs"
      );
   }

   protected final boolean CRRCORCHIOCRROCCCHRORCOORCCRCI(IROORICIORORHHCIRCHOCRHIOOCHHR<?> var1) {
      return var1.isOrdered() || !this.isDirected();
   }

   @Override
   public final boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof COIIHHICRRRHRRCHHOIIORHHICIOOO)) {
         return false;
      } else {
         COIIHHICRRRHRRCHHOIIORHHICIOOO var2 = (COIIHHICRRRHRRCHHOIIORHHICIOOO)var1;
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
         + ", allowsParallelEdges: "
         + this.allowsParallelEdges()
         + ", allowsSelfLoops: "
         + this.allowsSelfLoops()
         + ", nodes: "
         + this.nodes()
         + ", edges: "
         + RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
   }

   private static <N, E> Map<E, IROORICIORORHHCIRCHOCRHIOOCHHR<N>> RHCIRCIHHHIORORHORCHCOIHCRHRHR(final COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1 = new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<E, IROORICIORORHHCIRCHOCRHIOOCHHR<N>>(
         
      ) {
         public IROORICIORORHHCIRCHOCRHIOOCHHR<N> IIIIOIRHHRIHHOOCRHOOOIRROHHRII(E var1) {
            return var0.ROIOIHCIRICCCROIORHRCHCROHCIHR(var1);
         }
      };
      return RRIOHIIROHIROCIHCICIIHRORCCRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.edges(), var1);
   }
}
