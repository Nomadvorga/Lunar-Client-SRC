package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.websocket.analytics.v1.RecordPinnedServerInteractionRequest.InteractionType;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.Entry;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.OnlineServerEntry;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({JoinMultiplayerScreen.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI extends Screen implements IIRRCOIICHHCIOHHOOIOHIHIHHCHCR {
   @Shadow
   public Button deleteButton;
   @Shadow
   public Button editButton;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(Component var1) {
      super(var1);
   }

   @Unique
   private static boolean lunar$multiplayerOverlayActive() {
      com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var0 = com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC();
      return var0 != null
         && var0.IIOCHCORRRHHHCORRROCCIHCOIRHRC()
            == com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OIHICHCOORIRICCHCIOOICRHOOIIRC;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;drawCenteredString$v1_16_5(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"
      )},
      require = 0,
      expect = 0
   )
   private void lunar$hideMultiplayerTitle$v1_16_1(PoseStack var1, Font var2, Component var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (var3 != this.title || !lunar$multiplayerOverlayActive()) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 32
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawCenteredString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"
      )},
      require = 0,
      expect = 0
   )
   private void lunar$hideMultiplayerTitle$v1_20_0(GuiGraphics var1, Font var2, Component var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (var3 != this.title || !lunar$multiplayerOverlayActive()) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapOperation(
      method = {"init"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/layouts/HeaderAndFooterLayout;addTitleHeader$v1_20_5(Lnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/Font;)V"
      )},
      require = 0,
      expect = 0
   )
   private void lunar$hideMultiplayerTitle$v1_21_9(HeaderAndFooterLayout var1, Component var2, Font var3, Operation<Void> var4) {
      if (var2 != this.title || !lunar$multiplayerOverlayActive()) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapOperation(
      method = {"joinSelectedServer$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/multiplayer/JoinMultiplayerScreen;join(Lnet/minecraft/client/multiplayer/ServerData;)V",
         ordinal = 0
      )}
   )
   private void lunar$onJoinSelected(JoinMultiplayerScreen var1, ServerData var2, Operation<Void> var3) {
      if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var2)
         .bridge$isPinned()) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var2)
            .bridge$setPinnedClicked(true);
      }

      var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"setSelected$v1_16_1(Lnet/minecraft/client/gui/screens/multiplayer/ServerSelectionList$Entry;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$selectServer(Entry var1, CallbackInfo var2) {
      if (var1 instanceof OnlineServerEntry var3) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var3.getServerData();
         if (var4.bridge$isPinned()) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.RIIHOHIICRRORCOOOCIORHIHIHICOO()
               .ifPresent(var1x -> var1x.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, InteractionType.INTERACTION_TYPE_HOVER));
         }
      }
   }

   @Inject(
      method = {"onSelectedChange"},
      at = {@At("TAIL")}
   )
   private void lunar$updateButtons(CallbackInfo var1, @Local Entry var2) {
      if (var2 instanceof OnlineServerEntry var3) {
         IICORCHRCRCHRIRHCRRORIIRORCHCC var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HOCROHCHRORCRHRCCOIHHHRICRHCHR();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var3.getServerData();
         if (var5.bridge$isPinned()) {
            this.deleteButton.active = var4.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var5);
         }
      }
   }

   @WrapOperation(
      method = {"deleteCallback"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ServerList;remove(Lnet/minecraft/client/multiplayer/ServerData;)V"
      )}
   )
   private void lunar$onRemoveServer(ServerList var1, ServerData var2, Operation<Void> var3) {
      IICORCHRCRCHRIRHCRRORIIRORCHCC var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HOCROHCHRORCRHRCCOIHHHRICRHCHR();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var2;
      if (var5.bridge$isPinned()) {
         var4.CCCRIROROCORHRRIIOCIOHRCROIOHH(var5);
      }

      var3.call(new Object[]{var1, var2});
   }
}
