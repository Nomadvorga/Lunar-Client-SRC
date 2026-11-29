package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanPhysicalDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanQueue;
import it.unimi.dsi.fastutil.ints.IntIntPair;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({VulkanDevice.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   @Final
   public VulkanQueue graphicsQueue;
   @Unique
   private VulkanQueue lunar$presentQueue;

   @Inject(
      method = {"<init>(Lcom/mojang/renderpearl/backend/vulkan/VulkanInstance;Lcom/mojang/renderpearl/backend/vulkan/VulkanPhysicalDevice;Lcom/mojang/renderpearl/backend/vulkan/init/FeatureSet;Lorg/lwjgl/vulkan/VkDevice;JLcom/mojang/renderpearl/backend/vulkan/checkpoints/CheckpointExtension;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$createPresentQueue(CallbackInfo var1, @Local(argsOnly = true) VulkanPhysicalDevice var2) {
      IntIntPair var3 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI)var2)
         .lunar$presentQueueFamilyAndIndex();
      if (var3 != null) {
         this.lunar$presentQueue = new VulkanQueue((VulkanDevice)this, var3.leftInt(), var3.rightInt());
         com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HIHCIRIHRIRHCROOHRHIOHCHICOIOO()
            .ROHIORHHOICIOCCRIIHICRIHOROCOH(true);
      } else {
         this.lunar$presentQueue = this.graphicsQueue;
         com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HIHCIRIHRIRHCROOHRHIOHCHICOIOO()
            .ROHIORHHOICIOCCRIIHICRIHOROCOH(false);
      }
   }

   public VulkanQueue lunar$presentQueue() {
      return this.lunar$presentQueue;
   }
}
