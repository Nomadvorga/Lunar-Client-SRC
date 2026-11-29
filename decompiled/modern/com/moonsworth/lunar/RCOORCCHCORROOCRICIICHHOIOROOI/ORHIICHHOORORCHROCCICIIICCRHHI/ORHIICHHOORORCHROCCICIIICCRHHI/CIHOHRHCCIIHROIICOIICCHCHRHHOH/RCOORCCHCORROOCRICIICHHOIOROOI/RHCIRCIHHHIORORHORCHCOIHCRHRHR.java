package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.client.particle.ElderGuardianParticle;
import net.minecraft.client.particle.ElderGuardianParticleGroup;
import net.minecraft.client.particle.ElderGuardianParticleGroup.ElderGuardianParticleRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({ElderGuardianParticleGroup.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Redirect(
      method = {"extractRenderState$v1_21_9", "extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/stream/Stream;map(Ljava/util/function/Function;)Ljava/util/stream/Stream;"
      )}
   )
   private <T extends ElderGuardianParticle, R extends ElderGuardianParticleRenderState> Stream<R> lunar$filterVisibleParticles(
      Stream<T> var1, Function<T, R> var2
   ) {
      return var1.filter(
            var0 -> !((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var0)
                  .IHHOHCHRORHCOOIOOHRIIRCOHIRRHR()
         )
         .map(var2);
   }
}
