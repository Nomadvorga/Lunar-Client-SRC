package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.common.base.Objects;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.PreparedText;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({Font.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public abstract int width$v1_16_5(FormattedCharSequence var1);

   @Shadow
   public abstract int width(FormattedText var1);

   @ModifyVariable(
      method = {"width(Ljava/lang/String;)I", "drawInternal$v1_16_1(Ljava/lang/String;FFIZLcom/mojang/math/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZIIZ)I", "drawInternal$v1_19_3(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZIIZ)I", "drawInternal$v1_19_4(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;IIZ)I", "drawInternal$v1_21_2(Lnet/minecraft/util/FormattedCharSequence;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;IIZ)I", "prepareText$v1_21_6(Ljava/lang/String;FFIZI)Lnet/minecraft/client/gui/Font$PreparedText;"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   public String lunar$nickHiderLegacyText(String var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RIOHICIIRHCOIHIIORIOROIOOIOHRC();
         if (var2.isEnabled()) {
            return var2.HHICOIIRIHRRHRRICCRIOHHHOCRHCH(var1);
         }
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @ModifyVariable(
      method = {"drawInternal$v1_16_5(Lnet/minecraft/util/FormattedCharSequence;FFIZLcom/mojang/math/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZII)I", "drawInBatch8xOutline$v1_17_0(Lnet/minecraft/util/FormattedCharSequence;FFIILcom/mojang/math/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", "drawInBatch8xOutline$v1_19_3(Lnet/minecraft/util/FormattedCharSequence;FFIILorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", "drawInBatch8xOutline$v26_1", "drawInternal$v1_16_5(Lnet/minecraft/util/FormattedCharSequence;FFIZLcom/mojang/math/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZII)I", "drawInternal$v1_19_3(Lnet/minecraft/util/FormattedCharSequence;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZII)I", "drawInternal$v1_19_4(Lnet/minecraft/util/FormattedCharSequence;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;II)I", "drawInternal$v1_21_2(Lnet/minecraft/util/FormattedCharSequence;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;IIZ)I", "prepareText$v1_21_6(Lnet/minecraft/util/FormattedCharSequence;FFIZI)Lnet/minecraft/client/gui/Font$PreparedText;", "prepareText$v1_21_11", "prepare8xTextOutline$v26_2"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   public FormattedCharSequence lunar$drawInternal$nickHider$1(FormattedCharSequence var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RIOHICIIRHCOIHIIORIOROIOOIOHRC().isEnabled()
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIROHCRCIRCOIRHRRCHOCRRRRIHHHH
            .ORHIICHHOORORCHROCCICIIICCRHHI(var1)
         : var1;
   }

   @WrapMethod(
      method = {"width(Lnet/minecraft/network/chat/FormattedText;)I"}
   )
   private int lunar$component$width(FormattedText var1, Operation<Integer> var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() == null
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RIOHICIIRHCOIHIIORIOROIOOIOHRC().isEnabled()) {
         return (Integer)var2.call(new Object[]{var1});
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         return this.width$v1_16_5(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIROHCRCIRCOIRHRRCHOCRRRRIHHHH
               .OROIHROHIRIOOOCCICOOOICHRCOCHI(var1)
         );
      } else {
         throw new UnsupportedOperationException("TODO This method is not supported in 1.16.1");
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @ModifyVariable(
      method = {"width$v1_16_5(Lnet/minecraft/util/FormattedCharSequence;)I"},
      at = {@At("HEAD")}
   )
   public FormattedCharSequence lunar$nickHiderWidth(FormattedCharSequence var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().RIOHICIIRHCOIHIIORIOROIOOIOHRC().isEnabled()
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIROHCRCIRCOIRHRRCHOCRRRRIHHHH
            .ORHIICHHOORORCHROCCICIIICCRHHI(var1)
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"prepareText$v1_21_11"}
   )
   private PreparedText lunar$cachePreparedText(
      FormattedCharSequence var1, float var2, float var3, int var4, boolean var5, boolean var6, int var7, Operation<PreparedText> var8
   ) {
      return OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1,
         Objects.hashCode(new Object[]{var2, var3, var4, var5, var6, var7, Language.getInstance()}),
         () -> (PreparedText)var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"prepareText$v1_21_6(Ljava/lang/String;FFIZI)Lnet/minecraft/client/gui/Font$PreparedText;"}
   )
   private PreparedText lunar$cachePreparedText2(String var1, float var2, float var3, int var4, boolean var5, int var6, Operation<PreparedText> var7) {
      return OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1,
         Objects.hashCode(new Object[]{var1, var2, var3, var4, var5, var6, Language.getInstance()}),
         () -> (PreparedText)var7.call(new Object[]{var1, var2, var3, var4, var5, var6})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"width(Lnet/minecraft/network/chat/FormattedText;)I"}
   )
   private int lunar$cacheWidth(FormattedText var1, Operation<Integer> var2) {
      return OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         null, Objects.hashCode(new Object[]{var1}), () -> (Integer)var2.call(new Object[]{var1})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"width(Ljava/lang/String;)I"}
   )
   private int lunar$cacheWidth2(String var1, Operation<Integer> var2) {
      return OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         null, Objects.hashCode(new Object[]{var1}), () -> (Integer)var2.call(new Object[]{var1})
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"width$v1_16_5"}
   )
   private int lunar$cacheWidth3(FormattedCharSequence var1, Operation<Integer> var2) {
      return OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, 0, () -> (Integer)var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @ModifyVariable(
      method = {"drawInternal$v1_16_1(Ljava/lang/String;FFIZLcom/mojang/math/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZIIZ)I", "drawInternal$v1_16_1(Lnet/minecraft/network/chat/FormattedText;FFIZLcom/mojang/math/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZII)I", "drawInternal$v1_16_5(Lnet/minecraft/util/FormattedCharSequence;FFIZLcom/mojang/math/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZII)I", "drawInternal$v1_19_3(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZIIZ)I", "drawInternal$v1_19_3(Lnet/minecraft/util/FormattedCharSequence;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;ZII)I", "drawInternal$v1_19_4(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;IIZ)I", "drawInternal$v1_19_4(Lnet/minecraft/util/FormattedCharSequence;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;II)I"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   private int lunar$overlayGuiTextColorHook(int var1) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIORCHIHHRIROCOOROHCHIIICCHCIH(
         var1
      );
   }
}
