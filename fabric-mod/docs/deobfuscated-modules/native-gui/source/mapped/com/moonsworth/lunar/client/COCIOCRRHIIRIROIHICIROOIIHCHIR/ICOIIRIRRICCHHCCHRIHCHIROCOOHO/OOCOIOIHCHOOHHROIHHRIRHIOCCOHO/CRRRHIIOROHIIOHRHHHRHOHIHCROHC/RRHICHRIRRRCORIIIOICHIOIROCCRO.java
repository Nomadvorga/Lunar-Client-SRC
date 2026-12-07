package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.Option;
import recovered.nativegui.widgets.OptionRow;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO extends Option<List<String>> {
   public RRHICHRIRRRCORIIIOICHIOIROCCRO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Collection<String> var2
   ) {
      super(var1, Codec.STRING.listOf(), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MODIFIABLE_LIST, new ArrayList<>(var2));
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
   }

   public void HRRIRIIHRHHHCHCRIHCRROCOOCOICI(List<String> var1) {
      super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(new ArrayList(var1));
   }

   public Optional<List<String>> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.empty();
   }

   @Override
   public OptionRow<RRHICHRIRRRCORIIIOICHIOIROCCRO> createRow(GuiComponent var1) {
      return new OHICCRROROHOORIOHHOIHIHHIRCOHC(this, var1);
   }
}
