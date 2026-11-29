package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerStatusPinger;
import net.minecraft.server.network.EventLoopGroupHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ServerStatusPinger.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   public abstract void tick();

   @Shadow
   public abstract void pingServer$v1_16_1(ServerData var1, Runnable var2);

   @Shadow
   public abstract void pingServer$v1_20_5(ServerData var1, Runnable var2, Runnable var3);

   @Shadow
   public abstract void pingServer$v1_21_11(ServerData var1, Runnable var2, Runnable var3, EventLoopGroupHolder var4);

   public void bridge$ping(ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         boolean var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$isNativeTransport();
         this.pingServer$v1_21_11((ServerData)var1, () -> {
         }, () -> {
         }, EventLoopGroupHolder.remote(var2));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.pingServer$v1_20_5((ServerData)var1, () -> {
         }, () -> {
         });
      } else {
         this.pingServer$v1_16_1((ServerData)var1, () -> {
         });
      }
   }

   public void bridge$tick() {
      this.tick();
   }
}
