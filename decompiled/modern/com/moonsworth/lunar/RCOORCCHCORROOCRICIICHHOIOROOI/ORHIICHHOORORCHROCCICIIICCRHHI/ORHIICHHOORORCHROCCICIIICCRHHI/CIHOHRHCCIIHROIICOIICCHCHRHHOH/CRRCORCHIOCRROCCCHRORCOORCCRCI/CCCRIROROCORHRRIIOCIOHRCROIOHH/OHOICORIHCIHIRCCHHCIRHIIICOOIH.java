package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.entity.ExperienceOrbRenderer_v1_16_1;
import net.minecraft.client.renderer.entity.ExperienceOrbRenderer_v1_21_2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin({ExperienceOrbRenderer_v1_16_1.class, ExperienceOrbRenderer_v1_21_2.class})
public class OHOICORIHCIHIRCCHHCIRHIIICOOIH {
   @WrapOperation(
      method = {"vertex$v1_16_1", "vertex$v1_19_3", "vertex$v1_20_5", "vertex"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;color$v1_16_1(IIII)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      ), @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor$v1_21_0(IIII)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$onVertex(VertexConsumer var0, int var1, int var2, int var3, int var4, Operation<VertexConsumer> var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (var6.OICICCRIHOIIRIHRCICHOCRCIROIHC()) {
         com.moonsworth.lunar.client.CIICOCHROOOORCCICIOIOHIOCCROHR.CIHCCCICCIHOORHHIIORCHICRIROCI var7 = var6.OOHOIORHHCHOIIICCOCORHIHHHIOIO();
         var1 = var7.OORIRROCORORHCOOOOIRHHCHOHHICI(0.0F);
         var2 = var7.CCHHRCIHCOHRRRRHCHRCCCROHICHIR(0.0F);
         var3 = var7.HIHRHICCIIOCRRHOCIICOIHHRRCIRR(0.0F);
         var4 = var7.CCRICORORHHCICOOOHOHCIORIOORHR(0.0F);
      }

      return (VertexConsumer)var5.call(new Object[]{var0, var1, var2, var3, var4});
   }
}
