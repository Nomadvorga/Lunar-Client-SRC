package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Option;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 11
)
@Mixin({Options.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR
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
      max = 11
   )
   @Inject(
      method = {"setOptionValueOF$v1_16_5"},
      at = {@At("HEAD")}
   )
   private void lunar$setOptionValueOF$head$v1_16(Option var1, int var2, CallbackInfo var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
         .ifPresent(var0 -> var0.setReloading(true));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @Inject(
      method = {"setOptionValueOF$v1_16_5"},
      at = {@At("RETURN")}
   )
   private void lunar$setOptionValueOF$tail$v1_16(Option var1, int var2, CallbackInfo var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
         .ifPresent(var0 -> var0.setReloading(false));
   }

   @Inject(
      method = {"setOptionValueOF$v1_16_5"},
      at = {@At("TAIL")}
   )
   private void lunar$onOptionsChange(Option var1, int var2, CallbackInfo var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 9) {
         if (var1 == Option.RENDER_REGIONS$v1_17_1) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
               .IHOIIRRRRIOOORIRCCCHROICHIICHR()
               .CHRCHOIOIOIHHCCHHRIOOIORHOHIHO(this.ofRenderRegions);
         }
      } else if (var1 == Option.RENDER_REGIONS$v1_16_5) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .IHOIIRRRRIOOORIRCCCHROICHIICHR()
            .CHRCHOIOIOIHHCCHHRIOOIORHOHIHO(this.ofRenderRegions);
      }
   }
}
