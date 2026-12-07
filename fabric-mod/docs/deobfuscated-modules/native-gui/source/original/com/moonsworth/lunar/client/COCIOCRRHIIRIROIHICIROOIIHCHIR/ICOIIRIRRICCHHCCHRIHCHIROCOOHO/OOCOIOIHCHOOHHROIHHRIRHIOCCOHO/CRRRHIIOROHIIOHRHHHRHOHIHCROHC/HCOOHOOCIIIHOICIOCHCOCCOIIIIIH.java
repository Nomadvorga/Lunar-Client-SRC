package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.List;
import java.util.function.Consumer;
import lombok.Generated;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<String> {
   private Consumer<String> OCCRRHIICCRHIRRRIRIOHRRCCRCHOI;
   protected final List<String> CCHCRHHOICRCIRRCCCHROHCOOHRRRI;

   public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      List<String> var2,
      List<String> var3
   ) {
      super(var1, Codec.STRING, var2);
      this.CCHCRHHOICRCIRRCCCHROHCOOHRRRI = var3;
   }

   public boolean HIHHHCIRHCOIOHOHIHROOICROROCCO(String var1) {
      boolean var2 = ((List)this.get()).add(var1);
      if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
         this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(var1);
      }

      return var2;
   }

   public boolean remove(String var1) {
      boolean var2 = ((List)this.get()).remove(var1);
      if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
         this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(var1);
      }

      return var2;
   }

   @Override
   public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new ROHRORIOICHORHHHCRCIIRRHCCCOIR(this, var1);
   }

   @Generated
   @Override
   public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(Consumer<String> var1) {
      this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI = var1;
   }
}
