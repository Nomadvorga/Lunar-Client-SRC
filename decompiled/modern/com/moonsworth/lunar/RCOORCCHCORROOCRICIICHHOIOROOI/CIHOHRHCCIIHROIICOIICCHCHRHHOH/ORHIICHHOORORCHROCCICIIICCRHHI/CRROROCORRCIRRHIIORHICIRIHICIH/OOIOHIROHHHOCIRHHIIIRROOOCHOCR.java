package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.systems.CommandEncoder_v1_21_5;
import com.mojang.blaze3d.systems.CommandEncoder_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.client.util.CIHROOHRCHRHHHHROHIIOIRHCRROCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.SortedSet;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.SectionOcclusionGraph;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.ViewArea;
import net.minecraft.client.renderer.LevelRenderer.RenderChunkInfo;
import net.minecraft.client.renderer.OutlineBufferSource.EntityOutlineGenerator;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.state.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.BlockDestructionProgress;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import org.joml.Matrix4fStack;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LevelRenderer.class})
public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI {
   @Shadow
   public ViewArea viewArea;
   @Final
   @Shadow
   public Minecraft minecraft$v1_16_1;
   @Shadow
   public boolean needsFullRenderChunkUpdate$v1_18_1;
   @Shadow
   public boolean needsUpdate$v1_16_1;
   @Shadow
   public int renderedEntities$v1_16_1;
   @Shadow
   public Frustum cullingFrustum$v1_17_0;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 38
   )
   @Unique
   public Frustum lunar$cullingFrustum$v1_21_9;
   @Shadow
   @Nullable
   public Frustum capturedFrustum$v1_16_1;
   @Shadow
   public int lastViewDistance$v1_16_1;
   @Final
   @Shadow
   public SectionOcclusionGraph sectionOcclusionGraph$v1_20_2;
   @Shadow
   public int visibleEntityCount$v1_21_2;
   @Final
   @Shadow
   public LevelRenderState levelRenderState$v1_21_9;
   @Final
   @Shadow
   public net.minecraft.client.renderer.state.level.LevelRenderState levelRenderState$v26_1;
   @Final
   @Shadow
   public RenderBuffers renderBuffers;
   @Final
   @Shadow
   public EntityRenderDispatcher entityRenderDispatcher;
   @Shadow
   @Final
   public ObjectList<RenderChunkInfo> renderChunks$v1_16_1;
   @Shadow
   @Final
   public ObjectArrayList<RenderChunkInfo> renderChunks$v1_17_0;
   @Shadow
   @Final
   public ObjectArrayList<RenderChunkInfo> renderChunksInFrustum$v1_18_1;
   @Shadow
   @Final
   public ObjectArrayList<RenderSection> visibleSections$v1_20_2;
   @Shadow
   @Final
   public Long2ObjectMap<SortedSet<BlockDestructionProgress>> destructionProgress$v1_16_1;
   @Shadow
   @Final
   public LevelTargetBundle targets$v1_21_2;
   @Unique
   public int bridge$countPlayersRendered;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   public int bridge$renderedEntities;
   @Unique
   public int bridge$countBlockEntitiesRendered;

   @Shadow
   public abstract int countRenderedChunks$v1_16_1();

   @Shadow
   public abstract void allChanged$v1_16_1();

   @Shadow
   public abstract boolean hasRenderedAllChunks$v1_16_1();

   @Shadow
   public abstract boolean hasRenderedAllSections$v1_20_2();

   @Shadow
   public abstract int countRenderedSections$v1_20_2();

   @Shadow
   public abstract void needsUpdate$v1_16_1();

   @Final
   @Shadow
   public abstract SectionOcclusionGraph sectionOcclusionGraph$v26_2();

   @Shadow
   public abstract boolean shouldShowEntityOutlines$v1_16_1();

   public int bridge$getMaximumRenderCount() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return this.viewArea.sections$v26_2.size();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? this.viewArea.sections$v1_20_2.length : this.viewArea.chunks$v1_16_1.length;
      }
   }

   public int bridge$getUnculledRenderCount() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return Minecraft.getInstance().levelExtractor$v26_2.countRenderedSections();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? this.countRenderedSections$v1_20_2() : this.countRenderedChunks$v1_16_1();
      }
   }

   public int bridge$getRenderedEntityCount() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.bridge$renderedEntities;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? this.visibleEntityCount$v1_21_2 : this.renderedEntities$v1_16_1;
      }
   }

   public int bridge$getRenderedBlockEntityCount() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32
         ? com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI(
               com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class
            )
            .<Integer>map(
               com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR::OHOOCHROHHCIICRCIROOIROHOIRRHC
            )
            .orElse(this.bridge$countBlockEntitiesRendered)
         : this.bridge$countBlockEntitiesRendered;
   }

   public int bridge$getRenderedPlayersCount() {
      return this.bridge$countPlayersRendered;
   }

   public void bridge$setNeedsFullRenderChunkUpdate(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         this.sectionOcclusionGraph$v26_2().invalidate();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         this.needsUpdate$v1_16_1();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
         this.needsFullRenderChunkUpdate$v1_18_1 = true;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 9) {
         this.needsUpdate$v1_16_1 = true;
      }
   }

   public void bridge$reloadChunks() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         Minecraft.getInstance().levelExtractor$v26_2.allChanged();
      } else {
         this.allChanged$v1_16_1();
      }
   }

   public boolean bridge$hasRenderedAllChunks() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? this.hasRenderedAllSections$v1_20_2() : this.hasRenderedAllChunks$v1_16_1();
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI> bridge$getRenderChunks() {
      if (this instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
         )
       {
         return var1.lunar$getRenderChunks();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         return (List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI>)this.renderChunks$v1_16_1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 9) {
         return (List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI>)this.renderChunks$v1_17_0;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18 ? (List)this.renderChunksInFrustum$v1_18_1 : (List)this.visibleSections$v1_20_2;
      }
   }

   public boolean bridge$isVisible(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)Minecraft.getInstance()
               .levelExtractor$v26_2)
            .bridge$isVisible(var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.lunar$cullingFrustum$v1_21_9.isVisible((AABB)var1);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? this.cullingFrustum$v1_17_0.isVisible((AABB)var1)
            : this.capturedFrustum$v1_16_1 == null || this.capturedFrustum$v1_16_1.isVisible((AABB)var1);
      }
   }

   public boolean bridge$isBlockVisible(int var1, int var2, int var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)Minecraft.getInstance()
               .levelExtractor$v26_2)
            .bridge$isBlockVisible(var1, var2, var3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         int var5 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.lunar$cullingFrustum$v1_21_9)
            .bridge$cubeInFrustum$v1_21_2((double)var1, (double)var2, (double)var3, (double)var1 + 1.0, (double)var2 + 1.0, (double)var3 + 1.0);
         return var5 == -2 || var5 == -1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 25) {
         int var4 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.cullingFrustum$v1_17_0)
            .bridge$cubeInFrustum$v1_21_2((double)var1, (double)var2, (double)var3, (double)var1 + 1.0, (double)var2 + 1.0, (double)var3 + 1.0);
         return var4 == -2 || var4 == -1;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.cullingFrustum$v1_17_0)
               .bridge$cubeInFrustum$v1_16_1((double)var1, (double)var2, (double)var3, (double)var1 + 1.0, (double)var2 + 1.0, (double)var3 + 1.0)
            : this.capturedFrustum$v1_16_1 == null
               || ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.capturedFrustum$v1_16_1)
                  .bridge$cubeInFrustum$v1_16_1((double)var1, (double)var2, (double)var3, (double)(var1 + 1), (double)(var2 + 1), (double)(var3 + 1));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"prepareCullFrustum$v1_21_9"},
      at = {@At("RETURN")}
   )
   private void lunar$captureCullFrustum$v1_21_9(CallbackInfoReturnable<Frustum> var1) {
      this.lunar$cullingFrustum$v1_21_9 = (Frustum)var1.getReturnValue();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"update$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getCullFrustum$v26_1()Lnet/minecraft/client/renderer/culling/Frustum;"
      )}
   )
   private Frustum lunar$captureCullFrustum$v26_1(Camera var1, Operation<Frustum> var2) {
      return this.lunar$cullingFrustum$v1_21_9 = (Frustum)var2.call(new Object[]{var1});
   }

   public boolean bridge$isInViewDistance(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.hasModule("sodium")) {
         int var16 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getRenderDistance();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR var18 = var1.HCIICOOHCRICCOHORRCCOICCICHCCC();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR var20 = var2.HCIICOOHCRICCOHORRCCOICCICHCCC();
         if (Mth.abs(var18.bridge$getY() - var20.bridge$getY()) > var16 * 16) {
            return false;
         } else {
            int var21 = var16 <= 3 ? var16 : var16 - 3;
            int var7 = Math.max(0, Math.abs(var2.bridge$getX() - var1.bridge$getX()) - 1);
            int var22 = Math.max(0, Math.abs(var2.bridge$getZ() - var1.bridge$getZ()) - 1);
            long var9 = (long)Math.max(0, Math.max(var7, var22) - 1);
            long var11 = (long)Math.min(var7, var22);
            long var13 = var11 * var11 + var9 * var9;
            return var13 < (long)var21 * (long)var21;
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR var15 = var1.HCIICOOHCRICCOHORRCCOICCICHCCC();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR var17 = var2.HCIICOOHCRICCOHORRCCOICCICHCCC();
         int var19 = (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.viewArea.getViewDistance$v1_20_2() : this.viewArea.viewDistance$v1_20_2) * 16;
         if (Mth.abs(var15.bridge$getY() - var17.bridge$getY()) > var19) {
            return false;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            return ((IIHCRRRORCCHCOCRHOIHICRHROHRHO)this.sectionOcclusionGraph$v26_2())
               .bridge$isInViewDistance$v1_21_2(var1.bridge$asLong(), var2.bridge$asLong());
         } else {
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
               ? ((IIHCRRRORCCHCOCRHOIHICRHROHRHO)this.sectionOcclusionGraph$v1_20_2)
                  .bridge$isInViewDistance$v1_21_2(var1.bridge$asLong(), var2.bridge$asLong())
               : ((IIHCRRRORCCHCOCRHOIHICRHROHRHO)this.sectionOcclusionGraph$v1_20_2).bridge$isInViewDistance$v1_20_2((BlockPos)var15, (BlockPos)var17);
         }
      } else {
         int var3 = this.lastViewDistance$v1_16_1 <= 3 ? this.lastViewDistance$v1_16_1 : this.lastViewDistance$v1_16_1 - 3;
         int var4 = Math.max(0, Math.abs(var2.bridge$getX() - var1.bridge$getX()) - 1);
         int var5 = Math.max(0, Math.abs(var2.bridge$getZ() - var1.bridge$getZ()) - 1);
         long var6 = (long)Math.max(0, Math.max(var4, var5) - 1);
         long var8 = (long)Math.min(var4, var5);
         long var10 = var8 * var8 + var6 * var6;
         return var10 < (long)var3 * (long)var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void bridge$projectionUtilUpdate$v1_16_1(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, Matrix4f var9, CallbackInfo var10
   ) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6.position.x, var6.position.y, var6.position.z, (var2x, var3x) -> {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            var1.last().pose$v1_16_1.store(var2x);
            var9.store(var3x);
         } else {
            var1.last().pose$v1_16_1.store(var2x);
            GL11.glGetFloatv(2983, var3x.array());
         }
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At("HEAD")}
   )
   private void bridge$projectionUtilUpdate$v1_19_3(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, org.joml.Matrix4f var9, CallbackInfo var10
   ) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6.position.x, var6.position.y, var6.position.z, (var2x, var3x) -> {
         var1.last().pose$v1_19_3.get(var2x.array());
         var9.get(var3x.array());
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At("HEAD")}
   )
   private void bridge$projectionUtilUpdate$v1_20_5(
      float var1,
      long var2,
      boolean var4,
      Camera var5,
      GameRenderer var6,
      LightTexture var7,
      org.joml.Matrix4f var8,
      org.joml.Matrix4f var9,
      CallbackInfo var10
   ) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5.position.x, var5.position.y, var5.position.z, (var2x, var3) -> {
         Matrix4fStack var4x = RenderSystem.getModelViewStack$v1_20_5();
         var4x.pushMatrix();
         var4x.mul(var8);
         var4x.get(var2x.array());
         var9.get(var3.array());
         var4x.popMatrix();
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At("HEAD")}
   )
   private void bridge$projectionUtilUpdate$v1_21_0(
      DeltaTracker var1, boolean var2, Camera var3, GameRenderer var4, LightTexture var5, org.joml.Matrix4f var6, org.joml.Matrix4f var7, CallbackInfo var8
   ) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3.position.x, var3.position.y, var3.position.z, (var2x, var3x) -> {
         var6.get(var2x.array());
         var7.get(var3x.array());
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @Inject(
      method = {"renderLevel$v1_21_2"},
      at = {@At("HEAD")}
   )
   private void bridge$projectionUtilUpdate$v1_21_2(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      Camera var4,
      GameRenderer var5,
      LightTexture var6,
      org.joml.Matrix4f var7,
      org.joml.Matrix4f var8,
      CallbackInfo var9
   ) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4.position.x, var4.position.y, var4.position.z, (var2x, var3x) -> {
         var7.get(var2x.array());
         var8.get(var3x.array());
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @Inject(
      method = {"renderLevel$v1_21_4"},
      at = {@At("HEAD")}
   )
   private void bridge$projectionUtilUpdate$v1_21_4(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      Camera var4,
      GameRenderer var5,
      org.joml.Matrix4f var6,
      org.joml.Matrix4f var7,
      CallbackInfo var8
   ) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4.position.x, var4.position.y, var4.position.z, (var2x, var3x) -> {
         var6.get(var2x.array());
         var7.get(var3x.array());
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"renderLevel$v1_21_6"},
      at = {@At("HEAD")}
   )
   private void bridge$projectionUtilUpdate$v1_21_6(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      Camera var4,
      org.joml.Matrix4f var5,
      org.joml.Matrix4f var6,
      GpuBufferSlice var7,
      Vector4f var8,
      boolean var9,
      CallbackInfo var10
   ) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4.position.x, var4.position.y, var4.position.z, (var2x, var3x) -> {
         var5.get(var2x.array());
         var6.get(var3x.array());
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"renderLevel$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void bridge$projectionUtilUpdate$v1_21_9(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      Camera var4,
      org.joml.Matrix4f var5,
      org.joml.Matrix4f var6,
      org.joml.Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11
   ) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4.position.x, var4.position.y, var4.position.z, (var2x, var3x) -> {
         Matrix4fStack var4x = RenderSystem.getModelViewStack$v1_20_5();
         var4x.pushMatrix();
         var4x.mul(var5);
         var4x.get(var2x.array());
         var6.get(var3x.array());
         var4x.popMatrix();
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderedEntities$v1_16_1:I",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void bridge$resetCount$v1_18_1(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, Matrix4f var9, CallbackInfo var10
   ) {
      this.bridge$countPlayersRendered = 0;
      this.bridge$countBlockEntitiesRendered = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderedEntities$v1_16_1:I",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void bridge$resetCount$v1_19_4(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, org.joml.Matrix4f var9, CallbackInfo var10
   ) {
      this.bridge$countPlayersRendered = 0;
      this.bridge$countBlockEntitiesRendered = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderedEntities$v1_16_1:I",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void bridge$resetCount$v1_20_5(
      float var1,
      long var2,
      boolean var4,
      Camera var5,
      GameRenderer var6,
      LightTexture var7,
      org.joml.Matrix4f var8,
      org.joml.Matrix4f var9,
      CallbackInfo var10
   ) {
      this.bridge$countPlayersRendered = 0;
      this.bridge$countBlockEntitiesRendered = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderedEntities$v1_16_1:I",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void lunar$resetCount$v1_21_0(
      DeltaTracker var1, boolean var2, Camera var3, GameRenderer var4, LightTexture var5, org.joml.Matrix4f var6, org.joml.Matrix4f var7, CallbackInfo var8
   ) {
      this.bridge$countPlayersRendered = 0;
      this.bridge$countBlockEntitiesRendered = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @Inject(
      method = {"renderLevel$v1_21_2"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;visibleEntityCount$v1_21_2:I",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void lunar$resetCount$v1_21_2(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      Camera var4,
      GameRenderer var5,
      LightTexture var6,
      org.joml.Matrix4f var7,
      org.joml.Matrix4f var8,
      CallbackInfo var9
   ) {
      this.bridge$countPlayersRendered = 0;
      this.bridge$countBlockEntitiesRendered = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @Inject(
      method = {"renderLevel$v1_21_4"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;visibleEntityCount$v1_21_2:I",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void lunar$resetCount$v1_21_4(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      Camera var4,
      GameRenderer var5,
      org.joml.Matrix4f var6,
      org.joml.Matrix4f var7,
      CallbackInfo var8
   ) {
      this.bridge$countPlayersRendered = 0;
      this.bridge$countBlockEntitiesRendered = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"renderLevel$v1_21_6"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;visibleEntityCount$v1_21_2:I",
         opcode = 181,
         ordinal = 0
      )}
   )
   private void lunar$resetCount$v1_21_6(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      Camera var4,
      org.joml.Matrix4f var5,
      org.joml.Matrix4f var6,
      GpuBufferSlice var7,
      Vector4f var8,
      boolean var9,
      CallbackInfo var10
   ) {
      this.bridge$countPlayersRendered = 0;
      this.bridge$countBlockEntitiesRendered = 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"renderEntity$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void bridge$incrementPlayerCount$v1_16_1(
      Entity var1, double var2, double var4, double var6, float var8, PoseStack var9, MultiBufferSource var10, CallbackInfo var11
   ) {
      if (var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI
         )
       {
         this.bridge$countPlayersRendered++;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"submitEntities$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void bridge$incrementPlayerCount$v1_21_9(PoseStack var1, LevelRenderState var2, SubmitNodeCollector var3, CallbackInfo var4) {
      this.bridge$countPlayersRendered = 0;

      for (EntityRenderState var6 : var2.entityRenderStates) {
         if (var6 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
            )
          {
            this.bridge$countPlayersRendered++;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"submitEntities$v26_1"},
      at = {@At("HEAD")}
   )
   private void bridge$incrementPlayerCount$v26_1(
      PoseStack var1, net.minecraft.client.renderer.state.level.LevelRenderState var2, SubmitNodeCollector var3, CallbackInfo var4
   ) {
      this.bridge$countPlayersRendered = 0;

      for (EntityRenderState var6 : var2.entityRenderStates) {
         if (var6 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
            )
          {
            this.bridge$countPlayersRendered++;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"onResourceManagerReload$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void impl$onResourceManagerReload(CallbackInfo var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI)this.minecraft$v1_16_1
         .gameRenderer;
      var2.bridge$setRenderTargetsWidth(this.minecraft$v1_16_1.getWindow().getWidth());
      var2.bridge$setRenderTargetsHeight(this.minecraft$v1_16_1.getWindow().getHeight());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"renderLevel$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/state/LevelRenderState;reset()V"
      )}
   )
   private void lunar$captureRenderedEntityCount(CallbackInfo var1) {
      this.bridge$renderedEntities = this.levelRenderState$v1_21_9.entityRenderStates.size();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"renderLevel$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/state/level/LevelRenderState;reset()V"
      )}
   )
   private void lunar$captureRenderedEntityCount$v26_1(CallbackInfo var1) {
      this.bridge$renderedEntities = this.levelRenderState$v26_1.entityRenderStates.size();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher;render$v1_16_1(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V"
      )}
   )
   private void lunar$countBlockEntities$v1_16_1(CallbackInfo var1) {
      this.bridge$countBlockEntitiesRendered++;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher;render$v1_16_1(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V"
      )}
   )
   private void lunar$countBlockEntities$v1_19_3(CallbackInfo var1) {
      this.bridge$countBlockEntitiesRendered++;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher;render$v1_16_1(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V"
      )}
   )
   private void lunar$countBlockEntities$v1_20_5(CallbackInfo var1) {
      this.bridge$countBlockEntitiesRendered++;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher;render$v1_16_1(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V"
      )}
   )
   private void lunar$countBlockEntities$v1_21_0(CallbackInfo var1) {
      this.bridge$countBlockEntitiesRendered++;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"renderBlockEntities$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher;render$v1_16_1(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"sodium"}
   )
   private void lunar$countBlockEntities$v1_21_2(CallbackInfo var1) {
      this.bridge$countBlockEntitiesRendered++;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"submitBlockEntities$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void lunar$countBlockEntities$v1_21_9(CallbackInfo var1) {
      this.bridge$countBlockEntitiesRendered = this.levelRenderState$v1_21_9.blockEntityRenderStates.size();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"submitBlockEntities$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$countBlockEntities$v26_1(CallbackInfo var1) {
      this.bridge$countBlockEntitiesRendered = this.levelRenderState$v26_1.blockEntityRenderStates.size();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submitEntities$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$captureRenderedEntityCount$v26_2(
      PoseStack var1, net.minecraft.client.renderer.state.level.LevelRenderState var2, SubmitNodeCollector var3, CallbackInfo var4
   ) {
      this.bridge$renderedEntities = var2.entityRenderStates.size();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @WrapOperation(
      method = {"renderLevel$v1_21_4", "renderLevel$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;collectVisibleEntities$v1_21_2(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;Ljava/util/List;)Z"
      )}
   )
   private boolean lunar$triggerGlowingEvents$1_21_5(LevelRenderer var1, Camera var2, Frustum var3, List<Entity> var4, Operation<Boolean> var5) {
      if (this.shouldShowEntityOutlines$v1_16_1()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH::new
            );
      }

      boolean var6 = (Boolean)var5.call(new Object[]{var1, var2, var3, var4});
      if (!this.shouldShowEntityOutlines$v1_16_1()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = null;
         return var6;
      } else {
         return var6
            || com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
                  != null
               && com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
                  .IORIRROIRCOROIRIIRRIIIICIOOHIR();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @WrapOperation(
      method = {"renderLevel$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;extractVisibleEntities$v1_21_9(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;Lnet/minecraft/client/DeltaTracker;Lnet/minecraft/client/renderer/state/LevelRenderState;)V"
      )}
   )
   private void lunar$triggerGlowingEvents$1_21_9(LevelRenderer var1, Camera var2, Frustum var3, DeltaTracker var4, LevelRenderState var5, Operation<Void> var6) {
      if (this.shouldShowEntityOutlines$v1_16_1()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH::new
            );
      }

      var6.call(new Object[]{var1, var2, var3, var4, var5});
      if (!this.shouldShowEntityOutlines$v1_16_1()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = null;
      } else {
         if (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
            != null) {
            var5.haveGlowingEntities = var5.haveGlowingEntities
               || com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
                  .IORIRROIRCOROIRIIRRIIIICIOOHIR();
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
               .RHHRRRRIRCRCHHRCRHHCIHIRIHOIRH();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractLevel$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;extractVisibleEntities$v26_1(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;Lnet/minecraft/client/DeltaTracker;Lnet/minecraft/client/renderer/state/level/LevelRenderState;)V"
      )}
   )
   private void lunar$triggerGlowingEvents$26_1(
      LevelRenderer var1, Camera var2, Frustum var3, DeltaTracker var4, net.minecraft.client.renderer.state.level.LevelRenderState var5, Operation<Void> var6
   ) {
      if (this.shouldShowEntityOutlines$v1_16_1()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH::new
            );
      }

      var6.call(new Object[]{var1, var2, var3, var4, var5});
      if (!this.shouldShowEntityOutlines$v1_16_1()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = null;
      } else {
         if (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
            != null) {
            var5.haveGlowingEntities$v26_1 = var5.haveGlowingEntities$v26_1
               || com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
                  .IORIRROIRCOROIRIIRRIIIICIOOHIR();
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
               .RHHRRRRIRCRCHHRCRHHCIHIRIHOIRH();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({29})
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;endOutlineBatch()V"
      )}
   )
   private void lunar$injectOutlines$1_21_5(CallbackInfo var1) {
      this.lunar$renderCustomDepthItems();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"lambda$addMainPass$2$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;endOutlineBatch()V"
      )}
   )
   private void lunar$injectOutlines$1_21_6(CallbackInfo var1) {
      this.lunar$renderCustomDepthItems();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;endOutlineBatch()V"
      )}
   )
   private void lunar$injectOutlines$1_21_9(CallbackInfo var1) {
      this.lunar$renderCustomDepthItems();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;endOutlineBatch()V"
      )}
   )
   private void lunar$injectOutlines$1_21_11(CallbackInfo var1) {
      this.lunar$renderCustomDepthItems();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"lambda$addMainPass$0$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OutlineBufferSource;endOutlineBatch()V"
      )}
   )
   private void lunar$injectOutlines$26_1(CallbackInfo var1) {
      this.lunar$renderCustomDepthItems();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 38
   )
   @Unique
   private void lunar$renderCustomDepthItems() {
      if (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
            != null
         && com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
            .IORIRROIRCOROIRIIRRIIIICIOOHIR()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32) {
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
               .RHHRRRRIRCRCHHRCRHHCIHIRIHOIRH();
         }

         OutlineBufferSource var1 = this.renderBuffers.outlineBufferSource$v1_16_1();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (var1x, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17) -> {
                     RenderType var18 = (RenderType)(
                        var17
                           ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.COIOOCOIHICCICORCHHHCIRRCIROOI
                           : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CROOIRHCRIRHHCRICOOCICHHIOIORR
                     );
                     EntityOutlineGenerator var19 = (EntityOutlineGenerator)var1.getBuffer$v1_16_1(var18);
                     CIHCCCICCIHOORHHIIORCHICRIROCI var20 = (CIHCCCICCIHOORHHIIORCHICRIROCI)var19;
                     var20.bridge$setColor$1_21_0(var13);
                     var19.addVertex$v1_21_0(var1x, var2, var3);
                     var20.bridge$setColor$1_21_0(var14);
                     var19.addVertex$v1_21_0(var4, var5, var6);
                     var20.bridge$setColor$1_21_0(var15);
                     var19.addVertex$v1_21_0(var7, var8, var9);
                     var20.bridge$setColor$1_21_0(var16);
                     var19.addVertex$v1_21_0(var10, var11, var12);
                  }
               );
         } else {
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (var1x, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17) -> {
                     net.minecraft.client.renderer.rendertype.RenderType var18 = (net.minecraft.client.renderer.rendertype.RenderType)(
                        var17
                           ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.COIOOCOIHICCICORCHHHCIRRCIROOI
                           : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CROOIRHCRIRHHCRICOOCICHHIOIORR
                     );
                     EntityOutlineGenerator var19 = (EntityOutlineGenerator)var1.getBuffer$v1_21_11(var18);
                     CIHCCCICCIHOORHHIIORCHICRIROCI var20 = (CIHCCCICCIHOORHHIIORCHICRIROCI)var19;
                     var20.bridge$setColor$1_21_0(var13);
                     var19.addVertex$v1_21_0(var1x, var2, var3);
                     var20.bridge$setColor$1_21_0(var14);
                     var19.addVertex$v1_21_0(var4, var5, var6);
                     var20.bridge$setColor$1_21_0(var15);
                     var19.addVertex$v1_21_0(var7, var8, var9);
                     var20.bridge$setColor$1_21_0(var16);
                     var19.addVertex$v1_21_0(var10, var11, var12);
                  }
               );
         }

         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = null;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submitFeatures$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$submitGlowCubes$v26_2(
      net.minecraft.client.renderer.state.level.LevelRenderState var1, SubmitNodeCollector var2, boolean var3, CallbackInfo var4
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5 = com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO;
      if (var5 != null && var5.IORIRROIRCOROIRIIRRIIIICIOOHIR()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO = null;
         PoseStack var6 = new PoseStack();
         var2.submitCustomGeometry$v1_21_11(
            var6,
            (net.minecraft.client.renderer.rendertype.RenderType)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CROOIRHCRIRHHCRICOOCICHHIOIORR,
            (var1x, var2x) -> lunar$drawGlowQuads(var5, var2x, false)
         );
         var2.submitCustomGeometry$v1_21_11(
            var6,
            (net.minecraft.client.renderer.rendertype.RenderType)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.COIOOCOIHICCICORCHHHCIRRCIROOI,
            (var1x, var2x) -> lunar$drawGlowQuads(var5, var2x, true)
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private static void lunar$drawGlowQuads(
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var0,
      VertexConsumer var1,
      boolean var2
   ) {
      var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR((var2x, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18) -> {
         if (var18 == var2) {
            var1.addVertex$v1_21_0(var2x, var3, var4).setColor$v1_21_0(var14);
            var1.addVertex$v1_21_0(var5, var6, var7).setColor$v1_21_0(var15);
            var1.addVertex$v1_21_0(var8, var9, var10).setColor$v1_21_0(var16);
            var1.addVertex$v1_21_0(var11, var12, var13).setColor$v1_21_0(var17);
         }
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 38
   )
   @WrapOperation(
      method = {"initOutline$v1_16_1"},
      at = {@At(
         value = "NEW",
         target = "(Ljava/lang/String;IIZ)Lcom/mojang/blaze3d/pipeline/TextureTarget;"
      )}
   )
   private TextureTarget lunar$modifyOutlineTarget$1_21_5(String var1, int var2, int var3, boolean var4, Operation<TextureTarget> var5) {
      TextureTarget var6 = (TextureTarget)var5.call(new Object[]{var1, var2, var3, true});
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6)
         .lunar$useMainDepth();
      return var6;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"<init>"},
      at = {@At(
         value = "NEW",
         target = "(Ljava/lang/String;IIZLcom/mojang/blaze3d/GpuFormat;)Lcom/mojang/blaze3d/pipeline/TextureTarget;"
      )}
   )
   private TextureTarget lunar$modifyOutlineTarget$26_2(String var1, int var2, int var3, boolean var4, GpuFormat var5, Operation<TextureTarget> var6) {
      TextureTarget var7 = (TextureTarget)var6.call(new Object[]{var1, var2, var3, true, var5});
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7)
         .lunar$useMainDepth();
      return var7;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"<init>"},
      at = {@At(
         value = "NEW",
         target = "(Ljava/lang/String;IILcom/mojang/renderpearl/api/GpuFormat;Lcom/mojang/renderpearl/api/GpuFormat;)Lcom/mojang/blaze3d/pipeline/TextureTarget;"
      )}
   )
   private TextureTarget lunar$modifyOutlineTarget$26_3(
      String var1, int var2, int var3, com.mojang.renderpearl.api.GpuFormat var4, com.mojang.renderpearl.api.GpuFormat var5, Operation<TextureTarget> var6
   ) {
      TextureTarget var7 = (TextureTarget)var6.call(new Object[]{var1, var2, var3, var4, var5});
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7)
         .lunar$useMainDepth();
      return var7;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapWithCondition(
      method = {"lambda$addMainPass$1$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v1_21_5;clearColorAndDepthTextures(Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   private boolean lunar$dontClearGlowingDepth$1_21_11(CommandEncoder_v1_21_5 var1, GpuTexture var2, int var3, GpuTexture var4, double var5) {
      RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearColorTexture(var2, var3);
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapWithCondition(
      method = {"lambda$addMainPass$0$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v26_1;clearColorAndDepthTextures(Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   private boolean lunar$dontClearGlowingDepth$26_1(CommandEncoder_v26_1 var1, GpuTexture var2, int var3, GpuTexture var4, double var5) {
      RenderSystem.getDevice$v26_1().createCommandEncoder().clearColorTexture$v26_1(var2, var3);
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapWithCondition(
      method = {"lambda$addMainPass$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v26_1;clearColorAndDepthTextures$v26_2(Lcom/mojang/blaze3d/textures/GpuTexture;Lorg/joml/Vector4fc;Lcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   private boolean lunar$dontClearGlowingDepth$26_2(CommandEncoder_v26_1 var1, GpuTexture var2, Vector4fc var3, GpuTexture var4, double var5) {
      RenderSystem.getDevice$v26_1().createCommandEncoder().clearColorTexture$v26_2(var2, var3);
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"executeOutline$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/CommandEncoder;createRenderPass(Ljava/util/function/Supplier;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Ljava/util/Optional;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/renderpearl/api/commands/RenderPass;"
      )}
   )
   private RenderPass lunar$modifyOutlineRenderPass$26_3(
      CommandEncoder var1,
      Supplier<String> var2,
      GpuTextureView var3,
      Optional<Vector4fc> var4,
      @org.jspecify.annotations.Nullable GpuTextureView var5,
      OptionalDouble var6,
      Operation<RenderPass> var7
   ) {
      return (RenderPass)var7.call(new Object[]{var1, var2, var3, var4, ((RenderTarget)this.targets$v1_21_2.main.get()).getDepthTextureView$v26_3(), var6});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @WrapWithCondition(
      method = {"lambda$addMainPass$1$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v1_21_5;clearColorAndDepthTextures(Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   private boolean lunar$dontClearGlowingDepth$1_21_9(CommandEncoder_v1_21_5 var1, GpuTexture var2, int var3, GpuTexture var4, double var5) {
      RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearColorTexture(var2, var3);
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @WrapWithCondition(
      method = {"lambda$addMainPass$2$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v1_21_5;clearColorAndDepthTextures(Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   private boolean lunar$dontClearGlowingDepth$1_21_6(CommandEncoder_v1_21_5 var1, GpuTexture var2, int var3, GpuTexture var4, double var5) {
      RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearColorTexture(var2, var3);
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({29})
   @WrapWithCondition(
      method = {"lambda$addMainPass$1$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/CommandEncoder_v1_21_5;clearColorAndDepthTextures(Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V"
      )}
   )
   private boolean lunar$dontClearGlowingDepth$1_21_5(CommandEncoder_v1_21_5 var1, GpuTexture var2, int var3, GpuTexture var4, double var5) {
      RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearColorTexture(var2, var3);
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @WrapOperation(
      method = {"submitEntities$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/client/renderer/state/CameraRenderState;DDDLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V"
      )}
   )
   private void lunar$enableDepthForGlowingEntities$1_21_9(
      EntityRenderDispatcher var1,
      EntityRenderState var2,
      CameraRenderState var3,
      double var4,
      double var6,
      double var8,
      PoseStack var10,
      SubmitNodeCollector var11,
      Operation<Void> var12
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHOCOICOHRCORHHOOOCIICRCIHCRCI = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var2)
         .lunar$isGlowWithDepth();
      var12.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHOCOICOHRCORHHOOOCIICRCIHCRCI = false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"submitEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;submit$v26_1(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/client/renderer/state/level/CameraRenderState;DDDLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V"
      )}
   )
   private void lunar$enableDepthForGlowingEntities$26_1(
      EntityRenderDispatcher var1,
      EntityRenderState var2,
      net.minecraft.client.renderer.state.level.CameraRenderState var3,
      double var4,
      double var6,
      double var8,
      PoseStack var10,
      SubmitNodeCollector var11,
      Operation<Void> var12
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHOCOICOHRCORHHOOOCIICRCIHCRCI = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var2)
         .lunar$isGlowWithDepth();
      var12.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHOCOICOHRCORHHOOOCIICRCIHCRCI = false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @WrapOperation(
      method = {"renderEntities$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderEntity$v1_16_1(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V"
      )}
   )
   private void lunar$enableDepthForGlowingEntities$1_21_5(
      LevelRenderer var1, Entity var2, double var3, double var5, double var7, float var9, PoseStack var10, MultiBufferSource var11, Operation<Void> var12
   ) {
      if (var11 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var13
         && com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
            != null) {
         var13.lunar$setDepthifyRenderTypesOnOutlineBufferSource(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
               .IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2
               )
         );
      }

      var12.call(new Object[]{var1, var2, var3, var5, var7, var9, var10, var11});
      if (var11 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var14
         && com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
            != null) {
         var14.lunar$setDepthifyRenderTypesOnOutlineBufferSource(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submitBlockEntities$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$countBlockEntities$v26_2(CallbackInfo var1) {
      this.bridge$countBlockEntitiesRendered = this.levelRenderState$v26_1.blockEntityRenderStates.size();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6
   )
   public boolean bridge$hasDestroyProgress(int var1, int var2, int var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         return this.destructionProgress$v1_16_1.containsKey(BlockPos.asLong(var1, var2, var3));
      } else {
         ClientLevel var4 = (ClientLevel)OHOIRHHIIHOICOHCOCICHIOHICCCOH.OHHCIORHRIIHICHIROOICRRCRHRHOC();
         return var4 != null && var4.destructionProgress$v26_2().containsKey(BlockPos.asLong(var1, var2, var3));
      }
   }
}
