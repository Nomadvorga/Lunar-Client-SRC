package com.moonsworth.lunar.bridge.v1_16_1;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoPacket.PlayerUpdate;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ClientPacketListener {
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1) {
      super(var1, var1.screen, new Connection(PacketFlow.CLIENTBOUND), new GameProfile(UUID.randomUUID(), var1.user.getGameProfile().getName()));
      OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = new OROIHROHIRIOOOCCICOOOICHRCOCHI(this.getLocalGameProfile());
      this.playerInfoMap.put(this.getLocalGameProfile().getId(), new ORHIICHHOORORCHROCCICIIICCRHHI((PlayerUpdate)var2.entries.get(0)));
   }
}
