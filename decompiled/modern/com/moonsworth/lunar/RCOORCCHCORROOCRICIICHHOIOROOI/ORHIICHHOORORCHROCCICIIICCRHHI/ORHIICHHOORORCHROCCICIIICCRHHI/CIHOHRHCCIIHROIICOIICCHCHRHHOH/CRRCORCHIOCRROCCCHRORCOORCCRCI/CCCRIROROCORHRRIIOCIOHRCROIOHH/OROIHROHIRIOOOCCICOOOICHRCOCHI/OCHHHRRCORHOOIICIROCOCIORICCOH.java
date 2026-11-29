package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.world.entity.Display.TextDisplay;
import net.minecraft.world.entity.Display.TextDisplay.TextRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({TextRenderState.class})
public class OCHHHRRCORHOOIICIROCOCIORICCOH
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Unique
   private TextDisplay lunar$entity;
   @Unique
   private Object[] lunar$values;

   @Override
   public void lunar$setEntity(TextDisplay var1) {
      this.lunar$entity = var1;
   }

   @Override
   public TextDisplay lunar$getEntity() {
      return this.lunar$entity;
   }

   @Override
   public void lunar$setValues(Object[] var1) {
      this.lunar$values = var1;
   }

   @Override
   public Object[] lunar$getValues() {
      return this.lunar$values;
   }
}
