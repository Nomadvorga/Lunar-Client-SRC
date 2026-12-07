package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.List;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC implements OHICCRROROHOORIOHHOIHIHHIRCOHC {
   @Override
   public HHHIHHHCCHIORIOORIHOICHOORCOOR IOOIHOOIOCOCCOHIHRCOIOOHICICHC() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "backgrounds/christmas/splash.png");
   }

   @Override
   public HHHIHHHCCHIORIOORIHOICHOORCOOR CRCRHHOOCCCOHICIOIOHRCHIHOHCCR() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "backgrounds/christmas/panorama");
   }

   @Override
   public String name() {
      return "christmas";
   }

   @Override
   public List<String> additions() {
      return List.of("santaHat", "snow", "radio");
   }
}
