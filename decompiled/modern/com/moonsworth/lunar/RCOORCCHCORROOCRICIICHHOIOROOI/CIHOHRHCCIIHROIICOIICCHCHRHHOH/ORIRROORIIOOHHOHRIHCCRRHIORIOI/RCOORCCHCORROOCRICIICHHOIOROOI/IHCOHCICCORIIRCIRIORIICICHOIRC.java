package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Either;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.PatchedDataComponentMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent_v1_16_1;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.resources.Identifier;
import net.minecraft.server.players.ProfileResolver;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.FireworkStarItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.TippedArrowItem;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.component.KineticWeapon.Condition;
import net.minecraft.world.item.component.ResolvableProfile.Partial;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.enchantment.Repairable;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.NotImplementedException;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({ItemStack.class})
public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR {
   @Shadow
   public int count;
   @Shadow
   public CompoundTag tag$v1_16_1;
   @Final
   @Shadow
   public PatchedDataComponentMap components$v1_20_5;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.UNKNOWN;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH lunar$itemMaterial;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Unique
   private Identifier lunar$defaultItemModel;
   @Unique
   private Item lunar$lastItemTypeCheck;
   @Unique
   private Boolean lunar$isCubeBlock = null;

   @Shadow
   public abstract Item getItem();

   @Shadow
   public abstract int getMaxDamage();

   @Shadow
   public abstract int getDamageValue();

   @Shadow
   public abstract boolean isDamaged();

   @Shadow
   public abstract int getMaxStackSize$v1_16_1();

   @Shadow
   public abstract boolean isEmpty();

   @Shadow
   public abstract int getBaseRepairCost$v1_16_1();

   @Shadow
   public abstract boolean hasCustomHoverName$v1_16_1();

   @Shadow
   public abstract boolean isDamageableItem();

   @Shadow
   public abstract void resetHoverName$v1_16_1();

   @Shadow
   public abstract void setDamageValue(int var1);

   @Shadow
   public abstract ItemStack setHoverName$v1_16_1(@Nullable Component var1);

   @Shadow
   public abstract ItemStack copy();

   @Shadow
   public abstract void setRepairCost$v1_16_1(int var1);

   @Shadow
   public abstract ItemUseAnimation getUseAnimation();

   @Shadow
   public abstract Component getHoverName();

   @Shadow
   public abstract Rarity getRarity();

   @Shadow
   public abstract boolean isEnchanted();

   @Shadow
   public abstract boolean hasFoil();

   @Shadow
   public abstract DataComponentPatch getComponentsPatch$v1_20_5();

   @Shadow
   public abstract DataComponentMap getPrototype$v1_20_5();

   @Shadow
   public abstract int getUseDuration$v1_16_1();

   @Shadow
   public abstract int getUseDuration$v1_21_0(LivingEntity var1);

   @Shadow
   public abstract void addTagElement$v1_16_1(String var1, Tag var2);

   @Shadow
   public abstract CompoundTag save$v1_16_1(CompoundTag var1);

   @Shadow
   public abstract Tag save$v1_20_5(Provider var1, Tag var2);

   @Shadow
   public abstract CompoundTag getOrCreateTagElement$v1_16_1(String var1);

   @Shadow
   public abstract CompoundTag getOrCreateTag$v1_16_1();

   @Shadow
   public abstract boolean hasTag$v1_16_1();

   @Shadow
   public abstract CompoundTag getTag$v1_16_1();

   @Shadow
   public abstract Multimap<Attribute, AttributeModifier> getAttributeModifiers$v1_16_1(EquipmentSlot var1);

   public String bridge$getDisplayName() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         MutableComponent_v1_19_pre var2 = this.getHoverName().copy$v1_19_pre();
         if (var2.getStyle().getColor() == null) {
            var2 = var2.withStyle(this.getRarity().color);
         }

         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            var2
         );
      } else {
         MutableComponent_v1_16_1 var1 = this.getHoverName().copy$v1_16_1();
         if (var1.getStyle().getColor() == null) {
            var1 = var1.withStyle(this.getRarity().color);
         }

         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            var1
         );
      }
   }

   public String bridge$getRawDisplayName() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.getHoverName().copy$v1_19_pre()
         )
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            this.getHoverName().copy$v1_16_1()
         );
   }

   public boolean bridge$hasCustomLore() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 22) {
         if (this.tag$v1_16_1 == null) {
            return false;
         } else {
            if (this.tag$v1_16_1.contains$v1_16_1("display", 10)) {
               CompoundTag var3 = this.tag$v1_16_1.getCompound$v1_16_1("display");
               if (var3.getTagType$v1_16_1("Lore") == 9) {
                  ListTag var2 = var3.getList$v1_16_1("Lore", 8);
                  return !var2.isEmpty();
               }
            }

            return false;
         }
      } else {
         ItemLore var1 = (ItemLore)this.components$v1_20_5.get(DataComponents.LORE);
         return var1 != null && !var1.lines.isEmpty();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR bridge$getItem() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.getItem();
   }

   public int bridge$getStackSize() {
      return this.count;
   }

   public int bridge$getMaxDamage() {
      return this.getMaxDamage();
   }

   public int bridge$getItemDamage() {
      return this.getDamageValue();
   }

   public boolean bridge$isItemDamaged() {
      return this.isDamaged();
   }

   public double bridge$getAttackDamage() {
      double var1 = 0.0;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         DataComponentHolder var3 = (DataComponentHolder)this;
         ItemAttributeModifiers var4 = (ItemAttributeModifiers)var3.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);

         for (Entry var6 : var4.modifiers()) {
            if (var6.attribute() == Attributes.ATTACK_DAMAGE$v1_20_5) {
               var1 += var6.modifier().amount$v1_20_5();
            }
         }
      } else {
         Multimap var7 = this.getAttributeModifiers$v1_16_1(EquipmentSlot.MAINHAND);

         for (java.util.Map.Entry var9 : var7.entries()) {
            if (var9.getKey() == Attributes.ATTACK_DAMAGE$v1_16_1) {
               var1 += ((AttributeModifier)var9.getValue()).getAmount$v1_16_1();
            }
         }
      }

      return var1;
   }

   public void bridge$setCustomModelData(List<Float> var1, List<Boolean> var2, List<String> var3, List<Integer> var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         this.components$v1_20_5
            .set(
               DataComponents.CUSTOM_MODEL_DATA,
               CustomModelData.newInstance$v1_21_4(new ArrayList(var1), new ArrayList(var2), new ArrayList(var3), new ArrayList(var4))
            );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.components$v1_20_5.set(DataComponents.CUSTOM_MODEL_DATA, CustomModelData.newInstance$v1_20_5((Integer)var4.get(0)));
      } else {
         this.addTagElement$v1_16_1("CustomModelData", (Tag)IntTag.valueOf((Integer)var4.get(0)));
      }
   }

   public int bridge$getCustomModelData() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         CustomModelData var3 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            var3 = (CustomModelData)((DataComponentGetter)this.components$v1_20_5)
               .getOrDefault(DataComponents.CUSTOM_MODEL_DATA, CustomModelData.EMPTY$v1_21_4);
         } else {
            var3 = (CustomModelData)this.components$v1_20_5.getOrDefault$v1_20_5(DataComponents.CUSTOM_MODEL_DATA, CustomModelData.EMPTY$v1_21_4);
         }

         Integer var2 = var3.getColor$v1_21_4(0);
         return var2 == null ? 0 : var2;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         CustomModelData var1 = (CustomModelData)this.components$v1_20_5
            .getOrDefault$v1_20_5(DataComponents.CUSTOM_MODEL_DATA, CustomModelData.DEFAULT$v1_20_5);
         return var1.value$v1_20_5();
      } else {
         return this.tag$v1_16_1 != null && this.tag$v1_16_1.contains$v1_16_1("CustomModelData", 3) ? this.tag$v1_16_1.getInt$v1_16_1("CustomModelData") : 0;
      }
   }

   public int bridge$getMaxStackSize() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? ((ItemInstance)this).getMaxStackSize() : this.getMaxStackSize$v1_16_1();
   }

   public boolean bridge$isItemStackDamageableNoUnbr() {
      return !this.isEmpty() && this.getMaxDamage() > 0;
   }

   public int bridge$getRepairCost() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         Integer var1 = (Integer)this.components$v1_20_5.get(DataComponents.REPAIR_COST);
         return var1 == null ? 0 : var1;
      } else {
         return this.getBaseRepairCost$v1_16_1();
      }
   }

   public boolean bridge$hasDisplayName() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? this.components$v1_20_5.get(DataComponents.CUSTOM_NAME) != null
         : this.hasCustomHoverName$v1_16_1();
   }

   public boolean bridge$isItemStackDamageable() {
      return this.isDamageableItem();
   }

   public void bridge$clearCustomName() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.components$v1_20_5.remove(DataComponents.CUSTOM_NAME);
      } else {
         this.resetHoverName$v1_16_1();
      }
   }

   public void bridge$setItemDamage(int var1) {
      this.setDamageValue(var1);
   }

   public void bridge$setStackDisplayName(com.moonsworth.lunar.lib.adventure.text.Component var1) {
      Component var2 = (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
         var1
      );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.components$v1_20_5.set(DataComponents.CUSTOM_NAME, var2);
      } else {
         this.setHoverName$v1_16_1(var2);
      }
   }

   public void bridge$setLore(List<com.moonsworth.lunar.lib.adventure.text.Component> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.components$v1_20_5
            .set(
               DataComponents.LORE,
               new ItemLore(
                  var1.stream()
                     .map(
                        var0 -> (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                              var0
                           )
                     )
                     .toList()
               )
            );
      } else {
         ListTag var2 = new ListTag();

         for (com.moonsworth.lunar.lib.adventure.text.Component var4 : var1) {
            var2.add(
               (Tag)StringTag.valueOf(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asLegacyString(var4)
               )
            );
         }

         this.getOrCreateTagElement$v1_16_1("display").put("Lore", (Tag)var2);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR bridge$copy() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
         this.copy()
      );
   }

   public void bridge$setRepairCost(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.components$v1_20_5.set(DataComponents.REPAIR_COST, var1);
      } else {
         this.setRepairCost$v1_16_1(var1);
      }
   }

   public void bridge$setEnchantments(
      Map<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR, Integer> var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         Object2IntOpenHashMap var2 = new Object2IntOpenHashMap();

         for (java.util.Map.Entry var4 : var1.entrySet()) {
            Holder var5 = Holder.direct((Enchantment)var4.getKey());
            var2.put(var5, (Integer)var4.getValue());
         }

         boolean var6 = true;
         ItemEnchantments var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? ItemEnchantments.newInstance$v1_21_5(var2)
            : ItemEnchantments.newInstance$v1_20_5(var2, var6);
         this.components$v1_20_5.set(DataComponents.ENCHANTMENTS, var7);
      } else {
         EnchantmentHelper.setEnchantments$v1_16_1(var1, (ItemStack)this);
      }
   }

   public void bridge$setPotionEffects(
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         if (var1.isEmpty()) {
            this.components$v1_20_5.remove(DataComponents.POTION_CONTENTS);
            return;
         }

         PotionContents var2 = new PotionContents(Holder.direct(new Potion("dont_think_this_matters", var1.toArray(new MobEffectInstance[0]))));
         this.components$v1_20_5.set(DataComponents.POTION_CONTENTS, var2);
      } else {
         ListTag var6 = new ListTag();

         for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 : var1) {
            CompoundTag var5 = new CompoundTag();
            var5.putByte("Id", (byte)var4.bridge$getPotionID());
            var5.putByte("Amplifier", (byte)var4.bridge$getAmplifier());
            var5.putInt("Duration", (int)var4.bridge$getDuration());
            var6.add(var5);
         }

         this.getOrCreateTag$v1_16_1().put("CustomPotionEffects", (Tag)var6);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   public void bridge$setItemModel(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      this.components$v1_20_5.set(DataComponents.ITEM_MODEL$v1_21_2, (Identifier)var1);
   }

   public void bridge$setProfile(@Nullable UUID var1, String var2, String var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         Property var4 = new Property("textures", var2, var3);
         ResolvableProfile var6;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            PropertyMap var5 = new PropertyMap(ImmutableMultimap.of("textures", var4));
            GameProfile var7 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.bridge$createPartialProfile$v1_21_9(
               Optional.empty(), Optional.ofNullable(var1), var5
            );
            var6 = ResolvableProfile.createResolved$v1_21_9(var7);
         } else {
            PropertyMap var11;
            try {
               var11 = PropertyMap.class.getDeclaredConstructor().newInstance();
            } catch (Exception var9) {
               throw new RuntimeException("Failed to create PropertyMap through reflection.", var9);
            }

            var11.put("textures", var4);
            var6 = new ResolvableProfile(Optional.empty(), Optional.ofNullable(var1), var11) {
               public Optional<String> name() {
                  return Optional.empty();
               }

               public Either<GameProfile, Partial> unpack$v1_21_9() {
                  return null;
               }

               public CompletableFuture<GameProfile> resolveProfile$v1_21_9(ProfileResolver var1) {
                  return null;
               }
            };
         }

         this.components$v1_20_5.set(DataComponents.PROFILE, var6);
      } else {
         CompoundTag var10 = this.tag$v1_16_1;
         if (var10 == null) {
            var10 = new CompoundTag();
         }

         CompoundTag var12 = new CompoundTag();
         var12.putUUID$v1_16_1("Id", var1 != null ? var1 : UUID.nameUUIDFromBytes(var2.getBytes(StandardCharsets.UTF_8)));
         CompoundTag var13 = new CompoundTag();
         ListTag var14 = new ListTag();
         CompoundTag var8 = new CompoundTag();
         var8.putString("Value", var2);
         var8.putString("Signature", var3);
         var14.add(var8);
         var13.put("textures", (Tag)var14);
         var12.put("Properties", var13);
         var10.put("SkullOwner", var12);
         this.tag$v1_16_1 = var10;
      }
   }

   public void bridge$setArmorColor(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.components$v1_20_5.set(DataComponents.DYED_COLOR, new DyedItemColor(var1));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.components$v1_20_5.set(DataComponents.DYED_COLOR, new DyedItemColor(var1, false));
      } else {
         this.getOrCreateTagElement$v1_16_1("display").put("color", (Tag)IntTag.valueOf(var1));
      }
   }

   public Map<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR, Integer> bridge$getEnchantments() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         ItemEnchantments var1 = (ItemEnchantments)this.components$v1_20_5.get(DataComponents.ENCHANTMENTS);
         if (var1 == null) {
            if (this.bridge$getItem().bridge$isItemEnchantedBook()) {
               var1 = (ItemEnchantments)this.components$v1_20_5.get(DataComponents.STORED_ENCHANTMENTS);
            }

            if (var1 == null) {
               return Map.of();
            }
         }

         Object2IntOpenHashMap var2 = var1.enchantments;
         HashMap var3 = new HashMap();
         ObjectIterator var4 = var2.object2IntEntrySet().iterator();

         while (var4.hasNext()) {
            it.unimi.dsi.fastutil.objects.Object2IntMap.Entry var5 = (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry)var4.next();
            if (((Holder)var5.getKey()).isBound()) {
               var3.put(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((Holder)var5.getKey())
                     .value(),
                  var5.getIntValue()
               );
            }
         }

         return var3;
      } else {
         return EnchantmentHelper.getEnchantments$v1_16_1((ItemStack)this);
      }
   }

   public boolean bridge$isEmpty() {
      return this.isEmpty();
   }

   public void bridge$setStackSize(int var1) {
      this.count = var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getItemUseAction() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.VALUES[this.getUseAnimation()
         .ordinal()];
   }

   public int bridge$getMaxItemUseDuration() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24 ? this.getUseDuration$v1_21_0(Minecraft.getInstance().player) : this.getUseDuration$v1_16_1();
   }

   public boolean bridge$areItemsEqual(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1,
      BiPredicate<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR> var2
   ) {
      return var2.test(this, var1);
   }

   public String bridge$getUnlocalizedName() {
      return this.getItem().getDescriptionId();
   }

   public List<String> bridge$getTooltip(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      boolean var2
   ) {
      List var3 = CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR((ItemStack)this, (Level)var1.bridge$getWorld(), (Player)var1);
      return var3.stream()
         .map(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI::CIHOHRHCCIIHROIICOIICCHCHRHHOH
         )
         .collect(Collectors.toList());
   }

   public List<com.moonsworth.lunar.lib.adventure.text.Component> bridge$getTooltipComponents(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      boolean var2
   ) {
      return CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR((ItemStack)this, (Level)var1.bridge$getWorld(), (Player)var1)
         .stream()
         .map(
            var0 -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0
               )
         )
         .toList();
   }

   public boolean bridge$areItemsEqual(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      return ItemStack.matches((ItemStack)this, (ItemStack)var1);
   }

   public void bridge$setTagCompound(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 22) {
         this.tag$v1_16_1 = (CompoundTag)var1;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getTagCompound() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? null
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.tag$v1_16_1;
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> bridge$saveTagCompound() {
      if (this.isEmpty()) {
         return Optional.empty();
      } else {
         try {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
               return Optional.ofNullable(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.save$v1_16_1(
                     new CompoundTag()
                  )
               );
            } else {
               return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29
                  ? Optional.ofNullable(
                     (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.save$v1_20_5(
                        (Provider)Minecraft.getInstance().level.registryAccess$v1_19_4(), new CompoundTag()
                     )
                  )
                  : ItemStack.CODEC
                     .encode(
                        (ItemStack)this,
                        ((Provider)Minecraft.getInstance().level.registryAccess$v1_19_4()).createSerializationContext$v1_20_5(NbtOps.INSTANCE),
                        new CompoundTag()
                     )
                     .result();
            }
         } catch (Exception var2) {
            return Optional.empty();
         }
      }
   }

   public <T> T bridge$getDataComponent(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         Object var2 = ((DataComponentHolder)this).get((DataComponentType)var1);
         if (var2 != null) {
            return (T)var2;
         } else {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
               var2 = ((DataComponentGetter)this.getPrototype$v1_20_5()).get((DataComponentType)var1);
            } else {
               var2 = this.getPrototype$v1_20_5().get$v1_20_5((DataComponentType)var1);
            }

            return (T)(var2 != null ? var2 : this.lunar$getPatchedComponent$v1_20_5((DataComponentType<?>)var1));
         }
      } else {
         return (T)var1.bridge$get(this);
      }
   }

   @org.jspecify.annotations.Nullable
   public <T> T bridge$getPatchedDataComponent(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI<T> var1
   ) {
      return (T)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? this.lunar$getPatchedComponent$v1_20_5((DataComponentType<?>)var1) : var1.bridge$get(this));
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Nullable
   private Object lunar$getPatchedComponent$v1_20_5(DataComponentType<?> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return this.getComponentsPatch$v1_20_5().get$v26_1(new DataComponentGetter() {
            @org.jspecify.annotations.Nullable
            public <U> U get(@Nonnull DataComponentType<? extends U> var1) {
               return null;
            }
         }, var1);
      } else {
         Optional var2 = this.getComponentsPatch$v1_20_5().get$v1_20_5(var1);
         return var2 == null ? null : var2.orElse(null);
      }
   }

   public boolean bridge$isItemEnchanted() {
      return this.isEnchanted();
   }

   public boolean bridge$hasFoil() {
      return this.hasFoil();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public void bridge$setFoil(boolean var1) {
      this.components$v1_20_5.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, var1);
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI> bridge$getFood() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? Optional.ofNullable(
            this.bridge$getDataComponent(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCICOIHRCOCHOCCIHHIIRHHOIOCRCO
            )
         )
         : Optional.ofNullable(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getItem()
               .getFoodProperties$v1_16_1()
         );
   }

   public Optional<String> bridge$getBannerColor() {
      return this.getItem() instanceof BannerItem var1 ? Optional.of(var1.getColor().name) : Optional.empty();
   }

   public boolean bridge$isItemEqual(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return ItemStack.isSameItemSameComponents$v1_20_5((ItemStack)this, (ItemStack)var1);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? ItemStack.isSameItemSameTags$v1_17_0((ItemStack)this, (ItemStack)var1)
            : ItemStack.isSame$v1_16_1((ItemStack)this, (ItemStack)var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public void bridge$setSkyBlockExtraAttributes(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.components$v1_20_5.set(DataComponents.CUSTOM_DATA, CustomData.newInstance((CompoundTag)var1));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public void bridge$sbHideTooltipComponents() {
      TooltipDisplay var1 = TooltipDisplay.DEFAULT;

      for (DataComponentType var3 : BuiltInRegistries.DATA_COMPONENT_TYPE$v1_20_5) {
         if (!"minecraft:lore".equals(var3.toString())) {
            var1 = var1.withHidden(var3, true);
         }
      }

      this.components$v1_20_5.set(DataComponents.TOOLTIP_DISPLAY$v1_21_5, var1);
   }

   @Nullable
   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR> bridge$getContainerItems() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1 = this.bridge$getDataComponent(
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HIIOCHHOHICCHOIIIROHIOIICIOOIO
      );
      if (var1 != null) {
         return var1.bridge$items();
      } else {
         var1 = this.bridge$getDataComponent(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHIROORRROHOCICORHHOHHIOIIIOOO
         );
         return var1 == null ? null : var1.bridge$items();
      }
   }

   public boolean bridge$hasCustomModel() {
      if (this.isEmpty()) {
         return false;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
         return !this.hasTag$v1_16_1() ? false : this.getTag$v1_16_1().contains("CustomModelData");
      } else if (this.components$v1_20_5.has(DataComponents.CUSTOM_MODEL_DATA)) {
         return true;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 26) {
         return false;
      } else {
         this.lunar$checkForItemUpdates();
         Identifier var1 = (Identifier)this.components$v1_20_5.get(DataComponents.ITEM_MODEL$v1_21_2);
         return var1 != null && !var1.equals(this.lunar$defaultItemModel);
      }
   }

   public boolean bridge$isItemCubeBlock() {
      if (this.lunar$isCubeBlock == null) {
         this.lunar$isCubeBlock = this.bridge$getItem()
            .bridge$getBlockFromItem()
            .<Boolean>map(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR::bridge$isCubeBlock)
            .orElse(false);
      }

      return this.lunar$isCubeBlock;
   }

   public boolean bridge$isCrossbowFullyCharged() {
      return this.bridge$getItem().bridge$isCrossbow() ? CrossbowItem.isCharged((ItemStack)this) : false;
   }

   public boolean bridge$isItemSplashPotion() {
      return this.getItem() instanceof SplashPotionItem;
   }

   public void bridge$setDyedColor(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         DyedItemColor var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? new DyedItemColor(var1) : new DyedItemColor(var1, false);
         this.components$v1_20_5.set(DataComponents.DYED_COLOR, var2);
      } else {
         CompoundTag var4 = this.tag$v1_16_1;
         if (var4 == null) {
            var4 = new CompoundTag();
         }

         CompoundTag var3 = var4.getCompound$v1_16_1("display");
         var3.putInt("color", var1);
         var4.put("display", var3);
         this.tag$v1_16_1 = var4;
      }
   }

   public boolean bridge$canElytraFly() {
      if (this.bridge$getItem().bridge$isItemElytra()) {
         return true;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
            ? this.bridge$getDataComponent(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)DataComponents.GLIDER$v1_21_2
               )
               != null
            : false;
      }
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getKineticWeaponPhases() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 35) {
         return null;
      } else {
         KineticWeapon var1 = (KineticWeapon)((DataComponentHolder)this).get(DataComponents.KINETIC_WEAPON$v1_21_11);
         if (var1 == null) {
            return null;
         } else {
            int var2 = var1.delayTicks();
            return new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI(
               var2,
               var2 + this.lunar$maxDuration(var1.dismountConditions()),
               var2 + this.lunar$maxDuration(var1.knockbackConditions()),
               var2 + this.lunar$maxDuration(var1.damageConditions())
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Unique
   private int lunar$maxDuration(Optional<Condition> var1) {
      return var1.<Integer>map(Condition::maxDurationTicks).orElse(0);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getLunarItemType() {
      this.lunar$checkForItemUpdates();
      return this.lunar$itemType;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getLunarItemMaterial() {
      this.lunar$checkForItemUpdates();
      return this.lunar$itemMaterial;
   }

   @Unique
   private void lunar$checkForItemUpdates() {
      Item var1 = this.getItem();
      if (!Objects.equals(var1, this.lunar$lastItemTypeCheck)) {
         this.lunar$lastItemTypeCheck = var1;
         this.lunar$setItemType();
         this.lunar$setItemMaterial();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
               DataComponentGetter var2 = (DataComponentGetter)var1.components$v1_20_5();
               this.lunar$defaultItemModel = (Identifier)var2.get(DataComponents.ITEM_MODEL$v1_21_2);
            } else {
               this.lunar$defaultItemModel = (Identifier)var1.components$v1_20_5.get$v1_20_5(DataComponents.ITEM_MODEL$v1_21_2);
            }
         }
      }
   }

   public String bridge$getItemRegistryName() {
      return this.bridge$getItem().bridge$getRegistryName();
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getArmorState() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.getItem();
      if (var1.bridge$isArmor()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.ORHIICHHOORORCHROCCICIIICCRHHI)var1;
         boolean var3 = var2.bridge$hasColor(this);
         return new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var3, var3 ? var2.bridge$getColor(this) : 0, var2.bridge$getResourcePath()
         );
      } else {
         return null;
      }
   }

   @Unique
   private void lunar$setItemType() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.getItem();
      if (var1 == null || var1.equals(Items.AIR)) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.EMPTY;
      } else if (var1.bridge$isItemSkull()) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SKULL;
      } else if (var1.bridge$getRegistryName().contains("elytra")) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.ELYTRA;
      } else if (var1 instanceof ShieldItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SHIELD;
      } else if (var1.equals(Items.NETHERITE_SWORD)
         || var1.equals(Items.DIAMOND_SWORD)
         || var1.equals(Items.GOLDEN_SWORD)
         || var1.equals(Items.IRON_SWORD)
         || var1.equals(Items.STONE_SWORD)
         || var1.equals(Items.WOODEN_SWORD)) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SWORD;
      } else if (var1.equals(Items.NETHERITE_PICKAXE)
         || var1.equals(Items.DIAMOND_PICKAXE)
         || var1.equals(Items.GOLDEN_PICKAXE)
         || var1.equals(Items.IRON_PICKAXE)
         || var1.equals(Items.STONE_PICKAXE)
         || var1.equals(Items.WOODEN_PICKAXE)) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.PICKAXE;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39 && var1 instanceof AxeItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.AXE;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39 && var1 instanceof ShovelItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SHOVEL;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39 && var1 instanceof HoeItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.HOE;
      } else if (var1 instanceof BlockItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.BLOCK;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28 && var1 instanceof ArmorItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.ARMOR;
      } else if (var1 instanceof PotionItem) {
         if (var1 instanceof SplashPotionItem) {
            this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SPLASH_POTION;
         } else if (var1 instanceof LingeringPotionItem) {
            this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.LINGERING_POTION;
         } else {
            this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.POTION;
         }
      } else if (var1 instanceof TippedArrowItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.TIPPED_ARROW;
      } else if (var1 instanceof SpawnEggItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.SPAWN_EGG;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28 && var1 instanceof FireworkStarItem) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.FIREWORK_STAR;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.fromPath(
            BuiltInRegistries.ITEM.getKey((Item)var1).getPath()
         );
      } else {
         this.lunar$itemType = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.UNKNOWN;
      }
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIORRIHHOHCOOOHRIIRORCORIIOIRH> bridge$getMaterial() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         return this instanceof TieredItem var3
            ? Optional.of((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var3.getTier())
            : Optional.empty();
      } else {
         Repairable var1 = this.bridge$getDataComponent(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI<Repairable>)DataComponents.REPAIRABLE$v1_21_2
         );
         if (var1 == null) {
            return Optional.empty();
         } else {
            throw new NotImplementedException("Disabled as this broke and nothing uses it anymore");
         }
      }
   }

   @Unique
   private void lunar$setItemMaterial() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.getItem();
      this.lunar$itemMaterial = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH.fromRegistryName(
         var1.bridge$getRegistryName()
      );
   }
}
