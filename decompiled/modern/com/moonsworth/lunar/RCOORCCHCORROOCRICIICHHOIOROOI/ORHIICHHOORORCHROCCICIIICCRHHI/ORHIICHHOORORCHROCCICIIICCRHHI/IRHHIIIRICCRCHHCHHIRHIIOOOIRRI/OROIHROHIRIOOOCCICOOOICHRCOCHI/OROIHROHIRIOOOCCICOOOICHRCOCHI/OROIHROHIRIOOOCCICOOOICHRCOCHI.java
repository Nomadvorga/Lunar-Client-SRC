package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.device.GpuSurface.Configuration;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuSurface;
import com.mojang.renderpearl.backend.vulkan.VulkanQueue;
import com.mojang.renderpearl.backend.vulkan.VulkanUtils;
import com.mojang.renderpearl.frontend.FrontendGpuDevice;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.KHRSwapchain;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkPresentInfoKHR;
import org.lwjgl.vulkan.VkQueue;
import org.lwjgl.vulkan.VkSemaphoreCreateInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({VulkanGpuSurface.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   @Final
   public VulkanDevice device;
   @Shadow
   public long swapchain;
   @Shadow
   public int currentAcquireSemaphore;
   @Mutable
   @Shadow
   @Final
   public long[] acquireSemaphores;
   @Shadow
   public int currentImageIndex;
   @Final
   @Mutable
   @Shadow
   public VkQueue presentQueue;
   @Shadow
   public long[] presentSemaphores;
   @Shadow
   public boolean swapchainSuboptimal;
   @Shadow
   public boolean swapchainOutOfDate;
   @Unique
   private ExecutorService lunar$presentWorker;
   @Unique
   private Future<com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> lunar$acquiredImage;
   @Unique
   private com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$currentAcquire;
   @Unique
   private int lunar$presentIndex;
   @Unique
   private boolean lunar$awaitingReconfigure;
   @Unique
   private volatile int lunar$pendingPresentResult;

   @Inject(
      method = {"configure"},
      at = {@At("TAIL")}
   )
   private void lunar$resizeAcquireSemaphores(Configuration var1, CallbackInfo var2) {
      if (this.lunar$presentWorker == null && this.lunar$shouldEnable()) {
         this.lunar$enable();
      } else if (this.lunar$presentWorker != null && this.lunar$shouldDisable()) {
         this.lunar$disable();
      } else if (this.lunar$presentWorker != null) {
         this.lunar$increaseSemaphores();
      }

      this.lunar$awaitingReconfigure = false;
   }

   @Unique
   public boolean lunar$shouldEnable() {
      if (!com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HIHCIRIHRIRHCROOHRHIOHCHICOIOO()
         .CHIIRHCHIRCIOHHCHHOORICRROCIRR()) {
         return false;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().ROCCICOIOROCHIRHCCHOIRIIHOHOOI() == null
            ? false
            : (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
                  .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
                  .OIHCHROCORCRIOCCIICHHCIICCRHRO()
                  .get()
               && this.lunar$presentWorker == null;
      }
   }

   @Unique
   public boolean lunar$shouldDisable() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().ROCCICOIOROCHIRHCCHOIRIIHOHOOI() == null
         ? false
         : !(Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
               .OIHCHROCORCRIOCCIICHHCIICCRHRO()
               .get()
            && this.lunar$presentWorker != null;
   }

   @Override
   public com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$getNextImage() {
      if (this.lunar$presentWorker == null) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.VANILLA;
      } else if (this.lunar$acquiredImage == null) {
         this.lunar$acquiredImage = this.lunar$presentWorker.submit(this::lunar$createAcquireJob);
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WAITING;
      } else if (this.lunar$acquiredImage.isDone()) {
         try {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = this.lunar$acquiredImage
               .get();
            if (var1 == null) {
               this.lunar$acquiredImage = this.lunar$presentWorker.submit(this::lunar$createAcquireJob);
               return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WAITING;
            } else if (var1.RHORHIIHRCCHRRHCROIHHICICIHOOI()) {
               this.swapchainSuboptimal = true;
               this.swapchainOutOfDate = true;
               return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WAITING;
            } else {
               if (var1.CRCHRROCHIHHROHHROCHICOOHCOCRR()) {
                  this.swapchainSuboptimal = true;
               }

               this.lunar$currentAcquire = var1;
               this.currentImageIndex = var1.OOHIHIIHHHCOICCIRHROIHHRHHIIIR();
               this.currentAcquireSemaphore = var1.ICRROHRIHORIHIIOCOHHCIRIRRCIRH();
               this.lunar$acquiredImage = this.lunar$presentWorker.submit(this::lunar$createAcquireJob);
               return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.READY;
            }
         } catch (Throwable var2) {
            throw new RuntimeException("Acquire image job failed", var2);
         }
      } else {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WAITING;
      }
   }

   @Inject(
      method = {"present"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$threadedPresent(CallbackInfo var1) {
      if (this.lunar$presentWorker == null) {
         if (!this.lunar$awaitingReconfigure && this.lunar$shouldEnable()) {
            Minecraft.getInstance().windowSurfaceNeedsReconfiguring$v26_2 = true;
            this.lunar$awaitingReconfigure = true;
         }
      } else {
         if (!this.lunar$awaitingReconfigure && this.lunar$shouldDisable()) {
            Minecraft.getInstance().windowSurfaceNeedsReconfiguring$v26_2 = true;
            this.lunar$awaitingReconfigure = true;
         }

         var1.cancel();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = this.lunar$currentAcquire;
         this.lunar$presentWorker
            .submit(
               () -> {
                  MemoryStack var2x = MemoryStack.stackPush();

                  try {
                     VkPresentInfoKHR var3 = VkPresentInfoKHR.calloc(var2x)
                        .sType$Default()
                        .pWaitSemaphores(var2x.longs(this.presentSemaphores[var2.OOHIHIIHHHCOICCIRHROIHHRHHIIIR()]))
                        .swapchainCount(1)
                        .pSwapchains(var2x.longs(this.swapchain))
                        .pImageIndices(var2x.ints(var2.OOHIHIIHHHCOICCIRHROIHHRHHIIIR()));
                     int var4 = KHRSwapchain.vkQueuePresentKHR(this.presentQueue, var3);
                     if (var4 != 0) {
                        this.lunar$pendingPresentResult = var4;
                     }
                  } catch (Throwable var6) {
                     if (var2x != null) {
                        try {
                           var2x.close();
                        } catch (Throwable var5) {
                           var6.addSuppressed(var5);
                        }
                     }

                     throw var6;
                  }

                  if (var2x != null) {
                     var2x.close();
                  }
               }
            );
      }
   }

   @ModifyReturnValue(
      method = {"isSuboptimal"},
      at = {@At("RETURN")}
   )
   private boolean lunar$applyPendingPresentResult(boolean var1) {
      if (this.lunar$presentWorker == null) {
         return var1;
      } else {
         int var2 = this.lunar$pendingPresentResult;
         if (var2 != 0) {
            this.lunar$pendingPresentResult = 0;
            if (var2 == -1000001004) {
               this.swapchainSuboptimal = true;
               this.swapchainOutOfDate = true;
            } else if (var2 == 1000001003) {
               this.swapchainSuboptimal = true;
            }
         }

         return this.swapchainSuboptimal;
      }
   }

   @Inject(
      method = {"destroySwapchain"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/vulkan/KHRSwapchain;vkDestroySwapchainKHR(Lorg/lwjgl/vulkan/VkDevice;JLorg/lwjgl/vulkan/VkAllocationCallbacks;)V"
      )}
   )
   private void lunar$drainForDestroy(CallbackInfo var1) {
      if (this.lunar$presentWorker != null) {
         this.lunar$presentWorker.shutdown();
         ((VulkanQueue)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.device)
               .lunar$presentQueue())
            .waitIdle();
         this.lunar$acquiredImage = null;
         this.lunar$currentAcquire = null;
         this.lunar$presentIndex = 0;
         this.lunar$pendingPresentResult = 0;
         this.lunar$presentWorker = Executors.newSingleThreadExecutor();
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("RETURN")}
   )
   private void lunar$stopPresentThread(CallbackInfo var1) {
      if (this.lunar$presentWorker != null) {
         this.lunar$presentWorker.shutdown();
      }
   }

   @Unique
   private com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$createAcquireJob() {
      MemoryStack var1 = MemoryStack.stackPush();

      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13;
      label59: {
         label60: {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9;
            try {
               int var2 = this.lunar$presentIndex;
               long var3 = this.acquireSemaphores[var2];
               IntBuffer var5 = var1.callocInt(1);
               int var6 = KHRSwapchain.vkAcquireNextImageKHR(this.device.vkDevice(), this.swapchain, 5000000000L, var3, 0L, var5);
               if (var6 == 2) {
                  var13 = null;
                  break label59;
               }

               this.lunar$presentIndex = (this.lunar$presentIndex + 1) % this.acquireSemaphores.length;
               if (var6 == -1000001004) {
                  var13 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     0, 0, true, false
                  );
                  break label60;
               }

               int var7 = var5.get(0);
               boolean var8 = var6 == 1000001003;
               var9 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var2, var7, false, var8
               );
            } catch (Throwable var11) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var10) {
                     var11.addSuppressed(var10);
                  }
               }

               throw var11;
            }

            if (var1 != null) {
               var1.close();
            }

            return var9;
         }

         if (var1 != null) {
            var1.close();
         }

         return var13;
      }

      if (var1 != null) {
         var1.close();
      }

      return var13;
   }

   @Unique
   private void lunar$disable() {
      if (this.lunar$presentWorker != null) {
         this.lunar$presentWorker.shutdown();
         this.lunar$presentWorker = null;

         for (long var4 : this.acquireSemaphores) {
            VK10.vkDestroySemaphore(this.device.vkDevice(), var4, null);
         }

         this.acquireSemaphores = new long[2];
         MemoryStack var8 = MemoryStack.stackPush();

         try {
            VkSemaphoreCreateInfo var9 = VkSemaphoreCreateInfo.calloc(var8).sType$Default();
            LongBuffer var10 = var8.callocLong(1);

            for (int var11 = 0; var11 < 2; var11++) {
               VulkanUtils.crashIfFailure(this.device, VK10.vkCreateSemaphore(this.device.vkDevice(), var9, null, var10), "Failed to create acquire semaphore");
               this.acquireSemaphores[var11] = var10.get(0);
            }
         } catch (Throwable var7) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var6) {
                  var7.addSuppressed(var6);
               }
            }

            throw var7;
         }

         if (var8 != null) {
            var8.close();
         }

         this.presentQueue = ((VulkanDevice)((FrontendGpuDevice)RenderSystem.getDevice$v26_3()).backend).graphicsQueue.vkQueue;
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "Disabled threaded present", new Object[0]
         );
      }
   }

   @Unique
   private void lunar$enable() {
      if (this.lunar$presentWorker == null) {
         this.lunar$presentWorker = Executors.newSingleThreadExecutor();
         this.lunar$increaseSemaphores();
         this.presentQueue = ((VulkanQueue)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((FrontendGpuDevice)RenderSystem.getDevice$v26_3())
                  .backend)
               .lunar$presentQueue())
            .vkQueue;
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "Enabled threaded present", new Object[0]
         );
      }
   }

   @Unique
   private void lunar$increaseSemaphores() {
      for (long var4 : this.acquireSemaphores) {
         VK10.vkDestroySemaphore(this.device.vkDevice(), var4, null);
      }

      int var8 = 2 * this.presentSemaphores.length;
      this.acquireSemaphores = new long[var8];
      MemoryStack var9 = MemoryStack.stackPush();

      try {
         VkSemaphoreCreateInfo var10 = VkSemaphoreCreateInfo.calloc(var9).sType$Default();
         LongBuffer var11 = var9.callocLong(1);

         for (int var5 = 0; var5 < var8; var5++) {
            VulkanUtils.crashIfFailure(this.device, VK10.vkCreateSemaphore(this.device.vkDevice(), var10, null, var11), "Failed to create acquire semaphore");
            this.acquireSemaphores[var5] = var11.get(0);
         }
      } catch (Throwable var7) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var9 != null) {
         var9.close();
      }

      this.currentAcquireSemaphore = 0;
      this.lunar$presentIndex = 0;
   }
}
