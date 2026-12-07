package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.List;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI implements OHICCRROROHOORIOHHOIHIHHIRCOHC {
   @Override
   public HHHIHHHCCHIORIOORIHOICHOORCOOR IOOIHOOIOCOCCOHIHRCOIOOHICICHC() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "backgrounds/japan/splash.png");
   }

   @Override
   public HHHIHHHCCHIORIOORIHOICHOORCOOR CRCRHHOOCCCOHICIOIOHRCHIHOHCCR() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "backgrounds/japan/panorama");
   }

   @Override
   public String name() {
      return "japan";
   }

   @Override
   public List<String> additions() {
      return List.of("cherry-blossom");
   }
}
