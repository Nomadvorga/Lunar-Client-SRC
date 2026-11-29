package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.client.util.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.player.ItemActivation;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.stats.StatsCounter;
import net.minecraft.world.entity.player.Input;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends LocalPlayer implements CRHHIICHIHHRROHRRHCORCOHRCHCIO {
   private com.moonsworth.lunar.client.util.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR dummyPlayerType = com.moonsworth.lunar.client.util.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SELF;
   private boolean renderNametag;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1, ClientLevel var2, ClientPacketListener var3) {
      super(var1, var2, var3, new StatsCounter(), null, false, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1, ClientLevel var2, ClientPacketListener var3, boolean var4) {
      super(var1, var2, var3, new StatsCounter(), null, Input.EMPTY, false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1, ClientLevel var2, ClientPacketListener var3, boolean var4, boolean var5) {
      super(var1, var2, var3, new StatsCounter(), null, Input.EMPTY, false, ChatAbilities.NO_RESTRICTIONS);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1, ClientLevel var2, ClientPacketListener var3, int var4) {
      super(var1, var2, var3, new StatsCounter(), null, Input.EMPTY, false, ChatAbilities.NO_RESTRICTIONS, ItemActivation.newInstance());
   }

   public boolean isSpectator() {
      return false;
   }

   public boolean isCreative() {
      return false;
   }

   @Nullable
   public PlayerInfo getPlayerInfo() {
      if (this.playerInfo == null) {
         this.playerInfo = this.connection.getPlayerInfo(this.getUUID());
      }

      return this.playerInfo;
   }

   public void incrementTicksExisted() {
      this.tickCount++;
   }

   public com.moonsworth.lunar.client.util.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR getDummyPlayerType() {
      return this.dummyPlayerType;
   }

   public void setDummyPlayerType(com.moonsworth.lunar.client.util.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      this.dummyPlayerType = var1;
   }

   public void setRenderNametag(boolean var1) {
      this.renderNametag = var1;
   }

   public boolean shouldRenderNametag() {
      return this.renderNametag;
   }

   public void setGameProfile(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      ((ORHIICHHOORORCHROCCICIIICCRHHI)this).bridge$setGameProfile((GameProfile)var1);
      if (this instanceof RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var2) {
         var2.lunar$onNameTagUpdate();
      }
   }
}
