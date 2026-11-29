package com.moonsworth.lunar.modern.optifine.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection.RebuildTask;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.optifine.BlockPosM;
import net.optifine.override.ChunkCacheOF;
import net.optifine.render.RenderEnv;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 23
)
@Mixin({RebuildTask.class})
public class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   @Shadow
   @Final
   public RenderSection this$1;
   @Unique
   private final MutableBlockPos lunar$pos = new MutableBlockPos();

   @WrapOperation(
      method = {"compile$v1_16_5", "compile$v1_19_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/optifine/render/RenderEnv;isOverlaysRendered()Z"
      )}
   )
   private boolean lunar$onRebuildBlock(RenderEnv var1, Operation<Boolean> var2, @Local BlockState var3, @Local BlockPosM var4, @Local ChunkCacheOF var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CHCRRRHICORRHCHROCHIOHRROIRCRR.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOOCRIRRHIICCRRHRCORHCIRRCHHOI();
      if (var6.isEnabled()) {
         this.lunar$pos.set(var4.mx, var4.my, var4.mz);
         BlockPos var7 = this.lunar$pos.offset(Direction.UP.normal);
         boolean var8;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 7) {
            var8 = Block.shouldRenderFace$v1_17_1(var3, var5, this.lunar$pos, Direction.UP, var7);
         } else {
            var8 = Block.shouldRenderFace$v1_16_5(var3, var5, this.lunar$pos, Direction.UP);
         }

         if (var8
            && var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)this.lunar$pos,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3,
               var5
            )) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.this$1)
               .bridge$lightOverlayTracker();
            var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)this.this$1.origin,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var7,
               var5.getBrightness(LightLayer.BLOCK, var7),
               var5.getBrightness(LightLayer.SKY, var7)
            );
         }
      }

      return (Boolean)var2.call(new Object[]{var1});
   }

   @Inject(
      method = {"compile$v1_16_5", "compile$v1_19_0"},
      at = {@At("HEAD")}
   )
   private void lunar$onRebuildPre(CallbackInfoReturnable var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CHCRRRHICORRHCHROCHIOHRROIRCRR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOOCRIRRHIICCRRHRCORHCIRRCHHOI();
      if (var2.isEnabled()) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.this$1)
            .bridge$lightOverlayTracker()
            .reset();
      } else {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.this$1)
            .bridge$lightOverlayTracker()
            .clear();
      }
   }

   @Inject(
      method = {"compile$v1_16_5", "compile$v1_19_0"},
      at = {@At("RETURN")}
   )
   private void lunar$onRebuildPost(CallbackInfoReturnable var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IOOCRIRRHIICCRRHRCORHCIRRCHHOI()
         .RHROCRIRICCORHOOORCIROIHOORHCO(true);
   }
}
