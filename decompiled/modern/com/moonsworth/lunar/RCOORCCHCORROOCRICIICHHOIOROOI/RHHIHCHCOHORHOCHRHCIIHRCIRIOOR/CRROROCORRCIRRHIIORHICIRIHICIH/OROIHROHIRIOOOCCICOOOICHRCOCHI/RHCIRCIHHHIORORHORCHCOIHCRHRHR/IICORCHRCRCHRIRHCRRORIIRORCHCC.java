package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.core.RegistryAccess_v1_18_2;
import net.minecraft.core.RegistryAccess_v1_18_2.Frozen;
import net.minecraft.network.protocol.common.CommonPacketTypes;
import net.minecraft.network.protocol.game.ClientboundUpdateTagsPacket;

public class IICORCHRCRCHRIRHCRRORIIRORCHCC
   extends COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.COCRRIIORICRHHIIIIORHRCHRIOCHR {
   public IICORCHRCRCHRIRHCRRORIIRORCHCC(List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var1) {
      super(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18
            ? ClientboundUpdateTagsPacket.class
            : net.minecraft.network.protocol.common.ClientboundUpdateTagsPacket.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH(() -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? null : CommonPacketTypes.CLIENTBOUND_UPDATE_TAGS),
         var1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH IOIIRHIIORRIHROIIIHOIHIHCHIIRC() {
      Minecraft var1 = Minecraft.getInstance();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundUpdateTagsPacket(var1.level.getTagManager$v1_16_1())
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 7) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundUpdateTagsPacket(var1.level.getTagManager$v1_16_5())
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 10) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundUpdateTagsPacket(var1.level.getTagManager$v1_17_0().serializeToNetwork(var1.getConnection().registryAccess$v1_16_5()))
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         RegistryAccess_v1_18_2 var5 = var1.getConnection().registryAccess$v1_18_2();
         HashMap var7 = new HashMap();
         var5.registries()
            .forEach(
               var1x -> var7.put(
                     var1x.key$v1_18_2(),
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$serializeToNetwork$v1_18_2(
                        var1x.value$v1_18_2()
                     )
                  )
            );
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundUpdateTagsPacket(var7)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
         RegistryAccess_v1_18_2 var4 = var1.getConnection().registryAccess$v1_18_2();
         HashMap var6 = new HashMap();
         var4.registries()
            .forEach(
               var1x -> var6.put(
                     var1x.key$v1_19_3(),
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$serializeToNetwork$v1_19_3(
                        var1x.value$v1_19_3()
                     )
                  )
            );
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundUpdateTagsPacket(var6)
         );
      } else {
         Frozen var2 = var1.getConnection().registryAccess$v1_20_2();
         HashMap var3 = new HashMap();
         var2.registries()
            .forEach(
               var1x -> var3.put(
                     var1x.key$v1_19_3(),
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$serializeToNetwork$v1_19_3(
                        var1x.value$v1_19_3()
                     )
                  )
            );
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new net.minecraft.network.protocol.common.ClientboundUpdateTagsPacket(var3)
         );
      }
   }
}
