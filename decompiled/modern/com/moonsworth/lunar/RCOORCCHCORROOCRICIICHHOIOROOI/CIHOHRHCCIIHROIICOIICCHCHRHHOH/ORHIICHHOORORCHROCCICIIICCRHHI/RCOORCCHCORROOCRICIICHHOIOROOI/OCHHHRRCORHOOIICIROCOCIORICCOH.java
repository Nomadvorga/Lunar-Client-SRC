package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.scores.PlayerTeam;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({PlayerInfo.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Final
   @Shadow
   public GameProfile profile;
   @Shadow
   public Component tabListDisplayName;
   @Unique
   private final AtomicReference<Object> profileTextureUuid = new AtomicReference<>();

   @Shadow
   public abstract GameProfile getProfile();

   @Shadow
   public abstract int getLatency();

   @Shadow
   public abstract Identifier getSkinLocation$v1_16_1();

   @Shadow
   public abstract PlayerSkin getSkin$v1_20_2();

   @Shadow
   @Nullable
   public abstract PlayerTeam getTeam();

   public UUID bridge$getProfileTextureId() {
      return this.getProfileTextureUuid();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getGameProfile() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getProfile();
   }

   public int bridge$getLatency() {
      return this.getLatency();
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getDisplayName() {
      return (com.moonsworth.lunar.lib.adventure.text.Component)(this.tabListDisplayName == null
         ? com.moonsworth.lunar.lib.adventure.text.Component.empty()
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.tabListDisplayName
         ));
   }

   public boolean bridge$hasMismatchedId() {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.getProfile()
         )
         .equals(this.getProfileTextureUuid());
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getLocationSkin() {
      Identifier var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         var1 = this.getSkin$v1_20_2().body$v1_21_9().texturePath();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         var1 = this.getSkin$v1_20_2().texture$v1_20_2;
      } else {
         var1 = this.getSkinLocation$v1_16_1();
      }

      return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1;
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$formatName() {
      if (this.getTabListDisplayName() != null) {
         return this.bridge$decorateName(this.getTabListDisplayName());
      } else {
         Component var1 = (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
            com.moonsworth.lunar.lib.adventure.text.Component.text(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  this.getProfile()
               )
            )
         );
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11
            ? this.bridge$decorateName(PlayerTeam.formatNameForTeam$v1_16_1(this.getTeam(), var1))
            : this.bridge$decorateName(PlayerTeam.formatNameForTeam$v1_19_pre(this.getTeam(), var1));
      }
   }

   @Unique
   private com.moonsworth.lunar.lib.adventure.text.Component bridge$decorateName(Component var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var4 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()
            .gui
            .tabList$v1_16_1;
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4.bridge$decorateName$v1_16_1(
               (PlayerInfo)this, var1.copy$v1_16_1()
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()
            .gui
            .tabList$v1_16_1;
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.bridge$decorateName$v1_19_pre(
               (PlayerInfo)this, var1.copy$v1_19_pre()
            )
         );
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()
            .gui
            .hud$v26_2
            .tabList;
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.bridge$decorateName$v1_19_pre(
               (PlayerInfo)this, var1.copy$v1_19_pre()
            )
         );
      }
   }

   @Generated
   public Component getTabListDisplayName() {
      return this.tabListDisplayName;
   }

   @Generated
   public UUID getProfileTextureUuid() {
      Object var1 = this.profileTextureUuid.get();
      if (var1 == null) {
         synchronized (this.profileTextureUuid) {
            var1 = this.profileTextureUuid.get();
            if (var1 == null) {
               UUID var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                  .COCOCIHIROOCIOIIROROOHROHIHCOR()
                  .RCOORCCHCORROOCRICIICHHOIOROOI(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getProfile()
                  );
               var1 = var3 == null ? this.profileTextureUuid : var3;
               this.profileTextureUuid.set(var1);
            }
         }
      }

      return (UUID)(var1 == this.profileTextureUuid ? null : var1);
   }
}
