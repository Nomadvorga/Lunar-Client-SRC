package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Display.BillboardConstraints;
import net.minecraft.world.entity.Display.RenderState;
import net.minecraft.world.entity.Display.TextDisplay;
import net.minecraft.world.entity.Display.TransformationInterpolator;
import net.minecraft.world.entity.Display.TextDisplay.TextRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 16
)
@Mixin({TextDisplay.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH
   extends Display
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract TextRenderState textRenderState$v1_20_0();

   public int bridge$canTurbo() {
      if (((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this)
            .bridge$getBillboardConstraints()
         != BillboardConstraints.FIXED) {
         return 2360;
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            TextRenderState var1 = this.textRenderState$v1_20_0();
            if (var1 != null
               && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1.text()
               )) {
               return 12000;
            }

            RenderState var2 = this.renderState$v1_20_0();
            if (var2 != null && var2.transformation() instanceof TransformationInterpolator) {
               return 1180;
            }
         }

         return super.bridge$canTurbo();
      }
   }
}
