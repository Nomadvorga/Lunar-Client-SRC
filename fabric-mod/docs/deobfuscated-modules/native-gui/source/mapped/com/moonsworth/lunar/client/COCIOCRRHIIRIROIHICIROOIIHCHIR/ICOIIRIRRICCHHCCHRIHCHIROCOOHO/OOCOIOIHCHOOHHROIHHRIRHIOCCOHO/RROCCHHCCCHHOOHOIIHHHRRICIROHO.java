package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.BooleanOption;
import recovered.nativegui.widgets.OptionRow;

public class RROCCHHCCCHHOOHOIIHHHRRICIROHO extends OptionRow<BooleanOption> {
   private final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI RHORHOHORRIICCOORRRICCICOIOIIC = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
      100L
   );

   public RROCCHHCCCHHOOHOIIHHHRRICIROHO(BooleanOption var1, GuiComponent var2) {
      super(var1, var2);
      this.RHORHOHORRIICCOORRRICCICOIOIIC.start();
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4) -> {
         this.RHORHOHORRIICCOORRRICCICOIOIIC.start();
         var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(!var1.CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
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
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x + 36.0F, this.y + 1.5F, -4079426);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, this.x, this.y + 2.0F, 30.0F, 10.0F, 5.0F, var4 && this.containsPointer(var2, var3) ? 1088611042 : 551740130, true, true, true, true
      );
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x + 1.0F, this.y + 3.0F, 28.0F, 8.0F, 2.5F, 905969663, true, true, true, true);
      boolean var5 = this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
      float var6 = 10.0F;
      float var7 = var5
         ? this.RHORHOHORRIICCOORRRICCICOIOIIC.RRCCOOCROOIICIIHROCRHCOHHCCOIR()
         : 1.0F - this.RHORHOHORRIICCOORRRICCICOIOIIC.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, this.x + var6 * var7, this.y + 2.0F, 20.0F, 10.0F, 5.0F, var5 ? -1356212614 : -1344396974, true, true, true, true
      );
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x + 1.0F + var6 * var7, this.y + 3.0F, 18.0F, 8.0F, 2.5F, 905969663, true, true, true, true);
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var8 = var5
         ? com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
         : com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHHRRCRIHOHCHIRHHHRRRHOCRCIHC();
      var8.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var5 ? "1.7" : "Default", this.x + var6 * var7 + 10.0F, this.y + (var5 ? 3.0F : 3.25F), -1);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
