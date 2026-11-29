package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.MoonPhase;
import net.minecraft.world.level.dimension.DimensionType.Skybox;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({SkyRenderer.class})
public class HORHHICRICRIRORRRICCCOOHOHHIHI {
   @Unique
   @Nullable
   private com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH lunar$customSky;
   @Unique
   private boolean lunar$customSkiesActive;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @ModifyExpressionValue(
      method = {"extractRenderState$v1_21_11", "extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/dimension/DimensionType;skybox$v1_21_11()Lnet/minecraft/world/level/dimension/DimensionType$Skybox;"
      )}
   )
   private Skybox lunar$modifySkybox$v1_21_11(Skybox var1) {
      if (var1 == Skybox.OVERWORLD && !this.lunar$isCustomSkyShown()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OHOOHIIOOCHHOOROCCOOHIORCIIOIO();
         if (var2.isEnabled()) {
            return switch ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCCCOROCRCCHHHOROOIRCIIIIRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.RCRRCCCHHCCHCCHOCRROROCCRHCCIH()
               .get()) {
               case END -> Skybox.END;
               case NETHER -> Skybox.NONE;
               default -> var1;
            };
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"renderSun$v1_21_2(FLcom/mojang/blaze3d/vertex/Tesselator;Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderSun$v1_21_4(FLnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderSun$v1_21_9(FLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderSun$v26_3(Lcom/mojang/renderpearl/api/commands/RenderPass;FLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v1_21_11(Lnet/minecraft/world/level/MoonPhase;FLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v26_3(Lcom/mojang/renderpearl/api/commands/RenderPass;Lnet/minecraft/world/level/MoonPhase;FLcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cullSunAndMoon$v1_21_2(CallbackInfo var1, @Local(argsOnly = true) PoseStack var2) {
      if (this.lunar$isCelestialBehindCamera$v1_21_2(var2, 1.0F)) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 34
   )
   @Inject(
      method = {"renderMoon$v1_21_2(IFLcom/mojang/blaze3d/vertex/Tesselator;Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v1_21_4(IFLnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v1_21_9(IFLcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cullMoon$v1_21_2(CallbackInfo var1, @Local(argsOnly = true) PoseStack var2) {
      if (this.lunar$isCelestialBehindCamera$v1_21_2(var2, -1.0F)) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Unique
   private boolean lunar$isCelestialBehindCamera$v1_21_2(PoseStack var1, float var2) {
      Matrix4fStack var3 = RenderSystem.getModelViewStack$v1_20_5();
      Matrix4f var4 = var1.last().pose$v1_19_3();
      float var5 = var3.m02() * var4.m10() + var3.m12() * var4.m11() + var3.m22() * var4.m12();
      return var5 * var2 > 0.0F;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 39,
      devOnly = true
   )
   @WrapMethod(
      method = {"renderSun$v1_21_9"}
   )
   private void lunar$profileSun$v1_21_9(float var1, PoseStack var2, Operation<Void> var3) {
      ProfilerFiller var4 = Profiler.get();
      var4.push("Sun Rendering");
      var3.call(new Object[]{var1, var2});
      var4.pop();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40,
      devOnly = true
   )
   @WrapMethod(
      method = {"renderSun$v26_3"}
   )
   private void lunar$profileSun$v26_3(RenderPass var1, float var2, PoseStack var3, Operation<Void> var4) {
      ProfilerFiller var5 = Profiler.get();
      var5.push("Sun Rendering");
      var4.call(new Object[]{var1, var2, var3});
      var5.pop();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34,
      devOnly = true
   )
   @WrapMethod(
      method = {"renderMoon$v1_21_9"}
   )
   private void lunar$profileMoon$v1_21_9(int var1, float var2, PoseStack var3, Operation<Void> var4) {
      ProfilerFiller var5 = Profiler.get();
      var5.push("Moon Rendering");
      var4.call(new Object[]{var1, var2, var3});
      var5.pop();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39,
      devOnly = true
   )
   @WrapMethod(
      method = {"renderMoon$v1_21_11"}
   )
   private void lunar$profileMoon$v1_21_11(MoonPhase var1, float var2, PoseStack var3, Operation<Void> var4) {
      ProfilerFiller var5 = Profiler.get();
      var5.push("Moon Rendering");
      var4.call(new Object[]{var1, var2, var3});
      var5.pop();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40,
      devOnly = true
   )
   @WrapMethod(
      method = {"renderMoon$v26_3"}
   )
   private void lunar$profileMoon$v26_3(RenderPass var1, MoonPhase var2, float var3, PoseStack var4, Operation<Void> var5) {
      ProfilerFiller var6 = Profiler.get();
      var6.push("Moon Rendering");
      var5.call(new Object[]{var1, var2, var3, var4});
      var6.pop();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"renderSunMoonAndStars$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/Tesselator;FIFFLnet/minecraft/client/renderer/FogParameters;)V", "renderSunMoonAndStars$v1_21_4(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;FIFFLnet/minecraft/client/renderer/FogParameters;)V", "renderSunMoonAndStars$v1_21_6(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;FIFF)V", "renderSunMoonAndStars$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;FIFF)V", "renderSunMoonAndStars$v1_21_11(Lcom/mojang/blaze3d/vertex/PoseStack;FFFLnet/minecraft/world/level/MoonPhase;FF)V"},
      at = {@At("HEAD")}
   )
   private void lunar$customSkyBeforeSunMoonAndStars(CallbackInfo var1) {
      this.lunar$updateCustomSky();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = this.lunar$customSky;
      if (var2 != null) {
         this.lunar$renderCustomSky(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"render$v26_3(Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lnet/minecraft/client/renderer/state/level/SkyRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void lunar$customSkyStart$v26_3(CallbackInfo var1) {
      this.lunar$updateCustomSky();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = this.lunar$customSky;
      if (var2 != null) {
         this.lunar$renderCustomSky(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"renderSkyDisc$v26_3(Lcom/mojang/renderpearl/api/commands/RenderPass;Lorg/joml/Vector3fc;)V", "renderSunriseAndSunset$v26_3(Lcom/mojang/renderpearl/api/commands/RenderPass;Lcom/mojang/blaze3d/vertex/PoseStack;FLorg/joml/Vector4fc;)V", "renderEndSky$v26_3(Lcom/mojang/renderpearl/api/commands/RenderPass;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideReplacedSkyPart(CallbackInfo var1) {
      if (this.lunar$customSky != null) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"renderEndSky$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderEndSky$v1_21_4()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$replaceEndSky(CallbackInfo var1) {
      this.lunar$updateCustomSky();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = this.lunar$customSky;
      if (var2 != null) {
         this.lunar$renderCustomSky(var2);
         var1.cancel();
      }
   }

   @Inject(
      method = {"renderSun$v1_21_2(FLcom/mojang/blaze3d/vertex/Tesselator;Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderSun$v1_21_4(FLnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderSun$v1_21_9(FLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderSun$v26_3(Lcom/mojang/renderpearl/api/commands/RenderPass;FLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v1_21_2(IFLcom/mojang/blaze3d/vertex/Tesselator;Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v1_21_4(IFLnet/minecraft/client/renderer/MultiBufferSource;Lcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v1_21_9(IFLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v1_21_11(Lnet/minecraft/world/level/MoonPhase;FLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderMoon$v26_3(Lcom/mojang/renderpearl/api/commands/RenderPass;Lnet/minecraft/world/level/MoonPhase;FLcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideSunAndMoon(CallbackInfo var1) {
      if (this.lunar$customSkiesActive
         && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI()
            .ROOHHRORCROOHIRHCOROHCORHHOCRO()
            .RCHRICHRCRRCICIIRRCICICHOHOROR(true)) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"renderStars$v1_21_2(Lnet/minecraft/client/renderer/FogParameters;FLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderStars$v1_21_6(FLcom/mojang/blaze3d/vertex/PoseStack;)V", "renderStars$v26_3(Lcom/mojang/renderpearl/api/commands/RenderPass;FLcom/mojang/blaze3d/vertex/PoseStack;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideStars(CallbackInfo var1) {
      if (this.lunar$customSkiesActive
         && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI()
            .HRCOORHIHCORHOHIRHICRRRIHCIHOR()
            .RCHRICHRCRRCICIIRRCICICHOHOROR(true)) {
         var1.cancel();
      }
   }

   @Unique
   private void lunar$renderCustomSky(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI()
         .RRCIORHRHORHORCRHOCOCOIHCOHOIC();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
               new PoseStack()
            )
         )
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.IORHIHRRRCCHOCIOOOHOCRICCHOIRR())
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var1);
   }

   @Unique
   private void lunar$updateCustomSky() {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      this.lunar$customSkiesActive = var1.isEnabled() && var1.OCOCHOORIROOHCHOCCCOHIRROHICHH();
      this.lunar$customSky = this.lunar$customSkiesActive ? var1.ORHIHIRIRHCRIHHIROOOCCRRHOOHOI() : null;
   }

   @Unique
   private boolean lunar$isCustomSkyShown() {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      return var1.isEnabled() && var1.OCOCHOORIROOHCHOCCCOHIRROHICHH() && var1.OCCRROOOOROIHIOOOOHHHHIHIRCCOR();
   }
}
