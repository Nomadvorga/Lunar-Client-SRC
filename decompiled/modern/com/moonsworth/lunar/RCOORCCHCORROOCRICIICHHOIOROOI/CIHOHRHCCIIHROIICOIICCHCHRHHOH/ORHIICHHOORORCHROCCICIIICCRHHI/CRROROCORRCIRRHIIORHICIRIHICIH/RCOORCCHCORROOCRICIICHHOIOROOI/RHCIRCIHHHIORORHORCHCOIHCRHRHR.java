package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({LevelExtractor.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public Minecraft minecraft;
   @Unique
   public Frustum lunar$cullingFrustum;
   @Unique
   public float lunar$partialTicks;

   @Shadow
   protected abstract boolean shouldShowEntityOutlines$v26_2(Camera var1);

   @Shadow
   private static boolean shouldShowEntityOutlines$v26_3(Camera var0, PlayerRenderState var1) {
      throw new UnsupportedOperationException("Implemented via mixin");
   }

   @Inject(
      method = {"onResourceManagerReload"},
      at = {@At("HEAD")}
   )
   private void impl$onResourceManagerReload(CallbackInfo var1) {
      ORHIICHHOORORCHROCCICIIICCRHHI var2 = (ORHIICHHOORORCHROCCICIIICCRHHI)this.minecraft.gameRenderer;
      var2.bridge$setRenderTargetsWidth(this.minecraft.getWindow().getWidth());
      var2.bridge$setRenderTargetsHeight(this.minecraft.getWindow().getHeight());
   }

   public boolean bridge$isVisible(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      return this.lunar$cullingFrustum.isVisible((AABB)var1);
   }

   public boolean bridge$isBlockVisible(int var1, int var2, int var3) {
      int var4 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.lunar$cullingFrustum)
         .bridge$cubeInFrustum$v1_21_2((double)var1, (double)var2, (double)var3, (double)var1 + 1.0, (double)var2 + 1.0, (double)var3 + 1.0);
      return var4 == -2 || var4 == -1;
   }

   public float bridge$getPartialTicks() {
      return this.lunar$partialTicks;
   }

   @WrapOperation(
      method = {"extract"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getCullFrustum$v26_1()Lnet/minecraft/client/renderer/culling/Frustum;"
      )}
   )
   private Frustum lunar$captureCullFrustum$v26_2(Camera var1, Operation<Frustum> var2) {
      return this.lunar$cullingFrustum = (Frustum)var2.call(new Object[]{var1});
   }

   @Inject(
      method = {"extractVisibleBlockEntities"},
      at = {@At("HEAD")}
   )
   private void apollo$capturePartialTicks$v26_1(Camera var1, float var2, LevelRenderState var3, CallbackInfo var4) {
      this.lunar$partialTicks = var2;
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"extract"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/extract/LevelExtractor;extractVisibleEntities(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;Lnet/minecraft/client/DeltaTracker;Lnet/minecraft/client/renderer/state/level/LevelRenderState;)V"
      )}
   )
   private void lunar$triggerGlowingEvents$26_2(LevelExtractor var1, Camera var2, Frustum var3, DeltaTracker var4, LevelRenderState var5, Operation<Void> var6) {
      boolean var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? shouldShowEntityOutlines$v26_3(var2, var5.playerRenderState$v26_3)
         : this.shouldShowEntityOutlines$v26_2(var2);
      if (var7) {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = (CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH.class, CIHOHRHCCIIHROIICOIICCHCHRHHOH::new);
      }

      var6.call(new Object[]{var1, var2, var3, var4, var5});
      if (!var7) {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = null;
      } else {
         if (CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO != null) {
            CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO.RHHRRRRIRCRCHHRCRHHCIHIRIHOIRH();
         }
      }
   }
}
