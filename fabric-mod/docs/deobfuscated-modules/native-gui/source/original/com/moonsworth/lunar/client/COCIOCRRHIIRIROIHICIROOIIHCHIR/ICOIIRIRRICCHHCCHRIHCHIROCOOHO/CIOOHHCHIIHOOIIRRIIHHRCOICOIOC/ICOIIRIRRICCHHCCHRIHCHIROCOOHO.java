package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
   public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(long var1) {
      super(var1);
   }

   @Override
   protected float RCCRRHCRCCORHRRORCRCROHOHCOOIO() {
      float var1 = super.RCCRRHCRCCORHRRORCRCROHOHCOOIO();
      return var1 < 0.5 ? 2.0F * var1 * var1 : -1.0F + (4.0F - 2.0F * var1) * var1;
   }

   @Override
   protected long CCCIIRCCRROOHRROOHRICOCRRIIHOO(float var1) {
      return (long)((float)this.durationMs * var1);
   }
}
