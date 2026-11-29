package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackMetadataResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.repository.Pack.Metadata;
import net.minecraft.server.packs.repository.Pack.ResourcesSupplier;
import org.jetbrains.annotations.NotNull;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ResourcesSupplier {
   private final BiFunction<String, Metadata, PackResources> HCCCORCHHHHHHOIROCHHRIHOCIHOHH;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(BiFunction<String, Metadata, PackResources> var1) {
      this.HCCCORCHHHHHHOIROCHHRIHOCIHOHH = var1;
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @NotNull
   public PackResources open$v1_19_3(String var1) {
      return this.HCCCORCHHHHHHOIROCHHRIHOCIHOHH.apply(var1, null);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @NotNull
   public PackResources openPrimary$v1_20_2(String var1) {
      return this.HCCCORCHHHHHHOIROCHHRIHOCIHOHH.apply(var1, null);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 21
   )
   @NotNull
   public PackResources openFull$v1_20_2(String var1, Metadata var2) {
      return this.HCCCORCHHHHHHOIROCHHRIHOCIHOHH.apply(var1, var2);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 39
   )
   @NotNull
   public PackResources openPrimary$v1_20_5(PackLocationInfo var1) {
      return this.HCCCORCHHHHHHOIROCHHRIHOCIHOHH.apply(var1.id, null);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 39
   )
   @NotNull
   public PackResources openFull$v1_20_5(PackLocationInfo var1, Metadata var2) {
      return this.HCCCORCHHHHHHOIROCHHRIHOCIHOHH.apply(var1.id, var2);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public PackMetadataResources openMetadata$v26_3(PackLocationInfo var1) {
      return (PackMetadataResources)this.HCCCORCHHHHHHOIROCHHRIHOCIHOHH.apply(var1.id(), null);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public Stream<PackResources> openResources$v26_3(PackLocationInfo var1, Metadata var2) {
      return Stream.of(this.HCCCORCHHHHHHOIROCHHRIHOCIHOHH.apply(var1.id(), var2));
   }
}
