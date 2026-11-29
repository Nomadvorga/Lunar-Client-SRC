package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.core.RegistrySynchronization;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.RegistryAccess_v1_18_2.Frozen;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.protocol.configuration.ClientboundRegistryDataPacket;
import net.minecraft.network.protocol.configuration.ConfigurationPacketTypes;
import net.minecraft.resources.RegistryOps;

public class CIHCCCICCIHOORHHIIORCHICRIROCI
   extends COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHOICORIHCIHIRCCHHCIRHIIICOOIH {
   public CIHCCCICCIHOORHHIIORCHICRIROCI(List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var1) {
      super(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18 ? null : ClientboundRegistryDataPacket.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH(() -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? null : ConfigurationPacketTypes.CLIENTBOUND_REGISTRY_DATA),
         var1
      );
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> OOOOIIHHRCCOHHIIHIRCCOCCOOOHCO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
         return List.of();
      } else {
         ArrayList var1 = new ArrayList();
         Frozen var2 = Minecraft.getInstance().getConnection().registryAccess$v1_20_2();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
            var1.add(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
                  new ClientboundRegistryDataPacket(var2)
               )
            );
         } else {
            RegistryOps var3 = ((Provider)var2).createSerializationContext$v1_20_5(NbtOps.INSTANCE);
            RegistrySynchronization.packRegistries$v1_20_5(
               var3,
               var2,
               Set.of(),
               (var1x, var2x) -> var1.add(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
                        new ClientboundRegistryDataPacket(var1x, var2x)
                     )
                  )
            );
         }

         return var1;
      }
   }
}
