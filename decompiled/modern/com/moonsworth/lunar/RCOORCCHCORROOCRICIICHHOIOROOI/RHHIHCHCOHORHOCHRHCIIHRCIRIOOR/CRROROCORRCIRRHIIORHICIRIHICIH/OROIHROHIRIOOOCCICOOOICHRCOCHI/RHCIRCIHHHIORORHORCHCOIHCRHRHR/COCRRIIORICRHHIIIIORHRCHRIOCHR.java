package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.network.ConnectionProtocol;
import net.minecraft.network.ConnectionProtocol.CodecData;
import net.minecraft.network.ConnectionProtocol.PacketSet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.PacketType;

public abstract class COCRRIIORICRHHIIIIORHRCHRIOCHR implements HCCOHCHROCCHIOOHCORCHCOORICRIO {
   private final AtomicReference<Object> ORRHOIIIHICIOHOHCICOHROIIRCRHI = new AtomicReference<>();
   private final Class<?> OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH;
   private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC RRIHCORCOCCIRRHCRCRIRHOHIRHRIO;

   public COCRRIIORICRHHIIIIORHRCHRIOCHR(
      Class<?> var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var2,
      List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var3
   ) {
      this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH = var1;
      this.RRIHCORCOCCIRRHCRCRIRHOHIRHRIO = var2;
      var3.add(this);
   }

   private int COHCRIOHOHHOCRHIOICHHRHRCRCCCH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
         return ((PacketSet)ConnectionProtocol.PLAY.flows$v1_16_1.get(PacketFlow.CLIENTBOUND)).getId$v1_16_1(this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
         return ((PacketSet)ConnectionProtocol.PLAY.flows$v1_16_1.get(PacketFlow.CLIENTBOUND)).getId$v1_19_4(this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21
            ? ((CodecData)ConnectionProtocol.PLAY.flows$v1_20_2.get(PacketFlow.CLIENTBOUND)).packetSet.getId$v1_19_4(this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH)
            : -1;
      }
   }

   protected static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC OHOIRHHIIHOICOHCOCICHIOHICCCOH(
      Supplier<Object> var0
   ) {
      Object var1 = var0.get();
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 21 && var1 != null
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC)((PacketType)var1).id()
         : null;
   }

   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, int var2
   ) {
      return var1 != null ? var1.equals(this.RRIHCORCOCCIRRHCRCRIRHOHIRHRIO) : this.IRROORCCCHIHRRCCIHRORROIIHICOR() == var2;
   }

   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(Class<?> var1) {
      return this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH == null ? false : this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH.equals(var1);
   }

   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(Class<?> var1) {
      return this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH == null ? false : this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH.isAssignableFrom(var1);
   }

   @Generated
   public int IRROORCCCHIHRRCCIHRORROIIHICOR() {
      Object var1 = this.ORRHOIIIHICIOHOHCICOHROIIRCRHI.get();
      if (var1 == null) {
         synchronized (this.ORRHOIIIHICIOHOHCICOHROIIRCRHI) {
            var1 = this.ORRHOIIIHICIOHOHCICOHROIIRCRHI.get();
            if (var1 == null) {
               int var3 = this.COHCRIOHOHHOCRHIOICHHRHRCRCCCH();
               var1 = var3;
               this.ORRHOIIIHICIOHOHCICOHROIIRCRHI.set(var1);
            }
         }
      }

      return (Integer)var1;
   }

   @Generated
   public Class<?> RRRCIOOHIHIRCOCROCIOORCIRCIHOH() {
      return this.OCIOIRRIIHHIRHIOIHCOCCCOHCHHIH;
   }
}
