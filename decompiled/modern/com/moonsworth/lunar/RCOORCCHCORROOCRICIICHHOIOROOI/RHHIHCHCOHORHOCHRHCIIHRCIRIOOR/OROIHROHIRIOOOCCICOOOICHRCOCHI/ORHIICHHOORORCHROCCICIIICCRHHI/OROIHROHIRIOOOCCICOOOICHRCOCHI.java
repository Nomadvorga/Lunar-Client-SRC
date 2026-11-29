package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.renderpearl.frontend.FrontendCommandEncoder;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import java.util.function.Consumer;

public interface OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   static OROIHROHIRIOOOCCICOOOICHRCOCHI RRCCOICCOCOHHIRIIIIHRRRHCIORCO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return (OROIHROHIRIOOOCCICOOOICHRCOCHI)((FrontendCommandEncoder)RenderSystem.getDevice$v26_3().createCommandEncoder()).backend;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? (OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderSystem.getDevice$v26_1().createCommandEncoder().backend
            : (OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderSystem.getDevice$v1_21_5().createCommandEncoder();
      }
   }

   void lunar$invalidatePipelineState();

   void lunar$copyTextureToBuffer(GpuTexture var1, Consumer<ByteBuffer> var2, int var3, int var4, int var5, int var6, int var7);
}
