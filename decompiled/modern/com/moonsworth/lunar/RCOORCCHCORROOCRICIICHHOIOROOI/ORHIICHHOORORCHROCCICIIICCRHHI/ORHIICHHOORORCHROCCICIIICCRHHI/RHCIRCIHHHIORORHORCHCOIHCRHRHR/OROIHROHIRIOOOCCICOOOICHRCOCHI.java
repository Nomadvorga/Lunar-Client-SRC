package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.common.collect.Multimaps;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.util.Either;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.AbstractComponent;
import com.moonsworth.lunar.lib.adventure.text.BlockNBTComponent;
import com.moonsworth.lunar.lib.adventure.text.EntityNBTComponent;
import com.moonsworth.lunar.lib.adventure.text.KeybindComponent;
import com.moonsworth.lunar.lib.adventure.text.NBTComponent;
import com.moonsworth.lunar.lib.adventure.text.ObjectComponent;
import com.moonsworth.lunar.lib.adventure.text.ScoreComponent;
import com.moonsworth.lunar.lib.adventure.text.SelectorComponent;
import com.moonsworth.lunar.lib.adventure.text.StorageNBTComponent;
import com.moonsworth.lunar.lib.adventure.text.TextComponent;
import com.moonsworth.lunar.lib.adventure.text.TranslatableComponent;
import com.moonsworth.lunar.lib.adventure.text.TranslationArgument;
import com.moonsworth.lunar.lib.adventure.text.object.PlayerHeadObjectContents;
import com.moonsworth.lunar.lib.adventure.text.object.SpriteObjectContents;
import com.moonsworth.lunar.lib.adventure.text.object.PlayerHeadObjectContents.ProfileProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.NbtPathArgument;
import net.minecraft.commands.arguments.NbtPathArgument.NbtPath;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.commands.arguments.coordinates.Coordinates;
import net.minecraft.commands.arguments.selector.EntitySelector;
import net.minecraft.commands.arguments.selector.EntitySelectorParser;
import net.minecraft.commands.arguments.selector.SelectorPattern;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.data.BlockDataSource;
import net.minecraft.network.chat.contents.data.DataSource;
import net.minecraft.network.chat.contents.data.EntityDataSource;
import net.minecraft.network.chat.contents.data.StorageDataSource;
import net.minecraft.network.chat.contents.objects.AtlasSprite;
import net.minecraft.network.chat.contents.objects.ObjectInfo;
import net.minecraft.network.chat.contents.objects.PlayerSprite;
import net.minecraft.resources.Identifier;
import net.minecraft.util.CompilableString;
import net.minecraft.world.entity.player.PlayerSkin.Patch;
import net.minecraft.world.item.component.ResolvableProfile.Partial;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 12
)
@Mixin({AbstractComponent.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private MutableComponent_v1_19_pre bridge$vanillaComponent;

   @Unique
   private static MutableComponent_v1_19_pre literal(String var0) {
      return Component.literal$v1_19_pre(var0);
   }

   @Unique
   private static MutableComponent_v1_19_pre translatable(String var0, List<TranslationArgument> var1, @Nullable String var2) {
      ArrayList var3 = new ArrayList(var1.size());

      for (TranslationArgument var5 : var1) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5.asComponent())
            .moonBridge$asBridgeComponent();
         var3.add((Component)var6);
      }

      Object[] var7 = var3.toArray(new Object[0]);
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 && var2 != null
         ? Component.translatableWithFallback$v1_19_4(var0, var2, var7)
         : Component.translatable$v1_19_pre(var0, var7);
   }

   @Unique
   private static MutableComponent_v1_19_pre keybind(String var0) {
      return Component.keybind$v1_19_pre(var0);
   }

   @Unique
   private static MutableComponent_v1_19_pre score(String var0, String var1) {
      return Component.score$v1_19_pre(var0, var1);
   }

   @Unique
   private static MutableComponent_v1_19_pre selector(String var0, Component var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         try {
            EntitySelectorParser var2 = EntitySelectorParser.newInstance(new StringReader(var0), true);
            EntitySelector var3 = var2.parse();
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
               ? Component.selector$v26_1(CompilableString.newInstance(var0, var3), Optional.ofNullable(var1))
               : Component.selector$v1_21_2(SelectorPattern.newInstance(var0, var3), Optional.ofNullable(var1));
         } catch (CommandSyntaxException var4) {
            throw new IllegalArgumentException("Failed to parse selector pattern " + var0, var4);
         }
      } else {
         return Component.selector$v1_19_pre(var0, Optional.ofNullable(var1));
      }
   }

   @Unique
   private static MutableComponent_v1_19_pre nbt(NBTComponent<?, ?> var0) {
      Component var1 = null;
      if (var0.separator() != null) {
         var1 = (Component)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0.separator())
            .moonBridge$asBridgeComponent();
      }

      Optional var2 = Optional.ofNullable(var1);
      Object var3;
      if (var0 instanceof BlockNBTComponent var5) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            String var7 = var5.pos().asString();

            Coordinates var8;
            try {
               var8 = BlockPosArgument.blockPos().parse(new StringReader(var7));
            } catch (CommandSyntaxException var12) {
               var8 = null;
            }

            var3 = new BlockDataSource(CompilableString.newInstance(var7, var8));
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            var3 = new BlockDataSource(var5.pos().asString());
         } else {
            var3 = new net.minecraft.network.chat.contents.BlockDataSource(var5.pos().asString());
         }
      } else if (var0 instanceof EntityNBTComponent var6) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            String var14 = var6.selector();

            EntitySelector var15;
            try {
               var15 = EntityArgument.entity().parse(new StringReader(var14));
            } catch (CommandSyntaxException var11) {
               var15 = null;
            }

            var3 = new EntityDataSource(CompilableString.newInstance(var6.selector(), var15));
         } else {
            var3 = new EntityDataSource(var6.selector());
         }
      } else {
         if (!(var0 instanceof StorageNBTComponent var4)) {
            throw new IllegalArgumentException("Unknown NBTComponent " + var0);
         }

         var3 = new StorageDataSource((Identifier)var4.storage());
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         NbtPath var13;
         try {
            var13 = new NbtPathArgument().parse(new StringReader(var0.nbtPath()));
         } catch (CommandSyntaxException var10) {
            var13 = null;
         }

         return Component.nbt$v26_1(CompilableString.newInstance(var0.nbtPath(), var13), var0.interpret(), true, var2, (DataSource)var3);
      } else {
         return Component.nbt$v1_19_pre(var0.nbtPath(), var0.interpret(), var2, (DataSource)var3);
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private static MutableComponent_v1_19_pre objectComponent(ObjectComponent var0) {
      Object var1;
      if (var0.contents() instanceof PlayerHeadObjectContents var3) {
         Map var5 = var3.profileProperties()
            .stream()
            .collect(Collectors.toMap(ProfileProperty::name, var0x -> new Property(var0x.name(), var0x.value(), var0x.signature())));
         var1 = new PlayerSprite(
            RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.bridge$create$v1_21_9(
               Either.right(Partial.newInstance(Optional.ofNullable(var3.name()), Optional.ofNullable(var3.id()), new PropertyMap(Multimaps.forMap(var5)))),
               Patch.EMPTY
            ),
            var3.hat()
         );
      } else {
         if (!(var0.contents() instanceof SpriteObjectContents var2)) {
            throw new IllegalArgumentException("Unknown object component " + var0.getClass().getName());
         }

         var1 = new AtlasSprite((Identifier)var2.atlas().key(), (Identifier)var2.sprite().key());
      }

      return Component.object$v1_21_9((ObjectInfo)var1);
   }

   @Unique
   private MutableComponent_v1_19_pre convert() {
      MutableComponent_v1_19_pre var1;
      if (this instanceof TextComponent var3) {
         var1 = literal(var3.content());
      } else if (this instanceof TranslatableComponent var4) {
         var1 = translatable(var4.key(), var4.arguments(), var4.fallback());
      } else if (this instanceof KeybindComponent var5) {
         var1 = keybind(var5.keybind());
      } else if (this instanceof ScoreComponent var6) {
         var1 = score(var6.name(), var6.objective());
      } else if (this instanceof SelectorComponent var7) {
         Component var9 = null;
         if (var7.separator() != null) {
            var9 = (Component)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7.separator())
               .moonBridge$asBridgeComponent();
         }

         var1 = selector(var7.pattern(), var9);
      } else if (this instanceof NBTComponent var8) {
         var1 = nbt(var8);
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33 || !(this instanceof ObjectComponent var2)) {
            throw new IllegalArgumentException("Unable to convert component: " + this);
         }

         var1 = objectComponent(var2);
      }

      for (com.moonsworth.lunar.lib.adventure.text.Component var11 : ((com.moonsworth.lunar.lib.adventure.text.Component)this).children()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var11)
            .moonBridge$asBridgeComponent();
         var1.append((Component)var12);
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
         .copy$v1_19_pre();
   }

   public void bridge$setBridgeComponent(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      this.bridge$vanillaComponent = (MutableComponent_v1_19_pre)var1;
   }
}
