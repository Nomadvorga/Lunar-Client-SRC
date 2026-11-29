package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.RemoteChatSession;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.ProfilePublicKey;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;

public class CIORRIHHOHCOOOHRIIRORCORIIOIRH
   extends COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHCCCICCIHOORHHIIORCHICRIROCI {
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH(List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var1) {
      super(
         ClientboundPlayerInfoUpdatePacket.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH(() -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? null : GamePacketTypes.CLIENTBOUND_PLAYER_INFO_UPDATE),
         var1
      );
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      ClientPacketListener var3 = (ClientPacketListener)var2;
      Level var4 = (Level)var1;
      ClientboundPlayerInfoUpdatePacket var5;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         var5 = new ClientboundPlayerInfoUpdatePacket(Action.ADD_PLAYER, new ServerPlayer[0]);
      } else {
         var5 = new ClientboundPlayerInfoUpdatePacket(EnumSet.of(Action.ADD_PLAYER, (Action)Enum.valueOf(Action.class, "UPDATE_LISTED")), new ArrayList());
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5)
            .bridge$setEntries(new ArrayList<>());
      }

      List var6 = var5.entries;
      ArrayList var7 = new ArrayList();
      HashSet var8 = new HashSet(var3.playerInfoMap.values());
      if (var4 instanceof ClientLevel var9) {
         var8.addAll(var9.players());
      } else if (var4 instanceof ServerLevel var10) {
         var8.addAll(var10.players());
      }

      for (Object var15 : var8) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11;
         if (var15 instanceof PlayerInfo var13) {
            var11 = new CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var13.getProfile(),
               var13.getLatency(),
               true,
               var13.getGameMode(),
               var13.getTabListDisplayName(),
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
                  ? var13.getProfilePublicKey$v1_19_pre()
                  : null,
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28 ? var13.showHat$v1_21_4() : false,
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? var13.getTabListOrder$v1_21_2() : 0,
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? var13.getChatSession$v1_19_3() : null
            );
         } else {
            if (!(var15 instanceof Player var12)) {
               continue;
            }

            var11 = new CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var12.getGameProfile(),
               0,
               false,
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7 ? GameType.NOT_SET$v1_16_1 : GameType.DEFAULT_MODE$v1_17_0,
               var12.getDisplayName(),
               null,
               false,
               0,
               null
            );
         }

         UUID var16 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var11.HIIIOIOIHICRROICIIRCCRRRRIIOIO
         );
         if (!var7.contains(var16)) {
            var7.add(var16);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
               var6.add(
                  new Entry(
                     var5,
                     var11.HRHICCROCICRCOCORICHIHIRHRCOOI(),
                     var11.RRRRICORCIHHRCRHRCRIOHHHICIHIH(),
                     var11.RHIHCRHOOOOHROOCIRHRCRROIHOOIC(),
                     var11.RCCCIOHRCICCIOCRRHIHHHORHCHROI()
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
               var6.add(
                  new Entry(
                     var11.HRHICCROCICRCOCORICHIHIRHRCOOI(),
                     var11.RRRRICORCIHHRCRHRCRIOHHHICIHIH(),
                     var11.RHIHCRHOOOOHROOCIRHRCRROIHOOIC(),
                     var11.RCCCIOHRCICCIOCRRHIHHHORHCHROI()
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
               var6.add(
                  new Entry(
                     var11.HRHICCROCICRCOCORICHIHIRHRCOOI(),
                     var11.RRRRICORCIHHRCRHRCRIOHHHICIHIH(),
                     var11.RHIHCRHOOOOHROOCIRHRCRROIHOOIC(),
                     var11.RCCCIOHRCICCIOCRRHIHHHORHCHROI(),
                     var11.IOOCHROIIIIORCICHHHHHHCIHHIRCI() != null ? var11.IOOCHROIIIIORCICHHHHHHCIHHIRCI().data : null
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
               var6.add(
                  new Entry(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var11.HRHICCROCICRCOCORICHIHIRHRCOOI()
                     ),
                     var11.HRHICCROCICRCOCORICHIHIRHRCOOI(),
                     true,
                     var11.RRRRICORCIHHRCRHRCRIOHHHICIHIH(),
                     var11.RHIHCRHOOOOHROOCIRHRCRROIHOOIC(),
                     var11.RCCCIOHRCICCIOCRRHIHHHORHCHROI(),
                     var11.HCIOHOOHOCIHCIRCHROOIOIOHORICR() != null ? var11.HCIOHOOHOCIHCIRCHROOIOIOHORICR().asData() : null
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 27) {
               var6.add(
                  new Entry(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var11.HRHICCROCICRCOCORICHIHIRHRCOOI()
                     ),
                     var11.HRHICCROCICRCOCORICHIHIRHRCOOI(),
                     true,
                     var11.RRRRICORCIHHRCRHRCRIOHHHICIHIH(),
                     var11.RHIHCRHOOOOHROOCIRHRCRROIHOOIC(),
                     var11.RCCCIOHRCICCIOCRRHIHHHORHCHROI(),
                     var11.RRHCRHRRICOIHROOHIRHIIHCCCRHOO(),
                     var11.HCIOHOOHOCIHCIRCHROOIOIOHORICR() != null ? var11.HCIOHOOHOCIHCIRCHROOIOIOHORICR().asData() : null
                  )
               );
            } else {
               var6.add(
                  new Entry(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var11.HRHICCROCICRCOCORICHIHIRHRCOOI()
                     ),
                     var11.HRHICCROCICRCOCORICHIHIRHRCOOI(),
                     true,
                     var11.RRRRICORCIHHRCRHRCRIOHHHICIHIH(),
                     var11.RHIHCRHOOOOHROOCIRHRCRROIHOOIC(),
                     var11.RCCCIOHRCICCIOCRRHIHHHORHCHROI(),
                     var11.RIRHORCRIICCHIICRCIHICIIOCCCHC(),
                     var11.RRHCRHRRICOIHROOHIRHIIHCCCRHOO(),
                     var11.HCIOHOOHOCIHCIRCHROOIOIOHORICR() != null ? var11.HCIOHOOHOCIHCIRCHROOIOIOHORICR().asData() : null
                  )
               );
            }
         }
      }

      return List.of((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var5);
   }

   private static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      private final GameProfile HIIIOIOIHICRROICIIRCCRRRRIIOIO;
      private final int ROIOIIHCIOHCCCHHHIHCRHCOOIIIOC;
      private final boolean OHCHIOOCRROHCIHCRRHOHRRHIROIHH;
      private final GameType RHCORIRCIOHIRCRCHIOCHRHIIHCIIC;
      private final Component ROHOOROCROCIRCRCHOHIIICIHCICIR;
      private final ProfilePublicKey RORORIRIHORRORHHOOIOROHROIORIR;
      private final boolean CCICRCCICRHCCRHHIHCOCOIRROOIHR;
      private final int HRHIRIICOOHROOHCIHORCCHCOIRICH;
      private final RemoteChatSession IHIICIRCIORCHICORCHCIIRIRHIOHI;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         GameProfile var1, int var2, boolean var3, GameType var4, Component var5, ProfilePublicKey var6, boolean var7, int var8, RemoteChatSession var9
      ) {
         this.HIIIOIOIHICRROICIIRCCRRRRIIOIO = var1;
         this.ROIOIIHCIOHCCCHHHIHCRHCOOIIIOC = var2;
         this.OHCHIOOCRROHCIHCRRHOHRRHIROIHH = var3;
         this.RHCORIRCIOHIRCRCHIOCHRHIIHCIIC = var4;
         this.ROHOOROCROCIRCRCHOHIIICIHCICIR = var5;
         this.RORORIRIHORRORHHOOIOROHROIORIR = var6;
         this.CCICRCCICRHCCRHHIHCOCOIRROOIHR = var7;
         this.HRHIRIICOOHROOHCIHORCCHCOIRICH = var8;
         this.IHIICIRCIORCHICORCHCIIRIRHIOHI = var9;
      }

      public GameProfile HRHICCROCICRCOCORICHIHIRHRCOOI() {
         return this.HIIIOIOIHICRROICIIRCCRRRRIIOIO;
      }

      public int RRRRICORCIHHRCRHRCRIOHHHICIHIH() {
         return this.ROIOIIHCIOHCCCHHHIHCRHCOOIIIOC;
      }

      public boolean RROCHCHIRRIRRCCRICRRHICRCHROOI() {
         return this.OHCHIOOCRROHCIHCRRHOHRRHIROIHH;
      }

      public GameType RHIHCRHOOOOHROOCIRHRCRROIHOOIC() {
         return this.RHCORIRCIOHIRCRCHIOCHRHIIHCIIC;
      }

      public Component RCCCIOHRCICCIOCRRHIHHHORHCHROI() {
         return this.ROHOOROCROCIRCRCHOHIIICIHCICIR;
      }

      public ProfilePublicKey IOOCHROIIIIORCICHHHHHHCIHHIRCI() {
         return this.RORORIRIHORRORHHOOIOROHROIORIR;
      }

      public boolean RIRHORCRIICCHIICRCIHICIIOCCCHC() {
         return this.CCICRCCICRHCCRHHIHCOCOIRROOIHR;
      }

      public int RRHCRHRRICOIHROOHIRHIIHCCCRHOO() {
         return this.HRHIRIICOOHROOHCIHORCCHCOIRICH;
      }

      public RemoteChatSession HCIOHOOHOCIHCIRCHROOIOIOHORICR() {
         return this.IHIICIRCIORCHICORCHCIIRIRHIOHI;
      }
   }
}
