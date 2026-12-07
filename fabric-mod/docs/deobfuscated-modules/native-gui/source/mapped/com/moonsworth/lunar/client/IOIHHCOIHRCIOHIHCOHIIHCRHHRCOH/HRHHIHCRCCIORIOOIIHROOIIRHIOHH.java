package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHRORCOIORCORROCIRORIIOROOCOHC;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.NumberOption;
import recovered.nativegui.widgets.OptionRow;

public class HRHHIHCRCCIORIOOIIHROOIIRHIOHH extends NumberOption<Integer> {
   public HRHHIHCRCCIORIOOIIHROOIIRHIOHH(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String var1, Integer var2, Integer var3, Integer var4) {
      super(
         var1, com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DATE, var2, var3, var4
      );
   }

   @Override
   public OptionRow<?> createRow(GuiComponent var1) {
      return new HHRORCOIORCORROCIRORIIOROOCOHC(this, var1);
   }
}
