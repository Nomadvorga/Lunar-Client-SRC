package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Display.BillboardConstraints;
import net.minecraft.world.entity.Display.ItemDisplay;
import net.minecraft.world.entity.Display.RenderState;
import net.minecraft.world.entity.Display.TransformationInterpolator;
import net.minecraft.world.entity.Display.ItemDisplay.ItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 16
)
@Mixin({ItemDisplay.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   extends Display
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Unique
   private com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$modelCache$v1_21_6;

   @Shadow
   public abstract ItemRenderState itemRenderState$v1_20_0();

   public int bridge$canTurbo() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         ItemRenderState var1 = this.itemRenderState$v1_20_0();
         if (var1 != null) {
            if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var1.itemStack()
            )) {
               return 6000;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && this.lunar$hasDynamicModel$v1_21_6(var1)) {
               return 6000;
            }
         }

         RenderState var2 = this.renderState$v1_20_0();
         if (var2 != null && var2.transformation() instanceof TransformationInterpolator) {
            return 1180;
         }
      }

      return ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this)
               .bridge$getBillboardConstraints()
            == BillboardConstraints.FIXED
         ? super.bridge$canTurbo()
         : 1180;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Unique
   private boolean lunar$hasDynamicModel$v1_21_6(ItemRenderState var1) {
      if (this.lunar$modelCache$v1_21_6 == null) {
         this.lunar$modelCache$v1_21_6 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      }

      return this.lunar$modelCache$v1_21_6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var1.itemStack(), var1.itemTransform(), this);
   }
}
