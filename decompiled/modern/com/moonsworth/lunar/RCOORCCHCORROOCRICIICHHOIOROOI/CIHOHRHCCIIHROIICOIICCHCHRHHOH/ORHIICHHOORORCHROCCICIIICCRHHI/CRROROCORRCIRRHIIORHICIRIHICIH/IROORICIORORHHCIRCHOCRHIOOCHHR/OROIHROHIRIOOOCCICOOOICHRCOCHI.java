package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import net.minecraft.client.renderer.texture.SpriteContents.AnimatedTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({AnimatedTexture.class})
public interface OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Invoker("getFrameX")
   int bridge$getFrameX(int var1);

   @Invoker("getFrameY")
   int bridge$getFrameY(int var1);
}
