package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer_v26_1;
import net.minecraft.client.renderer.state.gui.pip.GuiEntityRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin(
   value = {PictureInPictureRenderer_v26_1.class},
   priority = 1001
)
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Unique
   @Nullable
   private static Matrix3x2f lunar$pipBlitPose(Matrix3x2fc var0, PictureInPictureRenderState var1) {
      Object var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? PictureInPictureRenderState.IDENTITY_POSE$v26_2
         : PictureInPictureRenderState.IDENTITY_POSE$v26_1;
      if (var0 != var2) {
         return null;
      } else if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCOROCIRRHOCRIIOCOIHHRRHCRCHC()
         )
       {
         return null;
      } else {
         CRORHCOICCROICICCIOHROHOCIROOR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen();
         if (var3 == null) {
            return null;
         } else if (var1 instanceof GuiEntityRenderState) {
            return null;
         } else {
            float var4 = (float)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .HIRIIRCOORCHCRIHCIRCCCHRICCOIO()
               .ORIRROORIIOOHHOHRIHCCRRHIORIOI(var3);
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IORORCHRIOCCIHOIOORIOOCOOICICI()
               .OOHCHRCROIOCCCICIHCHORROHCCROR();
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var6 = var5.isEnabled()
               ? var5.CRORHCOICCROICICCIOHROHOCIROOR(var1)
               : null;
            if (var6 == null) {
               return var4 == 1.0F ? null : new Matrix3x2f().scale(var4, var4);
            } else {
               float var7 = var4 * var6.scale();
               return new Matrix3x2f().translate(var6.OIHCRIIORRICIHROOICHOCHRRHOOOI() * var4, var6.IOHRRIICIRCOICHHRRCRIOICCCHIHO() * var4).scale(var7, var7);
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @ModifyArg(
      method = {"blitTexture"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/state/gui/BlitRenderState;<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2f;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
      )},
      index = 2
   )
   private Matrix3x2f lunar$scalePipBlitPose$v26_1(Matrix3x2f var1, @Local(argsOnly = true) PictureInPictureRenderState var2) {
      Matrix3x2f var3 = lunar$pipBlitPose(var1, var2);
      return var3 == null ? var1 : var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyArg(
      method = {"blitTexture"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/state/gui/BlitRenderState;<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
      )},
      index = 2
   )
   private Matrix3x2fc lunar$scalePipBlitPose$v26_2(Matrix3x2fc var1, @Local(argsOnly = true) PictureInPictureRenderState var2) {
      Matrix3x2f var3 = lunar$pipBlitPose(var1, var2);
      return (Matrix3x2fc)(var3 == null ? var1 : var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @ModifyArg(
      method = {"blitTexture"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/state/gui/BlitRenderState;<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
      )},
      index = 2
   )
   private Matrix3x2fc lunar$scalePipBlitPose$v26_3(Matrix3x2fc var1, @Local(argsOnly = true) PictureInPictureRenderState var2) {
      Matrix3x2f var3 = lunar$pipBlitPose(var1, var2);
      return (Matrix3x2fc)(var3 == null ? var1 : var3);
   }
}
