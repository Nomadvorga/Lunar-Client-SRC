package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({FirstPersonHandsAndItems.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public ItemStack mainHandItem;
   @Shadow
   public ItemStack offHandItem;
   @Unique
   private int lunar$previousSlot;
   @Unique
   private Item lunar$previousItem;

   @WrapOperation(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale$v1_21_11(F)F"
      )}
   )
   private float lunar$legacySwingHook(LocalPlayer var1, float var2, Operation<Float> var3) {
      IROORICIORORHHCIRCHOCRHIOOCHHR var4 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1.getItemInHand(InteractionHand.MAIN_HAND);
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .COIIHHICRRRHRRCHHOIIORHHICIOOO(var4)
         ? 1.0F
         : (Float)var3.call(new Object[]{var1, var2});
   }

   @Inject(
      method = {"itemUsed"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelReEquip(InteractionHand var1, CallbackInfo var2) {
      IROORICIORORHHCIRCHOCRHIOOCHHR var3 = (IROORICIORORHHCIRCHOCRHIOOCHHR)Minecraft.getInstance().player.getItemInHand(var1);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
            .RIHHHOORHORRCIOHCIRHOHORHIORRO()
            .IHICIIIIHOCIORORIHRRHCIRCCRHOR()
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .HIIIRHRCIIIHORHIIHHICIIRHIRHOC()
            .IIHCRRRORCCHCOCRHOIHICRHROHRHO(var3)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   private void lunar$cancelReEquipUpdate(LocalPlayer var1, CallbackInfo var2) {
      ItemStack var3 = var1.getMainHandItem();
      ItemStack var4 = var1.getOffhandItem();
      boolean var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OICOIHRIHHOHCRHIIIORHHHOORRRHR()
         .RIHHHOORHORRCIOHCIRHOHORHIORRO()
         .IHICIIIIHOCIORORIHRRHCIRCCRHOR();
      int var6 = var1.inventory.selected;
      if (var5 && var6 == this.lunar$previousSlot) {
         this.mainHandItem = var3;
      }

      this.lunar$previousSlot = var6;
      if (var5 && var4 != null && var4.getItem() == this.lunar$previousItem) {
         this.offHandItem = var4;
      }

      this.lunar$previousItem = var4 == null ? null : var4.getItem();
   }
}
