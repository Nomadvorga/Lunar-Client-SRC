package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.MultiLineLabel;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.AlertScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.FormattedText;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({AlertScreen.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI extends Screen {
   @Shadow
   public MultiLineLabel message$v1_16_5;
   @Final
   @Shadow
   public List<FormattedText> lines$v1_16_1;
   @Unique
   private int lunar$titleY;
   @Unique
   private int lunar$messageY;

   @Inject(
      method = {"init()V"},
      at = {@At("RETURN")}
   )
   private void lunar$centerContent(CallbackInfo var1) {
      if (this.lunar$hasChoice()) {
         int var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7 ? this.message$v1_16_5.getLineCount() * 9 : this.lines$v1_16_1.size() * 9;
         int var3 = 20 + var2 + 40;
         int var4 = (this.height - var3) / 2;
         this.lunar$titleY = var4;
         this.lunar$messageY = var4 + 20;
         int var5 = this.lunar$messageY + var2 + 20;

         for (GuiEventListener var7 : this.children()) {
            if (var7 instanceof AbstractWidget var8) {
               var8.y = var5;
            }
         }
      }
   }

   @ModifyConstant(
      method = {"render$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;IIF)V", "render$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", "extractRenderState$v26_1"},
      constant = {@Constant(
         intValue = 70
      )}
   )
   private int lunar$replaceTitleY(int var1) {
      return this.lunar$hasChoice() ? this.lunar$titleY : var1;
   }

   @ModifyConstant(
      method = {"render$v1_16_1(Lcom/mojang/blaze3d/vertex/PoseStack;IIF)V", "render$v1_20_0(Lnet/minecraft/client/gui/GuiGraphics;IIF)V", "extractRenderState$v26_1"},
      constant = {@Constant(
         intValue = 90
      )}
   )
   private int lunar$replaceMessageY(int var1) {
      return this.lunar$hasChoice() ? this.lunar$messageY : var1;
   }

   @Unique
   private boolean lunar$hasChoice() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IICRIHOICRHOCCICICHCHCORCHIHHI().RIHIRCICHORCROORROCHHIRRHOIRRO() != null;
   }
}
