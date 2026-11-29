package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.network.protocol.game.VecDelta;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket.Pos;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket.PosRot;
import net.minecraft.network.protocol.game.VecDelta.Linear;
import net.minecraft.network.protocol.game.VecDelta.Stepped;
import net.minecraft.network.protocol.game.VecDelta.Stepped.DeltaStep;

public class IROORICIORORHHCIRCHOCRHIOOCHHR
   extends COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR {
   public IROORICIORORHHCIRCHOCRHIOOCHHR(List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var1) {
      super(
         ClientboundMoveEntityPacket.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH(() -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? null : GamePacketTypes.CLIENTBOUND_MOVE_ENTITY_POS_ROT),
         var1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Supplier<Object[]> var1, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      if (var2 instanceof Pos var3) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 40) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new Pos(var3.entityId, (short)(-var3.xa$v1_16_1), (short)(-var3.ya$v1_16_1), (short)(-var3.za$v1_16_1), var3.isOnGround())
            );
         }

         VecDelta var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3.delta$v26_3);
         if (var4 != null) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new Pos(var3.entityId, var4, var3.isOnGround())
            );
         }
      }

      if (var2 instanceof PosRot var5) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 40) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new PosRot(
                  var5.entityId, (short)(-var5.xa$v1_16_1), (short)(-var5.ya$v1_16_1), (short)(-var5.za$v1_16_1), var5.yRot, var5.xRot, var5.isOnGround()
               )
            );
         }

         VecDelta var6 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5.delta$v26_3);
         if (var6 != null) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new PosRot(var5.entityId, var6, var5.yRot, var5.xRot, var5.isOnGround())
            );
         }
      }

      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private VecDelta RHCIRCIHHHIORORHORCHCOIHCRHRHR(VecDelta var1) {
      if (var1 instanceof Linear var6) {
         return new Linear((short)(-var6.xa()), (short)(-var6.ya()), (short)(-var6.za()));
      } else if (!(var1 instanceof Stepped var2)) {
         return null;
      } else {
         ArrayList var3 = new ArrayList(var2.steps().size());

         for (int var4 = var2.steps().size() - 1; var4 >= 0; var4--) {
            DeltaStep var5 = (DeltaStep)var2.steps().get(var4);
            var3.add(new DeltaStep((short)(-var5.xa()), (short)(-var5.ya()), (short)(-var5.za()), var5.ticks()));
         }

         return new Stepped(var3);
      }
   }
}
