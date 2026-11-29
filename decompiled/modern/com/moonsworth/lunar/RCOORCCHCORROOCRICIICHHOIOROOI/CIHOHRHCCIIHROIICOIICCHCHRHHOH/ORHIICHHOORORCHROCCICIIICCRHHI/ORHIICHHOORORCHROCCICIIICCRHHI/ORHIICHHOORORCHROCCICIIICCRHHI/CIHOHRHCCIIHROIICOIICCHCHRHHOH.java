package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.gui.render.TextureSetup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({TextureSetup.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements ORHIICHHOORORCHROCCICIIICCRHHI {
   @Unique
   private int lunar$sortKey;
   @Unique
   private boolean lunar$sortKeyComputed;

   @Override
   public int lunar$sortKey() {
      if (!this.lunar$sortKeyComputed) {
         this.lunar$sortKey = ((TextureSetup)this).getSortKey();
         this.lunar$sortKeyComputed = true;
      }

      return this.lunar$sortKey;
   }
}
