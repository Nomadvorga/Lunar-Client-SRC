package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.renderpearl.api.commands.RenderPassDescriptor;
import com.mojang.renderpearl.api.commands.RenderPassDescriptor.Attachment;
import com.mojang.renderpearl.backend.api.RenderPassBackend;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuTextureView;
import java.util.Optional;
import java.util.OptionalDouble;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.KHRDynamicRendering;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkRenderingInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({VulkanCommandEncoder.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Unique
   private boolean lunar$hasDeferredRenderPassEnd;
   @Unique
   private boolean lunar$deferCurrentRenderPassEnd;
   @Unique
   private boolean lunar$skipBeginForCoalescedPass;
   @Unique
   private boolean lunar$currentPassCanBeDeferred;
   @Unique
   private long lunar$deferredColorView;
   @Unique
   private long lunar$deferredDepthView;
   @Unique
   private int lunar$deferredX;
   @Unique
   private int lunar$deferredY;
   @Unique
   private int lunar$deferredWidth;
   @Unique
   private int lunar$deferredHeight;

   @Shadow
   protected abstract VkCommandBuffer commandBuffer();

   @Shadow
   protected abstract void memoryBarrier(MemoryStack var1);

   @Inject(
      method = {"createRenderPass"},
      at = {@At("HEAD")}
   )
   private void lunar$preCreateRenderPass(RenderPassDescriptor var1, CallbackInfoReturnable<RenderPassBackend> var2) {
      this.lunar$skipBeginForCoalescedPass = false;
      if (!com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VULKAN_RENDER_PASS_COALESCING
         .isEnabled()) {
         this.lunar$currentPassCanBeDeferred = false;
         this.lunar$flushDeferredRenderPass();
      } else {
         int var3 = 0;
         long var4 = 0L;
         boolean var6 = false;

         for (Attachment var8 : var1.colorAttachments) {
            if (var8 != null && var8.textureView() != null) {
               var3++;
               if (var4 == 0L) {
                  var4 = ((VulkanGpuTextureView)var8.textureView()).vkImageView();
               }

               var6 |= ((Optional)var8.clearValue()).isPresent();
            }
         }

         Attachment var17 = var1.depthAttachment;
         long var18 = 0L;
         if (var17 != null && var17.textureView() != null) {
            var18 = ((VulkanGpuTextureView)var17.textureView()).vkImageView();
            var6 |= ((OptionalDouble)var17.clearValue()).isPresent();
         }

         boolean var10 = var1.renderArea != null;
         int var11 = var10 ? var1.renderArea.x() : 0;
         int var12 = var10 ? var1.renderArea.y() : 0;
         int var13 = var10 ? var1.renderArea.width() : 0;
         int var14 = var10 ? var1.renderArea.height() : 0;
         boolean var15 = var3 == 1 && var10;
         boolean var16 = this.lunar$hasDeferredRenderPassEnd
            && var15
            && !var6
            && var4 == this.lunar$deferredColorView
            && var18 == this.lunar$deferredDepthView
            && var11 == this.lunar$deferredX
            && var12 == this.lunar$deferredY
            && var13 == this.lunar$deferredWidth
            && var14 == this.lunar$deferredHeight;
         if (var16) {
            this.lunar$hasDeferredRenderPassEnd = false;
            this.lunar$skipBeginForCoalescedPass = true;
         } else {
            this.lunar$flushDeferredRenderPass();
         }

         this.lunar$currentPassCanBeDeferred = var15;
         this.lunar$deferredColorView = var4;
         this.lunar$deferredDepthView = var18;
         this.lunar$deferredX = var11;
         this.lunar$deferredY = var12;
         this.lunar$deferredWidth = var13;
         this.lunar$deferredHeight = var14;
      }
   }

   @WrapWithCondition(
      method = {"createRenderPass"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/vulkan/KHRDynamicRendering;vkCmdBeginRenderingKHR(Lorg/lwjgl/vulkan/VkCommandBuffer;Lorg/lwjgl/vulkan/VkRenderingInfo;)V"
      )}
   )
   private boolean lunar$maybeBeginRendering(VkCommandBuffer var1, VkRenderingInfo var2) {
      if (this.lunar$skipBeginForCoalescedPass) {
         this.lunar$skipBeginForCoalescedPass = false;
         return false;
      } else {
         return true;
      }
   }

   @Inject(
      method = {"submitRenderPass"},
      at = {@At("HEAD")}
   )
   private void lunar$preSubmitRenderPass(CallbackInfo var1) {
      this.lunar$deferCurrentRenderPassEnd = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VULKAN_RENDER_PASS_COALESCING
            .isEnabled()
         && this.lunar$currentPassCanBeDeferred;
   }

   @WrapWithCondition(
      method = {"submitRenderPass"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/vulkan/KHRDynamicRendering;vkCmdEndRenderingKHR(Lorg/lwjgl/vulkan/VkCommandBuffer;)V"
      )}
   )
   private boolean lunar$maybeEndRendering(VkCommandBuffer var1) {
      return !this.lunar$deferCurrentRenderPassEnd;
   }

   @WrapWithCondition(
      method = {"submitRenderPass"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/vulkan/VulkanCommandEncoder;memoryBarrier(Lorg/lwjgl/system/MemoryStack;)V"
      )}
   )
   private boolean lunar$maybeBarrier(VulkanCommandEncoder var1, MemoryStack var2) {
      return !this.lunar$deferCurrentRenderPassEnd;
   }

   @Inject(
      method = {"submitRenderPass"},
      at = {@At("RETURN")}
   )
   private void lunar$postSubmitRenderPass(CallbackInfo var1) {
      if (this.lunar$deferCurrentRenderPassEnd) {
         this.lunar$hasDeferredRenderPassEnd = true;
         this.lunar$deferCurrentRenderPassEnd = false;
      }
   }

   @Inject(
      method = {"commandBuffer"},
      at = {@At("HEAD")}
   )
   private void lunar$flushBeforeCommand(CallbackInfoReturnable<VkCommandBuffer> var1) {
      if (this.lunar$hasDeferredRenderPassEnd) {
         this.lunar$flushDeferredRenderPass();
      }
   }

   @Inject(
      method = {"allocateAndBeginTransientCommandBuffer"},
      at = {@At("HEAD")}
   )
   private void lunar$flushBeforeTransient(CallbackInfoReturnable<VkCommandBuffer> var1) {
      if (this.lunar$hasDeferredRenderPassEnd) {
         this.lunar$flushDeferredRenderPass();
      }
   }

   @Inject(
      method = {"submit"},
      at = {@At("HEAD")}
   )
   private void lunar$flushBeforeSubmit(CallbackInfo var1) {
      this.lunar$flushDeferredRenderPass();
   }

   @Inject(
      method = {"endCommandBuffer"},
      at = {@At("HEAD")}
   )
   private void lunar$flushBeforeEndCommandBuffer(CallbackInfo var1) {
      this.lunar$flushDeferredRenderPass();
   }

   @Unique
   private void lunar$flushDeferredRenderPass() {
      if (this.lunar$hasDeferredRenderPassEnd) {
         this.lunar$hasDeferredRenderPassEnd = false;
         KHRDynamicRendering.vkCmdEndRenderingKHR(this.commandBuffer());
         MemoryStack var1 = MemoryStack.stackPush();

         try {
            this.memoryBarrier(var1);
         } catch (Throwable var5) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var4) {
                  var5.addSuppressed(var4);
               }
            }

            throw var5;
         }

         if (var1 != null) {
            var1.close();
         }
      }
   }
}
