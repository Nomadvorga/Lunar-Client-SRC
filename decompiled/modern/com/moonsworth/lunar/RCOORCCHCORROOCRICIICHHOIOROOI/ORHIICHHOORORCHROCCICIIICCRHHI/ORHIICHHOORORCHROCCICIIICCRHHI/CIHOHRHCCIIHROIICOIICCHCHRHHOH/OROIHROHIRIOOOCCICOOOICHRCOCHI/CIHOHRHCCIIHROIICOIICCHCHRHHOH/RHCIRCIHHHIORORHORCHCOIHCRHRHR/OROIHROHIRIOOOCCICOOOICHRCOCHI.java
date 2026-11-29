package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.options.controls.KeyBindsList.KeyEntry;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({KeyEntry.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public KeyMapping key;
   @Final
   @Shadow
   public Button changeButton;
   @Shadow
   public boolean hasCollision$v1_19_4;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Redirect(
      method = {"refreshEntry$v1_19_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;isUnbound()Z"
      )}
   )
   private boolean refreshEntry$doNotClash(KeyMapping var1) {
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Redirect(
      method = {"refreshEntry$v1_19_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/Button;setTooltip$v1_19_3(Lnet/minecraft/client/gui/components/Tooltip;)V"
      )}
   )
   private void refreshEntry$useOurClashList(Button var1, Tooltip var2) {
      if (!((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.key)
         .bridge$getClashesWith()
         .isEmpty()) {
         this.hasCollision$v1_19_4 = true;
         this.changeButton
            .setMessage(
               Component.literal$v1_19_pre("[ ")
                  .append(this.changeButton.getMessage().copy$v1_19_pre().withStyle(ChatFormatting.WHITE))
                  .append(" ]")
                  .withStyle(ChatFormatting.RED)
            );
         var1.setTooltip$v1_19_3(
            Tooltip.create(
               Component.translatable$v1_19_pre(
                  "controls.keybinds.duplicateKeybinds",
                  new Object[]{
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(
                        ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.key)
                           .bridge$getClashesWith()
                     )
                  }
               )
            )
         );
      } else {
         var1.setTooltip$v1_19_3(null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Redirect(
      method = {"render$v1_16_1", "method_25343"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;isUnbound()Z"
      )}
   )
   private boolean render$doNotClash(KeyMapping var1) {
      if (!((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.key)
         .bridge$getClashesWith()
         .isEmpty()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
            this.changeButton.setMessage(this.changeButton.getMessage().copy$v1_19_pre().withStyle(ChatFormatting.RED));
         } else {
            this.changeButton.setMessage(this.changeButton.getMessage().copy$v1_16_1().withStyle(ChatFormatting.RED));
         }
      }

      return true;
   }
}
