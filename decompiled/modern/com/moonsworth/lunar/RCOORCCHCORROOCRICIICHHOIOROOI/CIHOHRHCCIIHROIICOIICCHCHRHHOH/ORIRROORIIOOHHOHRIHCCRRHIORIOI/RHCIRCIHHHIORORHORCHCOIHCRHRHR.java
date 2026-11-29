package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.world.TickRateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 20
)
@Mixin({TickRateManager.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract boolean isFrozen();

   public boolean bridge$isFrozen() {
      return this.isFrozen();
   }
}
