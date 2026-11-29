package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.Consumer;
import net.minecraft.client.resources.server.DownloadedPackSource;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.Pack.PackConstructor_v1_16_1;
import net.minecraft.server.packs.repository.Pack.PackConstructor_v1_16_5;
import net.minecraft.server.packs.repository.Pack.Position;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({DownloadedPackSource.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"loadPacks$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$cosmeticPack$injectCosmetics(Consumer<Pack> var1, PackConstructor_v1_16_1 var2, CallbackInfo var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOOIRCHOCHCICRHRHRIOCRORCORIIH()
         .forEach(
            var2x -> {
               String var3x = "lunar";
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
                  && var2x instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
                  )
                {
                  var3x = var4.CRCIOHCOIOCRHHRHHIIOCHHROIHORO;
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
                  && var2x instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5
                  )
                {
                  var3x = var5.ORHHRIHCHHRHOCRROICRROIRRCHIRR;
               }

               PackResources var6 = (PackResources)var2x;
               Pack var7 = Pack.create$v1_16_1(var3x, true, () -> var6, var2, Position.BOTTOM, PackSource.BUILT_IN);
               if (var7 != null) {
                  var1.accept(var7);
               } else {
                  throw new IllegalStateException("Lunar resource pack is null?");
               }
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 14
   )
   @Inject(
      method = {"loadPacks$v1_16_5"},
      at = {@At("HEAD")}
   )
   private void lunar$cosmeticPack$injectCosmetics(Consumer<Pack> var1, PackConstructor_v1_16_5 var2, CallbackInfo var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOOIRCHOCHCICRHRHRIOCRORCORIIH()
         .forEach(
            var2x -> {
               String var3x = "lunar";
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
                  && var2x instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
                  )
                {
                  var3x = var4.CRCIOHCOIOCRHHRHHIIOCHHROIHORO;
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
                  && var2x instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5
                  )
                {
                  var3x = var5.ORHHRIHCHHRHOCRROICRROIRRCHIRR;
               }

               PackResources var6 = (PackResources)var2x;
               Pack var7 = Pack.create$v1_16_5(var3x, true, () -> var6, var2, Position.BOTTOM, PackSource.BUILT_IN);
               if (var7 != null) {
                  var1.accept(var7);
               } else {
                  throw new IllegalStateException("Lunar resource pack is null?");
               }
            }
         );
   }
}
