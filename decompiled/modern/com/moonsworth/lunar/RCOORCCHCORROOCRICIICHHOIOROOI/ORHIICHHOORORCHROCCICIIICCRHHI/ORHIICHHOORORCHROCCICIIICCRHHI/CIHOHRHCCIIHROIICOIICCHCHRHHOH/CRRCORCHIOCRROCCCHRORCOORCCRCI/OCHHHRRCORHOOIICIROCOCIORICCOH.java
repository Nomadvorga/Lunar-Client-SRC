package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.apollo.module.packetenrichment.PacketEnrichmentModule;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.opengl.GlProgram;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexSorting;
import com.mojang.datafixers.util.Pair;
import com.mojang.math.Axis;
import com.mojang.math.Matrix4f;
import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.GlobalSettingsUniform;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.PerspectiveProjectionMatrixBuffer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.level.CameraEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GameRenderer.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Final
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public float oldFovModifier$v1_21_2;
   @Shadow
   public float fovModifier$v1_21_2;
   @Shadow
   public ShaderInstance blitShader$v1_17_0;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Unique
   private Matrix4f lunar$savedModelView$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Unique
   private Matrix4f lunar$savedProjection$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Unique
   private org.joml.Matrix4f lunar$savedModelView$v1_19_3;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Unique
   private org.joml.Matrix4f lunar$savedProjection$v1_19_3;
   @Unique
   private Camera lunar$savedCamera;
   @Final
   @Shadow
   public PerspectiveProjectionMatrixBuffer levelProjectionMatrixBuffer$v1_21_6;
   @Final
   @Shadow
   public ProjectionMatrixBuffer levelProjectionMatrixBuffer$v26_1;
   @Final
   @Shadow
   public Camera mainCamera;
   @Shadow
   public float oldFov$v1_16_1;
   @Shadow
   public float fov$v1_16_1;
   @Shadow
   public ItemStack itemActivationItem$v1_16_1;
   @Shadow
   public int itemActivationTicks$v1_16_1;
   @Shadow
   public float itemActivationOffX$v1_16_1;
   @Shadow
   public float itemActivationOffY$v1_16_1;
   @Shadow
   @Final
   public RenderBuffers renderBuffers;
   @Shadow
   @Final
   public GameRenderState gameRenderState$v26_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Unique
   private Map<Identifier, Supplier<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR>> lunar$programsMap;
   @Unique
   private Integer lunar$inventoryGuiScale = null;
   @Unique
   private float lunar$inventoryScaleFactor = 1.0F;
   @Unique
   private CORIOICICHCORORHHHORRIROHHHIOI lunar$savedScaledResolution = null;

   @Shadow
   protected abstract ShaderInstance preloadShader$v1_17_0(ResourceProvider var1, String var2, VertexFormat var3);

   @Shadow
   public abstract OverlayTexture overlayTexture();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"render$v26_3"},
      at = {@At("HEAD")}
   )
   private void lunar$updateOverlayTextureHitColor$v26_3(CallbackInfo var1) {
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC)this.overlayTexture())
         .lunar$updateOverlayTextureHitColor();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"render$v1_21_0", "render$v26_3"},
      at = {@At("HEAD")}
   )
   private void lunar$preloadLegacyGlint$v26_2(CallbackInfo var1) {
      if (this.minecraft.isGameLoadFinished$v1_20_2()) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHOCCIIIHRCOORRCRHCHIOIIHICIRC();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;render$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V"
      )}
   )
   private void lunar$renderGui$v1_16(Gui var1, PoseStack var2, float var3) {
      this.lunar$renderGui(var1, null, null, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/PostChain;process$v1_16_1(F)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$AfterPostChainRender(float var1, long var2, boolean var4, CallbackInfo var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().CORRIRRHIRHIHHRCRRRRIHRIRHICOH().isEnabled()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().OIORRICOCCCHHICOIRHHHIIRCIRIRH();
      }
   }

   @Inject(
      method = {"render$v1_16_1", "render$v1_21_0", "render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline$v1_16_1()V",
         shift = Shift.AFTER
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;blitEntityOutline$v26_3()V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postEffectRenderingEvent(CallbackInfo var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
         .bridge$getRenderBuffers()
         .bridge$bufferSource();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHCCCICCIHOORHHIIORCHICRIROCI var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHCCCICCIHOORHHIIORCHICRIROCI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHCCCICCIHOORHHIIORCHICRIROCI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHCCCICCIHOORHHIIORCHICRIROCI(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                           new PoseStack()
                        )
                     )
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)
                     .CHOOORROCOIIRRHCOHHHIIIRCIORCI(),
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                     .bridge$getMainRenderTarget()
               )
         );
      if (var3 != null) {
         var2.bridge$endBatch();
      }
   }

   @Unique
   private void lunar$postLevelRenderingEvent() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
         .bridge$getRenderBuffers()
         .bridge$bufferSource();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OHOICORIHCIHIRCCHHCIRHIIICOOIH var2 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OHOICORIHCIHIRCCHHCIRHIIICOOIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OHOICORIHCIHIRCCHHCIRHIIICOOIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OHOICORIHCIHIRCCHHCIRHIIICOOIH(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                           new PoseStack()
                        )
                     )
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
                     .CHOOORROCOIIRRHCOHHHIIIRCIORCI(),
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                     .bridge$getMainRenderTarget()
               )
         );
      if (var2 != null) {
         var1.bridge$endBatch();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lcom/mojang/math/Matrix4f;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v1_16_1(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v1_19_3(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_20_5(FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v1_20_5(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_0(Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v1_21_0(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v1_21_2(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_4(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v1_21_4(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_6(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v1_21_6(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_9(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v1_21_9(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v26_1(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZLnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v26_1(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v26_2(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"renderLevel$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_3(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZZ)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postLevelRenderingEvent$v26_3(CallbackInfo var1) {
      this.lunar$postLevelRenderingEvent();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 23
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;render$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;F)V"
      )}
   )
   private void lunar$renderGui$v1_20(Gui var1, GuiGraphics var2, float var3) {
      this.lunar$renderGui(
         var1,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2,
         null,
         var2.pose$v1_20_0,
         var3
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Redirect(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;render$v1_21_0(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   private void lunar$renderGui$v1_21(Gui var1, GuiGraphics var2, DeltaTracker var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.IIORCRCOIOOCCOHHOOIHOOOROOCHRH(
            () -> this.lunar$renderGui(
                  var1,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2,
                  var3,
                  (PoseStack)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
                     .bridge$getPoseStack(),
                  var3.getGameTimeDeltaTicks()
               )
         );
      } else {
         this.lunar$renderGui(
            var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2,
            var3,
            (PoseStack)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
               .bridge$getPoseStack(),
            var3.getGameTimeDeltaTicks()
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Redirect(
      method = {"extractGui$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;extractRenderState$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   private void lunar$renderGui$v26_1(Gui var1, GuiGraphicsExtractor var2, DeltaTracker var3) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.IIORCRCOIOOCCOHHOOIHOOOROOCHRH(
         () -> this.lunar$renderGui(
               var1,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2,
               var3,
               (PoseStack)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
                  .bridge$getPoseStack(),
               var3.getGameTimeDeltaTicks()
            )
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$renderGui(
      Gui var1,
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var2,
      @Nullable Object var3,
      PoseStack var4,
      float var5
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33 || !(this.minecraft.screen$v1_16_1 instanceof LevelLoadingScreen)) {
         if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
            || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17 && var2 == null) {
               throw new IllegalStateException("GuiGraphics is null");
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24 && var3 == null) {
               throw new IllegalStateException("DeltaTracker is null");
            } else {
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OORRICCORHIIIRHHRHIIHCOORRIOHI(
                  true
               );
               CORIOICICHCORORHHHORRIROHHHIOI var6 = new CORIOICICHCORORHHHORRIROHHHIOI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()
               );
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var6
               );
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
                  var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)((GuiGraphics)var2)
                     .bufferSource$v1_20_0;
               } else {
                  var7 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                     .bridge$getRenderBuffers()
                     .bridge$bufferSource();
               }

               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var8 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7)
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               Object var9;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
                  var9 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var8
                  );
               } else {
                  var9 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     var2
                  );
               }

               float var10 = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.getScale();
               var8.HHCHHCCIOIORHOOHIHRRHOCOOIHOOO();
               if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()
                  && (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 22 || !this.minecraft.options.hideGui$v1_16_1)) {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                     ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                        .bridge$extractCameraOverlays$v26_1((GuiGraphicsExtractor)var2, (DeltaTracker)var3);
                  } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
                     ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                        .bridge$renderCameraOverlays$v1_21_0((GuiGraphics)var2, (DeltaTracker)var3);
                     var7.bridge$endBatch();
                  } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
                     ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                        .bridge$renderCameraOverlays$v1_20_5((GuiGraphics)var2, var5);
                  } else {
                     boolean var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isFancyGraphics();
                     if (var11) {
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$renderVignette$v1_20_0((GuiGraphics)var2, this.minecraft.player);
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 16) {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$renderVignette$v1_19_4(var4, this.minecraft.player);
                        } else {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$renderVignette$v1_16_1(this.minecraft.player);
                        }
                     } else {
                        var8.HIOHCOOHCRRIRHIHIIRHCIHRCCOHHO();
                     }

                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
                        float var12 = this.minecraft.getDeltaFrameTime$v1_16_1();
                        var1.scopeScale$v1_17_0 = Mth.lerp(0.5F * var12, var1.scopeScale$v1_17_0, 1.125F);
                        if (this.minecraft.options.getCameraType$v1_16_5().isFirstPerson() && this.minecraft.player.isScoping$v1_17_0()) {
                           if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
                              ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                                 .bridge$renderSpyglassOverlay$v1_17_0(var1.scopeScale$v1_17_0);
                           } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 16) {
                              ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                                 .bridge$renderSpyglassOverlay$v1_19_4(var4, var1.scopeScale$v1_17_0);
                           } else {
                              ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                                 .bridge$renderSpyglassOverlay$v1_20_0((GuiGraphics)var2, var1.scopeScale$v1_17_0);
                           }
                        }
                     }
                  }
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var2, var2x -> {
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                           var1.extractRenderState$v26_1((GuiGraphicsExtractor)var2x, (DeltaTracker)var3);
                        } else {
                           var1.render$v1_21_0((GuiGraphics)var2x, (DeltaTracker)var3);
                        }
                     }
                  );
               } else {
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCRCHIHRHCCOOOHCCOOROOHHRICR
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, var6, () -> {
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
                           var1.render$v1_21_0((GuiGraphics)var2, (DeltaTracker)var3);
                           var7.bridge$endBatch();
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                           var1.render$v1_20_0((GuiGraphics)var2, var5);
                        } else {
                           var1.render$v1_16_1(var4, var5);
                        }
                     });
               }

               if (com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()) {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var2
                     );
                  }

                  if (!this.minecraft.options.hideGui$v1_16_1) {
                     com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var15 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                        .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                        .OCCIROIIRHHCICOOOIIHROHIHRCICI()
                        .CIRCRIROCCCOORROOHCCCOIOCOICII();
                     boolean var17 = var15 == null || var15.IRHIRORHRRROIIICRHIRRHHIOOIORI().HOIHCRRIOIHIHIHIOHIIHCCRHCROOH();
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                           RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, 1.0F);
                           RenderSystem.setShader$v1_17_0(GameRenderer::getPositionTexShader$v1_17_0);
                           RenderSystem.setShaderTexture$v1_17_0(0, Gui.GUI_ICONS_LOCATION$v1_20_0);
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
                           RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, 1.0F);
                           RenderSystem.setShader$v1_17_0(GameRenderer::getPositionTexShader$v1_17_0);
                           RenderSystem.setShaderTexture$v1_17_0(0, GuiComponent.GUI_ICONS_LOCATION);
                        } else {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.minecraft
                                 .getTextureManager())
                              .bridge$_bind$v1_16_1(GuiComponent.GUI_ICONS_LOCATION);
                        }
                     }

                     var8.HHCHHCCIOIORHOOHIHRRHOCOOIHOOO();
                     if (var17) {
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                           .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                           .RROROCHORHHRROIROIHRRCOOHCHCCR()
                           .isEnabled()) {
                           this.lunar$renderAttackIndicator(var1, var2, var4);
                           if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.isVisible()
                              )
                            {
                              OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                                 .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                                 .RROROCHORHHRROIROIHRRCOOHCHCCR()
                                 .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                    new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                                       var8,
                                       (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var9,
                                       new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                                          var6.IRIOOCIIOOCHCORCROCHHHRRHCIOCO(), var6.OIIRRHCIOIOOIICHRRRRHIRRCHRRCC()
                                       )
                                    )
                                 );
                           }
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$extractCrosshair$v26_1((GuiGraphicsExtractor)var2, (DeltaTracker)var3);
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$renderCrosshair$v1_21_0((GuiGraphics)var2, (DeltaTracker)var3);
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$renderCrosshair$v1_20_5((GuiGraphics)var2, 0.0F);
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$renderCrosshair$v1_20_0((GuiGraphics)var2);
                        } else {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$renderCrosshair$v1_16_1(var4);
                        }
                     }

                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
                        RenderSystem.defaultBlendFunc$v1_16_1();
                     }
                  }

                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
                     RenderSystem.enableBlend$v1_16_1();
                     RenderSystem.defaultBlendFunc$v1_16_1();
                  }

                  Window var16 = this.minecraft.getWindow();
                  if (!this.minecraft.options.hideGui$v1_16_1
                     && com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOICICHRCRCCRORRRHIRCRCCIICCCH()) {
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                        this.minecraft.getProfiler$v1_16_1().push("chat");
                     }

                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
                        RenderSystem.disableDepthTest$v1_16_1();
                     }

                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
                           var7.bridge$endBatch();
                           RenderSystem.pushMatrix$v1_16_1();
                           RenderSystem.translatef$v1_16_1(0.0F, (float)(var16.getGuiScaledHeight() - 48), 0.0F);
                        } else {
                           var4.pushPose();
                           var4.translate(0.0, (double)((float)(var16.getGuiScaledHeight() - 48)), 0.0);
                        }

                        var1.getChat$v1_16_1().render$v1_16_1(var4, var1.getGuiTicks$v1_16_1());
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
                           RenderSystem.popMatrix$v1_16_1();
                        } else {
                           var4.popPose();
                        }
                     } else {
                        int var18 = Mth.floor(this.minecraft.mouseHandler.xpos() * (double)var16.getGuiScaledWidth() / (double)var16.getScreenWidth());
                        int var13 = Mth.floor(this.minecraft.mouseHandler.ypos() * (double)var16.getGuiScaledHeight() / (double)var16.getScreenHeight());
                        ChatComponent var14 = var1.getChat$v1_16_1();
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$extractChat$v26_1((GuiGraphicsExtractor)var2, (DeltaTracker)var3);
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
                           ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                              .bridge$renderChat$v1_21_0((GuiGraphics)var2, (DeltaTracker)var3);
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
                           if (!var14.isChatFocused()) {
                              var14.render$v1_20_5((GuiGraphics)var2, var1.getGuiTicks$v1_16_1(), var18, var13, false);
                           }
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                           var14.render$v1_20_0((GuiGraphics)var2, var1.getGuiTicks$v1_16_1(), var18, var13);
                        } else {
                           var14.render$v1_19_3(var4, var1.getGuiTicks$v1_16_1(), var18, var13);
                        }
                     }

                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                        this.minecraft.getProfiler$v1_16_1().pop();
                     }
                  }

                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCHCIRIHRCIORCCICROORRCCRORRCC(
                        var2x -> {
                           if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                              ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                                 .bridge$extractSubtitleOverlay$v26_1((GuiGraphicsExtractor)var2, var2x);
                           } else {
                              ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
                                 .bridge$renderSubtitleOverlay$v1_21_9((GuiGraphics)var2, var2x);
                           }
                        }
                     );
                  }
               }

               var8.ROIRHOOICOHCIRRHCIICRCRRCCOORR();
               if ((
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35
                        || com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()
                  )
                  && (!this.minecraft.options.hideGui$v1_16_1 || this.minecraft.screen$v1_16_1 != null)) {
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var6,
                     var8,
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var9,
                     var10
                  );
               }

               var7.bridge$endBatch();
               var8.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
               var8.ICHCCRIOOHIIOCROICHOOHRIHRRRHR();
               var8.ROIRHOOICOHCIRRHCIICRCRRCCOORR();
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OORRICCORHIIIRHHRHIIHCOORRIOHI(
                  false
               );
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
                  RenderSystem.enableBlend$v1_16_1();
                  RenderSystem.defaultBlendFunc$v1_16_1();
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @Inject(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render$v1_21_6(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render$v26_2()V"
      )}
   )
   private void lunar$beforeHudRender$v26_1(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CHCOHIROOCRCOORHRRROHCHCRIOOIO();
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()) {
         if (this.minecraft.isGameLoadFinished$v1_20_2() && var2 && this.minecraft.level != null) {
            this.lunar$beforeHudRender(var1.getGameTimeDeltaPartialTick(true));
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render$v26_2()V"
      )}
   )
   private void lunar$beforeHudRender$v26_3(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CHCOHIROOCRCOORHRRROHCHCRIOOIO();
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()) {
         if (this.minecraft.isGameLoadFinished$v1_20_2() && this.gameRenderState$v26_1.shouldRenderLevel$v26_3 && this.minecraft.level != null) {
            this.lunar$beforeHudRender(this.gameRenderState$v26_1.levelRenderState.worldPartialTicks$v26_3);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Inject(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render$v1_21_6(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void lunar$beforeHudRender$v1_21_6(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CHCOHIROOCRCOORHRRROHCHCRIOOIO();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$renderAttackIndicator(
      Gui var1,
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var2,
      PoseStack var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17 && var2 == null) {
         throw new IllegalStateException("GuiGraphics is null");
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
            if (this.minecraft.options.attackIndicator$v1_16_1 != AttackIndicatorStatus.CROSSHAIR) {
               return;
            }
         } else if (this.minecraft.options.attackIndicator$v1_19_pre.get() != AttackIndicatorStatus.CROSSHAIR) {
            return;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getThirdPersonView() == 0
            || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .RROROCHORHHRROIROIHRRCOOHCHCCR()
               .IHRHICRICCIIORCRHRRORRCOOCORRH()
               .get()) {
            if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .COORRRHHORCOOCIIOIHHIHOCCHICOH()
               .OICOHIRCRIHRROICCOIIHRRIOOOHRI()) {
               if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.isVisible()
                  )
                {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
                     RenderSystem.blendFuncSeparate$v1_16_1(SourceFactor.ONE_MINUS_DST_COLOR, DestFactor.ONE_MINUS_SRC_COLOR, SourceFactor.ONE, DestFactor.ZERO);
                  }

                  float var4 = this.minecraft.player.getAttackStrengthScale(0.0F);
                  boolean var5 = false;
                  if (this.minecraft.crosshairPickEntity instanceof LivingEntity && var4 >= 1.0F) {
                     var5 = this.minecraft.player.getCurrentItemAttackStrengthDelay() > 5.0F;
                     var5 &= this.minecraft.crosshairPickEntity.isAlive();
                  }

                  int var6;
                  int var7;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
                     var6 = var2.bridge$guiHeight() / 2 - 7 + 16;
                     var7 = var2.bridge$guiWidth() / 2 - 8;
                  } else {
                     var6 = var1.screenHeight$v1_16_1 / 2 - 7 + 16;
                     var7 = var1.screenWidth$v1_16_1 / 2 - 8;
                  }

                  if (var5) {
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                        GuiGraphicsExtractor var8 = (GuiGraphicsExtractor)var2;
                        var8.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE$v1_20_2, var7, var6, 16, 16);
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                        GuiGraphics var11 = (GuiGraphics)var2;
                        var11.blitSprite$v1_21_6(RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE$v1_20_2, var7, var6, 16, 16);
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
                        GuiGraphics var12 = (GuiGraphics)var2;
                        var12.blitSprite$v1_21_2(RenderType::guiTextured$v1_21_2, Gui.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE$v1_20_2, var7, var6, 16, 16);
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                        GuiGraphics var13 = (GuiGraphics)var2;
                        var13.blitSprite$v1_20_2(Gui.CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE$v1_20_2, var7, var6, 16, 16);
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                        GuiGraphics var14 = (GuiGraphics)var2;
                        var14.blit$v1_20_0(ServerSelectionList.GUI_ICONS_LOCATION$v1_20_0, var7, var6, 68.0F, 94.0F, 16, 16, 256, 256);
                     } else {
                        GuiComponent.blit(var3, var7, var6, 68.0F, 94.0F, 16, 16, 256, 256);
                     }
                  } else if (var4 < 1.0F) {
                     int var15 = (int)(var4 * 17.0F);
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                        GuiGraphicsExtractor var9 = (GuiGraphicsExtractor)var2;
                        var9.blitSprite$v26_1(RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE$v1_20_2, var7, var6, 16, 4);
                        var9.blitSprite$v26_1(
                           RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE$v1_20_2, 16, 4, 0, 0, var7, var6, var15, 4
                        );
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                        GuiGraphics var16 = (GuiGraphics)var2;
                        var16.blitSprite$v1_21_6(RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE$v1_20_2, var7, var6, 16, 4);
                        var16.blitSprite$v1_21_6(
                           RenderPipelines.CROSSHAIR$v1_21_5, Gui.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE$v1_20_2, 16, 4, 0, 0, var7, var6, var15, 4
                        );
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
                        GuiGraphics var17 = (GuiGraphics)var2;
                        var17.blitSprite$v1_21_2(RenderType::guiTextured$v1_21_2, Gui.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE$v1_20_2, var7, var6, 16, 4);
                        var17.blitSprite$v1_21_2(
                           RenderType::guiTextured$v1_21_2, Gui.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE$v1_20_2, 16, 4, 0, 0, var7, var6, var15, 4
                        );
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                        GuiGraphics var18 = (GuiGraphics)var2;
                        var18.blitSprite$v1_20_2(Gui.CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE$v1_20_2, var7, var6, 16, 4);
                        var18.blitSprite$v1_20_2(Gui.CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE$v1_20_2, 16, 4, 0, 0, var7, var6, var15, 4);
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
                        GuiGraphics var19 = (GuiGraphics)var2;
                        var19.blit$v1_20_0(ServerSelectionList.GUI_ICONS_LOCATION$v1_20_0, var7, var6, 36, 94, 16, 4);
                        var19.blit$v1_20_0(ServerSelectionList.GUI_ICONS_LOCATION$v1_20_0, var7, var6, 52, 94, var15, 4);
                     } else {
                        GuiComponent.blit(var3, var7, var6, 36.0F, 94.0F, 16, 4, 256, 256);
                        GuiComponent.blit(var3, var7, var6, 52.0F, 94.0F, var15, 4, 256, 256);
                     }
                  }

                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
                     RenderSystem.defaultBlendFunc$v1_16_1();
                  }
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapWithCondition(
      method = {"renderLevel$v1_16_1", "renderLevel$v1_20_5", "renderLevel$v1_21_0", "renderLevel$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;bobView$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V"
      )}
   )
   private boolean lunar$renderLevel$viewbob(GameRenderer var1, PoseStack var2, float var3) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .CIOCORORHROHROOIIORHIIIRCHCRII();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapWithCondition(
      method = {"renderLevel$v1_21_0", "renderLevel$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;bobView$v26_1(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V"
      )}
   )
   private boolean lunar$renderLevel$viewbob$v26_1(GameRenderer var1, CameraRenderState var2, PoseStack var3) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .CIOCORORHROHROOIIORHIIIRCHCRII();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapWithCondition(
      method = {"renderItemInHand$v1_16_1", "renderItemInHand$v1_20_5", "renderItemInHand$v1_21_6", "renderHand(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/Camera;FZZZ)V", "renderHand(Lnet/minecraft/client/Camera;FLorg/joml/Matrix4f;ZZZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;bobView$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V"
      )}
   )
   private boolean lunar$mapBob$v1_16_5(GameRenderer var1, PoseStack var2, float var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      return !var4.isEnabled() || !var4.HRRHICHOICOHHHROROIOHRHOOCRIIO();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapWithCondition(
      method = {"renderItemInHand$v26_1", "renderItemInHand$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;bobView$v26_1(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V"
      )}
   )
   private boolean lunar$mapBob$v26_1(GameRenderer var1, CameraRenderState var2, PoseStack var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      return !var4.isEnabled() || !var4.HRRHICHOICOHHHROROIOHRHOOCRIIO();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   private float lunar$fovModifier(float var1, float var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> {
               float var3x;
               float var4;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                  var3x = this.oldFov$v1_16_1;
                  var4 = this.fov$v1_16_1;
               } else {
                  var3x = this.oldFovModifier$v1_21_2;
                  var4 = this.fovModifier$v1_21_2;
               }

               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1, var2, var3x, var4
               );
            }
         );
      return var3 != null ? var3.HOCHOHRRCROHRRHIIHIROOCIRCROOO() : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @WrapOperation(
      method = {"getFov$v1_16_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;fov$v1_16_1:D"
      )}
   )
   @Dynamic
   private double lunar$fovModifier$v1_16_1(Options var1, Operation<Double> var2, @Local(argsOnly = true) float var3) {
      return (double)this.lunar$fovModifier(((Double)var2.call(new Object[]{var1})).floatValue(), var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 25
   )
   @ModifyVariable(
      method = {"getFov$v1_16_1"},
      at = {@At(
         value = "STORE",
         ordinal = 1
      )},
      ordinal = 0
   )
   private double lunar$fovModifier$v1_19_pre(double var1, @Local(argsOnly = true) float var3) {
      return (double)this.lunar$fovModifier((float)var1, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"getFov$v1_16_1(Lnet/minecraft/client/Camera;FZ)D"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$getZoomLevel$v1_16_1(Camera var1, float var2, boolean var3, CallbackInfoReturnable<Double> var4) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (float)((Double)var4.getReturnValue()).doubleValue(), var2, 0.0F, 0.0F
               )
         );
      if (var5 != null) {
         if (var5.isCancelled() || (double)var5.HOCHOHRRCROHRRHIIHIROOCIRCROOO() != (Double)var4.getReturnValue()) {
            var4.setReturnValue((double)var5.HOCHOHRRCROHRRHIIHIROOCIRCROOO());
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 35
   )
   @ModifyVariable(
      method = {"getFov$v1_21_2"},
      at = {@At(
         value = "STORE",
         ordinal = 1
      )},
      ordinal = 1
   )
   private float lunar$fovModifier$v1_21_2(float var1, @Local(argsOnly = true) float var2) {
      return this.lunar$fovModifier(var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 35
   )
   @Inject(
      method = {"getFov$v1_21_2"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$getZoomLevel$v1_21_2(Camera var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var5 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (Float)var4.getReturnValue(), var2, 0.0F, 0.0F
               )
         );
      if (var5 != null) {
         if (var5.isCancelled() || var5.HOCHOHRRCROHRRHIIHIROOCIRCROOO() != (Float)var4.getReturnValue()) {
            var4.setReturnValue(var5.HOCHOHRRCROHRRHIIHIROOCIRCROOO());
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @ModifyExpressionValue(
      method = {"getFov$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/material/FluidState;isEmpty()Z"
      )}
   )
   private boolean lunar$fluidFovModifier$v1_16_5(boolean var1) {
      return var1 || this.lunar$isFovModifierCancelled();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 35
   )
   @ModifyExpressionValue(
      method = {"getFov$v1_16_1", "getFov$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getFluidInCamera$v1_17_0()Lnet/minecraft/world/level/material/FogType;"
      )}
   )
   private FogType lunar$fluidFovModifier$v1_17_0(FogType var1) {
      return (var1 == FogType.WATER || var1 == FogType.LAVA) && this.lunar$isFovModifierCancelled() ? FogType.NONE : var1;
   }

   @Unique
   private boolean lunar$isFovModifierCancelled() {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI var1 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI(
                  1.0F
               )
         );
      return var1 != null && var1.isCancelled();
   }

   @Inject(
      method = {"render$v1_16_1", "render$v1_21_0", "render$v26_3"},
      at = {@At("HEAD")}
   )
   private void onRender(CallbackInfo var1) {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RIHIOICCOIIIROCHICROORHHHIRROI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lcom/mojang/math/Matrix4f;)V"
      )}
   )
   private PoseStack lunar$captureModelView$v1_16_1(PoseStack var1) {
      this.lunar$savedModelView$v1_16_1 = var1.last().pose$v1_16_1().copy();
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @ModifyArg(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V"
      )}
   )
   private PoseStack lunar$captureModelView$v1_19_3(PoseStack var1) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(var1.last().pose$v1_19_3());
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_20_5(FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private void lunar$captureModelView$v1_20_5(float var1, long var2, CallbackInfo var4) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_0(Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private void lunar$captureModelView$v1_21_0(DeltaTracker var1, CallbackInfo var2) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private void lunar$captureModelView$v1_21_2(DeltaTracker var1, CallbackInfo var2) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_4(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private void lunar$captureModelView$v1_21_4(DeltaTracker var1, CallbackInfo var2) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_6(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )}
   )
   private void lunar$captureModelView$v1_21_6(DeltaTracker var1, CallbackInfo var2) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_9(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )}
   )
   private void lunar$captureModelView$v1_21_9(DeltaTracker var1, CallbackInfo var2) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v26_1(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZLnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;)V"
      )}
   )
   private void lunar$captureModelView$v26_1(DeltaTracker var1, CallbackInfo var2) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )}
   )
   private void lunar$captureModelView$v26_2(DeltaTracker var1, CallbackInfo var2) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"renderLevel$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_3(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZZ)V"
      )}
   )
   private void lunar$captureModelView$v26_3(CallbackInfo var1) {
      this.lunar$savedModelView$v1_19_3 = new org.joml.Matrix4f(RenderSystem.modelViewStack$v1_20_5);
      this.lunar$savedModelView$v1_19_3.mul(this.gameRenderState$v26_1.levelRenderState.cameraRenderState.viewRotationMatrix);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lcom/mojang/math/Matrix4f;)V"
      )}
   )
   private Matrix4f lunar$captureProjection$v1_16_1(Matrix4f var1) {
      this.lunar$savedProjection$v1_16_1 = var1.copy();
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @ModifyArg(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V"
      )}
   )
   private org.joml.Matrix4f lunar$captureProjection$v1_19_3(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @ModifyArg(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_20_5(FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 7
   )
   private org.joml.Matrix4f lunar$captureProjection$v1_20_5(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_0(Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 6
   )
   private org.joml.Matrix4f lunar$captureProjection$v1_21_0(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 7
   )
   private org.joml.Matrix4f lunar$captureProjection$v1_21_2(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_4(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 6
   )
   private org.joml.Matrix4f lunar$captureProjection$v1_21_4(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_6(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )},
      index = 5
   )
   private org.joml.Matrix4f lunar$captureProjection$v1_21_6(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_9(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )},
      index = 5
   )
   private org.joml.Matrix4f lunar$captureProjection$v1_21_9(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ProjectionMatrixBuffer;getBuffer$v26_1(Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;",
         ordinal = 0
      )}
   )
   private org.joml.Matrix4f lunar$captureProjection$v26_1(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @ModifyArg(
      method = {"renderLevel$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ProjectionMatrixBuffer;getBuffer$v26_3(Lorg/joml/Matrix4f;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;",
         ordinal = 0
      )}
   )
   private org.joml.Matrix4f lunar$captureProjection$v26_3(org.joml.Matrix4f var1) {
      this.lunar$savedProjection$v1_19_3 = new org.joml.Matrix4f(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @ModifyArg(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_20_5(FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 6
   )
   private org.joml.Matrix4f lunar$mulModelView$v1_20_5(org.joml.Matrix4f var1) {
      this.lunar$savedModelView$v1_19_3.mul(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_0(Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 5
   )
   private org.joml.Matrix4f lunar$mulModelView$v1_21_0(org.joml.Matrix4f var1) {
      this.lunar$savedModelView$v1_19_3.mul(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 6
   )
   private org.joml.Matrix4f lunar$mulModelView$v1_21_2(org.joml.Matrix4f var1) {
      this.lunar$savedModelView$v1_19_3.mul(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_4(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 5
   )
   private org.joml.Matrix4f lunar$mulModelView$v1_21_4(org.joml.Matrix4f var1) {
      this.lunar$savedModelView$v1_19_3.mul(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_6(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )},
      index = 4
   )
   private org.joml.Matrix4f lunar$captureModelView$v1_21_6(org.joml.Matrix4f var1) {
      this.lunar$savedModelView$v1_19_3.mul(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_9(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )},
      index = 4
   )
   private org.joml.Matrix4f lunar$captureModelView$v1_21_9(org.joml.Matrix4f var1) {
      this.lunar$savedModelView$v1_19_3.mul(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v26_1(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZLnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;)V"
      )},
      index = 4
   )
   private Matrix4fc lunar$captureModelView$v26_1(Matrix4fc var1) {
      this.lunar$savedModelView$v1_19_3.mul(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )},
      index = 4
   )
   private Matrix4fc lunar$captureModelView$v26_2(Matrix4fc var1) {
      this.lunar$savedModelView$v1_19_3.mul(var1);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lcom/mojang/math/Matrix4f;)V"
      )}
   )
   private Camera lunar$captureCamera$v1_16_1(Camera var1) {
      this.lunar$savedCamera = var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @ModifyArg(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V"
      )}
   )
   private Camera lunar$captureCamera$v1_19_3(Camera var1) {
      this.lunar$savedCamera = var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @ModifyArg(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_20_5(FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private Camera lunar$captureCamera$v1_20_5(Camera var1) {
      this.lunar$savedCamera = var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_0(Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private Camera lunar$captureCamera$v1_21_0(Camera var1) {
      this.lunar$savedCamera = var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private Camera lunar$captureCamera$v1_21_2(Camera var1) {
      this.lunar$savedCamera = var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_4(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )}
   )
   private Camera lunar$captureCamera$v1_21_4(Camera var1) {
      this.lunar$savedCamera = var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_6(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )}
   )
   private Camera lunar$captureCamera$v1_21_6(Camera var1) {
      this.lunar$savedCamera = var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_9(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )}
   )
   private Camera lunar$captureCamera$v1_21_9(Camera var1) {
      this.lunar$savedCamera = var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v26_1(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZLnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;)V"
      )}
   )
   private CameraRenderState lunar$captureCamera$v26_1(CameraRenderState var1) {
      this.lunar$savedCamera = this.mainCamera;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )}
   )
   private CameraRenderState lunar$captureCamera$v26_2(CameraRenderState var1) {
      this.lunar$savedCamera = this.mainCamera;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @ModifyArg(
      method = {"renderLevel$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_3(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZZ)V"
      )}
   )
   private CameraRenderState lunar$captureCamera$v26_3(CameraRenderState var1) {
      this.lunar$savedCamera = this.mainCamera;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;render$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;F)V"
      )}
   )
   private void lunar$beforeHudRender$v1_16_1(float var1, long var2, boolean var4, CallbackInfo var5) {
      this.lunar$beforeHudRender(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 23
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;render$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;F)V"
      )}
   )
   private void lunar$beforeHudRender$v1_20(float var1, long var2, boolean var4, CallbackInfo var5) {
      this.lunar$beforeHudRender(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Inject(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;render$v1_21_0(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"
      )}
   )
   private void lunar$beforeHudRender$v1_21(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      this.lunar$beforeHudRender(var1.getGameTimeDeltaPartialTick(true));
   }

   @Unique
   private void lunar$beforeHudRender(float var1) {
      if (this.lunar$savedCamera != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
            if (this.lunar$savedModelView$v1_16_1 == null || this.lunar$savedProjection$v1_16_1 == null) {
               return;
            }
         } else if (this.lunar$savedModelView$v1_19_3 == null || this.lunar$savedProjection$v1_19_3 == null) {
            return;
         }

         Runnable var2 = () -> {
            RenderTarget var2x = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               RenderSystem.getDevice$v26_3().createCommandEncoder().clearDepthTexture(var2x.getDepthTexture$v26_3(), 0.0);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               RenderSystem.getDevice$v26_1().createCommandEncoder().clearDepthTexture(var2x.getDepthTexture$v1_21_5(), 0.0);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               RenderSystem.getDevice$v26_1().createCommandEncoder().clearDepthTexture(var2x.getDepthTexture$v1_21_5(), 1.0);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
               RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearDepthTexture(var2x.getDepthTexture$v1_21_5(), 1.0);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               RenderSystem.clear$v1_21_2(256);
            } else {
               RenderSystem.clear$v1_16_1(256, Minecraft.ON_OSX$v1_16_1);
            }

            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
               .bridge$getRenderBuffers()
               .bridge$bufferSource();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var4x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                     new PoseStack()
                  )
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3x)
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
            var4x.push();
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var4x,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.lunar$savedCamera,
               var1
            );
            var3x.bridge$endBatch();
            var4x.pop();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               RenderSystem.getDevice$v26_3().createCommandEncoder().clearDepthTexture(var2x.getDepthTexture$v26_3(), 0.0);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
               RenderSystem.getDevice$v26_1().createCommandEncoder().clearDepthTexture(var2x.getDepthTexture$v1_21_5(), 0.0);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               RenderSystem.getDevice$v26_1().createCommandEncoder().clearDepthTexture(var2x.getDepthTexture$v1_21_5(), 1.0);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
               RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearDepthTexture(var2x.getDepthTexture$v1_21_5(), 1.0);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               RenderSystem.clear$v1_21_2(256);
            } else {
               RenderSystem.clear$v1_16_1(256, Minecraft.ON_OSX$v1_16_1);
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
               var4x.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
            }
         };
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            RenderSystem.matrixMode$v1_16_1(5889);
            RenderSystem.pushMatrix$v1_16_1();
            RenderSystem.loadIdentity$v1_16_1();
            RenderSystem.multMatrix$v1_16_1(this.lunar$savedProjection$v1_16_1);
            RenderSystem.matrixMode$v1_16_1(5888);
            RenderSystem.pushMatrix$v1_16_1();
            RenderSystem.loadIdentity$v1_16_1();
            RenderSystem.multMatrix$v1_16_1(this.lunar$savedModelView$v1_16_1);
            var2.run();
            RenderSystem.matrixMode$v1_16_1(5889);
            RenderSystem.popMatrix$v1_16_1();
            RenderSystem.matrixMode$v1_16_1(5888);
            RenderSystem.popMatrix$v1_16_1();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
            Matrix4f var3 = RenderSystem.getProjectionMatrix$v1_17_0();
            PoseStack var4 = RenderSystem.getModelViewStack$v1_17_0();

            try {
               RenderSystem.setProjectionMatrix$v1_17_0(this.lunar$savedProjection$v1_16_1);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_17_0(
                  new PoseStack()
               );
               RenderSystem.getModelViewStack$v1_17_0().setIdentity$v1_17_0();
               RenderSystem.getModelViewStack$v1_17_0().mulPoseMatrix$v1_17_0(this.lunar$savedModelView$v1_16_1);
               RenderSystem.applyModelViewMatrix$v1_17_0();
               var2.run();
            } finally {
               RenderSystem.setProjectionMatrix$v1_17_0(var3);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_17_0(
                  var4
               );
               RenderSystem.applyModelViewMatrix$v1_17_0();
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
            org.joml.Matrix4f var53 = RenderSystem.getProjectionMatrix$v1_19_3();
            PoseStack var58 = RenderSystem.getModelViewStack$v1_17_0();

            try {
               RenderSystem.setProjectionMatrix$v1_19_3(this.lunar$savedProjection$v1_19_3);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_17_0(
                  new PoseStack()
               );
               RenderSystem.getModelViewStack$v1_17_0().setIdentity$v1_17_0();
               RenderSystem.getModelViewStack$v1_17_0().mulPoseMatrix$v1_19_3(this.lunar$savedModelView$v1_19_3);
               RenderSystem.applyModelViewMatrix$v1_17_0();
               var2.run();
            } finally {
               RenderSystem.setProjectionMatrix$v1_19_3(var53);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_17_0(
                  var58
               );
               RenderSystem.applyModelViewMatrix$v1_17_0();
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
            VertexSorting var54 = RenderSystem.getVertexSorting$v1_20_0();
            org.joml.Matrix4f var59 = RenderSystem.getProjectionMatrix$v1_19_3();
            PoseStack var5 = RenderSystem.getModelViewStack$v1_17_0();

            try {
               RenderSystem.setProjectionMatrix$v1_20_0(this.lunar$savedProjection$v1_19_3, VertexSorting.DISTANCE_TO_ORIGIN);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_17_0(
                  new PoseStack()
               );
               RenderSystem.getModelViewStack$v1_17_0().setIdentity$v1_17_0();
               RenderSystem.getModelViewStack$v1_17_0().mulPoseMatrix$v1_19_3(this.lunar$savedModelView$v1_19_3);
               RenderSystem.applyModelViewMatrix$v1_17_0();
               var2.run();
            } finally {
               RenderSystem.setProjectionMatrix$v1_20_0(var59, var54);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_17_0(
                  var5
               );
               RenderSystem.applyModelViewMatrix$v1_17_0();
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            VertexSorting var55 = RenderSystem.getVertexSorting$v1_20_0();
            org.joml.Matrix4f var60 = RenderSystem.getProjectionMatrix$v1_19_3();
            Matrix4fStack var64 = RenderSystem.modelViewStack$v1_20_5;

            try {
               RenderSystem.setProjectionMatrix$v1_20_0(this.lunar$savedProjection$v1_19_3, VertexSorting.DISTANCE_TO_ORIGIN);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_20_5(
                  new Matrix4fStack(10)
               );
               RenderSystem.modelViewStack$v1_20_5.identity();
               RenderSystem.modelViewStack$v1_20_5.mul(this.lunar$savedModelView$v1_19_3);
               RenderSystem.applyModelViewMatrix$v1_17_0();
               var2.run();
            } finally {
               RenderSystem.setProjectionMatrix$v1_20_0(var60, var55);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_20_5(
                  var64
               );
               RenderSystem.applyModelViewMatrix$v1_17_0();
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
            ProjectionType var56 = RenderSystem.projectionType$v1_21_2;
            org.joml.Matrix4f var61 = RenderSystem.getProjectionMatrix$v1_19_3();
            Matrix4fStack var65 = RenderSystem.modelViewStack$v1_20_5;

            try {
               RenderSystem.setProjectionMatrix$v1_21_2(this.lunar$savedProjection$v1_19_3, ProjectionType.PERSPECTIVE);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_20_5(
                  new Matrix4fStack(10)
               );
               RenderSystem.modelViewStack$v1_20_5.identity();
               RenderSystem.modelViewStack$v1_20_5.mul(this.lunar$savedModelView$v1_19_3);
               var2.run();
            } finally {
               RenderSystem.setProjectionMatrix$v1_21_2(var61, var56);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_20_5(
                  var65
               );
            }
         } else {
            RenderSystem.backupProjectionMatrix$v1_17_0();
            Matrix4fStack var57 = RenderSystem.modelViewStack$v1_20_5;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               GpuBufferSlice var62 = this.levelProjectionMatrixBuffer$v26_1.getBuffer$v26_3(this.lunar$savedProjection$v1_19_3);
               RenderSystem.setProjectionMatrix$v26_3(var62, ProjectionType.PERSPECTIVE);
            } else {
               com.mojang.blaze3d.buffers.GpuBufferSlice var63;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
                  var63 = this.levelProjectionMatrixBuffer$v1_21_6.getBuffer(this.lunar$savedProjection$v1_19_3);
               } else {
                  var63 = this.levelProjectionMatrixBuffer$v26_1.getBuffer$v26_1(this.lunar$savedProjection$v1_19_3);
               }

               RenderSystem.setProjectionMatrix$v1_21_6(var63, ProjectionType.PERSPECTIVE);
            }

            try {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_20_5(
                  new Matrix4fStack(10)
               );
               RenderSystem.modelViewStack$v1_20_5.identity();
               RenderSystem.modelViewStack$v1_20_5.mul(this.lunar$savedModelView$v1_19_3);
               var2.run();
            } finally {
               RenderSystem.restoreProjectionMatrix$v1_17_0();
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$setModelViewStack$v1_20_5(
                  var57
               );
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;render$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;IIF)V"
      )}
   )
   @Dynamic
   private void lunar$render$drawScreen$v1_16_1(Screen var1, PoseStack var2, int var3, int var4, float var5, Operation<Void> var6) {
      int var7;
      int var8;
      if (this.lunar$inventoryGuiScale$pre(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
      )) {
         var7 = (int)((float)var3 / this.lunar$inventoryScaleFactor);
         var8 = (int)((float)var4 / this.lunar$inventoryScaleFactor);
      } else {
         var7 = var3;
         var8 = var4;
      }

      Runnable var9 = () -> var6.call(new Object[]{var1, var2, var7, var8, var5});
      this.lunar$drawScreenEvents(var1, var7, var8, var5, var2, null, var9);
      this.lunar$inventoryGuiScale$post(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({15, 16})
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;renderWithTooltip$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;IIF)V"
      )}
   )
   @Dynamic
   private void lunar$render$drawScreen$v1_19_3(Screen var1, PoseStack var2, int var3, int var4, float var5, Operation<Void> var6) {
      int var7;
      int var8;
      if (this.lunar$inventoryGuiScale$pre(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
      )) {
         var7 = (int)((float)var3 / this.lunar$inventoryScaleFactor);
         var8 = (int)((float)var4 / this.lunar$inventoryScaleFactor);
      } else {
         var7 = var3;
         var8 = var4;
      }

      Runnable var9 = () -> var6.call(new Object[]{var1, var2, var7, var8, var5});
      this.lunar$drawScreenEvents(var1, var7, var8, var5, var2, null, var9);
      this.lunar$inventoryGuiScale$post(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
      );
   }

   @Inject(
      method = {"shouldRenderBlockOutline"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/state/BlockState;getMenuProvider(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/MenuProvider;"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/state/BlockState;showAsInteractableInSpectatorMode$v26_3(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/BlockHitResult;)Z"
      )},
      cancellable = true
   )
   private void lunar$showBlockOutlineInSpectator(CallbackInfoReturnable<Boolean> var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIRHCROCRIIOHRORORCOIIIOCHCRIC();
      if (var2.isEnabled() && (Boolean)var2.OIIIICOIHCCHRROCIOCIICRHIORROR().get()) {
         var1.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @WrapOperation(
      method = {"render$v1_16_1", "render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;renderWithTooltip$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;IIF)V"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;renderWithTooltipAndSubtitles$v1_21_9(Lnet/minecraft/client/gui/GuiGraphics;IIF)V"
      )}
   )
   private void lunar$render$drawScreen$v1_20_0(Screen var1, GuiGraphics var2, int var3, int var4, float var5, Operation<Void> var6) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
         .bridge$getPoseStack();
      int var8;
      int var9;
      if (this.lunar$inventoryGuiScale$pre(var7)) {
         var8 = (int)((float)var3 / this.lunar$inventoryScaleFactor);
         var9 = (int)((float)var4 / this.lunar$inventoryScaleFactor);
      } else {
         var8 = var3;
         var9 = var4;
      }

      Runnable var10 = () -> var6.call(new Object[]{var1, var2, var8, var9, var5});
      this.lunar$drawScreenEvents(
         var1,
         var8,
         var9,
         var5,
         (PoseStack)var7,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2,
         var10
      );
      this.lunar$inventoryGuiScale$post(var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractGui$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;extractRenderStateWithTooltipAndSubtitles$v26_1(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"
      )}
   )
   private void lunar$render$drawScreen$v26_1(Screen var1, GuiGraphicsExtractor var2, int var3, int var4, float var5, Operation<Void> var6) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2)
         .bridge$getPoseStack();
      int var8;
      int var9;
      if (this.lunar$inventoryGuiScale$pre(var7)) {
         var8 = (int)((float)var3 / this.lunar$inventoryScaleFactor);
         var9 = (int)((float)var4 / this.lunar$inventoryScaleFactor);
      } else {
         var8 = var3;
         var9 = var4;
      }

      Runnable var10 = () -> var6.call(new Object[]{var1, var2, var8, var9, var5});
      this.lunar$drawScreenEvents(
         var1,
         var8,
         var9,
         var5,
         (PoseStack)var7,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var2,
         var10
      );
      this.lunar$inventoryGuiScale$post(var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"render$v1_16_1", "render$v1_21_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;screen$v1_16_1:Lnet/minecraft/client/gui/screens/Screen;",
         opcode = 180
      )}
   )
   private void lunar$rewindRestoreScreen(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var2 != null) {
         var2.IIOCIROHHOOIRIROHRORIHRCHOCCRO().RRRRCICCRHOICCIOCOICOCICHCCIOH();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractGui$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$rewindReplaceScreen$v26_1(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var2 != null) {
         var2.IIOCIROHHOOIRIROHRORIHRCHOCCRO().HHIIRRRRHHCIRCHOOOHROOIIRIICII();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"extractGui$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;screen$v1_16_1:Lnet/minecraft/client/gui/screens/Screen;"
      )}
   )
   private void lunar$rewindRestoreScreen$v26_1(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var2 != null) {
         var2.IIOCIROHHOOIRIROHRORIHRCHOCCRO().RRRRCICCRHOICCIOCOICOCICHCCIOH();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$drawScreenEvents(
      Screen var1,
      int var2,
      int var3,
      float var4,
      PoseStack var5,
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var6,
      Runnable var7
   ) {
      try {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
               var6x -> {
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                     .bridge$getRenderBuffers()
                     .bridge$bufferSource();
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5
                     )
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7x)
                     .ORHIICHHOORORCHROCCICIIICCRHHI(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                     );
                  if (var6 != null) {
                     var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6);
                  }

                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var9x = var8.CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                  Object var10x = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
                     ? new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                        var6
                     )
                     : new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var9x
                     );
                  return var6x.wrapEvents(
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                           new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                              (double)var2, (double)var3
                           ),
                           var4,
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR)var1,
                           var9x,
                           var10x
                        ),
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                           new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                              (double)var2, (double)var3
                           ),
                           var4,
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR)var1,
                           var9x,
                           var10x
                        )
                  );
               },
               var7
            );
      } catch (Throwable var15) {
         CrashReport var9 = CrashReport.forThrowable(var15, "Rendering screen");
         CrashReportCategory var10 = var9.addCategory("Screen render details");
         var10.setDetail("Screen name", () -> this.minecraft.screen$v1_16_1.getClass().getCanonicalName());
         var10.setDetail(
            "Mouse location",
            () -> String.format(
                  Locale.ROOT, "Scaled: (%d, %d). Absolute: (%f, %f)", var2, var3, this.minecraft.mouseHandler.xpos(), this.minecraft.mouseHandler.ypos()
               )
         );
         int var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
            ? this.minecraft.getWindow().getGuiScale$v1_21_6()
            : (int)this.minecraft.getWindow().getGuiScale$v1_16_1();
         var10.setDetail(
            "Screen size",
            () -> String.format(
                  Locale.ROOT,
                  "Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %i",
                  this.minecraft.getWindow().getGuiScaledWidth(),
                  this.minecraft.getWindow().getGuiScaledHeight(),
                  this.minecraft.getWindow().getWidth(),
                  this.minecraft.getWindow().getHeight(),
                  var11
               )
         );
         throw new ReportedException(var9);
      } finally {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIOOHHRRHORIORCORRHRHOCRIIHCC();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"getFov$v1_16_1", "getFov$v1_21_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindFreeCamFOV(Camera var1, float var2, boolean var3, CallbackInfoReturnable<Number> var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> !var0.HCCRCIHCIORCOHIICRCOIHICOIICOR().RRIROCIRIIHICICIRIICCCRRHRORCH().isFixedToPlayer())) {
         double var5;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
            var5 = this.minecraft.options.fov$v1_16_1;
         } else {
            var5 = (double)((Integer)this.minecraft.options.fov$v1_19_pre.get()).intValue();
         }

         double var7 = var5;
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var9 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               () -> {
                  float var4x;
                  float var5x;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                     var4x = this.oldFov$v1_16_1;
                     var5x = this.fov$v1_16_1;
                  } else {
                     var4x = this.oldFovModifier$v1_21_2;
                     var5x = this.fovModifier$v1_21_2;
                  }

                  return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (float)var7, var2, var4x, var5x
                  );
               }
            );
         if (var9 != null) {
            var5 = (double)var9.HOCHOHRRCROHRRHIIHIROOCIRCROOO();
         }

         double var10 = var5;
         var9 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     (float)var10, var2, 0.0F, 0.0F
                  )
            );
         if (var9 != null && (var9.isCancelled() || (double)var9.HOCHOHRRCROHRRHIIHIROOCIRCROOO() != var5)) {
            var5 = (double)var9.HOCHOHRRCROHRRHIIHIROOCIRCROOO();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
            var4.setReturnValue(var5);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            var4.setReturnValue(var5);
         } else {
            var4.setReturnValue((float)var5);
         }
      }
   }

   @WrapOperation(
      method = {"getFov"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;screen"
      )}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      present = {"optifine"}
   )
   private Screen lunar$rewindAllowZoom(Minecraft var1, Operation<Screen> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
         ? null
         : (Screen)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Overlay;render(Lcom/mojang/blaze3d/vertex/PoseStack;IIF)V"
      )}
   )
   @Dynamic
   private void lunar$rewindForceRenderScreen$overlay$v1_16_1(Overlay var1, PoseStack var2, int var3, int var4, float var5, Operation<Void> var6) {
      var6.call(new Object[]{var1, var2, var3, var4, var5});
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var7 != null) {
         var7.IIOCIROHHOOIRIROHRORIHRCHOCCRO().RRRRCICCRHOICCIOCOICOCICHCCIOH();
         if (this.minecraft.screen$v1_16_1 != null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               this.minecraft.screen$v1_16_1.renderWithTooltip$v1_19_3(var2, var3, var4, var5);
            } else {
               this.minecraft.screen$v1_16_1.render$v1_16_1(var2, var3, var4, var5);
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 23
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Overlay;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V"
      )}
   )
   private void lunar$rewindForceRenderScreen$overlay$v1_20_0(Overlay var1, GuiGraphics var2, int var3, int var4, float var5, Operation<Void> var6) {
      var6.call(new Object[]{var1, var2, var3, var4, var5});
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var7 != null) {
         var7.IIOCIROHHOOIRIROHRORIHRCHOCCRO().RRRRCICCRHOICCIOCOICOCICHCCIOH();
         if (this.minecraft.screen$v1_16_1 != null) {
            this.minecraft.screen$v1_16_1.renderWithTooltip$v1_20_0(var2, var3, var4, var5);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @WrapOperation(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Overlay;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V"
      )}
   )
   private void lunar$rewindForceRenderScreen$overlay$v1_21_0(Overlay var1, GuiGraphics var2, int var3, int var4, float var5, Operation<Void> var6) {
      var6.call(new Object[]{var1, var2, var3, var4, var5});
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var7 != null) {
         var7.IIOCIROHHOOIRIROHRORIHRCHOCCRO().RRRRCICCRHOICCIOCOICOCICHCCIOH();
         if (this.minecraft.screen$v1_16_1 != null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32) {
               this.minecraft.screen$v1_16_1.renderWithTooltip$v1_20_0(var2, var3, var4, var5);
            } else {
               this.minecraft.screen$v1_16_1.renderWithTooltipAndSubtitles$v1_21_9(var2, var3, var4, var5);
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"extractGui$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Overlay;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"
      )}
   )
   private void lunar$rewindForceRenderScreen$overlay$v26_1(Overlay var1, GuiGraphicsExtractor var2, int var3, int var4, float var5, Operation<Void> var6) {
      var6.call(new Object[]{var1, var2, var3, var4, var5});
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var7 != null && this.minecraft.screen$v1_16_1 != null) {
         this.minecraft.screen$v1_16_1.extractRenderStateWithTooltipAndSubtitles$v26_1(var2, var3, var4, var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"render$v1_21_0", "render$v26_3"},
      at = {@At("TAIL")}
   )
   private void lunar$rewindRestoreScreen$2$v26_1(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var2 != null) {
         var2.IIOCIROHHOOIRIROHRORIHRCHOCCRO().RRRRCICCRHOICCIOCOICOCICHCCIOH();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @WrapOperation(
      method = {"render$v1_21_0", "extract$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;isGameLoadFinished$v1_20_2()Z"
      )}
   )
   private boolean lunar$rewindForceRenderScreen$gameLoadFinished$v1_21_0(Minecraft var1, Operation<Boolean> var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      return var3.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC() ? true : (Boolean)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Inject(
      method = {"displayItemActivation"},
      at = {@At("RETURN")}
   )
   private void lunar$onDisplayItemActivation(ItemStack var1, CallbackInfo var2) {
      if (this.lunar$isTotemAnimationOverriden()) {
         this.itemActivationTicks$v1_16_1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .CCOCOHIHROHHORCOHRCIOOCOHIOHIR()
            .HCHORIRCHHRRHRHIRRHCHIIHCOOOIH();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @WrapMethod(
      method = {"renderItemActivationAnimation$v1_16_1"}
   )
   private void lunar$onRenderItemActivation$v1_16_1(int var1, int var2, float var3, Operation<Void> var4) {
      if (!this.lunar$shouldSkipActivationAnimation()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            RenderSystem.enableAlphaTest$v1_16_1();
            RenderSystem.pushMatrix$v1_16_1();
            RenderSystem.pushLightingAttributes$v1_16_1();
         }

         RenderSystem.enableDepthTest$v1_16_1();
         RenderSystem.disableCull$v1_16_1();
         PoseStack var5 = new PoseStack();
         Runnable var6 = () -> {
            BufferSource var2x = this.renderBuffers.bufferSource$v1_16_1();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
               this.minecraft
                  .getItemRenderer$v1_16_1()
                  .renderStatic$v1_16_1(this.itemActivationItem$v1_16_1, TransformType.FIXED, 15728880, OverlayTexture.NO_OVERLAY, var5, var2x);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
               this.minecraft
                  .getItemRenderer$v1_16_1()
                  .renderStatic$v1_17_0(this.itemActivationItem$v1_16_1, TransformType.FIXED, 15728880, OverlayTexture.NO_OVERLAY, var5, var2x, 0);
            } else {
               this.minecraft
                  .getItemRenderer$v1_16_1()
                  .renderStatic$v1_19_4(
                     this.itemActivationItem$v1_16_1, ItemDisplayContext.FIXED, 15728880, OverlayTexture.NO_OVERLAY, var5, var2x, this.minecraft.level, 0
                  );
            }

            var2x.endBatch();
         };
         if (!this.lunar$renderTotemAnimation(var5, var1, var2, var3, var6)) {
            var4.call(new Object[]{var1, var2, var3});
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            RenderSystem.popAttributes$v1_16_1();
            RenderSystem.popMatrix$v1_16_1();
         }

         RenderSystem.enableCull$v1_16_1();
         RenderSystem.disableDepthTest$v1_16_1();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 29
   )
   @WrapMethod(
      method = {"renderItemActivationAnimation$v1_21_0"}
   )
   private void lunar$onRenderItemActivation$v1_21(GuiGraphics var1, float var2, Operation<Void> var3) {
      if (!this.lunar$shouldSkipActivationAnimation()) {
         PoseStack var4 = var1.pose$v1_20_0();
         Runnable var5 = () -> {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var1.drawSpecial$v1_21_2(
                  var2xx -> this.minecraft
                        .getItemRenderer$v1_16_1()
                        .renderStatic$v1_19_4(
                           this.itemActivationItem$v1_16_1,
                           ItemDisplayContext.FIXED,
                           15728880,
                           OverlayTexture.NO_OVERLAY,
                           var4,
                           var2xx,
                           this.minecraft.level,
                           0
                        )
               );
            } else {
               var1.drawManaged$v1_20_0(
                  () -> this.minecraft
                        .getItemRenderer$v1_16_1()
                        .renderStatic$v1_19_4(
                           this.itemActivationItem$v1_16_1,
                           ItemDisplayContext.FIXED,
                           15728880,
                           OverlayTexture.NO_OVERLAY,
                           var4,
                           var1.bufferSource$v1_20_0(),
                           this.minecraft.level,
                           0
                        )
               );
            }
         };
         if (!this.lunar$renderTotemAnimation(var4, var1.guiWidth(), var1.guiHeight(), var2, var5)) {
            var3.call(new Object[]{var1, var2});
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Unique
   private boolean lunar$shouldSkipActivationAnimation() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isHideGui()
         ? true
         : this.itemActivationItem$v1_16_1 == null || this.itemActivationTicks$v1_16_1 <= 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Unique
   private boolean lunar$isTotemAnimationOverriden() {
      if (this.itemActivationItem$v1_16_1 != null && this.itemActivationItem$v1_16_1.getItem() == Items.TOTEM_OF_UNDYING) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
         return var1.isEnabled() && var1.CCOCOHIHROHHORCOHRCIOOCOHIOHIR().isEnabled();
      } else {
         return false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Unique
   private boolean lunar$renderTotemAnimation(PoseStack var1, int var2, int var3, float var4, Runnable var5) {
      if (!this.lunar$isTotemAnimationOverriden()) {
         this.itemActivationTicks$v1_16_1 = Math.min(40, this.itemActivationTicks$v1_16_1);
         return false;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .CCOCOHIHROHHORCOHRCIOOCOHIOHIR();
         if (var6.RICHRIRHICIHOIICRRHRRHRHCHOCCI()) {
            return true;
         } else {
            int var7 = var6.HCHORIRCHHRRHRHIRRHCHIIHCOOOIH();
            int var8 = var7 - this.itemActivationTicks$v1_16_1;
            float var9 = ((float)var8 + var4) / (float)var7;
            var9 = Mth.clamp(var9, 0.0F, 1.0F);
            float var10 = var9 * var9;
            float var11 = var9 * var10;
            float var12 = 10.25F * var11 * var10 + -24.95F * var10 * var10 + 25.5F * var11 + -13.8F * var10 + 4.0F * var9;
            var12 *= (float) Math.PI;
            int var13 = var6.IORCHCCOCCCRIIIRCCIOIHRCCIROIC(var2);
            int var14 = var6.OCHCHIHOCCCCOHOCCCOHOIHICOCOCO(var3);
            boolean var15 = var6.RHRIHOOHIIHRHRHHIROHRHIHIHOCOH();
            float var16 = var15 ? this.itemActivationOffX$v1_16_1 * (float)(var13 / 4) : 0.0F;
            float var17 = var15 ? this.itemActivationOffY$v1_16_1 * (float)(var14 / 4) : 0.0F;
            var1.pushPose();
            var1.translate(
               (double)(var6.CHORRCOHCRROIOCRHRCCHRIIIHCHIR(var13 / 2) + var16 * Mth.abs(Mth.sin$v1_16_1(var12 * 2.0F))),
               (double)(var6.RIIRCHROICOICIIOHCRRRIRRROCORI(var14 / 2) + var17 * Mth.abs(Mth.sin$v1_16_1(var12 * 2.0F))),
               -50.0
            );
            float var18 = 50.0F + 175.0F * var6.CCHHCCRHOHCCOHHRHIRHHCHCCIOHHH(true) * Mth.sin$v1_16_1(var12);
            var1.scale(var18, -var18, var18);
            if (var6.RIRHOICRRHHCROIIOOHHCCCIORICOH()) {
               float var19 = var6.OHOCHIOHCCRIORIIHCRRICCHOORHIO();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
                  var1.mulPose$v1_21_5(Axis.YP.rotationDegrees(900.0F * Mth.abs(Mth.sin$v1_16_1(var12 * var19))));
                  var1.mulPose$v1_21_5(Axis.XP.rotationDegrees(6.0F * Mth.cos$v1_16_1(var9 * 8.0F * var19)));
                  var1.mulPose$v1_21_5(Axis.ZP.rotationDegrees(6.0F * Mth.cos$v1_16_1(var9 * 8.0F * var19)));
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
                  var1.mulPose$v1_19_3(Axis.YP.rotationDegrees(900.0F * Mth.abs(Mth.sin$v1_16_1(var12 * var19))));
                  var1.mulPose$v1_19_3(Axis.XP.rotationDegrees(6.0F * Mth.cos$v1_16_1(var9 * 8.0F * var19)));
                  var1.mulPose$v1_19_3(Axis.ZP.rotationDegrees(6.0F * Mth.cos$v1_16_1(var9 * 8.0F * var19)));
               } else {
                  var1.mulPose$v1_16_1(Vector3f.YP.rotationDegrees(900.0F * Mth.abs(Mth.sin$v1_16_1(var12 * var19))));
                  var1.mulPose$v1_16_1(Vector3f.XP.rotationDegrees(6.0F * Mth.cos$v1_16_1(var9 * 8.0F * var19)));
                  var1.mulPose$v1_16_1(Vector3f.ZP.rotationDegrees(6.0F * Mth.cos$v1_16_1(var9 * 8.0F * var19)));
               }
            }

            var5.run();
            var1.popPose();
            return true;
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
         target = "Lnet/minecraft/client/Camera;getXRot()F",
         ordinal = 0
      )}
   )
   private void lunar$rewindCameraTiltAndShake$v1_16_5(float var1, long var2, PoseStack var4, CallbackInfo var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var6.CRROROCORRCIRRHIIORHICIRIHICIH(
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI::RIIROCOHHROOIHOHHRHCOOCRIOIIIC
      )) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = var6.CIRCRIROCCCOORROOHCCCOIOCOICII()
            .HCCRCIHCIORCOHIICRCOIHICOIICOR();
         float[] var8 = var7.CCOOCROHHORCIHIIROOORHOOCHCRIO();
         var4.mulPose$v1_16_1(Vector3f.YP.rotationDegrees(-var8[1]));
         var4.mulPose$v1_16_1(Vector3f.XP.rotationDegrees(var8[0]));
         if (!var7.RRIROCIRIIHICICIRIICCCRRHRORCH().isFixedToPlayer()) {
            float var9 = ((Double)((List)var7.CCRIOHORIHROOOCHCHHORIICIHIIIH().get()).get(5)).floatValue();
            var4.mulPose$v1_16_1(Vector3f.ZP.rotationDegrees(var9));
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 39
   )
   @Redirect(
      method = {"bobHurt"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/math/Axis;rotationDegrees(F)Lorg/joml/Quaternionf;"
      )}
   )
   private Quaternionf lunar$applyHurtShakeIntensity$v1_19_3(Axis var1, float var2) {
      return var1.rotationDegrees(
         var2
            * OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .ROOHOHRCCOOHOCIOCIRHCRCHCICOIC()
               .RCHCOICOIICRCCORRCROICRRRHIIIO()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"bobHurt$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;rotateDegrees$v26_3(Lcom/mojang/math/Axis;F)V"
      )}
   )
   private void lunar$applyHurtShakeIntensity$v26_3(PoseStack var1, Axis var2, float var3, Operation<Void> var4) {
      var4.call(
         new Object[]{
            var1,
            var2,
            var3
               * OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .ROOHOHRCCOOHOCIOCIRHCRCHCICOIC()
                  .RCHCOICOIICRCCORRCROICRRRHIIIO()
         }
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Redirect(
      method = {"bobHurt"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/math/Vector3f;rotationDegrees(F)Lcom/mojang/math/Quaternion;"
      )}
   )
   private Quaternion lunar$applyHurtShakeIntensity$v1_16_1(Vector3f var1, float var2) {
      return var1.rotationDegrees(
         var2
            * OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .ROOHOHRCCOOHOCIOCIRHCRCHCICOIC()
               .RCHCOICOIICRCCORRCROICRRRHIIIO()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 35
   )
   @WrapOperation(
      method = {"bobHurt"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getHurtDir$v1_19_4()F"
      )}
   )
   private float lunar$removeHurtDirection$v1_19_4(LivingEntity var1, Operation<Float> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ROOHOHRCCOOHOCIOCIRHCRCHCICOIC().isEnabled()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .ROOHOHRCCOOHOCIOCIRHCRCHCICOIC()
               .CRIOCOCCOHOCIOHRIOCIIOHHCIHIIH()
               .get()
         ? 0.0F
         : (Float)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"bobHurt$v26_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/state/level/CameraEntityRenderState;hurtDir:F"
      )}
   )
   private float lunar$removeHurtDirection$v26_1(CameraEntityRenderState var1, Operation<Float> var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ROOHOHRCCOOHOCIOCIRHCRCHCICOIC().isEnabled()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .ROOHOHRCCOOHOCIOCIRHCRCHCICOIC()
               .CRIOCOCCOHOCIOHRIOCIIOHHCIHIIH()
               .get()
         ? 0.0F
         : (Float)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapOperation(
      method = {"bobHurt"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;sin(F)F"
      )}
   )
   private float lunar$legacyHurtcamHook$v1_21_10(float var1, Operation<Float> var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .CCIHOCHIHRIICIOCORRCHCCCOCIRCI()
         .OHHRIOOICHORHHIRHRIOIIRHHHOHIR()) {
         var1 /= 1.15F;
      }

      return (Float)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"bobHurt"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;sin$v1_21_11(D)F"
      )}
   )
   private float lunar$legacyHurtcamHook$v1_21_11(double var1, Operation<Float> var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
         .CCIHOCHIHRIICIOCORRCHCCCOCIRCI()
         .OHHRIOOICHORHHIRHRIOIIRHHHOHIR()) {
         var1 /= 1.15F;
      }

      return (Float)var3.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 19
   )
   @Inject(
      method = {"pick$v1_16_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;hitResult:Lnet/minecraft/world/phys/HitResult;",
         shift = Shift.AFTER,
         opcode = 181,
         ordinal = 2
      )}
   )
   private void apollo$reachCheck$v1_16_1(CallbackInfo var1, @Local(ordinal = 0) Vec3 var2, @Local EntityHitResult var3, @Local(ordinal = 1) Entity var4) {
      if (var4 instanceof AbstractClientPlayer) {
         double var5 = var2.distanceTo(var3.getLocation());
         apollo$reachCheck(var4, var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20,
      max = 21
   )
   @Inject(
      method = {"pick$v1_16_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;crosshairPickEntity:Lnet/minecraft/world/entity/Entity;",
         opcode = 181,
         ordinal = 1
      )}
   )
   private void apollo$reachCheck$v1_20_3(CallbackInfo var1, @Local(ordinal = 0) Vec3 var2, @Local(ordinal = 3) Vec3 var3, @Local(ordinal = 1) Entity var4) {
      if (var4 instanceof AbstractClientPlayer) {
         double var5 = var2.distanceTo(var3);
         apollo$reachCheck(var4, var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @WrapOperation(
      method = {"pick$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/phys/EntityHitResult;getEntity()Lnet/minecraft/world/entity/Entity;"
      )}
   )
   private Entity apollo$reachCheck$v1_20_5(EntityHitResult var1, Operation<Entity> var2) {
      Entity var3 = (Entity)var2.call(new Object[]{var1});
      if (!(var3 instanceof AbstractClientPlayer)) {
         return var3;
      } else {
         double var4 = var1.distanceTo(var3);
         apollo$reachCheck(var3, var4);
         return var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   private static void apollo$reachCheck(Entity var0, double var1) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(PacketEnrichmentModule.class)
         .filter(var0x -> (Boolean)var0x.getOptions().get(PacketEnrichmentModule.PLAYER_ATTACK_PACKET))
         .ifPresent(
            var3 -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var3)
                  .ICORRHHCCHCHOICROCRCOOIHRCOORR()
                  .put(var0.getUUID(), var1)
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/PostChain;process$v1_16_1(F)V"
      )}
   )
   private void lunar$fixNewMotionBlur(PostChain var1, float var2, Operation<Void> var3) {
      RenderSystem.blendFuncSeparate$v1_16_1(770, 771, 770, 771);
      var3.call(new Object[]{var1, var2});
      RenderSystem.defaultBlendFunc$v1_16_1();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @WrapOperation(
      method = {"processBlurEffect$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;getMenuBackgroundBlurriness$v1_20_5()D"
      )}
   )
   @Dynamic
   private double lunar$panoramaBlur$v1_20_5(Options var1, Operation<Double> var2) {
      double var3 = (Double)var2.call(new Object[]{var1});
      if (this.minecraft.level == null && !(var3 <= 0.0)) {
         Window var5 = this.minecraft.getWindow();
         float var6 = (float)Math.min(var5.framebufferWidth, var5.framebufferHeight) / 256.0F;
         float var7 = var6 / 10.0F * 3.0F;
         return Math.max(0.1, (double)var7);
      } else {
         return var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @WrapOperation(
      method = {"processBlurEffect$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;getMenuBackgroundBlurriness$v1_21_0()I"
      )}
   )
   private int lunar$panoramaBlur$v1_21_0(Options var1, Operation<Integer> var2) {
      return this.lunar$panoramaBlur((Integer)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 29
   )
   @WrapOperation(
      method = {"processBlurEffect$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;getMenuBackgroundBlurriness$v1_21_0()I"
      )}
   )
   @Dynamic
   private int lunar$panoramaBlur$v1_21_2(Options var1, Operation<Integer> var2) {
      return this.lunar$panoramaBlur((Integer)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @WrapOperation(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GlobalSettingsUniform;update$v1_21_6(IIDJLnet/minecraft/client/DeltaTracker;I)V"
      )}
   )
   private void lunar$panoramaBlur$v1_21_6(
      GlobalSettingsUniform var1, int var2, int var3, double var4, long var6, DeltaTracker var8, int var9, Operation<Void> var10
   ) {
      var10.call(new Object[]{var1, var2, var3, var4, var6, var8, this.lunar$panoramaBlur(var9)});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GlobalSettingsUniform;update$v1_21_11(IIDJLnet/minecraft/client/DeltaTracker;ILnet/minecraft/client/Camera;Z)V"
      )}
   )
   private void lunar$panoramaBlur$v1_21_11(
      GlobalSettingsUniform var1, int var2, int var3, double var4, long var6, DeltaTracker var8, int var9, Camera var10, boolean var11, Operation<Void> var12
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var6, var8, this.lunar$panoramaBlur(var9), var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @WrapOperation(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GlobalSettingsUniform;update$v26_1(IIDJLnet/minecraft/client/DeltaTracker;ILnet/minecraft/world/phys/Vec3;Z)V"
      )}
   )
   private void lunar$panoramaBlur$v26_1(
      GlobalSettingsUniform var1, int var2, int var3, double var4, long var6, DeltaTracker var8, int var9, Vec3 var10, boolean var11, Operation<Void> var12
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var6, var8, this.lunar$panoramaBlur(var9), var10, var11});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GlobalSettingsUniform;update$v26_3(IIDJFILnet/minecraft/world/phys/Vec3;Z)V"
      )}
   )
   private void lunar$panoramaBlur$v26_3(
      GlobalSettingsUniform var1, int var2, int var3, double var4, long var6, float var8, int var9, Vec3 var10, boolean var11, Operation<Void> var12
   ) {
      var12.call(new Object[]{var1, var2, var3, var4, var6, var8, this.lunar$panoramaBlur(var9), var10, var11});
   }

   @Unique
   private int lunar$panoramaBlur(int var1) {
      if (this.minecraft.level == null && var1 > 0) {
         Window var2 = this.minecraft.getWindow();
         float var3 = (float)Math.min(var2.framebufferWidth, var2.framebufferHeight) / 256.0F;
         float var4 = var3 * 3.0F;
         return (int)Math.max(1.0F, var4);
      } else {
         return var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Inject(
      method = {"preloadUiShader$v1_17_0"},
      at = {@At("RETURN")}
   )
   private void lunar$preloadUiShader(ResourceProvider var1, CallbackInfo var2) {
      if (this.blitShader$v1_17_0 != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2x -> {
                  for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 : var2x) {
                     String[] var7 = var6.bridge$location().bridge$getPath().split("/");
                     String var8 = var7[var7.length - 1];
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.preloadShader$v1_17_0(
                        var1, var8, (VertexFormat)var6.bridge$vertexFormat()
                     );
                     var6.OROIHROHIRIOOOCCICOOOICHRCOCHI(() -> var9);
                  }
               }
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"reloadShaders$v1_17_0"},
      at = {@At("TAIL")}
   )
   private void lunar$injectCustomShaders$v1_17_0(ResourceManager var1, CallbackInfo var2, @Local(ordinal = 1) List<Pair<GlProgram, Consumer<GlProgram>>> var3) {
      this.lunar$injectCustomShaders((ResourceProvider)var1, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 25
   )
   @Inject(
      method = {"reloadShaders$v1_19_3"},
      at = {@At("TAIL")}
   )
   private void lunar$injectCustomShaders$v1_19_3(ResourceProvider var1, CallbackInfo var2, @Local(ordinal = 1) List<Pair<GlProgram, Consumer<GlProgram>>> var3) {
      this.lunar$injectCustomShaders(var1, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Unique
   private void lunar$injectCustomShaders(ResourceProvider var1, List<Pair<GlProgram, Consumer<GlProgram>>> var2) {
      if (this.lunar$programsMap == null) {
         this.lunar$programsMap = new HashMap<>();
      }

      this.lunar$programsMap.clear();
      this.lunar$populateShaderSupplierMap();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var2x -> {
               for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 : var2x) {
                  Object var7 = var1;
                  boolean var8 = true;
                  boolean var9 = com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCOCOHOCHICRCRIIHROCRCHROICICH(
                     var6.bridge$location()
                  );
                  if (var9) {
                     var7 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRICCCOOOHRHCIORRCRRCHHHHOHIIH;
                     var8 = false;
                  }

                  String var10 = var6.bridge$location().bridge$getPath();
                  if (var8) {
                     String[] var11 = var6.bridge$location().bridge$getPath().split("/");
                     var10 = var11[var11.length - 1];
                  }

                  Supplier var14 = this.lunar$programsMap.get(var6.bridge$location());
                  if (var14 == null) {
                     try {
                        ShaderInstance var12 = new ShaderInstance((ResourceProvider)var7, var10, (VertexFormat)var6.bridge$vertexFormat());
                        if (var9) {
                           ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var12)
                              .lunar$markCustomInjectedProgram();
                        }

                        var14 = () -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var12;
                     } catch (IOException var13) {
                        throw new RuntimeException(var13);
                     }
                  }

                  var6.OROIHROHIRIOOOCCICOOOICHRCOCHI(var14);
               }
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Unique
   private void lunar$populateShaderSupplierMap() {
      this.lunar$appendSupplier("core/particle", GameRenderer::getParticleShader$v1_17_0);
      this.lunar$appendSupplier("core/position", GameRenderer::getPositionShader$v1_17_0);
      this.lunar$appendSupplier("core/position_color", GameRenderer::getPositionColorShader$v1_17_0);
      this.lunar$appendSupplier("core/position_color_lightmap", GameRenderer::getPositionColorLightmapShader$v1_17_0);
      this.lunar$appendSupplier("core/position_color_tex_lightmap", GameRenderer::getPositionColorTexLightmapShader$v1_17_0);
      this.lunar$appendSupplier("core/position_tex", GameRenderer::getPositionTexShader$v1_17_0);
      this.lunar$appendSupplier("core/position_tex_color", GameRenderer::getPositionTexColorShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_solid", GameRenderer::getRendertypeSolidShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_cutout_mipped", GameRenderer::getRendertypeCutoutMippedShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_cutout", GameRenderer::getRendertypeCutoutShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_translucent", GameRenderer::getRendertypeTranslucentShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_translucent_moving_block", GameRenderer::getRendertypeTranslucentMovingBlockShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_armor_cutout_no_cull", GameRenderer::getRendertypeArmorCutoutNoCullShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_solid", GameRenderer::getRendertypeEntitySolidShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_cutout", GameRenderer::getRendertypeEntityCutoutShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_cutout_no_cull", GameRenderer::getRendertypeEntityCutoutNoCullShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_cutout_no_cull_z_offset", GameRenderer::getRendertypeEntityCutoutNoCullZOffsetShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_item_entity_translucent_cull", GameRenderer::getRendertypeItemEntityTranslucentCullShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_translucent_cull", GameRenderer::getRendertypeEntityTranslucentCullShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_translucent", GameRenderer::getRendertypeEntityTranslucentShader$v1_17_0);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         this.lunar$appendSupplier("core/rendertype_entity_translucent_emissive", GameRenderer::getRendertypeEntityTranslucentEmissiveShader$v1_19_pre);
      }

      this.lunar$appendSupplier("core/rendertype_entity_smooth_cutout", GameRenderer::getRendertypeEntitySmoothCutoutShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_beacon_beam", GameRenderer::getRendertypeBeaconBeamShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_decal", GameRenderer::getRendertypeEntityDecalShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_no_outline", GameRenderer::getRendertypeEntityNoOutlineShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_shadow", GameRenderer::getRendertypeEntityShadowShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_alpha", GameRenderer::getRendertypeEntityAlphaShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_eyes", GameRenderer::getRendertypeEyesShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_energy_swirl", GameRenderer::getRendertypeEnergySwirlShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_leash", GameRenderer::getRendertypeLeashShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_water_mask", GameRenderer::getRendertypeWaterMaskShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_outline", GameRenderer::getRendertypeOutlineShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_armor_entity_glint", GameRenderer::getRendertypeArmorEntityGlintShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_glint_translucent", GameRenderer::getRendertypeGlintTranslucentShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_glint", GameRenderer::getRendertypeGlintShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_glint", GameRenderer::getRendertypeEntityGlintShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_entity_glint_direct", GameRenderer::getRendertypeEntityGlintDirectShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_text", GameRenderer::getRendertypeTextShader$v1_17_0);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         this.lunar$appendSupplier("core/rendertype_text_background", GameRenderer::getRendertypeTextBackgroundShader$v1_19_4);
      }

      this.lunar$appendSupplier("core/rendertype_text_intensity", GameRenderer::getRendertypeTextIntensityShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_text_see_through", GameRenderer::getRendertypeTextSeeThroughShader$v1_17_0);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         this.lunar$appendSupplier("core/rendertype_text_background_see_through", GameRenderer::getRendertypeTextBackgroundSeeThroughShader$v1_19_4);
      }

      this.lunar$appendSupplier("core/rendertype_text_intensity_see_through", GameRenderer::getRendertypeTextIntensitySeeThroughShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_lightning", GameRenderer::getRendertypeLightningShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_tripwire", GameRenderer::getRendertypeTripwireShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_end_portal", GameRenderer::getRendertypeEndPortalShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_end_gateway", GameRenderer::getRendertypeEndGatewayShader$v1_17_0);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.lunar$appendSupplier("core/rendertype_clouds", GameRenderer::getRendertypeCloudsShader$v1_20_5);
      }

      this.lunar$appendSupplier("core/rendertype_lines", GameRenderer::getRendertypeLinesShader$v1_17_0);
      this.lunar$appendSupplier("core/rendertype_crumbling", GameRenderer::getRendertypeCrumblingShader$v1_17_0);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         this.lunar$appendSupplier("core/rendertype_gui", GameRenderer::getRendertypeGuiShader$v1_20_0);
         this.lunar$appendSupplier("core/rendertype_gui_overlay", GameRenderer::getRendertypeGuiOverlayShader$v1_20_0);
         this.lunar$appendSupplier("core/rendertype_gui_text_highlight", GameRenderer::getRendertypeGuiTextHighlightShader$v1_20_0);
         this.lunar$appendSupplier("core/rendertype_gui_ghost_recipe_overlay", GameRenderer::getRendertypeGuiGhostRecipeOverlayShader$v1_20_0);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
         this.lunar$appendSupplier("core/rendertype_breeze_wind", GameRenderer::getRendertypeBreezeWindShader$v1_20_3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Unique
   private void lunar$appendSupplier(String var1, Supplier<ShaderInstance> var2) {
      this.lunar$programsMap
         .put(
            Identifier.newInstance("minecraft", var1),
            () -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.get()
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1", "renderLevel$v1_20_5", "renderLevel$v1_21_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderHand:Z"
      )}
   )
   @Dynamic
   private boolean lunar$rewind$hideHand$v1_16_1(GameRenderer var1, Operation<Boolean> var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var3 == null) {
         return (Boolean)var2.call(new Object[]{var1});
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = var3.HCCRCIHCIORCOHIICRCOIHICOIICOR();
         return var4.RRIROCIRIIHICICIRIICCCRRHRORCH().isFirstPerson()
               && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderViewEntity()
                  == OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()
            ? (Boolean)var2.call(new Object[]{var1})
            : false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapWithCondition(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand$v1_21_6(FZLorg/joml/Matrix4f;)V"
      )}
   )
   private boolean lunar$rewind$hideHand$v1_21_6(GameRenderer var1, float var2, boolean var3, org.joml.Matrix4f var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var5 == null) {
         return true;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = var5.HCCRCIHCIORCOHIICRCOIHICOIICOR();
         return var6.RRIROCIRIIHICICIRIICCCRRHRORCH().isFirstPerson()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderViewEntity()
               == OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @WrapWithCondition(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand$v26_1(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V"
      )}
   )
   private boolean lunar$rewind$hideHand$v1_21_6(GameRenderer var1, CameraRenderState var2, float var3, Matrix4fc var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var5 == null) {
         return true;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = var5.HCCRCIHCIORCOHIICRCOIHICOIICOR();
         return var6.RRIROCIRIIHICICIRIICCCRRHRORCH().isFirstPerson()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderViewEntity()
               == OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"render3dHud$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand$v26_3(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lcom/mojang/renderpearl/api/textures/GpuTextureView;)V"
      )}
   )
   private boolean lunar$rewind$hideHand$v26_3(GameRenderer var1, CameraRenderState var2, PlayerRenderState var3, GpuTextureView var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var5 == null) {
         return true;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = var5.HCCRCIHCIORCOHIICRCOIHICOIICOR();
         return var6.RRIROCIRIIHICICIRIICCCRRHRORCH().isFirstPerson()
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getRenderViewEntity()
               == OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapOperation(
      method = {"loadEffect$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;getMainRenderTarget$v1_16_1()Lcom/mojang/blaze3d/pipeline/RenderTarget;"
      )}
   )
   private RenderTarget lunar$rewindFramebuffer(Minecraft var1, Operation<RenderTarget> var2) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         return (RenderTarget)var2.call(new Object[]{var1});
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CIRCRIROCCCOORROOHCCCOIOCOICII();
         return (RenderTarget)var3.IIOCIROHHOOIRIROHRORIHRCHOCCRO().HCHHIOOOIRRRIHHIHCICOIHCHCRHCH().IOHRCHRCOORCIIOCCCORIHRIOCCCHH();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapOperation(
      method = {"loadEffect$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/PostChain;resize$v1_16_1(II)V"
      )}
   )
   private void lunar$rewindShadersSize(PostChain var1, int var2, int var3, Operation<Void> var4) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         var4.call(new Object[]{var1, var2, var3});
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CIRCRIROCCCOORROOHCCCOIOCOICII();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var6 = var5.IIOCIROHHOOIRIROHRORIHRCHOCCRO()
            .HCHHIOOOIRRRIHHIHCICOIHCHCRHCH()
            .IOHRCHRCOORCIIOCCCORIHRIOCCCHH();
         var4.call(new Object[]{var1, var6.bridge$framebufferTextureWidth(), var6.bridge$framebufferTextureHeight()});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"displayItemActivation$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$totemHook(ItemStack var1, CallbackInfo var2) {
      if (Minecraft.getInstance().player != null && Objects.equals(var1.getItem(), Items.TOTEM_OF_UNDYING)) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI(
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()
                  )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"renderItemInHand$v1_21_6", "renderItemInHand$v26_1", "renderItemInHand$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindFixReloadCrash$v1_21_6(CallbackInfo var1) {
      if (this.minecraft.gameMode == null) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"update$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$rewindDimensions$v26_1(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      this.lunar$rewindFramebuffer(false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"update$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$rewindDimensions$v26_2(DeltaTracker var1, CallbackInfo var2) {
      this.lunar$rewindFramebuffer(false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"render$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;getMainRenderTarget$v1_16_1()Lcom/mojang/blaze3d/pipeline/RenderTarget;",
         ordinal = 0
      )}
   )
   private RenderTarget lunar$rewindFramebuffer$v26_1(Minecraft var1, Operation<RenderTarget> var2) {
      this.lunar$rewindFramebuffer(true);
      return (RenderTarget)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"render$v1_21_0", "render$v26_3"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/GameRenderer;mainRenderTarget$v26_2:Lcom/mojang/blaze3d/pipeline/RenderTarget;",
         ordinal = 0,
         opcode = 180
      )}
   )
   private RenderTarget lunar$rewindFramebuffer$v26_2(GameRenderer var1, Operation<RenderTarget> var2) {
      this.lunar$rewindFramebuffer(true);
      return (RenderTarget)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"render$v1_21_0", "render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;resize(II)V"
      )}
   )
   private void lunar$rewindResizeMinecraftFramebuffer$v26_1(GameRenderer var1, int var2, int var3, Operation<Void> var4) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var5 != null) {
         var5.IIOCIROHHOOIRIROHRORIHRCHOCCRO().IRCROORRICRHCHOHOIHRRORORIICOR();
      }

      var4.call(new Object[]{var1, this.minecraft.window.getWidth(), this.minecraft.window.getHeight()});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractCamera$v26_1", "extractCamera$v26_3"},
      at = {@At("TAIL")}
   )
   private void lunar$extractViewMatrix(CallbackInfo var1, @Local CameraRenderState var2) {
      com.moonsworth.lunar.client.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
         new org.joml.Matrix4f(var2.viewRotationMatrix)
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private void lunar$rewindFramebuffer(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         Minecraft var2 = Minecraft.getInstance();
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI();
         if (var3.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()
            && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
                  .RCCIRRIOCRHOORRHOIRHRIRIICRRHH()
               == com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IHIHRIICHHIHRCIRCCCRIHRHOIOHRC
            )
          {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = var3.CIRCRIROCCCOORROOHCCCOIOCOICII();
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = var4.ICCRIHCCRHCOICCRCOOOIHCCOROIOR()
               .CCICCCRHRRHOOOICCOCICOIOCCIHOR();
            if (var5 != null) {
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var6 = var4.IIOCIROHHOOIRIROHRORIHRCHOCCRO();
               boolean var7;
               if (var1) {
                  var7 = var6.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var2.window.framebufferWidth, var2.window.framebufferHeight, false);
               } else {
                  var7 = var6.OORCIIICCRCICIIOORRCHCROCRHCII(var2.window.framebufferWidth, var2.window.framebufferHeight);
               }

               if (var7) {
                  var2.window.framebufferWidth = var6.getWidth();
                  var2.window.framebufferHeight = var6.getHeight();
                  int var8 = var2.window
                     .calculateScale(
                        OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getGuiScale(), var2.isEnforceUnicode()
                     );
                  var2.window
                     .setGuiScale$v1_21_6(
                        (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                           (double)var8
                        )
                     );
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     new CORIOICICHCORORHHHORRIROHHHIOI(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
                     )
                  );
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"render$v1_21_0", "render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;endFrame$v26_1()V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$webosr$runTick$tail$v26_2(CallbackInfo var1) {
      this.lunar$webosr$runTick$tail();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Unique
   private void lunar$webosr$runTick$tail() {
      boolean var1 = com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHHRHCOIOCHCOOOROOCHOIICCHOOIH()
         && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .OCRCHIOHIOHRHOCHCHIRHHRHRICCRC();
      if (this.minecraft.gui.overlay$v26_2 == null && !var1) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC var2 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            .bridge$getRenderBuffers();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var2
               != null
            ? var2.bridge$bufferSource()
            : null;
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                  .RHRCOIOIHCOCRCIORROCCOCRIRHCIH()
            )
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                  new PoseStack()
               )
            )
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3)
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            () -> {
               var4.push();
               com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                  .IICORCHRCRCHRIRHCRRORIIRORCHCC(
                     new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var4
                     )
                  );
               var4.pop();
               if (var3 != null) {
                  var3.bridge$endBatch();
               }
            },
            true
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"renderLevel$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$offsetCamera$v1_16_1(float var1, long var2, PoseStack var4, CallbackInfo var5) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORRHRRCRCIOOCRHIOOCHRHHOCHROHO(
         var1
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @Inject(
      method = {"renderLevel$v1_20_5"},
      at = {@At("HEAD")}
   )
   private void lunar$offsetCamera$v1_20_5(float var1, long var2, CallbackInfo var4) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORRHRRCRCIOOCRHIOOCHRHHOCHROHO(
         var1
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 35
   )
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At("HEAD")}
   )
   private void lunar$offsetCamera(DeltaTracker var1, CallbackInfo var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORRHRRCRCIOOCRHIOOCHRHHOCHROHO(
         var1.getGameTimeDeltaPartialTick(true)
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extract$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;extractLevel$v26_1(Lnet/minecraft/client/DeltaTracker;Lnet/minecraft/client/Camera;F)V"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/extract/LevelExtractor;extract(Lnet/minecraft/client/DeltaTracker;Lnet/minecraft/client/Camera;F)V"
      )}
   )
   private void lunar$offsetCamera$v26_1(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORRHRRCRCIOOCRHIOOCHRHHOCHROHO(
         var1.getGameTimeDeltaPartialTick(true)
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lcom/mojang/math/Matrix4f;)V"
      )}
   )
   private void lunar$offsetCameraModelView$v1_16_1(
      LevelRenderer var1,
      PoseStack var2,
      float var3,
      long var4,
      boolean var6,
      Camera var7,
      GameRenderer var8,
      LightTexture var9,
      Matrix4f var10,
      Operation<Void> var11
   ) {
      if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         )
       {
         var11.call(new Object[]{var1, var2, var3, var4, var6, var7, var8, var9, var10});
      } else {
         var2.translate(
            (double)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHOCHHCHCOHIRCHIHRORCHOOCOIROC(),
            (double)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIHRHIRRIOHRIOCIICRIRHHICORCHI(),
            (double)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHOCRRCCRHRCRHHHHIRHOCHCORORI()
         );
         var11.call(new Object[]{var1, var2, var3, var4, var6, var7, var8, var9, var10});
         var2.translate(
            (double)(
               -com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHOCHHCHCOHIRCHIHRORCHOOCOIROC()
            ),
            (double)(
               -com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIHRHIRRIOHRIOCIICRIRHHICORCHI()
            ),
            (double)(
               -com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHOCRRCCRHRCRHHHHIRHOCHCORORI()
            )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @WrapOperation(
      method = {"renderLevel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;)V"
      )}
   )
   private void lunar$offsetCameraModelView$v1_19_3(
      LevelRenderer var1,
      PoseStack var2,
      float var3,
      long var4,
      boolean var6,
      Camera var7,
      GameRenderer var8,
      LightTexture var9,
      org.joml.Matrix4f var10,
      Operation<Void> var11
   ) {
      if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         )
       {
         var11.call(new Object[]{var1, var2, var3, var4, var6, var7, var8, var9, var10});
      } else {
         var2.translate(
            (double)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHOCHHCHCOHIRCHIHRORCHOOCOIROC(),
            (double)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIHRHIRRIOHRIOCIICRIRHHICORCHI(),
            (double)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHOCRRCCRHRCRHHHHIRHOCHCORORI()
         );
         var11.call(new Object[]{var1, var2, var3, var4, var6, var7, var8, var9, var10});
         var2.translate(
            (double)(
               -com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHOCHHCHCOHIRCHIHRORCHOOCOIROC()
            ),
            (double)(
               -com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIHRHIRRIOHRIOCIICRIRHHICORCHI()
            ),
            (double)(
               -com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHOCRRCCRHRCRHHHHIRHOCHCORORI()
            )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @ModifyArg(
      method = {"renderLevel$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_20_5(FJZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 6
   )
   private org.joml.Matrix4f lunar$offsetCameraModelView$v1_20_5(org.joml.Matrix4f var1) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 25
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_0(Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 5
   )
   private org.joml.Matrix4f lunar$offsetCameraModelView$v1_21_0(org.joml.Matrix4f var1) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 6
   )
   private org.joml.Matrix4f lunar$offsetCameraModelView$v1_21_2(org.joml.Matrix4f var1) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_4(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V"
      )},
      index = 5
   )
   private org.joml.Matrix4f lunar$offsetCameraModelView$v1_21_4(org.joml.Matrix4f var1) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_6(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )},
      index = 4
   )
   private org.joml.Matrix4f lunar$offsetCameraModelView$v1_21_6(org.joml.Matrix4f var1) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v1_21_9(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )},
      index = 4
   )
   private org.joml.Matrix4f lunar$offsetCameraModelView$v1_21_9(org.joml.Matrix4f var1) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyArg(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel$v26_1(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZLnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;)V"
      )},
      index = 4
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
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"
      )},
      index = 4
   )
   private Matrix4fc lunar$offsetCameraModelView$v26_2(Matrix4fc var1) {
      return (Matrix4fc)(!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         ? var1
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1
         ));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"renderLevel$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_3(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZZ)V"
      )}
   )
   private void lunar$offsetCameraModelView$v26_3(
      LevelRenderer var1,
      GraphicsResourceAllocator var2,
      boolean var3,
      CameraRenderState var4,
      GpuBufferSlice var5,
      Vector4f var6,
      boolean var7,
      boolean var8,
      Operation<Void> var9
   ) {
      org.joml.Matrix4f var10 = var4.viewRotationMatrix;
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RIIIRHOORROROHCOORCOOCHOHIOROC()
         )
       {
         var4.viewRotationMatrix = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            var4.viewRotationMatrix
         );
      }

      var9.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8});
      var4.viewRotationMatrix = var10;
   }

   @Inject(
      method = {"renderLevel$v1_16_1", "renderLevel$v1_20_5", "renderLevel$v1_21_0", "renderLevel$v26_3"},
      at = {@At("TAIL")}
   )
   private void lunar$offsetCamera$TAIL(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.reset();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private boolean lunar$inventoryGuiScale$pre(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR)this.minecraft
         .screen$v1_16_1;
      int var3 = var2 == null ? 0 : var2.bridge$getInventoryScale();
      if (var3 <= 0) {
         this.lunar$inventoryScaleFactor = 1.0F;
         return false;
      } else {
         int var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
            ? this.minecraft.window.getGuiScale$v1_21_6()
            : (int)this.minecraft.window.getGuiScale$v1_16_1();
         var4 = (int)(
            (double)var4
               / com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.IRIHCIRRIRIHIOICRHCCOICOCOCOHH()
         );
         this.lunar$inventoryGuiScale = var4;
         this.lunar$inventoryScaleFactor = (float)var3 / (float)var4;
         var2.bridge$setInventoryScaleFactor(this.lunar$inventoryScaleFactor);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.minecraft
               .window
               .setGuiScale$v1_21_6(
                  (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                     (double)var3
                  )
               );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 27) {
            this.minecraft
               .window
               .setGuiScale$v1_16_1(
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                     (double)var3
                  )
               );
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .OROICCIRHHRIIOCRHOIORROHCCCOCI();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .bridge$scale(this.lunar$inventoryScaleFactor, this.lunar$inventoryScaleFactor, 1.0F);
         } else {
            var1.bridge$pushPose();
            var1.bridge$scale(this.lunar$inventoryScaleFactor, this.lunar$inventoryScaleFactor, 1.0F);
         }

         this.lunar$savedScaledResolution = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.HOCRIRRHHHROHHRIORRCCIIOOHIRIO();
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
            this.lunar$buildTargetScaledResolution()
         );
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$inventoryGuiScale$post(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      if (this.lunar$inventoryGuiScale != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
            this.minecraft.renderBuffers$v1_16_1.bufferSource$v1_16_1.endBatch();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.minecraft
               .window
               .setGuiScale$v1_21_6(
                  (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                     (double)this.lunar$inventoryGuiScale.intValue()
                  )
               );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 27) {
            this.minecraft
               .window
               .setGuiScale$v1_16_1(
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                     (double)this.lunar$inventoryGuiScale.intValue()
                  )
               );
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .IHIOHHHHCRCOIIROHHIICORHCOICIR();
         } else {
            var1.bridge$popPose();
         }

         this.lunar$inventoryGuiScale = null;
         this.lunar$inventoryScaleFactor = 1.0F;
         if (this.lunar$savedScaledResolution != null) {
            com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
               this.lunar$savedScaledResolution
            );
            this.lunar$savedScaledResolution = null;
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR)this.minecraft
            .screen$v1_16_1;
         if (var2 != null) {
            var2.bridge$setInventoryScaleFactor(1.0F);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private CORIOICICHCORORHHHORRIROHHHIOI lunar$buildTargetScaledResolution() {
      int var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         var1 = this.minecraft.window.getGuiScale$v1_21_6();
      } else {
         var1 = (int)this.minecraft.window.getGuiScale$v1_16_1();
      }

      return new CORIOICICHCORORHHHORRIROHHHIOI(
         var1,
         this.minecraft.window.framebufferWidth,
         this.minecraft.window.framebufferHeight,
         (double)this.minecraft.window.getGuiScaledWidth(),
         (double)this.minecraft.window.getGuiScaledHeight()
      );
   }
}
