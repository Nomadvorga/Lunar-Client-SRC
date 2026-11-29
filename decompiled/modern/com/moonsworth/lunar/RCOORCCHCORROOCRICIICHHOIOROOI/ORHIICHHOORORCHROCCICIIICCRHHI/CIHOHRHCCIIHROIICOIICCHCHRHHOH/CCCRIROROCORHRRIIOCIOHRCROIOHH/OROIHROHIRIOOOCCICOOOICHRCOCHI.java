package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.LoadingDotsText;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.Entry;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI extends Entry implements AutoCloseable {
   public Minecraft minecraft = Minecraft.getInstance();
   private static final Component RORHIIOCROHCCROHHHCRCHRICCRHOI = (Component)CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
      com.moonsworth.lunar.lib.adventure.text.Component.text("Hosted Worlds")
   );

   public boolean matches$v1_21_9(Entry var1) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public void join$v1_21_9() {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   public void render$v1_16_1(@NotNull PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6) {
         this.minecraft
            .font
            .draw$v1_16_1(
               var1,
               RORHIIOCROHCCROHHHCRCHRICCRHOI,
               (float)this.minecraft.screen$v1_16_1.width / 2.0F - (float)this.minecraft.font.width(RORHIIOCROHCCROHHHCRCHRICCRHOI) / 2.0F,
               (float)var3 + (float)var6 / 2.0F - 2.0F,
               -1
            );
      } else {
         this.minecraft
            .font
            .draw$v1_16_5(
               var1,
               RORHIIOCROHCCROHHHCRCHRICCRHOI,
               (float)this.minecraft.screen$v1_16_1.width / 2.0F - (float)this.minecraft.font.width(RORHIIOCROHCCROHHHCRCHRICCRHOI) / 2.0F,
               (float)var3 + (float)var6 / 2.0F - 2.0F,
               -1
            );
      }

      String var11;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         var11 = LoadingDotsText.get(Util.getMillis());
      } else {
         switch ((int)(Util.getMillis() / 300L % 4L)) {
            case 0:
            default:
               var11 = "O o o";
               break;
            case 1:
            case 3:
               var11 = "o O o";
               break;
            case 2:
               var11 = "o o O";
         }
      }

      this.minecraft
         .font
         .draw$v1_16_1(
            var1,
            var11,
            (float)this.minecraft.screen$v1_16_1.width / 2.0F - (float)this.minecraft.font.width(var11) / 2.0F,
            (float)var3 + (float)var6 / 2.0F + 9.0F - 2.0F,
            -8355712
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public Component getNarration() {
      return ServerSelectionList.SCANNING_LABEL$v1_16_5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 32
   )
   public void render$v1_20_0(GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
      var1.drawCenteredString(this.minecraft.font, RORHIIOCROHCCROHHHCRCHRICCRHOI, this.minecraft.screen$v1_16_1.width / 2, var3 + var6 / 2 - 2, -1);
      var1.drawCenteredString(
         this.minecraft.font, LoadingDotsText.get(Util.getMillis()), this.minecraft.screen$v1_16_1.width / 2, var3 + var6 / 2 + 9 - 2, -8355712
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   public void renderContent$v1_21_9(GuiGraphics var1, int var2, int var3, boolean var4, float var5) {
      var1.drawCenteredString(
         this.minecraft.font,
         RORHIIOCROHCCROHHHCRCHRICCRHOI,
         this.minecraft.screen$v1_16_1.width / 2,
         this.getContentY$v1_21_9() + this.getContentHeight$v1_21_9() / 2 - 2,
         -1
      );
      var1.drawCenteredString(
         this.minecraft.font,
         LoadingDotsText.get(Util.getMillis()),
         this.minecraft.screen$v1_16_1.width / 2,
         this.getContentY$v1_21_9() + this.getContentHeight$v1_21_9() / 2 + 9 - 2,
         -8355712
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public void extractContent$v26_1(GuiGraphicsExtractor var1, int var2, int var3, boolean var4, float var5) {
      Screen var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1;
      var1.centeredText(
         this.minecraft.font, RORHIIOCROHCCROHHHCRCHRICCRHOI, var6.width / 2, this.getContentY$v1_21_9() + this.getContentHeight$v1_21_9() / 2 - 2, -1
      );
      var1.centeredText(
         this.minecraft.font,
         LoadingDotsText.get(Util.getMillis()),
         var6.width / 2,
         this.getContentY$v1_21_9() + this.getContentHeight$v1_21_9() / 2 + 9 - 2,
         -8355712
      );
   }

   @Override
   public void close() {
   }

   public void updateNarration(@NotNull NarrationElementOutput var1) {
   }
}
