package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer_v26_2;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer_v26_2.Submit;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer.Group;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.BakedQuad.MaterialInfo;
import net.minecraft.world.item.ItemDisplayContext;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({ItemFeatureRenderer_v26_2.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI extends RenderTypeFeatureRenderer<Submit> {
   @Shadow
   @Final
   public QuadInstance quadInstance;
   @Unique
   private final com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$bufferSource = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      this
   );
   @Unique
   private boolean lunar$replaceGlint;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Unique
   private boolean lunar$combineGuiGlint$v26_2(Submit var1) {
      if (var1.foilType() != FoilType.NONE
         && var1.outlineColor() == 0
         && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1.displayContext()
         )) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCHOOORCCOCHOHRRHORCCROCOIOICI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HRCCORRROIIIRCCRCCIICIOIIIHRII();
         return var1.foilType() != FoilType.STANDARD
            || !var2.isEnabled()
            || var1.quads().isEmpty()
            || !((BakedQuad)var1.quads().get(0)).materialInfo().sprite().contents$v1_19_3.name().getPath().startsWith("item/potion");
      } else {
         return false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"prepareMainSubmit"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer_v26_2;getVertexBuilder(Lnet/minecraft/client/renderer/rendertype/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$combineItemGlint$v26_2(
      ItemFeatureRenderer_v26_2 var1, RenderType var2, Operation<VertexConsumer> var3, @Local(argsOnly = true) Submit var4, @Local BakedQuad var5
   ) {
      if (!this.lunar$combineGuiGlint$v26_2(var4)) {
         return (VertexConsumer)var3.call(new Object[]{var1, var2});
      } else {
         boolean var6 = var4.foilType() == FoilType.SPECIAL;
         VertexConsumer var7 = (VertexConsumer)var3.call(
            new Object[]{
               var1,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var2, var6
               )
            }
         );
         return var6
            ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var7, var4.pose(), var5
            )
            : var7;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Inject(
      method = {"prepareFoilSubmit$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$skipCombinedGlint$v26_2(Submit var1, CallbackInfo var2) {
      if (this.lunar$combineGuiGlint$v26_2(var1)) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"prepareFoilSubmit$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer_v26_2;getFoilBuffer$v26_2(Lnet/minecraft/client/renderer/rendertype/RenderType;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )}
   )
   private VertexConsumer lunar$wrapItemRender$v26_2(
      ItemFeatureRenderer_v26_2 var1, RenderType var2, Pose var3, Operation<VertexConsumer> var4, @Local(argsOnly = true) Submit var5
   ) {
      boolean var6 = var5.foilType == FoilType.STANDARD;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCHOOORCCOCHOHRRHORCCROCOIOICI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HRCCORRROIIIRCCRCCIICIOIIIHRII();
      boolean var8 = var6
         && var7.isEnabled()
         && var5.displayContext == ItemDisplayContext.GUI
         && !var5.quads().isEmpty()
         && ((BakedQuad)var5.quads().get(0)).materialInfo().sprite().contents$v1_19_3.name().getPath().startsWith("item/potion");
      if (var8) {
         int var9 = var7.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var5.tintLayers);
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC var10 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC)Minecraft.getInstance()
            .gameRenderer
            .renderBuffers$v26_2();
         RenderType var11 = (RenderType)var10.bridge$getShinyPotion(var9);
         return this.getVertexBuilder(var11);
      } else {
         return (VertexConsumer)var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapMethod(
      method = {"prepareMainSubmit"}
   )
   private void lunar$wrapMainSubmit$v26_3(Submit var1, Operation<Void> var2) {
      if (var1.foilType == FoilType.STANDARD && !var1.quads().isEmpty()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCHOOORCCOCHOHRRHORCCROCOIOICI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HRCCORRROIIIRCCRCCIICIOIIIHRII();
         boolean var4 = var3.isEnabled()
            && var1.displayContext == ItemDisplayContext.GUI
            && ((BakedQuad)var1.quads().get(0)).materialInfo().sprite().contents$v1_19_3.name().getPath().startsWith("item/potion");
         boolean var5 = !var4
            && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO()
               )
               != -1;
         if (!var4 && !var5) {
            var2.call(new Object[]{var1});
         } else {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC)Minecraft.getInstance()
               .gameRenderer
               .renderBuffers$v26_2();
            RenderType var7 = var4
               ? (RenderType)var6.bridge$getShinyPotion(var3.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1.tintLayers))
               : (RenderType)var6.bridge$getItemGlint();
            this.lunar$replaceGlint = true;

            try {
               var2.call(new Object[]{var1});
            } finally {
               this.lunar$replaceGlint = false;
            }

            VertexConsumer var8 = this.getVertexBuilder(var7);

            for (BakedQuad var10 : var1.quads()) {
               var8.putBakedQuad$v26_1(var1.pose, var10, this.quadInstance);
            }
         }
      } else {
         var2.call(new Object[]{var1});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"prepareMainSubmit"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;itemGlintRenderType$v26_3()Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private RenderType lunar$skipVanillaGlint$v26_3(MaterialInfo var1, Operation<RenderType> var2) {
      return this.lunar$replaceGlint ? var1.itemRenderType() : (RenderType)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   public void executeGroup$v26_2(@NonNull FeatureFrameContext var1, int var2, @NonNull List<Submit> var3, boolean var4) {
      super.executeGroup$v26_2(var1, var2, var3, var4);
      this.lunar$bufferSource.RHCIRCIHHHIORORHORCHCOIHCRHRHR((Group)this.groups.get(var2));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public void executeGroup$v26_3(
      @NonNull FeatureFrameContext var1, @Nullable OitStage var2, @NonNull RenderPass var3, int var4, @NonNull List<Submit> var5, boolean var6
   ) {
      Group var7 = (Group)this.groups.get(var4);
      if (var2 != null) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var1, var2, var3);
      } else {
         super.executeGroup$v26_3(var1, null, var3, var4, var5, var6);
      }

      this.lunar$bufferSource.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var2);
   }
}
