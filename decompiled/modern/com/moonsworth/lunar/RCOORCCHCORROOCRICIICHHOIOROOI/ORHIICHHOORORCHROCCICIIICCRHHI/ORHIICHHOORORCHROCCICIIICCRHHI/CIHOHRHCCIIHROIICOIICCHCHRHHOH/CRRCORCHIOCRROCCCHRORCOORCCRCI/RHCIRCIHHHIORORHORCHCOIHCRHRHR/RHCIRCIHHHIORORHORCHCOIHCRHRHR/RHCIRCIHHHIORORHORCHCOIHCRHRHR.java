package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.List;
import net.minecraft.client.renderer.block.model.BlockElement;
import net.minecraft.client.renderer.block.model.BlockElementFace;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 35
)
@Mixin({ItemModelGenerator.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private static final ThreadLocal<TextureAtlasSprite> currentAtlas = new ThreadLocal<>();

   @Unique
   private static void lunar$fixStitchingGaps(TextureAtlasSprite var0, CallbackInfoReturnable<List<BlockElement>> var1) {
      if (var0 != null) {
         float var2;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            float var3 = (float)var0.contents$v1_19_3.width() / (var0.u1 - var0.u0);
            float var4 = (float)var0.contents$v1_19_3.height() / (var0.v1 - var0.v0);
            float var5 = Math.max(var3, var4);
            var2 = 4.0F / var5;
         } else {
            var2 = var0.uvShrinkRatio$v1_16_1();
         }

         float var11 = 1.0F / (1.0F - var2);

         for (BlockElement var13 : (List)var1.getReturnValue()) {
            for (BlockElementFace var7 : var13.faces.values()) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
                  float[] var8 = var7.uv$v1_16_1.uvs;
                  float var9 = (var8[0] + var8[2]) / 2.0F;
                  var8[0] = (var8[0] - var2 * var9) * var11;
                  var8[2] = (var8[2] - var2 * var9) * var11;
                  float var10 = (var8[1] + var8[3]) / 2.0F;
                  var8[1] = (var8[1] - var2 * var10) * var11;
                  var8[3] = (var8[3] - var2 * var10) * var11;
               }
            }
         }
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 27
   )
   @Redirect(
      method = {"generateBlockModel$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;contents$v1_19_3()Lnet/minecraft/client/renderer/texture/SpriteContents;"
      )}
   )
   private SpriteContents lunar$captureTextureAtlas(TextureAtlasSprite var1) {
      currentAtlas.set(var1);
      return var1.contents$v1_19_3();
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"processFrames$v1_16_1(ILjava/lang/String;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)Ljava/util/List;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$postProcessItemModel$1_16_1(int var1, String var2, TextureAtlasSprite var3, CallbackInfoReturnable<List<BlockElement>> var4) {
      lunar$fixStitchingGaps(var3, var4);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 28
   )
   @Inject(
      method = {"processFrames$v1_19_3"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$postProcessItemModel$v1_19_3(int var1, String var2, SpriteContents var3, CallbackInfoReturnable<List<BlockElement>> var4) {
      lunar$fixStitchingGaps(currentAtlas.get(), var4);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @Inject(
      method = {"processFrames$v1_21_5"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void lunar$postProcessItemModel$v1_21_5(int var0, String var1, SpriteContents var2, CallbackInfoReturnable<List<BlockElement>> var3) {
      lunar$fixStitchingGaps(currentAtlas.get(), var3);
   }
}
