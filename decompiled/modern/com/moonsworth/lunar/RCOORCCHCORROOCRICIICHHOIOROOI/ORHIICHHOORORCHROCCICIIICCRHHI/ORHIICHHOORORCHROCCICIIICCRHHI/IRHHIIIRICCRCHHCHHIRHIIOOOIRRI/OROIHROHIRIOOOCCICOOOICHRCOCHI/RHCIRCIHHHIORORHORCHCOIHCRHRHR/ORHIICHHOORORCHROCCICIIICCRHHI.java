package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.renderpearl.backend.opengl.GlDevice;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL45;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({GlDevice.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @ModifyExpressionValue(
      method = {"<init>(Lcom/mojang/renderpearl/backend/opengl/GlBackend;Lcom/mojang/renderpearl/api/device/GpuDebugOptions;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/opengl/GlHeuristics;isNvidia()Z"
      )}
   )
   private boolean lunar$allowPersistentBufferStorageOnNvidia$v26_3(boolean var1) {
      return false;
   }

   @Override
   public void lunar$ensureBatchedBuffersFilled() {
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.ICRORHIHHCRHOHRCCIIORRCRCOOICC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL11::glGenTextures, true);
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.OICOICHOHHOOIOOHHICCOROOICICRC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL45::glCreateBuffers, true);
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.HCRHCOICIRCHCORROHRICHOCOIOORC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL45::glCreateFramebuffers, true);
   }
}
