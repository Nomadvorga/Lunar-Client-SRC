package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.List;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO implements OHICCRROROHOORIOHHOIHIHHIRCOHC {
   @Override
   public HHHIHHHCCHIORIOORIHOICHOORCOOR IOOIHOOIOCOCCOHIHRCOIOOHICICHC() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "backgrounds/new_year/splash.png");
   }

   @Override
   public HHHIHHHCCHIORIOORIHOICHOORCOOR CRCRHHOOCCCOHICIOIOHRCHIHOHCCR() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "backgrounds/new_year/panorama");
   }

   @Override
   public String name() {
      return "new_year";
   }

   @Override
   public List<String> additions() {
      return List.of("fireworks", "countdown");
   }
}
