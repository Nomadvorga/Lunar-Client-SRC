package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import net.minecraft.network.protocol.status.ServerStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({ServerStatus.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @Unique
   private String lunar$server;

   public String getLunarServer() {
      return this.lunar$server;
   }

   public void setLunarServer(String var1) {
      this.lunar$server = var1;
   }
}
