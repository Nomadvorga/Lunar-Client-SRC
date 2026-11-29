package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.key.Key;
import com.moonsworth.lunar.lib.adventure.text.event.ClickEvent;
import com.moonsworth.lunar.lib.adventure.text.event.HoverEvent;
import com.moonsworth.lunar.lib.adventure.text.event.ClickEvent.Action;
import com.moonsworth.lunar.lib.adventure.text.format.TextDecoration;
import com.moonsworth.lunar.lib.adventure.text.format.Style.Builder;
import com.moonsworth.lunar.lib.adventure.text.format.TextDecoration.State;
import net.minecraft.network.chat.ClickEvent_v1_16_1;
import net.minecraft.network.chat.ClickEvent_v1_21_5;
import net.minecraft.network.chat.HoverEvent_v1_16_1;
import net.minecraft.network.chat.HoverEvent_v1_21_5;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({Style.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Unique
   private com.moonsworth.lunar.lib.adventure.text.format.Style bridge$adventure;

   public com.moonsworth.lunar.lib.adventure.text.format.Style moonBridge$asAdventureStyle() {
      if (this.bridge$adventure == null) {
         Builder var1 = com.moonsworth.lunar.lib.adventure.text.format.Style.style();
         Style var2 = (Style)this;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            if (var2.font$v1_21_9 instanceof Resource var4) {
               var1.font((Key)((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var4.id()));
            }
         } else {
            var1.font((Key)((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var2.font$v1_16_1));
         }

         var1.color(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2.getColor()
            )
         );
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
            var1.shadowColor(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHOCCICCIHIIHHROHIOORHRRHHIIR(
                  var2.getShadowColor$v1_21_4()
               )
            );
         }

         var1.decoration(TextDecoration.OBFUSCATED, State.byBoolean(var2.obfuscated));
         var1.decoration(TextDecoration.BOLD, State.byBoolean(var2.bold));
         var1.decoration(TextDecoration.STRIKETHROUGH, State.byBoolean(var2.strikethrough));
         var1.decoration(TextDecoration.UNDERLINED, State.byBoolean(var2.underlined));
         var1.decoration(TextDecoration.ITALIC, State.byBoolean(var2.italic));
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            HoverEvent_v1_21_5 var6 = var2.getHoverEvent$v1_21_5();
            if (var6 != null) {
               HoverEvent var8 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var6
               );
               if (var8 != null) {
                  var1.hoverEvent(var8);
               }
            }

            ClickEvent_v1_21_5 var9 = var2.getClickEvent$v1_21_5();
            if (var9 != null) {
               ClickEvent var5 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var9
               );
               if (var5 != null) {
                  var1.clickEvent(var5);
               }
            }
         } else {
            HoverEvent_v1_16_1 var7 = var2.getHoverEvent$v1_16_1();
            if (var7 != null) {
               HoverEvent var10 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var7
               );
               if (var10 != null) {
                  var1.hoverEvent(var10);
               }
            }

            ClickEvent_v1_16_1 var11 = var2.getClickEvent$v1_16_1();
            if (var11 != null) {
               Action var12 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var11.getAction()
               );
               var1.clickEvent(ClickEvent.clickEvent(var12, var11.getValue()));
            }
         }

         var1.insertion(var2.getInsertion());
         this.bridge$adventure = var1.build();
      }

      return this.bridge$adventure;
   }
}
