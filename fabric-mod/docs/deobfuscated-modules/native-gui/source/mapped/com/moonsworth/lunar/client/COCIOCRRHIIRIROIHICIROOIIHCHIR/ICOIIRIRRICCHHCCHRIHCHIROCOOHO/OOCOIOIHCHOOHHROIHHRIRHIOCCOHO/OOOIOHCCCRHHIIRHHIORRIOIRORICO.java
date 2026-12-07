package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.ColorOption;
import recovered.nativegui.widgets.ColorPickerRow;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO extends GuiComponent {
   final ColorOption CIICRRHHHIRCCCIHIOCROCRHCRRIIR;

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(GuiComponent var1, ColorOption var2) {
      super(var1);
      this.CIICRRHHHIRCCCIHIOCROCRHCRRIIR = var2;
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4) -> {
         ((ColorPickerRow)var1).CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
         return true;
      });
   }

   public int HHCRICOHICCHRIORHROHRICHRCRRCH(float var1) {
      return this.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.HHOOHHCICIICOHRRCORRHIOOCORHII(var1);
   }

   @Override
   public void update() {
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO OCRRIROHOOCICCOOCIRHHCCOCCICRI() {
      return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(this.HIROIIHIICIHICRIOHHCROCROHCCRO, this.CIICRRHHHIRCCCIHIOCROCRHCRRIIR);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.x,
         this.y,
         this.width,
         this.height,
         5.0F,
         this.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.HHOOHHCICIICOHRRCORRHIOOCORHII(this.x + this.y),
         true,
         true,
         true,
         true
      );
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, this.x + 1.0F, this.y + 1.0F, this.width - 2.0F, this.height - 2.0F, 2.5F, -1342177281, true, true, true, true
      );
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
