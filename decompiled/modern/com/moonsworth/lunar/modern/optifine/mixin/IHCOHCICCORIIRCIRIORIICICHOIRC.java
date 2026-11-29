package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.optifine.config.Option;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 13
)
@Mixin({Options.class})
public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public KeyMapping ofKeyBindZoom;
   @Shadow
   public boolean ofRenderRegions;

   @Shadow
   public abstract void updateVSync();

   public void bridge$updateVSync() {
      this.updateVSync();
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> bridge$getZoomKey() {
      return Optional.of(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.ofKeyBindZoom
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 13
   )
   @Inject(
      method = {"setOptionValueOF$v1_19_0"},
      at = {@At("HEAD")}
   )
   private void lunar$setOptionValueOF$head$v1_19(OptionInstance var1, int var2, CallbackInfo var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
         .ifPresent(var0 -> var0.setReloading(true));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 13
   )
   @Inject(
      method = {"setOptionValueOF$v1_19_0"},
      at = {@At("RETURN")}
   )
   private void lunar$setOptionValueOF$tail$v1_19(OptionInstance var1, int var2, CallbackInfo var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
         .ifPresent(var0 -> var0.setReloading(false));
   }

   @Inject(
      method = {"setOptionValueOF$v1_19_0"},
      at = {@At("TAIL")}
   )
   private void lunar$onOptionsChange(OptionInstance var1, int var2, CallbackInfo var3) {
      if (var1 == Option.RENDER_REGIONS) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .IHOIIRRRRIOOORIRCCCHROICHIICHR()
            .CHRCHOIOIOIHHCCHHRIOOIORHOHIHO(this.ofRenderRegions);
      }
   }
}
