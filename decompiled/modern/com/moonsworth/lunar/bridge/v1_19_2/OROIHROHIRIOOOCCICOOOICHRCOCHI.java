package com.moonsworth.lunar.bridge.v1_19_2;

import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoPacket.PlayerUpdate;
import net.minecraft.util.SignatureValidator;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI
   extends PlayerInfo
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public OROIHROHIRIOOOCCICOOOICHRCOCHI(PlayerUpdate var1, SignatureValidator var2) {
      super(var1, var2, false);
   }

   public void registerTextures() {
      synchronized (this) {
         if (!this.pendingTextures) {
            this.pendingTextures = true;
            Minecraft.getInstance().getSkinManager().registerSkins(Minecraft.getInstance().getUser().getGameProfile(), (var1, var2, var3) -> {
               this.textureLocations.put(var1, var2);
               if (var1 == Type.SKIN) {
                  this.skinModel = var3.getMetadata("model");
                  if (this.skinModel == null) {
                     this.skinModel = "default";
                  }
               }
            }, true);
         }
      }
   }
}
