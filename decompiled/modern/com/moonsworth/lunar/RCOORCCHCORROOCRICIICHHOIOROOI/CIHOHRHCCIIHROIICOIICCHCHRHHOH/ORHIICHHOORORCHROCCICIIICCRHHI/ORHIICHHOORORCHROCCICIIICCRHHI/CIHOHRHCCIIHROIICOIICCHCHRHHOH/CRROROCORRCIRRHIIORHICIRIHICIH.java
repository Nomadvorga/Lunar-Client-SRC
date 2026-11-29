package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Button.OnTooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public record CRROROCORRCIRRHIIORHICIRIHICIH() implements OnTooltip {
   private final Screen CRCORRHRCHOOORHCHRIHORRROOHORR;
   private final Component IIHIIRCCIIIRIOICORRICRCRCHRIHO;

   public CRROROCORRCIRRHIIORHICIRIHICIH(Screen var1, Component var2) {
      this.CRCORRHRCHOOORHCHRIHORRROOHORR = var1;
      this.IIHIIRCCIIIRIOICORRICRCRCHRIHO = var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   public void onTooltip(Button var1, PoseStack var2, int var3, int var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         this.CRCORRHRCHOOORHCHRIHORRROOHORR.renderTooltip$v1_16_5(var2, this.IIHIIRCCIIIRIOICORRICRCRCHRIHO, var3, var4);
      } else {
         this.CRCORRHRCHOOORHCHRIHORRROOHORR.renderTooltip$v1_16_1(var2, this.IIHIIRCCIIIRIOICORRICRCRCHRIHO, var3, var4);
      }
   }

   public Screen OCRCICCRCCCROCOHCRHCOROCRIIICH() {
      return this.CRCORRHRCHOOORHCHRIHORRROOHORR;
   }

   public Component CHCCICIHRICIHROCIHRHIIRHROOIRI() {
      return this.IIHIIRCCIIIRIOICORRICRCRCHRIHO;
   }
}
