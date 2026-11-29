package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.common.collect.MapMaker;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.backend.opengl.DirectStateAccess;
import com.mojang.renderpearl.backend.opengl.GlCommandEncoder;
import com.mojang.renderpearl.backend.opengl.GlStateManager;
import com.mojang.renderpearl.backend.opengl.Uniform;
import com.moonsworth.lunar.client.util.CICIRIHIHICHRCICCCHORCIHCORROO;
import java.util.Map;
import org.lwjgl.opengl.GL32;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.system.MemoryUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({GlCommandEncoder.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public long currentSubmitIndex;
   @Final
   @Shadow
   public long[] fences;
   @Unique
   private Boolean lunar$unroll;
   @Unique
   private Map<Uniform, GpuBuffer> lunar$texelBufferAttachments$v26_3;

   @Shadow
   public abstract int currentSubmitSlot();

   @WrapOperation(
      method = {"setupDraw"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/opengl/GL33C;glTexBuffer(III)V"
      )}
   )
   private void lunar$cacheTexelBufferAttachment$v26_3(
      int var1, int var2, int var3, Operation<Void> var4, @Local(ordinal = 0) Uniform var5, @Local GpuBufferSlice var6
   ) {
      if (!com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.BUFFER_STATE_REUSE
         .isEnabled()) {
         if (this.lunar$texelBufferAttachments$v26_3 != null) {
            this.lunar$texelBufferAttachments$v26_3.clear();
            this.lunar$texelBufferAttachments$v26_3 = null;
         }

         var4.call(new Object[]{var1, var2, var3});
      } else {
         if (this.lunar$texelBufferAttachments$v26_3 == null) {
            this.lunar$texelBufferAttachments$v26_3 = new MapMaker().weakKeys().makeMap();
         }

         GpuBuffer var7 = var6.buffer();
         if (this.lunar$texelBufferAttachments$v26_3.get(var5) != var7) {
            var4.call(new Object[]{var1, var2, var3});
            this.lunar$texelBufferAttachments$v26_3.put(var5, var7);
         }
      }
   }

   @Redirect(
      method = {"copyTextureToTexture"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/opengl/DirectStateAccess;blitFrameBuffers(IIIIIIIIIIII)V"
      )}
   )
   private void lunar$fixTextureToTextureCopy(
      DirectStateAccess var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12, int var13
   ) {
      var1.blitFrameBuffers(var2, var3, var4, var5, var4 + var6, var5 + var7, var8, var9, var8 + var10, var9 + var11, var12, var13);
   }

   @Inject(
      method = {"copyTextureToBuffer(Lcom/mojang/renderpearl/api/textures/GpuTexture;Lcom/mojang/renderpearl/api/buffers/GpuBuffer;JLjava/lang/Runnable;IIIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/opengl/GlStateManager;_readPixels(IIIIIIJ)V"
      )}
   )
   private void lunar$fixReadBuffer(CallbackInfo var1, @Local(argsOnly = true) GpuTexture var2) {
      boolean var3 = var2.getFormat().hasDepthAspect();
      GlStateManager._glReadBuffer(var3 ? 0 : '賠');
   }

   @Inject(
      method = {"copyTextureToBuffer(Lcom/mojang/renderpearl/api/textures/GpuTexture;Lcom/mojang/renderpearl/api/buffers/GpuBuffer;JLjava/lang/Runnable;IIIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/opengl/GlStateManager;_readPixels(IIIIIIJ)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$restoreReadBuffer$v26_3(CallbackInfo var1, @Local(argsOnly = true) GpuTexture var2) {
      if (var2.getFormat().hasDepthAspect()) {
         GlStateManager._glReadBuffer(36064);
      }
   }

   @WrapWithCondition(
      method = {"submitRenderPass"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/backend/opengl/GlStateManager;_glBindFramebuffer(II)V"
      )}
   )
   private boolean lunar$shouldResetFrameBuffer$v26_3(int var1, int var2) {
      return !com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_UNBIND_FRAME_BUFFER
         .isEnabled();
   }

   @Redirect(
      method = {"executeDraws"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/opengl/GL33C;nglMultiDrawElementsBaseVertex(IJIJIJ)V"
      )}
   )
   private void lunar$multiDrawElementsBaseVertex(int var1, long var2, int var4, long var5, int var7, long var8) {
      if (this.lunar$unroll == null) {
         this.lunar$unroll = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.isNvidia()
            && CICIRIHIHICHRCICCCHORCIHCORROO.isWindows();
      }

      if (this.lunar$unroll) {
         for (int var10 = 0; var10 < var7; var10++) {
            int var11 = MemoryUtil.memGetInt(var2 + 4L * (long)var10);
            int var12 = MemoryUtil.memGetInt(var5 + 8L * (long)var10);
            int var13 = MemoryUtil.memGetInt(var8 + 4L * (long)var10);
            GL32.glDrawElementsBaseVertex(var1, var11, var4, (long)var12, var13);
         }
      } else {
         GL32C.nglMultiDrawElementsBaseVertex(var1, var2, var4, var5, var7, var8);
      }
   }

   @Inject(
      method = {"awaitSubmit"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$fastWait(long var1, long var3, CallbackInfoReturnable<Boolean> var5) {
      if (var3 == 0L) {
         if (this.currentSubmitIndex
               <= var1 + (long)com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCRHOHCHCCRRROHOOICHCOOCIOHRIO()
            && var1 != this.currentSubmitIndex) {
            var5.setReturnValue(false);
         }
      }
   }

   @ModifyConstant(
      method = {"<init>(Lcom/mojang/renderpearl/backend/opengl/GlDevice;)V"},
      constant = {@Constant(
         intValue = 2
      )}
   )
   private int lunar$initResizeFences(int var1) {
      return 3;
   }

   @ModifyConstant(
      method = {"<init>(Lcom/mojang/renderpearl/backend/opengl/GlDevice;)V"},
      constant = {@Constant(
         longValue = 2L
      )}
   )
   private long lunar$initResizeFences(long var1) {
      return 3L;
   }

   @ModifyConstant(
      method = {"currentSubmitSlot"},
      constant = {@Constant(
         longValue = 2L
      )}
   )
   private long lunar$currentSubmitSlotResizeFences(long var1) {
      return 3L;
   }

   @ModifyConstant(
      method = {"submit"},
      constant = {@Constant(
         longValue = 2L
      )}
   )
   private long lunar$submitResizeFences(long var1) {
      return (long)com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCRHOHCHCCRRROHOOICHCOOCIOHRIO();
   }

   @ModifyConstant(
      method = {"awaitSubmit"},
      constant = {@Constant(
         longValue = 2L,
         ordinal = 0
      )}
   )
   private long lunar$awaitSubmitOffsetResizeFences(long var1) {
      return (long)com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCRHOHCHCCRRROHOOICHCOOCIOHRIO();
   }

   @ModifyConstant(
      method = {"awaitSubmit"},
      constant = {@Constant(
         longValue = 2L,
         ordinal = 1
      )}
   )
   private long lunar$awaitSubmitWrapResizeFences(long var1) {
      return 3L;
   }

   @Inject(
      method = {"submit"},
      at = {@At("HEAD")}
   )
   private void lunar$deleteStaleFence(CallbackInfo var1) {
      int var2 = this.currentSubmitSlot();
      long var3 = this.fences[var2];
      if (var3 != 0L) {
         GL32C.glDeleteSync(var3);
         this.fences[var2] = 0L;
      }
   }
}
