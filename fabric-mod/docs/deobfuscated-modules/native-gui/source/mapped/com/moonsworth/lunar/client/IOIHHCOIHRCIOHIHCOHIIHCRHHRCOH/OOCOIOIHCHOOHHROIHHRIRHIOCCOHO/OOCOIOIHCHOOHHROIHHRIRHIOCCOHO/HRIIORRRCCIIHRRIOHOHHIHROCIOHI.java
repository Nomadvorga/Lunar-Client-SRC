package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import recovered.nativegui.options.Option;

public interface HRIIORRRCCIIHRRIOHOHHIHROCIOHI<Setting, Parent> {
   void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Consumer<HRIIORRRCCIIHRRIOHOHHIHROCIOHI<Setting, Parent>> var1, Consumer<Setting> var2);

   Setting OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Option<?> var1, Consumer<Parent> var2);

   Setting OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Option<?> var1, Consumer<Parent> var2, Consumer<Setting> var3);

   Setting ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Option<?>... var1);

   Setting HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Option<?> var1, Option<?>... var2);

   Setting ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Option<?> var1, Option<?>... var2);

   Setting CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Option<?>... var1);

   default Setting RRHICHRIRRRCORIIIOICHIOIROCCRO(Collection<Option<?>> var1) {
      return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1.toArray(new Option[0]));
   }

   Setting HOCCHCOCORCCCHCROOOOORHRHRCRHH(String var1);

   Setting ROHRORIOICHORHHHCRCIIRRHCCCOIR(String var1, int var2);

   Setting RCICOOCHCIRIIROIHHOCOIIOHHHOCC();

   Setting RIIRIIIOIIOICOIHOHHOHOIIHRIIRH();

   List<Setting> HICIORRRCRCRHCRRIOIIOROCCROHII();
}
