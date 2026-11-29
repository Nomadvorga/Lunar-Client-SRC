package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.key.Key;
import com.moonsworth.lunar.lib.adventure.text.BuildableComponent;
import com.moonsworth.lunar.lib.adventure.text.Component;
import com.moonsworth.lunar.lib.adventure.text.TextComponent;
import com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent.Pos;
import com.moonsworth.lunar.lib.adventure.text.TranslatableComponent.Builder;
import com.moonsworth.lunar.lib.adventure.text.format.Style;
import com.moonsworth.lunar.lib.adventure.text.object.PlayerHeadObjectContents;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.commands.arguments.selector.SelectorPattern;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.network.chat.contents.KeybindContents;
import net.minecraft.network.chat.contents.NbtContents;
import net.minecraft.network.chat.contents.ObjectContents;
import net.minecraft.network.chat.contents.ScoreContents;
import net.minecraft.network.chat.contents.SelectorContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.network.chat.contents.data.BlockDataSource;
import net.minecraft.network.chat.contents.data.DataSource;
import net.minecraft.network.chat.contents.data.EntityDataSource;
import net.minecraft.network.chat.contents.data.StorageDataSource;
import net.minecraft.network.chat.contents.objects.AtlasSprite;
import net.minecraft.network.chat.contents.objects.PlayerSprite;
import net.minecraft.util.CompilableString;
import net.minecraft.world.item.component.ResolvableProfile.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 12
)
@Mixin({MutableComponent_v1_19_pre.class})
public class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Final
   @Shadow
   public ComponentContents contents;

   public Component moonBridge$asAdventureComponent() {
      Object var1 = null;
      Style var2 = null;
      if (this.contents instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
         )
       {
         TextComponent var21 = var3.bridge$text();
         var2 = var21.style();
         var1 = var21.toBuilder();
      } else if (this.contents instanceof TranslatableContents var4) {
         ArrayList var23 = new ArrayList(var4.getArgs().length);

         for (Object var14 : var4.getArgs()) {
            if (var14 instanceof net.minecraft.network.chat.Component) {
               var23.add(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var14
                  )
               );
            } else {
               var23.add(Component.text(var14.toString()));
            }
         }

         Builder var32 = Component.translatable().key(var4.getKey()).args(var23.toArray(new Component[0]));
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            var32.fallback(var4.getFallback$v1_19_4());
         }

         var1 = var32;
      } else if (this.contents instanceof KeybindContents var5) {
         var1 = Component.keybind().keybind(var5.getName());
      } else if (this.contents instanceof ScoreContents var6) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            var1 = Component.score().name(var6.getName$v1_16_1()).objective(var6.getObjective$v1_16_1());
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            if (var6.name$v1_21_2().right().isPresent()) {
               var1 = Component.score().name((String)var6.name$v1_21_2().right().orElseThrow()).objective(var6.objective$v1_21_2());
            } else {
               var1 = Component.score().name(((SelectorPattern)var6.name$v1_21_2().left().orElseThrow()).pattern).objective(var6.objective$v1_21_2());
            }
         } else if (var6.name$v26_1().right().isPresent()) {
            var1 = Component.score().name((String)var6.name$v26_1().right().orElseThrow()).objective(var6.objective$v1_21_2());
         } else {
            var1 = Component.score().name(((CompilableString)var6.name$v26_1().left().orElseThrow()).source()).objective(var6.objective$v1_21_2());
         }
      } else if (this.contents instanceof SelectorContents var7) {
         Component var27 = null;
         if (var7.separator$v1_17_0.isPresent()) {
            var27 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7.separator$v1_17_0
                  .get()
            );
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            var1 = Component.selector().pattern(var7.getPattern$v1_16_1()).separator(var27);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            var1 = Component.selector().pattern(var7.selector$v1_21_2().pattern).separator(var27);
         } else {
            var1 = Component.selector().pattern(var7.selector$v26_1().source()).separator(var27);
         }
      } else if (this.contents instanceof NbtContents var8) {
         Component var29 = null;
         if (var8.separator.isPresent()) {
            var29 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.separator
                  .get()
            );
         }

         DataSource var33 = var8.dataSource;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 && var33 instanceof BlockDataSource var35) {
            var1 = ((com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent.Builder)((com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent.Builder)Component.blockNBT()
                     .pos(Pos.fromString(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? var35.coordinates$v26_1().source() : var35.posPattern$v1_21_9()))
                     .nbtPath(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? var8.nbtPath$v26_1().source() : var8.getNbtPath$v1_19_pre()))
                  .interpret(var8.interpreting))
               .separator(var29);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32 && var33 instanceof net.minecraft.network.chat.contents.BlockDataSource var39) {
            var1 = ((com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent.Builder)((com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent.Builder)Component.blockNBT()
                     .pos(Pos.fromString(var39.posPattern()))
                     .nbtPath(var8.getNbtPath$v1_19_pre()))
                  .interpret(var8.interpreting))
               .separator(var29);
         } else if (var33 instanceof EntityDataSource var42) {
            var1 = ((com.moonsworth.lunar.lib.adventure.text.EntityNBTComponent.Builder)((com.moonsworth.lunar.lib.adventure.text.EntityNBTComponent.Builder)Component.entityNBT()
                     .nbtPath(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? var8.nbtPath$v26_1().source() : var8.getNbtPath$v1_19_pre()))
                  .interpret(var8.interpreting))
               .selector(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? var42.selector$v26_1().source() : var42.selectorPattern$v1_19_pre())
               .separator(var29);
         } else if (var33 instanceof StorageDataSource var15) {
            var1 = ((com.moonsworth.lunar.lib.adventure.text.StorageNBTComponent.Builder)((com.moonsworth.lunar.lib.adventure.text.StorageNBTComponent.Builder)Component.storageNBT()
                     .nbtPath(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? var8.nbtPath$v26_1().source() : var8.getNbtPath$v1_19_pre()))
                  .interpret(var8.interpreting))
               .storage((Key)((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var15.id))
               .separator(var29);
         } else {
            var1 = Component.text();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33 || !(this.contents instanceof ObjectContents var9)) {
         var1 = Component.text();
      } else if (var9.contents instanceof AtlasSprite var31) {
         var1 = Component.object()
            .contents(
               com.moonsworth.lunar.lib.adventure.text.object.ObjectContents.sprite(
                  (Key)((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var31.atlas), (Key)((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var31.sprite)
               )
            );
      } else if (var9.contents instanceof PlayerSprite var34) {
         if (var34.player instanceof Dynamic var38) {
            var1 = Component.object()
               .contents(
                  (com.moonsworth.lunar.lib.adventure.text.object.ObjectContents)var38.nameOrId
                     .map(
                        com.moonsworth.lunar.lib.adventure.text.object.ObjectContents::playerHead,
                        com.moonsworth.lunar.lib.adventure.text.object.ObjectContents::playerHead
                     )
               );
         } else {
            GameProfile var41 = var34.player.partialProfile$v1_21_9();
            List var43 = var41.properties()
               .values()
               .stream()
               .map(var0 -> PlayerHeadObjectContents.property(var0.name(), var0.value(), var0.signature()))
               .toList();
            var1 = Component.object()
               .contents(
                  com.moonsworth.lunar.lib.adventure.text.object.ObjectContents.playerHead()
                     .profileProperties(var43)
                     .name(var41.name())
                     .id(var41.id())
                     .hat(var34.hat)
                     .build()
               );
         }
      } else {
         var1 = Component.text();
      }

      for (net.minecraft.network.chat.Component var19 : ((net.minecraft.network.chat.Component)this).getSiblings()) {
         var1.append(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var19
            )
         );
      }

      Style var18 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)((net.minecraft.network.chat.Component)this)
            .getStyle())
         .moonBridge$asAdventureStyle();
      var1.style(var2 != null ? var18.merge(var2) : var18);
      BuildableComponent var20 = var1.build();
      if (var20 != Component.empty()) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var20)
            .bridge$setBridgeComponent(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((net.minecraft.network.chat.Component)this)
                  .copy$v1_19_pre()
            );
      }

      return var20;
   }
}
