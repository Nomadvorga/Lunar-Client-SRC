package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.RootCommandNode;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.protocol.game.ClientboundPlayerChatPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPacketListener.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public int nextChatIndex$v1_21_5;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"handlePlayerInfo$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$onPlayerInfo(ClientboundPlayerInfoUpdatePacket var1, CallbackInfo var2) {
      if (var1.action$v1_16_1 == Action.ADD_PLAYER) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .ORHIICHHOORORCHROCCICIIICCRHHI(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               var1x -> {
                  for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 : lunar$getProfiles(
                     "getEntries", var1
                  )) {
                     var1x.accept(
                        new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           var3
                        )
                     );
                  }
               }
            );
      } else if (var1.action$v1_16_1 == Action.REMOVE_PLAYER$v1_16_1) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .ORHIICHHOORORCHROCCICIIICCRHHI(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
               var1x -> {
                  for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 : lunar$getProfiles(
                     "getEntries", var1
                  )) {
                     var1x.accept(
                        new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           var3
                        )
                     );
                  }
               }
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"handlePlayerInfoRemove$v1_19_3"},
      at = {@At("RETURN")}
   )
   private void lunar$handlePlayerInfoRemove(ClientboundPlayerInfoRemovePacket var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .ORHIICHHOORORCHROCCICIIICCRHHI(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            var1x -> {
               for (UUID var3 : var1.profileIds) {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
                     var1x.accept(
                        new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              var3, null
                           )
                        )
                     );
                  } else {
                     var1x.accept(
                        new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              var3, "player"
                           )
                        )
                     );
                  }
               }
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"handlePlayerInfoUpdate$v1_19_3"},
      at = {@At("RETURN")}
   )
   private void lunar$handlePlayerInfoUpdate(ClientboundPlayerInfoUpdatePacket var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .ORHIICHHOORORCHROCCICIIICCRHHI(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            var1x -> {
               for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 : lunar$getProfiles(
                  "entries", var1
               )) {
                  if (var3.bridge$getName() != null) {
                     var1x.accept(
                        new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           var3
                        )
                     );
                  }
               }
            }
         );
   }

   @Unique
   private static List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> lunar$getProfiles(
      String var0, ClientboundPlayerInfoUpdatePacket var1
   ) {
      Class var2 = var1.getClass();

      try {
         Method var3 = var2.getDeclaredMethod(var0);
         var3.setAccessible(true);
         List var4 = (List)var3.invoke(var1);
         ArrayList var5 = new ArrayList(var4.size());

         for (Object var7 : var4) {
            Class var8 = var7.getClass();
            Field var9 = var8.getDeclaredField("profile");
            var9.setAccessible(true);
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var9.get(
               var7
            );
            if (var10 != null) {
               var5.add(var10);
            }
         }

         return var5;
      } catch (InvocationTargetException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException var11) {
         return List.of();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @WrapMethod(
      method = {"openCommandSendConfirmationWindow$v1_21_6"}
   )
   private void lunar$onCommandScreen(String var1, String var2, Screen var3, Operation<Void> var4) {
      com.moonsworth.lunar.client.OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IICRIHOICRHOCCICICHCHCORCHIHHI();
      var5.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new com.moonsworth.lunar.client.OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH()
      );
      var4.call(new Object[]{var1, var2, var3});
      var5.OIRRCCIORHIROCHCHHRHICHHCHOCIO();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @ModifyExpressionValue(
      method = {"sendUnattendedCommand$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener$CommandCheckResult;ordinal()I"
      )}
   )
   private int lunar$modifyCommandCheckResult(int var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$getCurrentServerData();
      if (var2 == null) {
         return var1;
      } else {
         String var3 = var2.bridge$serverIP();
         if (var3 == null) {
            return var1;
         } else {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .HIIHCHOOCIHHIIORCCIORCRHOIHRIR()
               .OCIHICHIRCHRRRCHHCOICICOIIIHOR();
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CRHIIORHHIIHICHOCCHRRIRCCCCRRO();
            if (((List)var5.ROOICHIICCIIHIOHICHOCIOHHIHIOO().get()).contains(var3)) {
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRRORROOROCHIRIRCRIOOROICIIHI(
                  var4.OROIHROHIRIOOOCCICOOOICHRCOCHI("blocked", new Object[0])
               );
               return 2;
            } else {
               return ((List)var5.IOOIHCHIRHIOOCROHOOIOIHCIHRIRO().get()).contains(var3) ? 0 : var1;
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Inject(
      method = {"handlePlayerChat$v1_19_pre(Lnet/minecraft/network/protocol/game/ClientboundPlayerChatPacket;)V"},
      at = {@At("HEAD")}
   )
   private void lunar$rewindForceCorrectChatOrder(ClientboundPlayerChatPacket var1, CallbackInfo var2) {
      this.nextChatIndex$v1_21_5 = var1.globalIndex$v1_21_5();
   }

   @WrapMethod(
      method = {"getCommands$v1_16_1", "getCommands$v1_21_6"}
   )
   private CommandDispatcher<ClientSuggestionProvider> lunar$addCustomCommands(Operation<CommandDispatcher<ClientSuggestionProvider>> var1) {
      CommandDispatcher var2 = (CommandDispatcher)var1.call(new Object[0]);
      ArrayList var3 = new ArrayList();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  var3
               )
         );
      if (!var3.isEmpty()) {
         RootCommandNode var4 = new RootCommandNode();
         var2.getRoot().getChildren().forEach(var4::addChild);
         var2 = new CommandDispatcher(var4);

         for (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 : var3) {
            if (var6.isEnabled()) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var2, var6
               );
            }
         }
      }

      return var2;
   }
}
