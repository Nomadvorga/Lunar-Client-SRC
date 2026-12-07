package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.util.ORICIOIIIIIORCHCICCRHRORRRCCHR;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.EnumOption;
import recovered.nativegui.widgets.EnumCycleRow;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH<T extends Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR> extends EnumCycleRow<T> {
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CHHRRCIOIRRICRCHCIIHHHCCCIRHCH;
   private final ORICIOIIIIIORCHCICCRHRORRRCCHR HCICOHROIIRRCOROIIRROCRRRIRCHC;

   public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(EnumOption<T> var1, GuiComponent var2, Enum<T>[] var3, ORICIOIIIIIORCHCICCRHRORRRCCHR var4) {
      super(var1, var2, var3);
      this.HCICOHROIIRRCOROIIRROCRRRIRCHC = var4;
      this.CHHRRCIOIRRICRCHCIIHHHCCCIRHCH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         this,
         "applyToAll",
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
      );
      this.CHHRRCIOIRRICRCHCIIHHHCCCIRHCH.HOCOROROOHOOCRHOROHHCIOOHIIIRO(-0.7F);
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.layoutRow(var1, var2, var3 - 80.0F);
      this.CHHRRCIOIRRICRCHCIIHHHCCCIRHCH.setBounds(var1 + var3 - 70.0F, var2, 70.0F, 12.0F);
   }

   @Override
   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      return this.CHHRRCIOIRRICRCHCIIHHHCCCIRHCH.containsPointer(var1, var2)
         ? this.HCICOHROIIRRCOROIIRROCRRRIRCHC.accept(var1, var2, var3)
         : super.dispatchPrimaryInput(var1, var2, var3);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      super.renderComponent(var1, var2, var3, var4);
      this.CHHRRCIOIRRICRCHCIIHHHCCCIRHCH.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public boolean containsPointer(float var1, float var2) {
      return this.RRIOHHIRCCHRIRCOCICOICHOOCHCIC() && var1 > this.x && var1 < this.x + this.width + 80.0F && var2 > this.y && var2 < this.y + this.height;
   }
}
