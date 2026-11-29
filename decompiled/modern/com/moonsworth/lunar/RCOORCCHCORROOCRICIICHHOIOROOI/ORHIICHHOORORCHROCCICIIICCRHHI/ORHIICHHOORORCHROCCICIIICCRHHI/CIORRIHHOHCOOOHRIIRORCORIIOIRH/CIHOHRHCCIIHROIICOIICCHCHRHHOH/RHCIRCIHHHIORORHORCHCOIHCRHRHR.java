package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.function.Consumer;
import net.minecraft.network.Connection;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.Packet;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PlayerList.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public MinecraftServer server;
   @OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Shadow
   public boolean allowCommandsForAllPlayers$v1_20_5;

   @OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyExpressionValue(
      method = {"isOp$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/storage/WorldData;isAllowCommands$v1_20_5()Z"
      )}
   )
   private boolean lunar$allowHostCommands$v26_2(boolean var1) {
      return var1 || this.allowCommandsForAllPlayers$v1_20_5;
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @Inject(
      method = {"placeNewPlayer$v1_16_1"},
      at = {@At(
         ordinal = 2,
         value = "INVOKE",
         target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;send$v1_16_1(Lnet/minecraft/network/protocol/Packet;)V"
      )}
   )
   private void lunar$registerBukkitApiChannel$v1_16_1(Connection var1, ServerPlayer var2, CallbackInfo var3, @Local ServerGamePacketListenerImpl var4) {
      this.lunar$registerBukkitApiChannel(var4);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Inject(
      method = {"placeNewPlayer$v1_20_2"},
      at = {@At(
         ordinal = 2,
         value = "INVOKE",
         target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;send(Lnet/minecraft/network/protocol/Packet;)V"
      )}
   )
   private void lunar$registerBukkitApiChannel$v1_20_2(
      Connection var1, ServerPlayer var2, CommonListenerCookie var3, CallbackInfo var4, @Local ServerGamePacketListenerImpl var5
   ) {
      this.lunar$registerBukkitApiChannel(var5);
   }

   @Unique
   private void lunar$registerBukkitApiChannel(@Local ServerGamePacketListenerImpl var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         Identifier.newInstance("minecraft", "register"), (Consumer<FriendlyByteBuf>)(var0 -> var0.writeUtf("lunarclient:pm"))
      );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         var1.send((Packet)var2);
      } else {
         var1.send$v1_16_1((Packet)var2);
      }
   }
}
