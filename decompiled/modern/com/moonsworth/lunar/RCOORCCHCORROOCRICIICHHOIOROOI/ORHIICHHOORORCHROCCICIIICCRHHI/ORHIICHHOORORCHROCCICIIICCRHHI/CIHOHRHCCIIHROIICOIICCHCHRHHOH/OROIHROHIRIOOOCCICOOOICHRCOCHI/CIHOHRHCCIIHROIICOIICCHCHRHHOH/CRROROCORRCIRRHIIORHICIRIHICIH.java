package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ManageServerScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ManageServerScreen.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH extends Screen {
   @Final
   @Shadow
   public ServerData serverData;
   @Shadow
   public EditBox nameEdit;
   @Shadow
   public EditBox ipEdit;

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void lunar$lockPinnedFields(CallbackInfo var1) {
      if (this.lunar$isPinnedCopy()) {
         lunar$lock(this.nameEdit);
         lunar$lock(this.ipEdit);
         this.lunar$unfocusFields();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$renderLockedFields$v1_16_5(PoseStack var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.lunar$isPinnedCopy()) {
         if (this.nameEdit.isFocused() || this.ipEdit.isFocused()) {
            this.lunar$unfocusFields();
         }

         this.lunar$requestLockedCursor(var2, var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 32
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("HEAD")}
   )
   private void lunar$renderLockedFields$v1_20_0(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.lunar$isPinnedCopy()) {
         this.lunar$requestLockedCursor(var2, var3);
      }
   }

   @Unique
   private boolean lunar$isPinnedCopy() {
      return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.serverData)
         .bridge$isPinnedCopy();
   }

   @Unique
   private void lunar$unfocusFields() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
         this.nameEdit.setFocus$v1_16_1(false);
         this.ipEdit.setFocus$v1_16_1(false);
      } else {
         this.nameEdit.setFocused$v1_19_4(false);
         this.ipEdit.setFocused$v1_19_4(false);
      }
   }

   @Unique
   private void lunar$requestLockedCursor(int var1, int var2) {
      if (lunar$isOver(this.nameEdit, var1, var2) || lunar$isOver(this.ipEdit, var1, var2)) {
         HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.util.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NOT_ALLOWED
         );
      }
   }

   @Unique
   private static void lunar$lock(EditBox var0) {
      var0.setEditable(false);
      var0.active = false;
   }

   @Unique
   private static boolean lunar$isOver(EditBox var0, int var1, int var2) {
      int var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? var0.getX$v1_19_3() : var0.x;
      int var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? var0.getY$v1_19_3() : var0.y;
      return var1 >= var3 && var1 < var3 + var0.getWidth() && var2 >= var4 && var2 < var4 + var0.getHeight();
   }
}
