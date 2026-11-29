package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Generated;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
public final class IROORICIORORHHCIRCHOCRHIOOCHHR {
   public static final Codec<IHCOHCICCORIIRCIRIORIICICHOIRC> OIROCHIOCOIIOHRHCCRORIHOCIOHIC = RecordCodecBuilder.create(
      var0 -> var0.group(
               Codec.STRING.optionalFieldOf("emissive", null).forGetter(IHCOHCICCORIIRCIRIORIICICHOIRC::CHOHOHCRCIIHHOCRRRCIRRCCCIOCIH),
               Codec.BOOL.optionalFieldOf("emissiveAnimated", true).forGetter(IHCOHCICCORIIRCIRIORIICICHOIRC::RRROROOIHRIROOOCOHOIOOCHCIIOHO)
            )
            .apply(var0, IHCOHCICCORIIRCIRIORIICICHOIRC::new)
   );

   @Generated
   private IROORICIORORHHCIRCHOCRHIOOCHHR() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
