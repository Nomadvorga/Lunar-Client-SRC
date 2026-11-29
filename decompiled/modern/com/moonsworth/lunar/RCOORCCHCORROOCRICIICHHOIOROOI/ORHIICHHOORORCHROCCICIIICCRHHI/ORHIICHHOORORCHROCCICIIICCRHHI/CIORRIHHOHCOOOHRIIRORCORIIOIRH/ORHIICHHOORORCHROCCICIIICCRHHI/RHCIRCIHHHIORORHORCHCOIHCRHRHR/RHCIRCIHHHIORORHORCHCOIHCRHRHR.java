package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.nio.file.DirectoryStream;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.server.packs.repository.FolderRepositorySource;
import net.minecraft.server.packs.repository.Pack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({FolderRepositorySource.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Unique
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$currentlyDiscovering = null;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"loadPacks$v1_19_3"},
      at = {@At("HEAD")}
   )
   private void lunar$markCurrentlyDiscovering(Consumer<Pack> var1, CallbackInfo var2) {
      lunar$currentlyDiscovering = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @WrapOperation(
      method = {"discoverPacks$v1_19_3", "discoverPacks$v1_20_2", "discoverPacks$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/nio/file/Files;newDirectoryStream(Ljava/nio/file/Path;)Ljava/nio/file/DirectoryStream;"
      )}
   )
   private static DirectoryStream<Path> lunar$applyPackFilter(Path var0, Operation<DirectoryStream<Path>> var1) {
      if (lunar$currentlyDiscovering != null && lunar$currentlyDiscovering.bridge$getPackFilters() != null) {
         List var2 = lunar$currentlyDiscovering.bridge$getPackFilters();
         final List var3 = var2.stream().map(var1x -> var0.resolve(var1x.replaceFirst("file/", ""))).toList();
         return new DirectoryStream<Path>() {
            @Override
            public Iterator<Path> iterator() {
               return var3.iterator();
            }

            @Override
            public void close() {
            }
         };
      } else {
         return (DirectoryStream<Path>)var1.call(new Object[]{var0});
      }
   }
}
