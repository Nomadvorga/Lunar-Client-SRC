package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.resource.ResourceHandle;
import com.mojang.renderpearl.api.GpuFormat;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostChain.TargetBundle;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({PostChain.class})
public class HRHRHOIHHCROROIOIRHOCRRIROCIRH {
   @Unique
   private static final Identifier lunar$PREVIOUS_TARGET_ID = Identifier.withDefaultNamespace$v1_21_0("previous");
   @Unique
   private static RenderTarget lunar$previousTarget;
   @Unique
   private static ResourceHandle<RenderTarget> lunar$previous = null;

   @WrapOperation(
      method = {"process$v1_21_2", "process$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/PostChain$TargetBundle;of(Lnet/minecraft/resources/Identifier;Lcom/mojang/blaze3d/resource/ResourceHandle;)Lnet/minecraft/client/renderer/PostChain$TargetBundle;"
      )}
   )
   private TargetBundle lunar$addTargetForMotionBlur(
      Identifier var1, ResourceHandle<RenderTarget> var2, Operation<TargetBundle> var3, @Local FrameGraphBuilder var4
   ) {
      final TargetBundle var5 = (TargetBundle)var3.call(new Object[]{var1, var2});
      RenderTarget var6 = (RenderTarget)var2.get();
      if (lunar$previousTarget == null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            lunar$previousTarget = TextureTarget.newInstance$v26_3(null, var6.width, var6.height, GpuFormat.RGBA8_UNORM, GpuFormat.D32_FLOAT);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
            lunar$previousTarget = TextureTarget.newInstance$v26_2(null, var6.width, var6.height, true, com.mojang.blaze3d.GpuFormat.RGBA8_UNORM);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            lunar$previousTarget = TextureTarget.newInstance$v1_21_5(null, var6.width, var6.height, true);
         } else {
            lunar$previousTarget = TextureTarget.newInstance$v1_21_2(var6.width, var6.height, true);
         }
      } else if (var6.width != lunar$previousTarget.width || var6.height != lunar$previousTarget.height) {
         lunar$previousTarget.resize$v1_21_2(var6.width, var6.height);
      }

      lunar$previous = var4.importExternal("previous", lunar$previousTarget);
      final Identifier var7 = lunar$PREVIOUS_TARGET_ID;
      return new TargetBundle() {
         public void replace(@NotNull Identifier var1, @NotNull ResourceHandle<RenderTarget> var2) {
            if (var1.equals(var7)) {
               HRHRHOIHHCROROIOIRHOCRRIROCIRH.lunar$previous = var2;
            } else {
               var5.replace(var1, var2);
            }
         }

         @Nullable
         public ResourceHandle<RenderTarget> get(@NotNull Identifier var1) {
            return var1.equals(var7) ? HRHRHOIHHCROROIOIRHOCRRIROCIRH.lunar$previous : var5.get(var1);
         }
      };
   }
}
