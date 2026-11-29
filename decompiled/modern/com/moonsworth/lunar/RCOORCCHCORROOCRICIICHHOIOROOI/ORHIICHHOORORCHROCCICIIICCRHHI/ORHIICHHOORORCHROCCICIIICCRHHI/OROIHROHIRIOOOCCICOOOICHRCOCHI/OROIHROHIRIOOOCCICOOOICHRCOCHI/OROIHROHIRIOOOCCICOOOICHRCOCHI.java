package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.common.collect.MapMaker;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.opengl.DirectStateAccess;
import com.mojang.blaze3d.opengl.GlCommandEncoder;
import com.mojang.blaze3d.opengl.Uniform_v1_21_6;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import com.moonsworth.lunar.client.util.CICIRIHIHICHRCICCCHORCIHCORROO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import java.util.Map.Entry;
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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 39
)
@Mixin({GlCommandEncoder.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public long currentSubmitIndex$v26_2;
   @Final
   @Shadow
   public long[] fences$v26_2;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private Map<Uniform_v1_21_6, GpuBuffer> lunar$texelBufferAttachments$v26_2;
   @Unique
   private Boolean lunar$unroll;

   @Shadow
   public abstract int currentSubmitSlot$v26_2();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"trySetup$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/opengl/GL33C;glTexBuffer(III)V"
      )}
   )
   private void lunar$cacheTexelBufferAttachment$v26_2(
      int var1, int var2, int var3, Operation<Void> var4, @Local Entry<String, Uniform_v1_21_6> var5, @Local GpuBufferSlice var6
   ) {
      if (!com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.BUFFER_STATE_REUSE
         .isEnabled()) {
         if (this.lunar$texelBufferAttachments$v26_2 != null) {
            this.lunar$texelBufferAttachments$v26_2.clear();
            this.lunar$texelBufferAttachments$v26_2 = null;
         }

         var4.call(new Object[]{var1, var2, var3});
      } else {
         if (this.lunar$texelBufferAttachments$v26_2 == null) {
            this.lunar$texelBufferAttachments$v26_2 = new MapMaker().weakKeys().makeMap();
         }

         Uniform_v1_21_6 var7 = (Uniform_v1_21_6)var5.getValue();
         GpuBuffer var8 = var6.buffer();
         if (this.lunar$texelBufferAttachments$v26_2.get(var7) != var8) {
            var4.call(new Object[]{var1, var2, var3});
            this.lunar$texelBufferAttachments$v26_2.put(var7, var8);
         }
      }
   }

   @Redirect(
      method = {"copyTextureToTexture"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/opengl/DirectStateAccess;blitFrameBuffers(IIIIIIIIIIII)V"
      )}
   )
   private void lunar$fixTextureToTextureCopy(
      DirectStateAccess var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12, int var13
   ) {
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
         .bridge$blitFrameBuffers(var2, var3, var4, var5, var4 + var6, var5 + var7, var8, var9, var8 + var10, var9 + var11, var12, var13);
   }

   @Redirect(
      method = {"copyTextureToBuffer$v1_21_5(Lcom/mojang/blaze3d/textures/GpuTexture;Lcom/mojang/blaze3d/buffers/GpuBuffer;ILjava/lang/Runnable;IIIII)V", "copyTextureToBuffer$v1_21_11(Lcom/mojang/blaze3d/textures/GpuTexture;Lcom/mojang/blaze3d/buffers/GpuBuffer;JLjava/lang/Runnable;IIIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/opengl/DirectStateAccess;bindFrameBufferTextures(IIIII)V"
      )}
   )
   private void lunar$fixDepthRead(DirectStateAccess var1, int var2, int var3, int var4, int var5, int var6, @Local(argsOnly = true) GpuTexture var7) {
      boolean var8;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         var8 = var7.getFormat$v26_2() == GpuFormat.D32_FLOAT;
      } else {
         var8 = var7.getFormat$v1_21_5() == TextureFormat.DEPTH32;
      }

      if (var8) {
         if (var4 != 0) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
               .bridge$bindFrameBufferTextures(var2, 0, var4, var5, var6);
         } else {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
               .bridge$bindFrameBufferTextures(var2, 0, var3, var5, var6);
         }
      } else {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$bindFrameBufferTextures(var2, var3, 0, var5, var6);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapWithCondition(
      method = {"finishRenderPass$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/opengl/GlStateManager;_glBindFramebuffer(II)V"
      )}
   )
   private boolean lunar$shouldResetFrameBuffer(int var1, int var2) {
      return !com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_UNBIND_FRAME_BUFFER
         .isEnabled();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapWithCondition(
      method = {"submitRenderPass$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/opengl/GlStateManager;_glBindFramebuffer(II)V"
      )}
   )
   private boolean lunar$shouldResetFrameBuffer$v26_2(int var1, int var2) {
      return !com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_UNBIND_FRAME_BUFFER
         .isEnabled();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Redirect(
      method = {"executeDraws$v26_2"},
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"awaitSubmit$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$fastWait(long var1, long var3, CallbackInfoReturnable<Boolean> var5) {
      if (var3 == 0L) {
         if (this.currentSubmitIndex$v26_2
               <= var1 + (long)com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCRHOHCHCCRRROHOOICHCOOCIOHRIO()
            && var1 != this.currentSubmitIndex$v26_2) {
            var5.setReturnValue(false);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyConstant(
      method = {"<init>(Lcom/mojang/blaze3d/opengl/GlDevice;)V"},
      constant = {@Constant(
         intValue = 2
      )}
   )
   private int lunar$initResizeFences(int var1) {
      return 3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyConstant(
      method = {"<init>(Lcom/mojang/blaze3d/opengl/GlDevice;)V"},
      constant = {@Constant(
         longValue = 2L
      )}
   )
   private long lunar$initResizeFences(long var1) {
      return 3L;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyConstant(
      method = {"currentSubmitSlot$v26_2"},
      constant = {@Constant(
         longValue = 2L
      )}
   )
   private long lunar$currentSubmitSlotResizeFences(long var1) {
      return 3L;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyConstant(
      method = {"submit$v26_2"},
      constant = {@Constant(
         longValue = 2L
      )}
   )
   private long lunar$submitResizeFences(long var1) {
      return (long)com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCRHOHCHCCRRROHOOICHCOOCIOHRIO();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyConstant(
      method = {"awaitSubmit$v26_2"},
      constant = {@Constant(
         longValue = 2L,
         ordinal = 0
      )}
   )
   private long lunar$awaitSubmitOffsetResizeFences(long var1) {
      return (long)com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCRHOHCHCCRRROHOOICHCOOCIOHRIO();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyConstant(
      method = {"awaitSubmit$v26_2"},
      constant = {@Constant(
         longValue = 2L,
         ordinal = 1
      )}
   )
   private long lunar$awaitSubmitWrapResizeFences(long var1) {
      return 3L;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submit$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$deleteStaleFence(CallbackInfo var1) {
      int var2 = this.currentSubmitSlot$v26_2();
      long var3 = this.fences$v26_2[var2];
      if (var3 != 0L) {
         GL32C.glDeleteSync(var3);
         this.fences$v26_2[var2] = 0L;
      }
   }
}
