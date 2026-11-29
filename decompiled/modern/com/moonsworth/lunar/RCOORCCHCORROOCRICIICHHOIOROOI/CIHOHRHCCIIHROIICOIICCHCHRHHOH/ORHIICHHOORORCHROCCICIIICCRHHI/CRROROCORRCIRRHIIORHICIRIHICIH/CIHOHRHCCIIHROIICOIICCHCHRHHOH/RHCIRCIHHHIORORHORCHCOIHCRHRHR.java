package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.renderer.culling.Frustum;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Frustum.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @Invoker("cubeInFrustum$v1_16_1")
   boolean bridge$cubeInFrustum$v1_16_1(double var1, double var3, double var5, double var7, double var9, double var11);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Invoker("cubeInFrustum$v1_21_2")
   int bridge$cubeInFrustum$v1_21_2(double var1, double var3, double var5, double var7, double var9, double var11);
}
