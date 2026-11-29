package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuFence_v1_21_6;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.commands.GpuFence;
import com.mojang.renderpearl.backend.api.CommandEncoderBackend;
import com.mojang.renderpearl.backend.opengl.GlCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.frontend.FrontendCommandEncoder;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Supplier;
import net.minecraft.client.renderer.MappableRingBuffer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({MappableRingBuffer.class})
public abstract class HHCOIIRRIHCRORHHOIOOCHHHCHCCRH {
   @Unique
   private long lunar$currentFrameIndex;
   @Unique
   private int lunar$ringSize;
   @Unique
   private long lunar$lastGrowSubmit;
   @Unique
   private String lunar$label;
   @Unique
   private int lunar$usage;
   @Mutable
   @Shadow
   @Final
   public GpuBuffer[] buffers$v1_21_6;
   @Mutable
   @Shadow
   @Final
   public com.mojang.renderpearl.api.buffers.GpuBuffer[] buffers$v26_3;
   @Shadow
   public int current;
   @Shadow
   @Final
   public int size;
   @Mutable
   @Shadow
   @Final
   public GpuFence_v1_21_6[] fences$v1_21_6;
   @Mutable
   @Shadow
   @Final
   public GpuFence[] fences$v26_3;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"currentBuffer$v1_21_6"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$currentBuffer$v1_21_6(CallbackInfoReturnable<GpuBuffer> var1) {
      if (this.fences$v1_21_6[this.current] == null) {
         var1.setReturnValue(this.buffers$v1_21_6[this.current]);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"currentBuffer$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$currentBuffer$v26_3(CallbackInfoReturnable<com.mojang.renderpearl.api.buffers.GpuBuffer> var1) {
      if (this.fences$v26_3[this.current] == null) {
         var1.setReturnValue(this.buffers$v26_3[this.current]);
      }
   }

   @Inject(
      method = {"rotate"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rotate(CallbackInfo var1) {
      long var2 = lunar$currentSubmitIndex$v26_2();
      if (var2 >= 0L) {
         var1.cancel();
         boolean var4 = var2 > 0L && this.lunar$currentFrameIndex == var2;
         this.lunar$currentFrameIndex = var2;
         byte var5 = 4;
         boolean var6 = var5 < this.lunar$ringSize;
         boolean var7 = var2 > this.lunar$lastGrowSubmit + (long)this.lunar$ringSize;
         boolean var8 = var6 && var7;
         if (!var4 && !var8) {
            this.current = (this.current + 1) % this.lunar$ringSize;
         } else {
            if (var4) {
               this.lunar$lastGrowSubmit = var2;
               this.lunar$ringSize++;
               this.current = (this.current + 1) % this.lunar$ringSize;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  ArrayList var9 = new ArrayList<>(Arrays.asList(this.buffers$v26_3));
                  var9.add(this.current, RenderSystem.getDevice$v26_3().createBuffer(() -> this.lunar$label, this.lunar$usage, (long)this.size));
                  this.buffers$v26_3 = var9.toArray(com.mojang.renderpearl.api.buffers.GpuBuffer[]::new);
               } else {
                  ArrayList var11 = new ArrayList<>(Arrays.asList(this.buffers$v1_21_6));
                  var11.add(this.current, RenderSystem.getDevice$v26_1().createBuffer(() -> this.lunar$label, this.lunar$usage, (long)this.size));
                  this.buffers$v1_21_6 = var11.toArray(GpuBuffer[]::new);
               }
            } else {
               int var12 = (this.current + 1) % this.lunar$ringSize;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  ArrayList var10 = new ArrayList<>(Arrays.asList(this.buffers$v26_3));
                  ((com.mojang.renderpearl.api.buffers.GpuBuffer)var10.remove(var12)).close();
                  this.buffers$v26_3 = var10.toArray(com.mojang.renderpearl.api.buffers.GpuBuffer[]::new);
               } else {
                  ArrayList var13 = new ArrayList<>(Arrays.asList(this.buffers$v1_21_6));
                  ((GpuBuffer)var13.remove(var12)).close();
                  this.buffers$v1_21_6 = var13.toArray(GpuBuffer[]::new);
               }

               this.lunar$ringSize--;
               this.current = var12 % this.lunar$ringSize;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               this.fences$v26_3 = new GpuFence[this.lunar$ringSize];
            } else {
               this.fences$v1_21_6 = new GpuFence_v1_21_6[this.lunar$ringSize];
            }
         }
      }
   }

   @Unique
   private static long lunar$currentSubmitIndex$v26_2() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         CommandEncoderBackend var3 = ((FrontendCommandEncoder)RenderSystem.getDevice$v26_3().createCommandEncoder()).backend;
         if (var3 instanceof GlCommandEncoder var4) {
            return var4.currentSubmitIndex;
         } else {
            return var3 instanceof VulkanCommandEncoder var5 ? var5.currentSubmitIndex : -1L;
         }
      } else {
         com.mojang.blaze3d.systems.CommandEncoderBackend var0 = RenderSystem.getDevice$v26_1().createCommandEncoder().backend;
         if (var0 instanceof com.mojang.blaze3d.opengl.GlCommandEncoder var1) {
            return var1.currentSubmitIndex$v26_2;
         } else {
            return var0 instanceof com.mojang.blaze3d.vulkan.VulkanCommandEncoder var2 ? var2.currentSubmitIndex : -1L;
         }
      }
   }

   @Inject(
      method = {"<init>(Ljava/util/function/Supplier;II)V"},
      at = {@At("TAIL")}
   )
   private void lunar$saveUsage(Supplier<String> var1, int var2, int var3, CallbackInfo var4) {
      this.lunar$label = (String)var1.get();
      this.lunar$usage = var2;
   }

   @ModifyConstant(
      method = {"<init>(Ljava/util/function/Supplier;II)V"},
      constant = {@Constant(
         intValue = 3
      )}
   )
   private int lunar$init(int var1) {
      return this.lunar$ringSize = 4;
   }

   @ModifyConstant(
      method = {"rotate"},
      constant = {@Constant(
         intValue = 3
      )}
   )
   private int lunar$rotateRingSize$v26_2(int var1) {
      return this.lunar$ringSize;
   }

   @ModifyConstant(
      method = {"close"},
      constant = {@Constant(
         intValue = 3
      )}
   )
   private int lunar$close(int var1) {
      return this.lunar$ringSize;
   }
}
