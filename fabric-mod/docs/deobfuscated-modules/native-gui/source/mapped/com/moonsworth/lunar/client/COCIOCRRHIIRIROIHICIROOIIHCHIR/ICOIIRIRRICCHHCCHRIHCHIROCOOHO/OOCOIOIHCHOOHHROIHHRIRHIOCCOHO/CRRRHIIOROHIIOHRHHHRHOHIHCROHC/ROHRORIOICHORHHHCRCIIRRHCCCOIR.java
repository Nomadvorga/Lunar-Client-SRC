package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import java.util.List;
import javax.annotation.Nullable;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.widgets.ModifiableListRow;

public class ROHRORIOICHORHHHCRCIIRRHCCCOIR extends ModifiableListRow {
   public ROHRORIOICHORHHHCRCIIRRHCCCOIR(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH var1, GuiComponent var2) {
      super(var1, var2);
   }

   @Override
   public HHHIHHHCCHIORIOORIHOICHOORCOOR getIcon() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/assets/magnifying-glass-12x12.png");
   }

   @Override
   public void COCOCIHORHOIRCOIRRHICIIIOCOIIO(@Nullable String var1) {
      this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC.clear();
      List var2 = this.option.get();

      for (String var4 : ((HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)this.option).CCHCRHHOICRCIRRCCCHROHCOOHRRRI) {
         if (var1 == null || var4.contains(var1)) {
            HRIOHIIRHHRHHCRORHHIIIICCRRICC var5 = new HRIOHIIRHHRHHCRORHHIIIICCRRICC(this, var2.contains(var4), var4);
            this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC.add(var5);
            var5.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(() -> {
               if (var5.HOOHCCCOIHCHCHOHIHIIRCHROHCRRR()) {
                  this.option.add(var4);
               } else {
                  this.option.remove(var4);
               }
            });
         }
      }
   }

   @Override
   public void renderComponent(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x, this.y + 17.0F, this.width, this.height, 0.5F, -820044001, -820175587);
      super.renderComponent(var1, var2, var3, var4);
   }
}
