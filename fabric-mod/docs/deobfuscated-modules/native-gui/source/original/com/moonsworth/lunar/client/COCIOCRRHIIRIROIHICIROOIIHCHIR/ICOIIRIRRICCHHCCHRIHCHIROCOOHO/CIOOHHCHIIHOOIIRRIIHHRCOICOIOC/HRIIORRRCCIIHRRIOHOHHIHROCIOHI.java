package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
   private final float exponent;

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(long var1) {
      this(var1, 2.0F);
   }

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(long var1, float var3) {
      super(var1);
      this.exponent = var3;
   }

   @Override
   public float RCCRRHCRCCORHRRORCRCROHOHCOOIO() {
      float var1 = super.RCCRRHCRCCORHRRORCRCROHOHCOOIO();
      return (float)Math.pow(var1, this.exponent);
   }
}
