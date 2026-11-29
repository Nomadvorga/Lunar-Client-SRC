package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import net.minecraft.client.renderer.texture.SpriteContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({SpriteContents.class})
public class OCHHHRRCORHOOIICIROCOCIORICCOH implements CIHCCCICCIHOORHHIIORCHICRIROCI {
   @Unique
   private boolean lunar$shouldAlwaysAnimate = false;

   public void bridge$setShouldAlwaysAnimate(boolean var1) {
      this.lunar$shouldAlwaysAnimate = var1;
   }

   public boolean bridge$shouldAlwaysAnimate() {
      return this.lunar$shouldAlwaysAnimate;
   }
}
