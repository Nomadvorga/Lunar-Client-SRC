package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.GuiContainer;
import recovered.nativegui.base.NativeScreenAndDraw;

public abstract class HHIICHROIRHHCIRCIIOCOOHICCRIOC extends GuiContainer<GuiComponent> {
   private Object attachment;
   private final boolean RHHCHIIHHORICHHOIOIRHIRIIICOII;

   public HHIICHROIRHHCIRCIIOCOOHICCRIOC(GuiComponent var1) {
      this(var1, false);
   }

   public HHIICHROIRHHCIRCIIOCOOHICCRIOC(GuiComponent var1, boolean var2) {
      super(var1);
      this.RHHCHIIHHORICHHOIOIRHIRIIICOII = var2;
   }

   public void CICIOCIOOCROCIORCRHOHHRRIOOHHI(float var1, float var2) {
      this.setBounds(var1 + 2.0F - (this.RHHCHIIHHORICHHOIOIRHIRIIICOII ? 100 : 0), var2, 100.0F, this.CCCICCRHORIRCCORRRCIHCIOIICOII.size() * 10 + 8);
      int var3 = 0;

      for (GuiComponent var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var5.setBounds(
            var1 + 2.0F + 1.0F - (this.RHHCHIIHHORICHHOIOIRHIRIIICOII ? this.width - 2.0F : 0.0F), this.y + 4.0F + var3 * 10, this.width - 2.0F, 10.0F
         );
         var3++;
      }
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x, this.y, this.width, this.height, 6.0F, -820175587);
      super.renderComponent(var1, var2, var3, var4);
   }

   public <T> T getAttachment() {
      return (T)this.attachment;
   }

   @Generated
   public void setAttachment(Object var1) {
      this.attachment = var1;
   }
}
