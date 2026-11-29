package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 38
)
@Mixin(
   targets = {"com.mojang.blaze3d.vertex.VertexMultiConsumer$Multiple"}
)
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Accessor("delegates")
   VertexConsumer[] lunar$getDelegates$v1_21_6();
}
