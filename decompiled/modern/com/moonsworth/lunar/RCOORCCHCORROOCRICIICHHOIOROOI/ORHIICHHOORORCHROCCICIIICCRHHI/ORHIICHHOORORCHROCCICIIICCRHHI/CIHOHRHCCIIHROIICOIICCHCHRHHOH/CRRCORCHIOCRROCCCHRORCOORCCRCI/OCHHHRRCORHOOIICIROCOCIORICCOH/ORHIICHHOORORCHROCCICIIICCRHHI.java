package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.lunarclient.apollo.module.limb.ArmorPiece;
import com.lunarclient.apollo.module.limb.LimbModule;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.client.model.HumanoidModel_v1_16_1;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.RenderStateShard.EmptyTextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.TextureStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer_v1_16_1;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({HumanoidArmorLayer_v1_16_1.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI<T extends LivingEntity, M extends HumanoidModel_v1_16_1<T>, A extends HumanoidModel_v1_16_1<T>> {
   @Unique
   private boolean lunar$shouldRenderHurtColor = false;
   @Unique
   private static int lunar$RED_OVERLAY;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private static final Function<Identifier, RenderType> lunar$armorCutoutNoCullWithHitColor$v1_17_0 = Util.memoize$v1_17_0(
      var0 -> {
         CompositeState var1 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CompositeState.builder()
            )
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.RENDERTYPE_ENTITY_CUTOUT_NO_CULL_SHADER$v1_17_0)
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR((EmptyTextureStateShard)(new TextureStateShard(var0, false, false)))
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_TRANSPARENCY$v1_16_1)
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.NO_CULL$v1_16_1)
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.LIGHTMAP)
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.OVERLAY)
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
            .HOCHCCOHORIHICCRHIRHIIHIRHOIIR(true);
         VertexFormat var2;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            var2 = DefaultVertexFormat.ENTITY$v26_1;
         } else {
            var2 = DefaultVertexFormat.NEW_ENTITY$v1_16_1;
         }

         return IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_17_0("lunar_armor_cutout_no_cull_with_hit_color", var2, Mode.QUADS, 256, true, false, var1);
      }
   );

   @Inject(
      method = {"renderArmorPiece"},
      at = {@At("HEAD")}
   )
   private void lunar$setHurtColor(PoseStack var1, MultiBufferSource var2, T var3, EquipmentSlot var4, int var5, A var6, CallbackInfo var7) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORIHICHCIOCHRIOOCCIRHRCHRICOI();
      this.lunar$shouldRenderHurtColor = (var3.hurtTime > 0 || var3.deathTime > 0) && var8.isEnabled() && (Boolean)var8.RHCCHHIRCRHORHCRHROHRIOOIRHORO().get();
   }

   @Redirect(
      method = {"renderModel$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ArmorItem;ZLnet/minecraft/client/model/HumanoidModel;ZFFFLjava/lang/String;)V", "renderModel$v1_16_1", "renderModel$v1_20_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ArmorItem;Lnet/minecraft/client/model/HumanoidModel;ZFFFLjava/lang/String;)V", "renderModel$v1_20_0", "renderModel$v1_20_5(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/model/HumanoidModel;FFFLnet/minecraft/resources/Identifier;)V", "renderModel$v1_20_5", "renderModel$v1_21_0", "renderModel(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IZLnet/minecraft/client/model/HumanoidModel;FFFLnet/minecraft/resources/Identifier;)V", "renderModel(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IZLnet/minecraft/client/model/Model;FFFLnet/minecraft/resources/Identifier;)V", "renderModel$v1_20_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/model/Model;FFFLnet/minecraft/resources/Identifier;)V", "renderModel(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ArmorItem;Lnet/minecraft/client/model/HumanoidModel;ZFFFLnet/minecraft/resources/Identifier;)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/texture/OverlayTexture;NO_OVERLAY:I"
      )},
      require = 1,
      expect = 1
   )
   private int lunar$armorHitColor() {
      return this.lunar$shouldRenderHurtColor ? lunar$RED_OVERLAY : OverlayTexture.NO_OVERLAY;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Redirect(
      method = {"renderModel$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ArmorItem;ZLnet/minecraft/client/model/HumanoidModel;ZFFFLjava/lang/String;)V", "renderModel$v1_16_1", "renderModel$v1_20_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ArmorItem;Lnet/minecraft/client/model/HumanoidModel;ZFFFLjava/lang/String;)V", "renderModel$v1_20_0", "renderModel$v1_20_5(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/model/HumanoidModel;FFFLnet/minecraft/resources/Identifier;)V", "renderModel$v1_20_5", "renderModel$v1_21_0", "renderModel(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IZLnet/minecraft/client/model/HumanoidModel;FFFLnet/minecraft/resources/Identifier;)V", "renderModel(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IZLnet/minecraft/client/model/Model;FFFLnet/minecraft/resources/Identifier;)V", "renderModel$v1_20_0(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/model/Model;FFFLnet/minecraft/resources/Identifier;)V", "renderModel(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ArmorItem;Lnet/minecraft/client/model/HumanoidModel;ZFFFLnet/minecraft/resources/Identifier;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$armorRenderType(Identifier var1) {
      return this.lunar$shouldRenderHurtColor ? lunar$armorCutoutNoCullWithHitColor$v1_17_0.apply(var1) : RenderType.armorCutoutNoCull(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @ModifyExpressionValue(
      method = {"renderTrim$v1_19_4", "renderTrim$v1_20_0", "renderTrim$v1_20_5"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/texture/OverlayTexture;NO_OVERLAY:I"
      )}
   )
   private int lunar$trimHitColor$v1_19_4(int var1) {
      return this.lunar$shouldRenderHurtColor ? lunar$RED_OVERLAY : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 18
   )
   @ModifyExpressionValue(
      method = {"renderTrim$v1_19_4", "renderTrim$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet$v1_19_4()Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$trimRenderType$v1_19_4(RenderType var1) {
      return this.lunar$withTrimHitColor$v1_19_4(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @ModifyExpressionValue(
      method = {"renderTrim$v1_20_0", "renderTrim$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet$v1_20_2(Z)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$trimRenderType$v1_20_2(RenderType var1) {
      return this.lunar$withTrimHitColor$v1_19_4(var1);
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   private RenderType lunar$withTrimHitColor$v1_19_4(RenderType var1) {
      if (this.lunar$shouldRenderHurtColor && var1 == Sheets.ARMOR_TRIMS_SHEET_TYPE$v1_19_4) {
         RenderType var2 = lunar$armorCutoutNoCullWithHitColor$v1_17_0.apply(Sheets.ARMOR_TRIMS_SHEET$v1_19_4);
         if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH(
            (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var2
         )) {
            return var2;
         }
      }

      return var1;
   }

   @Inject(
      method = {"renderArmorPiece"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideArmor(PoseStack var1, MultiBufferSource var2, T var3, EquipmentSlot var4, int var5, A var6, CallbackInfo var7) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(LimbModule.class)
         .ifPresent(var3x -> {
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR var4x = (OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var3x;
            Set var5x = (Set)var4x.RHRHROHCOHHOHRIHOOCIHHIOCCCCCR().get(var3.getUUID());
            if (var5x != null) {
               if (var4 == EquipmentSlot.HEAD && var5x.contains(ArmorPiece.HELMET)) {
                  var7.cancel();
               } else if (var4 == EquipmentSlot.CHEST && var5x.contains(ArmorPiece.CHESTPLATE)) {
                  var7.cancel();
               } else if (var4 == EquipmentSlot.LEGS && var5x.contains(ArmorPiece.LEGGINGS)) {
                  var7.cancel();
               } else if (var4 == EquipmentSlot.FEET && var5x.contains(ArmorPiece.BOOTS)) {
                  var7.cancel();
               }
            }
         });
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var9 = (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var3;
      if (var4 == EquipmentSlot.HEAD && var8.ORHIICHHOORORCHROCCICIIICCRHHI(var9)) {
         var7.cancel();
      } else if (var4 == EquipmentSlot.CHEST && var8.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var9)) {
         var7.cancel();
      } else if (var4 == EquipmentSlot.LEGS && var8.CCCRIROROCORHRRIIOCIOHRCROIOHH(var9)) {
         var7.cancel();
      } else if (var4 == EquipmentSlot.FEET && var8.RCOORCCHCORROOCRICIICHHOIOROOI(var9)) {
         var7.cancel();
      }
   }

   static {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         lunar$RED_OVERLAY = OverlayTexture.pack(0, 3);
      } else {
         lunar$RED_OVERLAY = OverlayTexture.pack(0, 3);
      }
   }
}
