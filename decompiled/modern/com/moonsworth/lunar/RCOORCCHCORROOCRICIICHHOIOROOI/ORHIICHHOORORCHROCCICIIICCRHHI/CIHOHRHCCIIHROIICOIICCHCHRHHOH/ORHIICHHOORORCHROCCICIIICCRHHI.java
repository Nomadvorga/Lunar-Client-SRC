package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestLidController;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8
)
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   public static boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(Component var0) {
      if (var0.getStyle().isObfuscated()) {
         return true;
      } else {
         for (Component var2 : var0.getSiblings()) {
            if (OROIHROHIRIOOOCCICOOOICHRCOCHI(var2)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ItemStack var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 && var0.getItem() == Items.PLAYER_HEAD) {
         ResolvableProfile var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            var1 = (ResolvableProfile)((DataComponentGetter)var0.getComponents$v1_20_5()).get(DataComponents.PROFILE);
         } else {
            var1 = (ResolvableProfile)var0.getComponents$v1_20_5().get$v1_20_5(DataComponents.PROFILE);
         }

         return !RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      } else {
         return false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(ResolvableProfile var0) {
      if (var0 == null) {
         return true;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
            ? Minecraft.getInstance().playerSkinRenderCache$v1_21_9().lookup(var0).isDone()
            : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
               .bridge$getSkinManager()
               .bridge$isSkinLoaded(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0.gameProfile$v1_20_5()
               );
      }
   }

   public static boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(ItemStack var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.bridge$hasSpecialAnimatedTexture(
            var0
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$hasSpecialAnimatedTexture(
            var0
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         return CRRCORCHIOCRROCCCHRORCOORCCRCI.bridge$hasAnimatedTexture$v1_20_0(var0);
      } else {
         Item var1 = var0.getItem();
         return var1 == Items.COMPASS || var1 == Items.CLOCK || OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 && var1 == Items.RECOVERY_COMPASS$v1_19_pre;
      }
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ChestLidController var0, Operation<Void> var1, Level var2, BlockEntity var3) {
      if (var2.isClientSide
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IRIRIHOHHHIOICICHHICOHROHRCOII().CRHHOCCICHCIOOHROCCIRCHHCRHRRR() != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3;
         if (var4.bridge$isTurbo() && var0.shouldBeOpen) {
            var4.bridge$stopTurbo();
            var1.call(new Object[]{var0});
         } else {
            boolean var5 = var0.openness == 0.0F && var0.oOpenness != 0.0F;
            var1.call(new Object[]{var0});
            if (!var0.shouldBeOpen && var5) {
               ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3)
                  .bridge$triggerRebuild(true);
            }
         }
      } else {
         var1.call(new Object[]{var0});
      }
   }
}
