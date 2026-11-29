package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.key.Key;
import com.moonsworth.lunar.lib.adventure.text.Component;
import com.moonsworth.lunar.lib.adventure.text.TextComponent;
import com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent.Builder;
import com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent.Pos;
import com.moonsworth.lunar.lib.adventure.text.format.Style;
import java.util.ArrayList;
import net.minecraft.network.chat.BaseComponent;
import net.minecraft.network.chat.NbtComponent;
import net.minecraft.network.chat.NbtComponent.BlockNbtComponent;
import net.minecraft.network.chat.NbtComponent.EntityNbtComponent;
import net.minecraft.network.chat.NbtComponent.StorageNbtComponent;
import net.minecraft.network.chat.contents.KeybindContents;
import net.minecraft.network.chat.contents.ScoreContents;
import net.minecraft.network.chat.contents.SelectorContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 11
)
@Mixin({BaseComponent.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Unique
   private Component bridge$adventureComponent;

   public Component moonBridge$asAdventureComponent() {
      if (this.bridge$adventureComponent == null) {
         Object var1 = null;
         Style var2 = null;
         if (this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
            )
          {
            TextComponent var19 = var4.bridge$text();
            var2 = var19.style();
            var1 = var19.toBuilder();
         } else if (!(this instanceof TranslatableContents var5)) {
            if (this instanceof KeybindContents var6) {
               var1 = Component.keybind().keybind(var6.getName());
            } else if (this instanceof ScoreContents var7) {
               var1 = Component.score().name(var7.getName$v1_16_1()).objective(var7.getObjective$v1_16_1());
            } else if (this instanceof SelectorContents var8) {
               Component var17 = null;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && var8.separator$v1_17_0.isPresent()) {
                  var17 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.separator$v1_17_0
                        .get()
                  );
               }

               var1 = Component.selector().pattern(var8.getPattern$v1_16_1()).separator(var17);
            } else {
               if (!(this instanceof NbtComponent var3)) {
                  throw new UnsupportedOperationException("Don't know how to convert " + this.getClass().getName() + " to adventure");
               }

               Component var18 = null;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && var3.separator$v1_17_0.isPresent()) {
                  var18 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.separator$v1_17_0
                        .get()
                  );
               }

               if (this instanceof BlockNbtComponent var20) {
                  var1 = ((Builder)((Builder)Component.blockNBT().pos(Pos.fromString(var20.getPos())).nbtPath(var3.getNbtPath()))
                        .interpret(var3.isInterpreting()))
                     .separator(var18);
               } else if (this instanceof EntityNbtComponent var21) {
                  var1 = ((com.moonsworth.lunar.lib.adventure.text.EntityNBTComponent.Builder)((com.moonsworth.lunar.lib.adventure.text.EntityNBTComponent.Builder)Component.entityNBT()
                           .nbtPath(var3.getNbtPath()))
                        .interpret(var3.isInterpreting()))
                     .selector(var21.getSelector())
                     .separator(var18);
               } else if (this instanceof StorageNbtComponent var22) {
                  var1 = ((com.moonsworth.lunar.lib.adventure.text.StorageNBTComponent.Builder)((com.moonsworth.lunar.lib.adventure.text.StorageNBTComponent.Builder)Component.storageNBT()
                           .nbtPath(var3.getNbtPath()))
                        .interpret(var3.isInterpreting()))
                     .storage((Key)((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var22.id))
                     .separator(var18);
               }
            }
         } else {
            ArrayList var9 = new ArrayList(var5.getArgs().length);

            for (Object var13 : var5.getArgs()) {
               if (var13 instanceof net.minecraft.network.chat.Component) {
                  var9.add(
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var13
                     )
                  );
               } else {
                  var9.add(Component.text(var13.toString()));
               }
            }

            var1 = Component.translatable().key(var5.getKey()).args(var9.toArray(new Component[0]));
         }

         for (net.minecraft.network.chat.Component var16 : ((net.minecraft.network.chat.Component)this).getSiblings()) {
            var1.append(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var16
               )
            );
         }

         Style var15 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)((net.minecraft.network.chat.Component)this)
               .getStyle())
            .moonBridge$asAdventureStyle();
         var1.style(var2 != null ? var15.merge(var2) : var15);
         this.bridge$adventureComponent = var1.build();
      }

      return this.bridge$adventureComponent;
   }
}
