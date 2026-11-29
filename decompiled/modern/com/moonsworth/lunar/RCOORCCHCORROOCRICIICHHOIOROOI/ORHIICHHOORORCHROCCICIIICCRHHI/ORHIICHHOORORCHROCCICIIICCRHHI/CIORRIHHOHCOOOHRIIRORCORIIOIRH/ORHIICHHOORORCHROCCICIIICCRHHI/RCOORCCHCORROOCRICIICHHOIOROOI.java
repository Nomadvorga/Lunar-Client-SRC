package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.SpriteLoader;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.SpriteLoader.Preparations;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({SpriteLoader.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Redirect(
      method = {"stitch"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/concurrent/CompletableFuture;runAsync(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;"
      )},
      require = 1
   )
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private CompletableFuture<Void> lunar$skipSequentialMips(Runnable var1, Executor var2) {
      return !CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()
         ? CompletableFuture.runAsync(var1, var2)
         : CompletableFuture.completedFuture(null);
   }

   @Inject(
      method = {"stitch"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 1
   )
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private void lunar$parallelMips(List<SpriteContents> var1, int var2, Executor var3, CallbackInfoReturnable<Preparations> var4) {
      if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         Preparations var5 = (Preparations)var4.getReturnValue();
         int var6 = var5.mipLevel();
         CompletableFuture var7 = CompletableFuture.allOf(
            var5.regions()
               .values()
               .stream()
               .sorted(Comparator.<TextureAtlasSprite>comparingInt(var0 -> var0.contents$v1_19_3().width() * var0.contents$v1_19_3().height()).reversed())
               .map(var2x -> CompletableFuture.runAsync(() -> var2x.contents$v1_19_3().increaseMipLevel(var6), var3))
               .toArray(CompletableFuture[]::new)
         );
         var4.setReturnValue(new Preparations(var5.width(), var5.height(), var6, var5.missing(), var5.regions(), var7));
      }
   }
}
