package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.world.level.Explosion_v1_16_1;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({Explosion_v1_16_1.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public double x;
   @Final
   @Shadow
   public double y;
   @Final
   @Shadow
   public double z;
   @Final
   @Shadow
   public Level level;
   @Final
   @Shadow
   public float radius;

   @Inject(
      method = {"finalizeExplosion"},
      at = {@At("TAIL")}
   )
   private void lunar$finalizeExplosion(CallbackInfo var1) {
      if (this.level.isClientSide) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$submit(
               () -> ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                     .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        RORCHCRHRCIRHCHROIRCOCCICRHOIR.class,
                        () -> new RORCHCRHRCIRHCHROIRCOCCICRHOIR((CCCRIROROCORHRRIIOCIOHRCROIOHH)this.level, this.x, this.y, this.z, this.radius)
                     )
            );
      }
   }
}
