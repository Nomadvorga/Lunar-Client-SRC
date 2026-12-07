package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.widgets.NumberSliderTrack;
import recovered.nativegui.widgets.OptionRow;

public class HHRORCOIORCORROCIRORIIOROOCOHC extends OptionRow<HRHHIHCRCCIORIOOIIHROOIIRHIOHH> {
   private final HHHIHHHCCHIORIOORIHOICHOORCOOR IIRIHORHCOHCRHRHOHCIROHIOCHCOO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/sun-64.png");
   private final HHHIHHHCCHIORIOORIHOICHOORCOOR HOROROIIRIROIRRIRROIHOCHIHOHIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/moon-64.png");
   private final NumberSliderTrack<Integer> CIIHIRIRCHCOOOROHCHCOOOHCHIHII;

   public HHRORCOIORCORROCIRORIIOROOCOHC(HRHHIHCRCCIORIOOIIHROOIIRHIOHH var1, GuiComponent var2) {
      super(var1, var2);
      this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII = new NumberSliderTrack<>(var1, this);
      this.option = var1;
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3) -> this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.containsPointer(var1x, var2x)
            ? this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.dispatchPrimaryInput(var1x, var2x, var3)
            : false
      );
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.layoutRow(var1, var2, var3);
      this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.setBounds(var1 + var3 / 3.0F, var2 + 16.0F, var3 - var3 / 3.0F, 14.0F);
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 30.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return false;
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, this.HOROROIIRIROIRRIRROIHOCHIHOHIO, this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX(), this.y + 3.0F, 7.5F, 7.5F, -1
      );
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX() + 3.5F, this.y + 13.0F, this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX() + 4.5F, this.y + 16.0F, 1623310526
      );
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.IIRIHORHCOHCRHRHOHCIROHIOCHCOO,
         this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX() + this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getWidth() / 2.0F - 9.5F,
         this.y + 2.0F,
         10.0F,
         10.0F,
         -1
      );
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX() + this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getWidth() / 2.0F - 3.5F,
         this.y + 13.0F,
         this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX() + this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getWidth() / 2.0F - 4.5F,
         this.y + 16.0F,
         1623310526
      );
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.HOROROIIRIROIRRIRROIHOCHIHOHIO,
         this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX() + this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getWidth() - 7.0F,
         this.y + 3.0F,
         7.5F,
         7.5F,
         -1
      );
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX() + this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getWidth() - 3.5F,
         this.y + 13.0F,
         this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getX() + this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.getWidth() - 4.5F,
         this.y + 16.0F,
         1623310526
      );
      this.CIIHIRIRCHCOOOROHCHCOOOHCHIHII.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
