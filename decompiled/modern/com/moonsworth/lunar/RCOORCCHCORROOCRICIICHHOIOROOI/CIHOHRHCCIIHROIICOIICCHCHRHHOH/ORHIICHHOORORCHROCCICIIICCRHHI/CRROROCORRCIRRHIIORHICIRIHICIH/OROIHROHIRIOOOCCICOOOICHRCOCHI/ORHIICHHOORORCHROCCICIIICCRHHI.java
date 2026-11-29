package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer_v1_17_0;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8,
   max = 32
)
@Mixin({BlockEntityRenderer_v1_17_0.class})
public interface ORHIICHHOORORCHROCCICIIICCRHHI<T extends BlockEntity>
   extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   int getViewDistance();

   @Shadow
   boolean shouldRender(BlockEntity var1, Vec3 var2);

   @Shadow
   boolean shouldRenderOffScreen$v1_17_0(T var1);

   @Shadow
   boolean shouldRenderOffScreen$v1_21_6();

   default boolean bridge$shouldRenderOffScreen(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29 ? this.shouldRenderOffScreen$v1_17_0((T)var1) : this.shouldRenderOffScreen$v1_21_6();
   }

   default int bridge$getViewDistance() {
      return this.getViewDistance();
   }

   default boolean bridge$shouldRender(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      COIIHHICRRRHRRCHHOIIORHHICIOOO var2
   ) {
      return this.shouldRender((BlockEntity)var1, (Vec3)var2);
   }
}
