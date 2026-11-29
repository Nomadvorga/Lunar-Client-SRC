package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.renderpearl.api.device.GpuDevice;
import java.util.List;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({StagedVertexBuffer.class})
public interface RORHIICOCCORRHOOCIHRHRCOCRHHOR {
   @Invoker("finishLastVertexBuilder")
   void bridge$finishLastVertexBuilder();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Invoker("uploadDrawsToBuffers$v26_2")
   void bridge$uploadDrawsToBuffers$v26_2(GpuDevice_v26_1 var1, List<Draw> var2, GpuBuffer var3, @Nullable GpuBuffer var4, int var5, int var6);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Invoker("uploadDrawsToBuffers$v26_3")
   void bridge$uploadDrawsToBuffers$v26_3(
      GpuDevice var1,
      List<Draw> var2,
      com.mojang.renderpearl.api.buffers.GpuBuffer var3,
      @Nullable com.mojang.renderpearl.api.buffers.GpuBuffer var4,
      int var5,
      int var6
   );
}
