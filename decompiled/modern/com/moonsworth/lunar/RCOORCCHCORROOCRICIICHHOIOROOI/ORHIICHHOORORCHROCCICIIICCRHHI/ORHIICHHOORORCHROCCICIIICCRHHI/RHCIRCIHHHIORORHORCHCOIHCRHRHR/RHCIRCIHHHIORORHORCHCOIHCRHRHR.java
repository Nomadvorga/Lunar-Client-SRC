package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.AbstractComponent;
import com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent;
import com.moonsworth.lunar.lib.adventure.text.EntityNBTComponent;
import com.moonsworth.lunar.lib.adventure.text.KeybindComponent;
import com.moonsworth.lunar.lib.adventure.text.NBTComponent;
import com.moonsworth.lunar.lib.adventure.text.ScoreComponent;
import com.moonsworth.lunar.lib.adventure.text.SelectorComponent;
import com.moonsworth.lunar.lib.adventure.text.StorageNBTComponent;
import com.moonsworth.lunar.lib.adventure.text.TextComponent;
import com.moonsworth.lunar.lib.adventure.text.TranslatableComponent;
import com.moonsworth.lunar.lib.adventure.text.TranslationArgument;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent_v1_16_1;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.NbtComponent.BlockNbtComponent;
import net.minecraft.network.chat.NbtComponent.EntityNbtComponent;
import net.minecraft.network.chat.NbtComponent.StorageNbtComponent;
import net.minecraft.network.chat.contents.KeybindContents;
import net.minecraft.network.chat.contents.ScoreContents;
import net.minecraft.network.chat.contents.SelectorContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 11
)
@Mixin({AbstractComponent.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private MutableComponent_v1_16_1 bridge$vanillaComponent;

   @Unique
   private static MutableComponent_v1_16_1 literal(String var0) {
      return (MutableComponent_v1_16_1)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII(var0);
   }

   @Unique
   private static MutableComponent_v1_16_1 translatable(String var0, List<TranslationArgument> var1, @Nullable String var2) {
      ArrayList var3 = new ArrayList(var1.size());

      for (TranslationArgument var5 : var1) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5.asComponent())
            .moonBridge$asBridgeComponent();
         var3.add((Component)var6);
      }

      Object[] var7 = var3.toArray(new Object[0]);
      return (MutableComponent_v1_16_1)(new TranslatableContents(var0, var7));
   }

   @Unique
   private static MutableComponent_v1_16_1 keybind(String var0) {
      return (MutableComponent_v1_16_1)(new KeybindContents(var0));
   }

   @Unique
   private static MutableComponent_v1_16_1 score(String var0, String var1) {
      return (MutableComponent_v1_16_1)(new ScoreContents(var0, var1));
   }

   @Unique
   private static MutableComponent_v1_16_1 selector(String var0, Component var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
         ? (MutableComponent_v1_16_1)SelectorContents.newInstance$v1_17_0(var0, Optional.ofNullable(var1))
         : (MutableComponent_v1_16_1)SelectorContents.newInstance$v1_16_1(var0);
   }

   @Unique
   private static MutableComponent_v1_16_1 nbt(NBTComponent<?, ?> var0) {
      Component var1 = null;
      if (var0.separator() != null) {
         var1 = (Component)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0.separator())
            .moonBridge$asBridgeComponent();
      }

      Optional var2 = Optional.ofNullable(var1);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (var0 instanceof BlockNBTComponent var6) {
            return (MutableComponent_v1_16_1)(new BlockNbtComponent(var0.nbtPath(), var0.interpret(), var6.pos().asString(), var2));
         } else if (var0 instanceof EntityNBTComponent var7) {
            return (MutableComponent_v1_16_1)(new EntityNbtComponent(var0.nbtPath(), var0.interpret(), var7.selector(), var2));
         } else if (var0 instanceof StorageNBTComponent var8) {
            return (MutableComponent_v1_16_1)(new StorageNbtComponent(var0.nbtPath(), var0.interpret(), (Identifier)var8.storage(), var2));
         } else {
            throw new IllegalArgumentException("Unknown NBTComponent " + var0);
         }
      } else if (var0 instanceof BlockNBTComponent var3) {
         return (MutableComponent_v1_16_1)(new BlockNbtComponent(var0.nbtPath(), var0.interpret(), var3.pos().asString()));
      } else if (var0 instanceof EntityNBTComponent var4) {
         return (MutableComponent_v1_16_1)(new EntityNbtComponent(var0.nbtPath(), var0.interpret(), var4.selector()));
      } else if (var0 instanceof StorageNBTComponent var5) {
         return (MutableComponent_v1_16_1)(new StorageNbtComponent(var0.nbtPath(), var0.interpret(), (Identifier)var5.storage()));
      } else {
         throw new IllegalArgumentException("Unknown NBTComponent " + var0);
      }
   }

   @Unique
   private MutableComponent_v1_16_1 convert() {
      MutableComponent_v1_16_1 var1;
      if (this instanceof TextComponent var3) {
         var1 = literal(var3.content());
      } else if (this instanceof TranslatableComponent var4) {
         var1 = translatable(var4.key(), var4.arguments(), var4.fallback());
      } else if (this instanceof KeybindComponent var5) {
         var1 = keybind(var5.keybind());
      } else if (this instanceof ScoreComponent var6) {
         var1 = score(var6.name(), var6.objective());
      } else if (this instanceof SelectorComponent var7) {
         Component var8 = null;
         if (var7.separator() != null) {
            var8 = (Component)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7.separator())
               .moonBridge$asBridgeComponent();
         }

         var1 = selector(var7.pattern(), var8);
      } else {
         if (!(this instanceof NBTComponent var2)) {
            throw new IllegalArgumentException("Unable to convert component: " + this);
         }

         var1 = nbt(var2);
      }

      for (com.moonsworth.lunar.lib.adventure.text.Component var10 : ((com.moonsworth.lunar.lib.adventure.text.Component)this).children()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var10)
            .moonBridge$asBridgeComponent();
         var1.append((Component)var11);
      }

      var1.setStyle(
         (Style)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)((com.moonsworth.lunar.lib.adventure.text.Component)this)
               .style())
            .moonBridge$asBridgeStyle()
      );
      return var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR moonBridge$asBridgeComponent() {
      if (this.bridge$vanillaComponent == null) {
         this.bridge$vanillaComponent = this.convert();
      }

      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.bridge$vanillaComponent
         .copy$v1_16_1();
   }
}
