package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.client.gui.GuiComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 16
)
@Mixin({GuiComponent.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Inject(
      method = {"innerBlit$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;IIIIIIIFFII)V", "innerBlit$v1_16_1(Lcom/mojang/math/Matrix4f;IIIIIFFFF)V", "innerBlit$v1_19_3(Lorg/joml/Matrix4f;IIIIIFFFF)V", "innerBlit$v1_19_4(Lorg/joml/Matrix4f;IIIIIFFFFFFFF)V"},
      at = {@At("HEAD")}
   )
   private static void lunar$applyGuiTint(CallbackInfo var0) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICOOIHIRCHRHIRRORCOIRHOHROHHR();
   }

   @Inject(
      method = {"innerBlit$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;IIIIIIIFFII)V", "innerBlit$v1_16_1(Lcom/mojang/math/Matrix4f;IIIIIFFFF)V", "innerBlit$v1_19_3(Lorg/joml/Matrix4f;IIIIIFFFF)V", "innerBlit$v1_19_4(Lorg/joml/Matrix4f;IIIIIFFFFFFFF)V"},
      at = {@At("RETURN")}
   )
   private static void lunar$clearGuiTint(CallbackInfo var0) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OHOIOIROROCIHCHHCRHIOICIROIHRI();
   }
}
