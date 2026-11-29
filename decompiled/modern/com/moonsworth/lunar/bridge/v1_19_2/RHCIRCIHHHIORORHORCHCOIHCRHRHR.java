package com.moonsworth.lunar.bridge.v1_19_2;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoPacket.PlayerUpdate;
import net.minecraft.util.SignatureValidator;
import net.minecraft.world.level.GameType;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ClientPacketListener {
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1) {
      super(
         var1,
         var1.screen,
         new Connection(PacketFlow.CLIENTBOUND),
         new GameProfile(UUID.randomUUID(), var1.user.getGameProfile().getName()),
         var1.createTelemetryManager()
      );
      PlayerUpdate var2 = new PlayerUpdate(this.getLocalGameProfile(), 0, GameType.SURVIVAL, Component.empty(), null);
      this.playerInfoMap.put(this.getLocalGameProfile().getId(), new OROIHROHIRIOOOCCICOOOICHRCOCHI(var2, SignatureValidator.NO_VALIDATION));
   }
}
