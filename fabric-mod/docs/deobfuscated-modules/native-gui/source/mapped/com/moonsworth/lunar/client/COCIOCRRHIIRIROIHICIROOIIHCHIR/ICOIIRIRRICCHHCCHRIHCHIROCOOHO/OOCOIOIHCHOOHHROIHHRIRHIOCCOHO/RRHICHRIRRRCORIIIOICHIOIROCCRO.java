package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.util.ORICIOIIIIIORCHCICCRHRORRRCCHR;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.ColorOption;
import recovered.nativegui.widgets.ColorPickerRow;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO extends ColorPickerRow {
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CCCRHHIHCIOIRORCRRHOCOOOIICIIH;
   private final ORICIOIIIIIORCHCICCRHRORRRCCHR HIIOICORICRROCHIIRRROCICOOCHCI;

   public RRHICHRIRRRCORIIIOICHIOIROCCRO(ColorOption var1, GuiComponent var2, ORICIOIIIIIORCHCICCRHRORRRCCHR var3) {
      super(var1, var2);
      this.HIIOICORICRROCHIIRRROCICOOCHCI = var3;
      this.CCCRHHIHCIOIRORCRRHOCOOOIICIIH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         this,
         "applyToAll",
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
      );
      this.CCCRHHIHCIOIRORCRRHOCOOOIICIIH.HOCOROROOHOOCRHOROHHCIOOHIIIRO(-0.7F);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> this.CCCRHHIHCIOIRORCRRHOCOOOIICIIH.containsPointer(var1x, var2x)
            ? this.HIIOICORICRROCHIIRRROCICOOCHCI.accept(var1x, var2x, var3x)
            : this.ORHHHIOORROROCCHCIRHHCIHHHIHRC(var1x, var2x, var3x)
      );
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.layoutRow(var1, var2, var3 - 80.0F);
      this.CCCRHHIHCIOIRORCRRHOCOOOIICIIH.setBounds(var1 + var3 - 70.0F, var2, 70.0F, 12.0F);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      super.renderComponent(var1, var2, var3, var4);
      this.CCCRHHIHCIOIRORCRRHOCOOOIICIIH.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public boolean containsPointer(float var1, float var2) {
      return this.RRIOHHIRCCHRIRCOCICOICHOOCHCIC() && var1 > this.x && var1 < this.x + this.width + 80.0F && var2 > this.y && var2 < this.y + this.height;
   }
}
