package com.moonsworth.lunar.modern.optifine.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin({LevelRenderer.class})
public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   @ModifyConstant(
      method = {"loadAllVisibleChunks"},
      constant = {@Constant(
         intValue = 100
      )}
   )
   private int lunar$rewind$fasterLoading(int var1) {
      return 1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @WrapOperation(
      method = {"loadAllVisibleChunks"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;hasRenderedAllChunks$v1_16_5()Z"
      )}
   )
   @Dynamic
   private boolean lunar$rewind$preventStuckLoading$v1_16_5(LevelRenderer var1, Operation<Integer> var2) {
      return true;
   }

   @ModifyExpressionValue(
      method = {"renderSky$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;F)V", "renderSky$v1_17_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLjava/lang/Runnable;)V", "renderSky$v1_18_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_20_6(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/optifine/Config;isSunTexture()Z"
      ), @At(
         value = "INVOKE",
         target = "Lnet/optifine/Config;isMoonTexture()Z"
      )}
   )
   private boolean lunar$customSkySunAndMoon(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      return this.lunar$isCustomSkyActive(var2) ? var2.ROOHHRORCROOHIRHCOROHCORHHOCRO().RCHRICHRCRRCICIIRRCICICHOHOROR(var1) : var1;
   }

   @ModifyExpressionValue(
      method = {"renderSky$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;F)V", "renderSky$v1_17_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLjava/lang/Runnable;)V", "renderSky$v1_18_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/math/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_19_3(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V", "renderSky$v1_20_6(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/optifine/Config;isStarsEnabled()Z"
      )}
   )
   private boolean lunar$customSkyStars(boolean var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HCOOCIROIRHCRCRCCHOOHHCHCHIOCI();
      return this.lunar$isCustomSkyActive(var2) ? var2.HRCOORHIHCORHOHIRHICRRRIHCIHOR().RCHRICHRCRRCICIIRRCICICHOHOROR(var1) : var1;
   }

   @Unique
   private boolean lunar$isCustomSkyActive(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      return var1.isEnabled() && var1.OCOCHOORIROOHCHOCCCOHIRROHICHH();
   }
}
