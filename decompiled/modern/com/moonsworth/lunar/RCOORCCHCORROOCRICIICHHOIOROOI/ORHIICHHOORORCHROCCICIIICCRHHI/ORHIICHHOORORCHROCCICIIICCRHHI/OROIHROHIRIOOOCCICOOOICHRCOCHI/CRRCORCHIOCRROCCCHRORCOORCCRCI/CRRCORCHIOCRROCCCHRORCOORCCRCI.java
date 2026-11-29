package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.vulkan.VulkanGpuSampler;
import org.lwjgl.vulkan.VkSamplerCreateInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Pseudo
@Mixin({VulkanGpuSampler.class, com.mojang.renderpearl.backend.vulkan.VulkanGpuSampler.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @ModifyArg(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/vulkan/VK12;vkCreateSampler(Lorg/lwjgl/vulkan/VkDevice;Lorg/lwjgl/vulkan/VkSamplerCreateInfo;Lorg/lwjgl/vulkan/VkAllocationCallbacks;Ljava/nio/LongBuffer;)I"
      )},
      index = 1
   )
   private VkSamplerCreateInfo lunar$setTerrainMinLod$v26_2(VkSamplerCreateInfo var1) {
      float var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCRHOIOHORCRICCHOCRCICOIORCOCC;
      if (var2 > 0.0F) {
         var1.minLod(Math.min(var2, var1.maxLod()));
      }

      return var1;
   }
}
