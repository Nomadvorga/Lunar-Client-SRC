package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Optional;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@DoNotMock("Use NetworkBuilder to create a real instance")
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public interface COIIHHICRRRHRRCHHOIIORHHICIOOO<N, E> extends HICIOHHOROCHOCRHOHCCHHOCCIHOHO<N>, IOHOIRHOROHCIHROHHIIOROHCOHCCO<N> {
   Set<N> nodes();

   Set<E> edges();

   HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> IIRHOHORORCCRORCORCIOHOHIHOCCC();

   boolean isDirected();

   boolean allowsParallelEdges();

   boolean allowsSelfLoops();

   IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> CHIHHIHOHORCCIOIORORHROICRCIOH();

   IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<E> RRIIHOCHCCIRRHOOOOHHHOIIHCHIOI();

   Set<N> adjacentNodes(N var1);

   Set<N> predecessors(N var1);

   Set<N> successors(N var1);

   Set<E> incidentEdges(N var1);

   Set<E> inEdges(N var1);

   Set<E> outEdges(N var1);

   int degree(N var1);

   int inDegree(N var1);

   int outDegree(N var1);

   IROORICIORORHHCIRCHOCRHIOOCHHR<N> ROIOIHCIRICCCROIORHRCHCROHCIHR(E var1);

   Set<E> adjacentEdges(E var1);

   Set<E> edgesConnecting(N var1, N var2);

   Set<E> CIHOHRHCCIIHROIICOIICCHCHRHHOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1);

   Optional<E> edgeConnecting(N var1, N var2);

   Optional<E> CCCRIROROCORHRRIIOCIOHRCROIOHH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1);

   @Nullable
   E edgeConnectingOrNull(N var1, N var2);

   @Nullable
   E RCOORCCHCORROOCRICIICHHOIOROOI(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1);

   boolean hasEdgeConnecting(N var1, N var2);

   boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1);

   @Override
   boolean equals(@Nullable Object var1);

   @Override
   int hashCode();
}
