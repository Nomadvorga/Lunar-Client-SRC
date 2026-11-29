package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.function.Consumer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.TooltipProvider;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {ItemStack.class},
   priority = 1001
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"use"},
      at = {@At("HEAD")}
   )
   @Dynamic
   private void lunar$useItemEvent(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> var4) {
      if (var1.isClientSide) {
         ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CRORHCOICCROICICCIOHROHOCIROOR.class,
               () -> new CRORHCOICCROICICCIOHROHOCIROOR(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var2,
                     (IROORICIORORHHCIRCHOCRHIOOCHHR)this
                  )
            );
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 28
   )
   @Inject(
      method = {"addToTooltip$v1_20_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @Dynamic
   private <T extends TooltipProvider> void lunar$onTooltip$v1_20_5(
      DataComponentType<T> var1, TooltipContext var2, Consumer<Component> var3, TooltipFlag var4, CallbackInfo var5
   ) {
      this.lunar$onAddToTooltip(var1, var5);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Inject(
      method = {"addToTooltip$v1_21_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @Dynamic
   private <T extends TooltipProvider> void lunar$onTooltip$v1_21_5(
      DataComponentType<T> var1, TooltipContext var2, TooltipDisplay var3, Consumer<Component> var4, TooltipFlag var5, CallbackInfo var6
   ) {
      this.lunar$onAddToTooltip(var1, var6);
   }

   @Unique
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   private <T extends TooltipProvider> void lunar$onAddToTooltip(DataComponentType<T> var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC();
      if (var3.isEnabled()
         && (Boolean)var3.COOCCIOIHCHHCOORHRCCRICHRIHHRI().IRROOCCHIHCHORRRCOCRIOOCOHOHOR().get()
         && IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OOROHIIIORROIIROIRICOIOIHRRHRR()) {
         if (var1 == DataComponents.ENCHANTMENTS) {
            var2.cancel();
         }
      }
   }
}
