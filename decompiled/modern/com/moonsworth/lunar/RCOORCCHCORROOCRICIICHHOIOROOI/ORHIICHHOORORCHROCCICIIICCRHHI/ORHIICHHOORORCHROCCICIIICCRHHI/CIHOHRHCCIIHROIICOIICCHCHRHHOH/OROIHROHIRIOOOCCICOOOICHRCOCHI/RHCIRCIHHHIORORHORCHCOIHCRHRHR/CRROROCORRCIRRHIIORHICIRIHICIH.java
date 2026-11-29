package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.brigadier.suggestion.Suggestion;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(
   targets = {"net.minecraft.client.gui.components.CommandSuggestions$SuggestionsList"}
)
public class CRROROCORRCIRRHIIORHICIRIHICIH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;drawShadow$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;Ljava/lang/String;FFI)I"
      )}
   )
   private int lunar$keepEmojiColor$v1_16_1(Font var1, PoseStack var2, String var3, float var4, float var5, int var6, Operation<Integer> var7) {
      return !lunar$hasEmoji(var3)
         ? (Integer)var7.call(new Object[]{var1, var2, var3, var4, var5, var6})
         : var1.drawShadow$v1_16_5(
            var2,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RORIHCCIRCROCCIHIHIHRICCROCCOC(
               var3
            ),
            var4,
            var5,
            var6
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 29
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString$v1_20_0(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)I"
      )}
   )
   private int lunar$keepEmojiColor$v1_20_0(GuiGraphics var1, Font var2, String var3, int var4, int var5, int var6, Operation<Integer> var7) {
      return !lunar$hasEmoji(var3)
         ? (Integer)var7.call(new Object[]{var1, var2, var3, var4, var5, var6})
         : var1.drawString$v1_20_0(
            var2,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RORIHCCIRCROCCIHIHIHRICCROCCOC(
               var3
            ),
            var4,
            var5,
            var6
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @WrapOperation(
      method = {"render$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;drawString$v1_21_6(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)V"
      )}
   )
   private void lunar$keepEmojiColor$v1_21_6(GuiGraphics var1, Font var2, String var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (!lunar$hasEmoji(var3)) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      } else {
         var1.drawString$v1_21_6(
            var2,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RORIHCCIRCROCCIHIHIHRICCROCCOC(
               var3
            ),
            var4,
            var5,
            var6
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"extractRenderState$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)V"
      )}
   )
   private void lunar$keepEmojiColor$v26_1(GuiGraphicsExtractor var1, Font var2, String var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (!lunar$hasEmoji(var3)) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      } else {
         var1.text(
            var2,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RORIHCCIRCROCCIHIHIHRICCROCCOC(
               var3
            ),
            var4,
            var5,
            var6
         );
      }
   }

   @WrapOperation(
      method = {"useSuggestion"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/EditBox;setCursorPosition(I)V"
      )}
   )
   private void lunar$fixEmojiCaret(EditBox var1, int var2, Operation<Void> var3, @Local Suggestion var4) {
      var3.call(new Object[]{var1, lunar$emojiCaret(var2, var4)});
   }

   @WrapOperation(
      method = {"useSuggestion"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/EditBox;setHighlightPos(I)V"
      )}
   )
   private void lunar$fixEmojiHighlight(EditBox var1, int var2, Operation<Void> var3, @Local Suggestion var4) {
      var3.call(new Object[]{var1, lunar$emojiCaret(var2, var4)});
   }

   @Unique
   private static int lunar$emojiCaret(int var0, Suggestion var1) {
      return var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var2
         ? var2.OOIOHCIRICRHICOROCIORRCOIOCOIR()
         : var0;
   }

   @Unique
   private static boolean lunar$hasEmoji(String var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IOHIOCIRORCOORIRHHOORIIICCIHCR()
            .HOIIHOICRRRRIHRIRCROICOCROHOHI()
         && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOIICORIHOCCOIOORHOCRRROCHOR(
               var0
            )
            != -1;
   }
}
