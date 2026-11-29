package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuFence_v1_21_6;
import com.mojang.blaze3d.systems.GpuDevice_v1_21_5;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.commands.GpuFence;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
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

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 38
)
@com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
   absent = {"sodium"}
)
@Mixin({MappableRingBuffer.class})
public abstract class OHOICORIHCIHIRCCHHCIRHIIICOOIH {
   @Mutable
   @Final
   @Shadow
   public GpuBuffer[] buffers$v1_21_6;
   @Mutable
   @Final
   @Shadow
   public GpuFence_v1_21_6[] fences$v1_21_6;
   @Mutable
   @Shadow
   @Final
   public com.mojang.renderpearl.api.buffers.GpuBuffer[] buffers$v26_3;
   @Mutable
   @Shadow
   @Final
   public GpuFence[] fences$v26_3;
   @Shadow
   public int current;
   @Final
   @Shadow
   public int size;
   @Unique
   private static final int lunar$BASE_RING_SIZE = 3;
   @Unique
   private static final int lunar$BASE_RING_SIZE_WHEN_ENABLED = 2;
   @Unique
   private static final int lunar$BUFFERS_PER_FENCE_WHEN_ENABLED = 2;
   @Unique
   private int lunar$buffersPerFence;
   @Unique
   private int lunar$ringSize;
   @Unique
   private int lunar$usage;
   @Unique
   private Supplier<String> lunar$label;

   @Shadow
   public abstract void close();

