package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractSoundInstance.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public Sound sound;
   @Shadow
   public float volume;
   @Shadow
   public float pitch;
   @Final
   @Shadow
   public Identifier identifier;

   @ModifyReturnValue(
      method = {"getVolume"},
      at = {@At("RETURN")}
   )
   private float lunar$getVolume(float var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      if (var2 != null) {
         var1 *= var2.HOHIRHHCCORHCOHIHICCHIICOOHCRI().IHICICHCOORHOORIRORCRIOHHIIHHC();
      }

      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCICOOROOIHHHHOCICIHRORRHCIRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCICOOROOIHHHHOCICIHRORRHCIRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOHRCOCIIHHOHRHHHCRRIICCCRCC()
         .RCOCOROORHHHRRRORIRRIHIRRHHRRC()
         .get((RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.identifier);
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RICOHRCOCIIHHOHRHHHCRRIICCCRCC().isEnabled()
            && var3 != null
         ? var1 * (float)var3.getVolume() * 0.01F
         : var1;
   }

   @Inject(
      method = {"getVolume"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$getVolume$head(CallbackInfoReturnable<Float> var1) {
      if (this.sound == null) {
         var1.setReturnValue(this.volume);
      }
   }

   @Inject(
      method = {"getPitch"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$getPitch(CallbackInfoReturnable<Float> var1) {
      if (this.sound == null) {
         var1.setReturnValue(this.pitch);
      }
   }
}
