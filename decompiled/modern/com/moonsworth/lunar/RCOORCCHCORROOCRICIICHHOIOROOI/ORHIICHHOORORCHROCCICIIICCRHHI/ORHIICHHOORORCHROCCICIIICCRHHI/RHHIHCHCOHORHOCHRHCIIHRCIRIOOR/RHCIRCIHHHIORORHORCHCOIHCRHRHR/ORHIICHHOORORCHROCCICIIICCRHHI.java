package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.math.Transformation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Display.BillboardConstraints;
import net.minecraft.world.entity.Display.RenderState;
import net.minecraft.world.entity.Display.TransformationInterpolator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 16
)
@Mixin({Display.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract BillboardConstraints getBillboardConstraints();

   @Shadow
   public abstract RenderState renderState$v1_20_0();

   @Shadow
   public abstract Transformation transformation$v1_19_4(float var1);

   public boolean lunar$supportsTurbo() {
      return true;
   }

   public int bridge$canTurbo() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         RenderState var1 = this.renderState$v1_20_0();
         if (var1 != null && var1.transformation() instanceof TransformationInterpolator) {
            return 1180;
         }
      } else if (!this.transformation$v1_19_4(
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getTimer().RHHORCCIOCOIIIHRIIHHOIROHRHCII()
         )
         .equals(Transformation.IDENTITY)) {
         return 1180;
      }

      return this.getBillboardConstraints() != BillboardConstraints.FIXED ? 1180 : super.bridge$canTurbo();
   }
}
