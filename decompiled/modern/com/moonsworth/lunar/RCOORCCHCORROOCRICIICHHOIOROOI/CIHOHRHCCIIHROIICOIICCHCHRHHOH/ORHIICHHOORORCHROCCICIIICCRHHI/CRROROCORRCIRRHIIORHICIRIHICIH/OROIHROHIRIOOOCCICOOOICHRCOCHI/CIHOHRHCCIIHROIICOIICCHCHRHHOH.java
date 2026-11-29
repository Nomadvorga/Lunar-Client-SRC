package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer_v1_21_9;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({BlockEntityRenderer_v1_21_9.class})
public interface CIHOHRHCCIIHROIICOIICCHCHRHHOH<T extends BlockEntity, S extends BlockEntityRenderState>
   extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   int getViewDistance();

   @Shadow
   boolean shouldRenderOffScreen();

   @Shadow
   boolean shouldRender(T var1, Vec3 var2);

   default boolean bridge$shouldRenderOffScreen(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      return this.shouldRenderOffScreen();
   }

   default int bridge$getViewDistance() {
      return this.getViewDistance();
   }

   default boolean bridge$shouldRender(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      COIIHHICRRRHRRCHHOIIORHHICIOOO var2
   ) {
      return this.shouldRender((T)var1, (Vec3)var2);
   }
}
