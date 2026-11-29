package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.renderer.entity.state.HitboxRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29
)
@Mixin({HitboxRenderState.class})
public interface CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Mutable
   @Accessor("red")
   void bridge$setRed(float var1);

   @Mutable
   @Accessor("green")
   void bridge$setGreen(float var1);

   @Mutable
   @Accessor("blue")
   void bridge$setBlue(float var1);
}
