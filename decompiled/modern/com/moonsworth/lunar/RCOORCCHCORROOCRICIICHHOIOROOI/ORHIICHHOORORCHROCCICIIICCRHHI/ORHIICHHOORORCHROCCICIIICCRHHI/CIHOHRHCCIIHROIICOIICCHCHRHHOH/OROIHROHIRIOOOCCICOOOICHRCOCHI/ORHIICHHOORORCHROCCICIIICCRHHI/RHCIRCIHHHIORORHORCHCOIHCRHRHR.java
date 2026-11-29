package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.font.GlyphProvider.Conditional;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.gui.font.FontOption;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.gui.font.FontManager.Preparation;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({FontManager.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private volatile Executor lunar$taskExecutor;
   @Unique
   private final Map<Identifier, CompletableFuture<CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR>> lunar$selections = new ConcurrentHashMap<>();

   @Shadow
   public static Set<FontOption> getFontOptions$v1_20_5(Options var0) {
      throw new AssertionError();
   }

   @Shadow
   public static Conditional createFallbackProvider$v1_20_5() {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"prepare$v1_20_0"},
      at = {@At("HEAD")}
   )
   private void lunar$captureExecutor(ResourceManager var1, Executor var2, CallbackInfoReturnable<CompletableFuture<Preparation>> var3) {
      this.lunar$taskExecutor = var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"resolveProviders$v1_20_5"},
      at = {@At("RETURN")}
   )
   private void lunar$kickoffSelections(List<?> var1, CallbackInfoReturnable<Map<Identifier, List<Conditional>>> var2) {
      if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         Map var3 = (Map)var2.getReturnValue();
         Set var4 = getFontOptions$v1_20_5(Minecraft.getInstance().options);
         Conditional var5 = createFallbackProvider$v1_20_5();
         this.lunar$selections.clear();
         var3.forEach(
            (var3x, var4x) -> {
               var4x.add(0, var5);
               this.lunar$selections
                  .put(
                     var3x,
                     CompletableFuture.supplyAsync(
                        () -> CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(Lists.reverse(var4x), var4), this.lunar$taskExecutor
                     )
                  );
            }
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"finalizeProviderLoading$v1_20_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$skipWarmup(List<Conditional> var1, Conditional var2, CallbackInfo var3) {
      if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Redirect(
      method = {"createFontSet$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/font/FontSet;reload(Ljava/util/List;Ljava/util/Set;)V"
      )}
   )
   private void lunar$applySelectionIfPresent(FontSet var1, List<Conditional> var2, Set<FontOption> var3, Identifier var4) {
      if (!CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         var1.reload$v1_20_5(var2, var3);
      } else {
         CompletableFuture var5 = this.lunar$selections.remove(var4);
         if (var5 != null) {
            ((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1).lunar$applySelection(var2, (CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5.join());
         } else {
            var1.reload$v1_20_5(var2, var3);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"updateOptions$v1_20_5"},
      at = {@At("TAIL")}
   )
   private void lunar$invalidateTextCache$v26_1(Options var1, CallbackInfo var2) {
      OOCOCHORHCRCROHCICCHIIRCHCOIIR.invalidate();
   }
}
