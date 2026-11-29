package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.mojang.blaze3d.platform.NativeImage;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import net.minecraft.core.ClientAsset_v1_21_9.Texture;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
@Mixin({SkinTextureDownloader.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 29
   )
   @Inject(
      method = {"lambda$registerTextureInManager$2$v1_21_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/TextureManager;register(Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/renderer/texture/AbstractTexture;)V"
      )}
   )
   private static void lunar$onSkinAvailable(Minecraft var0, Identifier var1, NativeImage var2, CallbackInfoReturnable<Identifier> var3) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.class, () -> new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1)
                  )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   @Inject(
      method = {"lambda$registerTextureInManager$2$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/TextureManager;register(Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/renderer/texture/AbstractTexture;)V"
      )}
   )
   private static void lunar$onSkinAvailable(Identifier var0, NativeImage var1, Minecraft var2, CallbackInfoReturnable<Identifier> var3) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.class, () -> new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0)
                  )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"lambda$registerTextureInManager$2$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/TextureManager;register(Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/renderer/texture/AbstractTexture;)V"
      )}
   )
   private static void lunar$onSkinAvailable$v1_21_9(Texture var0, NativeImage var1, CallbackInfoReturnable<Texture> var2) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.class, () -> new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0.texturePath())
                  )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"lambda$registerTextureInManager$0$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/TextureManager;register(Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/renderer/texture/AbstractTexture;)V"
      )}
   )
   private static void lunar$onSkinAvailable$v26_1(Texture var0, NativeImage var1, CallbackInfoReturnable<Texture> var2) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.class, () -> new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0.texturePath())
                  )
         );
   }
}
