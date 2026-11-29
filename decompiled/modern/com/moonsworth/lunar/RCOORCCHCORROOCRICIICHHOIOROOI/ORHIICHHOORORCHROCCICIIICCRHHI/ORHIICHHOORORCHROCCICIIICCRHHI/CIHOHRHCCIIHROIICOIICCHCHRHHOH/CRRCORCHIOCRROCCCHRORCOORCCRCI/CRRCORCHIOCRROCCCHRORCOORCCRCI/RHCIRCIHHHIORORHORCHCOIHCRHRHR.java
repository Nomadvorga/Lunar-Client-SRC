package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.item.BlockModelWrapper;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 35
)
@Mixin({BlockModelWrapper.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public boolean animated$v1_21_6;
   @Unique
   private boolean lunar$hadHooks = false;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @WrapOperation(
      method = {"update$v1_21_4"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;addAll(Ljava/util/Collection;)Z"
      )}
   )
   private boolean lunar$onAddQuads$v1_21_4(List var1, Collection var2, Operation<Boolean> var3, @Local(argsOnly = true) ItemStackRenderState var4) {
      return !var4.isAnimated$v1_21_6()
            && !this.animated$v1_21_6
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().IIORCRRHHHIHHCRHOICHCRCCHIOHHR() != null
         ? this.lunar$addQuads(var1, (List<BakedQuad>)var2, var4)
         : (Boolean)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @WrapOperation(
      method = {"update$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;addAll(Ljava/util/Collection;)Z"
      )}
   )
   private boolean lunar$onAddQuads$v1_21_9(List var1, Collection var2, Operation<Boolean> var3, @Local(argsOnly = true) ItemStackRenderState var4) {
      return !var4.isAnimated$v1_21_6()
            && !this.animated$v1_21_6
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().IIORCRRHHHIHHCRHOICHCRCCHIOHHR() != null
         ? this.lunar$addQuads(var1, (List<BakedQuad>)var2, var4)
         : (Boolean)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   private boolean lunar$addQuads(List<BakedQuad> var1, List<BakedQuad> var2, ItemStackRenderState var3) {
      boolean var4 = var1.addAll(var2);
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.IHCOHCICCORIIRCIRIORIICICHOIRC.ORHIICHHOORORCHROCCICIIICCRHHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
         .IOROHHCRHIIORHOIRHROCOIROOCHHR();
      if (var5.CCRHHCRRORHHICRHHHICRRHCORIORC() && (this.lunar$hadHooks || var5.HIORCIRICHHRRRIOORCCRHHOHOOIOO())) {
         for (int var6 = 0; var6 < var2.size(); var6++) {
            BakedQuad var7 = (BakedQuad)var2.get(var6);
            if (!var3.isAnimated$v1_21_6()) {
               String var8 = var7.sprite$v1_21_5().contents$v1_19_3().name().toString();
               boolean var9 = var5.IROCHHHIHOHRCIRRIIROIRIRICRORO(var8);
               if (var9 || this.lunar$hadHooks) {
                  this.lunar$hadHooks = var9;
                  var3.setAnimated$v1_21_6();
               }
            }
         }

         return var4;
      } else {
         return var4;
      }
   }
}
