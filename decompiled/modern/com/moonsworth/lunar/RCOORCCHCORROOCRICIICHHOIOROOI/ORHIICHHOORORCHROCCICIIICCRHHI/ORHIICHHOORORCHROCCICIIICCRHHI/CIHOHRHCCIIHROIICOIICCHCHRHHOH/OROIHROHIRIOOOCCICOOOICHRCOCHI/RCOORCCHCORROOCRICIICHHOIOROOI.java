package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderPass_v1_21_5;
import com.mojang.blaze3d.systems.RenderPass_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.GuiRenderer.Draw;
import net.minecraft.client.renderer.state.WindowRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({GuiRenderer.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Shadow
   @Final
   public List<Draw> draws;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private int lunar$maxIndexCount;

   @WrapOperation(
      method = {"<init>*"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/google/common/collect/ImmutableMap$Builder;buildOrThrow()Lcom/google/common/collect/ImmutableMap;"
      )}
   )
   private ImmutableMap<?, ?> lunar$keepSharedPipRenderers$v1_21_6(Builder<?, ?> var1, Operation<ImmutableMap<?, ?>> var2) {
      return var1.buildKeepingLast();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @WrapMethod(
      method = {"render$v1_21_6"}
   )
   private void lunar$renderWithoutHudTransforms$v1_21_6(GpuBufferSlice var1, Operation<Void> var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.ROHCICOOOIRIROCCCORIROIOOORRCH(
         () -> var2.call(new Object[]{var1})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapMethod(
      method = {"render$v26_2"}
   )
   private void lunar$renderWithoutHudTransforms$v26_2(Operation<Void> var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.ROHCICOOOIRIROCCCORIROIOOORRCH(
         () -> var1.call(new Object[0])
      );
   }

   @Unique
   private int lunar$boostGuiScale(int var1) {
      CRORHCOICCROICICCIOHROHOCIROOR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreenOrRewind();
      int var3 = var2 == null ? 0 : var2.bridge$getInventoryScale();
      return Math.max(this.lunar$hotbarBoostedScale(var1), var3);
   }

   @Unique
   private int lunar$boostPipGuiScale(int var1) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCOROCIRRHOCRIIOCOIHHRRHCRCHC()
         ? this.lunar$hotbarBoostedScale(var1)
         : this.lunar$boostGuiScale(var1);
   }

   @Unique
   private int lunar$hotbarBoostedScale(int var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC::new
         );
      float var3 = var2 == null ? 1.0F : var2.getScale();
      return var3 <= 1.0F ? var1 : (int)Math.ceil((double)((float)var1 * var3));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapOperation(
      method = {"getGuiScaleInvalidatingItemAtlasIfChanged"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/Window;getGuiScale$v1_21_6()I"
      )}
   )
   private int lunar$guiScaleModAtlasScale$v1_21_6(Window var1, Operation<Integer> var2) {
      return this.lunar$boostGuiScale((Integer)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"getGuiScaleInvalidatingItemAtlasIfChanged"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/WindowRenderState;guiScale:I",
         opcode = 180
      )}
   )
   private int lunar$guiScaleModAtlasScale$v26_1(WindowRenderState var1, Operation<Integer> var2) {
      return this.lunar$boostGuiScale((Integer)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapOperation(
      method = {"preparePictureInPicture"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/Window;getGuiScale$v1_21_6()I"
      )}
   )
   private int lunar$guiScaleModPipScale$v1_21_6(Window var1, Operation<Integer> var2) {
      return this.lunar$boostPipGuiScale((Integer)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"preparePictureInPicture"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/WindowRenderState;guiScale:I",
         opcode = 180
      )}
   )
   private int lunar$guiScaleModPipScale$v26_1(WindowRenderState var1, Operation<Integer> var2) {
      return this.lunar$boostPipGuiScale((Integer)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"draw$v1_21_6"},
      at = {@At("HEAD")}
   )
   private void lunar$computeMaxIndex(GpuBufferSlice var1, CallbackInfo var2) {
      if (!this.draws.isEmpty()) {
         int var3 = 0;

         for (Draw var5 : this.draws) {
            var3 = Math.max(var5.indexCount$v1_21_6(), var3);
         }

         this.lunar$maxIndexCount = var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"executeDraw$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderPass_v1_21_5;setIndexBuffer(Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V"
      )},
      require = 0
   )
   private void lunar$fixIndexBuffer$v1_21_6(RenderPass_v1_21_5 var1, GpuBuffer var2, IndexType var3, Operation<Void> var4, @Local(argsOnly = true) Draw var5) {
      RenderPipeline var6 = var5.pipeline$v1_21_6();
      if (var6.getVertexFormatMode$v1_21_5() == Mode.QUADS) {
         var4.call(new Object[]{var1, var2, var3});
      } else {
         AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer$v1_19_pre(var6.getVertexFormatMode$v1_21_5());
         GpuBuffer var8 = var7.getBuffer$v1_21_5(this.lunar$maxIndexCount);
         IndexType var9 = var7.type$v1_17_0();
         var4.call(new Object[]{var1, var8, var9});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"executeDraw$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderPass_v26_1;setIndexBuffer$v26_1(Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;)V"
      )},
      require = 0
   )
   private void lunar$fixIndexBuffer(RenderPass_v26_1 var1, GpuBuffer var2, IndexType var3, Operation<Void> var4, @Local(argsOnly = true) Draw var5) {
      RenderPipeline var6 = var5.pipeline$v1_21_6();
      if (var6.getVertexFormatMode$v1_21_5() == Mode.QUADS) {
         var4.call(new Object[]{var1, var2, var3});
      } else {
         AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer$v1_19_pre(var6.getVertexFormatMode$v1_21_5());
         GpuBuffer var8 = var7.getBuffer$v1_21_5(this.lunar$maxIndexCount);
         IndexType var9 = var7.type$v1_17_0();
         var4.call(new Object[]{var1, var8, var9});
      }
   }
}
