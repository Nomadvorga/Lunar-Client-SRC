package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderStateShard.LineStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.entity.FishingHookRenderer_v1_16_1;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({FishingHookRenderer_v1_16_1.class})
public class HHCOIIRRIHCRORHHOIOOCHHHCHCCRH {
   @Unique
   private static RenderType lunar$customLineType;
   @Unique
   private static float lunar$bobberAlpha = 1.0F;

   @WrapOperation(
      method = {"render(Lnet/minecraft/world/entity/projectile/FishingHook;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource;getBuffer$v1_16_1(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
         ordinal = 0
      )}
   )
   private VertexConsumer lunar$deferBobber$v1_16_1(
      MultiBufferSource var1,
      RenderType var2,
      Operation<VertexConsumer> var3,
      @Local(argsOnly = true) FishingHook var4,
      @Local(argsOnly = true) PoseStack var5,
      @Local(argsOnly = true) int var6
   ) {
      Entity var7 = var4.getHookedIn();
      lunar$bobberAlpha = var7 != null && var7 == Minecraft.getInstance().player
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
            .ORRRICRRIHOIRCHCOCRRHOOHOICRCR()
         : 1.0F;
      if (lunar$bobberAlpha < 1.0F) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var8 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC)FishingHookRenderer_v1_16_1.TEXTURE_LOCATION;
         var2 = (RenderType)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HCOOROHOIIOIHHCIIHCICROROOOHRH(
            var8
         );
         if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HOIRRHIHICRCIRIHCCOCCRHHOOHRIH()
            )
          {
            float var9 = lunar$bobberAlpha;
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var10 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5)
               .bridge$last()
               .bridge$copy();
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var8, var10, var6, var9
            );
            lunar$bobberAlpha = 0.0F;
         }
      }

      return (VertexConsumer)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @WrapOperation(
      method = {"vertex$v1_16_1(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/math/Matrix4f;Lcom/mojang/math/Matrix3f;IFIII)V", "vertex$v1_19_3(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lorg/joml/Matrix4f;Lorg/joml/Matrix3f;IFIII)V", "vertex$v1_20_5(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;IFIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;color$v1_16_1(IIII)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$modifyBobberColor$v1_16_1(VertexConsumer var0, int var1, int var2, int var3, int var4, Operation<VertexConsumer> var5) {
      return (VertexConsumer)var5.call(new Object[]{var0, var1, var2, var3, (int)((float)var4 * lunar$bobberAlpha)});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @WrapOperation(
      method = {"vertex$v1_20_5(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;IFIII)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor$v1_21_0(I)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$modifyBobberColor$v1_21_0(VertexConsumer var0, int var1, Operation<VertexConsumer> var2) {
      int var3 = (int)((float)(var1 >> 24 & 0xFF) * lunar$bobberAlpha);
      return (VertexConsumer)var2.call(new Object[]{var0, var1 & 16777215 | var3 << 24});
   }

   @WrapOperation(
      method = {"render(Lnet/minecraft/world/entity/projectile/FishingHook;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource;getBuffer$v1_16_1(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
         ordinal = 1
      )}
   )
   private VertexConsumer lunar$modifyRenderType$v1_16_1(MultiBufferSource var1, RenderType var2, Operation<VertexConsumer> var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var4.RIIOHICOCRHIOIICHIIIOIOROHOICC()) {
         var2 = lunar$getCustomRenderType();
      }

      return (VertexConsumer)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @WrapOperation(
      method = {"stringVertex$v1_16_1", "stringVertex$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;color$v1_16_1(IIII)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$modifyLineColor$v1_16_1(
      VertexConsumer var0, int var1, int var2, int var3, int var4, Operation<VertexConsumer> var5, @Local(argsOnly = true,ordinal = 3) float var6
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var7.RIIOHICOCRHIOIICHIIIOIOROHOICC()) {
         int var8 = var7.OCHHIROIOICRRCCOIIHRRIRICRCCRO(var6);
         var1 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IRCORCHOIHICRIHORORCIHIRCIIIIR(var8);
         var2 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.OCCRHIHORRIHIRRCCORROCOHROHOHH(var8);
         var3 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IHRCCHCOHHOIIIIHRICHOHHHCRIHRI(var8);
         var4 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.OIROIHHCRHHOIOCOHHCCIIHHRRHRHO(var8);
      }

      return (VertexConsumer)var5.call(new Object[]{var0, var1, var2, var3, var4});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @WrapOperation(
      method = {"stringVertex$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor$v1_21_0(I)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$modifyLineColor$v1_17_0$2(
      VertexConsumer var0, int var1, Operation<VertexConsumer> var2, @Local(argsOnly = true,ordinal = 3) float var3
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var4.RIIOHICOCRHIOIICHIIIOIOROHOICC()) {
         var1 = var4.OCHHIROIOICRRCCOIIHRRIRICRCCRO(var3);
      }

      return (VertexConsumer)var2.call(new Object[]{var0, var1});
   }

   @Unique
   private static RenderType lunar$getCustomRenderType() {
      if (lunar$customLineType == null) {
         LineStateShard var0 = new LineStateShard(OptionalDouble.empty()) {
            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               max = 25
            )
            public void setupRenderState() {
               RenderSystem.lineWidth$v1_16_1(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
                     .HOCIOHOCCCHCCCHRHIOOOHCCROOCCC()
               );
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               max = 25
            )
            public void clearRenderState() {
               RenderSystem.lineWidth$v1_16_1(1.0F);
            }
         };
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 7) {
            lunar$customLineType = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0(
               "lunar_custom_hook_line",
               DefaultVertexFormat.POSITION_COLOR_NORMAL$v1_17_0,
               Mode.LINE_STRIP$v1_17_0,
               256,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     CompositeState.builder()
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.RENDERTYPE_LINES_SHADER$v1_17_0)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.TRANSLUCENT_TRANSPARENCY$v1_16_1)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.ITEM_ENTITY_TARGET)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.COLOR_DEPTH_WRITE$v1_16_1)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
                  .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
            );
         } else {
            lunar$customLineType = RenderType.create$v1_16_1(
               "lunar_custom_hook_line",
               DefaultVertexFormat.POSITION_COLOR$v1_16_1,
               1,
               256,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     CompositeState.builder()
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.TRANSLUCENT_TRANSPARENCY$v1_16_1)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.ITEM_ENTITY_TARGET)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.COLOR_DEPTH_WRITE$v1_16_1)
                  .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(false)
            );
         }
      }

      return lunar$customLineType;
   }
}
