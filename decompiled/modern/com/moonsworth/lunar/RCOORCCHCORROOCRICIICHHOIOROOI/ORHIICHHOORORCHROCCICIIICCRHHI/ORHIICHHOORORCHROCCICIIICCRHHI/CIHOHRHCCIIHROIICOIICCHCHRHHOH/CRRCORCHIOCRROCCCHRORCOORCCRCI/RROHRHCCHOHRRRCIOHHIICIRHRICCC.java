package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.vertex.CompactVectorArray;
import com.mojang.blaze3d.vertex.ByteBufferBuilder.Result;
import com.mojang.blaze3d.vertex.MeshData.SortState;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IOHOIRHOROHCIHROHHIIOROHCOHCCO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import java.util.List;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({StagedVertexBuffer.class})
public abstract class RROHRHCCHOHRRRCIOHHIICIRHRICCC {
   @Shadow
   private static CompactVectorArray decodeSortingPoints(Draw var0) {
      throw new AssertionError();
   }

   @ModifyArg(
      method = {"<init>(Ljava/util/function/Supplier;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/StagedVertexBuffer$GpuBufferPool;<init>(Ljava/util/function/Supplier;I)V"
      )},
      index = 1
   )
   private int lunar$makeDrawBuffersMappable$v26_2(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if ((var1 & 96) != 0) {
            return var1 | 2;
         }
      } else if ((var1 & 96) != 0) {
         return var1 | 2;
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapMethod(
      method = {"uploadDrawsToBuffers$v26_2"}
   )
   private void lunar$uploadDirectly$v26_2(
      GpuDevice_v26_1 var1, List<Draw> var2, GpuBuffer var3, @Nullable GpuBuffer var4, int var5, int var6, Operation<Void> var7
   ) {
      if (!com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_STAGING
         .isEnabled()) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      } else {
         MappedView var8 = var3.slice$v1_21_11(0L, (long)var5).map$v26_2(false, true);

         try {
            MappedView var9 = var4 == null ? null : var4.slice$v1_21_11(0L, (long)var6).map$v26_2(false, true);

            try {
               lunar$writeDraws$v26_2(var2, var8.data(), var9 == null ? null : var9.data());
            } catch (Throwable var14) {
               if (var9 != null) {
                  try {
                     var9.close();
                  } catch (Throwable var13) {
                     var14.addSuppressed(var13);
                  }
               }

               throw var14;
            }

            if (var9 != null) {
               var9.close();
            }
         } catch (Throwable var15) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var12) {
                  var15.addSuppressed(var12);
               }
            }

            throw var15;
         }

         if (var8 != null) {
            var8.close();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapMethod(
      method = {"uploadDrawsToBuffers$v26_3"}
   )
   private void lunar$uploadDirectly$v26_3(
      GpuDevice var1,
      List<Draw> var2,
      com.mojang.renderpearl.api.buffers.GpuBuffer var3,
      @Nullable com.mojang.renderpearl.api.buffers.GpuBuffer var4,
      int var5,
      int var6,
      Operation<Void> var7
   ) {
      if (!com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_STAGING
         .isEnabled()) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      } else {
         com.mojang.renderpearl.api.buffers.GpuBufferSlice.MappedView var8 = var3.slice(0L, (long)var5).map(false, true);

         try {
            com.mojang.renderpearl.api.buffers.GpuBufferSlice.MappedView var9 = var4 == null ? null : var4.slice(0L, (long)var6).map(false, true);

            try {
               lunar$writeDraws$v26_2(var2, var8.data(), var9 == null ? null : var9.data());
            } catch (Throwable var14) {
               if (var9 != null) {
                  try {
                     var9.close();
                  } catch (Throwable var13) {
                     var14.addSuppressed(var13);
                  }
               }

               throw var14;
            }

            if (var9 != null) {
               var9.close();
            }
         } catch (Throwable var15) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var12) {
                  var15.addSuppressed(var12);
               }
            }

            throw var15;
         }

         if (var8 != null) {
            var8.close();
         }
      }
   }

   @Unique
   private static void lunar$writeDraws$v26_2(List<Draw> var0, ByteBuffer var1, @Nullable ByteBuffer var2) {
      for (Draw var4 : var0) {
         if (!var4.isEmpty()) {
            var1.position(var4.vertexOffset);

            for (Result var6 : var4.vertexBufferSlices) {
               var1.put(var6.byteBuffer());
            }

            IOHOIRHOROHCIHROHHIIOROHCOHCCO var7 = (IOHOIRHOROHCIHROHHIIOROHCOHCCO)var4;
            if (var2 != null && var4.quadSorting != null) {
               var2.position(var4.indexOffset);
               SortState var8;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  var8 = new SortState(decodeSortingPoints(var4), var7.bridge$indexType$v26_3());
               } else {
                  var8 = new SortState(decodeSortingPoints(var4), var7.bridge$indexType$v26_2());
               }

               var8.writeSortedIndexBuffer$v26_2(var2, var4.quadSorting);
            }

            var7.lunar$freeVertexData$v26_2();
         }
      }
   }
}
