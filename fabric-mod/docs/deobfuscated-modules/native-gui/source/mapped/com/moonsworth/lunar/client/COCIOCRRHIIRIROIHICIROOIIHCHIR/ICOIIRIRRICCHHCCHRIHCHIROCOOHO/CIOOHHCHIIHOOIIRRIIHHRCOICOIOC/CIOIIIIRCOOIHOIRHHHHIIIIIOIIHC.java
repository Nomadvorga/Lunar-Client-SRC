package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.util.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(long var1) {
      super(var1, 0.0F);
   }

   @Override
   protected float RCCRRHCRCCORHRRORCRCROHOHCOOIO() {
      float var1 = super.RCCRRHCRCCORHRRORCRCROHOHCOOIO();
      float var2 = var1 * 2.0F - 1.0F;
      return (float)(HRHHIHCRCCIORIOOIIHROOIIRHIOHH.IOHORHROICOIIHOCIHCRCCIOHHIHRH(var2 * Math.PI) + 1.0) / 2.0F;
   }

   @Override
   protected long CCCIIRCCRROOHRROOHRICOCRRIIHOO(float var1) {
      return (long)((float)this.durationMs * var1);
   }
}
