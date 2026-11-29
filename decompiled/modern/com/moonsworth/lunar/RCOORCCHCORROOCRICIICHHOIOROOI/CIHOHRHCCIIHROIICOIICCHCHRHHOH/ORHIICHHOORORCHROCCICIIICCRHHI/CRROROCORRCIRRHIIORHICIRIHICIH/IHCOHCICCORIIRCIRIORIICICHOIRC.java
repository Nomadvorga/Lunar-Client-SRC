package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.CIHROOHRCHRHHHHROHIIOIRHCRROCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.state.level.CameraEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameRenderer.class})
public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public LightTexture lightTexture$v1_16_1;
   @Shadow
   public boolean effectActive$v1_16_1;
   @Shadow
   public PostChain postEffect$v1_16_1;
   @Final
   @Shadow
   public MapRenderer mapRenderer$v1_16_1;
   @Final
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public Identifier postEffectId$v1_21_2;
   @Final
   @Shadow
   public Camera mainCamera;
   @Shadow
   public float itemActivationOffX$v1_16_1;
   @Shadow
   public float itemActivationOffY$v1_16_1;
   @Shadow
   public int itemActivationTicks$v1_16_1;
   @Shadow
   public ItemStack itemActivationItem$v1_16_1;
   @Shadow
   @Final
   public ScreenEffectRenderer screenEffectRenderer$v1_21_6;
   @Shadow
   public Identifier spectatedEntityPostEffect$v26_3;
   @Shadow
   public boolean spectatedEntityEffectActive$v26_3;
   @Unique
   private int lunar$renderTargetsWidth;
   @Unique
   private int lunar$renderTargetsHeight;

   @Shadow
   public abstract void loadEffect$v1_16_1(Identifier var1);

   @Shadow
   public abstract void shutdownEffect$v1_16_1();

   @Shadow
   public abstract void clearPostEffect$v1_21_2();

   @Shadow
   public abstract void setPostEffect$v1_21_2(Identifier var1);

   @Shadow
   public abstract void resize(int var1, int var2);

   @Shadow
   public abstract void clearSpectatedEntityPostEffect$v26_3();

   @Shadow
   public abstract void setSpectatedEntityPostEffect$v26_3(Identifier var1);

   public void bridge$loadPostEffectShader(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var3
   ) {
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.getMinecraftVersion().IROHCOOHRIOHOCOCIRICHRCRIIIIHC()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(
               var3.toString() + "_v1_21_9"
            );
            this.setSpectatedEntityPostEffect$v26_3((Identifier)var3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(
               var3.toString() + "_v1_21_9"
            );
            this.setPostEffect$v1_21_2((Identifier)var3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(
               var3.toString() + "_v1_21_6"
            );
            this.setPostEffect$v1_21_2((Identifier)var3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(
               var3.toString() + "_v1_21_5"
            );
            this.setPostEffect$v1_21_2((Identifier)var3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            this.setPostEffect$v1_21_2((Identifier)var3);
         } else {
            this.loadEffect$v1_16_1((Identifier)var2);
         }
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            this.loadEffect$v1_16_1((Identifier)var1);
         }
      }
   }

   public boolean bridge$isShaderActive() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? this.spectatedEntityEffectActive$v26_3 : this.effectActive$v1_16_1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getShaderGroup() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return this.spectatedEntityPostEffect$v26_3 != null
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.minecraft
               .getShaderManager$v26_3()
               .getPostChain(this.spectatedEntityPostEffect$v26_3, LevelTargetBundle.MAIN_TARGETS)
            : null;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return this.postEffectId$v1_21_2 != null
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.minecraft
               .getShaderManager$v1_21_2()
               .getPostChain(this.postEffectId$v1_21_2, LevelTargetBundle.MAIN_TARGETS)
            : null;
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.postEffect$v1_16_1;
      }
   }

   public void bridge$stopUseShader() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.clearSpectatedEntityPostEffect$v26_3();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.clearPostEffect$v1_21_2();
      } else {
         this.shutdownEffect$v1_16_1();
      }
   }

   public void bridge$enableLightmap() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         this.lightTexture$v1_16_1.turnOnLightLayer$v1_16_1();
      }
   }

   public void bridge$disableLightmap() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         this.lightTexture$v1_16_1.turnOffLightLayer$v1_16_1();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IICORCHRCRCHRIRHCRRORIIRORCHCC bridge$getMapItemRenderer() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IICORCHRCRCHRIRHCRRORIIRORCHCC)this.minecraft
            .mapRenderer$v1_21_2
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IICORCHRCRCHRIRHCRRORIIRORCHCC)this.mapRenderer$v1_16_1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 5
   )
   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getItemActivationItem() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         LocalPlayer var1 = Minecraft.getInstance().player;
         return var1 == null
            ? null
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var1.itemActivation$v26_3()
               .item();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.itemActivationItem$v1_16_1
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)this.screenEffectRenderer$v1_21_6
               .itemActivationItem$v1_21_6;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 5
   )
   public int bridge$getItemActivationTicks() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         LocalPlayer var1 = Minecraft.getInstance().player;
         return var1 == null ? 0 : var1.itemActivation$v26_3().ticks();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29
            ? this.itemActivationTicks$v1_16_1
            : this.screenEffectRenderer$v1_21_6.itemActivationTicks$v1_21_6;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 5
   )
   public float bridge$getItemActivationOffsetX() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         LocalPlayer var1 = Minecraft.getInstance().player;
         return var1 == null ? 0.0F : var1.itemActivation$v26_3().offX();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29
            ? this.itemActivationOffX$v1_16_1
            : this.screenEffectRenderer$v1_21_6.itemActivationOffX$v1_21_6;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 5
   )
   public float bridge$getItemActivationOffsetY() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         LocalPlayer var1 = Minecraft.getInstance().player;
         return var1 == null ? 0.0F : var1.itemActivation$v26_3().offY();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29
            ? this.itemActivationOffY$v1_16_1
            : this.screenEffectRenderer$v1_21_6.itemActivationOffY$v1_21_6;
      }
   }

   public void bridge$resize(int var1, int var2) {
      this.resize(var1, var2);
   }

   @Inject(
      method = {"resize"},
      at = {@At("HEAD")}
   )
   private void lunar$setRenderTargetsSize(int var1, int var2, CallbackInfo var3) {
      this.lunar$renderTargetsWidth = var1;
      this.lunar$renderTargetsHeight = var2;
   }

   public int bridge$getRenderTargetsWidth() {
      return this.lunar$renderTargetsWidth;
   }

   public int bridge$getRenderTargetsHeight() {
      return this.lunar$renderTargetsHeight;
   }

   public void bridge$setRenderTargetsWidth(int var1) {
      this.lunar$renderTargetsWidth = var1;
   }

   public void bridge$setRenderTargetsHeight(int var1) {
      this.lunar$renderTargetsHeight = var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getCamera() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.mainCamera;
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
   private float lunar$removeHurtDirection(LivingEntity var1, Operation<Float> var2) {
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
      min = 26
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getMapTextureManager() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.minecraft
         .getMapTextureManager$v1_21_2();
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
         shift = Shift.BEFORE
      )}
   )
   private void bridge$projectionUtilUpdate$v26_1(DeltaTracker var1, CallbackInfo var2, @Local CameraRenderState var3) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3.pos.x, var3.pos.y, var3.pos.z, (var1x, var2x) -> {
         var3.viewRotationMatrix.get(var1x.array());
         var3.projectionMatrix.get(var2x.array());
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"renderLevel$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_2(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.BEFORE
      )}
   )
   private void bridge$projectionUtilUpdate$v26_2(DeltaTracker var1, CallbackInfo var2, @Local CameraRenderState var3) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3.pos.x, var3.pos.y, var3.pos.z, (var1x, var2x) -> {
         var3.viewRotationMatrix.get(var1x.array());
         var3.projectionMatrix.scale(-1.0F, -1.0F, -1.0F, new Matrix4f()).get(var2x.array());
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"renderLevel$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render$v26_3(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lorg/joml/Vector4f;ZZ)V",
         shift = Shift.BEFORE
      )}
   )
   private void bridge$projectionUtilUpdate$v26_3(CallbackInfo var1, @Local CameraRenderState var2) {
      CIHROOHRCHRHHHHROHIIOIRHCRROCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.pos.x, var2.pos.y, var2.pos.z, (var1x, var2x) -> {
         var2.viewRotationMatrix.get(var1x.array());
         var2.projectionMatrix.scale(-1.0F, -1.0F, -1.0F, new Matrix4f()).get(var2x.array());
      });
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public void bridge$overrideMainRenderTarget(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"render$v1_21_0", "render$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderBuffers;endFrame$v26_2()V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$endFrame$v26_2(CallbackInfo var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC var2 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
         .bridge$getRenderBuffers();
      if (var2 != null) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var2.bridge$bufferSource())
            .CORIIRHRICOOCCIOIRHIOOCHOORCCH();
      }
   }
}
