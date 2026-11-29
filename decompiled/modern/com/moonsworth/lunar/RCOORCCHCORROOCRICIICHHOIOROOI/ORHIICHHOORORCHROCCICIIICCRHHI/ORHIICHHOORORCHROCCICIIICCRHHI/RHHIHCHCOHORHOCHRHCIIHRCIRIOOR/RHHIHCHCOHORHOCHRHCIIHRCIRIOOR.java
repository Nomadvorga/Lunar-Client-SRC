package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIICOCHROOOORCCICIOIOHIOCCROHR;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({Entity.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private EntityRenderState lunar$renderState;
   @Unique
   private int lunar$saveTick;

   @Override
   public void lunar$saveState(EntityRenderState var1) {
      this.lunar$renderState = var1;
      this.lunar$saveTick = CIICOCHROOOORCCICIOIOHIOCCROHR.COCRCOIIHRICCCCROIRICIHOCIOHRR;
   }

   @Override
   public boolean lunar$staleState() {
      return this.lunar$saveTick != CIICOCHROOOORCCICIOIOHIOCCROHR.COCRCOIIHRICCCCROIRICIHOCIOHRR;
   }

   @Override
   public EntityRenderState lunar$getLastRenderState() {
      return this.lunar$renderState;
   }
}
