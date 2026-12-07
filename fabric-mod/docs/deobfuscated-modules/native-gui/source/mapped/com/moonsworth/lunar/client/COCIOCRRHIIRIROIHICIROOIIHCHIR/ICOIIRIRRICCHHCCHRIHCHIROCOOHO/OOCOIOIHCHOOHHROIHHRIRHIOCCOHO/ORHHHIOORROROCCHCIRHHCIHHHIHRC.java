package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.ORICIOIIIIIORCHCICCRHRORRRCCHR;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.NumberOption;
import recovered.nativegui.widgets.NumberSliderRow;

public class ORHHHIOORROROCCHCIRHHCIHHHIHRC<T extends Number & Comparable<T>> extends NumberSliderRow<T> {
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC RROIHIOOIHRHOHHHIICHHORCCOHOHH;
   private final ORICIOIIIIIORCHCICCRHRORRRCCHR IHOOCIRCHHHHHHCOROIRORHIRIOHCI;

   public ORHHHIOORROROCCHCIRHHCIHHHIHRC(NumberOption<T> var1, GuiComponent var2, ORICIOIIIIIORCHCICCRHRORRRCCHR var3) {
      super(var1, var2, true);
      this.IHOOCIRCHHHHHHCOROIRORHIRIOHCI = var3;
      this.RROIHIOOIHRHOHHHIICHHORCCOHOHH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         this,
         "applyToAll",
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
      );
      this.RROIHIOOIHRHOHHHIICHHORCCOHOHH.HOCOROROOHOOCRHOROHHCIOOHIIIRO(-0.7F);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> this.RROIHIOOIHRHOHHHIICHHORCCOHOHH.containsPointer(var1x, var2x)
            ? this.IHOOCIRCHHHHHHCOROIRORHIRIOHCI.accept(var1x, var2x, var3x)
            : this.HIHIOORROORIICRIHCRIIHRRHIRHOR(var1x, var2x, var3x)
      );
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.layoutRow(var1 + 24.0F, var2, var3 - 104.0F);
      this.RROIHIOOIHRHOHHHIICHHORCCOHOHH.setBounds(var1 + var3 - 70.0F, var2, 70.0F, 12.0F);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x - 24.0F, this.y + 1.5F, -4079426);
      if (this.HCRHIORICOHOIIIIHCIOHCRHCRRRCI && this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.isActive()) {
         this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.renderComponent(var1, var2, var3, var4);
      } else {
         OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var5 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHHRRCRIHOHCHIRHHHRRRHOCRCIHC();
         String var6 = this.option.getValueAsString();
         float var7 = var5.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var6);
         var5.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            var1, var6, this.x + this.width / 3.0F - 8.0F - var7, this.y + this.height / 2.0F - var5.getHeight() / 2 - 2.0F, -1879048193
         );
      }

      this.HOROCRIRHRHIHHICCCHRCRRCHHOROO.renderComponent(var1, var2, var3, var4);
      if (this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO != null && !this.option.isDefault()) {
         this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO.renderComponent(var1, var2, var3, var4);
      }

      this.RROIHIOOIHRHOHHHIICHHORCCOHOHH.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public boolean containsPointer(float var1, float var2) {
      return this.RRIOHHIRCCHRIRCOCICOICHOOCHCIC()
         && var1 > this.x - 24.0F
         && var1 < this.x - 24.0F + this.width + 104.0F
         && var2 > this.y
         && var2 < this.y + this.height;
   }
}
