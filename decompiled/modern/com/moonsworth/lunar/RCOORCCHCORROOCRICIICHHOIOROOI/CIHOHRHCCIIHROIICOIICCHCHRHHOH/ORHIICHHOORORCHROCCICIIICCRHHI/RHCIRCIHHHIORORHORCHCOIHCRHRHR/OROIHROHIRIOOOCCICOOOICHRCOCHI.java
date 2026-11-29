package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import net.minecraft.client.Options;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.ChannelAccess.ChannelHandle;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({SoundEngine.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   @Final
   public Map<SoundInstance, ChannelHandle> instanceToChannel;
   @Final
   @Shadow
   public SoundManager soundManager;
   @Final
   @Shadow
   public Options options;
   @Shadow
   public boolean loaded;

   @Shadow
   public abstract void pause$v1_16_1();

   @Shadow
   public abstract void resume();

   @Shadow
   public abstract void pauseAllExcept$v1_21_6(SoundSource... var1);

   public void bridge$setPlayingSoundVolume(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, float var2) {
      float var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var2 * this.options.getSoundSourceVolume(SoundSource.MASTER) : var2;
      this.instanceToChannel
         .entrySet()
         .stream()
         .filter(
            var1x -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
                  ? var1x.getKey().getIdentifier$v1_21_11().equals(var1)
                  : var1x.getKey().getLocation$v1_16_1().equals(var1)
         )
         .forEach(var1x -> var1x.getValue().execute(var1xx -> var1xx.setVolume(var3)));
   }

   public void bridge$pause() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
         this.pause$v1_16_1();
      } else {
         this.pauseAllExcept$v1_21_6();
      }
   }

   public void bridge$resume() {
      this.resume();
   }

   public boolean bridge$isLoaded() {
      return this.loaded;
   }

   @Inject(
      method = {"calculateVolume"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$ignoreVolumeSettings(SoundInstance var1, CallbackInfoReturnable<Float> var2) {
      if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)this.soundManager)
         .bridge$shouldIgnoreVolumeSettings()) {
         var2.setReturnValue(
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var1.getVolume() * this.options.getSoundSourceVolume(SoundSource.MASTER) : var1.getVolume()
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Inject(
      method = {"calculateVolume$v1_19_pre"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$ignoreVolumeSettings$v1_19_pre(float var1, SoundSource var2, CallbackInfoReturnable<Float> var3) {
      if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)this.soundManager)
         .bridge$shouldIgnoreVolumeSettings()) {
         var3.setReturnValue(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var1 * this.options.getSoundSourceVolume(SoundSource.MASTER) : var1);
      }
   }
}
