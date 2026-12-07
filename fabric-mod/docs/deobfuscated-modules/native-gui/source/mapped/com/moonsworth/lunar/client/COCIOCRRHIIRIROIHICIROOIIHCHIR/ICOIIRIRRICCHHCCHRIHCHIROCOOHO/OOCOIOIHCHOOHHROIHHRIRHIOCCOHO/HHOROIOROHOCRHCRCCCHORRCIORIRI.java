package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.BooleanOption;
import recovered.nativegui.widgets.OptionRow;

public class HHOROIOROHOCRHCRCCCHORRCIORIRI extends OptionRow<BooleanOption> {
   private Runnable ICIRCIIHIROCIOCOCRCCIHRRCROCCR;

   public HHOROIOROHOCRHCRCCCHORRCIORIRI(BooleanOption var1, GuiComponent var2) {
      super(var1, var2);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4) -> {
         var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(!var1.CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
         if (this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR != null) {
            this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR.run();
         }

         return true;
      });
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.setBounds(var1, var2, var3, this.getHeight());
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 14.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return true;
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIHIHHOHCROCOOICIOIHRHIOIHRCHH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x + 13.0F, this.y + 1.5F, -4079426);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, this.x, this.y + 2.0F, 8.0F, 8.0F, 4.0F, var4 && this.containsPointer(var2, var3) ? -11561732 : -1437625092, true, true, true, true
      );
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x + 1.0F, this.y + 3.0F, 6.0F, 6.0F, 2.0F, 905969663, true, true, true, true);
      if (this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/checked-14x14.png"), 3.0F, this.x + 1.0F, this.y + 2.5F, -1
         );
      }
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   @Generated
   public void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(Runnable var1) {
      this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR = var1;
   }
}
