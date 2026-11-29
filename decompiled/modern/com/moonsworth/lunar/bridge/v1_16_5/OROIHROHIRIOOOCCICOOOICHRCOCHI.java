package com.moonsworth.lunar.bridge.v1_16_5;

import com.mojang.authlib.GameProfile;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoPacket.PlayerUpdate;
import net.minecraft.world.level.GameType;

class OROIHROHIRIOOOCCICOOOICHRCOCHI extends ClientboundPlayerInfoPacket {
   public OROIHROHIRIOOOCCICOOOICHRCOCHI(GameProfile var1) {
      this.entries.add(new PlayerUpdate(this, var1, 0, GameType.SURVIVAL, new TextComponent(var1.getName())));
   }
}
