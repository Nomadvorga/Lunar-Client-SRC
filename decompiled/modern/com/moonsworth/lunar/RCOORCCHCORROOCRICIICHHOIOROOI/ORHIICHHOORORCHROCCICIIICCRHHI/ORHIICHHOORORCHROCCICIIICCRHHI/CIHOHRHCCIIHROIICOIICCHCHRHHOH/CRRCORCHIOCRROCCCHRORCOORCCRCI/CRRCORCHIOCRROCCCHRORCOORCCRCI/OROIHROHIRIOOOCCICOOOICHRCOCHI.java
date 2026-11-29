package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({CuboidItemModelWrapper.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public QuadCollection quads$v26_1;
   @Unique
   private boolean lunar$hadHooks = false;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"update"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;addAll(Ljava/util/Collection;)Z"
      )}
   )
   private boolean lunar$onAddQuads$v26_1(List var1, Collection var2, Operation<Boolean> var3, @Local(argsOnly = true) ItemStackRenderState var4) {
      boolean var5 = false;

      for (BakedQuad var7 : this.quads$v26_1.all) {
         if (var7.materialInfo().sprite().contents$v1_19_3().isAnimated$v1_21_9()) {
            var5 = true;
            break;
         }
      }

      if (!var4.isAnimated$v1_21_6()
         && !var5
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().IIORCRRHHHIHHCRHOICHCRCCHIOHHR() != null) {
         this.lunar$scanQuads$v26_1((List<BakedQuad>)var2, var4);
         return (Boolean)var3.call(new Object[]{var1, var2});
      } else {
         return (Boolean)var3.call(new Object[]{var1, var2});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"update"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState$LayerRenderState;setQuads$v26_3(Lnet/minecraft/client/resources/model/geometry/ItemQuads;)V"
      )}
   )
   private void lunar$onAddQuads$v26_3(LayerRenderState var1, ItemQuads var2, Operation<Void> var3, @Local(argsOnly = true) ItemStackRenderState var4) {
      boolean var5 = false;

      for (BakedQuad var7 : var2.all()) {
         if (var7.materialInfo().sprite().contents$v1_19_3().isAnimated$v1_21_9()) {
            var5 = true;
            break;
         }
      }

      if (!var4.isAnimated$v1_21_6()
         && !var5
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().IIORCRRHHHIHHCRHOICHCRCCHIOHHR() != null) {
         this.lunar$scanQuads$v26_1(var2.all(), var4);
         var3.call(new Object[]{var1, var2});
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }

   @Unique
   private void lunar$scanQuads$v26_1(List<BakedQuad> var1, ItemStackRenderState var2) {
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.IHCOHCICCORIIRCIRIORIICICHOIRC.ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .IOROHHCRHIIORHOIRHROCOIROOCHHR();
      if (var3.CCRHHCRRORHHICRHHHICRRHCORIORC() && (this.lunar$hadHooks || var3.HIORCIRICHHRRRIOORCCRHHOHOOIOO())) {
         for (int var4 = 0; var4 < var1.size(); var4++) {
            BakedQuad var5 = (BakedQuad)var1.get(var4);
            if (!var2.isAnimated$v1_21_6()) {
               String var6 = var5.materialInfo().sprite().contents$v1_19_3().name().toString();
               boolean var7 = var3.IROCHHHIHOHRCIRRIIROIRIRICRORO(var6);
               if (var7 || this.lunar$hadHooks) {
                  this.lunar$hadHooks = var7;
                  var2.setAnimated$v1_21_6();
               }
            }
         }
      }
   }
}
