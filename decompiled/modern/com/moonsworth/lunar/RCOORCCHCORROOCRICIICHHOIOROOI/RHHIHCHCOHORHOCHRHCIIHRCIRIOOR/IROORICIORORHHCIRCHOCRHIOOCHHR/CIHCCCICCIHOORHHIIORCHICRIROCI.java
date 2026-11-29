package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.TooltipFlag.Default_v1_16_1;
import net.minecraft.world.item.TooltipFlag.Default_v1_19_3;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class CIHCCCICCIHOORHHIIORCHICRIROCI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @NotNull
   public static Default_v1_16_1 ICRRIHHCORHCCCICIIIRIIOHCCORHI() {
      boolean var0 = Minecraft.getInstance().options.advancedItemTooltips;
      return var0 ? Default_v1_16_1.ADVANCED : Default_v1_16_1.NORMAL;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @NotNull
   public static Default_v1_19_3 OHRHCRHCOICHHOIIIICIHROROCHCOC() {
      boolean var0 = Minecraft.getInstance().options.advancedItemTooltips;
      return var0 ? TooltipFlag.ADVANCED$v1_19_3 : TooltipFlag.NORMAL$v1_19_3;
   }

   public static List<Component> RHCIRCIHHHIORORHORCHCOIHCRHRHR(ItemStack var0, Level var1, Player var2) {
      List var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         TooltipContext var4 = TooltipContext.of(Minecraft.getInstance().level);
         var3 = var0.getTooltipLines$v1_20_5(var4, Minecraft.getInstance().player, OHRHCRHCOICHHOIIIICIHROROCHCOC());
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         var3 = var0.getTooltipLines$v1_16_1(Minecraft.getInstance().player, OHRHCRHCOICHHOIIIICIHROROCHCOC());
      } else {
         var3 = var0.getTooltipLines$v1_16_1(Minecraft.getInstance().player, ICRRIHHCORHCCCICIIIRIIOHCCORHI());
      }

      return var3;
   }
}
