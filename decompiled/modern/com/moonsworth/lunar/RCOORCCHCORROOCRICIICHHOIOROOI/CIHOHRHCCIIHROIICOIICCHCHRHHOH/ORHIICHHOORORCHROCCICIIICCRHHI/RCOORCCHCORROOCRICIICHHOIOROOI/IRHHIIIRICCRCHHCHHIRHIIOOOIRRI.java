package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.multiplayer.ServerData.Type;
import net.minecraft.nbt.ListTag;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ServerList.class})
public abstract class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Final
   @Shadow
   public List<ServerData> serverList;
   @Final
   @Shadow
   public Minecraft minecraft;

   @Shadow
   public abstract ServerData get(int var1);

   @Shadow
   public abstract void load();

   @Shadow
   public abstract void save();

   @Inject(
      method = {"swap(II)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void impl$swapServers(int var1, int var2, CallbackInfo var3) {
      if (!this.bridge$canSwapServers(var1, var2)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"load"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;clear()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void lunar$addPinned(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null) {
         IICORCHRCRCHRIRHCRRORIIRORCHCC var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .HOCROHCHRORCRHRCCOIHHHRICRHCHR();

         for (com.moonsworth.lunar.client.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH.ORHIICHHOORORCHROCCICIIICCRHHI var4 : var2.OCROIOHRIIOORHCOOCHHORCICCRIRC().values()) {
            ServerData var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
               ? ServerData.newInstance$v1_20_2(var4.name(), var4.CHOHOIIROIOIICIHIOOIROCOOHCCIO(), Type.OTHER)
               : ServerData.newInstance$v1_16_1(var4.name(), var4.CHOHOIIROIOIICIHIOOIROCOOHCCIO(), false);
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var5;
            var6.bridge$setIsPinned(true);
            var2.RCOORCCHCORROOCRICIICHHOIOROOI(var6);
            this.serverList.add(var5);
         }
      }
   }

   @WrapWithCondition(
      method = {"save"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/nbt/ListTag;add(Ljava/lang/Object;)Z",
         ordinal = 0
      )}
   )
   private boolean lunar$dontSavePinnedServers(ListTag var1, Object var2, @Local ServerData var3) {
      return !((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var3)
         .bridge$isPinned();
   }

   public void bridge$load() {
      this.load();
   }

   public void bridge$add(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      this.serverList.add((ServerData)var1);
   }

   public void bridge$save() {
      this.save();
   }

   public boolean bridge$containsUnpinnedAddress(String var1) {
      for (ServerData var3 : this.serverList) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var3;
         if (!var4.bridge$isPinned() && var1.equalsIgnoreCase(var4.bridge$serverIP())) {
            return true;
         }
      }

      return false;
   }

   public boolean bridge$canSwapServers(int var1, int var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.get(
         var1
      );
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.get(
         var2
      );
      return !var3.bridge$isPinned() && !var4.bridge$isPinned();
   }
}
