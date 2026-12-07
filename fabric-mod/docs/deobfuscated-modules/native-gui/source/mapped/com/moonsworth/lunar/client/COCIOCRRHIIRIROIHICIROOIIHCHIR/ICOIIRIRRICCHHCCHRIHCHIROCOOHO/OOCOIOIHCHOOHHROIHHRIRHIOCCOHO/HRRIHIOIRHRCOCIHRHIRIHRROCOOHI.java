package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.util.ORICIOIIIIIORCHCICCRHRORRRCCHR;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.BooleanOption;
import recovered.nativegui.widgets.BooleanToggleRow;

public class HRRIHIOIRHRCOCIHRHIRIHRROCOOHI extends BooleanToggleRow {
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC COCOHRRRIOHRHRRCCOOOHICRCIHCHR;
   private final ORICIOIIIIIORCHCICCRHRORRRCCHR RRRIRIICOHIRIORCHCIICIIHRRROCI;

   public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(BooleanOption var1, GuiComponent var2, ORICIOIIIIIORCHCICCRHRORRRCCHR var3) {
      super(var1, var2);
      this.RRRIRIICOHIRIORCHCIICIIHRRROCI = var3;
      this.COCOHRRRIOHRHRRCCOOOHICRCIHCHR = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         this,
         "applyToAll",
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
      );
      this.COCOHRRRIOHRHRRCCOOOHICRCIHCHR.HOCOROROOHOOCRHOROHHCIOOHIIIRO(-0.7F);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> this.COCOHRRRIOHRHRRCCOOOHICRCIHCHR.containsPointer(var1x, var2x)
            ? this.RRRIRIICOHIRIORCHCIICIIHRRROCI.accept(var1x, var2x, var3x)
            : this.HHOROIOROHOCRHCRCCCHORRCIORIRI(var1x, var2x, var3x)
      );
   }

   @Override
   public boolean usesHalfWidth() {
      return false;
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.layoutRow(var1, var2, var3);
      this.COCOHRRRIOHRHRRCCOOOHICRCIHCHR.setBounds(var1 + var3 - 70.0F, var2, 70.0F, 12.0F);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      super.renderComponent(var1, var2, var3, var4);
      this.COCOHRRRIOHRHRRCCOOOHICRCIHCHR.renderComponent(var1, var2, var3, var4);
   }
}
