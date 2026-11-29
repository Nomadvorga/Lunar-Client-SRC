package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import java.util.Optional;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public interface IHHIHHCRHRRICOORHOOHRIHRHICRRH<N, V> extends CRRCORCHIOCRROCCCHRORCOORCCRCI<N> {
   @Override
   Set<N> nodes();

   @Override
   Set<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> edges();

   HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<N> IIRHOHORORCCRORCORCIOHOHIHOCCC();

   @Override
   boolean isDirected();

   @Override
   boolean allowsSelfLoops();

   @Override
   IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> CHIHHIHOHORCCIOIORORHROICRCIOH();

   @Override
   IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<N> OCCOIIICCHRHHHIOROCHIICCCOCHOR();

   @Override
   Set<N> adjacentNodes(N var1);

   @Override
   Set<N> predecessors(N var1);

   @Override
   Set<N> successors(N var1);

   @Override
   Set<IROORICIORORHHCIRCHOCRHIOOCHHR<N>> incidentEdges(N var1);

   @Override
   int degree(N var1);

   @Override
   int inDegree(N var1);

   @Override
   int outDegree(N var1);

   @Override
   boolean hasEdgeConnecting(N var1, N var2);

   @Override
   boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1);

   Optional<V> edgeValue(N var1, N var2);

   Optional<V> OCHHHRRCORHOOIICIROCOCIORICCOH(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1);

   @Nullable
   V edgeValueOrDefault(N var1, N var2, @Nullable V var3);

   @Nullable
   V RHCIRCIHHHIORORHORCHCOIHCRHRHR(IROORICIORORHHCIRCHOCRHIOOCHHR<N> var1, @Nullable V var2);

   @Override
   boolean equals(@Nullable Object var1);

   @Override
   int hashCode();
}
