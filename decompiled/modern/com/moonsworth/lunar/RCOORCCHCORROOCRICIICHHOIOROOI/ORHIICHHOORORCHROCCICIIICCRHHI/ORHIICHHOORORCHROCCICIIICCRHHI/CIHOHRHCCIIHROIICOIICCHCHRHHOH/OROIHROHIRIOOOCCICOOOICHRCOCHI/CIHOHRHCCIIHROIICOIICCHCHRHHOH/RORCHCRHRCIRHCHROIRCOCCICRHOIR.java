package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReceiver;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.lunarclient.apollo.module.serverlink.ServerLinkModule;
import com.lunarclient.apollo.module.serverlink.pausemenu.ModernServerLinkPlacement;
import com.mojang.blaze3d.Blaze3D;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.net.URI;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Widget;
import net.minecraft.client.gui.components.Button.Builder;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.layouts.GridLayout.RowHelper;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.util.Util;
import net.minecraft.world.level.storage.DataVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PauseScreen.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR extends Screen {
   @Shadow
   public static Button openLinkButton$v1_21_0(Screen var0, Component var1, URI var2) {
      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @ModifyConstant(
      method = {"createPauseMenu"},
      allow = 1,
      constant = {@Constant(
         intValue = 50
      )}
   )
   private int lunar$changePadding(int var1) {
      return var1 - 24;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({14})
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      index = 1
   )
   private int lunar$shiftUpwards(int var1) {
      return var1 - 24;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.shareToLan"}
         )
      )}
   )
   private Component lunar$replaceShareToLan_v1_16_1(Component var1) {
      boolean var2 = !this.minecraft.hasSingleplayerServer();
      return var2 ? this.lunar$lunarOptionsText() : lunar$hostWorldText();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.shareToLan"}
         )
      )}
   )
   private OnPress lunar$replaceShareToLan_v1_16_1(OnPress var1) {
      boolean var2 = !this.minecraft.hasSingleplayerServer();
      return var2 ? this.lunar$lunarOptions() : this.lunar$hostWorld();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/server/IntegratedServer;isPublished()Z"
      )}
   )
   private boolean lunar$dontShowPlayerReportingInHostedWorld(boolean var1) {
      return var1 && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().IIIRICICIHOROCIHRHRIRCICIROCRC();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapOperation(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/layouts/LinearLayout;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;",
         ordinal = 3
      )}
   )
   private LayoutElement lunar$dontShowPlayerReportingInHostedWorld$v26_2(LinearLayout var1, LayoutElement var2, Operation<LayoutElement> var3) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().IIIRICICIHOROCIHRHRIRCICIROCRC()
         ? (LayoutElement)var3.call(new Object[]{var1, var2})
         : null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 13
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;hasSingleplayerServer()Z"
      )}
   )
   private boolean lunar$alwaysActivateButton_1(Minecraft var1) {
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 13
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/server/IntegratedServer;isPublished()Z"
      )}
   )
   private boolean lunar$alwaysActivateButton_2(IntegratedServer var1) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({14})
   @ModifyArg(
      method = {"createPauseMenu"},
      index = 1,
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.returnToMenu"}
         )
      )}
   )
   private int lunar$shiftDisconnectButtonAndAddLunarOptionsButton_v1_19_2(int var1) {
      Button var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.width / 2 + 4, this.height / 4 + 96 + -16, 98, 20, this.lunar$lunarOptionsText(), this.lunar$lunarOptions());
      this.renderables$v1_17_0.add((Widget)var2);
      this.addWidget((GuiEventListener)((NarratableEntry)var2));
      return var1 + 24;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({15})
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_3(Lnet/minecraft/client/gui/components/AbstractWidget;)Lnet/minecraft/client/gui/components/AbstractWidget;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;OPTIONS$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private AbstractWidget lunar$holdOptionsButton_v1_19_3(RowHelper var1, AbstractWidget var2, @Share("button") LocalRef<Object> var3) {
      var3.set(var2);
      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 39
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;OPTIONS$v1_19_3:Lnet/minecraft/network/chat/Component;",
            opcode = 178,
            ordinal = 0
         )
      )}
   )
   private LayoutElement lunar$holdOptionsButton_v1_19_4(RowHelper var1, LayoutElement var2, @Share("button") LocalRef<Object> var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHCOHCICCORIIRCIRIORIICICHOIRC.bridge$setMultiPlayerOptions$v26_2(
            lunar$hostWorldText()
         );
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHCOHCICCORIIRCIRIORIICICHOIRC.bridge$setShareToLan$v1_19_3(
            lunar$hostWorldText()
         );
      }

      var3.set(var2);
      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;I)Lnet/minecraft/client/gui/layouts/LayoutElement;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;OPTIONS$v1_19_3:Lnet/minecraft/network/chat/Component;",
            opcode = 178,
            ordinal = 1
         )
      )}
   )
   private LayoutElement lunar$holdOptionsButton$v26_2(RowHelper var1, LayoutElement var2, int var3, @Share("button") LocalRef<Object> var4) {
      ((Button)var2).width = 98;
      var4.set(var2);
      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 15
   )
   @Inject(
      method = {"createPauseMenu"},
      at = {@At("HEAD")}
   )
   private void lunar$holdOptionsButton_v1_19_3(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHCOHCICCORIIRCIRIORIICICHOIRC.bridge$setShareToLan$v1_19_3(
         lunar$hostWorldText()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({15})
   @ModifyReceiver(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_3(Lnet/minecraft/client/gui/components/AbstractWidget;I)Lnet/minecraft/client/gui/components/AbstractWidget;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;DISCONNECT:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private RowHelper lunar$addLunarOptionsButton_v1_19_3(RowHelper var1, AbstractWidget var2, int var3, @Share("button") LocalRef<Object> var4) {
      Button var5 = new Builder(this.lunar$lunarOptionsText(), this.lunar$lunarOptions()).width(98).build();
      var1.addChild$v1_19_3(Objects.requireNonNull((AbstractWidget)var4.get()));
      var1.addChild$v1_19_3(var5);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 38
   )
   @ModifyReceiver(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;I)Lnet/minecraft/client/gui/layouts/LayoutElement;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;DISCONNECT:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private RowHelper lunar$addLunarOptionsButton_v1_19_4(RowHelper var1, LayoutElement var2, int var3, @Share("button") LocalRef<Object> var4) {
      Button var5 = new Builder(this.lunar$lunarOptionsText(), this.lunar$lunarOptions()).width(98).build();
      var1.addChild$v1_19_4(Objects.requireNonNull((LayoutElement)var4.get()));
      var1.addChild$v1_19_4((LayoutElement)var5);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyReceiver(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;I)Lnet/minecraft/client/gui/layouts/LayoutElement;"
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/network/chat/CommonComponents;disconnectButtonLabel$v1_21_6(Z)Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private RowHelper lunar$addLunarOptionsButton$v26_2(RowHelper var1, LayoutElement var2, int var3, @Share("button") LocalRef<Object> var4) {
      Button var5 = new Builder(this.lunar$lunarOptionsText(), this.lunar$lunarOptions()).width(98).build();
      var1.addChild$v1_19_4(Objects.requireNonNull((LayoutElement)var4.get()));
      var1.addChild$v1_19_4((LayoutElement)var5);
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 38
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;openScreenButton$v1_19_3(Lnet/minecraft/network/chat/Component;Ljava/util/function/Supplier;)Lnet/minecraft/client/gui/components/Button;"
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/Minecraft;hasSingleplayerServer()Z"
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;PLAYER_REPORTING$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )},
      index = 1
   )
   private Supplier<Screen> lunar$replaceOpenToLan(Supplier<Screen> var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHCOHCICCORIIRCIRIORIICICHOIRC.bridge$setPlayerReporting$v1_19_3(
         (Component)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().IIIRICICIHOROCIHRHRIRCICIROCRC()
            ? lunar$hostWorldText()
            : Component.translatable$v1_19_pre("menu.playerReporting"))
      );
      return () -> (Screen)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               new com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
                  "hostedWorldSettings"
               )
            );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;openScreenButton$v1_19_3(Lnet/minecraft/network/chat/Component;Ljava/util/function/Supplier;)Lnet/minecraft/client/gui/components/Button;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;MULTIPLAYER_OPTIONS$v26_2:Lnet/minecraft/network/chat/Component;",
            opcode = 178
         ),
         to = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/network/chat/CommonComponents;disconnectButtonLabel$v1_21_6(Z)Lnet/minecraft/network/chat/Component;"
         )
      )},
      index = 1
   )
   private Supplier<Screen> lunar$replaceOpenToLan$v26_2(Supplier<Screen> var1) {
      return () -> (Screen)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               new com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
                  "hostedWorldSettings"
               )
            );
   }

   @Unique
   private Component lunar$lunarOptionsText() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("Lunar Options...");
   }

   @Unique
   private static Component lunar$hostWorldText() {
      boolean var0 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().ICROROHCOOCIRHIRRHIRHHCROIIHHH() != null;
      String var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OICHORHOCRIRIORIHIOOIICIHRCROC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.components", var0 ? "hostingOptions" : "hostWorldButton", new Object[0]);
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII(var1);
   }

   @Unique
   private OnPress lunar$lunarOptions() {
      return var0 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$displayScreen(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     new com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen()
                     )
                  )
            );
   }

   @Unique
   private OnPress lunar$hostWorld() {
      return var0 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$displayScreen(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     new com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
                        "hostedWorldSettings"
                     )
                  )
            );
   }

   @Unique
   private boolean lunar$replaceWithServerLinks(ModernServerLinkPlacement var1) {
      return lunar$activeModernPlacement() == var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 23
   )
   @WrapOperation(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;openScreenButton$v1_19_3(Lnet/minecraft/network/chat/Component;Ljava/util/function/Supplier;)Lnet/minecraft/client/gui/components/Button;"
      )}
   )
   private Button lunar$replaceMenuButtonWithServerLinks(PauseScreen var1, Component var2, Supplier<Screen> var3, Operation<Button> var4) {
      boolean var5 = var2 == PauseScreen.ADVANCEMENTS$v1_19_3 && this.lunar$replaceWithServerLinks(ModernServerLinkPlacement.REPLACE_ACHIEVEMENTS);
      boolean var6 = var2 == PauseScreen.STATS$v1_19_3 && this.lunar$replaceWithServerLinks(ModernServerLinkPlacement.REPLACE_STATISTICS);
      return !var5 && !var6
         ? (Button)var4.call(new Object[]{var1, var2, var3})
         : Button.builder$v1_19_3(lunar$serverLinksText(var2), this.lunar$serverLinks()).width(98).build();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=gui.advancements"}
         )
      )}
   )
   private Component lunar$replaceAdvancementsText_v1_16_1(Component var1) {
      boolean var2 = this.lunar$replaceWithServerLinks(ModernServerLinkPlacement.REPLACE_ACHIEVEMENTS);
      return var2 ? lunar$serverLinksText(var1) : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=gui.advancements"}
         )
      )}
   )
   private OnPress lunar$replaceAdvancements_v1_16_1(OnPress var1) {
      boolean var2 = this.lunar$replaceWithServerLinks(ModernServerLinkPlacement.REPLACE_ACHIEVEMENTS);
      return var2 ? this.lunar$serverLinks() : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=gui.stats"}
         )
      )}
   )
   private Component lunar$replaceStatisticsText_v1_16_1(Component var1) {
      boolean var2 = this.lunar$replaceWithServerLinks(ModernServerLinkPlacement.REPLACE_STATISTICS);
      return var2 ? lunar$serverLinksText(var1) : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=gui.stats"}
         )
      )}
   )
   private OnPress lunar$replaceStatistics_v1_16_1(OnPress var1) {
      boolean var2 = this.lunar$replaceWithServerLinks(ModernServerLinkPlacement.REPLACE_STATISTICS);
      return var2 ? this.lunar$serverLinks() : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({14})
   @ModifyArg(
      method = {"createPauseMenu"},
      index = 2,
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.sendFeedback"}
         )
      )}
   )
   private int lunar$growGiveFeedback_v1_19_2(int var1) {
      return 204;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({14})
   @ModifyArg(
      method = {"createPauseMenu"},
      index = 1,
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.options"}
         )
      )}
   )
   private int lunar$moveOptionsDown(int var1) {
      return var1 + 24;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({14})
   @ModifyArg(
      method = {"createPauseMenu"},
      index = 1,
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.reportBugs"}
         )
      )}
   )
   private int lunar$moveReportBugsY(int var1) {
      return var1 + 24;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({14})
   @ModifyArg(
      method = {"createPauseMenu"},
      index = 0,
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.reportBugs"}
         )
      )}
   )
   private int lunar$moveReportBugsX(int var1) {
      return var1 - 106;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.sendFeedback"}
         )
      )}
   )
   private Component lunar$replaceGiveFeedback_v1_16_1(Component var1) {
      return lunar$multiplayerText();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.sendFeedback"}
         )
      )}
   )
   private OnPress lunar$replaceGiveFeedback_v1_16_1(OnPress var1) {
      return lunar$multiplayer();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 23
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;openLinkButton$v1_19_3(Lnet/minecraft/network/chat/Component;Ljava/lang/String;)Lnet/minecraft/client/gui/components/Button;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;SEND_FEEDBACK$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private Button lunar$replaceGiveFeedback_v1_19_3(PauseScreen var1, Component var2, String var3) {
      return new Builder(lunar$multiplayerText(), lunar$multiplayer()).width(204).build();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 38
   )
   @Redirect(
      method = {"addFeedbackButtons$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;openLinkButton$v1_21_0(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/network/chat/Component;Ljava/net/URI;)Lnet/minecraft/client/gui/components/Button;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;SEND_FEEDBACK$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private static Button lunar$replaceGiveFeedback_v1_21(Screen var0, Component var1, URI var2) {
      return new Builder(lunar$multiplayerText(), lunar$multiplayer()).width(204).build();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;",
         shift = Shift.AFTER
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;STATS$v1_19_3:Lnet/minecraft/network/chat/Component;",
            opcode = 178
         )
      )}
   )
   private static void lunar$addMultiPlayer$v26_2(CallbackInfo var0, @Local RowHelper var1) {
      var1.addChild$v1_19_4((LayoutElement)new Builder(lunar$multiplayerText(), lunar$multiplayer()).width(204).build(), 2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 38
   )
   @Redirect(
      method = {"addFeedbackSubscreenAndCustomDialogButtons$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
      )}
   )
   private LayoutElement lunar$addFeedbackSubscreenAndCustomDialogButtons(RowHelper var1, LayoutElement var2) {
      LayoutElement var3 = (LayoutElement)new Builder(lunar$multiplayerText(), lunar$multiplayer()).width(204).build();
      return var1.addChild$v1_19_4(var3, 2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 29
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;openScreenButton$v1_19_3(Lnet/minecraft/network/chat/Component;Ljava/util/function/Supplier;)Lnet/minecraft/client/gui/components/Button;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;FEEDBACK_SUBSCREEN$v1_21_0:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private Button lunar$replaceFeedbackSubscreen_v1_21(PauseScreen var1, Component var2, Supplier var3) {
      return new Builder(lunar$multiplayerText(), lunar$multiplayer()).width(204).build();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({15})
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_3(Lnet/minecraft/client/gui/components/AbstractWidget;)Lnet/minecraft/client/gui/components/AbstractWidget;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;SEND_FEEDBACK$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private AbstractWidget lunar$makeGiveFeedbackFullWidth_v1_19_3(RowHelper var1, AbstractWidget var2) {
      return var1.addChild$v1_19_3(var2, 2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 23
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;SEND_FEEDBACK$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private LayoutElement lunar$makeGiveFeedbackFullWidth_v1_19_4(RowHelper var1, LayoutElement var2) {
      return var1.addChild$v1_19_4(var2, 2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 38
   )
   @Redirect(
      method = {"addFeedbackButtons$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;SEND_FEEDBACK$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private static LayoutElement lunar$makeGiveFeedbackFullWidth_v1_21_0(RowHelper var0, LayoutElement var1) {
      return var0.addChild$v1_19_4(var1, 2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 29
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;FEEDBACK_SUBSCREEN$v1_21_0:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private LayoutElement lunar$makeSendFeedbackFullWidth_v1_21_0(RowHelper var1, LayoutElement var2) {
      return var1.addChild$v1_19_4(var2, 2);
   }

   @Unique
   private static Component lunar$multiplayerText() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("menu.multiplayer");
   }

   @Unique
   private static OnPress lunar$multiplayer() {
      return var0 -> {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            OHOICORIHCIHIRCCHHCIRHIIICOOIH var1 = (OHOICORIHCIHIRCCHHCIRHIIICOOIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  OHOICORIHCIHIRCCHHCIRHIIICOOIH.class,
                  () -> new OHOICORIHCIHIRCCHHCIRHIIICOOIH(
                        () -> Minecraft.getInstance().gui.setScreen$v26_2(new JoinMultiplayerScreen(Minecraft.getInstance().gui.screen$v26_2))
                     )
               );
            if (var1 != null && !var1.isCancelled()) {
               Minecraft.getInstance().gui.setScreen$v26_2(new JoinMultiplayerScreen(Minecraft.getInstance().gui.screen$v26_2));
            }
         } else {
            OHOICORIHCIHIRCCHHCIRHIIICOOIH var2 = (OHOICORIHCIHIRCCHHCIRHIIICOOIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  OHOICORIHCIHIRCCHHCIRHIIICOOIH.class,
                  () -> new OHOICORIHCIHIRCCHHCIRHIIICOOIH(
                        () -> Minecraft.getInstance().setScreen$v1_16_1(new JoinMultiplayerScreen(Minecraft.getInstance().screen$v1_16_1))
                     )
               );
            if (var2 != null && !var2.isCancelled()) {
               Minecraft.getInstance().setScreen$v1_16_1(new JoinMultiplayerScreen(Minecraft.getInstance().screen$v1_16_1));
            }
         }
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 23
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/DataVersion;isSideSeries()Z"
      )}
   )
   private boolean lunar$forceEnableBugReports$v1_19(DataVersion var1) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 38
   )
   @Redirect(
      method = {"addFeedbackButtons$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/DataVersion;isSideSeries()Z"
      )}
   )
   private static boolean lunar$forceEnableBugReports$v1_21(DataVersion var0) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/DataVersion;isSideSeries()Z"
      )}
   )
   private static boolean lunar$forceEnableBugReports$v26_2(DataVersion var0) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.reportBugs"}
         )
      )}
   )
   private OnPress lunar$replaceReportBugs_v1_16_1(OnPress var1) {
      return this.lunar$replaceReportBugsClick();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.reportBugs"}
         )
      )}
   )
   private Component lunar$replaceReportBugsText_v1_16_1(Component var1) {
      return lunar$replaceReportBugsText(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 23
   )
   @Redirect(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;openLinkButton$v1_19_3(Lnet/minecraft/network/chat/Component;Ljava/lang/String;)Lnet/minecraft/client/gui/components/Button;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;REPORT_BUGS$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private Button lunar$replaceReportBugs_v1_19_3(PauseScreen var1, Component var2, String var3) {
      return this.lunar$replaceReportBugsButton(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 38
   )
   @Redirect(
      method = {"addFeedbackButtons$v1_21_0"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;openLinkButton$v1_21_0(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/network/chat/Component;Ljava/net/URI;)Lnet/minecraft/client/gui/components/Button;"
      )},
      slice = {@Slice(
         from = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/screens/PauseScreen;REPORT_BUGS$v1_19_3:Lnet/minecraft/network/chat/Component;"
         )
      )}
   )
   private static Button lunar$replaceReportBugs_v1_21(Screen var0, Component var1, URI var2) {
      var1 = lunar$supportText(var1);
      return openLinkButton$v1_21_0(var0, var1, new URI("https://support.lunarclient.com"));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/PauseScreen;getCustomAdditions$v1_21_6()Ljava/util/Optional;"
      )}
   )
   private static Optional<? extends Holder<Dialog>> lunar$replaceReportBugs$v26_2(
      PauseScreen var0, Operation<Optional<? extends Holder<Dialog>>> var1, @Local RowHelper var2
   ) {
      Optional var3 = (Optional)var1.call(new Object[]{var0});
      if (var3.isEmpty()) {
         Component var4 = lunar$supportText(null);
         if (var4 != null) {
            Builder var5 = Button.builder$v1_19_3(var4, ConfirmLinkScreen.confirmLink$v1_21_0(var0, new URI("https://support.lunarclient.com")));
            if (var0.minecraft.hasSingleplayerServer()) {
               var2.addChild$v1_19_4((LayoutElement)var5.width(98).build());
            } else {
               var2.addChild$v1_19_4((LayoutElement)var5.width(204).build(), 2);
            }
         }
      }

      return var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"createPauseMenu"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;level:Lnet/minecraft/client/multiplayer/ClientLevel;"
      )}
   )
   private void lunar$addLunarButtons$v26_3(CallbackInfo var1, @Local RowHelper var2) {
      var2.addChild$v1_19_4((LayoutElement)Button.builder$v1_19_3(this.lunar$lunarOptionsText(), this.lunar$lunarOptions()).width(98).build());
      if (this.minecraft.hasSingleplayerServer()) {
         var2.addChild$v1_19_4((LayoutElement)Button.builder$v1_19_3(lunar$hostWorldText(), this.lunar$hostWorld()).width(98).build());
      } else {
         Component var3 = lunar$supportText(null);
         if (var3 != null) {
            Builder var4 = Button.builder$v1_19_3(var3, ConfirmLinkScreen.confirmLink$v1_21_0(this, new URI("https://support.lunarclient.com")));
            var2.addChild$v1_19_4((LayoutElement)var4.width(98).build());
         }
      }
   }

   @Unique
   private static ModernServerLinkPlacement lunar$activeModernPlacement() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerLinkModule.class)
         .map(var0 -> (ORIRROORIIOOHHOHRIHCCRRHIORIOI)var0)
         .filter(var0 -> !var0.OHRCHICIRCCHCIRHORHRHHOIOOOOIR().isEmpty())
         .<ModernServerLinkPlacement>map(ORIRROORIIOOHHOHRIHCCRRHIORIOI::OOOCHHIHCRHOIRRHCICHIIIIOHCHIC)
         .orElse(null);
   }

   @Unique
   private static boolean lunar$serverLinksOnReportBugs() {
      return lunar$activeModernPlacement() == ModernServerLinkPlacement.REPLACE_REPORT_BUGS;
   }

   @Unique
   private static Component lunar$replaceReportBugsText(Component var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null) {
         return var0;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
         return lunar$serverLinksOnReportBugs() ? lunar$serverLinksText(var0) : lunar$supportText(var0);
      } else {
         return lunar$supportText(var0);
      }
   }

   @Unique
   private static Component lunar$serverLinksText(Component var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null) {
         return var0;
      } else {
         String var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OICHORHOCRIRIORIHIOOIICIHRCROC()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.apollo.serverLinks", "title", new Object[0]);
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .HOHCICRCRCCOIHRHIRCRROIORCCHII(var1);
      }
   }

   @Unique
   private static Component lunar$supportText(Component var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null) {
         return var0;
      } else {
         String var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OICHORHOCRIRIORIHIOOIICIHRCROC()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.components", "reportABug", new Object[0]);
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .HOHCICRCRCCOIHRHIRCRROIORCCHII(var1);
      }
   }

   @Unique
   private OnPress lunar$replaceReportBugsClick() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
         return lunar$serverLinksOnReportBugs() ? this.lunar$serverLinks() : this.lunar$support();
      } else {
         return this.lunar$support();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 23
   )
   @Unique
   private Button lunar$replaceReportBugsButton(Component var1) {
      return lunar$serverLinksOnReportBugs()
         ? Button.builder$v1_19_3(lunar$serverLinksText(var1), this.lunar$serverLinks()).width(98).build()
         : Button.builder$v1_19_3(lunar$supportText(var1), this.lunar$support()).width(98).build();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @Unique
   private OnPress lunar$serverLinks() {
      return var1 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$displayScreen(
               (CRORHCOICCROICICCIOHROHOCIROOR)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                  .RCOORCCHCORROOCRICIICHHOIOROOI((CRORHCOICCROICICCIOHROHOCIROOR)this)
            );
   }

   @Unique
   private OnPress lunar$support() {
      return var1 -> {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            this.minecraft.gui.setScreen$v26_2(ConfirmLinkScreen.newInstance$v26_3(var1x -> {
               if (var1x) {
                  Blaze3D.openUri$v26_3(URI.create("https://support.lunarclient.com"));
               }

               this.minecraft.gui.setScreen$v26_2(this);
            }, URI.create("https://support.lunarclient.com"), true));
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
            this.minecraft.gui.setScreen$v26_2(ConfirmLinkScreen.newInstance$v1_16_1(var1x -> {
               if (var1x) {
                  Util.getPlatform$v1_21_11().openUri$v1_21_11("https://support.lunarclient.com");
               }

               this.minecraft.gui.setScreen$v26_2(this);
            }, "https://support.lunarclient.com", true));
         } else {
            this.minecraft.setScreen$v1_16_1(ConfirmLinkScreen.newInstance$v1_16_1(var1x -> {
               if (var1x) {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                     Util.getPlatform$v1_21_11().openUri$v1_21_11("https://support.lunarclient.com");
                  } else {
                     Util.getPlatform$v1_16_1().openUri("https://support.lunarclient.com");
                  }
               }

               this.minecraft.setScreen$v1_16_1(this);
            }, "https://support.lunarclient.com", true));
         }
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @ModifyArg(
      method = {"createPauseMenu"},
      at = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/client/gui/components/Button;<init>(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)V"
      )},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=menu.returnToMenu"}
         )
      )}
   )
   private OnPress lunar$smartDisconnect$v1_16_1(OnPress var1) {
      return var2 -> this.lunar$smartDisconnect(() -> var1.onPress(var2)).run();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @ModifyArg(
      method = {"lambda$createPauseMenu$5$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/chat/report/ReportingContext;draftReportHandled$v1_19_3(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;Ljava/lang/Runnable;Z)V"
      )}
   )
   private Runnable lunar$smartDisconnect$v1_19_3(Runnable var1) {
      return this.lunar$smartDisconnect(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 23
   )
   @ModifyArg(
      method = {"lambda$createPauseMenu$6$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/chat/report/ReportingContext;draftReportHandled$v1_19_3(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;Ljava/lang/Runnable;Z)V"
      )}
   )
   private Runnable lunar$smartDisconnect$v1_20_5(Runnable var1) {
      return this.lunar$smartDisconnect(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 29
   )
   @ModifyArg(
      method = {"lambda$createPauseMenu$8$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/chat/report/ReportingContext;draftReportHandled$v1_19_3(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;Ljava/lang/Runnable;Z)V"
      )}
   )
   private Runnable lunar$smartDisconnect$v1_21_0(Runnable var1) {
      return this.lunar$smartDisconnect(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @ModifyArg(
      method = {"lambda$createPauseMenu$7$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/chat/report/ReportingContext;draftReportHandled$v1_19_3(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;Ljava/lang/Runnable;Z)V"
      )}
   )
   private Runnable lunar$smartDisconnect$v1_21_6(Runnable var1) {
      return this.lunar$smartDisconnect(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyArg(
      method = {"lambda$createPauseMenu$6$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/chat/report/ReportingContext;draftReportHandled$v1_19_3(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;Ljava/lang/Runnable;Z)V"
      )}
   )
   private Runnable lunar$smartDisconnect$v26_1(Runnable var1) {
      return this.lunar$smartDisconnect(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyArg(
      method = {"lambda$createPauseMenu$11$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/chat/report/ReportingContext;draftReportHandled$v1_19_3(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;Ljava/lang/Runnable;Z)V"
      )}
   )
   private Runnable lunar$smartDisconnect$v26_2(Runnable var1) {
      return this.lunar$smartDisconnect(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @ModifyArg(
      method = {"lambda$createPauseMenu$10$v1_19_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/chat/report/ReportingContext;draftReportHandled$v1_19_3(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;Ljava/lang/Runnable;Z)V"
      )}
   )
   private Runnable lunar$smartDisconnect$v26_3(Runnable var1) {
      return this.lunar$smartDisconnect(var1);
   }

   @Unique
   private Runnable lunar$smartDisconnect(Runnable var1) {
      OHOICORIHCIHIRCCHHCIRHIIICOOIH var2 = (OHOICORIHCIHIRCCHHCIRHIIICOOIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOICORIHCIHIRCCHHCIRHIIICOOIH.class, () -> new OHOICORIHCIHIRCCHHCIRHIIICOOIH(var1));
      return var2 != null && var2.isCancelled() ? () -> {
      } : var1;
   }
}
