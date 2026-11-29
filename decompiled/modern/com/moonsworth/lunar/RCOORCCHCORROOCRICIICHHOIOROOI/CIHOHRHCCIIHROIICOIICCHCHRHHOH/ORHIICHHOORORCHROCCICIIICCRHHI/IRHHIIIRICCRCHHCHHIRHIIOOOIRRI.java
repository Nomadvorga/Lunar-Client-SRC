package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.authlib.minecraft.SocialInteractionsService;
import com.mojang.realmsclient.gui.RealmsDataFetcher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler;
import net.minecraft.core.RegistryAccess_v1_18_2;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Minecraft.class})
public interface IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @Mutable
   @Accessor("playerSocialManager$v1_16_5")
   void bridge$setPlayerSocialManager$v1_16_5(PlayerSocialManager var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 9
   )
   @Mutable
   @Accessor("socialInteractionsService$v1_16_5")
   void bridge$setSocialInteractionsService$v1_16_5(SocialInteractionsService var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14
   )
   @Mutable
   @Accessor("realmsDataFetcher$v1_19_2")
   void bridge$setRealmsDataFetcher$v1_19_2(RealmsDataFetcher var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Mutable
   @Accessor("remoteFriendListUpdateHandler$v26_2")
   void bridge$setRemoteFriendListUpdateHandler$v26_2(RemoteFriendListUpdateHandler var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Invoker("addCustomNbtData$v1_16_1")
   ItemStack bridge$addCustomNbtData$v1_16_1(ItemStack var1, BlockEntity var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Invoker("addCustomNbtData$v1_19_3")
   void bridge$addCustomNbtData$v1_19_3(ItemStack var1, BlockEntity var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 27
   )
   @Invoker("addCustomNbtData$v1_20_5")
   void bridge$addCustomNbtData$v1_20_5(ItemStack var1, BlockEntity var2, RegistryAccess_v1_18_2 var3);
}
