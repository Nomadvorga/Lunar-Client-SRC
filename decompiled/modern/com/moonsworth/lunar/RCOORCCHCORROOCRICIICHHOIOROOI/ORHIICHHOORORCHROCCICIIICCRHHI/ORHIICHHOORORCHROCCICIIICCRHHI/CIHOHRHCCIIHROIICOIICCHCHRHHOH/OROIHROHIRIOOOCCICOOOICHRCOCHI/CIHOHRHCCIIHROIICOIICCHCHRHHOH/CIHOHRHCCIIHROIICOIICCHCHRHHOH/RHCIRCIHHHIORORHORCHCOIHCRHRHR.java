package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.websocket.hostedworld.v1.JoinHostedWorldRequest.Source;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.HCICOOROOIHHHHOCICIHRORRHCIRHC;
import com.moonsworth.lunar.client.util.HOHIHIIOOCICCHCHRCOIRRHIHICOHO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.Entry;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.server.LanServer;
import net.minecraft.client.server.LanServerDetection.LanServerList;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({JoinMultiplayerScreen.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends Screen {
   @Shadow
   public ServerSelectionList serverSelectionList;
   @Shadow
   public Button selectButton$v1_16_1;
   @Shadow
   public Button joinButton$v26_3;
   @Shadow
   public LanServerList lanServerList;
   @Final
   @Shadow
   public Screen lastScreen;
   @Shadow
   public Button editButton;
   @Shadow
   public Button deleteButton;
   @Unique
   private com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$scanner;

   @Inject(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/multiplayer/ServerSelectionList;updateOnlineServers(Lnet/minecraft/client/multiplayer/ServerList;)V"
      )}
   )
   private void lunar$startScanningHostedWorlds(CallbackInfo var1) {
      this.lunar$scanner = new com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      this.lunar$scanner.start();
   }

   @Inject(
      method = {"removed"},
      at = {@At("HEAD")}
   )
   private void lunar$stopScanningHostedWorlds(CallbackInfo var1) {
      if (this.lunar$scanner != null) {
         this.lunar$scanner.interrupt();
         this.lunar$scanner = null;
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$doNotTickIfLanNull(CallbackInfo var1) {
      if (this.lanServerList == null) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @ModifyExpressionValue(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/server/LanServerDetection$LanServerList;takeDirtyServers$v1_19_3()Ljava/util/List;"
      )}
   )
   private List<LanServer> lunar$addHostedWorldsEvenWhenNull(List<LanServer> var1) {
      boolean var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().HOCHROHROOOICCRHHCOHHHRHOIOCOC();
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().IOOOCICIICHHCHIRHHCHCRIHIHRICO(false);
      return (List<LanServer>)(var1 == null && var2 ? new ArrayList<>() : var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"joinSelectedServer$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$onJoinSelected(CallbackInfo var1) {
      Entry var2 = (Entry)this.serverSelectionList.getSelected();
      if (var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
         && var3.HIRIRHRICROIICOHHROHOIOCCHRIIO()) {
         UuidAndUsername var4 = var3.HCCHOHHCORIHCIIIOCRORIOORHROIR().getHost();
         HOHIHIIOOCICCHCHRCOIRRHIHICOHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               HCICOOROOIHHHHOCICIHRORRHCIRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4.getUuid()), var4.getUsername()
            ),
            Source.SOURCE_MULTIPLAYER_SERVER
         );
      }
   }

   @Inject(
      method = {"onSelectedChange"},
      at = {@At("TAIL")}
   )
   private void lunar$onSelectedChange(CallbackInfo var1) {
      Entry var2 = (Entry)this.serverSelectionList.getSelected();
      if (var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
         )
       {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            this.joinButton$v26_3.active = var3.HIRIRHRICROIICOHHROHOIOCCHRIIO();
         } else {
            this.selectButton$v1_16_1.active = var3.HIRIRHRICROIICOHHROHOIOCCHRIIO();
         }
      } else if (var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI
         )
       {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            this.joinButton$v26_3.active = false;
         } else {
            this.selectButton$v1_16_1.active = false;
         }

         this.editButton.active = false;
         this.deleteButton.active = false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapWithCondition(
      method = {"setSelected$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/multiplayer/JoinMultiplayerScreen;onSelectedChange()V"
      )}
   )
   private boolean lunar$fixMojangDoubleCalling(JoinMultiplayerScreen var1) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   @WrapWithCondition(
      method = {"removed"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/multiplayer/ServerSelectionList;removed$v1_20_0()V"
      )}
   )
   private boolean lunar$checkIfSetBeforeRemoval(ServerSelectionList var1) {
      return this.serverSelectionList != null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Inject(
      method = {"onClose$v1_20_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onClose(CallbackInfo var1) {
      if (this.lastScreen instanceof PauseScreen && Minecraft.getInstance().player == null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            Minecraft.getInstance().gui.setScreen$v26_2(null);
         } else {
            Minecraft.getInstance().setScreen$v1_16_1(null);
         }

         var1.cancel();
      }
   }

   @Unique
   private void lunar$disconnectCurrentWorldOnJoin() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.level != null) {
         boolean var2 = var1.isLocalServer();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var1.level.disconnect$v1_21_6(Component.translatable$v1_19_pre("multiplayer.status.quitting"));
         } else {
            var1.level.disconnect$v1_16_1();
         }

         if (var2) {
            Component var3 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI().OCRRCCIOIOHIIICHIHRCOOHRORHIOI("menu.savingLevel");
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               var1.disconnectWithSavingScreen$v1_21_6();
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
               var1.disconnect$v1_20_2(new GenericMessageScreen(var3));
            } else {
               var1.clearLevel$v1_16_1(new GenericMessageScreen(var3));
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var1.disconnectWithProgressScreen$v1_21_6();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            var1.disconnect$v1_20_2();
         } else {
            var1.clearLevel$v1_16_1();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"join"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$maliciousServerWarning$v1_16_1(ServerData var1, CallbackInfo var2) {
      if (this.lunar$maliciousServerWarning(null, this.minecraft, null, var1, false, null)) {
         var2.cancel();
      } else {
         this.lunar$disconnectCurrentWorldOnJoin();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 16
   )
   @WrapOperation(
      method = {"join"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ConnectScreen;startConnecting$v1_17_0(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/resolver/ServerAddress;Lnet/minecraft/client/multiplayer/ServerData;)V"
      )}
   )
   private void lunar$maliciousServerWarning$v1_17_0(Screen var1, Minecraft var2, ServerAddress var3, ServerData var4, Operation<Void> var5) {
      if (!this.lunar$maliciousServerWarning(var1, var2, var3, var4, false, null)) {
         this.lunar$disconnectCurrentWorldOnJoin();
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @WrapOperation(
      method = {"join"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ConnectScreen;startConnecting$v1_20_0(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/resolver/ServerAddress;Lnet/minecraft/client/multiplayer/ServerData;Z)V"
      )}
   )
   private void lunar$maliciousServerWarning$v1_20_0(Screen var1, Minecraft var2, ServerAddress var3, ServerData var4, boolean var5, Operation<Void> var6) {
      if (!this.lunar$maliciousServerWarning(var1, var2, var3, var4, var5, null)) {
         this.lunar$disconnectCurrentWorldOnJoin();
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @WrapOperation(
      method = {"join"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ConnectScreen;startConnecting$v1_20_5(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/resolver/ServerAddress;Lnet/minecraft/client/multiplayer/ServerData;ZLnet/minecraft/client/multiplayer/TransferState;)V"
      )}
   )
   private void lunar$maliciousServerWarning$v1_20_5(
      Screen var1, Minecraft var2, ServerAddress var3, ServerData var4, boolean var5, TransferState var6, Operation<Void> var7
   ) {
      if (!this.lunar$maliciousServerWarning(var1, var2, var3, var4, var5, var6)) {
         this.lunar$disconnectCurrentWorldOnJoin();
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      }
   }

   @Unique
   private boolean lunar$maliciousServerWarning(Screen var1, Minecraft var2, ServerAddress var3, ServerData var4, boolean var5, @Nullable Object var6) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().CHHRIHRRRCOOHOIRIICIRCHRHICIIO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4.ip, () -> {
         Object var7 = var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            var7 = new ConnectScreen((JoinMultiplayerScreen)this, this.minecraft, var4);
         }

         this.lunar$disconnectCurrentWorldOnJoin();
         this.lunar$startConnecting((Screen)var7, var2, var3, var4, var5, OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? var6 : null);
      }, () -> {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            var2.gui.setScreen$v26_2(var1);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            var2.setScreen$v1_16_1(var1);
         } else {
            var2.setScreen$v1_16_1((JoinMultiplayerScreen)this);
         }
      });
   }

   @Unique
   private void lunar$startConnecting(Screen var1, Minecraft var2, ServerAddress var3, ServerData var4, boolean var5, @Nullable Object var6) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         ConnectScreen.startConnecting$v1_20_5(var1, var2, var3, var4, var5, (TransferState)var6);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         ConnectScreen.startConnecting$v1_20_0(var1, var2, var3, var4, var5);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         ConnectScreen.startConnecting$v1_17_0(var1, var2, var3, var4);
      } else {
         var2.setScreen$v1_16_1(var1);
      }
   }
}
