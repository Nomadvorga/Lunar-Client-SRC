package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC extends GuiComponent {
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR COOOCCROIIOCRORICORHROIIIIRIHC = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "icons/assets/deny-16x16.png"
   );
   private Runnable ICIRCIIHIROCIOCOCRCCIHRRCROCCR;
   private boolean state;

   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(GuiComponent var1, boolean var2) {
      super(var1);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         this.state = !this.state;
         if (this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR != null) {
            this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR.run();
         }

         return true;
      });
      this.state = var2;
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
         var1, this.x, this.y, this.width, this.height, var4 & this.containsPointer(var2, var3) ? 1088611042 : 551740130
      );
      if (this.state) {
         NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, COOOCCROIIOCRORICORHROIIIIRIHC, this.x + 2.0F, this.y + 2.0F, this.width - 4.0F, this.height - 4.0F, -32640
         );
      }
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   @Generated
   public void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(Runnable var1) {
      this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR = var1;
   }

   @Generated
   public boolean HOOHCCCOIHCHCHOHIHIIRCHROHCRRR() {
      return this.state;
   }
}
