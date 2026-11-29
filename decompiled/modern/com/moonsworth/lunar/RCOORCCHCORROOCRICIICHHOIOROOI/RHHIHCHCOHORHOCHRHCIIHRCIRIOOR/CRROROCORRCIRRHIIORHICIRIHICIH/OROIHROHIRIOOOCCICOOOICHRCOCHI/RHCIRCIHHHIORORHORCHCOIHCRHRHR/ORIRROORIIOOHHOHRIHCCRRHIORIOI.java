package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.util.Util;
import net.minecraft.world.clock.ClockNetworkState;
import net.minecraft.world.level.gamerules.GameRules;

public class ORIRROORIIOOHHOHRIHCCRRHIORIOI
   extends COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIICOCHROOOORCCICIOIOHIOCCROHR {
   public ORIRROORIIOOHHOHRIHCCRRHIORIOI(List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var1) {
      super(
         ClientboundSetTimePacket.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH(() -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? null : GamePacketTypes.CLIENTBOUND_SET_TIME),
         var1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      ClientLevel var2 = (ClientLevel)var1;
      long var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? var2.getGameTime$v1_21_11() : var2.getGameTime$v1_16_1();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundSetTimePacket(
               var3,
               Util.mapValues$v1_21_5(var2.clockManager$v26_1().clocks$v26_3, var0 -> new ClockNetworkState(var0.totalTicks, var0.partialTick, var0.rate))
            )
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new ClientboundSetTimePacket(
                  var3,
                  Util.mapValues$v1_21_5(var2.clockManager$v26_1().clocks$v26_1, var0 -> new ClockNetworkState(var0.totalTicks, var0.partialTick, var0.rate))
               )
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new ClientboundSetTimePacket(
                  var3,
                  var1.bridge$getWorldTime(),
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25
                     ? var2.getGameRules$v1_16_1().getBoolean$v1_16_1(GameRules.RULE_DAYLIGHT$v1_16_1)
                     : var2.tickDayTime$v1_21_2
               )
            );
      }
   }
}
