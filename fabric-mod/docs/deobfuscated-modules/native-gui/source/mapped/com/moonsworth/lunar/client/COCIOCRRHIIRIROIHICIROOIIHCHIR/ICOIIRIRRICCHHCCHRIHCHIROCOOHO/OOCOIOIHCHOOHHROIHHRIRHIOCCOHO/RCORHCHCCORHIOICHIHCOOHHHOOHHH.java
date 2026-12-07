package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.BooleanOption;
import recovered.nativegui.widgets.ExpandableOptionRow;

public class RCORHCHCCORHIOICHIHCOOHHHOOHHH extends ExpandableOptionRow<BooleanOption> implements COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR IHRRHIHRCRCRHROIOHOOIROIOCCOCC = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "icons/settings/arrow-right-18x18.png"
   );
   private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCHHOHRRIOOCIOHHHOHCRICHHOOIHR;
   private final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI OHCRRIHICHOIOOORRRHIOIIROCRIHC = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
      100L
   );

   public RCORHCHCCORHIOICHIHCOOHHHOOHHH(BooleanOption var1, GuiComponent var2) {
      super(var1, var2);
      this.OHCRRIHICHOIOOORRRHIOIIROCRIHC.start();
      this.HCHHOHRRIOOCIOHHHOHCRICHHOOIHR = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO(
         200L
      );
      this.HCHHOHRRIOOCIOHHHOHCRICHHOOIHR.start();
   }

   @Override
   protected boolean ORRHOCCIOCCOHRHRRCRHRCROROCIOI(float var1, float var2) {
      if (var1 < this.x + 32.0F) {
         this.OHCRRIHICHOIOOORRRHIOIIROCRIHC.start();
         boolean var3 = !this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
         this.option.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var3);
         this.HCHHOHRRIOOCIOHHHOHCRICHHOOIHR.start();
         this.option.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(var3);
      } else {
         this.HCHHOHRRIOOCIOHHHOHCRICHHOOIHR.start();
         this.option.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(!this.option.RORCOIORROHRCOIHHCRHICIIOCICHI());
      }

      return super.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1, var2);
   }

   public void OCCCCHHRRIRIIHIICRRIORHCRCOHRO(boolean var1) {
      this.option.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(var1);
   }

   @Override
   public boolean containsPointer(float var1, float var2) {
      return this.getOption().isHidden() ? false : super.containsPointer(var1, var2);
   }

   @Override
   protected float HOCIRCCHIOCIROHHHHCCOHCOIIICRO() {
      return 14.0F;
   }

   @Override
   protected float HHOICRIICHCIRORCHHORCCHCHCCHOH() {
      return 4.0F;
   }

   @Override
   protected float IHOCHOCRIRORIRIORRCIOOHHOHCHRC() {
      return 3.0F;
   }

   @Override
   protected float HHCHRIOOHOHHROIIROHIRRRCRRCOHO() {
      return -10.0F;
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : (this.option.RORCOIORROHRCOIHHCRHICIIOCICHI() ? this.height + 7.0F : this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO());
   }

   @Override
   public boolean usesHalfWidth() {
      return !this.option.RORCOIORROHRCOIHHCRHICIIOCICHI();
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      float var5 = 36.0F;
      float var6 = 11.0F;
      float var7 = this.option.RORCOIORROHRCOIHHCRHICIIOCICHI() ? this.width / 2.0F : this.width;
      String var8 = this.option.getName();
      float var9 = var7 - (var5 + var6 + 1.0F);
      if (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
            .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var8)
         > var9) {
         if (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIHIHHOHCROCOOICIOIHRHIOIHRCHH()
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var8)
            > var9) {
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOOHRIRHIHICIROCCOCIIHCIIHHROO()
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var8, this.x + var5, this.y + 2.5F, -4079426);
         } else {
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIHIHHOHCROCOOICIOIHRHIOIHRCHH()
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var8, this.x + var5, this.y + 2.0F, -4079426);
         }
      } else {
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
            .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var8, this.x + var5, this.y + 1.5F, -4079426);
      }

      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.x,
         this.y + 2.0F,
         30.0F,
         10.0F,
         5.0F,
         var4 && this.containsPointer(var2, var3) && var3 < this.y + 20.0F && var2 < this.x + 34.0F ? 1088611042 : 551740130,
         true,
         true,
         true,
         true
      );
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x + 1.0F, this.y + 3.0F, 28.0F, 8.0F, 2.5F, 905969663, true, true, true, true);
      boolean var10 = this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
      float var11 = 10.0F;
      float var12 = var10
         ? this.OHCRRIHICHOIOOORRRHIOIIROCRIHC.RRCCOOCROOIICIIHROCRHCOHHCCOIR()
         : 1.0F - this.OHCRRIHICHOIOOORRRHIOIIROCRIHC.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, this.x + var11 * var12, this.y + 2.0F, 20.0F, 10.0F, 5.0F, var10 ? -1356212614 : -1344396974, true, true, true, true
      );
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, this.x + 1.0F + var11 * var12, this.y + 3.0F, 18.0F, 8.0F, 2.5F, 905969663, true, true, true, true
      );
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
            var1,
            this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() ? "on" : "off", new Object[0]),
            this.x + var11 * var12 + 10.0F,
            this.y + 3.0F,
            -1
         );
      boolean var13 = var4 && this.containsPointer(var2, var3) && var3 < this.y + 20.0F && var2 > this.x + 34.0F;
      float var14 = this.option.RORCOIORROHRCOIHHCRHICIIOCICHI()
         ? this.HCHHOHRRIOOCIOHHHOHCRICHHOOIHR.RRCCOOCROOIICIIHROCRHCOHHCCOIR()
         : 1.0F - this.HCHHOHRRIOOCIOHHHOHCRICHHOOIHR.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
      var1.push();
      var1.translate(this.x + var7 - var6, this.y + 7.0F, 1.0);
      var1.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(90.0F * var14, 0.0F, 0.0F, 1.0F);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, IHRRHIHRCRCRHROIOHOOIROIOCCOCC, -4.0F, -4.0F, 8.0F, 8.0F, var13 ? -1 : -1711276033);
      var1.pop();
      if (this.option.RORCOIORROHRCOIHHCRHICIIOCICHI()) {
         NativeScreenAndDraw.RRHICHRIRRRCORIIIOICHIOIROCCRO(
            var1,
            this.x,
            this.y + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO() + 1.0F,
            this.width - 2.0F,
            this.height + 6.0F - this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO(),
            6.0F,
            548450480
         );
         this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var1, var2, var3);
      }

      super.renderComponent(var1, var2, var3, var4);
   }
}
