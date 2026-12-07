package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.widgets.OptionRow;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC extends OptionRow<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> {
   private final float RCIHRRHHIIORCIHRORCIIICICOIHCO;
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC OHRCOIRROHCOCCCROOCIIOHHCOCOHC;

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, GuiComponent var2) {
      this(var1, var2, 70.0F);
   }

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, GuiComponent var2, float var3
   ) {
      super(var1, var2);
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         this,
         var1.getName(),
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
      );
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.HOCOROROOHOOCRHOROHHCIOOHIIIRO(-0.7F);
      this.RCIHRRHHIIORCIHRORCIIICICOIHCO = var3;
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3x, var4) -> {
         if (this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.containsPointer(var2x, var3x)) {
            var1.RHROOIIRCOCOOCIHOHHIHIOICIHCHR().accept(var2x, var3x, var4);
            return true;
         } else {
            return false;
         }
      });
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 14.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return false;
   }

   @Override
   public void update() {
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.update();
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setBounds(this.x, this.y, this.RCIHRRHHIIORCIHRORCIIICICOIHCO, 12.0F);
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public boolean containsTooltipPointer(float var1, float var2) {
      return super.containsTooltipPointer(var1, var2) && this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.containsPointer(var1, var2);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
