package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHRIIOHRRICCRRCRHHRHCHHHRRCIIH;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OICRCCIHHCROIIIRRIOIIOOOHOHOIC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIHOIOIHIIHHORRORRIICOCHRCIIII;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRIOHIIROHIROCIHCICIIHRORCCRRC;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public final class ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   private ORIRROORIIOOHHOHRIHCCRRHIORIOI() {
   }

   public static <N> boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> var0) {
      int var1 = var0.edges().size();
      if (var1 == 0) {
         return false;
      } else if (!var0.isDirected() && var1 >= var0.nodes().size()) {
         return true;
      } else {
         HashMap var2 = RRIOHIIROHIROCIHCICIIHRORCCRRC.newHashMapWithExpectedSize(var0.nodes().size());

         for (Object var4 : var0.nodes()) {
            if (RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var2, var4, null)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(COIIHHICRRRHRRCHHOIIORHHICIOOO<?, ?> var0) {
      return !var0.isDirected() && var0.allowsParallelEdges() && var0.edges().size() > var0.IIRHOHORORCCRORCORCIOHOHIHOCCC().edges().size()
         ? true
         : OROIHROHIRIOOOCCICOOOICHRCOCHI(var0.IIRHOHORORCCRORCORCIOHOHIHOCCC());
   }

   private static <N> boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> var0, Map<Object, ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1, N var2, @Nullable N var3
   ) {
      ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.get(var2);
      if (var4 == ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.COMPLETE) {
         return false;
      } else if (var4 == ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PENDING) {
         return true;
      } else {
         var1.put(var2, ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PENDING);

         for (Object var6 : var0.successors(var2)) {
            if (OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var6, var3) && RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var6, var2)) {
               return true;
            }
         }

         var1.put(var2, ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.COMPLETE);
         return false;
      }
   }

   private static boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<?> var0, Object var1, @Nullable Object var2) {
      return var0.isDirected()
         || !com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(
            var2, var1
         );
   }

   public static <N> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> ORHIICHHOORORCHROCCICIIICCRHHI(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> var0) {
      HCCOHCHROCCHIOOHCORCHCOORICRIO var1 = RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
         .OHICRIROCCIICCHCOOOCROORHHOCRI(true)
         .ROORIRHCORHCCRRCICHCRCCHOHRCHC();
      if (var0.isDirected()) {
         for (Object var3 : var0.nodes()) {
            for (Object var5 : RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var3)) {
               var1.putEdge(var3, var5);
            }
         }
      } else {
         HashSet var11 = new HashSet();

         for (Object var13 : var0.nodes()) {
            if (!var11.contains(var13)) {
               Set var14 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var13);
               var11.addAll(var14);
               int var6 = 1;

               for (Object var8 : var14) {
                  for (Object var10 : OICRCCIHHCROIIIRRIOIIOOOHOHOIC.limit(var14, var6++)) {
                     var1.putEdge(var8, var10);
                  }
               }
            }
         }
      }

      return var1;
   }

   public static <N> Set<N> RHCIRCIHHHIORORHORCHCOIHCRHRHR(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> var0, N var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0.nodes().contains(var1), "Node %s is not an element of this graph.", var1
      );
      return RIHOIOIHIIHHORRORRIICOCHRCIIII.COIIHHICRRRHRRCHHOIIORHHICIOOO(
         CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0).breadthFirst((N)var1)
      );
   }

   public static <N> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> CIHOHRHCCIIHROIICOIICCHCHRHHOH(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> var0) {
      if (!var0.isDirected()) {
         return var0;
      } else {
         return (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N>)(var0 instanceof ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI
            ? ((ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var0).ICHOIHOCCCOICCROIROIRHIORRRHOI
            : new ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var0));
      }
   }

   public static <N, V> IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> OROIHROHIRIOOOCCICOOOICHRCOCHI(IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> var0) {
      if (!var0.isDirected()) {
         return var0;
      } else {
         return (IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V>)(var0 instanceof ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH
            ? ((ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var0).IORIRROCROOCORRIORHRHICOCRRRCC
            : new ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(var0));
      }
   }

   public static <N, E> COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> ORHIICHHOORORCHROCCICIIICCRHHI(COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> var0) {
      if (!var0.isDirected()) {
         return var0;
      } else {
         return (COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E>)(var0 instanceof ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI
            ? ((ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI)var0).ROCOHOIOIROHRHRCCIHIROIHICOICI
            : new ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI<>(var0));
      }
   }

   static <N> IROORICIORORHHCIRCHOCRHIOOCHHR<N> RORCHCRHRCIRHCHROIRCOCCICRHOIR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var0) {
      return var0.isOrdered() ? IROORICIORORHHCIRCHOCRHIOOCHHR.COIIHHICRRRHRRCHHOIIORHHICIOOO((N)var0.target(), (N)var0.source()) : var0;
   }

   public static <N> HCCOHCHROCCHIOOHCORCHCOORICRIO<N> RHCIRCIHHHIORORHORCHCOIHCRHRHR(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> var0, Iterable<? extends N> var1) {
      HCCOHCHROCCHIOOHCORCHCOORICRIO var2 = var1 instanceof Collection
         ? RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
            .OCOCRIRHROIRHOOOHIHHOCOOIIIIOI(((Collection)var1).size())
            .ROORIRHCORHCCRRCICHCRCCHOHRCHC()
         : RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0).ROORIRHCORHCCRRCICHCRCCHOHRCHC();

      for (Object var4 : var1) {
         var2.addNode(var4);
      }

      for (Object var8 : var2.nodes()) {
         for (Object var6 : var0.successors(var8)) {
            if (var2.nodes().contains(var6)) {
               var2.putEdge(var8, var6);
            }
         }
      }

      return var2;
   }

   public static <N, V> IIHCRRRORCCHCOCRHOIHICRHROHRHO<N, V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> var0, Iterable<? extends N> var1
   ) {
      IIHCRRRORCCHCOCRHOIHICRHROHRHO var2 = var1 instanceof Collection
         ? OOIORHOIHRHICOHHCCCRHHICRORRII.RCOORCCHCORROOCRICIICHHOIOROOI(var0)
            .HOOCCRCCCOHHIRIIIRRIHCRCIHRCIH(((Collection)var1).size())
            .CRIOCORIHHOCCORICCHOCROCICHIOR()
         : OOIORHOIHRHICOHHCCCRHHICRORRII.RCOORCCHCORROOCRICIICHHOIOROOI(var0).CRIOCORIHHOCCORICCHOCROCICHIOR();

      for (Object var4 : var1) {
         var2.addNode(var4);
      }

      for (Object var8 : var2.nodes()) {
         for (Object var6 : var0.successors(var8)) {
            if (var2.nodes().contains(var6)) {
               var2.putEdgeValue(var8, var6, var0.edgeValueOrDefault(var8, var6, null));
            }
         }
      }

      return var2;
   }

   public static <N, E> IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<N, E> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> var0, Iterable<? extends N> var1
   ) {
      IOCOIHRIHHRHORIIHRHHRRHRRIIOOI var2 = var1 instanceof Collection
         ? OOCOCHORHCRCROHCICCHIIRCHCOIIR.CRROROCORRCIRRHIIORHICIRIHICIH(var0)
            .RHRHCCORRHHOOIOHCRRRRIIRCIOOII(((Collection)var1).size())
            .RORCROIIOIOIIRHHIOOOIIRROOIIHH()
         : OOCOCHORHCRCROHCICCHIIRCHCOIIR.CRROROCORRCIRRHIIORHICIRIHICIH(var0).RORCROIIOIOIIRHHIOOOIIRROOIIHH();

      for (Object var4 : var1) {
         var2.addNode(var4);
      }

      for (Object var9 : var2.nodes()) {
         for (Object var6 : var0.outEdges(var9)) {
            Object var7 = var0.ROIOIHCIRICCCROIORHRCHCROHCIHR(var6).IROOHRICRICIIIIIRHOHCRRRICHORO(var9);
            if (var2.nodes().contains(var7)) {
               var2.addEdge(var9, var7, var6);
            }
         }
      }

      return var2;
   }

   public static <N> HCCOHCHROCCHIOOHCORCHCOORICRIO<N> CCCRIROROCORHRRIIOCIOHRCROIOHH(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> var0) {
      HCCOHCHROCCHIOOHCORCHCOORICRIO var1 = RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
         .OCOCRIRHROIRHOOOHIHHOCOOIIIIOI(var0.nodes().size())
         .ROORIRHCORHCCRRCICHCRCCHOHRCHC();

      for (Object var3 : var0.nodes()) {
         var1.addNode(var3);
      }

      for (IROORICIORORHHCIRCHOCRHIOOCHHR var5 : var0.edges()) {
         var1.putEdge(var5.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), var5.CHHORRRCIRRHRICRORHHOCHCIRHIOI());
      }

      return var1;
   }

   public static <N, V> IIHCRRRORCCHCOCRHOIHICRHROHRHO<N, V> ORHIICHHOORORCHROCCICIIICCRHHI(IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> var0) {
      IIHCRRRORCCHCOCRHOIHICRHROHRHO var1 = OOIORHOIHRHICOHHCCCRHHICRORRII.RCOORCCHCORROOCRICIICHHOIOROOI(var0)
         .HOOCCRCCCOHHIRIIIRRIHCRCIHRCIH(var0.nodes().size())
         .CRIOCORIHHOCCORICCHOCROCICHIOR();

      for (Object var3 : var0.nodes()) {
         var1.addNode(var3);
      }

      for (IROORICIORORHHCIRCHOCRHIOOCHHR var5 : var0.edges()) {
         var1.putEdgeValue(
            var5.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(),
            var5.CHHORRRCIRRHRICRORHHOCHCIRHIOI(),
            var0.edgeValueOrDefault(var5.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), var5.CHHORRRCIRRHRICRORHHOCHCIRHIOI(), null)
         );
      }

      return var1;
   }

   public static <N, E> IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<N, E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> var0) {
      IOCOIHRIHHRHORIIHRHHRRHRRIIOOI var1 = OOCOCHORHCRCROHCICCHIIRCHCOIIR.CRROROCORRCIRRHIIORHICIRIHICIH(var0)
         .RHRHCCORRHHOOIOHCRRRRIIRCIOOII(var0.nodes().size())
         .CHIIHIORIHIIOIIOIRORHRRIOIOOIC(var0.edges().size())
         .RORCROIIOIOIIRHHIOOOIIRROOIIHH();

      for (Object var3 : var0.nodes()) {
         var1.addNode(var3);
      }

      for (Object var6 : var0.edges()) {
         IROORICIORORHHCIRCHOCRHIOOCHHR var4 = var0.ROIOIHCIRICCCROIORHRCHCROHCIHR(var6);
         var1.addEdge(var4.OOHOHORIICHOOIHOCCOCIIHCHIRCCR(), var4.CHHORRRCIRRHRICRORHHOCHCIRHIOI(), var6);
      }

      return var1;
   }

   @CanIgnoreReturnValue
   static int checkNonNegative(int var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0 >= 0, "Not true that %s is non-negative.", var0
      );
      return var0;
   }

   @CanIgnoreReturnValue
   static long checkNonNegative(long var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0 >= 0L, "Not true that %s is non-negative.", var0
      );
      return var0;
   }

   @CanIgnoreReturnValue
   static int checkPositive(int var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0 > 0, "Not true that %s is positive.", var0
      );
      return var0;
   }

   @CanIgnoreReturnValue
   static long checkPositive(long var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0 > 0L, "Not true that %s is positive.", var0
      );
      return var0;
   }

   private static class CIHOHRHCCIIHROIICOIICCHCHRHHOH<N, V> extends OHOICORIHCIHIRCCHHCIRHIIICOOIH<N, V> {
      private final IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> IORIRROCROOCORRIORHRHICOCRRRCC;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> var1) {
         this.IORIRROCROOCORRIORHRHICOCRRRCC = var1;
      }

      @Override
      protected IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> ICCOIIHCRCRROOHCCRCICHIRIOORCO() {
         return this.IORIRROCROOCORRIORHRHICOCRRRCC;
      }

      @Override
      public Set<N> predecessors(N var1) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().successors((N)var1);
      }

      @Override
      public Set<N> successors(N var1) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().predecessors((N)var1);
      }

      @Override
      public int inDegree(N var1) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().outDegree((N)var1);
      }

      @Override
      public int outDegree(N var1) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().inDegree((N)var1);
      }

      @Override
      public boolean hasEdgeConnecting(N var1, N var2) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().hasEdgeConnecting((N)var2, (N)var1);
      }

      @Override
      public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
      }

      @Override
      public Optional<V> edgeValue(N var1, N var2) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().edgeValue((N)var2, (N)var1);
      }

      @Override
      public Optional<V> OCHHHRRCORHOOIICIROCOCIORICCOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().OCHHHRRCORHOOIICIROCOCIORICCOH(ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
      }

      @Nullable
      @Override
      public V edgeValueOrDefault(N var1, N var2, @Nullable V var3) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO().edgeValueOrDefault((N)var2, (N)var1, (V)var3);
      }

      @Nullable
      @Override
      public V RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1, @Nullable V var2) {
         return this.ICCOIIHCRCRROOHCCRCICHIRIOORCO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1), (V)var2);
      }
   }

   private static class ORHIICHHOORORCHROCCICIIICCRHHI<N, E> extends CIHCCCICCIHOORHHIIORCHICRIROCI<N, E> {
      private final COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> ROCOHOIOIROHRHRCCIHIROIHICOICI;

      ORHIICHHOORORCHROCCICIIICCRHHI(COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> var1) {
         this.ROCOHOIOIROHRHRCCIHIROIHICOICI = var1;
      }

      @Override
      protected COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> RIHROHOICIOHCRORCRIHRIROCRORHC() {
         return this.ROCOHOIOIROHRHRCCIHIROIHICOICI;
      }

      @Override
      public Set<N> predecessors(N var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().successors((N)var1);
      }

      @Override
      public Set<N> successors(N var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().predecessors((N)var1);
      }

      @Override
      public int inDegree(N var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().outDegree((N)var1);
      }

      @Override
      public int outDegree(N var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().inDegree((N)var1);
      }

      @Override
      public Set<E> inEdges(N var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().outEdges((N)var1);
      }

      @Override
      public Set<E> outEdges(N var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().inEdges((N)var1);
      }

      @Override
      public IROORICIORORHHCIRCHOCRHIOOCHHR<N> ROIOIHCIRICCCROIORHRCHCROHCIHR(E var1) {
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = this.RIHROHOICIOHCRORCRIHRIROCRORHC().ROIOIHCIRICCCROIORHRCHCROHCIHR((E)var1);
         return IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.ROCOHOIOIROHRHRCCIHIROIHICOICI, (N)var2.CHHORRRCIRRHRICRORHHOCHCIRHIOI(), (N)var2.OOHOHORIICHOOIHOCCOCIIHCHIRCCR()
         );
      }

      @Override
      public Set<E> edgesConnecting(N var1, N var2) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().edgesConnecting((N)var2, (N)var1);
      }

      @Override
      public Set<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().CIHOHRHCCIIHROIICOIICCHCHRHHOH(ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
      }

      @Override
      public Optional<E> edgeConnecting(N var1, N var2) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().edgeConnecting((N)var2, (N)var1);
      }

      @Override
      public Optional<E> CCCRIROROCORHRRIIOCIOHRCROIOHH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().CCCRIROROCORHRRIIOCIOHRCROIOHH(ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
      }

      @Override
      public E edgeConnectingOrNull(N var1, N var2) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().edgeConnectingOrNull((N)var2, (N)var1);
      }

      @Override
      public E RCOORCCHCORROOCRICIICHHOIOROOI(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().RCOORCCHCORROOCRICIICHHOIOROOI(ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
      }

      @Override
      public boolean hasEdgeConnecting(N var1, N var2) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().hasEdgeConnecting((N)var2, (N)var1);
      }

      @Override
      public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
         return this.RIHROHOICIOHCRORCRIHRIROCRORHC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI<N> extends CIORRIHHOHCOOOHRIIRORCORIIOIRH<N> {
      private final HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> ICHOIHOCCCOICCROIROIRHIORRRHOI;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> var1) {
         this.ICHOIHOCCCOICCROIROIRHIORRRHOI = var1;
      }

      protected HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC() {
         return this.ICHOIHOCCCOICCROIROIRHIORRRHOI;
      }

      @Override
      public Set<N> predecessors(N var1) {
         return this.HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC().successors((N)var1);
      }

      @Override
      public Set<N> successors(N var1) {
         return this.HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC().predecessors((N)var1);
      }

      @Override
      public Set<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> incidentEdges(N var1) {
         return new HORHHICRICRIRORRRICCCOOHOHHIHI<N>(this, var1) {
            @Override
            public Iterator<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> iterator() {
               return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  OROIHROHIRIOOOCCICOOOICHRCOCHI.this.HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC().incidentEdges(this.RRHHOCRRIRCCIIIIIORRRRIRHHOHII).iterator(),
                  new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<IROORICIORORHHCIRCHOCRHIOOCHHR<N>, IROORICIORORHHCIRCHOCRHIOOCHHR<N>>(
                     
                  ) {
                     public IROORICIORORHHCIRCHOCRHIOOCHHR<N> IHCOHCICCORIIRCIRIORIICICHOIRC(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
                        return IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           OROIHROHIRIOOOCCICOOOICHRCOCHI.this.HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC(),
                           (N)var1.CHHORRRCIRRHRICRORHHOCHCIRHIOI(),
                           (N)var1.OOHOHORIICHOOIHOCCOCIIHCHIRCCR()
                        );
                     }
                  }
               );
            }
         };
      }

      @Override
      public int inDegree(N var1) {
         return this.HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC().outDegree((N)var1);
      }

      @Override
      public int outDegree(N var1) {
         return this.HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC().inDegree((N)var1);
      }

      @Override
      public boolean hasEdgeConnecting(N var1, N var2) {
         return this.HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC().hasEdgeConnecting((N)var2, (N)var1);
      }

      @Override
      public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1) {
         return this.HHRHCIRRRCCRHIHHRCIHIHRCCIIOOC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1));
      }
   }

   private static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      PENDING,
      COMPLETE;
   }
}
