package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.synchronization.SuggestionProviders;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket.NodeInspector;
import net.minecraft.resources.Identifier;
import net.minecraft.server.commands.PermissionCheck;
import org.jetbrains.annotations.NotNull;

public class RCOORCCHCORROOCRICIICHHOIOROOI
   extends COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI {
   public RCOORCCHCORROOCRICIICHHOIOROOI(List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var1) {
      super(
         ClientboundCommandsPacket.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH(() -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? null : GamePacketTypes.CLIENTBOUND_COMMANDS),
         var1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      ClientPacketListener var2 = (ClientPacketListener)var1;
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundCommandsPacket(var2.commands$v1_16_1.getRoot())
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundCommandsPacket(var2.commands$v1_21_6.getRoot(), new NodeInspector<ClientSuggestionProvider>() {
               @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  min = 30
               )
               @Nullable
               public Identifier suggestionId(@NotNull ArgumentCommandNode<ClientSuggestionProvider, ?> var1) {
                  SuggestionProvider var2 = var1.getCustomSuggestions();
                  return var2 != null ? SuggestionProviders.getName$v1_21_6(var2) : null;
               }

               @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  min = 30
               )
               public boolean isExecutable(@NotNull CommandNode<ClientSuggestionProvider> var1) {
                  return var1.getCommand() != null;
               }

               @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  min = 30
               )
               public boolean isRestricted(@NotNull CommandNode<ClientSuggestionProvider> var1) {
                  Predicate var2 = var1.getRequirement();
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                     return false;
                  } else {
                     return var2 instanceof PermissionCheck var3 ? var3.requiredLevel() > 0 : false;
                  }
               }
            })
         );
   }
}
