package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer_v1_21_6;
import net.minecraft.client.gui.render.state.pip.GuiEntityRenderState;
import net.minecraft.client.gui.render.state.pip.PictureInPictureRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 35
)
@Mixin(
   value = {PictureInPictureRenderer_v1_21_6.class},
   priority = 1001
)
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH {
   @Unique
   @Nullable
   private static Matrix3x2f lunar$pipBlitPose(Matrix3x2fc var0, PictureInPictureRenderState var1) {
      if (var0 != PictureInPictureRenderState.IDENTITY_POSE) {
         return null;
      } else if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCOROCIRRHOCRIIOCOIHHRRHCRCHC()
         )
       {
         return null;
      } else {
         CRORHCOICCROICICCIOHROHOCIROOR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen();
         if (var2 == null) {
            return null;
         } else if (var1 instanceof GuiEntityRenderState) {
            return null;
         } else {
            float var3 = (float)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .HIRIIRCOORCHCRIHCIRCCCHRICCOIO()
               .ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2);
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IORORCHRIOCCIHOIOORIOOCOOICICI()
               .OOHCHRCROIOCCCICIHCHORROHCCROR();
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5 = var4.isEnabled()
               ? var4.CRORHCOICCROICICCIOHROHOCIROOR(var1)
               : null;
            if (var5 == null) {
               return var3 == 1.0F ? null : new Matrix3x2f().scale(var3, var3);
            } else {
               float var6 = var3 * var5.scale();
               return new Matrix3x2f().translate(var5.OIHCRIIORRICIHROOICHOCHRRHOOOI() * var3, var5.IOHRRIICIRCOICHHRRCRIOICCCHIHO() * var3).scale(var6, var6);
            }
         }
      }
   }

   @ModifyArg(
      method = {"blitTexture"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/state/BlitRenderState;<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2f;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
      )},
      index = 2
   )
   private Matrix3x2f lunar$scalePipBlitPose$v1_21_6(Matrix3x2f var1, @Local(argsOnly = true) PictureInPictureRenderState var2) {
      Matrix3x2f var3 = lunar$pipBlitPose(var1, var2);
      return var3 == null ? var1 : var3;
   }
}
