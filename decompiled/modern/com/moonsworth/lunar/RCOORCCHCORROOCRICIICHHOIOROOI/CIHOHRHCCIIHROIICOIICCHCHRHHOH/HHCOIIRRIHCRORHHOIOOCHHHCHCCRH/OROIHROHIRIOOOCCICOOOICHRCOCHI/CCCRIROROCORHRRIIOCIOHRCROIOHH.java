package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.platform.NativeImage;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.FixedPathPackResources;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.IoSupplier;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({FixedPathPackResources.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR,
   PackResources {
   @Shadow
   @Final
   @Mutable
   public Set<String> namespaces;
   @Shadow
   @Final
   public List<Path> rootPaths;

   @Shadow
   public abstract PackLocationInfo location();

   @Shadow
   @Nullable
   public abstract IoSupplier<InputStream> getRootResource(String... var1);

   @Shadow
   public abstract void close();

   public InputStream bridge$getInputStream(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      IoSupplier var2 = this.getResource$v1_19_3(PackType.CLIENT_RESOURCES, (Identifier)var1);
      if (var2 == null) {
         throw new IOException("Couldn't find resource " + var1.bridge$getDomain() + ":" + var1.bridge$getPath());
      } else {
         return (InputStream)var2.get();
      }
   }

   public Optional<BufferedImage> bridge$getPackImage() {
      try {
         try {
            InputStream var1 = null;
            IoSupplier var2 = this.getRootResource("pack.png");
            if (var2 != null) {
               var1 = (InputStream)var2.get();
            }

            if (var1 == null) {
               return Optional.empty();
            } else {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var3 = null;

               Optional var5;
               try {
                  var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)NativeImage.read(
                     var1
                  );
                  BufferedImage var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCHHRCIHCOHRRRRHCHRCCCROHICHIR()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(var3);
                  var3.bridge$close();
                  var3 = null;
                  var5 = Optional.ofNullable(var4);
               } catch (Exception var11) {
                  if (var3 != null) {
                     var3.bridge$close();
                  }

                  return Optional.empty();
               } finally {
                  var1.close();
               }

               return var5;
            }
         } catch (FileNotFoundException var13) {
            return Optional.empty();
         }
      } catch (Throwable var14) {
         throw var14;
      }
   }

   public void bridge$close() {
      this.close();
   }

   public String bridge$getPackName() {
      return this.location().id();
   }

   public boolean bridge$hasPath(String var1) {
      for (Path var3 : this.rootPaths) {
         if (new File(var3.toFile(), var1).exists()) {
            return true;
         }
      }

      return false;
   }

   @Inject(
      method = {"<init>(Lnet/minecraft/server/packs/PackLocationInfo;Lnet/minecraft/server/packs/resources/ResourceMetadata;Ljava/util/Set;Ljava/util/List;Ljava/util/Map;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addLunarNamespace$v26_1(CallbackInfo var1) {
      this.lunar$addLunarNamespace();
   }

   @Unique
   private void lunar$addLunarNamespace() {
      this.namespaces = new HashSet<>(this.namespaces);
      this.namespaces.add("lunar");
   }

   @ModifyReturnValue(
      method = {"getResource"},
      at = {@At("RETURN")}
   )
   private IoSupplier<InputStream> lunar$fallBackToResourcesIfNotFound(IoSupplier<InputStream> var1, PackType var2, Identifier var3) {
      if (var1 != null) {
         return var1;
      } else {
         String var4 = "/" + var2.getDirectory() + "/" + var3.getNamespace() + "/" + var3.getPath();
         URL var5 = FixedPathPackResources.class.getResource(var4);
         return var5 == null ? null : var5::openStream;
      }
   }
}
