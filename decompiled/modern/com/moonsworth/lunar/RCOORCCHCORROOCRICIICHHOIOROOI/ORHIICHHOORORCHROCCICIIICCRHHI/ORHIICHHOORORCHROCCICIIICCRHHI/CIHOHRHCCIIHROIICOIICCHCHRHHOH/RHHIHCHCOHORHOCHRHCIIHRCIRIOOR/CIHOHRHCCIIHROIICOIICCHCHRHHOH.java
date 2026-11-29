package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({RemotePlayer.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   extends AbstractClientPlayer
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Inject(
      method = {"hurt$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$entityLivingHurtEvent(DamageSource var1, float var2, CallbackInfoReturnable<Boolean> var3) {
      RORCHCRHRCIRHCHROIRCOCCICRHOIR var4 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            RORCHCRHRCIRHCHROIRCOCCICRHOIR.class, () -> new RORCHCRHRCIRHCHROIRCOCCICRHOIR(this, (OCHHHRRCORHOOIICIROCOCIORICCOH)var1, var2)
         );
      if (var4 != null && var4.isCancelled()) {
         var3.setReturnValue(false);
      }

      if (var2 == 0.0F) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OORCIIHOORHHCIHHHHCRCIRHOHOCOO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, false);
      }
   }

   @Inject(
      method = {"tick", "tick$v1_19_4"},
      at = {@At("TAIL")}
   )
   private void lunar$cosmeticPostUpdate(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH.class, () -> new CIORRIHHOHCOOOHRIIRORCORIIOIRH(this));
   }
}
