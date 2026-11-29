package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.Widget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ConfirmScreen.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends Screen {
   @Final
   @Shadow
   public LinearLayout layout$v1_21_6;
   @Mutable
   @Final
   @Shadow
   public BooleanConsumer callback;
   @Unique
   private Checkbox lunar$saveChoiceCheckbox;
   @Unique
   private Checkbox lunar$saveAllChoiceCheckbox;
   @Unique
   private com.moonsworth.lunar.client.OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$choice;

   @Inject(
      method = {"<init>(Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/Component;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$insertCheckboxCallback(BooleanConsumer var1, Component var2, Component var3, Component var4, Component var5, CallbackInfo var6) {
      com.moonsworth.lunar.client.OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IICRIHOICRHOCCICICHCHCORCHIHHI()
         .RIHIRCICHORCROORROCHHIRRHOIRRO();
      if (var7 != null) {
         this.lunar$choice = var7;
         this.callback = var3x -> {
            var1.accept(var3x);
            if (this.lunar$saveChoiceCheckbox != null && this.lunar$saveChoiceCheckbox.selected) {
               var7.CCHCHROIIHCHRRHOCCROCCRROIRORR(var3x);
            }

            if (this.lunar$saveAllChoiceCheckbox != null && this.lunar$saveAllChoiceCheckbox.selected) {
               var7.IROCIOHCICHOOIROOHHOHHRHHORHIC(var3x);
            }
         };
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 7
   )
   @Inject(
      method = {"init()V"},
      at = {@At("RETURN")}
   )
   private void lunar$addCheckbox$v1_16_1(CallbackInfo var1) {
      com.moonsworth.lunar.lib.adventure.text.Component var2 = this.lunar$getCheckboxText();
      if (var2 != null) {
         boolean var3 = this.lunar$saveChoiceCheckbox != null && this.lunar$saveChoiceCheckbox.selected;
         int var4 = (int)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO().bridge$getStringWidth(var2) + 24.0F);
         int var5 = (this.width - var4) / 2;
         int var6 = this.height / 6 + 96 + 28;
         Checkbox var7 = new Checkbox(
            var5,
            var6,
            var4,
            20,
            (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var2),
            var3
         );
         this.lunar$saveChoiceCheckbox = (Checkbox)this.addButton$v1_16_1(var7);
         com.moonsworth.lunar.lib.adventure.text.Component var8 = this.lunar$getSecondaryCheckboxText();
         if (var8 != null) {
            boolean var9 = this.lunar$saveAllChoiceCheckbox != null && this.lunar$saveAllChoiceCheckbox.selected;
            int var10 = (int)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO().bridge$getStringWidth(var8) + 24.0F);
            int var11 = (this.width - var10) / 2;
            Checkbox var12 = new Checkbox(
               var11,
               var6 + 24,
               var10,
               20,
               (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var8),
               var9
            );
            this.lunar$saveAllChoiceCheckbox = (Checkbox)this.addButton$v1_16_1(var12);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 29
   )
   @ModifyArg(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ConfirmScreen;addButtons$v1_17_0(I)V"
      )}
   )
   private int lunar$reserveCheckboxSpace(int var1) {
      if (this.lunar$getCheckboxText() == null) {
         return var1;
      } else {
         int var2 = this.lunar$getSecondaryCheckboxText() != null ? 76 : 52;
         return Math.min(var1, this.height - var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 29
   )
   @Inject(
      method = {"addButtons$v1_17_0"},
      at = {@At("RETURN")}
   )
   private void lunar$addCheckbox$v1_17_0(int var1, CallbackInfo var2) {
      com.moonsworth.lunar.lib.adventure.text.Component var3 = this.lunar$getCheckboxText();
      if (var3 != null) {
         boolean var4 = this.lunar$saveChoiceCheckbox != null && this.lunar$saveChoiceCheckbox.selected;
         int var5 = (int)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO().bridge$getStringWidth(var3) + 24.0F);
         int var6 = (this.width - var5) / 2;
         int var7 = var1 + 28;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
            this.lunar$saveChoiceCheckbox = (Checkbox)this.addRenderableWidget$v1_17_0(
               (GuiEventListener)(
                  (NarratableEntry)(
                     (Renderable)Checkbox.builder$v1_20_3(
                           (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                              var3
                           ),
                           (Font)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO()
                        )
                        .pos(var6, var7)
                        .selected(var4)
                        .build()
                  )
               )
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            Checkbox var8 = new Checkbox(
               var6,
               var7,
               var5,
               20,
               (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var3),
               var4
            );
            this.lunar$saveChoiceCheckbox = (Checkbox)this.addRenderableWidget$v1_17_0((GuiEventListener)((NarratableEntry)((Renderable)var8)));
         } else {
            Checkbox var14 = new Checkbox(
               var6,
               var7,
               var5,
               20,
               (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var3),
               var4
            );
            this.renderables$v1_17_0.add((Widget)var14);
            this.lunar$saveChoiceCheckbox = (Checkbox)this.addWidget((GuiEventListener)((NarratableEntry)var14));
         }

         com.moonsworth.lunar.lib.adventure.text.Component var15 = this.lunar$getSecondaryCheckboxText();
         if (var15 != null) {
            boolean var9 = this.lunar$saveAllChoiceCheckbox != null && this.lunar$saveAllChoiceCheckbox.selected;
            int var10 = (int)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO().bridge$getStringWidth(var15) + 24.0F);
            int var11 = (this.width - var10) / 2;
            int var12 = var7 + 24;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
               this.lunar$saveAllChoiceCheckbox = (Checkbox)this.addRenderableWidget$v1_17_0(
                  (GuiEventListener)(
                     (NarratableEntry)(
                        (Renderable)Checkbox.builder$v1_20_3(
                              (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                                 var15
                              ),
                              (Font)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO()
                           )
                           .pos(var11, var12)
                           .selected(var9)
                           .build()
                     )
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               Checkbox var13 = new Checkbox(
                  var11,
                  var12,
                  var10,
                  20,
                  (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var15),
                  var9
               );
               this.lunar$saveAllChoiceCheckbox = (Checkbox)this.addRenderableWidget$v1_17_0((GuiEventListener)((NarratableEntry)((Renderable)var13)));
            } else {
               Checkbox var16 = new Checkbox(
                  var11,
                  var12,
                  var10,
                  20,
                  (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var15),
                  var9
               );
               this.renderables$v1_17_0.add((Widget)var16);
               this.lunar$saveAllChoiceCheckbox = (Checkbox)this.addWidget((GuiEventListener)((NarratableEntry)var16));
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ConfirmScreen;addButtons$v1_21_6(Lnet/minecraft/client/gui/layouts/LinearLayout;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$addCheckbox$v1_21_6(CallbackInfo var1) {
      com.moonsworth.lunar.lib.adventure.text.Component var2 = this.lunar$getCheckboxText();
      if (var2 != null) {
         boolean var3 = this.lunar$saveChoiceCheckbox != null && this.lunar$saveChoiceCheckbox.selected;
         this.lunar$saveChoiceCheckbox = (Checkbox)this.layout$v1_21_6
            .addChild(
               (LayoutElement)Checkbox.builder$v1_20_3(
                     (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var2),
                     (Font)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO()
                  )
                  .selected(var3)
                  .build()
            );
         com.moonsworth.lunar.lib.adventure.text.Component var4 = this.lunar$getSecondaryCheckboxText();
         if (var4 != null) {
            boolean var5 = this.lunar$saveAllChoiceCheckbox != null && this.lunar$saveAllChoiceCheckbox.selected;
            this.lunar$saveAllChoiceCheckbox = (Checkbox)this.layout$v1_21_6
               .addChild(
                  (LayoutElement)Checkbox.builder$v1_20_3(
                        (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                           var4
                        ),
                        (Font)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO()
                     )
                     .selected(var5)
                     .build()
               );
         }
      }
   }

   @Unique
   private com.moonsworth.lunar.lib.adventure.text.Component lunar$getCheckboxText() {
      com.moonsworth.lunar.client.OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IICRIHOICRHOCCICICHCHCORCHIHHI()
         .RIHIRCICHORCROORROCHHIRRHOIRRO();
      return var1 != null ? var1.OCOHHCCCOIHHICOORIRICHHRHOCHRC() : null;
   }

   @Unique
   private com.moonsworth.lunar.lib.adventure.text.Component lunar$getSecondaryCheckboxText() {
      com.moonsworth.lunar.client.OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .IICRIHOICRHOCCICICHCHCORCHIHHI()
         .RIHIRCICHORCROORROCHHIRRHOIRRO();
      return var1 != null ? var1.IOORRRIOCORCHHHHCIHOHRICRIICCH() : null;
   }

   public void removed() {
      super.removed();
      if (this.lunar$choice != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IICRIHOICRHOCCICICHCHCORCHIHHI().RIHIRCICHORCROORROCHHIRRHOIRRO()
            == this.lunar$choice) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IICRIHOICRHOCCICICHCHCORCHIHHI().OIRRCCIORHIROCHCHHRHICHHCHOCIO();
      }
   }
}
