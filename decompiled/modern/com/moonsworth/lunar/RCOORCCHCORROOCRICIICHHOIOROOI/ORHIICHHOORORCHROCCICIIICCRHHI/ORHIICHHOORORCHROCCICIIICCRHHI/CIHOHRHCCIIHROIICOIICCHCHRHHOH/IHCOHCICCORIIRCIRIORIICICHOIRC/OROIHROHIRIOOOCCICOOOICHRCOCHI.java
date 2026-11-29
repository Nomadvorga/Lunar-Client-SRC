package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHCOHCICCORIIRCIRIORIICICHOIRC;

import com.mojang.blaze3d.platform.NativeImage;
import com.moonsworth.lunar.client.util.CCHCIRIHRCIORCCICROORRCCRORRCC;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import net.minecraft.client.renderer.texture.SimpleTexture.TextureImage;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 27
)
@Mixin({TextureImage.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Redirect(
      method = {"load(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/texture/SimpleTexture$TextureImage;"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/NativeImage;read(Ljava/io/InputStream;)Lcom/mojang/blaze3d/platform/NativeImage;"
      )}
   )
   private static NativeImage lunar$read(InputStream var0, ResourceManager var1, Identifier var2) {
      try {
         if (!var2.path.contains(".webp")) {
            return NativeImage.read(var0);
         } else {
            BufferedImage var3 = CCHCIRIHRCIORCCICROORRCCRORRCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, null);
            return var3 == null
               ? NativeImage.read(var0)
               : (NativeImage)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCHHRCIHCOHRRRRHCHRCCCROHICHIR()
                  .ORHIICHHOORORCHROCCICIIICCRHHI(var3);
         }
      } catch (Throwable var4) {
         throw var4;
      }
   }
}
