package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackMetadataResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.repository.BuiltInPackSource;
import net.minecraft.server.packs.repository.KnownPack;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.Pack.Metadata;
import net.minecraft.server.packs.repository.Pack.Position;
import net.minecraft.world.flag.FeatureFlagSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({BuiltInPackSource.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"loadPacks"},
      at = {@At("HEAD")}
   )
   public void lunar$injectCosmetics(Consumer<Pack> var1, CallbackInfo var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOOIRCHOCHCICRHRHRIOCRORCORIIH()
         .forEach(
            var1x -> {
               PackResources var2x = (PackResources)var1x;
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2x;
               String var4 = var3.ORHHRIHCHHRHOCRROICRROIRRCHIRR;
               String var5 = var3.CHRRCORHIICCOIROOHHCCRIIHICRII;
               String var6 = var3.IHOIHRIHROHOHOIIICHRIOCIOOCCCI;
               MutableComponent_v1_19_pre var7 = Component.literal$v1_19_pre(var6);
               Metadata var8;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                  var8 = Metadata.newInstance$v1_20_2(var7, PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of());
               } else {
                  var8 = Metadata.newInstance$v1_19_3(
                     var7,
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRCRICRRRCOCCIOIICCCORRHHIROHH(),
                     FeatureFlagSet.of()
                  );
               }

               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (var1xx, var2xx) -> var2x
               );
               MutableComponent_v1_19_pre var11 = Component.literal$v1_19_pre(var5);
               Pack var10;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
                  String var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
                     ? SharedConstants.getCurrentVersion$v1_18_1().id$v1_21_6()
                     : SharedConstants.getCurrentVersion$v1_18_1().getId$v1_19_4();
                  KnownPack var13 = KnownPack.newInstance(var4, "1.0", var12);
                  PackLocationInfo var14 = PackLocationInfo.newInstance(var4, var11, PackSource.BUILT_IN, Optional.of(var13));
                  PackSelectionConfig var15 = PackSelectionConfig.newInstance(true, Position.BOTTOM, true);
                  Metadata var16 = Metadata.newInstance$v1_20_2(var7, PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of());
                  var10 = Pack.newInstance$v1_20_5(var14, var9, var16, var15);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                  var10 = Pack.create$v1_20_2(var4, var11, true, var9, var8, Position.BOTTOM, true, PackSource.DEFAULT);
               } else {
                  var10 = Pack.create$v1_19_3(var4, var11, true, var9, var8, PackType.CLIENT_RESOURCES, Position.BOTTOM, true, PackSource.DEFAULT);
               }

               if (var10 == null) {
                  try {
                     PackMetadataSection var18 = null;
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                        if (var2x instanceof PackMetadataResources var19) {
                           var18 = (PackMetadataSection)var19.getMetadataSection(PackMetadataSection.FALLBACK_TYPE$v1_21_9);
                        }
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
                        var18 = (PackMetadataSection)var2x.getMetadataSection$v1_21_4(PackMetadataSection.FALLBACK_TYPE$v1_21_9);
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
                        var18 = (PackMetadataSection)var2x.getMetadataSection$v1_21_4(PackMetadataSection.TYPE$v1_21_4);
                     } else {
                        var18 = (PackMetadataSection)var2x.getMetadataSection$v1_16_1(PackMetadataSection.TYPE$v1_19_3);
                     }

                     System.out.println("metadataSection.description = " + (var18 == null ? null : var18.description));
                  } catch (Exception var17) {
                     var17.printStackTrace();
                  }

                  throw new IllegalStateException("Lunar Resource Pack is null?!");
               } else {
                  var1.accept(var10);
               }
            }
         );
   }
}
