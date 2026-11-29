package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexMultiConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 35
)
@Mixin({ItemRenderer.class})
public abstract class CRHHIICHIHHRROHRRHCORCOHRCHCIO {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @WrapOperation(
      method = {"renderItem$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getFoilBuffer$v1_16_1(Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/RenderType;ZZ)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$combineItemGlint$v1_21_6(
      MultiBufferSource var0, RenderType var1, boolean var2, boolean var3, Operation<VertexConsumer> var4, @Local(argsOnly = true) ItemDisplayContext var5
   ) {
      return var3
            && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var5
            )
         ? var0.getBuffer$v1_16_1(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, false
            )
         )
         : (VertexConsumer)var4.call(new Object[]{var0, var1, var2, var3});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 34
   )
   @WrapOperation(
      method = {"renderItem$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getSpecialFoilBuffer$v1_21_6(Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$combineSpecialItemGlint$v1_21_6(
      MultiBufferSource var0,
      RenderType var1,
      Pose var2,
      Operation<VertexConsumer> var3,
      @Local(argsOnly = true) List<BakedQuad> var4,
      @Local(argsOnly = true) ItemDisplayContext var5
   ) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var5
         )
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var0, var1, var2, var4
         )
         : (VertexConsumer)var3.call(new Object[]{var0, var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"renderItem$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getFoilBuffer$v1_21_11(Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/rendertype/RenderType;ZZ)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$combineItemGlint$v1_21_11(
      MultiBufferSource var0,
      net.minecraft.client.renderer.rendertype.RenderType var1,
      boolean var2,
      boolean var3,
      Operation<VertexConsumer> var4,
      @Local(argsOnly = true) ItemDisplayContext var5
   ) {
      return var3
            && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var5
            )
         ? var0.getBuffer$v1_21_11(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, false
            )
         )
         : (VertexConsumer)var4.call(new Object[]{var0, var1, var2, var3});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"renderItem$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getSpecialFoilBuffer$v1_21_11(Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/rendertype/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private static VertexConsumer lunar$combineSpecialItemGlint$v1_21_11(
      MultiBufferSource var0,
      net.minecraft.client.renderer.rendertype.RenderType var1,
      Pose var2,
      Operation<VertexConsumer> var3,
      @Local(argsOnly = true) List<BakedQuad> var4,
      @Local(argsOnly = true) ItemDisplayContext var5
   ) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var5
      )) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIHRORROCCCIOOHICIHRRROIIIOIOC(
            var4
         );
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var0.getBuffer$v1_21_11(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, true
               )
            ),
            var2
         );
      } else {
         return (VertexConsumer)var3.call(new Object[]{var0, var1, var2});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$captureTransformType$v1_16_1(
      ItemStack var1, TransformType var2, boolean var3, PoseStack var4, MultiBufferSource var5, int var6, int var7, BakedModel var8, CallbackInfo var9
   ) {
      lunar$setCurrentItemTransform$v1_16_1(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 27
   )
   @Inject(
      method = {"render$v1_19_4", "renderItem$v1_21_2"},
      at = {@At("HEAD")}
   )
   private void lunar$captureTransformType$v1_19_4(CallbackInfo var1, @Local(argsOnly = true) ItemDisplayContext var2) {
      lunar$setCurrentItemTransform$v1_19_4(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28
   )
   @Inject(
      method = {"renderItem$v1_21_4", "renderItem$v1_21_5", "renderItem$v1_21_11"},
      at = {@At("HEAD")}
   )
   private static void lunar$captureTransformType$v1_21_4(CallbackInfo var0, @Local(argsOnly = true) ItemDisplayContext var1) {
      lunar$setCurrentItemTransform$v1_19_4(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Unique
   private static void lunar$setCurrentItemTransform$v1_16_1(TransformType var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getItemRenderer() != null) {
         if (var0 == null) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getItemRenderer().bridge$setCurrentTransform(null);
         } else {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
               .bridge$getItemRenderer()
               .bridge$setCurrentTransform(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[var0.ordinal()]
               );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Unique
   private static void lunar$setCurrentItemTransform$v1_19_4(ItemDisplayContext var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getItemRenderer() != null) {
         if (var0 == null) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getItemRenderer().bridge$setCurrentTransform(null);
         } else {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
               .bridge$getItemRenderer()
               .bridge$setCurrentTransform(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[var0.getId()]
               );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @Overwrite
   public static VertexConsumer getArmorFoilBuffer$v1_16_1(MultiBufferSource var0, RenderType var1, boolean var2, boolean var3) {
      if (lunar$postRenderGlintEvent(var0)) {
         var3 = false;
      }

      return var3
         ? VertexMultiConsumer.create(
            var0.getBuffer$v1_16_1(var2 ? RenderType.armorGlint$v1_16_1() : RenderType.armorEntityGlint()), var0.getBuffer$v1_16_1(var1)
         )
         : var0.getBuffer$v1_16_1(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 32
   )
   @Overwrite
   public static VertexConsumer getArmorFoilBuffer$v1_21_0(MultiBufferSource var0, RenderType var1, boolean var2) {
      if (lunar$postRenderGlintEvent(var0)) {
         var2 = false;
      }

      return var2
         ? VertexMultiConsumer.create(var0.getBuffer$v1_16_1(RenderType.armorEntityGlint()), var0.getBuffer$v1_16_1(var1))
         : var0.getBuffer$v1_16_1(var1);
   }

   @Unique
   private static boolean lunar$postRenderGlintEvent(MultiBufferSource var0) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI var1 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI.class,
            () -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var0
                  )
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                        new PoseStack()
                     )
                  )
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.EQUIPPED_ARMOR,
                  null,
                  null,
                  null,
                  null,
                  var1x
               );
            }
         );
      return var1 != null && var1.isCancelled();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 25
   )
   @Redirect(
      method = {"render$v1_19_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getFoilBufferDirect$v1_16_1(Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/RenderType;ZZ)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$getFoilBufferDirect$v1_19(
      MultiBufferSource var1,
      RenderType var2,
      boolean var3,
      boolean var4,
      ItemStack var5,
      ItemDisplayContext var6,
      boolean var7,
      PoseStack var8,
      MultiBufferSource var9,
      int var10,
      int var11,
      BakedModel var12
   ) {
      boolean var13 = var6 == ItemDisplayContext.GUI;
      return lunar$getFoilBufferDirect(var1, var2, var3, var4, var5, var9, var13);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getFoilBufferDirect$v1_16_1(Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/RenderType;ZZ)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$getFoilBufferDirect$v1_16(
      MultiBufferSource var1,
      RenderType var2,
      boolean var3,
      boolean var4,
      ItemStack var5,
      TransformType var6,
      boolean var7,
      PoseStack var8,
      MultiBufferSource var9,
      int var10,
      int var11,
      BakedModel var12
   ) {
      boolean var13 = var6 == TransformType.GUI;
      return lunar$getFoilBufferDirect(var1, var2, var3, var4, var5, var9, var13);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @Redirect(
      method = {"renderItem$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;getFoilBuffer$v1_16_1(Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/RenderType;ZZ)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$getFoilBuffer$v1_21_2(
      MultiBufferSource var1,
      RenderType var2,
      boolean var3,
      boolean var4,
      @Local(argsOnly = true) ItemStack var5,
      @Local(argsOnly = true) ItemDisplayContext var6,
      @Local(argsOnly = true) boolean var7,
      @Local(argsOnly = true) MultiBufferSource var8
   ) {
      boolean var9 = var6 == ItemDisplayContext.GUI;
      return lunar$getFoilBufferDirect(var1, var2, var3, var4, var5, var8, var9);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   @Unique
   @NotNull
   private static VertexConsumer lunar$getFoilBufferDirect(
      MultiBufferSource var0, RenderType var1, boolean var2, boolean var3, ItemStack var4, MultiBufferSource var5, boolean var6
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCHOOORCCOCHOHRRHORCCROCOIOICI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HRCCORRROIIIRCCRCCIICIOIIIHRII();
      boolean var8 = var3 && var7.isEnabled() && var6 && var4.getItem() instanceof PotionItem;
      if (var8) {
         int var11 = var7.CIRIOCHRORICRCHOICCHCOICRCHIIR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var4
         );
         RenderType var10 = (RenderType)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC)Minecraft.getInstance()
               .renderBuffers$v1_16_1)
            .bridge$getShinyPotion(var11);
         return VertexMultiConsumer.create(var5.getBuffer$v1_16_1(var10), var5.getBuffer$v1_16_1(var1));
      } else {
         RenderType var9 = var2
            ? RenderType.glint()
            : (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? RenderType.entityGlint() : RenderType.entityGlintDirect$v1_16_1());
         return var3 ? VertexMultiConsumer.create(var0.getBuffer$v1_16_1(var9), var0.getBuffer$v1_16_1(var1)) : var0.getBuffer$v1_16_1(var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({28})
   @WrapMethod(
      method = {"renderItem$v1_21_4"}
   )
   private static void lunar$wrapItemRender$v1_21_4(
      ItemDisplayContext var0,
      PoseStack var1,
      MultiBufferSource var2,
      int var3,
      int var4,
      int[] var5,
      BakedModel var6,
      RenderType var7,
      FoilType var8,
      Operation<Void> var9
   ) {
      lunar$wrapItemRender(
         var0, var1, var2, var3, var4, var5, var6, () -> var6.getParticleIcon().contents$v1_19_3.name().getPath().startsWith("item/potion"), var7, var8, var9
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 34
   )
   @WrapMethod(
      method = {"renderItem$v1_21_5"}
   )
   private static void lunar$wrapItemRender$v1_21_5(
      ItemDisplayContext var0,
      PoseStack var1,
      MultiBufferSource var2,
      int var3,
      int var4,
      int[] var5,
      List<BakedQuad> var6,
      RenderType var7,
      FoilType var8,
      Operation<Void> var9
   ) {
      lunar$wrapItemRender(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         () -> !var6.isEmpty() && ((BakedQuad)var6.get(0)).sprite$v1_21_5().contents$v1_19_3.name().getPath().startsWith("item/potion"),
         var7,
         var8,
         var9
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapMethod(
      method = {"renderItem$v1_21_11"}
   )
   private static void lunar$wrapItemRender$v1_21_5(
      ItemDisplayContext var0,
      PoseStack var1,
      MultiBufferSource var2,
      int var3,
      int var4,
      int[] var5,
      List<BakedQuad> var6,
      net.minecraft.client.renderer.rendertype.RenderType var7,
      FoilType var8,
      Operation<Void> var9
   ) {
      lunar$wrapItemRender(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         () -> !var6.isEmpty() && ((BakedQuad)var6.get(0)).sprite$v1_21_5().contents$v1_19_3.name().getPath().startsWith("item/potion"),
         var7,
         var8,
         var9
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 35
   )
   @Unique
   private static <T> void lunar$wrapItemRender(
      ItemDisplayContext var0,
      PoseStack var1,
      final MultiBufferSource var2,
      int var3,
      int var4,
      int[] var5,
      T var6,
      Supplier<Boolean> var7,
      final Object var8,
      FoilType var9,
      Operation<Void> var10
   ) {
      boolean var11 = var9 == FoilType.STANDARD;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCHOOORCCOCHOHRRHORCCROCOIOICI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HRCCORRROIIIRCCRCCIICIOIIIHRII();
      boolean var13 = var11 && var12.isEnabled() && var0 == ItemDisplayContext.GUI && (Boolean)var7.get();
      if (var13) {
         int var14 = var12.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var5);
         var9 = FoilType.NONE;
         final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var16 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC)Minecraft.getInstance()
               .renderBuffers$v1_16_1)
            .bridge$getShinyPotion(var14);
         var2 = new MultiBufferSource() {
            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               max = 34
            )
            public VertexConsumer getBuffer$v1_16_1(RenderType var1) {
               return VertexMultiConsumer.create(var2.getBuffer$v1_16_1((RenderType)var16), var2.getBuffer$v1_16_1((RenderType)var8));
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
            public VertexConsumer getBuffer$v1_21_11(net.minecraft.client.renderer.rendertype.RenderType var1) {
               return VertexMultiConsumer.create(
                  var2.getBuffer$v1_21_11((net.minecraft.client.renderer.rendertype.RenderType)var16),
                  var2.getBuffer$v1_21_11((net.minecraft.client.renderer.rendertype.RenderType)var8)
               );
            }
         };
      }

      var10.call(new Object[]{var0, var1, var2, var3, var4, var5, var6, var8, var9});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 27
   )
   @Redirect(
      method = {"renderItem$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;hasFoil()Z"
      )}
   )
   private boolean lunar$shouldUseGlint$v1_21_2(
      ItemStack var1, ItemStack var2, ItemDisplayContext var3, PoseStack var4, MultiBufferSource var5, int var6, int var7, BakedModel var8, boolean var9
   ) {
      if (var8 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10
         )
       {
         boolean var11 = var3 == ItemDisplayContext.GUI;
         return lunar$shouldUseGlint(
            var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var5,
            var10,
            var11,
            var1.hasFoil()
         );
      } else {
         return var1.hasFoil();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 25
   )
   @Redirect(
      method = {"render$v1_19_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;hasFoil()Z"
      )}
   )
   private boolean lunar$shouldUseGlint$v1_19(
      ItemStack var1, ItemStack var2, ItemDisplayContext var3, boolean var4, PoseStack var5, MultiBufferSource var6, int var7, int var8, BakedModel var9
   ) {
      if (var9 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10
         )
       {
         boolean var11 = var3 == ItemDisplayContext.GUI;
         return lunar$shouldUseGlint(
            var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var6,
            var10,
            var11,
            var1.hasFoil()
         );
      } else {
         return var1.hasFoil();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;hasFoil()Z"
      )}
   )
   private boolean lunar$shouldUseGlint$v1_16(
      ItemStack var1, ItemStack var2, TransformType var3, boolean var4, PoseStack var5, MultiBufferSource var6, int var7, int var8, BakedModel var9
   ) {
      if (var9 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10
         )
       {
         boolean var11 = var3 == TransformType.GUI;
         return lunar$shouldUseGlint(
            var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var6,
            var10,
            var11,
            var1.hasFoil()
         );
      } else {
         return var1.hasFoil();
      }
   }

   @Unique
   private static boolean lunar$shouldUseGlint(
      ItemStack var0,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3,
      boolean var4,
      boolean var5
   ) {
      if (!var5) {
         return false;
      } else {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI var6 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI.class,
               () -> {
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5x = var4
                     ? com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.GUI
                     : com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ITEM;
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(var1)
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2)
                     .ORHIICHHOORORCHROCCICIIICCRHHI(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                     )
                     .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
                  return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HORHHICRICRIRORRRICCCOOHOHHIHI(
                     var5x,
                     null,
                     var3,
                     null,
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var0,
                     var6x
                  );
               }
            );
         return var6 == null || !var6.isCancelled();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @ModifyVariable(
      method = {"renderGuiItemDecorations$v1_16_1(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   private String lunar$renderGuiItemOverlay$v1_16_1(String var1, Font var2, ItemStack var3, int var4, int var5, String var6) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                  .bridge$getRenderBuffers()
                  .bridge$bufferSource();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                        new PoseStack()
                     )
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4x)
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var5x
                  ),
                  var1,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var3,
                  var4,
                  var5
               );
            }
         );
      return var7 == null ? var1 : var7.getText();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @ModifyVariable(
      method = {"renderGuiItemDecorations$v1_19_4(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   private String lunar$renderGuiItemOverlay$v1_19_4(String var1, PoseStack var2, Font var3, ItemStack var4, int var5, int var6, String var7) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                  .bridge$getRenderBuffers()
                  .bridge$bufferSource();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
                        new PoseStack()
                     )
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4x)
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var6x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var5x
               );
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var6x,
                  var1,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var4,
                  var5,
                  var6
               );
            }
         );
      return var8 == null ? var1 : var8.getText();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderGeckolibItem$v1_19_3(
      ItemStack var1, TransformType var2, boolean var3, PoseStack var4, MultiBufferSource var5, int var6, int var7, BakedModel var8, CallbackInfo var9
   ) {
      boolean var10 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var1,
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.valueOf(
            var2.toString()
         ),
         var3,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var5,
         var6
      );
      if (var10) {
         var9.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 27
   )
   @Inject(
      method = {"render$v1_19_4"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderGeckolibItem$v1_19_4(
      ItemStack var1, ItemDisplayContext var2, boolean var3, PoseStack var4, MultiBufferSource var5, int var6, int var7, BakedModel var8, CallbackInfo var9
   ) {
      boolean var10 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var1,
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.valueOf(
            var2.toString()
         ),
         var3,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var5,
         var6
      );
      if (var10) {
         var9.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({28})
   @Inject(
      method = {"renderStatic$v1_19_4(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/world/level/Level;III)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderGeckolibItem$v1_21_4(
      LivingEntity var1,
      ItemStack var2,
      ItemDisplayContext var3,
      boolean var4,
      PoseStack var5,
      MultiBufferSource var6,
      Level var7,
      int var8,
      int var9,
      int var10,
      CallbackInfo var11
   ) {
      boolean var12 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var2,
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.valueOf(
            var3.toString()
         ),
         var4,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var5,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var6,
         var8
      );
      if (var12) {
         var11.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @Inject(
      method = {"renderStatic$v1_21_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderGeckolibItem$v1_21_5(
      LivingEntity var1,
      ItemStack var2,
      ItemDisplayContext var3,
      PoseStack var4,
      MultiBufferSource var5,
      Level var6,
      int var7,
      int var8,
      int var9,
      CallbackInfo var10
   ) {
      boolean var11 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var2,
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.valueOf(
            var3.toString()
         ),
         var3.leftHand$v1_21_5(),
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var4,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var5,
         var7
      );
      if (var11) {
         var10.cancel();
      }
   }
}