   @Inject(
      method = {"<init>(Ljava/util/function/Supplier;II)V"},
      at = {@At("TAIL")}
   )
   private void lunar$init(Supplier<String> var1, int var2, int var3, CallbackInfo var4) {
      this.lunar$usage = var2;
      this.lunar$label = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   @WrapMethod(
      method = {"currentBuffer$v1_21_6"}
   )
   private GpuBuffer lunar$currentBuffer(Operation<GpuBuffer> var1) {
      GpuFence_v1_21_6 var2 = this.fences$v1_21_6[this.current / this.lunar$buffersPerFence];
      if (var2 != null) {
         try {
            var2.awaitCompletion(Long.MAX_VALUE);
         } catch (IllegalStateException var4) {
         }

         var2.close();
         this.fences$v1_21_6[this.current / this.lunar$buffersPerFence] = null;
      }

      return this.buffers$v1_21_6[this.current];
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapMethod(
      method = {"currentBuffer$v26_3"}
   )
   private com.mojang.renderpearl.api.buffers.GpuBuffer lunar$currentBuffer$v26_3(Operation<com.mojang.renderpearl.api.buffers.GpuBuffer> var1) {
      GpuFence var2 = this.fences$v26_3[this.current / this.lunar$buffersPerFence];
      if (var2 != null) {
         try {
            var2.awaitCompletion(Long.MAX_VALUE);
         } catch (IllegalStateException var4) {
         }

         var2.close();
         this.fences$v26_3[this.current / this.lunar$buffersPerFence] = null;
      }

      return this.buffers$v26_3[this.current];
   }

   @WrapMethod(
      method = {"rotate"}
   )
   private void lunar$rotate(Operation<Void> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (this.lunar$buffersPerFence
            == 1
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.MULTIPLE_BUFFERS_PER_FENCE
               .isEnabled()) {
            this.close();
            this.lunar$buffersPerFence = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.MULTIPLE_BUFFERS_PER_FENCE
                  .isEnabled()
               ? 2
               : 1;
            this.lunar$ringSize = (
                  com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.MULTIPLE_BUFFERS_PER_FENCE
                        .isEnabled()
                     ? 2
                     : 3
               )
               * this.lunar$buffersPerFence;
            this.buffers$v26_3 = new com.mojang.renderpearl.api.buffers.GpuBuffer[this.lunar$ringSize];
            this.fences$v26_3 = new GpuFence[this.lunar$ringSize];
            this.current = 0;
            GpuDevice var7 = RenderSystem.getDevice$v26_3();

            for (int var10 = 0; var10 < this.lunar$ringSize; var10++) {
               int var11 = var10;
               this.buffers$v26_3[var10] = var7.createBuffer(() -> this.lunar$label.get() + " #" + var11, this.lunar$usage, (long)this.size);
               this.fences$v26_3[var10] = null;
            }
         }

         if (this.current % this.lunar$buffersPerFence == this.lunar$buffersPerFence - 1) {
            GpuFence var8 = RenderSystem.getDevice$v26_3().createCommandEncoder().createFence();
            if (this.fences$v26_3[this.current / this.lunar$buffersPerFence] != null) {
               this.fences$v26_3[this.current / this.lunar$buffersPerFence].close();
            }

            this.fences$v26_3[this.current / this.lunar$buffersPerFence] = var8;
         }

         this.current = (this.current + 1) % this.lunar$ringSize;
      } else {
         if (this.lunar$buffersPerFence
            == 1
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.MULTIPLE_BUFFERS_PER_FENCE
               .isEnabled()) {
            this.close();
            this.lunar$buffersPerFence = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.MULTIPLE_BUFFERS_PER_FENCE
                  .isEnabled()
               ? 2
               : 1;
            this.lunar$ringSize = (
                  com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.MULTIPLE_BUFFERS_PER_FENCE
                        .isEnabled()
                     ? 2
                     : 3
               )
               * this.lunar$buffersPerFence;
            this.buffers$v1_21_6 = new GpuBuffer[this.lunar$ringSize];
            this.fences$v1_21_6 = new GpuFence_v1_21_6[this.lunar$ringSize];
            this.current = 0;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               GpuDevice_v26_1 var2 = RenderSystem.getDevice$v26_1();

               for (int var3 = 0; var3 < this.lunar$ringSize; var3++) {
                  this.buffers$v1_21_6[var3] = var2.createBuffer(() -> this.lunar$label.get() + " #" + var3, this.lunar$usage, (long)this.size);
                  this.fences$v1_21_6[var3] = null;
               }
            } else {
               GpuDevice_v1_21_5 var5 = RenderSystem.getDevice$v1_21_5();

               for (int var9 = 0; var9 < this.lunar$ringSize; var9++) {
                  int var4 = var9;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
                     this.buffers$v1_21_6[var9] = var5.createBuffer$v1_21_11(() -> this.lunar$label.get() + " #" + var4, this.lunar$usage, (long)this.size);
                  } else {
                     this.buffers$v1_21_6[var9] = var5.createBuffer$v1_21_6(() -> this.lunar$label.get() + " #" + var4, this.lunar$usage, this.size);
                  }

                  this.fences$v1_21_6[var9] = null;
               }
            }
         }

         if (this.current % this.lunar$buffersPerFence == this.lunar$buffersPerFence - 1) {
            GpuFence_v1_21_6 var6;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               var6 = RenderSystem.getDevice$v26_1().createCommandEncoder().createFence();
            } else {
               var6 = RenderSystem.getDevice$v1_21_5().createCommandEncoder().createFence$v1_21_6();
            }

            if (this.fences$v1_21_6[this.current / this.lunar$buffersPerFence] != null) {
               this.fences$v1_21_6[this.current / this.lunar$buffersPerFence].close();
            }

            this.fences$v1_21_6[this.current / this.lunar$buffersPerFence] = var6;
         }

         this.current = (this.current + 1) % this.lunar$ringSize;
      }
   }

   @ModifyConstant(
      method = {"<init>(Ljava/util/function/Supplier;II)V"},
      constant = {@Constant(
         intValue = 3
      )}
   )
   private int lunar$adjustRingSize(int var1) {
      this.lunar$buffersPerFence = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.MULTIPLE_BUFFERS_PER_FENCE
            .isEnabled()
         ? 2
         : 1;
      this.lunar$ringSize = (
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.MULTIPLE_BUFFERS_PER_FENCE
                  .isEnabled()
               ? 2
               : 3
         )
         * this.lunar$buffersPerFence;
      return this.lunar$ringSize;
   }

   @ModifyConstant(
      method = {"close"},
      constant = {@Constant(
         intValue = 3
      )}
   )
   private int lunar$adjustRingSizeClose(int var1) {
      return this.lunar$ringSize;
   }
}
