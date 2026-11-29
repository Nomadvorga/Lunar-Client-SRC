package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Locale;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.resources.IoSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({PathPackResources.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 35
   )
   @Inject(
      method = {"getResource$v1_19_3(Lnet/minecraft/resources/Identifier;Ljava/nio/file/Path;)Lnet/minecraft/server/packs/resources/IoSupplier;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$getResource(Identifier var0, Path var1, CallbackInfoReturnable<IoSupplier<InputStream>> var2) {
      String var3 = var1.getParent().getFileName().toString();
      if (!ICRCIICHCHRORCHIHHCRCCICRIIOII.CHOCCIOCIHIIIRCCCCHCOCICRHIICH(lunar$getPathFromLocation(var3, var0))) {
         var2.setReturnValue(null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"getResource$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$getResource$v26_1(Path var0, Identifier var1, CallbackInfoReturnable<IoSupplier<InputStream>> var2) {
      String var3 = var0.getParent().getFileName().toString();
      if (!ICRCIICHCHRORCHIHHCRCCICRIIOII.CHOCCIOCIHIIIRCCCCHCOCICRHIICH(lunar$getPathFromLocation(var3, var1))) {
         var2.setReturnValue(null);
      }
   }

   @Unique
   private static String lunar$getPathFromLocation(String var0, Identifier var1) {
      return String.format(Locale.ROOT, "%s/%s/%s", var0, var1.getNamespace(), var1.getPath());
   }
}
