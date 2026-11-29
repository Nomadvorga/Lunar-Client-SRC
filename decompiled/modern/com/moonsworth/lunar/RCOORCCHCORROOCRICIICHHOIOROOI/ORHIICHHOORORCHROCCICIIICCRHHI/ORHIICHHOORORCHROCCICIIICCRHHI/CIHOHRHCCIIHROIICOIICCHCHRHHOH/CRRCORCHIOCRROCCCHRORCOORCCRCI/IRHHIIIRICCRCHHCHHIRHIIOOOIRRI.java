package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import com.lunarclient.apollo.module.beam.Beam;
import com.lunarclient.apollo.module.beam.BeamModule;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.resource.ResourceHandle;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.client.util.HIRRCRHRCICRRCHRRIHROICHCCIRRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.DynamicGpuData;
import net.minecraft.client.renderer.FogParameters;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.DimensionSpecialEffects.SkyType;
import net.minecraft.client.renderer.DynamicGpuData.ChunkSectionInfo;
import net.minecraft.client.renderer.DynamicGpuData.IndexedDraw;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.blockentity.BeaconRenderer_v1_16_1;
import net.minecraft.client.renderer.blockentity.BeaconRenderer_v1_17_0;
import net.minecraft.client.renderer.blockentity.BeaconRenderer_v1_21_5;
import net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_21_2;
import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_21_9;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.HitboxRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.OptionsRenderState;
import net.minecraft.client.renderer.state.WindowRenderState;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.SectionPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biome.Precipitation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType.Skybox;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LevelRenderer.class})
public abstract class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Final
   @Shadow
   public RenderBuffers renderBuffers;
   @Shadow
   @Nullable
   public ClientLevel level$v1_16_1;
   @Final
   @Shadow
   public Minecraft minecraft$v1_16_1;
   @Final
   @Shadow
   public EntityRenderDispatcher entityRenderDispatcher;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private BlockOutlineRenderState lunar$blockOutlineRenderState;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private Matrix4f lunar$blockOutlineTransforms;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private boolean lunar$inMainTranslucentPass;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   private boolean lunar$inLevelPrepare$v26_3;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   private boolean lunar$inMainSolidPass$v26_3;
   @Shadow
   @Final
   public LevelRenderState levelRenderState$v26_1;
   @Shadow
   @Final
   public TextureManager textureManager$v1_16_1;
   @Shadow
   @Final
   public OptionsRenderState optionsRenderState$v26_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Shadow
   @Nullable
   public VertexBuffer starBuffer$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   @Nullable
   private com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH lunar$customSky;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   private boolean lunar$customSkiesActive;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   private boolean lunar$customSkyShown;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   private boolean lunar$hasOptiFineShaders;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private int lunar$chunksToWait;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Unique
   private boolean lunar$skipEntityOutline;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Unique
   private com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH lunar$terrainLod$v1_16_5;

   @Shadow
   protected abstract void checkPoseStack(PoseStack var1);

   @Shadow
   protected abstract void renderEndSky$v1_16_1(PoseStack var1);

   @Shadow
   protected abstract void addSkyPass$v1_21_2(FrameGraphBuilder var1, Camera var2, float var3, FogParameters var4);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void lunar$initTerrainLod$v1_16_5(CallbackInfo var1) {
      this.lunar$terrainLod$v1_16_5 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @ModifyExpressionValue(
      method = {"renderSky$v1_16_1", "renderSky$v1_17_0", "renderSky$v1_18_2", "renderSky$v1_19_3", "renderSky$v1_20_5"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/DimensionSpecialEffects$SkyType;NORMAL$v1_16_1:Lnet/minecraft/client/renderer/DimensionSpecialEffects$SkyType;"
      )}
   )
   private SkyType lunar$skyHook(SkyType var1, @Local PoseStack var2) {
      if (this.minecraft$v1_16_1.level.effects$v1_16_1().skyType() == SkyType.NORMAL$v1_16_1 && !this.lunar$customSkyShown) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OHOOHIIOOCHHOOROCCOOHIORCIIOIO();
         if (var3.isEnabled()) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.RCRRCCCHHCCHCCHOCRROROCCRHCCIH()
               .get();
            if (var4
               == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NETHER
               )
             {
               return SkyType.NONE;
            }

            if (var4
               == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.END
               )
             {
               this.renderEndSky$v1_16_1(var2);
               return SkyType.NONE;
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 34
   )
   @ModifyExpressionValue(
      method = {"lambda$addSkyPass$8$v1_21_2", "lambda$addSkyPass$9$v1_21_5", "lambda$addSkyPass$9$v1_21_6", "lambda$addSkyPass$7$v1_21_9"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/DimensionSpecialEffects$SkyType;END:Lnet/minecraft/client/renderer/DimensionSpecialEffects$SkyType;"
      )}
   )
   private SkyType lunar$skyHook$v1_12_2(SkyType var1) {
      SkyType var2 = this.minecraft$v1_16_1.level.effects$v1_16_1().skyType();
      if (var2 == SkyType.OVERWORLD$v1_21_2 && !this.lunar$isCustomSkyShown()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OHOOHIIOOCHHOOROCCOOHIORCIIOIO();
         if (var3.isEnabled()) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.RCRRCCCHHCCHCCHOCRROROCCRHCCIH()
               .get();
            if (var4
               == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.END
               )
             {
               return var2;
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 34
   )
   @Inject(
      method = {"lambda$addSkyPass$8$v1_21_2", "lambda$addSkyPass$9$v1_21_5", "lambda$addSkyPass$9$v1_21_6", "lambda$addSkyPass$7$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$skyHook$v1_12_2$nether(CallbackInfo var1) {
      if (this.minecraft$v1_16_1.level.effects$v1_16_1().skyType() == SkyType.OVERWORLD$v1_21_2 && !this.lunar$isCustomSkyShown()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OHOOHIIOOCHHOOROCCOOHIORCIIOIO();
         if (var2.isEnabled()) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.RCRRCCCHHCCHCCHOCRROROCCRHCCIH()
               .get();
            if (var3
               == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NETHER
               )
             {
               var1.cancel();
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"renderSky$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V", "renderSky$v1_17_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLjava/lang/Runnable;)V", "renderSky$v1_18_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_20_5(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      at = {@At("HEAD")}
   )
   private void lunar$updateCustomSky(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      this.lunar$customSkiesActive = var2.isEnabled() && var2.OCOCHOORIROOHCHOCCCOHIRROHICHH();
      this.lunar$customSky = this.lunar$customSkiesActive ? var2.ORHIHIRIRHCRIHHIROOOCCRRHOOHOI() : null;
      this.lunar$customSkyShown = this.lunar$customSky != null || this.lunar$customSkiesActive && var2.OOHOCHOHRRROIOOCIOHICOOIIIIIRI();
      this.lunar$hasOptiFineShaders = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
         .map(var0 -> var0.getConfig().hasShaders())
         .orElse(false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @WrapOperation(
      method = {"renderSky$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexBuffer;draw$v1_16_1(Lcom/mojang/math/Matrix4f;I)V"
      )}
   )
   private void lunar$customSkyBuffer$v1_16_1(VertexBuffer var1, com.mojang.math.Matrix4f var2, int var3, Operation<Void> var4) {
      if (this.lunar$shouldDrawVanillaSkyBuffer(var1)) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @WrapOperation(
      method = {"renderSky$v1_17_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLjava/lang/Runnable;)V", "renderSky$v1_18_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexBuffer;drawWithShader$v1_17_0(Lcom/mojang/math/Matrix4f;Lcom/mojang/math/Matrix4f;Lnet/minecraft/client/renderer/ShaderInstance;)V"
      )}
   )
   private void lunar$customSkyBuffer$v1_17_0(
      VertexBuffer var1, com.mojang.math.Matrix4f var2, com.mojang.math.Matrix4f var3, ShaderInstance var4, Operation<Void> var5
   ) {
      if (this.lunar$shouldDrawVanillaSkyBuffer(var1)) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 25
   )
   @WrapOperation(
      method = {"renderSky$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_20_5(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexBuffer;drawWithShader$v1_19_3(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lnet/minecraft/client/renderer/ShaderInstance;)V"
      )}
   )
   private void lunar$customSkyBuffer$v1_19_3(VertexBuffer var1, Matrix4f var2, Matrix4f var3, ShaderInstance var4, Operation<Void> var5) {
      if (this.lunar$shouldDrawVanillaSkyBuffer(var1)) {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"renderSky$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V", "renderSky$v1_17_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLjava/lang/Runnable;)V", "renderSky$v1_18_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_20_5(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getTimeOfDay(F)F",
         ordinal = 1
      )}
   )
   private void lunar$renderCustomSky(CallbackInfo var1, @Local PoseStack var2, @Local(argsOnly = true) float var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = this.lunar$customSky;
      if (var4 != null && !this.lunar$hasOptiFineShaders) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5 = this.lunar$createSkyRenderContext(
            var2
         );
         var5.push();
         var5.CCCRIROROCORHRRIIOCIOHRCROIOHH(90.0F, 0.0F, 1.0F, 0.0F);
         this.lunar$drawCustomSky(var4, var5);
         var5.pop();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
            .OCHHHRRCORHOOIICIROCOCIORICCOH(false);
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI()
            .RRCIORHRHORHORCRHOCOCOIHCOHOIC()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, this.lunar$getCustomSkySunAndMoonAlpha(1.0F - this.minecraft$v1_16_1.level.getRainLevel(var3)));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"renderEndSky$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$replaceEndSky(PoseStack var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = this.lunar$customSky;
      if (var3 != null && !this.lunar$hasOptiFineShaders) {
         this.lunar$drawCustomSky(var3, this.lunar$createSkyRenderContext(var1));
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @ModifyExpressionValue(
      method = {"renderSky$v1_16_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/DimensionSpecialEffects$SkyType;NORMAL$v1_16_1:Lnet/minecraft/client/renderer/DimensionSpecialEffects$SkyType;"
      )}
   )
   private SkyType lunar$customSkyWithoutVanillaSky$v1_16_1(SkyType var1, @Local PoseStack var2) {
      this.lunar$drawCustomSkyWithoutVanillaSky(var2);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 21
   )
   @Inject(
      method = {"renderSky$v1_17_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLjava/lang/Runnable;)V", "renderSky$v1_18_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Runnable;run()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void lunar$customSkyWithoutVanillaSky$v1_17_0(CallbackInfo var1, @Local(argsOnly = true) PoseStack var2) {
      this.lunar$drawCustomSkyWithoutVanillaSky(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 25
   )
   @Inject(
      method = {"renderSky$v1_20_5(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/Runnable;run()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void lunar$customSkyWithoutVanillaSky$v1_20_5(CallbackInfo var1, @Local(argsOnly = true,ordinal = 0) Matrix4f var2) {
      PoseStack var3 = new PoseStack();
      var3.mulPose$v1_20_5(var2);
      this.lunar$drawCustomSkyWithoutVanillaSky(var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   private void lunar$drawCustomSkyWithoutVanillaSky(PoseStack var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = this.lunar$customSky;
      if (var2 != null && !this.lunar$hasOptiFineShaders && this.minecraft$v1_16_1.level.effects$v1_16_1().skyType() == SkyType.NONE) {
         this.lunar$drawCustomSky(var2, this.lunar$createSkyRenderContext(var1));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR lunar$createSkyRenderContext(
      PoseStack var1
   ) {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
         )
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI()
               .RRCIORHRHORHORCRHOCOCOIHCOHOIC()
               .IORHIHRRRCCHOCIOOOHOCRICCHOIRR()
         )
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   private void lunar$drawCustomSky(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI()
         .RRCIORHRHORHORCRHOCOCOIHCOHOIC();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC();
         float var5 = var4.ROHIORHHOICIOCCRIIHICRIHOROCOH();
         float var6 = var4.CCROHIIIOCOIHRCCOOCCIRRHICIHHC();
         var4.CCCRIROROCORHRRIIOCIOHRCROIOHH(10000.0F);
         var4.RCOORCCHCORROOCRICIICHHOIOROOI(20000.0F);
         var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1);
         var4.CCCRIROROCORHRRIIOCIOHRCROIOHH(var5);
         var4.RCOORCCHCORROOCRICIICHHOIOROOI(var6);
      } else {
         var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @ModifyArg(
      method = {"renderSky$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;color4f$v1_16_1(FFFF)V",
         ordinal = 0
      )},
      index = 3
   )
   private float lunar$customSkySunAndMoonAlpha$v1_16_1(float var1) {
      return this.lunar$getCustomSkySunAndMoonAlpha(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @ModifyArg(
      method = {"renderSky$v1_17_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLjava/lang/Runnable;)V", "renderSky$v1_18_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_20_5(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderColor$v1_17_0(FFFF)V",
         ordinal = 0
      )},
      index = 3
   )
   private float lunar$customSkySunAndMoonAlpha$v1_17_0(float var1) {
      return this.lunar$getCustomSkySunAndMoonAlpha(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   private float lunar$getCustomSkySunAndMoonAlpha(float var1) {
      return this.lunar$customSkiesActive
            && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI()
               .ROOHHRORCROOHIRHCOROHCORHHOCRO()
               .RCHRICHRCRRCICIIRRCICICHOHOROR(true)
         ? 0.0F
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Unique
   private boolean lunar$shouldDrawVanillaSkyBuffer(VertexBuffer var1) {
      return !this.lunar$customSkiesActive
         || var1 != this.starBuffer$v1_16_1
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI()
            .HRCOORHIHCORHOHIRHICRRRIHCIHOR()
            .RCHRICHRCRRCICIIRRCICICHOHOROR(true);
   }

   @Unique
   private boolean lunar$isCustomSkyShown() {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      return var1.isEnabled() && var1.OCOCHOORIROOHCHOCCCOHIRROHICHH() && var1.OCCRROOOOROIHIOOOOHHHHIHIRCCOR();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 34
   )
   @ModifyExpressionValue(
      method = {"addSkyPass$v1_21_2", "addSkyPass$v1_21_6", "addSkyPass$v1_21_9"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/DimensionSpecialEffects$SkyType;NONE:Lnet/minecraft/client/renderer/DimensionSpecialEffects$SkyType;"
      )}
   )
   private SkyType lunar$addSkyPassWithoutVanillaSky$v1_21_2(SkyType var1) {
      return lunar$isCustomSkyWithoutVanillaSky() ? SkyType.END : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @ModifyExpressionValue(
      method = {"addSkyPass$v1_21_9", "addSkyPass$v26_1", "addSkyPass$v26_3"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/dimension/DimensionType$Skybox;NONE:Lnet/minecraft/world/level/dimension/DimensionType$Skybox;"
      )}
   )
   private Skybox lunar$addSkyPassWithoutVanillaSky$v1_21_11(Skybox var1) {
      return lunar$isCustomSkyWithoutVanillaSky() ? Skybox.END : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 29
   )
   @Inject(
      method = {"renderLevel$v1_21_2", "renderLevel$v1_21_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;addMainPass$v1_21_2(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/renderer/culling/Frustum;Lnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lnet/minecraft/client/renderer/FogParameters;ZZLnet/minecraft/client/DeltaTracker;Lnet/minecraft/util/profiling/ProfilerFiller;)V"
      )}
   )
   private void lunar$addSkyPassWithThickFog$v1_21_2(
      CallbackInfo var1,
      @Local FrameGraphBuilder var2,
      @Local(argsOnly = true) Camera var3,
      @Local(argsOnly = true) DeltaTracker var4,
      @Local(ordinal = 0) FogParameters var5
   ) {
      if (lunar$isCustomSkyWithoutVanillaSky()) {
         this.addSkyPass$v1_21_2(var2, var3, var4.getGameTimeDeltaPartialTick(false), var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @ModifyVariable(
      method = {"renderLevel$v1_21_6", "renderLevel$v1_21_9"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 1
   )
   private boolean lunar$addSkyPassWithThickFog$v1_21_6(boolean var1) {
      return var1 || lunar$isCustomSkyWithoutVanillaSky();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 34
   )
   @Inject(
      method = {"lambda$addSkyPass$8$v1_21_2", "lambda$addSkyPass$9$v1_21_5", "lambda$addSkyPass$9$v1_21_6", "lambda$addSkyPass$7$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$customSkyWithoutVanillaSky$v1_21_2(CallbackInfo var1) {
      lunar$renderCustomSkyWithoutVanillaSky(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @Inject(
      method = {"lambda$addSkyPass$7$v1_21_11", "lambda$addSkyPass$0$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$customSkyWithoutVanillaSky$v1_21_11(CallbackInfo var0) {
      lunar$renderCustomSkyWithoutVanillaSky(var0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"lambda$addSkyPass$0$v26_2", "lambda$addSkyPass$0$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$customSkyWithoutVanillaSky$v26_2(CallbackInfo var1) {
      lunar$renderCustomSkyWithoutVanillaSky(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Unique
   private static boolean lunar$isCustomSkyWithoutVanillaSky() {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.OHHCIORHRIIHICHIROOICRRCRHRHOC().bridge$getSkybox()
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.ORHIICHHOORORCHROCCICIIICCRHHI.NONE
         && var0.isEnabled()
         && var0.OCOCHOORIROOHCHOCCCOHIRROHICHH()
         && var0.OCCRROOOOROIHIOOOOHHHHIHIRCCOR();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Unique
   private static void lunar$renderCustomSkyWithoutVanillaSky(CallbackInfo var0) {
      if (lunar$isCustomSkyWithoutVanillaSky()) {
         var0.cancel();
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = var1.ORHIHIRIRHCRIHHIROOOCCRRHOOHOI();
         if (var2 != null) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                     new PoseStack()
                  )
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.RRCIORHRHORHORCRHOCOCOIHCOHOIC().IORHIHRRRCCHOCIOOOHOCRICCHOIRR())
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
            var1.RRCIORHRHORHORCRHOCOCOIHCOHOIC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var2);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Set;iterator()Ljava/util/Iterator;",
         ordinal = 0
      )}
   )
   private void apollo$renderBeacon$v1_16_1(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      this.apollo$renderBeacon(var1, var2, var6.position, null, -1L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Set;iterator()Ljava/util/Iterator;",
         ordinal = 0
      )}
   )
   private void apollo$renderBeacon$v1_19_3(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, Matrix4f var9, CallbackInfo var10
   ) {
      this.apollo$renderBeacon(var1, var2, var6.position, null, -1L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Set;iterator()Ljava/util/Iterator;",
         ordinal = 0
      )}
   )
   private void apollo$renderBeacon$v1_20_5(
      float var1,
      long var2,
      boolean var4,
      Camera var5,
      GameRenderer var6,
      LightTexture var7,
      Matrix4f var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local PoseStack var11
   ) {
      this.apollo$renderBeacon(var11, var1, var5.position, null, -1L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Set;iterator()Ljava/util/Iterator;",
         ordinal = 0
      )}
   )
   private void apollo$renderBeacon$v1_21_0(
      DeltaTracker var1,
      boolean var2,
      Camera var3,
      GameRenderer var4,
      LightTexture var5,
      Matrix4f var6,
      Matrix4f var7,
      CallbackInfo var8,
      @Local PoseStack var9
   ) {
      this.apollo$renderBeacon(var9, var1.getGameTimeDeltaPartialTick(true), var3.position, null, -1L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @WrapOperation(
      method = {"lambda$addMainPass$1$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderBlockEntities$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/Camera;F)V"
      )}
   )
   private void apollo$renderBeacon$v1_21_2(
      LevelRenderer var1, PoseStack var2, BufferSource var3, BufferSource var4, Camera var5, float var6, Operation<Void> var7
   ) {
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      this.apollo$renderBeacon(var2, var6, var5.position, null, -1L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 29
   )
   @WrapOperation(
      method = {"lambda$addMainPass$1$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderBlockEntities$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/Camera;F)V"
      )}
   )
   private void apollo$renderBeacon$v1_21_5(
      LevelRenderer var1, PoseStack var2, BufferSource var3, BufferSource var4, Camera var5, float var6, Operation<Void> var7
   ) {
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      this.apollo$renderBeacon(var2, var6, var5.position, null, -1L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @WrapOperation(
      method = {"lambda$addMainPass$2$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderBlockEntities$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/Camera;F)V"
      )}
   )
   private void apollo$renderBeacon$v1_21_6(
      LevelRenderer var1, PoseStack var2, BufferSource var3, BufferSource var4, Camera var5, float var6, Operation<Void> var7
   ) {
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      this.apollo$renderBeacon(var2, var6, var5.position, null, -1L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"submitBlockEntities$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;",
         ordinal = 0
      )}
   )
   private void apollo$renderBeacon$v1_21_9(
      PoseStack var1, net.minecraft.client.renderer.state.LevelRenderState var2, SubmitNodeStorage var3, CallbackInfo var4
   ) {
      long var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? this.level$v1_16_1.getGameTime$v1_21_11() : this.level$v1_16_1.getGameTime$v1_16_1();
      float var7 = this.minecraft$v1_16_1.getDeltaTracker$v1_21_2().getGameTimeDeltaPartialTick(true);
      float var8 = (float)Math.floorMod(var5, 40L) + var7;
      this.apollo$renderBeacon(var1, var8, var2.cameraRenderState.pos, var3, -1L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"submitBlockEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;",
         ordinal = 0
      )}
   )
   private void apollo$renderBeacon$v26_1(PoseStack var1, LevelRenderState var2, SubmitNodeStorage var3, CallbackInfo var4) {
      float var5 = this.minecraft$v1_16_1.getDeltaTracker$v1_21_2().getGameTimeDeltaPartialTick(true);
      float var6 = (float)Math.floorMod(var2.gameTime, 40L) + var5;
      this.apollo$renderBeacon(var1, var6, var2.cameraRenderState.pos, var3, var2.gameTime);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submitBlockEntities$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;",
         ordinal = 0
      )}
   )
   private void apollo$renderBeacon$v26_2(PoseStack var1, LevelRenderState var2, SubmitNodeCollector var3, CallbackInfo var4) {
      float var5 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)Minecraft.getInstance()
            .levelExtractor$v26_2)
         .bridge$getPartialTicks();
      float var6 = (float)Math.floorMod(var2.gameTime, 40L) + var5;
      this.apollo$renderBeacon(var1, var6, var2.cameraRenderState.pos, var3, var2.gameTime);
   }

   @Unique
   private void apollo$renderBeacon(PoseStack var1, float var2, Vec3 var3, @Nullable Object var4, long var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 38 || this.level$v1_16_1 != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(BeamModule.class)
            .ifPresent(
               var7 -> {
                  com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var7;
                  boolean var9 = false;
                  double var10 = (double)(
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getRenderDistance() * 16
                  );

                  for (Beam var13 : var8.HICIHOIHICIIHIHOIRRRIORIRHHOII().values()) {
                     ApolloBlockLocation var14 = var13.getLocation();
                     if (var3.x() <= (double)var14.getX() + var10
                        && var3.x() >= (double)var14.getX() - var10
                        && var3.z() <= (double)var14.getZ() + var10
                        && var3.z() >= (double)var14.getZ() - var10) {
                        var1.pushPose();
                        var1.translate((double)var14.getX() - var3.x, (double)var14.getY() - var3.y, (double)var14.getZ() - var3.z);
                        long var15;
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                           var15 = var5;
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                           var15 = this.level$v1_16_1.getGameTime$v1_21_11();
                        } else {
                           var15 = this.level$v1_16_1.getGameTime$v1_16_1();
                        }

                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
                           BeaconRenderer_v1_21_5.submitBeaconBeam$v1_21_9(
                              var1,
                              (SubmitNodeCollector)var4,
                              BeaconRenderer_v1_21_5.BEAM_LOCATION,
                              1.0F,
                              var2,
                              0,
                              1024,
                              var13.getColor().getRGB(),
                              0.2F,
                              0.25F
                           );
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
                           BeaconRenderer_v1_21_5.renderBeaconBeam$v1_21_5(
                              var1,
                              this.renderBuffers.bufferSource$v1_16_1(),
                              BeaconRenderer_v1_21_5.BEAM_LOCATION,
                              var2,
                              1.0F,
                              var15,
                              0,
                              1024,
                              var13.getColor().getRGB(),
                              0.2F,
                              0.25F
                           );
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
                           BeaconRenderer_v1_17_0.renderBeaconBeam$v1_21_0(
                              var1,
                              this.renderBuffers.bufferSource$v1_16_1(),
                              BeaconRenderer_v1_17_0.BEAM_LOCATION,
                              var2,
                              1.0F,
                              var15,
                              0,
                              1024,
                              var13.getColor().getRGB(),
                              0.2F,
                              0.25F
                           );
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
                           BeaconRenderer_v1_17_0.renderBeaconBeam$v1_17_0(
                              var1,
                              this.renderBuffers.bufferSource$v1_16_1(),
                              BeaconRenderer_v1_17_0.BEAM_LOCATION,
                              var2,
                              1.0F,
                              var15,
                              0,
                              1024,
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.RRCORCHCOCRHRRRIORIHHHCIRRIHRC(var13.getColor().getRGB()),
                              0.2F,
                              0.25F
                           );
                        } else {
                           BeaconRenderer_v1_16_1.renderBeaconBeam(
                              var1,
                              this.renderBuffers.bufferSource$v1_16_1(),
                              BeaconRenderer_v1_16_1.BEAM_LOCATION,
                              var2,
                              1.0F,
                              var15,
                              0,
                              1024,
                              com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.RRCORCHCOCRHRRRIORIHHHCIRRIHRC(var13.getColor().getRGB()),
                              0.2F,
                              0.25F
                           );
                        }

                        var9 = true;
                        var1.popPose();
                     }
                  }

                  if (var9 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
                     this.renderBuffers.bufferSource$v1_16_1().endBatch();
                  }
               }
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$saveViewMatrix$v1_16_1(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10,
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$saveViewMatrix$v1_18_1(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At("HEAD")}
   )
   private void lunar$saveViewMatrix$v1_19_3(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, Matrix4f var9, CallbackInfo var10
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;bufferSource$v1_16_1()Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;",
         ordinal = 0
      )}
   )
   private void lunar$saveViewMatrix$v1_20_5(
      float var1,
      long var2,
      boolean var4,
      Camera var5,
      GameRenderer var6,
      LightTexture var7,
      Matrix4f var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local PoseStack var11
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var11, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5
      );
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         var8
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;bufferSource$v1_16_1()Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;",
         ordinal = 0
      )}
   )
   private void lunar$saveViewMatrix$v1_21_0(
      DeltaTracker var1,
      boolean var2,
      Camera var3,
      GameRenderer var4,
      LightTexture var5,
      Matrix4f var6,
      Matrix4f var7,
      CallbackInfo var8,
      @Local PoseStack var9
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var9, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3
      );
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         var6
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;bufferSource$v1_16_1()Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;",
         ordinal = 0
      )}
   )
   private void lunar$saveViewMatrix$v1_21_2(
      FogParameters var1,
      DeltaTracker var2,
      Camera var3,
      ProfilerFiller var4,
      Matrix4f var5,
      Matrix4f var6,
      ResourceHandle var7,
      ResourceHandle var8,
      ResourceHandle var9,
      ResourceHandle var10,
      boolean var11,
      Frustum var12,
      ResourceHandle var13,
      CallbackInfo var14,
      @Local PoseStack var15
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var15, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3
      );
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         var5
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 29
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;bufferSource$v1_16_1()Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;",
         ordinal = 0
      )}
   )
   private void lunar$saveViewMatrix$v1_21_5(
      FogParameters var1,
      DeltaTracker var2,
      Camera var3,
      ProfilerFiller var4,
      Matrix4f var5,
      Matrix4f var6,
      ResourceHandle var7,
      ResourceHandle var8,
      boolean var9,
      Frustum var10,
      ResourceHandle var11,
      ResourceHandle var12,
      CallbackInfo var13,
      @Local PoseStack var14
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var14, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3
      );
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         var5
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"lambda$addMainPass$2$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;bufferSource$v1_16_1()Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;",
         ordinal = 0
      )}
   )
   private void lunar$saveViewMatrix$v1_21_6(
      GpuBufferSlice var1,
      DeltaTracker var2,
      Camera var3,
      ProfilerFiller var4,
      Matrix4f var5,
      ResourceHandle var6,
      ResourceHandle var7,
      boolean var8,
      Frustum var9,
      ResourceHandle var10,
      ResourceHandle var11,
      CallbackInfo var12,
      @Local PoseStack var13
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var13, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3
      );
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         var5
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;bufferSource$v1_16_1()Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;"
      )}
   )
   private void lunar$saveViewMatrix$v1_21_9(
      GpuBufferSlice var1,
      net.minecraft.client.renderer.state.LevelRenderState var2,
      ProfilerFiller var3,
      Matrix4f var4,
      ResourceHandle var5,
      ResourceHandle var6,
      boolean var7,
      Frustum var8,
      ResourceHandle var9,
      ResourceHandle var10,
      CallbackInfo var11,
      @Local PoseStack var12
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var12, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.cameraRenderState
      );
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         var4
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;bufferSource$v1_16_1()Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;"
      )}
   )
   private void lunar$saveViewMatrix$v1_21_11(
      GpuBufferSlice var1,
      net.minecraft.client.renderer.state.LevelRenderState var2,
      ProfilerFiller var3,
      Matrix4f var4,
      ResourceHandle var5,
      ResourceHandle var6,
      boolean var7,
      ResourceHandle var8,
      ResourceHandle var9,
      CallbackInfo var10,
      @Local PoseStack var11
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var11, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.cameraRenderState
      );
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         var4
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"lambda$addMainPass$0$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;bufferSource$v1_16_1()Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;"
      )}
   )
   private void lunar$saveViewMatrix$v26_1(
      GpuBufferSlice var1,
      LevelRenderState var2,
      ProfilerFiller var3,
      ChunkSectionsToRender var4,
      ResourceHandle var5,
      ResourceHandle var6,
      ResourceHandle var7,
      ResourceHandle var8,
      ResourceHandle var9,
      boolean var10,
      Matrix4fc var11,
      CallbackInfo var12,
      @Local PoseStack var13
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var13, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.cameraRenderState
      );
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         new Matrix4f(var11)
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"lambda$addMainPass$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeSolid()V"
      )}
   )
   private void lunar$saveViewMatrix$v26_2(
      GpuBufferSlice var1,
      LevelRenderState var2,
      ProfilerFiller var3,
      ChunkSectionsToRender var4,
      ResourceHandle var5,
      PreparedFrame var6,
      ResourceHandle var7,
      ResourceHandle var8,
      ResourceHandle var9,
      ResourceHandle var10,
      CallbackInfo var11
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new PoseStack(),
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.cameraRenderState
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"lambda$addMainPass$0$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;executeSolid$v26_3(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"
      )}
   )
   private void lunar$saveViewMatrix$v26_3(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new PoseStack(),
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.levelRenderState$v26_1.cameraRenderState
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyArg(
      method = {"extractLevel$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;prepareChunkRenders$v26_1(Lorg/joml/Matrix4fc;)Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;"
      )}
   )
   private Matrix4fc lunar$offsetCameraModelView$v26_1(Matrix4fc var1) {
      return (Matrix4fc)(!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         ));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyArg(
      method = {"render$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;prepareChunkRenders$v26_1(Lorg/joml/Matrix4fc;)Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;"
      )}
   )
   private Matrix4fc lunar$offsetCameraModelView$v26_2(Matrix4fc var1) {
      return (Matrix4fc)(!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         ));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"tickRain$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$addRainParticles(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      if (var2.isEnabled()
         && var2.ORHIHROOCHHIOCRHICCHCIHCICCCOH().get()
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CLEAR
         )
       {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"renderSnowAndRain$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderRainSnow(LightTexture var1, float var2, double var3, double var5, double var7, CallbackInfo var9) {
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR().isPresent()
         && !((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
               .get())
            .getConfig()
            .isWeatherEnabled()) {
         var9.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @ModifyExpressionValue(
      method = {"renderSnowAndRain$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"
      )}
   )
   private float lunar$modifyRainStrength(float var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      return var2.RHCRORHHHHHOOICIOORORRHCIHOCII(var1) ? var2.CHCCIHHOICHRCROHROHRHRRCCIIICO() : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 25
   )
   @Redirect(
      method = {"renderSnowAndRain$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/biome/Biome;getPrecipitationAt$v1_19_4(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;"
      )}
   )
   private Precipitation lunar$getPrecipitation(Biome var1, BlockPos var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      if (var3.isEnabled()) {
         return switch ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.ORHIHROOCHHIOCRHICCHCIHCICCCOH()
            .get()) {
            case NATURAL -> var1.getPrecipitationAt$v1_19_4(var2);
            case CLEAR -> Precipitation.NONE;
            case RAIN -> Precipitation.RAIN;
            case SNOW -> Precipitation.SNOW;
            default -> throw new IncompatibleClassChangeError();
         };
      } else {
         return var1.getPrecipitationAt$v1_19_4(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @ModifyExpressionValue(
      method = {"renderSnowAndRain$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/biome/Biome;getPrecipitation$v1_16_1()Lnet/minecraft/world/level/biome/Biome$Precipitation;"
      )}
   )
   private Precipitation lunar$modifyPrecipitation(Precipitation var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      if (var2.isEnabled()) {
         return switch ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.ORHIHROOCHHIOCRHICCHCIHCICCCOH()
            .get()) {
            case NATURAL -> var1;
            case CLEAR -> Precipitation.NONE;
            case RAIN -> Precipitation.RAIN;
            case SNOW -> Precipitation.SNOW;
            default -> throw new IncompatibleClassChangeError();
         };
      } else {
         return var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Redirect(
      method = {"renderSnowAndRain$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/biome/Biome;getTemperature$v1_16_1(Lnet/minecraft/core/BlockPos;)F"
      )}
   )
   private float lunar$getTemperatureAtHeight(Biome var1, BlockPos var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      if (!var3.isEnabled()) {
         return ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$getTemperature$v1_16_1(var2);
      } else {
         return switch ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.ORHIHROOCHHIOCRHICCHCIHCICCCOH()
            .get()) {
            case NATURAL, CLEAR -> ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$getTemperature$v1_16_1(var2);
            case RAIN -> 999999.0F;
            case SNOW -> 0.0F;
            default -> throw new IncompatibleClassChangeError();
         };
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10,
      max = 15
   )
   @ModifyExpressionValue(
      method = {"renderSnowAndRain$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/biome/Biome;warmEnoughToRain$v1_18_1(Lnet/minecraft/core/BlockPos;)Z"
      )}
   )
   private boolean lunar$forceRainInAllBiomes(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      if (var2.isEnabled()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.ORHIHROOCHHIOCRHICCHCIHCICCCOH()
            .get();
         if (var3
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RAIN
            )
          {
            return true;
         }

         if (var3
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SNOW
            )
          {
            return false;
         }
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @Redirect(
      method = {"renderSnowAndRain$v1_16_1"},
      require = 4,
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;color$v1_16_1(FFFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$ColorRain$v1_16(VertexConsumer var1, float var2, float var3, float var4, float var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      int var7 = var6.RRCORIOIRRORRHIOICHIHCRIHRRRHI().IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(0.0F);
      if (var6.isEnabled()) {
         var1.color$v1_16_1(
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var7),
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var7),
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var7),
            var5
         );
      } else {
         var1.color$v1_16_1(var2, var3, var4, var5);
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Redirect(
      method = {"renderSnowAndRain$v1_16_1"},
      require = 4,
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor$v1_21_0(FFFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$ColorRain$v1_21(VertexConsumer var1, float var2, float var3, float var4, float var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      int var7 = var6.RRCORIOIRRORRHIOICHIHCRIHRRRHI().IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(0.0F);
      if (var6.isEnabled()) {
         var1.setColor$v1_21_0(
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var7),
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var7),
            com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var7),
            var5
         );
      } else {
         var1.setColor$v1_21_0(var2, var3, var4, var5);
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderWorldBounds$v1_16_1(Lnet/minecraft/client/Camera;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$event3D$v1_16_1(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      try {
         RenderSystem.depthMask$v1_16_1(true);
         var1.pushPose();
         var1.last().pose$v1_16_1.setIdentity();
         var1.last().normal$v1_16_1.setIdentity();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            var2x -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                           var2x, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6, var2
                        )
                  )
         );
         var1.popPose();
      } catch (Throwable var12) {
         throw var12;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderWorldBorder$v1_17_0(Lnet/minecraft/client/Camera;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$event3D$v1_17_0(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      try {
         this.lunar$event3D$core(
            var2, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6, var1
         );
      } catch (Throwable var12) {
         throw var12;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderWorldBorder$v1_17_0(Lnet/minecraft/client/Camera;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$event3D$v1_19_3(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, Matrix4f var9, CallbackInfo var10
   ) {
      try {
         this.lunar$event3D$core(
            var2, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6, var1
         );
      } catch (Throwable var12) {
         throw var12;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderWorldBorder$v1_17_0(Lnet/minecraft/client/Camera;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$event3D$v1_20_5(
      float var1,
      long var2,
      boolean var4,
      Camera var5,
      GameRenderer var6,
      LightTexture var7,
      Matrix4f var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local PoseStack var11
   ) {
      try {
         this.lunar$event3D$core(
            var1, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5, var11
         );
      } catch (Throwable var13) {
         throw var13;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderWorldBorder$v1_17_0(Lnet/minecraft/client/Camera;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$event3D$v1_21_0(
      DeltaTracker var1,
      boolean var2,
      Camera var3,
      GameRenderer var4,
      LightTexture var5,
      Matrix4f var6,
      Matrix4f var7,
      CallbackInfo var8,
      @Local PoseStack var9
   ) {
      try {
         this.lunar$event3D$core(
            var1.getGameTimeDeltaPartialTick(true),
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3,
            var9
         );
      } catch (Throwable var11) {
         throw var11;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_2"},
      at = {@At("TAIL")}
   )
   private void lunar$event3D$v1_21_2(
      FogParameters var1,
      DeltaTracker var2,
      Camera var3,
      ProfilerFiller var4,
      Matrix4f var5,
      Matrix4f var6,
      ResourceHandle var7,
      ResourceHandle var8,
      ResourceHandle var9,
      ResourceHandle var10,
      boolean var11,
      Frustum var12,
      ResourceHandle var13,
      CallbackInfo var14,
      @Local PoseStack var15
   ) {
      try {
         this.lunar$event3D$core(
            var2.getGameTimeDeltaPartialTick(true),
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3,
            var15
         );
      } catch (Throwable var17) {
         throw var17;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 29
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_5"},
      at = {@At("TAIL")}
   )
   private void lunar$event3D$v1_21_5(
      FogParameters var1,
      DeltaTracker var2,
      Camera var3,
      ProfilerFiller var4,
      Matrix4f var5,
      Matrix4f var6,
      ResourceHandle var7,
      ResourceHandle var8,
      boolean var9,
      Frustum var10,
      ResourceHandle var11,
      ResourceHandle var12,
      CallbackInfo var13,
      @Local PoseStack var14
   ) {
      try {
         this.lunar$event3D$core(
            var2.getGameTimeDeltaPartialTick(true),
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3,
            var14
         );
      } catch (Throwable var16) {
         throw var16;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"lambda$addMainPass$2$v1_21_6"},
      at = {@At("TAIL")}
   )
   private void lunar$event3D$v1_21_6(
      GpuBufferSlice var1,
      DeltaTracker var2,
      Camera var3,
      ProfilerFiller var4,
      Matrix4f var5,
      ResourceHandle var6,
      ResourceHandle var7,
      boolean var8,
      Frustum var9,
      ResourceHandle var10,
      ResourceHandle var11,
      CallbackInfo var12,
      @Local PoseStack var13
   ) {
      try {
         this.lunar$event3D$core(
            var2.getGameTimeDeltaPartialTick(true),
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3,
            var13
         );
      } catch (Throwable var15) {
         throw var15;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_9"},
      at = {@At("TAIL")}
   )
   private void lunar$event3D$v1_21_9(
      GpuBufferSlice var1,
      net.minecraft.client.renderer.state.LevelRenderState var2,
      ProfilerFiller var3,
      Matrix4f var4,
      ResourceHandle var5,
      ResourceHandle var6,
      boolean var7,
      Frustum var8,
      ResourceHandle var9,
      ResourceHandle var10,
      CallbackInfo var11,
      @Local PoseStack var12
   ) {
      float var13 = Minecraft.getInstance().deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      this.lunar$event3D$core(
         var13,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.cameraRenderState,
         var12
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_11"},
      at = {@At("TAIL")}
   )
   private void lunar$event3D$v1_21_11(
      GpuBufferSlice var1,
      net.minecraft.client.renderer.state.LevelRenderState var2,
      ProfilerFiller var3,
      Matrix4f var4,
      ResourceHandle var5,
      ResourceHandle var6,
      boolean var7,
      ResourceHandle var8,
      ResourceHandle var9,
      CallbackInfo var10,
      @Local PoseStack var11
   ) {
      float var12 = Minecraft.getInstance().deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      this.lunar$event3D$core(
         var12,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.cameraRenderState,
         var11
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"lambda$addMainPass$0$v26_1"},
      at = {@At("TAIL")}
   )
   private void lunar$event3D$v26_1(
      GpuBufferSlice var1,
      LevelRenderState var2,
      ProfilerFiller var3,
      ChunkSectionsToRender var4,
      ResourceHandle var5,
      ResourceHandle var6,
      ResourceHandle var7,
      ResourceHandle var8,
      ResourceHandle var9,
      boolean var10,
      Matrix4fc var11,
      CallbackInfo var12,
      @Local PoseStack var13
   ) {
      float var14 = Minecraft.getInstance().deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      this.lunar$event3D$core(
         var14,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.cameraRenderState,
         var13
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"lambda$addMainPass$0$v26_2"},
      at = {@At("TAIL")}
   )
   private void lunar$event3D$v26_2(
      GpuBufferSlice var1,
      LevelRenderState var2,
      ProfilerFiller var3,
      ChunkSectionsToRender var4,
      ResourceHandle var5,
      PreparedFrame var6,
      ResourceHandle var7,
      ResourceHandle var8,
      ResourceHandle var9,
      ResourceHandle var10,
      CallbackInfo var11
   ) {
      float var12 = Minecraft.getInstance().deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      this.lunar$event3D$core(
         var12,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.cameraRenderState,
         new PoseStack()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"lambda$addMainPass$0$v26_3"},
      at = {@At("TAIL")}
   )
   private void lunar$event3D$v26_3(CallbackInfo var1) {
      float var2 = Minecraft.getInstance().deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      this.lunar$event3D$core(
         var2,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.levelRenderState$v26_1.cameraRenderState,
         new PoseStack()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Unique
   private void lunar$event3D$core(
      float var1, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2, PoseStack var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.depthMask$v1_16_1(true);
      }

      var3.pushPose();
      var3.setIdentity$v1_17_0();
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var3,
         var2x -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var2x, var2, var1
                     )
               )
      );
      var3.popPose();
      this.checkPoseStack(var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"renderHitOutline$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderHitOutline$v1_16_1(
      PoseStack var1, VertexConsumer var2, Entity var3, double var4, double var6, double var8, BlockPos var10, BlockState var11, CallbackInfo var12
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var11.getShape(
            (BlockGetter)this.level$v1_16_1, var10, CollisionContext.of(var3)
         )
         .move((double)var10.getX() - var4, (double)var10.getY() - var6, (double)var10.getZ() - var8);
      this.lunar$renderHitOutline(var1, var13, var12);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"renderHitOutline$v1_21_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderHitOutline$v1_21_2(
      PoseStack var1, VertexConsumer var2, Entity var3, double var4, double var6, double var8, BlockPos var10, BlockState var11, int var12, CallbackInfo var13
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var11.getShape(
            (BlockGetter)this.level$v1_16_1, var10, CollisionContext.of(var3)
         )
         .move((double)var10.getX() - var4, (double)var10.getY() - var6, (double)var10.getZ() - var8);
      this.lunar$renderHitOutline(var1, var14, var13);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"renderHitOutline$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderHitOutline$v1_21_9(
      PoseStack var1,
      VertexConsumer var2,
      double var3,
      double var5,
      double var7,
      net.minecraft.client.renderer.state.BlockOutlineRenderState var9,
      int var10,
      CallbackInfo var11
   ) {
      BlockPos var12 = var9.pos();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var9.shape
         .move((double)var12.getX() - var3, (double)var12.getY() - var5, (double)var12.getZ() - var7);
      this.lunar$renderHitOutline(var1, var13, var11);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Inject(
      method = {"renderHitOutline$v1_21_11"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderHitOutline$v1_21_11(
      PoseStack var1,
      VertexConsumer var2,
      double var3,
      double var5,
      double var7,
      net.minecraft.client.renderer.state.BlockOutlineRenderState var9,
      int var10,
      float var11,
      CallbackInfo var12
   ) {
      BlockPos var13 = var9.pos();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var9.shape
         .move((double)var13.getX() - var3, (double)var13.getY() - var5, (double)var13.getZ() - var7);
      this.lunar$renderHitOutline(var1, var14, var12);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"renderHitOutline$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderHitOutline$v26_1(
      PoseStack var1, VertexConsumer var2, double var3, double var5, double var7, BlockOutlineRenderState var9, int var10, float var11, CallbackInfo var12
   ) {
      BlockPos var13 = var9.pos();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var9.shape
         .move((double)var13.getX() - var3, (double)var13.getY() - var5, (double)var13.getZ() - var7);
      this.lunar$renderHitOutline(var1, var14, var12);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submitBlockOutline$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$submitBlockOutline(PoseStack var1, SubmitNodeCollector var2, LevelRenderState var3, CallbackInfo var4) {
      this.lunar$blockOutlineRenderState = var3.blockOutlineRenderState;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submitHitOutline$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderHitOutline$v26_2(
      PoseStack var1, SubmitNodeCollector var2, RenderType var3, BlockOutlineRenderState var4, int var5, float var6, boolean var7, CallbackInfo var8
   ) {
      this.lunar$blockOutlineTransforms = new Matrix4f(var1.last().pose$v1_19_3());
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().IIRHCROCRIIOHRORORCOIIIOCHCRIC().isEnabled()) {
         var8.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Unique
   private void lunar$renderHitOutline(
      PoseStack var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      CallbackInfo var3
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC var2x = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC)(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
                     ? Minecraft.getInstance().gameRenderer.renderBuffers$v26_2()
                     : Minecraft.getInstance().renderBuffers$v1_16_1()
               );
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3x = var2x.bridge$bufferSource();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var4x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3x)
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1,
                  var4x,
                  var2
               );
            }
         );
      if (var4 != null && var4.isCancelled()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"compileChunksUntil$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$beginLazyChunkLoading$v1_16_1(CallbackInfo var1, @Share("lazyAmt") LocalIntRef var2) {
      var2.set(
         ((com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
               .HRIHIOICHIIRIIIIHIRICIIHCRRHIC()
               .get())
            .getAmount()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"compileChunksUntil$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Iterator;next()Ljava/lang/Object;",
         ordinal = 0
      )},
      cancellable = true
   )
   private void lunar$applyLazyChunkLoading$v1_16_1(long var1, CallbackInfo var3, @Share("lazyAmt") LocalIntRef var4) {
      int var5 = var4.get();
      if (var5 > 1) {
         if (this.lunar$chunksToWait <= 0) {
            this.lunar$chunksToWait = var5 / 2;
         } else {
            this.lunar$chunksToWait--;
            var3.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10,
      max = 18
   )
   @Inject(
      method = {"compileChunks$v1_18_1"},
      at = {@At("HEAD")}
   )
   private void lunar$beginLazyChunkLoading$v1_18_1(CallbackInfo var1, @Share("lazyAmt") LocalIntRef var2) {
      var2.set(
         ((com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
               .HRIHIOICHIIRIIIIHIRICIIHCRRHIC()
               .get())
            .getAmount()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10,
      max = 18
   )
   @Inject(
      method = {"compileChunks$v1_18_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Iterator;next()Ljava/lang/Object;",
         ordinal = 1
      )},
      cancellable = true
   )
   private void lunar$applyLazyChunkLoading$v1_18_1(Camera var1, CallbackInfo var2, @Share("lazyAmt") LocalIntRef var3) {
      int var4 = var3.get();
      if (var4 > 1) {
         if (this.lunar$chunksToWait <= 0) {
            this.lunar$chunksToWait = var4 / 2;
         } else {
            this.lunar$chunksToWait--;
            this.minecraft$v1_16_1.getProfiler$v1_16_1().pop();
            var2.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 38
   )
   @Inject(
      method = {"compileSections$v1_20_2"},
      at = {@At("HEAD")}
   )
   private void lunar$beginLazyChunkLoading$v1_20_2(CallbackInfo var1, @Share("lazyAmt") LocalIntRef var2, @Share("sections") LocalIntRef var3) {
      var2.set(
         ((com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
               .HRIHIOICHIIRIIIIHIRICIIHCRRHIC()
               .get())
            .getAmount()
      );
      var3.set(24);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 38
   )
   @Inject(
      method = {"compileSections$v1_20_2"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Iterator;next()Ljava/lang/Object;",
         ordinal = 1
      )},
      cancellable = true
   )
   private void lunar$applyLazyChunkLoading$v1_20_2(Camera var1, CallbackInfo var2, @Share("lazyAmt") LocalIntRef var3, @Share("sections") LocalIntRef var4) {
      int var5 = var4.get();
      if (var5 > 0) {
         var4.set(var5 - 1);
      } else {
         int var6 = var3.get();
         if (var6 > 1) {
            if (this.lunar$chunksToWait <= 0) {
               this.lunar$chunksToWait = var6;
            } else {
               this.lunar$chunksToWait--;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                  this.minecraft$v1_16_1.getProfiler$v1_16_1().pop();
               }

               var2.cancel();
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1", "renderLevel$v1_19_3", "renderLevel$v1_20_5", "renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getEntity$v1_16_1()Lnet/minecraft/world/entity/Entity;",
         slice = "entities"
      )}
   )
   private Entity lunar$rewindRenderPlayer$getEntity$v1_16_1(Camera var1, Operation<Entity> var2) {
      return (Entity)(com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR()
         ? Minecraft.getInstance().player
         : (Entity)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1", "renderLevel$v1_19_3", "renderLevel$v1_20_5", "renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getEntity$v1_16_1()Lnet/minecraft/world/entity/Entity;",
         slice = "entities",
         ordinal = 3
      )}
   )
   private Entity lunar$rewindRenderPlayer$passPlayer$v1_16_1(Camera var1, Operation<Entity> var2) {
      return (Entity)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.HCCRCIHCIORCOHIICRCOIHICOIICOR().IOCIOHCCORHOROHOCIORIORHORRHCI())
         ? Minecraft.getInstance().player
         : (Entity)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 34
   )
   @WrapOperation(
      method = {"collectVisibleEntities$v1_21_2", "extractVisibleEntities$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getEntity$v1_16_1()Lnet/minecraft/world/entity/Entity;"
      )}
   )
   private Entity lunar$rewindRenderPlayer$getEntity$v1_21_2(Camera var1, Operation<Entity> var2) {
      return (Entity)(com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR()
         ? Minecraft.getInstance().player
         : (Entity)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @WrapOperation(
      method = {"extractVisibleEntities$v1_21_9", "extractVisibleEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;entity$v1_21_11()Lnet/minecraft/world/entity/Entity;"
      )}
   )
   private Entity lunar$rewindRenderPlayer$getEntity$v1_21_11(Camera var1, Operation<Entity> var2) {
      return (Entity)(com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR()
         ? Minecraft.getInstance().player
         : (Entity)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 34
   )
   @WrapOperation(
      method = {"collectVisibleEntities$v1_21_2", "extractVisibleEntities$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getEntity$v1_16_1()Lnet/minecraft/world/entity/Entity;",
         ordinal = 3
      )}
   )
   private Entity lunar$rewindRenderPlayer$passPlayer$v1_21_2(Camera var1, Operation<Entity> var2) {
      return (Entity)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.HCCRCIHCIORCOHIICRCOIHICOIICOR().IOCIOHCCORHOROHOCIORIORHORRHCI())
         ? Minecraft.getInstance().player
         : (Entity)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @WrapOperation(
      method = {"extractVisibleEntities$v1_21_9", "extractVisibleEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;entity$v1_21_11()Lnet/minecraft/world/entity/Entity;",
         ordinal = 3
      )}
   )
   private Entity lunar$rewindRenderPlayer$passPlayer$v1_21_11(Camera var1, Operation<Entity> var2) {
      return (Entity)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.HCCRCIHCIORCOHIICRCOIHICOIICOR().IOCIOHCCORHOROHOCIORIORHORRHCI())
         ? Minecraft.getInstance().player
         : (Entity)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1", "renderLevel$v1_19_3", "renderLevel$v1_20_5", "renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;isDetached()Z",
         slice = "entities"
      )}
   )
   private boolean lunar$rewindRenderPlayer$isDetached$v1_16_1(Camera var1, Operation<Boolean> var2) {
      return com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR() ? true : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 38
   )
   @WrapOperation(
      method = {"collectVisibleEntities$v1_21_2", "extractVisibleEntities$v1_21_9", "extractVisibleEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;isDetached()Z",
         slice = "entities"
      )}
   )
   private boolean lunar$rewindRenderPlayer$isDetached$v1_21_2(Camera var1, Operation<Boolean> var2) {
      return com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR() ? true : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;mapEntityLists:Ljava/util/Map;",
         shift = Shift.BEFORE,
         ordinal = 2
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      present = {"optifine"}
   )
   private void lunar$onEntityRendering$v1_16_1$optifine(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      Vec3 var11 = var6.position;
      this.lunar$entityRenderingEvent(
         var1,
         var2,
         var11.x(),
         var11.y(),
         var11.z(),
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.renderBuffers
            .bufferSource$v1_16_1()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"},
      available = @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   )
   private void lunar$onEntityRendering$v1_16_1(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      Vec3 var11 = var6.position;
      this.lunar$entityRenderingEvent(
         var1,
         var2,
         var11.x(),
         var11.y(),
         var11.z(),
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.renderBuffers
            .bufferSource$v1_16_1()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   private void lunar$onEntityRendering$v1_19_3(
      PoseStack var1,
      float var2,
      long var3,
      boolean var5,
      Camera var6,
      GameRenderer var7,
      LightTexture var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local(ordinal = 0) double var11,
      @Local(ordinal = 1) double var13,
      @Local(ordinal = 2) double var15,
      @Local(ordinal = 0) BufferSource var17
   ) {
      this.lunar$entityRenderingEvent(
         var1,
         var2,
         var11,
         var13,
         var15,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var17
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   private void lunar$onEntityRendering$v1_20_5(
      float var1,
      long var2,
      boolean var4,
      Camera var5,
      GameRenderer var6,
      LightTexture var7,
      Matrix4f var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local PoseStack var11,
      @Local(ordinal = 0) double var12,
      @Local(ordinal = 1) double var14,
      @Local(ordinal = 2) double var16,
      @Local(ordinal = 0) BufferSource var18
   ) {
      this.lunar$entityRenderingEvent(
         var11,
         var1,
         var12,
         var14,
         var16,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var18
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   private void lunar$onEntityRendering$v1_21_0(
      DeltaTracker var1,
      boolean var2,
      Camera var3,
      GameRenderer var4,
      LightTexture var5,
      Matrix4f var6,
      Matrix4f var7,
      CallbackInfo var8,
      @Local PoseStack var9,
      @Local(ordinal = 0) double var10,
      @Local(ordinal = 1) double var12,
      @Local(ordinal = 2) double var14,
      @Local(ordinal = 0) BufferSource var16
   ) {
      this.lunar$entityRenderingEvent(
         var9,
         var1.getGameTimeDeltaPartialTick(true),
         var10,
         var12,
         var14,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var16
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"renderEntities$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   private void lunar$onEntityRendering$v1_21_2(
      PoseStack var1,
      BufferSource var2,
      Camera var3,
      DeltaTracker var4,
      List<Entity> var5,
      CallbackInfo var6,
      @Local(ordinal = 0) double var7,
      @Local(ordinal = 1) double var9,
      @Local(ordinal = 2) double var11
   ) {
      this.lunar$entityRenderingEvent(
         var1,
         var4.getGameTimeDeltaPartialTick(true),
         var7,
         var9,
         var11,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var2
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"submitEntities$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   private void lunar$onEntityRendering$v1_21_9(
      PoseStack var1,
      net.minecraft.client.renderer.state.LevelRenderState var2,
      SubmitNodeCollector var3,
      CallbackInfo var4,
      @Local(ordinal = 0) double var5,
      @Local(ordinal = 1) double var7,
      @Local(ordinal = 2) double var9
   ) {
      float var11 = Minecraft.instance.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      this.lunar$entityRenderingEvent(var1, var11, var5, var7, var9, null);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"submitEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   private void lunar$onEntityRendering$v26_1(
      PoseStack var1,
      LevelRenderState var2,
      SubmitNodeCollector var3,
      CallbackInfo var4,
      @Local(ordinal = 0) double var5,
      @Local(ordinal = 1) double var7,
      @Local(ordinal = 2) double var9
   ) {
      float var11 = Minecraft.instance.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      this.lunar$entityRenderingEvent(var1, var11, var5, var7, var9, null);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"lambda$addMainPass$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeSolid()V"
      )}
   )
   private void lunar$onEntityRendering$v26_2(CallbackInfo var1, @Local LevelRenderState var2) {
      PoseStack var3 = new PoseStack();
      float var4 = Minecraft.instance.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      Vec3 var5 = var2.cameraRenderState.pos;
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var3
         )
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderBuffers().bridge$bufferSource())
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      var6.RROROHHIOCRCIRRRHOIIIOROCCIHCO();
      this.lunar$entityRenderingEvent(var3, var4, var5.x, var5.y, var5.z, null);
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_OPAQUE, var6);
      var6.OOIHHCOCHIRCORROCORHCRCHCICOOI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"lambda$addMainPass$0$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/CommandEncoder;createRenderPass(Ljava/util/function/Supplier;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Ljava/util/Optional;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/renderpearl/api/commands/RenderPass;"
      )}
   )
   private void lunar$onEntityRendering$v26_3(CallbackInfo var1) {
      PoseStack var2 = new PoseStack();
      float var3 = Minecraft.instance.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      Vec3 var4 = this.levelRenderState$v26_1.cameraRenderState.pos;
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
         )
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderBuffers().bridge$bufferSource())
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      var5.RROROHHIOCRCIRRRHOIIIOROCCIHCO();
      this.lunar$entityRenderingEvent(var2, var3, var4.x, var4.y, var4.z, null);
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_OPAQUE, var5);
      var5.OOIHHCOCHIRCORROCORHCRCHCICOOI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"executeOit$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;executeDepthBoundsCull$v26_3()V"
      )}
   )
   private void lunar$flushOitDeferredDraws$v26_3(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.flush();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submitFeatures$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$prepareClientEntities$v26_2(LevelRenderState var1, SubmitNodeCollector var2, boolean var3, CallbackInfo var4) {
      PoseStack var5 = new PoseStack();
      float var6 = Minecraft.instance.deltaTracker$v1_21_2.getGameTimeDeltaPartialTick(true);
      Vec3 var7 = var1.cameraRenderState.pos;
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var8 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5
         )
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .ORHIICHHOORORCHROCCICIIICCRHHI(var6)
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var8, var7.x, var7.y, var7.z
               )
         );
   }

   @Unique
   private void lunar$entityRenderingEvent(
      PoseStack var1,
      float var2,
      double var3,
      double var5,
      double var7,
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var9
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var10 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1
         )
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .ORHIICHHOORORCHROCCICIIICCRHHI(var2)
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)(var9
                  != null
               ? var9
               : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderBuffers().bridge$bufferSource())
         )
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var10, var3, var5, var7
               )
         );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 40) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCOCHORHCRCROHCICCHIIRCHCOIIR.class, () -> new OOCOCHORHCRCROHCICCHIIRCHCOIIR(var10, var3, var5, var7));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"destroyBlockProgress$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$sendBlockBreakProgress(int var1, BlockPos var2, int var3, CallbackInfo var4) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var2, var3
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 11
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V",
            shift = Shift.AFTER
         )
      )},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V",
         shift = Shift.AFTER
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_17_0(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      try {
         this.lunar$triggerTurboEntitiesRendering();
      } catch (Throwable var12) {
         throw var12;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V",
         shift = Shift.AFTER
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_19_pre(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, com.mojang.math.Matrix4f var9, CallbackInfo var10
   ) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var11.COICOROHCHROOOHHIRCRCRHRCORCHI() != null) {
            var11.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
               );
         }
      } catch (Throwable var12) {
         throw var12;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V",
         shift = Shift.AFTER
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_19_3(
      PoseStack var1, float var2, long var3, boolean var5, Camera var6, GameRenderer var7, LightTexture var8, Matrix4f var9, CallbackInfo var10
   ) {
      try {
         this.lunar$triggerTurboEntitiesRendering();
      } catch (Throwable var12) {
         throw var12;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V",
         shift = Shift.AFTER
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_20_5(
      float var1, long var2, boolean var4, Camera var5, GameRenderer var6, LightTexture var7, Matrix4f var8, Matrix4f var9, CallbackInfo var10
   ) {
      try {
         this.lunar$triggerTurboEntitiesRendering();
      } catch (Throwable var12) {
         throw var12;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V",
         shift = Shift.AFTER
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_21_0(
      DeltaTracker var1, boolean var2, Camera var3, GameRenderer var4, LightTexture var5, Matrix4f var6, Matrix4f var7, CallbackInfo var8
   ) {
      try {
         this.lunar$triggerTurboEntitiesRendering();
      } catch (Throwable var10) {
         throw var10;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @Inject(
      method = {"renderEntities$v1_21_2"},
      at = {@At("RETURN")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_21_2(PoseStack var1, BufferSource var2, Camera var3, DeltaTracker var4, List<Entity> var5, CallbackInfo var6) {
      try {
         this.lunar$triggerTurboEntitiesRendering();
      } catch (Throwable var8) {
         throw var8;
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private void lunar$triggerTurboEntitiesRendering() {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IRIRIHOHHHIOICICHHICOHROHRCOII();
      if (var1.IRCCRHHCOHICHIOCOCRHOOHIHICCCC()) {
         var1.COICOROHCHROOOHHIRCRCRHRCORCHI()
            .RCOORCCHCORROOCRICIICHHOIOROOI(
               com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 29
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endLastBatch$v1_17_0()V",
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_21_5(
      FogParameters var1,
      DeltaTracker var2,
      Camera var3,
      ProfilerFiller var4,
      Matrix4f var5,
      Matrix4f var6,
      ResourceHandle var7,
      ResourceHandle var8,
      boolean var9,
      Frustum var10,
      ResourceHandle var11,
      ResourceHandle var12,
      CallbackInfo var13
   ) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var14.COICOROHCHROOOHHIRCRCRHRCORCHI() != null) {
            var14.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
               );
         }
      } catch (Throwable var15) {
         throw var15;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"lambda$addMainPass$2$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endLastBatch$v1_17_0()V",
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_21_6(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.COICOROHCHROOOHHIRCRCRHRCORCHI() != null) {
            var2.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
               );
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endLastBatch$v1_17_0()V",
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_21_9(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.COICOROHCHROOOHHIRCRCRHRCORCHI() != null) {
            var2.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
               );
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @Inject(
      method = {"lambda$addMainPass$1$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endLastBatch$v1_17_0()V",
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v1_21_11(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.COICOROHCHROOOHHIRCRCRHRCORCHI() != null) {
            var2.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
               );
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"lambda$addMainPass$0$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;renderTranslucentFeatures$v26_1()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v26_1(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.COICOROHCHROOOHHIRCRCRHRCORCHI() != null) {
            var2.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
               );
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"lambda$addMainPass$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeTranslucent()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v26_2(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.COICOROHCHROOOHHIRCRCRHRCORCHI() != null) {
            var2.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
               );
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"render$v26_2", "render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;prepareFrame$v26_2(Lnet/minecraft/client/renderer/SubmitNodeStorage;)Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;",
         shift = Shift.AFTER
      )}
   )
   private void lunar$startOffscreenStage(CallbackInfo var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_OFFSCREEN);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapMethod(
      method = {"render$v26_2"}
   )
   private void lunar$markLevelRender$v26_2(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      CameraRenderState var4,
      Matrix4fc var5,
      GpuBufferSlice var6,
      Vector4f var7,
      boolean var8,
      Operation<Void> var9
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRIOIIHCIOCHCOIOROHRCOCHHHRIIO(
         true
      );

      try {
         var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      } finally {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRIOIIHCIOCHCOIOROHRCOCHHHRIIO(
            false
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapMethod(
      method = {"render$v26_3"}
   )
   private void lunar$markLevelRender$v26_3(
      GraphicsResourceAllocator var1,
      boolean var2,
      CameraRenderState var3,
      com.mojang.renderpearl.api.buffers.GpuBufferSlice var4,
      Vector4f var5,
      boolean var6,
      boolean var7,
      Operation<Void> var8
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRIOIIHCIOCHCOIOROHRCOCHHHRIIO(
         true
      );

      try {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      } finally {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRIOIIHCIOCHCOIOROHRCOCHHHRIIO(
            false
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 32
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1", "renderLevel$v1_19_3", "renderLevel$v1_20_5", "renderLevel$v1_21_0", "lambda$addMainPass$1$v1_21_2", "lambda$addMainPass$1$v1_21_5", "lambda$addMainPass$2$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch$v1_16_1(Lnet/minecraft/client/renderer/RenderType;)V"
      )}
   )
   private void lunar$startOpaqueStage(BufferSource var1, net.minecraft.client.renderer.RenderType var2, Operation<Void> var3) {
      com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RCOORCCHCORROOCRICIICHHOIOROOI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC();
      if (var4.RICCROIRHRORRHOCIOHCHOHRCHCRCR()) {
         var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_OPAQUE, this.lunar$createDrainRenderContext()
         );
      }

      var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer$v1_16_1(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDD)V",
         ordinal = 0
      )}
   )
   private void lunar$prepareTerrain$v1_16_5(CallbackInfo var1) {
      this.lunar$terrainLod$v1_16_5
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((TextureAtlas)this.minecraft$v1_16_1.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer$v1_17_0(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLcom/mojang/math/Matrix4f;)V",
         ordinal = 0
      )}
   )
   private void lunar$prepareTerrain$v1_17_0(CallbackInfo var1) {
      this.lunar$terrainLod$v1_16_5
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((TextureAtlas)this.minecraft$v1_16_1.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 18
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer$v1_19_3(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V",
         ordinal = 0
      )}
   )
   private void lunar$prepareTerrain$v1_19_3(CallbackInfo var1) {
      this.lunar$terrainLod$v1_16_5
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((TextureAtlas)this.minecraft$v1_16_1.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSectionLayer$v1_20_2(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V",
         ordinal = 0
      )}
   )
   private void lunar$prepareTerrain$v1_20_2(CallbackInfo var1) {
      this.lunar$terrainLod$v1_16_5
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((TextureAtlas)this.minecraft$v1_16_1.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 29
   )
   @Inject(
      method = {"renderLevel$v1_20_5", "renderLevel$v1_21_0", "lambda$addMainPass$1$v1_21_2", "lambda$addMainPass$1$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSectionLayer$v1_20_5(Lnet/minecraft/client/renderer/RenderType;DDDLorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V",
         ordinal = 0
      )}
   )
   private void lunar$prepareTerrain$v1_20_5(CallbackInfo var1) {
      this.lunar$terrainLod$v1_16_5
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((TextureAtlas)this.minecraft$v1_16_1.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @Inject(
      method = {"lambda$addMainPass$2$v1_21_6", "lambda$addMainPass$1$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;renderGroup$v1_21_6(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayerGroup;)V",
         ordinal = 0
      )}
   )
   private void lunar$prepareTerrain$v1_21_6(CallbackInfo var1) {
      this.lunar$terrainLod$v1_16_5
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR((TextureAtlas)this.minecraft$v1_16_1.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 7
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer$v1_16_1(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDD)V"
      )}
   )
   private void lunar$drainTranslucentSubmits$v1_16_1(
      LevelRenderer var1, net.minecraft.client.renderer.RenderType var2, PoseStack var3, double var4, double var6, double var8, Operation<Void> var10
   ) {
      if (var2 == net.minecraft.client.renderer.RenderType.translucent$v1_16_1()) {
         this.lunar$drainTranslucentSubmits();
      }

      var10.call(new Object[]{var1, var2, var3, var4, var6, var8});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer$v1_17_0(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLcom/mojang/math/Matrix4f;)V"
      )}
   )
   private void lunar$drainTranslucentSubmits$v1_17_0(
      LevelRenderer var1,
      net.minecraft.client.renderer.RenderType var2,
      PoseStack var3,
      double var4,
      double var6,
      double var8,
      com.mojang.math.Matrix4f var10,
      Operation<Void> var11
   ) {
      if (var2 == net.minecraft.client.renderer.RenderType.translucent$v1_16_1()) {
         this.lunar$drainTranslucentSubmits();
      }

      var11.call(new Object[]{var1, var2, var3, var4, var6, var8, var10});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 18
   )
   @WrapOperation(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderChunkLayer$v1_19_3(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V"
      )}
   )
   private void lunar$drainTranslucentSubmits$v1_19_3(
      LevelRenderer var1,
      net.minecraft.client.renderer.RenderType var2,
      PoseStack var3,
      double var4,
      double var6,
      double var8,
      Matrix4f var10,
      Operation<Void> var11
   ) {
      if (var2 == net.minecraft.client.renderer.RenderType.translucent$v1_16_1()) {
         this.lunar$drainTranslucentSubmits();
      }

      var11.call(new Object[]{var1, var2, var3, var4, var6, var8, var10});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @WrapOperation(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSectionLayer$v1_20_2(Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack;DDDLorg/joml/Matrix4f;)V"
      )}
   )
   private void lunar$drainTranslucentSubmits$v1_20_2(
      LevelRenderer var1,
      net.minecraft.client.renderer.RenderType var2,
      PoseStack var3,
      double var4,
      double var6,
      double var8,
      Matrix4f var10,
      Operation<Void> var11
   ) {
      if (var2 == net.minecraft.client.renderer.RenderType.translucent$v1_16_1()) {
         this.lunar$drainTranslucentSubmits();
      }

      var11.call(new Object[]{var1, var2, var3, var4, var6, var8, var10});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 29
   )
   @WrapOperation(
      method = {"renderLevel$v1_20_5", "renderLevel$v1_21_0", "lambda$addMainPass$1$v1_21_2", "lambda$addMainPass$1$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSectionLayer$v1_20_5(Lnet/minecraft/client/renderer/RenderType;DDDLorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private void lunar$drainTranslucentSubmits$v1_20_5(
      LevelRenderer var1,
      net.minecraft.client.renderer.RenderType var2,
      double var3,
      double var5,
      double var7,
      Matrix4f var9,
      Matrix4f var10,
      Operation<Void> var11
   ) {
      if (var2 == net.minecraft.client.renderer.RenderType.translucent$v1_16_1()) {
         this.lunar$drainTranslucentSubmits();
      }

      var11.call(new Object[]{var1, var2, var3, var5, var7, var9, var10});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @WrapOperation(
      method = {"lambda$addMainPass$2$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;renderGroup$v1_21_6(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayerGroup;)V"
      )}
   )
   private void lunar$drainTranslucentSubmits$v1_21_6(ChunkSectionsToRender var1, ChunkSectionLayerGroup var2, Operation<Void> var3) {
      if (var2 == ChunkSectionLayerGroup.TRANSLUCENT) {
         this.lunar$drainTranslucentSubmits();
      }

      var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Unique
   private void lunar$drainTranslucentSubmits() {
      com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RCOORCCHCORROOCRICIICHHOIOROOI var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC();
      var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_TRANSLUCENT, this.lunar$createDrainRenderContext()
      );
      var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.POST_RENDER);
      this.renderBuffers.bufferSource$v1_16_1().endBatch();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"lambda$addMainPass$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeTranslucent()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void lunar$drainTranslucentSubmits$v26_2(CallbackInfo var1) {
      com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RCOORCCHCORROOCRICIICHHOIOROOI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var3 = this.lunar$createDrainRenderContext();
      var3.RROROHHIOCRCIRRRHOIIIOROCCIHCO();
      var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_TRANSLUCENT, var3);
      var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.POST_RENDER);
      var3.OOIHHCOCHIRCORROCORHCRCHCICOOI();
   }

   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR lunar$createDrainRenderContext() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
               new PoseStack()
            )
         )
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderBuffers().bridge$bufferSource())
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"lambda$addMainPass$0$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;executeClassicTransparency$v26_3(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void lunar$drainTranslucentSubmits$v26_3(CallbackInfo var1) {
      com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RCOORCCHCORROOCRICIICHHOIOROOI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HCCRCOCCCOHCOOHROICIOOCIOIOCHC();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var3 = this.lunar$createDrainRenderContext();
      var3.RROROHHIOCRCIRRRHOIIIOROCCIHCO();
      var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RENDERING_TRANSLUCENT, var3);
      var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.client.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.POST_RENDER);
      var3.OOIHHCOCHIRCORROCORHCRCHCICOOI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"executeClassicTransparency$v26_3", "executeOit$v26_3"},
      at = {@At("HEAD")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboEntitiesRendering$v26_3(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.COICOROHCHROOOHHIRCRCRHRCORCHI() != null) {
            var2.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ENTITIES
               );
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"lambda$addMainPass$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeTranslucent()V",
         ordinal = 0
      )}
   )
   private void lunar$markMainTranslucentPass$v26_2(PreparedFrame var1, Operation<Void> var2) {
      this.lunar$inMainTranslucentPass = true;

      try {
         var2.call(new Object[]{var1});
      } finally {
         this.lunar$inMainTranslucentPass = false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;prepareFrame$v26_2(Lnet/minecraft/client/renderer/SubmitNodeStorage;)Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;"
      )}
   )
   private PreparedFrame lunar$markLevelPrepare$v26_3(FeatureRenderDispatcher var1, SubmitNodeStorage var2, Operation<PreparedFrame> var3) {
      this.lunar$inLevelPrepare$v26_3 = true;

      PreparedFrame var4;
      try {
         var4 = (PreparedFrame)var3.call(new Object[]{var1, var2});
      } finally {
         this.lunar$inLevelPrepare$v26_3 = false;
      }

      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"lambda$addMainPass$0$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;executeSolid$v26_3(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"
      )}
   )
   private void lunar$markMainSolidPass$v26_3(LevelRenderer var1, ChunkSectionsToRender var2, PreparedFrame var3, RenderPass var4, Operation<Void> var5) {
      this.lunar$inMainSolidPass$v26_3 = true;

      try {
         var5.call(new Object[]{var1, var2, var3, var4});
      } finally {
         this.lunar$inMainSolidPass$v26_3 = false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboEntities$v1_16_1(
      PoseStack var1,
      float var2,
      long var3,
      boolean var5,
      Camera var6,
      GameRenderer var7,
      LightTexture var8,
      com.mojang.math.Matrix4f var9,
      CallbackInfo var10,
      @Local(ordinal = 0) double var11,
      @Local(ordinal = 1) double var13,
      @Local(ordinal = 2) double var15
   ) {
      this.lunar$renderTurboEntities(var1, var11, var13, var15, this.level$v1_16_1.getGameTime$v1_16_1());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboEntities$v1_19_3(
      PoseStack var1,
      float var2,
      long var3,
      boolean var5,
      Camera var6,
      GameRenderer var7,
      LightTexture var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local(ordinal = 0) double var11,
      @Local(ordinal = 1) double var13,
      @Local(ordinal = 2) double var15
   ) {
      this.lunar$renderTurboEntities(var1, var11, var13, var15, this.level$v1_16_1.getGameTime$v1_16_1());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboEntities$v1_20_5(
      float var1,
      long var2,
      boolean var4,
      Camera var5,
      GameRenderer var6,
      LightTexture var7,
      Matrix4f var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local PoseStack var11,
      @Local(ordinal = 0) double var12,
      @Local(ordinal = 1) double var14,
      @Local(ordinal = 2) double var16
   ) {
      this.lunar$renderTurboEntities(var11, var12, var14, var16, this.level$v1_16_1.getGameTime$v1_16_1());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;",
         shift = Shift.BEFORE,
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboEntities$v1_21_0(
      DeltaTracker var1,
      boolean var2,
      Camera var3,
      GameRenderer var4,
      LightTexture var5,
      Matrix4f var6,
      Matrix4f var7,
      CallbackInfo var8,
      @Local PoseStack var9,
      @Local(ordinal = 0) double var10,
      @Local(ordinal = 1) double var12,
      @Local(ordinal = 2) double var14
   ) {
      this.lunar$renderTurboEntities(var9, var10, var12, var14, this.level$v1_16_1.getGameTime$v1_16_1());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"renderEntities$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboEntities$v1_21_2(
      PoseStack var1,
      BufferSource var2,
      Camera var3,
      DeltaTracker var4,
      List<Entity> var5,
      CallbackInfo var6,
      @Local(ordinal = 0) double var7,
      @Local(ordinal = 1) double var9,
      @Local(ordinal = 2) double var11
   ) {
      this.lunar$renderTurboEntities(var1, var7, var9, var11, this.level$v1_16_1.getGameTime$v1_16_1());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"submitEntities$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboEntities$v1_21_9(
      PoseStack var1,
      net.minecraft.client.renderer.state.LevelRenderState var2,
      SubmitNodeCollector var3,
      CallbackInfo var4,
      @Local(ordinal = 0) double var5,
      @Local(ordinal = 1) double var7,
      @Local(ordinal = 2) double var9
   ) {
      this.lunar$renderTurboEntities(
         var1,
         var5,
         var7,
         var9,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? this.level$v1_16_1.getGameTime$v1_21_11() : this.level$v1_16_1.getGameTime$v1_16_1()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"submitEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboEntities$v1_21_9(
      PoseStack var1,
      LevelRenderState var2,
      SubmitNodeCollector var3,
      CallbackInfo var4,
      @Local(ordinal = 0) double var5,
      @Local(ordinal = 1) double var7,
      @Local(ordinal = 2) double var9
   ) {
      this.lunar$renderTurboEntities(var1, var5, var7, var9, var2.gameTime);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Unique
   private void lunar$renderTurboEntities(PoseStack var1, double var2, double var4, double var6, long var8) {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IRIRIHOHHHIOICICHHICOHROHRCOII();
      if (var10.IRCCRHHCOHICHIOCOCRHOOHIHICCCC()) {
         var10.OIORIORCRRRICCCOOHIRIHIIOOCIRH()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1,
               var2,
               var4,
               var6,
               var8
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 38
   )
   @Inject(
      method = {"allChanged$v1_16_1"},
      at = {@At("RETURN")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$rebuildAllTurboSections(CallbackInfo var1) {
      if (this.level$v1_16_1 != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IRIRIHOHHHIOICICHHICOHROHRCOII().clear();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Inject(
      method = {"renderEntity$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$dontRenderTurboEntities$v1_17_0(
      Entity var1,
      double var2,
      double var4,
      double var6,
      float var8,
      PoseStack var9,
      MultiBufferSource var10,
      CallbackInfo var11,
      @Share("bake") LocalBooleanRef var12,
      @Share("hitbox") LocalBooleanRef var13,
      @Share("name") LocalBooleanRef var14,
      @Share("entityRenderer") LocalRef<Object> var15
   ) {
      this.lunar$dontRenderTurboEntities(var1, var11, var12, var13, var14, var15);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"renderEntity$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$dontRenderTurboEntities$v1_21_2(
      Entity var1,
      double var2,
      double var4,
      double var6,
      float var8,
      PoseStack var9,
      MultiBufferSource var10,
      CallbackInfo var11,
      @Share("bake") LocalBooleanRef var12,
      @Share("hitbox") LocalBooleanRef var13,
      @Share("name") LocalBooleanRef var14,
      @Share("entityRenderer") LocalRef<Object> var15
   ) {
      this.lunar$dontRenderTurboEntities(var1, var11, var12, var13, var14, var15);
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 32
   )
   private void lunar$dontRenderTurboEntities(
      Entity var1, CallbackInfo var2, LocalBooleanRef var3, LocalBooleanRef var4, LocalBooleanRef var5, LocalRef<Object> var6
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var7;
      Object var8;
      boolean var9;
      var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1;
      var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? this.entityRenderDispatcher.getRenderer$v1_21_2(var1)
         : this.entityRenderDispatcher.getRenderer$v1_16_1(var1);
      label84:
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         double var10 = this.entityRenderDispatcher.distanceToSqr((Entity)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI());
         EntityRenderer_v1_21_2 var12 = (EntityRenderer_v1_21_2)var8;
         if (var12 instanceof LivingEntityRenderer_v1_21_2 var13 && var1 instanceof LivingEntity var14) {
            var9 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var13)
               .bridge$shouldShowName(var14, var10);
            break label84;
         }

         var9 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var12)
            .bridge$shouldShowName(var1, var10);
      } else {
         EntityRenderer_v1_16_1 var18 = (EntityRenderer_v1_16_1)var8;
         var9 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var18)
            .bridge$shouldShowName(var1);
      }

      if (var7.lunar$supportsTurbo()) {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var19 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var19.IRCCRHHCOHICHIOCOCRHOOHIHICCCC()) {
            if (var1.xRot != var1.xRotO || var1.yRot != var1.yRotO) {
               var7.bridge$stopTurbo();
            }

            boolean var11 = var7.bridge$isTurbo();
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var21 = var19.OIORIORCRRRICCCOOHIRIHIIOOCIRH();
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var22 = var21.ROHCICOOHHIHICOCHRHCCHRIHCCRHC();
            boolean var23 = var22.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var21, var7);
            if (var11 != var23) {
               SectionPos var15 = SectionPos.of(
                  SectionPos.blockToSectionCoord(var7.bridge$getBlockX()),
                  SectionPos.blockToSectionCoord(var7.bridge$getBlockY()),
                  SectionPos.blockToSectionCoord(var7.bridge$getBlockZ())
               );
               var22.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var21, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR)var15, var7, var23
               );
            } else if (var11) {
               boolean var24 = true;
               if (var9
                  && (
                     !(
                           var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var16
                        )
                        || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OORCIIHOORHHCIHHHHCRCIRHOHOCOO()
                           .HIRRCRHRCICRRCHRRIHROICHCCIRRH(var16)
                  )) {
                  var24 = false;
                  var5.set(true);
               }

               if (this.entityRenderDispatcher.renderHitBoxes$v1_16_1 && !var1.isInvisible() && !Minecraft.getInstance().showOnlyReducedInfo()) {
                  var24 = false;
                  var4.set(true);
               }

               boolean var25 = false;
               if (!((Entity)var7).isSpectator()
                  && var8 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var17
                  && var17.bridge$containsVboLayer()) {
                  var24 = false;
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI = true;
                  var25 = true;
               }

               if (var24) {
                  var2.cancel();
               } else {
                  if (!var25) {
                     var3.set(true);
                  }

                  var6.set(var8);
               }

               return;
            }
         }
      }

      if (var9
         && (
            !(
                  var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var20
               )
               || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OORCIIHOORHHCIHHHHCRCIRHOHOCOO().HIRRCRHRCICRRCHRRIHROICHCCIRRH(var20)
         )) {
         var6.set(var8);
         var5.set(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 38
   )
   @WrapMethod(
      method = {"extractEntity$v1_21_9"}
   )
   private EntityRenderState lunar$extractWorldEntity$v1_21_9(Entity var1, float var2, Operation<EntityRenderState> var3) {
      boolean var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.HIROCIHCHHRRIOCHRIRICIHIOIOIHI;
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.HIROCIHCHHRRIOCHRIRICIHIOIOIHI = true;

      EntityRenderState var5;
      try {
         var5 = (EntityRenderState)var3.call(new Object[]{var1, var2});
      } finally {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.HIROCIHCHHRRIOCHRIRICIHIOIOIHI = var4;
      }

      return var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 38
   )
   @WrapOperation(
      method = {"extractVisibleEntities$v1_21_9", "extractVisibleEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;entitiesForRendering()Ljava/lang/Iterable;"
      )}
   )
   private Iterable<Entity> lunar$getEntitiesForRendering$v26_1(ClientLevel var1, Operation<Iterable<Entity>> var2) {
      Iterable var3 = (Iterable)var2.call(new Object[]{var1});
      if (!com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.FAST_TURBO_EXTRACT
         .isEnabled()) {
         return var3;
      } else {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         return (Iterable<Entity>)(!var4.IRCCRHHCOHICHIOCOCRHOOHIHICCCC()
            ? var3
            : new HIRRCRHRCICRRCHRRIHROICHCCIRRH(
               var3,
               var2x -> {
                  if (var2x instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI
                     )
                   {
                     return true;
                  } else {
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3x = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2x;
                     if (!var3x.lunar$supportsTurbo()) {
                        return true;
                     } else {
                        if (var2x.xRot != var2x.xRotO || var2x.yRot != var2x.yRotO) {
                           var3x.bridge$stopTurbo(null);
                        }

                        boolean var4x = var3x.bridge$isTurbo();
                        if (!var4x) {
                           return true;
                        } else if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.entityRenderDispatcher)
                              .bridge$showDebugBoundingBox()
                           && !var2x.isInvisible()
                           && !Minecraft.getInstance().showOnlyReducedInfo()) {
                           return true;
                        } else {
                           EntityRenderer_v1_21_2 var5;
                           boolean var6;
                           label45: {
                              var5 = (EntityRenderer_v1_21_2)this.entityRenderDispatcher.renderers$v1_21_2.get(var2x.getType());
                              double var7 = this.entityRenderDispatcher.distanceToSqr((Entity)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI());
                              if (var5 instanceof LivingEntityRenderer_v1_21_9 var9 && var2x instanceof LivingEntity var10) {
                                 var6 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR)var9)
                                    .bridge$shouldShowName(var10, var7);
                                 break label45;
                              }

                              var6 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var5)
                                 .bridge$shouldShowName(var2x, var7);
                           }

                           if (var6) {
                              return true;
                           } else {
                              if (!((Entity)var3x).isSpectator()
                                 && var5 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var12
                                 && var12.bridge$containsVboLayer()) {
                                 return true;
                              }

                              com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var13 = var4.OIORIORCRRRICCCOOHIRIHIIOOCIRH();
                              com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = var13.ROHCICOOHHIHICOCHRHCCHRIHCCRHC();
                              if (!var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var13, var3x)) {
                                 SectionPos var11 = SectionPos.of(
                                    SectionPos.blockToSectionCoord(var3x.bridge$getBlockX()),
                                    SectionPos.blockToSectionCoord(var3x.bridge$getBlockY()),
                                    SectionPos.blockToSectionCoord(var3x.bridge$getBlockZ())
                                 );
                                 var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                                    var13,
                                    (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR)var11,
                                    var3x,
                                    false
                                 );
                                 return true;
                              } else {
                                 return false;
                              }
                           }
                        }
                     }
                  }
               }
            ));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 38
   )
   @Redirect(
      method = {"extractVisibleEntities$v1_21_9", "extractVisibleEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )}
   )
   private boolean lunar$attachTurboState(List var1, Object var2, @Local Entity var3) {
      if (var2 instanceof ArmorStandRenderState
         && !(
            var3 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )) {
         return var1.add(var2);
      } else {
         if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4
            && var4.bridge$getUniqueID() == null) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2)
               .lunar$extractPlayerState((LivingEntity)var3);
         }

         if (var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var19
            )
          {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var5;
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var6;
            EntityRenderer_v1_21_2 var7;
            boolean var8;
            label89: {
               var5 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI();
               var19.lunar$setTurboState(var5);
               var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3;
               var7 = this.entityRenderDispatcher.getRenderer$v1_21_5((EntityRenderState)var2);
               double var9 = this.entityRenderDispatcher.distanceToSqr((Entity)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI());
               if (var7 instanceof LivingEntityRenderer_v1_21_9 var11 && var3 instanceof LivingEntity var12) {
                  var8 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR)var11)
                     .bridge$shouldShowName(var12, var9);
                  break label89;
               }

               var8 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var7)
                  .bridge$shouldShowName(var3, var9);
            }

            if (var6.lunar$supportsTurbo()) {
               com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var20 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .IRIRIHOHHHIOICICHHICOHROHRCOII();
               if (var20.IRCCRHHCOHICHIOCOCRHOOHIHICCCC()) {
                  if (var3.xRot != var3.xRotO || var3.yRot != var3.yRotO) {
                     var6.bridge$stopTurbo(null);
                  }

                  boolean var22 = var6.bridge$isTurbo();
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var13 = var20.OIORIORCRRRICCCOOHIRIHIIOOCIRH();
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = var13.ROHCICOOHHIHICOCHRHCCHRIHCCRHC();
                  boolean var15 = var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var13, var6);
                  if (var22 != var15) {
                     SectionPos var23 = SectionPos.of(
                        SectionPos.blockToSectionCoord(var6.bridge$getBlockX()),
                        SectionPos.blockToSectionCoord(var6.bridge$getBlockY()),
                        SectionPos.blockToSectionCoord(var6.bridge$getBlockZ())
                     );
                     var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var13,
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COCRRIIORICRHHIIIIORHRCHRIOCHR)var23,
                        var6,
                        var15
                     );
                  } else if (var22) {
                     boolean var16 = true;
                     if (var8
                        && (
                           !(
                                 var3 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var17
                              )
                              || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                                 .OORCIIHOORHHCIHHHHCRCIRHOHOCOO()
                                 .HIRRCRHRCICRRCHRRIHROICHCCIRRH(var17)
                        )) {
                        var16 = false;
                        var5.CIOIHIIIRCRCRIHOIORIIHHCIROCOI = true;
                     }

                     if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.entityRenderDispatcher)
                           .bridge$showDebugBoundingBox()
                        && !var3.isInvisible()
                        && !Minecraft.getInstance().showOnlyReducedInfo()) {
                        var16 = false;
                        var5.RCHOOROHORCCICHHIORIIRRHCRRRRO = true;
                     }

                     boolean var24 = false;
                     if (!((Entity)var6).isSpectator()
                        && var7 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var18
                        && var18.bridge$containsVboLayer()) {
                        var16 = false;
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHROOHHCIIIIRRRHOOCOROCHCORRI = true;
                        var24 = true;
                     }

                     if (var16) {
                        return false;
                     }

                     if (!var24) {
                        var5.IOCHOOCIHRRIHRICOHHROOOICCOHCH = true;
                     }

                     var5.HOOIHCOCOHHOOHIOOCRORIRCROHCOR = var7;
                  }
               }
            }

            if (var8
               && (
                  !(
                        var3 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var21
                     )
                     || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OORCIIHOORHHCIHHHHCRCIRHOHOCOO().HIRRCRHRCICRRCHRRIHROICHCCIRRH(var21)
               )) {
               var5.HOOIHCOCOHHOOHIOOCRORIRCROHCOR = var7;
               var5.CIOIHIIIRCRCRIHOIORIIHHCIROCOI = true;
            }
         }

         return var1.add(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @WrapOperation(
      method = {"renderEntity$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;render$v1_16_1(Lnet/minecraft/world/entity/Entity;DDDFFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderNametagAndEntity$v1_17_0(
      EntityRenderDispatcher var1,
      Entity var2,
      double var3,
      double var5,
      double var7,
      float var9,
      float var10,
      PoseStack var11,
      MultiBufferSource var12,
      int var13,
      Operation<Void> var14,
      @Share("bake") LocalBooleanRef var15,
      @Share("hitbox") LocalBooleanRef var16,
      @Share("name") LocalBooleanRef var17,
      @Share("entityRenderer") LocalRef<Object> var18
   ) {
      if (!var15.get()) {
         var14.call(new Object[]{var1, var2, var3, var5, var7, var9, var10, var11, var12, var13});
      }

      this.lunar$renderNametagAndEntity(var1, var2, var3, var5, var7, var10, var11, var12, var16.get(), var17.get(), var18.get(), null);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @WrapOperation(
      method = {"renderEntity$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;render$v1_21_2(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderNametagAndEntity$v1_21_2(
      EntityRenderDispatcher var1,
      Entity var2,
      double var3,
      double var5,
      double var7,
      float var9,
      PoseStack var10,
      MultiBufferSource var11,
      int var12,
      Operation<Void> var13,
      @Share("bake") LocalBooleanRef var14,
      @Share("hitbox") LocalBooleanRef var15,
      @Share("name") LocalBooleanRef var16,
      @Share("entityRenderer") LocalRef<EntityRenderer_v1_21_2<? super Entity, ? super EntityRenderState>> var17
   ) {
      if (!var14.get()) {
         var13.call(new Object[]{var1, var2, var3, var5, var7, var9, var10, var11, var12});
      } else {
         EntityRenderer_v1_21_2 var18 = (EntityRenderer_v1_21_2)var17.get();
         if (var18 != null) {
            EntityRenderState var19 = var18.createRenderState(var2, var9);
            this.lunar$renderNametagAndEntity(var1, var2, var3, var5, var7, var9, var10, var11, var15.get(), var16.get(), var18, var19);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Unique
   private void lunar$renderNametagAndEntity(
      EntityRenderDispatcher var1,
      Entity var2,
      double var3,
      double var5,
      double var7,
      float var9,
      PoseStack var10,
      MultiBufferSource var11,
      boolean var12,
      boolean var13,
      Object var14,
      @Nullable Object var15
   ) {
      if (var14 != null) {
         var10.pushPose();
         var10.translate(var3, var5, var7);
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().OIIICRHCOCIOCRHHRICCIOHCHHOIHH();
         if (var13) {
            Vec3 var16;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               EntityRenderer_v1_21_2 var17 = (EntityRenderer_v1_21_2)var14;
               var16 = var17.getRenderOffset((EntityRenderState)var15);
            } else {
               EntityRenderer_v1_16_1 var19 = (EntityRenderer_v1_16_1)var14;
               var16 = var19.getRenderOffset(var2, var9);
            }

            var10.translate(var16.x(), var16.y(), var16.z());
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI var20 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var14;
               Component var18 = var20.bridge$getNameTag(var2);
               var20.bridge$renderNameTag$v1_21_2((EntityRenderState)var15, var18, var10, var11, var1.getPackedLightCoords(var2, var9));
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var21 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var14;
               var21.bridge$renderNameTag$v1_20_5(var2, var2.getDisplayName(), var10, var11, var1.getPackedLightCoords(var2, var9), 0.0F);
            } else {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var22 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var14;
               var22.bridge$renderNameTag$v1_16_1(var2, var2.getDisplayName(), var10, var11, var1.getPackedLightCoords(var2, var9));
            }

            if (var12) {
               var10.translate(-var16.x(), -var16.y(), -var16.z());
            }
         }

         if (var12) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$renderHitbox$v1_21_5(
                  var10,
                  var11.getBuffer$v1_16_1(net.minecraft.client.renderer.RenderType.lines()),
                  (HitboxRenderState)((EntityRenderState)var15).hitboxesRenderState$v1_21_5.hitboxes().get(0)
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$renderHitbox$v1_21_0(
                  var10, var11.getBuffer$v1_16_1(net.minecraft.client.renderer.RenderType.lines()), var2, var9, 1.0F, 1.0F, 1.0F
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$renderHitbox$v1_17_0(
                  var10, var11.getBuffer$v1_16_1(net.minecraft.client.renderer.RenderType.lines()), var2, var9
               );
            } else {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.entityRenderDispatcher)
                  .bridge$renderHitbox$v1_16_1(var10, var11.getBuffer$v1_16_1(net.minecraft.client.renderer.RenderType.lines()), var2, var9);
            }
         }

         var10.popPose();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;checkPoseStack(Lcom/mojang/blaze3d/vertex/PoseStack;)V",
         ordinal = 1
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboBlockEntities$v1_16_1(
      PoseStack var1,
      float var2,
      long var3,
      boolean var5,
      Camera var6,
      GameRenderer var7,
      LightTexture var8,
      com.mojang.math.Matrix4f var9,
      CallbackInfo var10,
      @Local(ordinal = 0) double var11,
      @Local(ordinal = 1) double var13,
      @Local(ordinal = 2) double var15
   ) {
      this.lunar$renderTurboBlockEntities(var1, var11, var13, var15);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;checkPoseStack(Lcom/mojang/blaze3d/vertex/PoseStack;)V",
         ordinal = 1
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboBlockEntities$v1_19_3(
      PoseStack var1,
      float var2,
      long var3,
      boolean var5,
      Camera var6,
      GameRenderer var7,
      LightTexture var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local(ordinal = 0) double var11,
      @Local(ordinal = 1) double var13,
      @Local(ordinal = 2) double var15
   ) {
      this.lunar$renderTurboBlockEntities(var1, var11, var13, var15);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;checkPoseStack(Lcom/mojang/blaze3d/vertex/PoseStack;)V",
         ordinal = 1
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboBlockEntities$v1_19_3(
      float var1,
      long var2,
      boolean var4,
      Camera var5,
      GameRenderer var6,
      LightTexture var7,
      Matrix4f var8,
      Matrix4f var9,
      CallbackInfo var10,
      @Local PoseStack var11,
      @Local(ordinal = 0) double var12,
      @Local(ordinal = 1) double var14,
      @Local(ordinal = 2) double var16
   ) {
      this.lunar$renderTurboBlockEntities(var11, var12, var14, var16);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;checkPoseStack(Lcom/mojang/blaze3d/vertex/PoseStack;)V",
         ordinal = 1
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboBlockEntities$v1_21_0(
      DeltaTracker var1,
      boolean var2,
      Camera var3,
      GameRenderer var4,
      LightTexture var5,
      Matrix4f var6,
      Matrix4f var7,
      CallbackInfo var8,
      @Local PoseStack var9,
      @Local(ordinal = 0) double var10,
      @Local(ordinal = 1) double var12,
      @Local(ordinal = 2) double var14
   ) {
      this.lunar$renderTurboBlockEntities(var9, var10, var12, var14);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"renderBlockEntities$v1_21_2"},
      at = {@At("RETURN")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine", "sodium"}
   )
   private void lunar$renderTurboBlockEntities$v1_21_2$vanilla(
      PoseStack var1,
      BufferSource var2,
      BufferSource var3,
      Camera var4,
      float var5,
      CallbackInfo var6,
      @Local(ordinal = 0) double var7,
      @Local(ordinal = 1) double var9,
      @Local(ordinal = 2) double var11
   ) {
      this.lunar$renderTurboBlockEntities(var1, var7, var9, var11);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"renderBlockEntities$v1_21_2"},
      at = {@At("RETURN")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"},
      present = {"sodium"}
   )
   private void lunar$renderTurboBlockEntities$v1_21_2$sodium(PoseStack var1, BufferSource var2, BufferSource var3, Camera var4, float var5, CallbackInfo var6) {
      this.lunar$renderTurboBlockEntities(var1, var4.position.x, var4.position.y, var4.position.z);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"submitBlockEntities$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboBlockEntities$v1_21_9(
      PoseStack var1,
      net.minecraft.client.renderer.state.LevelRenderState var2,
      SubmitNodeStorage var3,
      CallbackInfo var4,
      @Local(ordinal = 0) double var5,
      @Local(ordinal = 1) double var7,
      @Local(ordinal = 2) double var9
   ) {
      this.lunar$renderTurboBlockEntities(var1, var5, var7, var9);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"submitBlockEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboBlockEntities$v26_1(
      PoseStack var1,
      LevelRenderState var2,
      SubmitNodeStorage var3,
      CallbackInfo var4,
      @Local(ordinal = 0) double var5,
      @Local(ordinal = 1) double var7,
      @Local(ordinal = 2) double var9
   ) {
      this.lunar$renderTurboBlockEntities(var1, var5, var7, var9);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"submitBlockEntities$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$renderTurboBlockEntities$v26_2(
      PoseStack var1,
      LevelRenderState var2,
      SubmitNodeCollector var3,
      CallbackInfo var4,
      @Local(ordinal = 0) double var5,
      @Local(ordinal = 1) double var7,
      @Local(ordinal = 2) double var9
   ) {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IRIRIHOHHHIOICICHHICOHROHRCOII();
      if (var11.CRCIHHOCCORCHRIHOIHRRRCIIHRCOI()) {
         var11.CRHHOCCICHCIOOHROCCIRCHHCRHRRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1,
               var5,
               var7,
               var9,
               var2.gameTime
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"lambda$addMainPass$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeSolid()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboBlockEntitiesRendering$v26_2(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.CRCIHHOCCORCHRIHOIHRRRCIIHRCOI()) {
            var2.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.BLOCK_ENTITIES
               );
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"executeClassicTransparency$v26_3", "executeOit$v26_3"},
      at = {@At("HEAD")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   private void lunar$turboBlockEntitiesRendering$v26_3(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .IRIRIHOHHHIOICICHHICOHROHRCOII();
         if (var2.CRCIHHOCCORCHRIHOIHRRRCIIHRCOI()) {
            var2.COICOROHCHROOOHHIRCRCRHRCORCHI()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.BLOCK_ENTITIES
               );
         }
      } catch (Throwable var3) {
         throw var3;
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 38
   )
   private void lunar$renderTurboBlockEntities(PoseStack var1, double var2, double var4, double var6) {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IRIRIHOHHHIOICICHHICOHROHRCOII();
      if (var8.CRCIHHOCCORCHRIHOIHRRRCIIHRCOI()) {
         long var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? this.level$v1_16_1.getGameTime$v1_21_11() : this.level$v1_16_1.getGameTime$v1_16_1();
         var8.CRHHOCCICHCIOOHROCCIRCHHCRHRRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1,
               var2,
               var4,
               var6,
               var9
            );
         var8.COICOROHCHROOOHHIRCRCRHRCORCHI()
            .RCOORCCHCORROOCRICIICHHOIOROOI(
               com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.BLOCK_ENTITIES
            );
      }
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
   private void lunar$renderNametagAndEntity$v1_21_9(
      EntityRenderDispatcher var1,
      EntityRenderState var2,
      net.minecraft.client.renderer.state.CameraRenderState var3,
      double var4,
      double var6,
      double var8,
      PoseStack var10,
      SubmitNodeCollector var11,
      Operation<Void> var12
   ) {
      if (var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var13
         )
       {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var14 = var13.lunar$getTurboState();
         if (var14 == null) {
            var12.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
            return;
         }

         if (!var14.IOCHOOCIHRRIHRICOHHROOOICCOHCH) {
            var12.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
         }

         if (var14.HOOIHCOCOHHOOHIOOCRORIRCROHCOR != null) {
            Vec3 var15 = var14.HOOIHCOCOHHOOHIOOCRORIRCROHCOR.getRenderOffset(var2);
            double var16 = var4 + var15.x();
            double var18 = var6 + var15.y();
            double var20 = var8 + var15.z();
            var10.pushPose();
            var10.translate(var16, var18, var20);
            if (var14.CIOIHIIIRCRCRIHOIORIIHHCIROCOI) {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var14.HOOIHCOCOHHOOHIOOCRORIRCROHCOR)
                  .bridge$submitNameTag$v1_21_9(var2, var10, var11, var3);
            }

            var10.translate(-var15.x(), -var15.y(), -var15.z());
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 35 && var14.RCHOOROHORCCICHHIORIIRRHCRRRRO && var2.hitboxesRenderState$v1_21_5 != null) {
               var11.submitHitbox$v1_21_9(var10, var2, var2.hitboxesRenderState$v1_21_5);
            }

            var10.popPose();
         }
      } else {
         var12.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
      }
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
   private void lunar$renderNametagAndEntity$v26_1(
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
      if (var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI var13
         )
       {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var14 = var13.lunar$getTurboState();
         if (var14 == null) {
            var12.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
            return;
         }

         if (!var14.IOCHOOCIHRRIHRICOHHROOOICCOHCH) {
            var12.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
         }

         if (var14.HOOIHCOCOHHOOHIOOCRORIRCROHCOR != null) {
            Vec3 var15 = var14.HOOIHCOCOHHOOHIOOCRORIRCROHCOR.getRenderOffset(var2);
            double var16 = var4 + var15.x();
            double var18 = var6 + var15.y();
            double var20 = var8 + var15.z();
            var10.pushPose();
            var10.translate(var16, var18, var20);
            if (var14.CIOIHIIIRCRCRIHOIORIIHHCIROCOI) {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var14.HOOIHCOCOHHOOHIOOCRORIRCROHCOR)
                  .bridge$submitNameDisplay$v26_1(var2, var10, var11, var3);
            }

            var10.translate(-var15.x(), -var15.y(), -var15.z());
            var10.popPose();
         }
      } else {
         var12.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"addParticle$v1_16_1(Lnet/minecraft/core/particles/ParticleOptions;ZDDDDDD)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onAddParticle(
      ParticleOptions var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, CallbackInfo var15
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI var16 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.class,
            () -> {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13x = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO())
                  .particleEngine;
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var14 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var13x.bridge$makeParticle(
                  var1, var3, var5, var7, var9, var11, var13
               );
               if (var14 == null) {
                  return null;
               } else {
                  int var15x = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
                     ? BuiltInRegistries.PARTICLE_TYPE.getId(var1.getType())
                     : Registry_v1_16_1.PARTICLE_TYPE.getId(var1.getType());
                  var14.bridge$setParticleType(
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.getParticleFromId(
                        var15x
                     )
                  );
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var16x = var14.bridge$getParticleType();
                  return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                     var16x,
                     var3,
                     var5,
                     var7,
                     (float)var9,
                     (float)var11,
                     (float)var13,
                     var14.bridge$getRed(),
                     var14.bridge$getGreen(),
                     var14.bridge$getBlue(),
                     0.0F
                  );
               }
            }
         );
      if (var16 != null && var16.isCancelled()) {
         var15.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Inject(
      method = {"renderChunkLayer$v1_16_1", "renderChunkLayer$v1_17_0", "renderChunkLayer$v1_19_3", "renderSectionLayer$v1_20_2", "renderSectionLayer$v1_20_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindRenderBlocks(CallbackInfo var1) {
      if (!this.lunar$rewindWorldRenderingCheck(var0 -> (Boolean)var0.CCORHCOOHHCRHCOHICHCRROCHIHRCO().get())
         || !this.lunar$rewindChromaKeyingCheck(var0 -> (Boolean)var0.IOCCOIIOICCCOCROIOHIRHHHCRORCH().get())) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"renderClouds$v1_16_1", "renderClouds$v1_17_0", "renderClouds$v1_19_3", "renderClouds$v1_20_5", "addCloudsPass$v1_21_2", "addCloudsPass$v1_21_5", "addCloudsPass$v1_21_11", "addCloudsPass$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindRenderClouds(CallbackInfo var1) {
      if (!this.lunar$rewindWorldRenderingCheck(var0 -> (Boolean)var0.CCRICOOIOOIHCRCOHHIIHHCHRHCRRO().get())) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"prepareTranslucents$v26_3"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/OptionsRenderState;cloudStatus:Lnet/minecraft/client/CloudStatus;"
      )}
   )
   private CloudStatus lunar$rewindRenderClouds$v26_3(OptionsRenderState var1, Operation<CloudStatus> var2) {
      return !this.lunar$rewindWorldRenderingCheck(var0 -> (Boolean)var0.CCRICOOIOOIHCRCOHHIIHHCHRHCRRO().get())
         ? CloudStatus.OFF
         : (CloudStatus)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"renderEntity$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindRenderEntities$v1_16_1(CallbackInfo var1, @Local(argsOnly = true) Entity var2) {
      if (!this.lunar$rewindWorldRenderingCheck(
         var1x -> var2 instanceof Player ? (Boolean)var1x.HOHCCOHCCRIRHRCORCRIORIHIROCCC().get() : (Boolean)var1x.CROHRCOHRCCIHCRIOICOOHCIRCHHCO().get()
      )) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @WrapWithCondition(
      method = {"submitEntities$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;submit$v1_21_9(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/client/renderer/state/CameraRenderState;DDDLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V"
      )}
   )
   private boolean lunar$rewindRenderEntities$v1_21_9(
      EntityRenderDispatcher var1,
      EntityRenderState var2,
      net.minecraft.client.renderer.state.CameraRenderState var3,
      double var4,
      double var6,
      double var8,
      PoseStack var10,
      SubmitNodeCollector var11
   ) {
      return this.lunar$rewindWorldRenderingCheck(
         var1x -> var2 instanceof AvatarRenderState
               ? (Boolean)var1x.HOHCCOHCCRIRHRCORCRIORIHIROCCC().get()
               : (Boolean)var1x.CROHRCOHRCCIHCRIOICOOHCIRCHHCO().get()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapWithCondition(
      method = {"submitEntities$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;submit$v26_1(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/client/renderer/state/level/CameraRenderState;DDDLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;)V"
      )}
   )
   private boolean lunar$rewindRenderEntities$v26_1(
      EntityRenderDispatcher var1,
      EntityRenderState var2,
      CameraRenderState var3,
      double var4,
      double var6,
      double var8,
      PoseStack var10,
      SubmitNodeCollector var11
   ) {
      return this.lunar$rewindWorldRenderingCheck(
         var1x -> var2 instanceof AvatarRenderState
               ? (Boolean)var1x.HOHCCOHCCRIRHRCORCRIORIHIROCCC().get()
               : (Boolean)var1x.CROHRCOHRCCIHCRIOICOOHCIRCHHCO().get()
      );
   }

   @Inject(
      method = {"renderSky$v1_16_1", "renderSky$v1_17_0", "renderSky$v1_18_2", "renderSky$v1_19_3", "renderSky$v1_20_5", "addSkyPass$v1_21_2", "addSkyPass$v1_21_6", "addSkyPass$v1_21_9", "addSkyPass$v26_1", "addSkyPass$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindRenderSky(CallbackInfo var1) {
      if (!this.lunar$rewindWorldRenderingCheck(var0 -> (Boolean)var0.RRHOORIHOOOHHRIHRRRCHRHCIHHRCI().get())
         || !this.lunar$rewindChromaKeyingCheck(var0 -> (Boolean)var0.OCIROCICCOHHOCCOCCOCCOCOHCCORH().get())) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"renderWorldBounds$v1_16_1", "renderWorldBorder$v1_17_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindRenderWorldBorder(CallbackInfo var1) {
      if (!this.lunar$rewindWorldRenderingCheck(var0 -> (Boolean)var0.CRHOOHIORCHCROIIRHCRCRHOCIHORI().get())) {
         var1.cancel();
      }
   }

   @Unique
   private boolean lunar$rewindWorldRenderingCheck(
      Function<com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR, Boolean> var1
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR var3 = var2.CIRCRIROCCCOORROOHCCCOIOCOICII()
            .OHRCHIOICIIHRHCOOICIOHOOOIIHHH();
         if ((Boolean)var3.ORCIIHRCIRICIICHHCCHCIIHHRIOII().get()) {
            return (Boolean)var1.apply(var3);
         }
      }

      return true;
   }

   @Unique
   private boolean lunar$rewindChromaKeyingCheck(
      Function<com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR, Boolean> var1
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR var3 = var2.CIRCRIROCCCOORROOHCCCOIOCOICII()
            .OHRCHIOICIIHRHCOOICIOHOOOIIHHH();
         if ((Boolean)var3.IRCHROICIIIRCRCHOCOORIHCCCIROH().get()) {
            return !(Boolean)var1.apply(var3);
         }
      }

      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1", "renderLevel$v1_19_3", "renderLevel$v1_20_5", "renderLevel$v1_21_0", "renderLevel$v1_21_2", "renderLevel$v1_21_4", "renderLevel$v1_21_6", "renderLevel$v1_21_9", "update$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isSpectator()Z"
      )}
   )
   private boolean lunar$rewindForceSpectatorCheck(LocalPlayer var1, Operation<Boolean> var2) {
      return com.moonsworth.lunar.client.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CRHCHRIROIHIHCOHOHOROCOIHIRHRR() ? true : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"initOutline$v1_16_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/GameRenderState;windowRenderState:Lnet/minecraft/client/renderer/state/WindowRenderState;"
      )}
   )
   private WindowRenderState lunar$fixWindowsSize(GameRenderState var1, Operation<WindowRenderState> var2) {
      WindowRenderState var3 = (WindowRenderState)var2.call(new Object[]{var1});
      if (var3.width == 0 && var3.height == 0) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RORCHCRHRCIRHCHROIRCOCCICRHOIR)this.minecraft$v1_16_1
               .gameRenderer)
            .bridge$extractWindow$v26_1();
      }

      return var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"submitEntities$v1_21_9", "submitEntities$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelEntityRendering$1_21_9(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ENTITY
         .shouldCancel()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"submitBlockEntities$v1_21_9", "submitBlockEntities$v26_1", "submitBlockEntities$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelBlockEntityRendering$1_21_9(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.BLOCK_ENTITY
         .shouldCancel()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"allChanged$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onChunkReload(CallbackInfo var1) {
      if (this.level$v1_16_1 != null) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI::new
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"setupRender$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V",
         ordinal = 0
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"sodium"}
   )
   private void lunar$onApplyFrustum$v1_16_1(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR::new
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 38
   )
   @Inject(
      method = {"updateRenderChunks$v1_17_0(Lnet/minecraft/client/renderer/culling/Frustum;IZLnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/BlockPos;Lnet/minecraft/client/renderer/chunk/ChunkRenderDispatcher$RenderChunk;ILnet/minecraft/core/BlockPos;)V", "updateRenderChunks(Lnet/minecraft/client/renderer/culling/Frustum;IZLnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/BlockPos;Lnet/minecraft/client/renderer/chunk/ChunkRenderDispatcher$RenderChunk;ILnet/minecraft/core/BlockPos;IILnet/minecraft/client/renderer/chunk/ChunkRenderDispatcher$RenderChunk;Lcom/mojang/math/Vector3f;)V", "applyFrustum$v1_18_1(Lnet/minecraft/client/renderer/culling/Frustum;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$onApplyFrustum$v1_17(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR::new
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"getLightColor$v1_16_1(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)I", "getLightColor$v1_16_1(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)I", "getLightColor$v1_21_5", "getLightCoords$v26_1(Lnet/minecraft/client/renderer/LevelRenderer$BrightnessGetter;Lnet/minecraft/world/level/BlockAndLightGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)I", "getLightCoords$v26_1(Lnet/minecraft/world/level/BlockAndLightGetter;Lnet/minecraft/core/BlockPos;)I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void apollo$xrayLight(CallbackInfoReturnable<Integer> var0) {
      if (apollo$isXrayActive()) {
         var0.setReturnValue(15728880);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private static boolean apollo$isXrayActive() {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHOCCRHIIHHCOCRHHCCICROIHRORCC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIICIICHOHRCHCROCRICICOCOCHHIO()
         .OHCRHROOHRIOOCIHRIOCHCHRCRIRIO();
      return var0.isEnabled() && var0.IIOOORORRCHOCCIHHHOCIIIHHIICRR();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Override
   public boolean lunar$isPreparingLevel$v26_3() {
      return this.lunar$inLevelPrepare$v26_3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Override
   public boolean lunar$isInMainSolidPass$v26_3() {
      return this.lunar$inMainSolidPass$v26_3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Nullable
   @Override
   public BlockOutlineRenderState lunar$consumeBlockOutlineRenderState() {
      boolean var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? this.lunar$inLevelPrepare$v26_3 : this.lunar$inMainTranslucentPass;
      if (!var1) {
         return null;
      } else {
         BlockOutlineRenderState var2 = this.lunar$blockOutlineRenderState;
         this.lunar$blockOutlineRenderState = null;
         return var2;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Override
   public Matrix4f lunar$getBlockOutlineTransforms() {
      return this.lunar$blockOutlineTransforms;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"renderLevel$v1_21_2", "renderLevel$v1_21_4", "renderLevel$v1_21_6", "renderLevel$v1_21_9", "renderLevel$v26_1", "render$v26_2", "render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/PostChain;addToFrame$v1_21_2(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;IILnet/minecraft/client/renderer/PostChain$TargetBundle;)V",
         ordinal = 0
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/PostChain;addToFrame$v1_21_5(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;IILnet/minecraft/client/renderer/PostChain$TargetBundle;Ljava/util/function/Consumer;)V",
         ordinal = 0
      )}
   )
   private void lunar$hasOutline(CallbackInfo var1) {
      this.lunar$skipEntityOutline = false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"renderLevel$v1_21_2", "renderLevel$v1_21_4", "renderLevel$v1_21_6", "renderLevel$v1_21_9", "renderLevel$v26_1", "render$v26_2", "render$v26_3"},
      at = {@At("HEAD")}
   )
   private void lunar$resetOutline(CallbackInfo var1) {
      this.lunar$skipEntityOutline = true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"doEntityOutline$v1_16_1", "blitEntityOutline$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$skipOutline(CallbackInfo var1) {
      if (this.lunar$skipEntityOutline) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapMethod(
      method = {"prepareChunkRendersIndirect$v26_3"}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"sodium"}
   )
   private ChunkSectionsToRender lunar$cacheChunkRenders$v26_3(Matrix4fc var1, boolean var2, Operation<ChunkSectionsToRender> var3) {
      if (!com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CACHE_CHUNK_RENDERS
         .isEnabled()) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCRIIOCRHRIHOHORIICCHICCCIRROR();
         return (ChunkSectionsToRender)var3.call(new Object[]{var1, var2});
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCCHCRHHHIHCRHOIOHORHRCCRCOORO;
         long var5 = Util.toMillis$v26_3(this.optionsRenderState$v26_1.chunkSectionFadeInTime$v26_2);
         if (var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var5)) {
            GpuTextureView var11 = this.textureManager$v1_16_1.getTexture(TextureAtlas.LOCATION_BLOCKS).getTextureView$v26_3();
            return var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var11.getWidth(0), var11.getHeight(0));
         } else {
            var4.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, var5);
            ChunkSectionsToRender var7 = null;

            try {
               var7 = (ChunkSectionsToRender)var3.call(new Object[]{var1, var2});
            } finally {
               var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7);
            }

            return var7;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"prepareChunkRendersIndirect$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/DynamicGpuData;writeChunkSectionCommands(Ljava/util/List;)[Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"sodium"}
   )
   private com.mojang.renderpearl.api.buffers.GpuBufferSlice[] lunar$captureChunkCommands$v26_3(
      DynamicGpuData var1, List<List<IndexedDraw>> var2, Operation<com.mojang.renderpearl.api.buffers.GpuBufferSlice[]> var3
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCCHCRHHHIHCRHOIOHORHRCCRCOORO;
      return var4.RORHCOCRRCOROHCCORHHOCCORIHCIC()
         ? var4.RIORCICRCICRRIORHICHHHROHOCOCO(var2)
         : (com.mojang.renderpearl.api.buffers.GpuBufferSlice[])var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"prepareChunkRendersIndirect$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/DynamicGpuData;writeChunkSectionsInstanced(Ljava/util/List;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"sodium"}
   )
   private com.mojang.renderpearl.api.buffers.GpuBufferSlice lunar$captureChunkSectionInfos$v26_3(
      DynamicGpuData var1, List<ChunkSectionInfo> var2, Operation<com.mojang.renderpearl.api.buffers.GpuBufferSlice> var3
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCCHCRHHHIHCRHOIOHORHRCCRCOORO;
      return var4.RORHCOCRRCOROHCCORHHOCCORIHCIC()
         ? var4.CCHRIRHIHICCROIHCIROCHHHIIOOOO(var2)
         : (com.mojang.renderpearl.api.buffers.GpuBufferSlice)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"extractSectionDrawGroups$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/chunk/SectionRenderDispatcher$RenderSection;getVisibility$v26_3(JJ)F"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"sodium"}
   )
   private float lunar$recordChunkSection$v26_3(RenderSection var1, long var2, long var4, Operation<Float> var6) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCCHCRHHHIHCRHOIOHORHRCCRCOORO;
      if (var7.RORHCOCRRCOROHCCORHHOCCORIHCIC()) {
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      }

      return (Float)var6.call(new Object[]{var1, var2, var4});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"clearVisibleSections$v1_21_2"},
      at = {@At("HEAD")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"sodium"}
   )
   private void lunar$markChunkRendersStale$v26_3(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCRIIOCRHRIHOHORIICCHICCCIRROR();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"resetLevelRenderData$v26_2"},
      at = {@At("HEAD")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"sodium"}
   )
   private void lunar$closeChunkRendersCache$v26_3(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCCHCRHHHIHCRHOIOHORHRCCRCOORO
         .close();
   }
}
