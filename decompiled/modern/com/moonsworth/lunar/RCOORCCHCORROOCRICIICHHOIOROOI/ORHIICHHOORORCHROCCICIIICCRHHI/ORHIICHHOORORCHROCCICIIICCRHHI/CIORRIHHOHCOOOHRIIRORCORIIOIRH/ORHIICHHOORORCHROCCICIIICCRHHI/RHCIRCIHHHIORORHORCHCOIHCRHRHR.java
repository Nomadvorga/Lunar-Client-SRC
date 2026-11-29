package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import java.io.InputStream;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin({PathPackResources.class, FilePackResources.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"hasResource$v1_16_1", "hasResource", "method_14393"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hasResourceNameAbstract(String var1, CallbackInfoReturnable<Boolean> var2) {
      if (!ICRCIICHCHRORCHIHHCRCCICRIIOII.CHOCCIOCIHIIIRCCCCHCOCICRHIICH(var1)) {
         var2.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"getResource$v1_19_3(Lnet/minecraft/server/packs/PackType;Lnet/minecraft/resources/Identifier;)Lnet/minecraft/server/packs/resources/IoSupplier;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$getResource(PackType var1, Identifier var2, CallbackInfoReturnable<IoSupplier<InputStream>> var3) {
      if (!ICRCIICHCHRORCHIHHCRCCICRIIOII.CHOCCIOCIHIIIRCCCCHCOCICRHIICH(var2.toString())) {
         var3.setReturnValue(null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @ModifyVariable(
      method = {"listResources$v1_19_3"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private ResourceOutput lunar$listResources(ResourceOutput var1, PackType var2) {
      return (var2x, var3) -> {
         if (ICRCIICHCHRORCHIHHCRCCICRIIOII.CHOCCIOCIHIIIRCCCCHCOCICRHIICH(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.bridge$getPathFromLocation$v1_19_3(
               var2, var2x
            )
         )) {
            var1.accept(var2x, var3);
         }
      };
   }
}
