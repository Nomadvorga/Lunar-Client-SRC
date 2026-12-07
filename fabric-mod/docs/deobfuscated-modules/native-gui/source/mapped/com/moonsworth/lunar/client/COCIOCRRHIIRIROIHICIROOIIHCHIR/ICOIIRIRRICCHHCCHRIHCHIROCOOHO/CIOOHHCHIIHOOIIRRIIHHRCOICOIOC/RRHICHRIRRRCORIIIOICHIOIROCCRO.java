package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   public RRHICHRIRRRCORIIIOICHIOIROCCRO(long var1) {
      super(var1, 1.0F);
   }

   public RRHICHRIRRRCORIIIOICHIOIROCCRO(long var1, float var3) {
      super(var1, var3);
   }

   @Override
   protected float RCCRRHCRCCORHRRORCRCROHOHCOOIO() {
      float var1 = (float)(this.durationMs - this.CHIHHHHCHIHRHRCHOOHRHHROIOOIHI()) / (float)this.durationMs;
      return this.CCCCOHOOHHCHIOROOHHHHOIIRCIRIH() ? 1.0F - var1 : var1;
   }

   @Override
   protected long CCCIIRCCRROOHRROOHRICOCRRIIHOO(float var1) {
      return (long)((float)this.durationMs * var1);
   }
}
