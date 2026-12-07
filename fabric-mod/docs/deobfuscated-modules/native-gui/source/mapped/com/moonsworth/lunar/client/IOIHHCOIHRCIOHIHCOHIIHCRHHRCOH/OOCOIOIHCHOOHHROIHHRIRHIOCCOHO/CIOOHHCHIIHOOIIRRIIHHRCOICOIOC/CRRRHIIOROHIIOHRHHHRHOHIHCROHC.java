package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import it.unimi.dsi.fastutil.Pair;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import recovered.nativegui.options.Option;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC<IN extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<IN>, OUT extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<?>, Child> {
   default Map<Option<?>, OUT> CCIHRCIHIIRIRCCRORROORHRRRICCC(Map<Option<?>, IN> var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (Entry var4 : var1.entrySet()) {
         var2.put((Option)var4.getKey(), this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((IN)var4.getValue()));
      }

      return var2;
   }

   OUT OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(IN var1);

   Child CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IN var1);

   Pair<Map<Option<?>, IN>, Collection<IN>> HHIICHROIRHHCIRCIIOCOOHICCRIOC(Map<Option<?>, IN> var1);

   default List<Child> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(IN var1) {
      LinkedList var2 = new LinkedList();

      for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4 : var1.getChildren()) {
         var2.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((IN)var4));
      }

      return var2;
   }
}
