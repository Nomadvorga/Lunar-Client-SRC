package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.UUID;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
@Mixin({ItemModelResolver.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @ModifyVariable(
      method = {"updateForTopItem$v1_21_9"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private ItemStack lunar$swapSkyBlockVanillaItem$v1_21_9(ItemStack var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .OIOOCHIHHCHRHCOCOIHCIORHORHICI();
      if (!var2.isEnabled()) {
         return var1;
      } else {
         IROORICIORORHHCIRCHOCRHIOOCHHR var3 = var2.IHORIHCCRHIIROCRHRICIOCIROOOCC((IROORICIORORHHCIRCHOCRHIOOCHHR)var1);
         return var3 == null ? var1 : (ItemStack)var3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapOperation(
      method = {"appendItemLayers$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;"
      )}
   )
   private Object lunar$redirectSkyBlockItemModel$v1_21_9(ItemStack var1, DataComponentType<?> var2, Operation<Object> var3) {
      Object var4 = var3.call(new Object[]{var1, var2});
      if (var2 != DataComponents.ITEM_MODEL$v1_21_2) {
         return var4;
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HIRHCCRCHOORCORIHHROORRRIROHCC()
            .OIOOCHIHHCHRHCOCOIHCIORHORHICI();
         if (!var5.isEnabled()) {
            return var4;
         } else {
            RROHRHCCHOHRRRCIOHHIICIRHRICCC var6 = var5.ICRHIHOHHOHHCOCHOICIOCCRIICIOO((IROORICIORORHHCIRCHOCRHIOOCHHR)var1);
            return var6 == null ? var4 : var6;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"updateForTopItem$v1_21_9"},
      at = {@At("TAIL")}
   )
   private void lunar$tagShieldOwner$v1_21_9(
      ItemStackRenderState var1, ItemStack var2, ItemDisplayContext var3, Level var4, ItemOwner var5, int var6, CallbackInfo var7
   ) {
      this.lunar$tagShieldOwnerCommon$v1_21_5(var1, (var5 != null ? var5.asLivingEntity() : null) instanceof Player var9 ? var9.getUUID() : null);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @Inject(
      method = {"updateForTopItem$v1_21_5"},
      at = {@At("TAIL")}
   )
   private void lunar$tagShieldOwner$v1_21_5(
      ItemStackRenderState var1, ItemStack var2, ItemDisplayContext var3, Level var4, LivingEntity var5, int var6, CallbackInfo var7
   ) {
      this.lunar$tagShieldOwnerCommon$v1_21_5(var1, var5 instanceof Player var8 ? var8.getUUID() : null);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({28})
   @Inject(
      method = {"updateForTopItem$v1_21_4"},
      at = {@At("TAIL")}
   )
   private void lunar$tagShieldOwner$v1_21_4(
      ItemStackRenderState var1, ItemStack var2, ItemDisplayContext var3, boolean var4, Level var5, LivingEntity var6, int var7, CallbackInfo var8
   ) {
      UUID var9 = var6 instanceof Player var10 ? var10.getUUID() : null;

      for (int var14 = 0; var14 < var1.activeLayerCount; var14++) {
         LayerRenderState var11 = var1.layers[var14];
         if (var11.specialRenderer instanceof ShieldSpecialRenderer) {
            Object var12 = var11.argumentForSpecialRendering;
            if (var12 instanceof DataComponentMap) {
               DataComponentMap var13 = (DataComponentMap)var12;
               if (!(
                  var13 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI
               )) {
                  var11.argumentForSpecialRendering = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var13, var9
                  );
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Unique
   private void lunar$tagShieldOwnerCommon$v1_21_5(ItemStackRenderState var1, @Nullable UUID var2) {
      for (int var3 = 0; var3 < var1.activeLayerCount; var3++) {
         LayerRenderState var4 = var1.layers[var3];
         if (var4.specialRenderer instanceof ShieldSpecialRenderer) {
            Object var5 = var4.argumentForSpecialRendering;
            if (var5 instanceof DataComponentMap) {
               DataComponentMap var6 = (DataComponentMap)var5;
               if (!(
                  var6 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI
               )) {
                  var4.argumentForSpecialRendering = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var6, var2
                  );
               }
            }
         }
      }
   }
}
