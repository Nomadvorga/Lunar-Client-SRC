package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Base64;
import java.util.function.LongConsumer;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerData.ServerPackStatus;
import net.minecraft.client.multiplayer.ServerData.Type;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ServerData.class})
public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public String ip;
   @Shadow
   public long ping;
   @Shadow
   public String name;
   @Shadow
   public String iconB64$v1_16_1;
   @Shadow
   public byte[] iconBytes$v1_19_4;
   @Shadow
   public Component status;
   @Shadow
   public Type type$v1_20_2;
   @Unique
   private String lunar$lunarServer;
   @Unique
   private LongConsumer lunar$callback;
   @Unique
   private boolean lunar$pinnedClicked;
   @Unique
   private boolean lunar$pinned;
   @Unique
   private boolean lunar$pinnedCopy;

   @Shadow
   public abstract void setResourcePackStatus(ServerPackStatus var1);

   @Shadow
   public abstract boolean isLan();

   public String bridge$serverIP() {
      return this.ip;
   }

   public void bridge$setPingToServer(long var1) {
      this.ping = var1;
   }

   public long bridge$getPingToServer() {
      return this.ping;
   }

   public String getLunarServer() {
      return this.lunar$lunarServer;
   }

   public String bridge$getServerName() {
      return this.name;
   }

   public void setLunarServer(String var1) {
      this.lunar$lunarServer = var1;
   }

   public String bridge$getBase64Icon() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         return this.iconBytes$v1_19_4 == null ? null : Base64.getEncoder().encodeToString(this.iconBytes$v1_19_4);
      } else {
         return this.iconB64$v1_16_1;
      }
   }

   public String bridge$getPopulationInfo() {
      return this.status == null
         ? null
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIIRRCRRCIICRRIRICCOHRROHIOICO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.status
            );
   }

   public void bridge$setPingCallback(LongConsumer var1) {
      this.lunar$callback = var1;
   }

   public LongConsumer bridge$getPingCallback() {
      return this.lunar$callback;
   }

   public void bridge$disableResourcePack() {
      this.setResourcePackStatus(ServerPackStatus.DISABLED);
   }

   public void bridge$enableResourcePack() {
      this.setResourcePackStatus(ServerPackStatus.ENABLED);
   }

   @Inject(
      method = {"setResourcePackStatus"},
      at = {@At("HEAD")}
   )
   private void lunar$savePinnedPackChoice(ServerPackStatus var1, CallbackInfo var2) {
      if (this.lunar$pinned && com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null) {
         IICORCHRCRCHRIRHCRRORIIRORCHCC var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .HOCROHCHRORCRHRCCOIHHHRICRHCHR();
         switch (var1) {
            case ENABLED:
               var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.ip,
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ENABLED
               );
               break;
            case DISABLED:
               var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.ip,
                  com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DISABLED
               );
               break;
            default:
               var3.ROIIORHHOHCORORRIHCOCRROIOCRHC(this.ip);
         }
      }
   }

   public boolean bridge$wasPinnedClicked() {
      return this.lunar$pinnedClicked;
   }

   public void bridge$setPinnedClicked(boolean var1) {
      this.lunar$pinnedClicked = var1;
   }

   public boolean bridge$isPinned() {
      return this.lunar$pinned;
   }

   public void bridge$setIsPinned(boolean var1) {
      this.lunar$pinned = var1;
   }

   public boolean bridge$isPinnedCopy() {
      return this.lunar$pinnedCopy;
   }

   @Inject(
      method = {"copyFrom"},
      at = {@At("HEAD")}
   )
   private void lunar$markPinnedCopy(ServerData var1, CallbackInfo var2) {
      if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var1)
         .bridge$isPinned()) {
         this.lunar$pinnedCopy = true;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$init(
      String var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)(
            new ServerData(this.name, var1, this.isLan())
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)(
            new ServerData(this.name, var1, this.type$v1_20_2)
         );
   }
}
