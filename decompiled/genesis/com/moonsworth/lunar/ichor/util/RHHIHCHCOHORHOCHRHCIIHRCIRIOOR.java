package com.moonsworth.lunar.ichor.util;

import java.util.Optional;
import java.util.concurrent.TimeUnit;
import org.cadixdev.bombe.analysis.InheritanceProvider;

public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements InheritanceProvider {
   private final InheritanceProvider OROCCRIROOHIOOOOCRRORHIHCICIOO;
   private final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI<String, Optional<InheritanceProvider.ClassInfo>> CORIIORIHHHCOHRROORHHRROIRIHHC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIOOIRIHHRICCCIOCCORIHCOIHIRIC()
      .OROIHROHIRIOOOCCICOOOICHRCOCHI(5L, TimeUnit.MINUTES)
      .OOHRICCOIORCHHOHHICIRHHRROORCH();

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(InheritanceProvider var1) {
      this.OROCCRIROOHIOOOOCRRORHIHCICIOO = var1;
   }

   @Override
   public Optional<InheritanceProvider.ClassInfo> provide(String var1) {
      Optional var2 = this.CORIIORIHHHCOHRROORHHRROIRIHHC.getIfPresent(var1);
      if (var2 == null) {
         var2 = this.OROCCRIROOHIOOOOCRRORHIHCICIOO.provide(var1);
         this.CORIIORIHHHCOHRROORHHRROIRIHHC.put(var1, var2);
      }

      return var2;
   }

   @Override
   public Optional<InheritanceProvider.ClassInfo> provide(String var1, Object var2) {
      Optional var3 = this.CORIIORIHHHCOHRROORHHRROIRIHHC.getIfPresent(var1);
      if (var3 == null) {
         var3 = this.OROCCRIROOHIOOOOCRRORHIHCICIOO.provide(var1, var2);
         this.CORIIORIHHHCOHRROORHHRROIRIHHC.put(var1, var3);
      }

      return var3;
   }
}
