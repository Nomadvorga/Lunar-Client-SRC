package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.platform.NativeImage;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.BuiltInMetadata;
import net.minecraft.server.packs.FixedPathPackResources;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.VanillaPackResources;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.server.packs.resources.ResourceMetadata;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({VanillaPackResources.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Mutable
   @Final
   @Shadow
   public Set<String> namespaces$v1_16_1;
   @Final
   @Shadow
   public PackMetadataSection packMetadata$v1_17_0;
   @Final
   @Shadow
   public BuiltInMetadata metadata$v1_19_3;
   @Final
   @Shadow
   public PackLocationInfo location$v1_20_5;
   @Final
   @Shadow
   public ResourceMetadata builtInMetadata$v26_1;
   @Shadow
   @Final
   public FixedPathPackResources fullResources$v26_3;

   @Shadow
   public abstract InputStream getRootResource$v1_16_1(String var1);

   @Shadow
   public abstract IoSupplier<InputStream> getRootResource$v1_19_3(String... var1);

   @Shadow
   @NotNull
   public abstract String getName$v1_16_1();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Shadow
   @NotNull
   public abstract String packId$v1_19_3();

   @Shadow
   public abstract <T> T getMetadataSection$v1_16_1(MetadataSectionSerializer<T> var1);

   @Shadow
   public abstract InputStream getResource$v1_16_1(PackType var1, Identifier var2);

   @Shadow
   public abstract IoSupplier<InputStream> getResource$v1_19_3(PackType var1, Identifier var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/server/packs/PackLocationInfo;Lnet/minecraft/server/packs/BuiltInMetadata;Ljava/util/Set;Ljava/util/List;Ljava/util/Map;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addLunarNamespace$v1_20_5(PackLocationInfo var1, BuiltInMetadata var2, Set var3, List var4, Map var5, CallbackInfo var6) {
      this.lunar$addLunarNamespace();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/server/packs/PackLocationInfo;Lnet/minecraft/server/packs/resources/ResourceMetadata;Ljava/util/Set;Ljava/util/List;Ljava/util/Map;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addLunarNamespace$v26_1(PackLocationInfo var1, ResourceMetadata var2, Set var3, List var4, Map var5, CallbackInfo var6) {
      this.lunar$addLunarNamespace();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/server/packs/BuiltInMetadata;Ljava/util/Set;Ljava/util/List;Ljava/util/Map;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addLunarNamespace$v1_19_3(BuiltInMetadata var1, Set var2, List var3, Map var4, CallbackInfo var5) {
      this.lunar$addLunarNamespace();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/server/packs/metadata/pack/PackMetadataSection;[Ljava/lang/String;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addLunarNamespace$v1_17(PackMetadataSection var1, String[] var2, CallbackInfo var3) {
      this.lunar$addLunarNamespace();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"<init>([Ljava/lang/String;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addLunarNamespace$v1_16(String[] var1, CallbackInfo var2) {
      this.lunar$addLunarNamespace();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Unique
   private void lunar$addLunarNamespace() {
      this.namespaces$v1_16_1 = new HashSet<>(this.namespaces$v1_16_1);
      this.namespaces$v1_16_1.add("lunar");
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 39
   )
   @ModifyReturnValue(
      method = {"getResource$v1_19_3"},
      at = {@At("RETURN")}
   )
   private IoSupplier<InputStream> lunar$fallBackToResourcesIfNotFound(IoSupplier<InputStream> var1, PackType var2, Identifier var3) {
      if (var1 != null) {
         return var1;
      } else {
         String var4 = "/" + var2.getDirectory() + "/" + var3.getNamespace() + "/" + var3.getPath();
         URL var5 = CRROROCORRCIRRHIIORHICIRIHICIH.class.getResource(var4);
         return var5 == null ? null : var5::openStream;
      }
   }

   public InputStream bridge$getInputStream(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         IoSupplier var3 = this.fullResources$v26_3.getResource$v1_19_3(PackType.CLIENT_RESOURCES, (Identifier)var1);
         if (var3 == null) {
            throw new IOException("Couldn't find resource " + var1.bridge$getDomain() + ":" + var1.bridge$getPath());
         } else {
            return (InputStream)var3.get();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         IoSupplier var2 = this.getResource$v1_19_3(PackType.CLIENT_RESOURCES, (Identifier)var1);
         if (var2 == null) {
            throw new IOException("Couldn't find resource " + var1.bridge$getDomain() + ":" + var1.bridge$getPath());
         } else {
            return (InputStream)var2.get();
         }
      } else {
         return this.getResource$v1_16_1(PackType.CLIENT_RESOURCES, (Identifier)var1);
      }
   }

   public String bridge$getPackName() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return this.fullResources$v26_3.location().id();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return this.location$v1_20_5.id;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? this.packId$v1_19_3() : this.getName$v1_16_1();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getDescription() {
      PackMetadataSection var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var1 = (PackMetadataSection)this.fullResources$v26_3.getMetadataSection(PackMetadataSection.FALLBACK_TYPE$v1_21_9);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         var1 = (PackMetadataSection)this.builtInMetadata$v26_1.getSection$v1_21_4(PackMetadataSection.FALLBACK_TYPE$v1_21_9).orElse(null);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         var1 = (PackMetadataSection)this.metadata$v1_19_3.get$v1_21_4(PackMetadataSection.FALLBACK_TYPE$v1_21_9);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         var1 = (PackMetadataSection)this.metadata$v1_19_3.get$v1_21_4(PackMetadataSection.TYPE$v1_21_4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         var1 = (PackMetadataSection)this.metadata$v1_19_3.get$v1_19_3(PackMetadataSection.TYPE$v1_19_3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         var1 = this.packMetadata$v1_17_0;
      } else {
         var1 = this.getMetadataSection$v1_16_1((MetadataSectionSerializer<PackMetadataSection>)PackMetadataSection.SERIALIZER$v1_16_1);
      }

      return var1 == null
         ? null
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.description;
   }

   public Optional<BufferedImage> bridge$getPackImage() {
      try {
         InputStream var1 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            IoSupplier var2 = this.fullResources$v26_3.getRootResource(new String[]{"pack.png"});
            if (var2 != null) {
               var1 = (InputStream)var2.get();
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            IoSupplier var12 = this.getRootResource$v1_19_3("pack.png");
            if (var12 != null) {
               var1 = (InputStream)var12.get();
            }
         } else {
            var1 = this.getRootResource$v1_16_1("pack.png");
         }

         if (var1 == null) {
            return Optional.empty();
         } else {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var13 = null;

            try {
               var13 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)NativeImage.read(
                  var1
               );
               BufferedImage var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCHHRCIHCOHRRRRHCHRCCCROHICHIR()
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI(var13);
               var13.bridge$close();
               var13 = null;
               return Optional.ofNullable(var3);
            } catch (Exception var9) {
               var9.printStackTrace();
               if (var13 != null) {
                  var13.bridge$close();
               }
            } finally {
               var1.close();
            }

            return Optional.empty();
         }
      } catch (Throwable var11) {
         throw var11;
      }
   }
}
