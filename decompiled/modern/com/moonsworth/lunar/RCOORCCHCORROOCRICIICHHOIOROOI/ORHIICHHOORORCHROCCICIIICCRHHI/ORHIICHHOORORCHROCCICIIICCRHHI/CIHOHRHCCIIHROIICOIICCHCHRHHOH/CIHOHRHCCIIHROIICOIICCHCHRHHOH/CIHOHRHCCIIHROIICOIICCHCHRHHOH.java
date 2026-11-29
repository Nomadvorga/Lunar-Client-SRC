package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.CamelModel_v1_19_3;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.animal.camel.Camel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15,
   max = 25
)
@Mixin({CamelModel_v1_19_3.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Final
   @Shadow
   public ModelPart head;

   @Inject(
      method = {"setupAnim(Lnet/minecraft/world/entity/animal/camel/Camel;FFFFF)V"},
      at = {@At("TAIL")}
   )
   private void lunar$hideOwnCamelHead(Camel var1, float var2, float var3, float var4, float var5, float var6, CallbackInfo var7) {
      boolean var8 = Minecraft.getInstance().player != null
         && var1 == Minecraft.getInstance().player.getVehicle()
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .HOOROIOCOHCOHIICOCOCCROOHHRHRO();
      this.head.visible = !var8;
   }
}
