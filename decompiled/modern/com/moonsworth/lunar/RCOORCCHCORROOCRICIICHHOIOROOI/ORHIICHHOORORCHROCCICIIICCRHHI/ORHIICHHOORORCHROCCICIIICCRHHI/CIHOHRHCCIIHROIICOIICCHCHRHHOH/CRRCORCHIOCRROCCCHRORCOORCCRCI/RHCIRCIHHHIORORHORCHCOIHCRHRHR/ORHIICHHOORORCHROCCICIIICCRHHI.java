package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.block.FluidRenderer;
import net.minecraft.client.renderer.block.FluidStateModelSet;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({FluidRenderer.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @WrapOperation(
      method = {"tesselate"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/block/FluidStateModelSet;get(Lnet/minecraft/world/level/material/FluidState;)Lnet/minecraft/client/renderer/block/FluidModel;"
      )}
   )
   private FluidModel lunar$changeLavaToWaterTexture$26_1(FluidStateModelSet var1, FluidState var2, Operation<FluidModel> var3) {
      Fluid var4 = var2.getType();
      if (var4 != Fluids.LAVA && var4 != Fluids.FLOWING_LAVA) {
         return (FluidModel)var3.call(new Object[]{var1, var2});
      } else {
         OCHHHRRCORHOOIICIROCOCIORICCOH var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HIRHCCRCHOORCORIHHROORRRIROHCC()
            .IIRIIIOHIIORHOCICRIIOIOIRRIHHH();
         return var5.IRCRIICHCOOROOORIHRCCRHRROIHCC()
            ? (FluidModel)var3.call(new Object[]{var1, Fluids.WATER.getFlowing(var2.getAmount(), (Boolean)var2.getValue(FlowingFluid.FALLING))})
            : (FluidModel)var3.call(new Object[]{var1, var2});
      }
   }
}
